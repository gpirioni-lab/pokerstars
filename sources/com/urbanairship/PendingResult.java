package com.urbanairship;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PendingResult<T> implements Cancelable, Future<T> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f36251a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f36252b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f36253c = true;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public T f36254d;

    /* renamed from: e  reason: collision with root package name */
    private final List<Cancelable> f36255e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<CancelableOperation> f36256f = new ArrayList();

    class a extends CancelableOperation {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ ResultCallback f36257h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Looper looper, ResultCallback resultCallback) {
            super(looper);
            this.f36257h = resultCallback;
        }

        /* access modifiers changed from: protected */
        public void e() {
            synchronized (PendingResult.this) {
                if (PendingResult.this.f36253c) {
                    this.f36257h.onResult(PendingResult.this.f36254d);
                }
            }
        }
    }

    @NonNull
    public PendingResult<T> addCancelable(@NonNull Cancelable cancelable) {
        synchronized (this) {
            if (isCancelled()) {
                cancelable.cancel();
            }
            if (!isDone()) {
                this.f36255e.add(cancelable);
            }
        }
        return this;
    }

    @NonNull
    public PendingResult<T> addResultCallback(@NonNull ResultCallback<T> resultCallback) {
        return addResultCallback(Looper.myLooper(), resultCallback);
    }

    public final boolean cancel() {
        return cancel(false);
    }

    @Nullable
    public T get() throws InterruptedException, ExecutionException {
        synchronized (this) {
            if (isDone()) {
                T t10 = this.f36254d;
                return t10;
            }
            wait();
            T t11 = this.f36254d;
            return t11;
        }
    }

    @Nullable
    public T getResult() {
        T t10;
        synchronized (this) {
            t10 = this.f36254d;
        }
        return t10;
    }

    public boolean isCancelled() {
        boolean z10;
        synchronized (this) {
            z10 = this.f36251a;
        }
        return z10;
    }

    public boolean isDone() {
        boolean z10;
        synchronized (this) {
            if (!this.f36251a) {
                if (!this.f36252b) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public void setResult(@Nullable T t10) {
        synchronized (this) {
            if (!isDone()) {
                this.f36254d = t10;
                this.f36252b = true;
                this.f36255e.clear();
                notifyAll();
                for (CancelableOperation run : this.f36256f) {
                    run.run();
                }
                this.f36256f.clear();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        return r1;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.urbanairship.PendingResult<T> addResultCallback(@androidx.annotation.Nullable android.os.Looper r2, @androidx.annotation.NonNull com.urbanairship.ResultCallback<T> r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isCancelled()     // Catch:{ all -> 0x0023 }
            if (r0 != 0) goto L_0x0021
            boolean r0 = r1.f36253c     // Catch:{ all -> 0x0023 }
            if (r0 != 0) goto L_0x000c
            goto L_0x0021
        L_0x000c:
            com.urbanairship.PendingResult$a r0 = new com.urbanairship.PendingResult$a     // Catch:{ all -> 0x0023 }
            r0.<init>(r2, r3)     // Catch:{ all -> 0x0023 }
            boolean r2 = r1.isDone()     // Catch:{ all -> 0x0023 }
            if (r2 == 0) goto L_0x001a
            r0.run()     // Catch:{ all -> 0x0023 }
        L_0x001a:
            java.util.List<com.urbanairship.CancelableOperation> r2 = r1.f36256f     // Catch:{ all -> 0x0023 }
            r2.add(r0)     // Catch:{ all -> 0x0023 }
            monitor-exit(r1)     // Catch:{ all -> 0x0023 }
            return r1
        L_0x0021:
            monitor-exit(r1)     // Catch:{ all -> 0x0023 }
            return r1
        L_0x0023:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0023 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.PendingResult.addResultCallback(android.os.Looper, com.urbanairship.ResultCallback):com.urbanairship.PendingResult");
    }

    public boolean cancel(boolean z10) {
        synchronized (this) {
            if (isCancelled()) {
                return true;
            }
            this.f36253c = false;
            for (CancelableOperation cancel : this.f36256f) {
                cancel.cancel(z10);
            }
            this.f36256f.clear();
            if (isDone()) {
                return false;
            }
            this.f36251a = true;
            notifyAll();
            for (Cancelable cancel2 : this.f36255e) {
                cancel2.cancel(z10);
            }
            this.f36255e.clear();
            return true;
        }
    }

    @Nullable
    public T get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        synchronized (this) {
            if (isDone()) {
                T t10 = this.f36254d;
                return t10;
            }
            wait(timeUnit.toMillis(j10));
            T t11 = this.f36254d;
            return t11;
        }
    }
}
