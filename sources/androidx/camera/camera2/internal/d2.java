package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.k0;
import n0.f0;

@RequiresApi
class d2 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f1695a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final f0 f1696b;

    /* renamed from: c  reason: collision with root package name */
    private int f1697c;

    d2(f0 f0Var, int i10) {
        this.f1696b = f0Var;
        this.f1697c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f1695a) {
            i10 = this.f1697c;
        }
        return i10;
    }

    @NonNull
    public Rational b() {
        if (!c()) {
            return Rational.ZERO;
        }
        return (Rational) this.f1696b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
    }

    public boolean c() {
        Range range = (Range) this.f1696b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        if (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) {
            return false;
        }
        return true;
    }

    @NonNull
    public Range<Integer> d() {
        return (Range) this.f1696b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    /* access modifiers changed from: package-private */
    public void e(int i10) {
        synchronized (this.f1695a) {
            this.f1697c = i10;
        }
    }
}
