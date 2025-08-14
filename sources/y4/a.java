package y4;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import l4.k;

public class a<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final k f16219a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final T f16220b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public T f16221c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final Interpolator f16222d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final Interpolator f16223e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final Interpolator f16224f;

    /* renamed from: g  reason: collision with root package name */
    public final float f16225g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public Float f16226h;

    /* renamed from: i  reason: collision with root package name */
    private float f16227i;

    /* renamed from: j  reason: collision with root package name */
    private float f16228j;

    /* renamed from: k  reason: collision with root package name */
    private int f16229k;

    /* renamed from: l  reason: collision with root package name */
    private int f16230l;

    /* renamed from: m  reason: collision with root package name */
    private float f16231m;

    /* renamed from: n  reason: collision with root package name */
    private float f16232n;

    /* renamed from: o  reason: collision with root package name */
    public PointF f16233o;

    /* renamed from: p  reason: collision with root package name */
    public PointF f16234p;

    public a(k kVar, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, float f10, @Nullable Float f11) {
        this.f16227i = -3987645.8f;
        this.f16228j = -3987645.8f;
        this.f16229k = 784923401;
        this.f16230l = 784923401;
        this.f16231m = Float.MIN_VALUE;
        this.f16232n = Float.MIN_VALUE;
        this.f16233o = null;
        this.f16234p = null;
        this.f16219a = kVar;
        this.f16220b = t10;
        this.f16221c = t11;
        this.f16222d = interpolator;
        this.f16223e = null;
        this.f16224f = null;
        this.f16225g = f10;
        this.f16226h = f11;
    }

    public boolean a(float f10) {
        return f10 >= f() && f10 < c();
    }

    public a<T> b(T t10, T t11) {
        return new a<>(t10, t11);
    }

    public float c() {
        if (this.f16219a == null) {
            return 1.0f;
        }
        if (this.f16232n == Float.MIN_VALUE) {
            if (this.f16226h == null) {
                this.f16232n = 1.0f;
            } else {
                this.f16232n = f() + ((this.f16226h.floatValue() - this.f16225g) / this.f16219a.e());
            }
        }
        return this.f16232n;
    }

    public float d() {
        if (this.f16228j == -3987645.8f) {
            this.f16228j = ((Float) this.f16221c).floatValue();
        }
        return this.f16228j;
    }

    public int e() {
        if (this.f16230l == 784923401) {
            this.f16230l = ((Integer) this.f16221c).intValue();
        }
        return this.f16230l;
    }

    public float f() {
        k kVar = this.f16219a;
        if (kVar == null) {
            return 0.0f;
        }
        if (this.f16231m == Float.MIN_VALUE) {
            this.f16231m = (this.f16225g - kVar.p()) / this.f16219a.e();
        }
        return this.f16231m;
    }

    public float g() {
        if (this.f16227i == -3987645.8f) {
            this.f16227i = ((Float) this.f16220b).floatValue();
        }
        return this.f16227i;
    }

    public int h() {
        if (this.f16229k == 784923401) {
            this.f16229k = ((Integer) this.f16220b).intValue();
        }
        return this.f16229k;
    }

    public boolean i() {
        return this.f16222d == null && this.f16223e == null && this.f16224f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f16220b + ", endValue=" + this.f16221c + ", startFrame=" + this.f16225g + ", endFrame=" + this.f16226h + ", interpolator=" + this.f16222d + '}';
    }

    public a(k kVar, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f10, @Nullable Float f11) {
        this.f16227i = -3987645.8f;
        this.f16228j = -3987645.8f;
        this.f16229k = 784923401;
        this.f16230l = 784923401;
        this.f16231m = Float.MIN_VALUE;
        this.f16232n = Float.MIN_VALUE;
        this.f16233o = null;
        this.f16234p = null;
        this.f16219a = kVar;
        this.f16220b = t10;
        this.f16221c = t11;
        this.f16222d = null;
        this.f16223e = interpolator;
        this.f16224f = interpolator2;
        this.f16225g = f10;
        this.f16226h = f11;
    }

    protected a(k kVar, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f10, @Nullable Float f11) {
        this.f16227i = -3987645.8f;
        this.f16228j = -3987645.8f;
        this.f16229k = 784923401;
        this.f16230l = 784923401;
        this.f16231m = Float.MIN_VALUE;
        this.f16232n = Float.MIN_VALUE;
        this.f16233o = null;
        this.f16234p = null;
        this.f16219a = kVar;
        this.f16220b = t10;
        this.f16221c = t11;
        this.f16222d = interpolator;
        this.f16223e = interpolator2;
        this.f16224f = interpolator3;
        this.f16225g = f10;
        this.f16226h = f11;
    }

    public a(T t10) {
        this.f16227i = -3987645.8f;
        this.f16228j = -3987645.8f;
        this.f16229k = 784923401;
        this.f16230l = 784923401;
        this.f16231m = Float.MIN_VALUE;
        this.f16232n = Float.MIN_VALUE;
        this.f16233o = null;
        this.f16234p = null;
        this.f16219a = null;
        this.f16220b = t10;
        this.f16221c = t10;
        this.f16222d = null;
        this.f16223e = null;
        this.f16224f = null;
        this.f16225g = Float.MIN_VALUE;
        this.f16226h = Float.valueOf(Float.MAX_VALUE);
    }

    private a(T t10, T t11) {
        this.f16227i = -3987645.8f;
        this.f16228j = -3987645.8f;
        this.f16229k = 784923401;
        this.f16230l = 784923401;
        this.f16231m = Float.MIN_VALUE;
        this.f16232n = Float.MIN_VALUE;
        this.f16233o = null;
        this.f16234p = null;
        this.f16219a = null;
        this.f16220b = t10;
        this.f16221c = t11;
        this.f16222d = null;
        this.f16223e = null;
        this.f16224f = null;
        this.f16225g = Float.MIN_VALUE;
        this.f16226h = Float.valueOf(Float.MAX_VALUE);
    }
}
