package q4;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final PointF f13882a;

    /* renamed from: b  reason: collision with root package name */
    private final PointF f13883b;

    /* renamed from: c  reason: collision with root package name */
    private final PointF f13884c;

    public a() {
        this.f13882a = new PointF();
        this.f13883b = new PointF();
        this.f13884c = new PointF();
    }

    public PointF a() {
        return this.f13882a;
    }

    public PointF b() {
        return this.f13883b;
    }

    public PointF c() {
        return this.f13884c;
    }

    public void d(float f10, float f11) {
        this.f13882a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f13883b.set(f10, f11);
    }

    public void f(float f10, float f11) {
        this.f13884c.set(f10, f11);
    }

    @SuppressLint({"DefaultLocale"})
    @NonNull
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.f13884c.x), Float.valueOf(this.f13884c.y), Float.valueOf(this.f13882a.x), Float.valueOf(this.f13882a.y), Float.valueOf(this.f13883b.x), Float.valueOf(this.f13883b.y)});
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f13882a = pointF;
        this.f13883b = pointF2;
        this.f13884c = pointF3;
    }
}
