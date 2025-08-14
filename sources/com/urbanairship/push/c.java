package com.urbanairship.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import androidx.core.app.e1;
import com.urbanairship.Autopilot;
import com.urbanairship.Predicate;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionRunRequest;
import com.urbanairship.actions.ActionValue;
import com.urbanairship.analytics.PushArrivedEvent;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.json.JsonMap;
import com.urbanairship.modules.accengage.AccengageNotificationHandler;
import com.urbanairship.push.notifications.NotificationArguments;
import com.urbanairship.push.notifications.NotificationChannelCompat;
import com.urbanairship.push.notifications.NotificationChannelUtils;
import com.urbanairship.push.notifications.NotificationProvider;
import com.urbanairship.push.notifications.NotificationResult;
import com.urbanairship.remotedata.RemoteData;
import com.urbanairship.util.Checks;
import com.urbanairship.util.PendingIntentCompat;
import java.util.Map;
import java.util.UUID;

class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final Context f37569a;

    /* renamed from: b  reason: collision with root package name */
    private final PushMessage f37570b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37571c;

    /* renamed from: d  reason: collision with root package name */
    private final e1 f37572d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f37573e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f37574f;

    /* renamed from: g  reason: collision with root package name */
    private final JobDispatcher f37575g;

    /* renamed from: h  reason: collision with root package name */
    private final ActivityMonitor f37576h;

    static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Context f37577a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public PushMessage f37578b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f37579c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f37580d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f37581e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public e1 f37582f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public JobDispatcher f37583g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public ActivityMonitor f37584h;

        b(@NonNull Context context) {
            this.f37577a = context.getApplicationContext();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public c i() {
            Checks.checkNotNull(this.f37579c, "Provider class missing");
            Checks.checkNotNull(this.f37578b, "Push Message missing");
            return new c(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public b j(boolean z10) {
            this.f37580d = z10;
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public b k(@NonNull PushMessage pushMessage) {
            this.f37578b = pushMessage;
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public b l(boolean z10) {
            this.f37581e = z10;
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public b m(@NonNull String str) {
            this.f37579c = str;
            return this;
        }
    }

    private void a(@NonNull UAirship uAirship, @NonNull Notification notification) {
        if (!uAirship.getPushManager().isVibrateEnabled() || uAirship.getPushManager().isInQuietTime()) {
            notification.vibrate = null;
            notification.defaults &= -3;
        }
        if (!uAirship.getPushManager().isSoundEnabled() || uAirship.getPushManager().isInQuietTime()) {
            notification.sound = null;
            notification.defaults &= -2;
        }
    }

    private boolean b(UAirship uAirship, String str) {
        PushProvider pushProvider = uAirship.getPushManager().getPushProvider();
        if (pushProvider == null || !pushProvider.getClass().toString().equals(str)) {
            UALog.e("Received message callback from unexpected provider %s. Ignoring.", str);
            return false;
        } else if (!pushProvider.isAvailable(this.f37569a)) {
            UALog.e("Received message callback when provider is unavailable. Ignoring.", new Object[0]);
            return false;
        } else if (uAirship.getPushManager().isPushAvailable() && uAirship.getPushManager().isPushEnabled()) {
            return true;
        } else {
            UALog.e("Received message when push is disabled. Ignoring.", new Object[0]);
            return false;
        }
    }

    @Nullable
    private NotificationChannelCompat c(@NonNull UAirship uAirship, @NonNull Notification notification, @NonNull NotificationArguments notificationArguments) {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            str = a0.a(notification);
        } else {
            str = notificationArguments.getNotificationChannelId();
        }
        if (str != null) {
            return uAirship.getPushManager().getNotificationChannelRegistry().getNotificationChannelSync(str);
        }
        return null;
    }

    @Nullable
    private NotificationProvider d(UAirship uAirship) {
        AccengageNotificationHandler accengageNotificationHandler;
        if (this.f37570b.isAirshipPush()) {
            return uAirship.getPushManager().getNotificationProvider();
        }
        if (!this.f37570b.isAccengageVisiblePush() || (accengageNotificationHandler = uAirship.getAccengageNotificationHandler()) == null) {
            return null;
        }
        return accengageNotificationHandler.getNotificationProvider();
    }

    private boolean e(@NonNull Notification notification, @NonNull NotificationArguments notificationArguments) {
        String notificationTag = notificationArguments.getNotificationTag();
        int notificationId = notificationArguments.getNotificationId();
        Intent putExtra = new Intent(this.f37569a, NotificationProxyActivity.class).setAction(PushManager.ACTION_NOTIFICATION_RESPONSE).addCategory(UUID.randomUUID().toString()).putExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE, notificationArguments.getMessage().getPushBundle()).addFlags(268435456).putExtra(PushManager.EXTRA_NOTIFICATION_ID, notificationArguments.getNotificationId()).putExtra(PushManager.EXTRA_NOTIFICATION_TAG, notificationArguments.getNotificationTag());
        PendingIntent pendingIntent = notification.contentIntent;
        if (pendingIntent != null) {
            putExtra.putExtra(PushManager.EXTRA_NOTIFICATION_CONTENT_INTENT, pendingIntent);
        }
        Intent putExtra2 = new Intent(this.f37569a, NotificationProxyReceiver.class).setAction(PushManager.ACTION_NOTIFICATION_DISMISSED).addCategory(UUID.randomUUID().toString()).putExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE, notificationArguments.getMessage().getPushBundle()).putExtra(PushManager.EXTRA_NOTIFICATION_ID, notificationArguments.getNotificationId()).putExtra(PushManager.EXTRA_NOTIFICATION_TAG, notificationArguments.getNotificationTag());
        PendingIntent pendingIntent2 = notification.deleteIntent;
        if (pendingIntent2 != null) {
            putExtra2.putExtra(PushManager.EXTRA_NOTIFICATION_DELETE_INTENT, pendingIntent2);
        }
        notification.contentIntent = PendingIntentCompat.getActivity(this.f37569a, 0, putExtra, 0);
        notification.deleteIntent = PendingIntentCompat.getBroadcast(this.f37569a, 0, putExtra2, 0);
        UALog.i("Posting notification: %s id: %s tag: %s", notification, Integer.valueOf(notificationId), notificationTag);
        try {
            this.f37572d.k(notificationTag, notificationId, notification);
            return true;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to post notification.", new Object[0]);
            return false;
        }
    }

    private void f(UAirship uAirship) {
        NotificationResult notificationResult;
        if (!uAirship.getPushManager().isOptIn()) {
            UALog.i("User notifications opted out. Unable to display notification for message: %s", this.f37570b);
            g(uAirship, this.f37570b, false);
            return;
        }
        if (this.f37576h.isAppForegrounded()) {
            if (!this.f37570b.isForegroundDisplayable()) {
                UALog.i("Push message flagged as not able to be displayed in the foreground: %s", this.f37570b);
                g(uAirship, this.f37570b, false);
                return;
            }
            Predicate<PushMessage> foregroundNotificationDisplayPredicate = uAirship.getPushManager().getForegroundNotificationDisplayPredicate();
            if (foregroundNotificationDisplayPredicate != null && !foregroundNotificationDisplayPredicate.apply(this.f37570b)) {
                UALog.i("Foreground notification display predicate prevented the display of message: %s", this.f37570b);
                g(uAirship, this.f37570b, false);
                return;
            }
        }
        NotificationProvider d10 = d(uAirship);
        if (d10 == null) {
            UALog.e("NotificationProvider is null. Unable to display notification for message: %s", this.f37570b);
            g(uAirship, this.f37570b, false);
            return;
        }
        try {
            NotificationArguments onCreateNotificationArguments = d10.onCreateNotificationArguments(this.f37569a, this.f37570b);
            if (this.f37573e || !onCreateNotificationArguments.getRequiresLongRunningTask()) {
                try {
                    notificationResult = d10.onCreateNotification(this.f37569a, onCreateNotificationArguments);
                } catch (Exception e10) {
                    UALog.e(e10, "Cancelling notification display to create and display notification.", new Object[0]);
                    notificationResult = NotificationResult.cancel();
                }
                UALog.d("Received result status %s for push message: %s", Integer.valueOf(notificationResult.getStatus()), this.f37570b);
                int status = notificationResult.getStatus();
                if (status == 0) {
                    Notification notification = notificationResult.getNotification();
                    Checks.checkNotNull(notification, "Invalid notification result. Missing notification.");
                    NotificationChannelCompat c10 = c(uAirship, notification, onCreateNotificationArguments);
                    if (Build.VERSION.SDK_INT < 26) {
                        if (c10 != null) {
                            NotificationChannelUtils.applyLegacySettings(notification, c10);
                        } else {
                            a(uAirship, notification);
                        }
                    } else if (c10 == null) {
                        UALog.e("Missing required notification channel. Notification will most likely not display.", new Object[0]);
                    }
                    d10.onNotificationCreated(this.f37569a, notification, onCreateNotificationArguments);
                    boolean e11 = e(notification, onCreateNotificationArguments);
                    g(uAirship, this.f37570b, e11);
                    if (e11) {
                        uAirship.getPushManager().B(this.f37570b, onCreateNotificationArguments.getNotificationId(), onCreateNotificationArguments.getNotificationTag());
                    }
                } else if (status == 1) {
                    UALog.d("Scheduling notification to be retried for a later time: %s", this.f37570b);
                    i(this.f37570b);
                } else if (status == 2) {
                    g(uAirship, this.f37570b, false);
                }
            } else {
                UALog.d("Push requires a long running task. Scheduled for a later time: %s", this.f37570b);
                i(this.f37570b);
            }
        } catch (Exception e12) {
            UALog.e(e12, "Failed to generate notification arguments for message. Skipping.", new Object[0]);
            g(uAirship, this.f37570b, false);
        }
    }

    private void g(@NonNull UAirship uAirship, @NonNull PushMessage pushMessage, boolean z10) {
        uAirship.getAnalytics().addEvent(new PushArrivedEvent(pushMessage));
        uAirship.getPushManager().C(pushMessage, z10);
    }

    private void h(UAirship uAirship) {
        UALog.i("Processing push: %s", this.f37570b);
        if (!uAirship.getPushManager().isPushEnabled()) {
            UALog.d("Push disabled, ignoring message", new Object[0]);
        } else if (!uAirship.getPushManager().isComponentEnabled()) {
            UALog.d("PushManager component is disabled, ignoring message.", new Object[0]);
        } else if (!uAirship.getPushManager().v(this.f37570b.getCanonicalPushId())) {
            UALog.d("Received a duplicate push with canonical ID: %s", this.f37570b.getCanonicalPushId());
        } else if (this.f37570b.a()) {
            UALog.d("Received expired push message, ignoring.", new Object[0]);
        } else if (this.f37570b.b() || this.f37570b.isRemoteDataUpdate()) {
            UALog.v("Received internal push.", new Object[0]);
            uAirship.getAnalytics().addEvent(new PushArrivedEvent(this.f37570b));
            uAirship.getPushManager().C(this.f37570b, false);
        } else {
            j();
            uAirship.getPushManager().G(this.f37570b.getMetadata());
            f(uAirship);
        }
    }

    private void i(@NonNull PushMessage pushMessage) {
        this.f37575g.dispatch(JobInfo.newBuilder().setAction("ACTION_DISPLAY_NOTIFICATION").setConflictStrategy(1).setAirshipComponent(PushManager.class).setExtras(JsonMap.newBuilder().putOpt("EXTRA_PUSH", pushMessage).put("EXTRA_PROVIDER_CLASS", this.f37571c).build()).build());
    }

    private void j() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ActionArguments.PUSH_MESSAGE_METADATA, this.f37570b);
        for (Map.Entry next : this.f37570b.getActions().entrySet()) {
            ActionRunRequest.createRequest((String) next.getKey()).setMetadata(bundle).setValue((ActionValue) next.getValue()).setSituation(1).run();
        }
    }

    public void run() {
        long j10;
        Autopilot.automaticTakeOff(this.f37569a);
        if (this.f37573e) {
            j10 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
        } else {
            j10 = 5000;
        }
        UAirship waitForTakeOff = UAirship.waitForTakeOff(j10);
        if (waitForTakeOff == null) {
            UALog.e("Unable to process push, Airship is not ready. Make sure takeOff is called by either using autopilot or by calling takeOff in the application's onCreate method.", new Object[0]);
        } else if (!this.f37570b.isAccengagePush() && !this.f37570b.isAirshipPush()) {
            UALog.d("Ignoring push: %s", this.f37570b);
        } else if (!b(waitForTakeOff, this.f37571c)) {
        } else {
            if (this.f37574f) {
                f(waitForTakeOff);
            } else {
                h(waitForTakeOff);
            }
        }
    }

    private c(@NonNull b bVar) {
        Context a10 = bVar.f37577a;
        this.f37569a = a10;
        this.f37570b = bVar.f37578b;
        this.f37571c = bVar.f37579c;
        this.f37573e = bVar.f37580d;
        this.f37574f = bVar.f37581e;
        this.f37572d = bVar.f37582f == null ? e1.d(a10) : bVar.f37582f;
        this.f37575g = bVar.f37583g == null ? JobDispatcher.shared(a10) : bVar.f37583g;
        this.f37576h = bVar.f37584h == null ? GlobalActivityMonitor.shared(a10) : bVar.f37584h;
    }
}
