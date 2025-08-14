package com.urbanairship;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class CancelableOperation implements Cancelable, Runnable {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f36223a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f36224b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f36225c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f36226d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f36227e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List<Cancelable> f36228f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final List<Runnable> f36229g;

    class a implements Runnable {
        a() {
        }

        public void run() {
            synchronized (CancelableOperation.this) {
                if (!CancelableOperation.this.isDone()) {
                    CancelableOperation.this.e();
                    boolean unused = CancelableOperation.this.f36223a = true;
                    for (Runnable run : CancelableOperation.this.f36229g) {
                        run.run();
                    }
                    CancelableOperation.this.f36228f.clear();
                    CancelableOperation.this.f36229g.clear();
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            CancelableOperation.this.d();
        }
    }

    public CancelableOperation() {
        this((Looper) null);
    }

    @NonNull
    public CancelableOperation addOnCancel(@NonNull Cancelable cancelable) {
        synchronized (this) {
            if (isCancelled()) {
                cancelable.cancel();
            }
            if (!isDone()) {
                this.f36228f.add(cancelable);
            }
        }
        return this;
    }

    @NonNull
    public CancelableOperation addOnRun(@NonNull Runnable runnable) {
        synchronized (this) {
            if (this.f36223a) {
                runnable.run();
            } else {
                this.f36229g.add(runnable);
            }
        }
        return this;
    }

    public final boolean cancel() {
        return cancel(false);
    }

    /* access modifiers changed from: protected */
    public void d() {
    }

    /* access modifiers changed from: protected */
    public void e() {
    }

    @NonNull
    public Handler getHandler() {
        return this.f36226d;
    }

    public final boolean isCancelled() {
        boolean z10;
        synchronized (this) {
            z10 = this.f36225c;
        }
        return z10;
    }

    public final boolean isDone() {
        boolean z10;
        synchronized (this) {
            if (!this.f36223a) {
                if (!this.f36225c) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isDone()     // Catch:{ all -> 0x001a }
            if (r0 != 0) goto L_0x0018
            boolean r0 = r2.f36224b     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x000c
            goto L_0x0018
        L_0x000c:
            r0 = 1
            r2.f36224b = r0     // Catch:{ all -> 0x001a }
            android.os.Handler r0 = r2.f36226d     // Catch:{ all -> 0x001a }
            java.lang.Runnable r1 = r2.f36227e     // Catch:{ all -> 0x001a }
            r0.post(r1)     // Catch:{ all -> 0x001a }
            monitor-exit(r2)     // Catch:{ all -> 0x001a }
            return
        L_0x0018:
            monitor-exit(r2)     // Catch:{ all -> 0x001a }
            return
        L_0x001a:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x001a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.CancelableOperation.run():void");
    }

    public CancelableOperation(@Nullable Looper looper) {
        Handler handler;
        this.f36223a = false;
        this.f36224b = false;
        this.f36225c = false;
        this.f36228f = new ArrayList();
        this.f36229g = new ArrayList();
        if (looper != null) {
            this.f36226d = new Handler(looper);
        } else {
            Looper myLooper = Looper.myLooper();
            if (myLooper == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            this.f36226d = handler;
        }
        this.f36227e = new a();
    }

    public final boolean cancel(boolean z10) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f36225c = true;
            this.f36226d.removeCallbacks(this.f36227e);
            this.f36226d.post(new b());
            for (Cancelable cancel : this.f36228f) {
                cancel.cancel(z10);
            }
            this.f36228f.clear();
            this.f36229g.clear();
            return true;
        }
    }
}
