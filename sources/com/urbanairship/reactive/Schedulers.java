package com.urbanairship.reactive;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

public class Schedulers {

    /* renamed from: a  reason: collision with root package name */
    private static LooperScheduler f37793a;

    @NonNull
    public static LooperScheduler looper(@NonNull Looper looper) {
        return new LooperScheduler(looper);
    }

    @NonNull
    public static LooperScheduler main() {
        if (f37793a == null) {
            f37793a = looper(Looper.getMainLooper());
        }
        return f37793a;
    }

    public static class LooperScheduler implements Scheduler {

        /* renamed from: a  reason: collision with root package name */
        private final Looper f37794a;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Subscription f37795a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Runnable f37796b;

            a(Subscription subscription, Runnable runnable) {
                this.f37795a = subscription;
                this.f37796b = runnable;
            }

            public void run() {
                if (!this.f37795a.isCancelled()) {
                    this.f37796b.run();
                }
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Subscription f37798a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Runnable f37799b;

            b(Subscription subscription, Runnable runnable) {
                this.f37798a = subscription;
                this.f37799b = runnable;
            }

            public void run() {
                if (!this.f37798a.isCancelled()) {
                    this.f37799b.run();
                }
            }
        }

        public LooperScheduler(@NonNull Looper looper) {
            this.f37794a = looper;
        }

        @NonNull
        public Subscription schedule(@NonNull Runnable runnable) {
            Subscription empty = Subscription.empty();
            new Handler(this.f37794a).post(new a(empty, runnable));
            return empty;
        }

        @NonNull
        public Subscription schedule(long j10, @NonNull Runnable runnable) {
            Subscription empty = Subscription.empty();
            new Handler(this.f37794a).postDelayed(new b(empty, runnable), j10);
            return empty;
        }
    }
}
