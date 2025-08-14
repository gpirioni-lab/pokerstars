package com.urbanairship.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.e1;
import com.google.android.exoplayer2.C;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.PendingResult;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionCompletionCallback;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.actions.ActionRunRequest;
import com.urbanairship.actions.ActionValue;
import com.urbanairship.analytics.InteractiveNotificationEvent;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

class d {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f37585a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationActionButtonInfo f37586b;

    /* renamed from: c  reason: collision with root package name */
    private final NotificationInfo f37587c;

    /* renamed from: d  reason: collision with root package name */
    private final Intent f37588d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f37589e;

    /* renamed from: f  reason: collision with root package name */
    private final UAirship f37590f;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PendingResult f37591a;

        a(PendingResult pendingResult) {
            this.f37591a = pendingResult;
        }

        public void run() {
            this.f37591a.setResult(Boolean.TRUE);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f37593a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bundle f37594b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f37595c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Runnable f37596d;

        class a implements ActionCompletionCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CountDownLatch f37598a;

            a(CountDownLatch countDownLatch) {
                this.f37598a = countDownLatch;
            }

            public void onFinish(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
                this.f37598a.countDown();
            }
        }

        b(Map map, Bundle bundle, int i10, Runnable runnable) {
            this.f37593a = map;
            this.f37594b = bundle;
            this.f37595c = i10;
            this.f37596d = runnable;
        }

