package o4;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;
import y4.a;
import y4.c;

public class n extends a<PointF, PointF> {

    /* renamed from: i  reason: collision with root package name */
    private final PointF f13212i = new PointF();

    /* renamed from: j  reason: collision with root package name */
    private final PointF f13213j = new PointF();

    /* renamed from: k  reason: collision with root package name */
    private final a<Float, Float> f13214k;

    /* renamed from: l  reason: collision with root package name */
    private final a<Float, Float> f13215l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    protected c<Float> f13216m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    protected c<Float> f13217n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.f13214k = aVar;
        this.f13215l = aVar2;
        m(f());
    }

    public void m(float f10) {
        this.f13214k.m(f10);
        this.f13215l.m(f10);
        this.f13212i.set(this.f13214k.h().floatValue(), this.f13215l.h().floatValue());
        for (int i10 = 0; i10 < this.f13174a.size(); i10++) {
            this.f13174a.get(i10).a();
        }
    }

    /* renamed from: p */
    public PointF h() {
        return i((a<PointF>) null, 0.0f);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: q */
    public PointF i(a<PointF> aVar, float f10) {
        Float f11;
        a<Float> b10;
        float f12;
        a<Float> b11;
        float f13;
        Float f14 = null;
        if (this.f13216m == null || (b11 = this.f13214k.b()) == null) {
            f11 = null;
        } else {
            float d10 = this.f13214k.d();
            Float f15 = b11.f16226h;
            c<Float> cVar = this.f13216m;
            float f16 = b11.f16225g;
            if (f15 == null) {
                f13 = f16;
            } else {
                f13 = f15.floatValue();
            }
            f11 = cVar.b(f16, f13, (Float) b11.f16220b, (Float) b11.f16221c, f10, f10, d10);
        }
        if (!(this.f13217n == null || (b10 = this.f13215l.b()) == null)) {
            float d11 = this.f13215l.d();
            Float f17 = b10.f16226h;
            c<Float> cVar2 = this.f13217n;
            float f18 = b10.f16225g;
            if (f17 == null) {
                f12 = f18;
            } else {
                f12 = f17.floatValue();
            }
            f14 = cVar2.b(f18, f12, (Float) b10.f16220b, (Float) b10.f16221c, f10, f10, d11);
        }
        if (f11 == null) {
            this.f13213j.set(this.f13212i.x, 0.0f);
        } else {
            this.f13213j.set(f11.floatValue(), 0.0f);
        }
        if (f14 == null) {
            PointF pointF = this.f13213j;
            pointF.set(pointF.x, this.f13212i.y);
        } else {
            PointF pointF2 = this.f13213j;
            pointF2.set(pointF2.x, f14.floatValue());
        }
        return this.f13213j;
    }

    public void r(@Nullable c<Float> cVar) {
        c<Float> cVar2 = this.f13216m;
        if (cVar2 != null) {
            cVar2.c((a<?, ?>) null);
        }
        this.f13216m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void s(@Nullable c<Float> cVar) {
        c<Float> cVar2 = this.f13217n;
        if (cVar2 != null) {
            cVar2.c((a<?, ?>) null);
        }
        this.f13217n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
