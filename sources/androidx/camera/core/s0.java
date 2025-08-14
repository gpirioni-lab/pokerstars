package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.r0;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;

public final /* synthetic */ class s0 implements c.C0032c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f2738a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f2739b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v1 f2740c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Matrix f2741d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ v1 f2742e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Rect f2743f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ r0.a f2744g;

    public /* synthetic */ s0(u0 u0Var, Executor executor, v1 v1Var, Matrix matrix, v1 v1Var2, Rect rect, r0.a aVar) {
        this.f2738a = u0Var;
        this.f2739b = executor;
        this.f2740c = v1Var;
        this.f2741d = matrix;
        this.f2742e = v1Var2;
        this.f2743f = rect;
        this.f2744g = aVar;
    }

    public final Object a(c.a aVar) {
        return this.f2738a.n(this.f2739b, this.f2740c, this.f2741d, this.f2742e, this.f2743f, this.f2744g, aVar);
    }
}
