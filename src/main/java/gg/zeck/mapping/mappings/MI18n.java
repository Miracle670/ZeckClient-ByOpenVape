package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.utils.TimerUtil;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MI18n
extends Mapping {
    private final MappingField languageField;
    private final MappingMethod formatMethod;


    public MI18n() {
        this(TimerUtil.p());
    }

    private MI18n(String timerState) {
        super(MappedClasses.Vm);
        if (ForgeVersion.MC_1_16_5.d()) {
            this.languageField = this.registerStaticField("field_239501_a_", true, MappedClasses.Fn);
        } else {
            this.languageField = this.registerStaticField("i18nLocale", true, MappedClasses.Fn);
        }
        this.formatMethod = this.registerStaticMethod("format", true, String.class, String.class, Object[].class);
    }

    public String format(String translationKey, Object ... arguments) {
        return (String)this.formatMethod.invokeObject(null, translationKey, arguments);
    }

    public Object getLanguage() {
        return this.languageField.getObject(null);
    }
}
