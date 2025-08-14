package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.appsflyer.internal.AFb1iSDK;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

public final class AFb1lSDK implements AFb1iSDK {
    @NotNull
    private final Executor AFInAppEventType;
    @NotNull
    private final AFf1rSDK AFKeystoreWrapper;
    @NotNull
    private final AFb1sSDK valueOf;
    private AFb1jSDK values;

    public AFb1lSDK(@NotNull Executor executor, @NotNull AFb1sSDK aFb1sSDK, @NotNull AFf1rSDK aFf1rSDK) {
        this.AFInAppEventType = executor;
        this.valueOf = aFb1sSDK;
        this.AFKeystoreWrapper = aFf1rSDK;
    }

    public final boolean AFKeystoreWrapper() {
        return this.values != null;
    }

    public final void valueOf(@NotNull Context context, @NotNull AFb1iSDK.AFa1vSDK aFa1vSDK) {
        if (this.values != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.values);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
        }
        this.values = null;
        AFb1jSDK aFb1jSDK = new AFb1jSDK(this.AFInAppEventType, this.valueOf, this.AFKeystoreWrapper, aFa1vSDK);
        this.values = aFb1jSDK;
        if (context instanceof Activity) {
            aFb1jSDK.onActivityResumed((Activity) context);
        }
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 != null) {
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(this.values);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }

    public final void AFKeystoreWrapper(@NotNull Context context) {
        AFb1iSDK.AFa1vSDK aFa1vSDK;
        AFb1jSDK aFb1jSDK = this.values;
        if (aFb1jSDK != null && (aFa1vSDK = aFb1jSDK.valueOf) != null) {
            aFa1vSDK.AFInAppEventType(context);
        }
    }
}
