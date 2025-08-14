package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.r0;
import androidx.concurrent.futures.c;

public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f2749a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v1 f2750b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Matrix f2751c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ v1 f2752d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Rect f2753e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0.a f2754f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ c.a f2755g;

    public /* synthetic */ t0(u0 u0Var, v1 v1Var, Matrix matrix, v1 v1Var2, Rect rect, r0.a aVar, c.a aVar2) {
        this.f2749a = u0Var;
        this.f2750b = v1Var;
        this.f2751c = matrix;
        this.f2752d = v1Var2;
        this.f2753e = rect;
        this.f2754f = aVar;
        this.f2755g = aVar2;
    }

    public final void run() {
        this.f2749a.m(this.f2750b, this.f2751c, this.f2752d, this.f2753e, this.f2754f, this.f2755g);
    }
}
