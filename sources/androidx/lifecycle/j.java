package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import org.jetbrains.annotations.NotNull;

public class j implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
    }

    public void onActivityPaused(@NotNull Activity activity) {
    }

    public void onActivityResumed(@NotNull Activity activity) {
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
    }

    public void onActivityStarted(@NotNull Activity activity) {
    }

    public void onActivityStopped(@NotNull Activity activity) {
    }
}
