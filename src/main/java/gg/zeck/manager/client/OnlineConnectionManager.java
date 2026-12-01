package gg.zeck.manager.client;

import gg.zeck.Zeck;
import gg.zeck.account.AccountEntitlements;
import gg.zeck.api.ApiAccessTokenProvider;
import gg.zeck.config.PublicProfileUser;
import gg.zeck.friend.FriendModel;
import gg.zeck.friend.FriendRequestModel;
import gg.zeck.friend.IncomingFriendRequest;
import gg.zeck.friend.LocalOnlineFriend;
import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.OnlineStatus;
import gg.zeck.friend.OutgoingFriendRequest;
import gg.zeck.friend.PartyInvite;
import gg.zeck.friend.PartyState;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.friend.ui.OnlineFriendsFrame;
import gg.zeck.friend.ui.PartyMemberRow;
import gg.zeck.friend.ui.PartyMemberTextStatusComponent;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.notification.NotificationText;
import gg.zeck.notification.NotificationType;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.ZeusConnectionManager;
import gg.zeck.protocol.event.FriendChatMessageEvent;
import gg.zeck.protocol.event.FriendMinecraftProfileUpdateEvent;
import gg.zeck.protocol.event.FriendModelUpdateEvent;
import gg.zeck.protocol.event.FriendPresenceStateEvent;
import gg.zeck.protocol.event.FriendRemovedEvent;
import gg.zeck.protocol.event.FriendRequestEvent;
import gg.zeck.protocol.event.FriendRequestReceivedEvent;
import gg.zeck.protocol.event.FriendRequestRemovedEvent;
import gg.zeck.protocol.event.FriendRequestSentEvent;
import gg.zeck.protocol.event.FriendServerAddressEvent;
import gg.zeck.protocol.event.FriendVisibilityUpdateEvent;
import gg.zeck.protocol.event.GroupChatMessageEvent;
import gg.zeck.protocol.event.GroupCreatedEvent;
import gg.zeck.protocol.event.GroupDeletedEvent;
import gg.zeck.protocol.event.GroupInviteAcceptedEvent;
import gg.zeck.protocol.event.GroupInviteSentEvent;
import gg.zeck.protocol.event.GroupLeftEvent;
import gg.zeck.protocol.event.GroupOptionUpdatedEvent;
import gg.zeck.protocol.event.InitialOnlineFriendStateEvent;
import gg.zeck.protocol.event.OnlineEventDispatcher;
import gg.zeck.protocol.event.PartyInviteReceivedEvent;
import gg.zeck.protocol.event.PartyInviteRemovedEvent;
import gg.zeck.protocol.event.PartyLeaderChangedEvent;
import gg.zeck.protocol.event.PartyMemberAction;
import gg.zeck.protocol.event.PartyMemberUpdateEvent;
import gg.zeck.protocol.event.UserDisplayNameChangedEvent;
import gg.zeck.protocol.packet.AuthenticationResponsePacket;
import gg.zeck.ui.click.frame.impl.online.OnlineConnectionSettingsFrame;
import gg.zeck.utils.TimerUtil;
import gg.zeck.value.Value;
import io.netty.channel.Channel;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;

public class OnlineConnectionManager {
    private long nextReconnectAt = -1L;
    private boolean hasConnectedSuccessfully = false;
    public static final OnlineConnectionManager INSTANCE;
    private OnlineAccountState accountState;
    private final TimerUtil friendRequestNotificationTimer;
    private static final String JOINED_PARTY_SUFFIX;
    private boolean initializationStarted = false;
    private boolean manualDisconnectRequested = false;
    private boolean listenersRegistered = false;
    private OnlineConnectionState connectionState = OnlineConnectionState.OFFLINE;
    @Nullable
    private Thread connectionThread;
    private final OnlineSettings settings;
    private final GlobalSettingsController globalSettingsController;
    @Nullable
    private OnlineDisconnectReason disconnectReason;
    private int reconnectAttemptCount;

    private static void updateConnectionStateUi(OnlineConnectionState onlineConnectionState) {
        OnlineConnectionSettingsFrame.updateConnectionStateIfCreated(onlineConnectionState);
    }

