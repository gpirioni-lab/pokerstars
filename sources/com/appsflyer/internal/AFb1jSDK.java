package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFb1iSDK;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

final class AFb1jSDK implements Application.ActivityLifecycleCallbacks {
    @NotNull
    private final AFf1rSDK AFInAppEventParameterName;
    /* access modifiers changed from: package-private */
    public boolean AFInAppEventType;
    @NotNull
    private final AFb1sSDK AFKeystoreWrapper;
    /* access modifiers changed from: private */
    public boolean afDebugLog;
    @NotNull
    final AFb1iSDK.AFa1vSDK valueOf;
    @NotNull
    private final Executor values;

    public static final class AFa1ySDK extends TimerTask {
        private /* synthetic */ AFb1jSDK AFKeystoreWrapper;
        private /* synthetic */ Context values;

        AFa1ySDK(AFb1jSDK aFb1jSDK, Context context) {
            this.AFKeystoreWrapper = aFb1jSDK;
            this.values = context;
        }

        public final void run() {
            if (this.AFKeystoreWrapper.AFInAppEventType && this.AFKeystoreWrapper.afDebugLog) {
                AFb1jSDK aFb1jSDK = this.AFKeystoreWrapper;
                aFb1jSDK.AFInAppEventType = false;
                try {
                    aFb1jSDK.valueOf.AFInAppEventType(this.values);
                } catch (Exception e10) {
                    AFLogger.afErrorLog("Listener threw exception! ", e10);
                }
            }
        }
    }

    public AFb1jSDK(@NotNull Executor executor, @NotNull AFb1sSDK aFb1sSDK, @NotNull AFf1rSDK aFf1rSDK, @NotNull AFb1iSDK.AFa1vSDK aFa1vSDK) {
        this.values = executor;
        this.AFKeystoreWrapper = aFb1sSDK;
        this.AFInAppEventParameterName = aFf1rSDK;
        this.valueOf = aFa1vSDK;
    }

    /* access modifiers changed from: private */
    public static final void AFInAppEventType(AFb1jSDK aFb1jSDK, Activity activity) {
        Uri uri;
        AFb1sSDK aFb1sSDK = aFb1jSDK.AFKeystoreWrapper;
        Intent intent = activity.getIntent();
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
            uri = null;
        } else {
            uri = intent.getData();
        }
        if (!(uri == null || intent == AFb1sSDK.values)) {
            AFb1sSDK.values = intent;
        }
        aFb1jSDK.AFInAppEventParameterName.values(activity);
    }

    public final void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
        this.values.execute(new i(this, activity));
    }

    public final void onActivityDestroyed(@NotNull Activity activity) {
    }

    public final void onActivityPaused(@NotNull Activity activity) {
        this.values.execute(new j(this, activity));
    }

    public final void onActivityResumed(@NotNull Activity activity) {
        this.values.execute(new h(this, activity));
    }

    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
    }

    public final void onActivityStarted(@NotNull Activity activity) {
    }

    public final void onActivityStopped(@NotNull Activity activity) {
    }

    /* access modifiers changed from: private */
    public static final void AFKeystoreWrapper(AFb1jSDK aFb1jSDK, Activity activity) {
        aFb1jSDK.afDebugLog = true;
        Context applicationContext = activity.getApplicationContext();
        try {
            Timer timer = new Timer();
            AFa1ySDK aFa1ySDK = new AFa1ySDK(aFb1jSDK, applicationContext);
            AFb1iSDK.AFa1xSDK aFa1xSDK = AFb1iSDK.AFa1xSDK;
            timer.schedule(aFa1ySDK, AFb1iSDK.AFa1xSDK.AFKeystoreWrapper());
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Background task failed with a throwable: ", th2);
        }
    }

    /* access modifiers changed from: private */
    public static final void values(AFb1jSDK aFb1jSDK, Activity activity) {
        if (!aFb1jSDK.AFInAppEventType) {
            try {
                aFb1jSDK.valueOf.AFInAppEventType(activity);
            } catch (Exception e10) {
                AFLogger.afErrorLog("Listener thrown an exception: ", e10, true);
            }
        }
        aFb1jSDK.afDebugLog = false;
        aFb1jSDK.AFInAppEventType = true;
    }
}