        public void run() {
            CountDownLatch countDownLatch = new CountDownLatch(this.f37593a.size());
            for (Map.Entry entry : this.f37593a.entrySet()) {
                ActionRunRequest.createRequest((String) entry.getKey()).setMetadata(this.f37594b).setSituation(this.f37595c).setValue((ActionValue) entry.getValue()).run(new a(countDownLatch));
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e10) {
                UALog.e(e10, "Failed to wait for actions", new Object[0]);
                Thread.currentThread().interrupt();
            }
            this.f37596d.run();
        }
    }

    d(@NonNull Context context, @NonNull Intent intent) {
        this(UAirship.shared(), context, intent, AirshipExecutors.threadPoolExecutor());
    }

    private void a() {
        PendingIntent pendingIntent;
        if (this.f37588d.getExtras() != null && (pendingIntent = (PendingIntent) this.f37588d.getExtras().get(PushManager.EXTRA_NOTIFICATION_CONTENT_INTENT)) != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                UALog.d("Failed to send notification's contentIntent, already canceled.", new Object[0]);
            }
        } else if (this.f37590f.getAirshipConfigOptions().autoLaunchApplication) {
            Intent launchIntentForPackage = this.f37589e.getPackageManager().getLaunchIntentForPackage(UAirship.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(C.ENCODING_PCM_32BIT);
                launchIntentForPackage.putExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE, this.f37587c.getMessage().getPushBundle());
                launchIntentForPackage.setPackage((String) null);
                UALog.i("Starting application's launch intent.", new Object[0]);
                this.f37589e.startActivity(launchIntentForPackage);
                return;
            }
            UALog.i("Unable to launch application. Launch intent is unavailable.", new Object[0]);
        }
    }

    private void b() {
        PendingIntent pendingIntent;
        UALog.i("Notification dismissed: %s", this.f37587c);
        if (!(this.f37588d.getExtras() == null || (pendingIntent = (PendingIntent) this.f37588d.getExtras().get(PushManager.EXTRA_NOTIFICATION_DELETE_INTENT)) == null)) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                UALog.d("Failed to send notification's deleteIntent, already canceled.", new Object[0]);
            }
        }
        NotificationListener notificationListener = this.f37590f.getPushManager().getNotificationListener();
        if (notificationListener != null) {
            notificationListener.onNotificationDismissed(this.f37587c);
        }
    }

    private void c(@NonNull Runnable runnable) {
        UALog.i("Notification response: %s, %s", this.f37587c, this.f37586b);
        NotificationActionButtonInfo notificationActionButtonInfo = this.f37586b;
        if (notificationActionButtonInfo == null || notificationActionButtonInfo.isForeground()) {
            this.f37590f.getAnalytics().setConversionSendId(this.f37587c.getMessage().getSendId());
            this.f37590f.getAnalytics().setConversionMetadata(this.f37587c.getMessage().getMetadata());
        }
        NotificationListener notificationListener = this.f37590f.getPushManager().getNotificationListener();
        NotificationActionButtonInfo notificationActionButtonInfo2 = this.f37586b;
        if (notificationActionButtonInfo2 != null) {
            this.f37590f.getAnalytics().addEvent(new InteractiveNotificationEvent(this.f37587c, notificationActionButtonInfo2));
            e1.d(this.f37589e).c(this.f37587c.getNotificationTag(), this.f37587c.getNotificationId());
            if (this.f37586b.isForeground()) {
                if (notificationListener == null || !notificationListener.onNotificationForegroundAction(this.f37587c, this.f37586b)) {
                    a();
                }
            } else if (notificationListener != null) {
                notificationListener.onNotificationBackgroundAction(this.f37587c, this.f37586b);
            }
        } else if (notificationListener == null || !notificationListener.onNotificationOpened(this.f37587c)) {
            a();
        }
        for (InternalNotificationListener onNotificationResponse : this.f37590f.getPushManager().u()) {
            onNotificationResponse.onNotificationResponse(this.f37587c, this.f37586b);
        }
        g(runnable);
    }

    @NonNull
    private Map<String, ActionValue> d(@NonNull String str) {
        HashMap hashMap = new HashMap();
        try {
            JsonMap map = JsonValue.parseString(str).getMap();
            if (map != null) {
                Iterator<Map.Entry<String, JsonValue>> it = map.iterator();
                while (it.hasNext()) {
                    Map.Entry next = it.next();
                    hashMap.put((String) next.getKey(), new ActionValue((JsonValue) next.getValue()));
                }
            }
        } catch (JsonException e10) {
            UALog.e(e10, "Failed to parse actions for push.", new Object[0]);
        }
        return hashMap;
    }

    private void f(@NonNull Map<String, ActionValue> map, int i10, @NonNull Bundle bundle, @NonNull Runnable runnable) {
        this.f37585a.execute(new b(map, bundle, i10, runnable));
    }

    private void g(@NonNull Runnable runnable) {
        int i10;
        Map<String, ActionValue> map;
        Bundle bundle = new Bundle();
        bundle.putParcelable(ActionArguments.PUSH_MESSAGE_METADATA, this.f37587c.getMessage());
        if (this.f37586b != null) {
            String stringExtra = this.f37588d.getStringExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_ACTIONS_PAYLOAD);
            if (!UAStringUtil.isEmpty(stringExtra)) {
                map = d(stringExtra);
                if (this.f37586b.getRemoteInput() != null) {
                    bundle.putBundle(ActionArguments.REMOTE_INPUT_METADATA, this.f37586b.getRemoteInput());
                }
                if (this.f37586b.isForeground()) {
                    i10 = 4;
                } else {
                    i10 = 5;
                }
            } else {
                map = null;
                i10 = 0;
            }
        } else {
            i10 = 2;
            map = this.f37587c.getMessage().getActions();
        }
        if (map == null || map.isEmpty()) {
            runnable.run();
        } else {
            f(map, i10, bundle, runnable);
        }
    }

    /* access modifiers changed from: package-private */
    public PendingResult<Boolean> e() {
        PendingResult<Boolean> pendingResult = new PendingResult<>();
        if (this.f37588d.getAction() == null || this.f37587c == null) {
            UALog.e("NotificationIntentProcessor - invalid intent %s", this.f37588d);
            pendingResult.setResult(Boolean.FALSE);
            return pendingResult;
        }
        UALog.v("Processing intent: %s", this.f37588d.getAction());
        String action = this.f37588d.getAction();
        action.hashCode();
        if (action.equals(PushManager.ACTION_NOTIFICATION_DISMISSED)) {
            b();
            pendingResult.setResult(Boolean.TRUE);
        } else if (!action.equals(PushManager.ACTION_NOTIFICATION_RESPONSE)) {
            UALog.e("NotificationIntentProcessor - Invalid intent action: %s", this.f37588d.getAction());
            pendingResult.setResult(Boolean.FALSE);
        } else {
            c(new a(pendingResult));
        }
        return pendingResult;
    }

    @VisibleForTesting
    d(@NonNull UAirship uAirship, @NonNull Context context, @NonNull Intent intent, @NonNull Executor executor) {
        this.f37590f = uAirship;
        this.f37585a = executor;
        this.f37588d = intent;
        this.f37589e = context;
        this.f37587c = NotificationInfo.a(intent);
        this.f37586b = NotificationActionButtonInfo.a(intent);
    }
}
