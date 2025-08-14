package com.urbanairship.wallet;

import android.os.Looper;
import com.urbanairship.CancelableOperation;

class a extends CancelableOperation {

    /* renamed from: h  reason: collision with root package name */
    private Callback f38117h;

    /* renamed from: i  reason: collision with root package name */
    private int f38118i;

    /* renamed from: j  reason: collision with root package name */
    private Pass f38119j;

    public a(Callback callback, Looper looper) {
        super(looper);
        this.f38117h = callback;
    }

    /* access modifiers changed from: protected */
    public void d() {
        this.f38117h = null;
        this.f38119j = null;
    }

    /* access modifiers changed from: protected */
    public void e() {
        Callback callback = this.f38117h;
        if (callback != null) {
            Pass pass = this.f38119j;
            if (pass != null) {
                callback.onResult(pass);
            } else {
                callback.onError(this.f38118i);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(int i10, Pass pass) {
        if (!isCancelled()) {
            this.f38118i = i10;
            this.f38119j = pass;
        }
    }
}
