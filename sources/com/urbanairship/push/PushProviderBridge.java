package com.urbanairship.push;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.push.c;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class PushProviderBridge {

    public static class ProcessPushRequest {

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends PushProvider> f37551a;

        /* renamed from: b  reason: collision with root package name */
        private final PushMessage f37552b;

        /* renamed from: c  reason: collision with root package name */
        private long f37553c;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CountDownLatch f37554a;

            a(CountDownLatch countDownLatch) {
                this.f37554a = countDownLatch;
            }

            public void run() {
                this.f37554a.countDown();
            }
        }

        /* synthetic */ ProcessPushRequest(Class cls, PushMessage pushMessage, a aVar) {
            this(cls, pushMessage);
        }

        public void execute(@NonNull Context context) {
            execute(context, (Runnable) null);
        }

        public void executeSync(@NonNull Context context) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            execute(context, new a(countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e10) {
                UALog.e(e10, "Failed to wait for push.", new Object[0]);
                Thread.currentThread().interrupt();
            }
        }

        @NonNull
        public ProcessPushRequest setMaxCallbackWaitTime(long j10) {
            this.f37553c = j10;
            return this;
        }

        private ProcessPushRequest(@NonNull Class<? extends PushProvider> cls, @NonNull PushMessage pushMessage) {
            this.f37551a = cls;
            this.f37552b = pushMessage;
        }

        public void execute(@NonNull Context context, @Nullable Runnable runnable) {
            Future<?> submit = PushManager.F.submit(new c.b(context).k(this.f37552b).m(this.f37551a.toString()).i());
            try {
                long j10 = this.f37553c;
                if (j10 > 0) {
                    submit.get(j10, TimeUnit.MILLISECONDS);
                } else {
                    submit.get();
                }
            } catch (TimeoutException unused) {
                UALog.e("Application took too long to process push. App may get closed.", new Object[0]);
            } catch (Exception e10) {
                UALog.e(e10, "Failed to wait for notification", new Object[0]);
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    class a implements UAirship.OnReadyCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f37556a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f37557b;

        a(Class cls, String str) {
            this.f37556a = cls;
            this.f37557b = str;
        }

        public void onAirshipReady(@NonNull UAirship uAirship) {
            uAirship.getPushManager().D(this.f37556a, this.f37557b);
        }
    }

    class b implements UAirship.OnReadyCallback {
        b() {
        }

        public void onAirshipReady(@NonNull UAirship uAirship) {
            uAirship.getPushManager().D((Class<? extends PushProvider>) null, (String) null);
        }
    }

    @NonNull
    public static ProcessPushRequest processPush(@NonNull Class<? extends PushProvider> cls, @NonNull PushMessage pushMessage) {
        return new ProcessPushRequest(cls, pushMessage, (a) null);
    }

    public static void requestRegistrationUpdate(@NonNull Context context, @NonNull Class<? extends PushProvider> cls, @Nullable String str) {
        Autopilot.automaticTakeOff(context);
        if (UAirship.isFlying() || UAirship.isTakingOff()) {
            UAirship.shared(new a(cls, str));
        }
    }

    @Deprecated
    public static void requestRegistrationUpdate(@NonNull Context context) {
        Autopilot.automaticTakeOff(context);
        if (UAirship.isFlying() || UAirship.isTakingOff()) {
            UAirship.shared(new b());
        }
    }
}
