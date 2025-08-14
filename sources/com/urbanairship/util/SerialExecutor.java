package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public class SerialExecutor implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f38058a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<Runnable> f38059b = new ArrayDeque<>();

    /* renamed from: c  reason: collision with root package name */
    private boolean f38060c = false;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f38061a;

        a(Runnable runnable) {
            this.f38061a = runnable;
        }

        public void run() {
            try {
                this.f38061a.run();
            } finally {
                SerialExecutor.this.b();
            }
        }
    }

    public SerialExecutor(@NonNull Executor executor) {
        this.f38058a = executor;
    }

    /* access modifiers changed from: private */
    public void b() {
        synchronized (this.f38059b) {
            Runnable pollFirst = this.f38059b.pollFirst();
            if (pollFirst != null) {
                this.f38060c = true;
                this.f38058a.execute(pollFirst);
            } else {
                this.f38060c = false;
            }
        }
    }

    public void execute(@Nullable Runnable runnable) {
        if (runnable != null) {
            a aVar = new a(runnable);
            synchronized (this.f38059b) {
                this.f38059b.offer(aVar);
                if (!this.f38060c) {
                    b();
                }
            }
        }
    }
}
