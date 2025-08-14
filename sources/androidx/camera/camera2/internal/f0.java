package androidx.camera.camera2.internal;

import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.n2;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f1723a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1724b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n2 f1725c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c3 f1726d;

    public /* synthetic */ f0(g0 g0Var, String str, n2 n2Var, c3 c3Var) {
        this.f1723a = g0Var;
        this.f1724b = str;
        this.f1725c = n2Var;
        this.f1726d = c3Var;
    }

    public final void run() {
        this.f1723a.T(this.f1724b, this.f1725c, this.f1726d);
    }
}
