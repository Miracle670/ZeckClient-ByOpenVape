package gg.zeck.module.world.cheststeal;

import gg.zeck.Zeck;
import gg.zeck.mapping.mappings.MTextComponentTranslation;
import gg.zeck.unmap.TextComponentBase;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.TextComponent;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class ChestStealInventoryState
extends TextComponentBase {
    private static final String UNSUPPORTED_MESSAGE = "This method is available on 1.20.6 and later.";

    public static ChestStealInventoryState createTranslation(String translationKey, Object ... formatArguments) {
        return new ChestStealInventoryState(MTextComponentTranslation.B(ChestStealInventoryState.zeckInstance.getMappings().D_, translationKey, formatArguments));
    }

    public String getTranslationKey() {
        if (ForgeVersion.MC_1_16_5.v()) {
            Zeck.notifyNativeStackTrace();
        }
        return MTextComponentTranslation.C(ChestStealInventoryState.zeckInstance.getMappings().D_, this.getObject());
    }

    public String getFallback() {
        if (ForgeVersion.MC_1_20_6.v()) {
            Zeck.notifyNativeStackTrace();
        }
        return MTextComponentTranslation.a(ChestStealInventoryState.zeckInstance.getMappings().D_, this.getObject());
    }

    public static ChestStealInventoryState createTranslationWithFallback(String translationKey, @Nullable String fallback, Object[] formatArguments) {
        if (ForgeVersion.MC_1_20_6.v()) {
            Zeck.notifyNativeStackTrace();
            throw new UnsupportedOperationException(UNSUPPORTED_MESSAGE);
        }
        return new ChestStealInventoryState(MTextComponentTranslation.k(ChestStealInventoryState.zeckInstance.getMappings().D_, translationKey, fallback, formatArguments));
    }

    @Override
    public String getFormattedText() {
        if (ForgeVersion.MC_1_20_6.d()) {
            TextComponent textComponent = TextComponent.p(this.I);
            return textComponent.getFormattedText();
        }
        return super.getFormattedText();
    }

    public Object[] getFormatArguments() {
        if (ForgeVersion.MC_1_16_5.v()) {
            Zeck.notifyNativeStackTrace();
        }
        return MTextComponentTranslation.x(ChestStealInventoryState.zeckInstance.getMappings().D_, this.getObject());
    }

    public ChestStealInventoryState(Object component) {
        super(component);
    }

    public List<?> getSiblings() {
        return ChestStealInventoryState.zeckInstance.getMappings().D_.k(this.getObject());
    }
}

