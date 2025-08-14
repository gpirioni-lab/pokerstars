package com.urbanairship.push;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.SimpleActivityListener;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.push.notifications.NotificationChannelRegistry;

class f implements PermissionDelegate {

    /* renamed from: a  reason: collision with root package name */
    private final String f37600a;

    /* renamed from: b  reason: collision with root package name */
    private final PreferenceDataStore f37601b;

    /* renamed from: c  reason: collision with root package name */
    private final NotificationChannelRegistry f37602c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final AirshipNotificationManager f37603d;

    /* renamed from: e  reason: collision with root package name */
    private final c f37604e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final ActivityMonitor f37605f;

    class a extends SimpleActivityListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f37606a;

        a(androidx.core.util.a aVar) {
            this.f37606a = aVar;
        }

        public void onActivityResumed(@NonNull Activity activity) {
            if (f.this.f37603d.areNotificationsEnabled()) {
                this.f37606a.accept(PermissionRequestResult.granted());
            } else {
                this.f37606a.accept(PermissionRequestResult.denied(false));
            }
            f.this.f37605f.removeActivityListener(this);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f37608a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.urbanairship.push.AirshipNotificationManager$PromptSupport[] r0 = com.urbanairship.push.AirshipNotificationManager.PromptSupport.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f37608a = r0
                com.urbanairship.push.AirshipNotificationManager$PromptSupport r1 = com.urbanairship.push.AirshipNotificationManager.PromptSupport.COMPAT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f37608a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.urbanairship.push.AirshipNotificationManager$PromptSupport r1 = com.urbanairship.push.AirshipNotificationManager.PromptSupport.SUPPORTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f37608a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.urbanairship.push.AirshipNotificationManager$PromptSupport r1 = com.urbanairship.push.AirshipNotificationManager.PromptSupport.NOT_SUPPORTED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.push.f.b.<clinit>():void");
        }
    }

    interface c {
        void a(@NonNull Context context, @NonNull String str, @Nullable androidx.core.util.a<PermissionRequestResult> aVar);
    }

    f(@NonNull String str, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipNotificationManager airshipNotificationManager, @NonNull NotificationChannelRegistry notificationChannelRegistry, @NonNull ActivityMonitor activityMonitor) {
        this(str, preferenceDataStore, airshipNotificationManager, notificationChannelRegistry, activityMonitor, new e());
    }

    public void checkPermissionStatus(@NonNull Context context, @NonNull androidx.core.util.a<PermissionStatus> aVar) {
        PermissionStatus permissionStatus;
        if (this.f37603d.areNotificationsEnabled()) {
            permissionStatus = PermissionStatus.GRANTED;
        } else {
            int i10 = b.f37608a[this.f37603d.getPromptSupport().ordinal()];
            if (i10 != 1 && i10 != 2) {
                permissionStatus = PermissionStatus.DENIED;
            } else if (this.f37601b.getBoolean("NotificationsPermissionDelegate.prompted", false)) {
                permissionStatus = PermissionStatus.DENIED;
            } else {
                permissionStatus = PermissionStatus.NOT_DETERMINED;
            }
        }
        aVar.accept(permissionStatus);
    }

    public void requestPermission(@NonNull Context context, @NonNull androidx.core.util.a<PermissionRequestResult> aVar) {
        if (this.f37603d.areNotificationsEnabled()) {
            aVar.accept(PermissionRequestResult.granted());
            return;
        }
        int i10 = b.f37608a[this.f37603d.getPromptSupport().ordinal()];
        if (i10 == 1) {
            this.f37601b.put("NotificationsPermissionDelegate.prompted", true);
            if (!this.f37603d.areChannelsCreated()) {
                this.f37602c.getNotificationChannel(this.f37600a);
                this.f37605f.addActivityListener(new a(aVar));
                return;
            }
            aVar.accept(PermissionRequestResult.denied(true));
        } else if (i10 == 2) {
            this.f37601b.put("NotificationsPermissionDelegate.prompted", true);
            this.f37604e.a(context, "android.permission.POST_NOTIFICATIONS", aVar);
        } else if (i10 == 3) {
            aVar.accept(PermissionRequestResult.denied(true));
        }
    }

    @VisibleForTesting
    f(@NonNull String str, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipNotificationManager airshipNotificationManager, @NonNull NotificationChannelRegistry notificationChannelRegistry, @NonNull ActivityMonitor activityMonitor, @NonNull c cVar) {
        this.f37600a = str;
        this.f37601b = preferenceDataStore;
        this.f37603d = airshipNotificationManager;
        this.f37602c = notificationChannelRegistry;
        this.f37605f = activityMonitor;
        this.f37604e = cVar;
    }
}