    private static void handleFriendRequestReceived(FriendRequestReceivedEvent friendRequestReceivedEvent) {
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().addRequest(new IncomingFriendRequest(friendRequestReceivedEvent.q()));
    }

    public void setManualDisconnectRequested(boolean manualDisconnectRequested) {
        this.manualDisconnectRequested = manualDisconnectRequested;
    }

    public OnlineAccountState getAccountState() {
        return this.accountState;
    }

    private static void handlePartyLeaderChanged(PartyLeaderChangedEvent partyLeaderChangedEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        OnlineFriend onlineFriend = partyState.findMember(partyLeaderChangedEvent.z());
        if (onlineFriend == null) {
            return;
        }
        partyState.setLeader(onlineFriend);
    }

    private void handleDisconnected(AtomicReference<Thread> connectionThreadReference) {
        OnlineDisconnectReason onlineDisconnectReason = this.disconnectReason;
        OnlineConnectionState onlineConnectionState = this.connectionState;
        if (onlineConnectionState == OnlineConnectionState.OUTDATED_CLIENT) {
            return;
        }
        if (onlineConnectionState != OnlineConnectionState.OUTDATED_SERVER) {
            this.setConnectionState(OnlineConnectionState.OFFLINE);
        }
        if (onlineDisconnectReason == OnlineDisconnectReason.LOGGED_IN_FROM_ANOTHER_LOCATION) {
            ClientSettings.getFrame(OnlineFriendsFrame.class).closeRegistrationIfOpen();
            return;
        }
        if (onlineDisconnectReason == OnlineDisconnectReason.BANNED) {
            this.setAccountState(OnlineAccountState.BANNED);
            return;
        }
        if (!this.manualDisconnectRequested && (onlineDisconnectReason == null || onlineDisconnectReason.allowsAutomaticReconnect())) {
            int reconnectDelaySeconds;
            if ((reconnectDelaySeconds = 5 * ++this.reconnectAttemptCount) > 30 || onlineConnectionState == OnlineConnectionState.OUTDATED_SERVER) {
                reconnectDelaySeconds = 30;
            }
            try {
                int reconnectDelayMillis = reconnectDelaySeconds * 1000;
                this.nextReconnectAt = System.currentTimeMillis() + reconnectDelayMillis;
                Thread.sleep(reconnectDelayMillis);
            }
            catch (InterruptedException interruptedException) {
                this.nextReconnectAt = -1L;
                return;
            }
            if (this.connectionThread == connectionThreadReference.get()) {
                this.connect();
            }
            this.nextReconnectAt = -1L;
        }
    }

    private static void updateAccountStateUi(OnlineAccountState onlineAccountState, OnlineConnectionState onlineConnectionState) {
        OnlineConnectionSettingsFrame.updateAccountStateIfCreated(onlineAccountState, onlineConnectionState);
    }

    private static OnlineFriend createFriendFromRequestEvent(FriendRequestEvent friendRequestEvent) {
        return new OnlineFriend(friendRequestEvent.f());
    }

    public OnlineConnectionState getConnectionState() {
        return this.connectionState;
    }

    private static void forwardAcceptedParty(Consumer<PartyState> partyConsumer, GroupInviteAcceptedEvent groupInviteAcceptedEvent) {
        partyConsumer.accept(groupInviteAcceptedEvent.P());
    }

    private static void handleFriendServerAddress(FriendServerAddressEvent friendServerAddressEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getFriend(friendServerAddressEvent.a());
        if (onlineFriend != null) {
            onlineFriend.setMinecraftServer(friendServerAddressEvent.Z());
        }
    }

    public void cancelConnectionAttempt() {
        this.disconnect();
        this.nextReconnectAt = -1L;
        if (this.connectionThread != null) {
            try {
                this.connectionThread.interrupt();
                this.connectionThread = null;
            }
            catch (Throwable throwable) {
                Zeck.logThrowable(throwable);
            }
        }
        this.setConnectionState(OnlineConnectionState.OFFLINE);
    }

    private static void handleGroupDeleted(Runnable clearPartyState, GroupDeletedEvent groupDeletedEvent) {
        clearPartyState.run();
    }

    private static void handleGroupInviteSent(GroupInviteSentEvent groupInviteSentEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        partyState.addInvitedUser(groupInviteSentEvent.n());
    }

