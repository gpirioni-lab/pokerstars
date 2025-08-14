package x4;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private float f16156a;

    /* renamed from: b  reason: collision with root package name */
    private int f16157b;

    public void a(float f10) {
        float f11 = this.f16156a + f10;
        this.f16156a = f11;
        int i10 = this.f16157b + 1;
        this.f16157b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f16156a = f11 / 2.0f;
            this.f16157b = i10 / 2;
        }
    }
}
