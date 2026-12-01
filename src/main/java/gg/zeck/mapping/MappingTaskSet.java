package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.MappingTask;
import gg.zeck.notification.NotificationType;
import java.util.ArrayList;
import java.util.List;

public class MappingTaskSet {
    protected List<MappingTask> D = new ArrayList<MappingTask>();

    public void d() {
        int n = 0;
        for (MappingTask mappingTask : this.D) {
            ++n;
            if (mappingTask.isApplied()) continue;
            int n2 = 0;
            String phase = "prepare";
            try {
                mappingTask.prepare();
                phase = "transform";
                mappingTask.transform();
                phase = "serialize";
                mappingTask.serialize();
                phase = "commit";
                n2 = mappingTask.commit();
            }
            catch (Throwable throwable) {
                n2 = -1;
                Zeck.debugLog("Mapping task " + n + " failed during " + phase
                    + ": " + mappingTask.getClass().getName()
                    + " -> " + MappingTaskSet.targetName(mappingTask));
                Zeck.logThrowable(throwable);
            }
            if (n2 == 0) continue;
            String string = n2 + " " + n;
            if (n2 != -1) {
                Zeck.debugLog("Mapping task " + n + " commit returned " + n2
                    + ": " + mappingTask.getClass().getName()
                    + " -> " + MappingTaskSet.targetName(mappingTask));
            }
            if (Zeck.INSTANCE.getNotificationManager() == null) continue;
            gg.zeck.ui.font.FontOption fontSelector = Zeck.INSTANCE.getFontSelector().W();
            String errorTitle = fontSelector.s("Error with injection");
            String errorDescription = fontSelector.s("Please report to support") + ":\n"
                    + fontSelector.s("Error code") + " " + string + "\n\n"
                    + fontSelector.s("Some features may not function");
            Zeck.INSTANCE.getNotificationManager().show(errorTitle, errorDescription, NotificationType.ALERT, 30000L, true);
        }
    }

    private static String targetName(MappingTask mappingTask) {
        Class targetClass = mappingTask.getTargetClass();
        return targetClass == null ? "<null>" : targetClass.getName();
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    public void C() {
        for (MappingTask mappingTask : this.D) {
            mappingTask.rollback();
        }
    }
}