    private void authenticate() {
        String accessToken = ApiAccessTokenProvider.getAccessToken();
        ZeusConnectionManager.T().u().J(accessToken, this::handleAuthenticationSuccess);
    }

    @Nullable
    public OnlineDisconnectReason getDisconnectReason() {
        return this.disconnectReason;
    }

    private static void handlePartyInviteReceived(PartyInviteReceivedEvent partyInviteReceivedEvent) {
        PartyInvite partyInvite = new PartyInvite(Zeck.INSTANCE.getOnlineManager().getFriendCache().getOrCreateFriend(partyInviteReceivedEvent.R().getId(), () -> OnlineConnectionManager.createFriendFromPartyInvite(partyInviteReceivedEvent)));
        Zeck.INSTANCE.getOnlineManager().getPartyManager().addInvite(partyInvite);
    }

    private static void handleGroupOptionUpdated(GroupOptionUpdatedEvent groupOptionUpdatedEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        Value<?, ?> value = partyState.getOptions().get((Object)groupOptionUpdatedEvent.j());
        if (value != null) {
            ((Value)value).setValue(groupOptionUpdatedEvent.U());
        }
    }

    private static OnlineFriend createFriendFromModelUpdate(FriendModelUpdateEvent friendModelUpdateEvent) {
        return new OnlineFriend(friendModelUpdateEvent.q());
    }

    public boolean isCurrentAccountUser(long userId) {
        long currentUserId = Zeck.INSTANCE.getAccountInfo().getUserId();
        return currentUserId != -1L && currentUserId == userId;
    }

    private static OnlineFriend createFriendFromPartyInvite(PartyInviteReceivedEvent partyInviteReceivedEvent) {
        return new OnlineFriend(partyInviteReceivedEvent.R());
    }

    public void setAccountState(OnlineAccountState onlineAccountState) {
        this.accountState = onlineAccountState;
        OnlineConnectionState onlineConnectionState = this.connectionState;
        ClientSettings.UI_EXECUTOR.execute(() -> OnlineConnectionManager.updateAccountStateUi(onlineAccountState, onlineConnectionState));
    }

    private static void handleGroupChatMessage(GroupChatMessageEvent groupChatMessageEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineFriendManager().getByUser(groupChatMessageEvent.V());
        if (onlineFriend == null) {
            return;
        }
        OnlineFriendUiHelper.addFriendChatMessage(onlineFriend, onlineFriend, groupChatMessageEvent.K());
    }

    public long getNextReconnectAt() {
        return this.nextReconnectAt;
    }

