package com.pokerstars.mf;

import android.graphics.Point;
import com.pokerstars.mpsrv.Error;

public final /* synthetic */ class e7 implements a1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfStarsCRM f31143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f31144b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Point f31145c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f31146d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a1 f31147e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f31148f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f31149g;

    public /* synthetic */ e7(MfStarsCRM mfStarsCRM, boolean z10, Point point, String str, a1 a1Var, String str2, boolean z11) {
        this.f31143a = mfStarsCRM;
        this.f31144b = z10;
        this.f31145c = point;
        this.f31146d = str;
        this.f31147e = a1Var;
        this.f31148f = str2;
        this.f31149g = z11;
    }

    public final void a(Object obj, Object obj2, Error error) {
        this.f31143a.x(this.f31144b, this.f31145c, this.f31146d, this.f31147e, this.f31148f, this.f31149g, obj, obj2, error);
    }
}
