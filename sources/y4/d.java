package y4;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private float f16245a;

    /* renamed from: b  reason: collision with root package name */
    private float f16246b;

    public d(float f10, float f11) {
        this.f16245a = f10;
        this.f16246b = f11;
    }

    public boolean a(float f10, float f11) {
        return this.f16245a == f10 && this.f16246b == f11;
    }

    public float b() {
        return this.f16245a;
    }

    public float c() {
        return this.f16246b;
    }

    public void d(float f10, float f11) {
        this.f16245a = f10;
        this.f16246b = f11;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
