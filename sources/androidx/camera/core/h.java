package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.v2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class h extends c2 {

    /* renamed from: a  reason: collision with root package name */
    private final v2 f2204a;

    /* renamed from: b  reason: collision with root package name */
    private final long f2205b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2206c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f2207d;

    h(v2 v2Var, long j10, int i10, Matrix matrix) {
        if (v2Var != null) {
            this.f2204a = v2Var;
            this.f2205b = j10;
            this.f2206c = i10;
            if (matrix != null) {
                this.f2207d = matrix;
                return;
            }
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        throw new NullPointerException("Null tagBundle");
    }

    @NonNull
    public v2 b() {
        return this.f2204a;
    }

    public int c() {
        return this.f2206c;
    }

    @NonNull
    public Matrix d() {
        return this.f2207d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        if (!this.f2204a.equals(c2Var.b()) || this.f2205b != c2Var.getTimestamp() || this.f2206c != c2Var.c() || !this.f2207d.equals(c2Var.d())) {
            return false;
        }
        return true;
    }

    public long getTimestamp() {
        return this.f2205b;
    }

    public int hashCode() {
        long j10 = this.f2205b;
        return ((((((this.f2204a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f2206c) * 1000003) ^ this.f2207d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f2204a + ", timestamp=" + this.f2205b + ", rotationDegrees=" + this.f2206c + ", sensorToBufferTransformMatrix=" + this.f2207d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
