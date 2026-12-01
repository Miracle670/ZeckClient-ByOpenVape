package gg.zeck.module.world.fakelag;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventPacketSend;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.module.Mod;
import gg.zeck.module.SubModule;
import gg.zeck.module.world.FakeLag;
import gg.zeck.utils.SleepUtil;
import gg.zeck.utils.network.PacketDispatchTask;
import gg.zeck.utils.network.ImmediateResponsePackets;
import gg.zeck.utils.network.TimedPacketDispatchTask;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.Packet;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class FakeLagDelayedPacketMode
extends SubModule<FakeLag> {
    private final Queue<TimedPacketDispatchTask> pendingPackets = new ConcurrentLinkedQueue<TimedPacketDispatchTask>();
    private boolean flushing = false;

    @Override
    public void onBeforeDisable() {
        this.flushing = true;
        this.flush(true);
    }

    private void flush(boolean force) {
        TimedPacketDispatchTask pendingPacket;
        while ((pendingPacket = this.pendingPackets.peek()) != null && (pendingPacket.j(((Double)((FakeLag)this.getParent()).delay.getValue()).longValue()) || force)) {
            this.pendingPackets.poll().z().t();
        }
    }


    public FakeLagDelayedPacketMode(Mod parent, String name) {
        super(parent, name);
    }

    @Override
    public String getDetailedSuffix() {
        return "Latency " + ((FakeLag)this.getParent()).delay.getDisplayValue() + "ms";
    }

    @Override
    public void onDisable() {
        this.flushing = false;
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onPacketSend(EventPacketSend eventPacketSend) {
        if (Minecraft.thePlayer().isNull() || Minecraft.theWorld().isNull()) {
            this.flush(false);
            return;
        }
        if (eventPacketSend.isCanceled()) {
            this.flush(true);
            return;
        }
        // KeepAlive/pong 这类应答包绝不能延迟：服务端会记 skipped，累积触发反作弊判定。
        // 先把已经攒下的包按原逻辑放出去，再让本次应答立即通过（不取消事件）。
        if (ImmediateResponsePackets.isImmediateResponse(eventPacketSend.getPacket())) {
            this.flush(false);
            return;
        }
        if (this.flushing) {
            while (this.flushing) {
                SleepUtil.sleep(50L);
            }
            return;
        }
        this.flush(false);
        this.pendingPackets.add(new TimedPacketDispatchTask(new PacketDispatchTask(eventPacketSend.getPacket(), true, eventPacketSend.getNetworkManager()), null));
        eventPacketSend.setCancelled(true);
    }
}

