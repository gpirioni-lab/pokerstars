package androidx.camera.camera2.internal;

import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.n2;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f2096a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f2097b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n2 f2098c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c3 f2099d;

    public /* synthetic */ y(g0 g0Var, String str, n2 n2Var, c3 c3Var) {
        this.f2096a = g0Var;
        this.f2097b = str;
        this.f2098c = n2Var;
        this.f2099d = c3Var;
    }

    public final void run() {
        this.f2096a.R(this.f2097b, this.f2098c, this.f2099d);
    }
}
