package androidx.core.content.res;

import androidx.core.content.res.h;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.e f4457a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4458b;

    public /* synthetic */ l(h.e eVar, int i10) {
        this.f4457a = eVar;
        this.f4458b = i10;
    }

    public final void run() {
        this.f4457a.lambda$callbackFailAsync$1(this.f4458b);
    }
}
