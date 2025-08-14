package com.pokerstars.mf;

import com.pokerstars.mpsrv.PYRWebTokenType;

public final /* synthetic */ class g5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfRAMService f31181a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PYRWebTokenType f31182b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f31183c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a1 f31184d;

    public /* synthetic */ g5(MfRAMService mfRAMService, PYRWebTokenType pYRWebTokenType, boolean z10, a1 a1Var) {
        this.f31181a = mfRAMService;
        this.f31182b = pYRWebTokenType;
        this.f31183c = z10;
        this.f31184d = a1Var;
    }

    public final void run() {
        this.f31181a.W4(this.f31182b, this.f31183c, this.f31184d);
    }
}