    private void runConnectionAttempt(AtomicReference<Thread> connectionThreadReference) {
        try {
            this.manualDisconnectRequested = false;
            ZeusConnectionManager.T().V(this::handleTransportConnected, () -> this.handleDisconnected(connectionThreadReference));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void handlePartyInviteRemoved(PartyInviteRemovedEvent partyInviteRemovedEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        partyState.removeInvitedUser(partyInviteRemovedEvent.D());
    }

    private static void handleFriendRequestEvent(FriendRequestEvent friendRequestEvent) {
        PartyInvite partyInvite = Zeck.INSTANCE.getOnlineManager().getPartyManager().getInvite(Zeck.INSTANCE.getOnlineManager().getFriendCache().getOrCreateFriend(friendRequestEvent.f().getId(), () -> OnlineConnectionManager.createFriendFromRequestEvent(friendRequestEvent)));
        if (partyInvite == null) {
            return;
        }
        Zeck.INSTANCE.getOnlineManager().getPartyManager().removeInvite(partyInvite);
    }

    private static void forwardCreatedParty(Consumer<PartyState> partyConsumer, GroupCreatedEvent groupCreatedEvent) {
        partyConsumer.accept(groupCreatedEvent.V());
    }

    public GlobalSettingsController getGlobalSettingsController() {
        return this.globalSettingsController;
    }

    public void disconnect() {
        Channel channel = ZeusConnectionManager.T().u().D();
        if (channel == null) {
            return;
        }
        INSTANCE.setManualDisconnectRequested(true);
        channel.close();
        INSTANCE.setConnectionState(OnlineConnectionState.OFFLINE);
    }

    public OnlineSettings getSettings() {
        return this.settings;
    }

    private void handleInitializationFailure() {
        // 离线（无账号/token 或本地服务不可用）：只置为离线状态并写日志，
        // 不主动弹出注册/登录界面；用户手动打开账号页仍可正常使用（入口不禁用）。
        this.setAccountState(OnlineAccountState.REGISTRATION_OFFLINE);
        Zeck.debugLog("[Zeck] 在线服务初始化失败，账号状态置为 REGISTRATION_OFFLINE（不自动弹出注册界面）");
        this.initializationStarted = false;
    }

    private void setupListeners() {
        if (this.listenersRegistered) {
            return;
        }
        this.listenersRegistered = true;
        OnlineEventDispatcher.O.M(InitialOnlineFriendStateEvent.class, OnlineConnectionManager::handleInitialOnlineFriendState);
        OnlineEventDispatcher.O.M(FriendModelUpdateEvent.class, this::handleFriendModelUpdate);
        OnlineEventDispatcher.O.M(FriendPresenceStateEvent.class, OnlineConnectionManager::handleFriendPresenceState);
        OnlineEventDispatcher.O.M(FriendRemovedEvent.class, OnlineConnectionManager::handleFriendRemoved);
        OnlineEventDispatcher.O.M(FriendRequestReceivedEvent.class, OnlineConnectionManager::handleFriendRequestReceived);
        OnlineEventDispatcher.O.M(FriendRequestRemovedEvent.class, OnlineConnectionManager::handleFriendRequestRemoved);
        OnlineEventDispatcher.O.M(FriendRequestSentEvent.class, OnlineConnectionManager::handleFriendRequestSent);
        OnlineEventDispatcher.O.M(GroupChatMessageEvent.class, OnlineConnectionManager::handleGroupChatMessage);
        Consumer<PartyState> partyConsumer = OnlineConnectionManager::setCurrentPartyIfAbsent;
        OnlineEventDispatcher.O.M(GroupCreatedEvent.class, event -> OnlineConnectionManager.forwardCreatedParty(partyConsumer, event));
        OnlineEventDispatcher.O.M(GroupInviteAcceptedEvent.class, event -> OnlineConnectionManager.forwardAcceptedParty(partyConsumer, event));
        Runnable clearPartyState = OnlineConnectionManager::clearPartyState;
        OnlineEventDispatcher.O.M(GroupDeletedEvent.class, event -> OnlineConnectionManager.handleGroupDeleted(clearPartyState, event));
        OnlineEventDispatcher.O.M(GroupLeftEvent.class, event -> OnlineConnectionManager.handleGroupLeft(clearPartyState, event));
        OnlineEventDispatcher.O.M(PartyInviteReceivedEvent.class, OnlineConnectionManager::handlePartyInviteReceived);
        OnlineEventDispatcher.O.M(FriendRequestEvent.class, OnlineConnectionManager::handleFriendRequestEvent);
        OnlineEventDispatcher.O.M(GroupInviteSentEvent.class, OnlineConnectionManager::handleGroupInviteSent);
        OnlineEventDispatcher.O.M(PartyInviteRemovedEvent.class, OnlineConnectionManager::handlePartyInviteRemoved);
        OnlineEventDispatcher.O.M(PartyMemberUpdateEvent.class, event -> OnlineConnectionManager.handlePartyMemberUpdate(clearPartyState, event));
        OnlineEventDispatcher.O.M(PartyLeaderChangedEvent.class, OnlineConnectionManager::handlePartyLeaderChanged);
        OnlineEventDispatcher.O.M(FriendChatMessageEvent.class, OnlineConnectionManager::handleFriendChatMessage);
        OnlineEventDispatcher.O.M(GroupOptionUpdatedEvent.class, OnlineConnectionManager::handleGroupOptionUpdated);
        OnlineEventDispatcher.O.M(FriendMinecraftProfileUpdateEvent.class, OnlineConnectionManager::handleFriendMinecraftProfileUpdate);
        OnlineEventDispatcher.O.M(FriendVisibilityUpdateEvent.class, OnlineConnectionManager::handleFriendVisibilityUpdate);
        OnlineEventDispatcher.O.M(UserDisplayNameChangedEvent.class, OnlineConnectionManager::handleUserDisplayNameChanged);
        OnlineEventDispatcher.O.M(FriendServerAddressEvent.class, OnlineConnectionManager::handleFriendServerAddress);
    }

    private void handleAuthenticationSuccess(AuthenticationResponsePacket authenticationResponsePacket) {
        this.reconnectAttemptCount = 0;
        ClientSettings.getFrame(OnlineFriendsFrame.class).closeRegistrationPopup();
        this.setConnectionState(OnlineConnectionState.ONLINE);
        this.hasConnectedSuccessfully = true;
    }

    private void handleFriendModelUpdate(FriendModelUpdateEvent friendModelUpdateEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getOrCreateFriend(friendModelUpdateEvent.q().getUserId(), () -> OnlineConnectionManager.createFriendFromModelUpdate(friendModelUpdateEvent));
        onlineFriend.updateFrom(friendModelUpdateEvent.q());
        Zeck.INSTANCE.getOnlineFriendManager().addFriend(onlineFriend);
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().removeRequestsForFriend(onlineFriend);
        Boolean syncWithFriends = this.getSettings().getPayload().getFriendStates().get(onlineFriend.getUser().getId());
        if (syncWithFriends != null) {
            onlineFriend.setSyncWithFriends(syncWithFriends);
        }
        OnlineFriendUiHelper.refreshFriendLists();
    }

    public OnlineConnectionManager() {
        this.accountState = OnlineAccountState.CONNECTING;
        this.friendRequestNotificationTimer = new TimerUtil();
        this.settings = new OnlineSettings();
        this.globalSettingsController = new GlobalSettingsController();
    }

    private static void handleFriendPresenceState(FriendPresenceStateEvent friendPresenceStateEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineFriendManager().getByUser(friendPresenceStateEvent.f());
        if (onlineFriend == null) {
            return;
        }
        onlineFriend.setStatus(OnlineStatus.fromPresenceState(friendPresenceStateEvent.O()));
        OnlineFriendUiHelper.refreshFriendLists();
    }

    private static OnlineFriend createFriendFromPartyMemberUpdate(PartyMemberUpdateEvent partyMemberUpdateEvent) {
        return new OnlineFriend(partyMemberUpdateEvent.S());
    }

    static {
        JOINED_PARTY_SUFFIX = "joined the party";
        INSTANCE = new OnlineConnectionManager();
    }

    private static void handleFriendRequestRemoved(FriendRequestRemovedEvent friendRequestRemovedEvent) {
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().removeRequestById(friendRequestRemovedEvent.v());
    }

    private static void handleInitialOnlineFriendState(InitialOnlineFriendStateEvent initialOnlineFriendStateEvent) {
        Zeck.INSTANCE.getOnlineManager().clearOnlineState();
        ZeusClient zeusClient = ZeusConnectionManager.T().u();
        Zeck.INSTANCE.getOnlineManager().getLocalFriend().setDisplayName(zeusClient.i().getDisplayName());
        for (FriendModel friendModel : initialOnlineFriendStateEvent.q()) {
            new FriendModelUpdateEvent(zeusClient, friendModel).u();
        }
        for (FriendRequestModel friendRequestModel : initialOnlineFriendStateEvent.z()) {
            new FriendRequestReceivedEvent(zeusClient, friendRequestModel).u();
        }
        for (FriendRequestModel friendRequestModel : initialOnlineFriendStateEvent.Z()) {
            new FriendRequestSentEvent(zeusClient, friendRequestModel).u();
        }
    }

    private static void clearPartyState() {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        Zeck.INSTANCE.getOnlineManager().getPartyManager().setCurrentParty(null);
        Zeck.INSTANCE.getOnlineManager().getLocalFriend().setGroupRole(-1);
        for (OnlineFriend onlineFriend : Zeck.INSTANCE.getOnlineManager().getFriendCache().getFriends()) {
            onlineFriend.setGroupRole(-1);
        }
    }

    private static void handleFriendVisibilityUpdate(FriendVisibilityUpdateEvent friendVisibilityUpdateEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getFriend(friendVisibilityUpdateEvent.N());
        if (onlineFriend != null) {
            onlineFriend.setVisible(friendVisibilityUpdateEvent.q());
        }
    }

    private static void handleFriendChatMessage(FriendChatMessageEvent friendChatMessageEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        OnlineFriend onlineFriend = partyState.findMember(friendChatMessageEvent.U());
        if (onlineFriend == null) {
            return;
        }
        PartyMemberTextStatusComponent partyMemberTextStatusComponent = new PartyMemberTextStatusComponent(friendChatMessageEvent.g());
        if (friendChatMessageEvent.U().equals(Zeck.INSTANCE.getOnlineManager().getLocalFriend().getUser())) {
            partyState.addChatRow(new PartyMemberRow(Zeck.INSTANCE.getOnlineManager().getLocalFriend(), partyMemberTextStatusComponent));
        } else {
            partyState.addChatRow(new PartyMemberRow(onlineFriend, partyMemberTextStatusComponent));
        }
    }

    private static void handleFriendRemoved(FriendRemovedEvent friendRemovedEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineFriendManager().getByUser(friendRemovedEvent.f());
        if (onlineFriend == null) {
            return;
        }
        Zeck.INSTANCE.getFriendManager().removeFriend(onlineFriend.getExternalFriend());
        Zeck.INSTANCE.getOnlineFriendManager().removeFriend(onlineFriend);
    }

    private static void handleGroupLeft(Runnable clearPartyState, GroupLeftEvent groupLeftEvent) {
        clearPartyState.run();
    }

    private static void handleFriendRequestSent(FriendRequestSentEvent friendRequestSentEvent) {
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().addRequest(new OutgoingFriendRequest(friendRequestSentEvent.q()));
    }

    public boolean isManualDisconnectRequested() {
        return this.manualDisconnectRequested;
    }

    private static void handleUserDisplayNameChanged(UserDisplayNameChangedEvent userDisplayNameChangedEvent) {
        OnlineFriend onlineFriend;
        if (userDisplayNameChangedEvent.R() == Zeck.INSTANCE.getOnlineManager().getLocalFriend().getUser().getId()) {
            Zeck.INSTANCE.getOnlineManager().getLocalFriend().setDisplayName(userDisplayNameChangedEvent.v());
        }
        if ((onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getFriend(userDisplayNameChangedEvent.R())) != null) {
            onlineFriend.setDisplayName(userDisplayNameChangedEvent.v());
        }
    }

    public void setDisconnectReason(@Nullable OnlineDisconnectReason onlineDisconnectReason) {
        this.disconnectReason = onlineDisconnectReason;
    }

    private static void handleFriendMinecraftProfileUpdate(FriendMinecraftProfileUpdateEvent friendMinecraftProfileUpdateEvent) {
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getFriend(friendMinecraftProfileUpdateEvent.b());
        if (onlineFriend != null) {
            onlineFriend.updateMinecraftProfile(friendMinecraftProfileUpdateEvent.h(), friendMinecraftProfileUpdateEvent.b$src$Ljava_lang_String_$171yzxt());
        }
    }

    private void handleTransportConnected() {
        if (!this.hasConnectedSuccessfully) {
            this.friendRequestNotificationTimer.reset();
        }
        this.authenticate();
    }

    public boolean hasConnectedSuccessfully() {
        return this.hasConnectedSuccessfully;
    }

    public TimerUtil getFriendRequestNotificationTimer() {
        return this.friendRequestNotificationTimer;
    }

    private static void setCurrentPartyIfAbsent(PartyState partyState) {
        PartyState currentParty = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (currentParty != null) {
            return;
        }
        LocalOnlineFriend localOnlineFriend = Zeck.INSTANCE.getOnlineManager().getLocalFriend();
        OnlineFriend onlineFriend = partyState.findMember(localOnlineFriend.getUser());
        if (onlineFriend != null) {
            localOnlineFriend.setGroupRole(onlineFriend.getGroupRole());
        }
        Zeck.INSTANCE.getOnlineManager().getPartyManager().setCurrentParty(partyState);
    }

    public void connect() {
        if (!this.connectionState.isOfflineState()) {
            return;
        }
        this.setDisconnectReason(null);
        this.setConnectionState(OnlineConnectionState.CONNECTING);
        if (this.connectionThread != null) {
            try {
                this.connectionThread.interrupt();
                this.connectionThread = null;
            }
            catch (Throwable throwable) {
                Zeck.logThrowable(throwable);
            }
        }
        AtomicReference<Thread> connectionThreadReference = new AtomicReference<Thread>();
        Thread thread = new Thread(() -> this.runConnectionAttempt(connectionThreadReference));
        connectionThreadReference.set(thread);
        thread.start();
        this.connectionThread = thread;
    }

    private static void handlePartyMemberUpdate(Runnable clearPartyState, PartyMemberUpdateEvent partyMemberUpdateEvent) {
        PartyState partyState = Zeck.INSTANCE.getOnlineManager().getPartyManager().getCurrentParty();
        if (partyState == null) {
            return;
        }
        OnlineFriend onlineFriend = Zeck.INSTANCE.getOnlineManager().getFriendCache().getOrCreateFriend(partyMemberUpdateEvent.S().getUserId(), () -> OnlineConnectionManager.createFriendFromPartyMemberUpdate(partyMemberUpdateEvent));
        if (partyMemberUpdateEvent.q() == PartyMemberAction.ADD) {
            partyState.removeInvitedUser(onlineFriend);
            partyState.addMember(onlineFriend);
            onlineFriend.setGroupRole(partyMemberUpdateEvent.S().getGroupRole());
            Zeck.INSTANCE.getNotificationManager().show(onlineFriend.getDisplayName() + " " + NotificationText.localize(JOINED_PARTY_SUFFIX), "", NotificationType.FRIENDS_PARTY_GENERAL, 3000L);
        } else {
            if (onlineFriend.equals(Zeck.INSTANCE.getOnlineManager().getLocalFriend())) {
                clearPartyState.run();
            } else {
                partyState.removeMember(onlineFriend);
            }
            onlineFriend.setGroupRole(-1);
        }
    }

    public void setConnectionState(OnlineConnectionState onlineConnectionState) {
        if (onlineConnectionState == OnlineConnectionState.OFFLINE && this.connectionState != onlineConnectionState) {
            Zeck.INSTANCE.getOnlineManager().clearOnlineState();
            ClientSettings.getFrame(OnlineFriendsFrame.class).refreshOnlineData();
        }
        this.connectionState = onlineConnectionState;
        ClientSettings.UI_EXECUTOR.execute(() -> OnlineConnectionManager.updateConnectionStateUi(onlineConnectionState));
    }

    public void initialize() throws Exception {
        if (this.initializationStarted) {
            return;
        }
        this.initializationStarted = true;
        this.setupListeners();
        this.setAccountState(OnlineAccountState.CONNECTING);
        Runnable initializationFailureHandler = this::handleInitializationFailure;
        this.globalSettingsController.load();
        try {
            AccountEntitlements accountEntitlements = Zeck.INSTANCE.getAccountInfo().getEntitlements();
            boolean licensed = accountEntitlements.isLicensed();
            boolean registered = accountEntitlements.isRegistered();
            boolean banned = accountEntitlements.isBanned();
            if (banned) {
                this.setAccountState(OnlineAccountState.BANNED);
            } else if (registered) {
                this.setAccountState(OnlineAccountState.REGISTERED);
                this.settings.initialize();
                if (this.settings.getAutoLogin().getEffectiveValue().booleanValue()) {
                    this.connect();
                } else {
                    ClientSettings.getFrame(OnlineFriendsFrame.class).getModeToggle().setLeftSelected(false);
                }
            } else {
                this.setAccountState(OnlineAccountState.UNREGISTERED);
                ClientSettings.getFrame(OnlineFriendsFrame.class).closeRegistrationIfOpen();
                ClientSettings.getFrame(OnlineFriendsFrame.class).switchToMinecraftFriends();
            }
        }
        catch (Throwable throwable) {
            // 离线时初始化会因缺少账号信息而失败：记录原因后按离线处理
            Zeck.logThrowable(throwable);
            initializationFailureHandler.run();
        }
    }

    private static Throwable passthroughThrowable(Throwable throwable) {
        return throwable;
    }

    public boolean isCurrentUser(@Nullable PublicProfileUser publicProfileUser) {
        long currentUserId = Zeck.INSTANCE.getAccountInfo().getUserId();
        return publicProfileUser != null && currentUserId != -1L && currentUserId == publicProfileUser.getUserId();
    }
}
