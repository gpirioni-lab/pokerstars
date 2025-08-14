package androidx.camera.camera2.internal;

import androidx.annotation.RequiresApi;
import androidx.camera.core.y3;

@RequiresApi
class k3 implements y3 {

    /* renamed from: a  reason: collision with root package name */
    private float f1864a;

    /* renamed from: b  reason: collision with root package name */
    private final float f1865b;

    /* renamed from: c  reason: collision with root package name */
    private final float f1866c;

    /* renamed from: d  reason: collision with root package name */
    private float f1867d;

    k3(float f10, float f11) {
        this.f1865b = f10;
        this.f1866c = f11;
    }

    private float e(float f10) {
        float f11 = this.f1865b;
        float f12 = this.f1866c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    public float a() {
        return this.f1865b;
    }

    public float b() {
        return this.f1867d;
    }

    public float c() {
        return this.f1866c;
    }

    public float d() {
        return this.f1864a;
    }

    /* access modifiers changed from: package-private */
    public void f(float f10) throws IllegalArgumentException {
        if (f10 > this.f1865b || f10 < this.f1866c) {
            throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f1866c + " , " + this.f1865b + "]");
        }
        this.f1864a = f10;
        this.f1867d = e(f10);
    }
}
