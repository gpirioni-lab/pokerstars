package com.pokerstars.mf;

import com.pokerstars.mpsrv.Error;
import java.util.Map;

public final /* synthetic */ class g7 implements a1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfStarsCRM f31186a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MfRAMService f31187b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f31188c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f31189d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f31190e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ a1 f31191f;

    public /* synthetic */ g7(MfStarsCRM mfStarsCRM, MfRAMService mfRAMService, Map map, boolean z10, String str, a1 a1Var) {
        this.f31186a = mfStarsCRM;
        this.f31187b = mfRAMService;
        this.f31188c = map;
        this.f31189d = z10;
        this.f31190e = str;
        this.f31191f = a1Var;
    }

    public final void a(Object obj, Object obj2, Error error) {
        this.f31186a.t(this.f31187b, this.f31188c, this.f31189d, this.f31190e, this.f31191f, obj, obj2, error);
    }
}
