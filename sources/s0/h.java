package s0;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.n;
import androidx.camera.core.n1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import java.util.concurrent.Executor;

final class h extends p0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f14628a;

    /* renamed from: b  reason: collision with root package name */
    private final n1.m f14629b;

    /* renamed from: c  reason: collision with root package name */
    private final n1.n f14630c;

    /* renamed from: d  reason: collision with root package name */
    private final n1.o f14631d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f14632e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f14633f;

    /* renamed from: g  reason: collision with root package name */
    private final int f14634g;

    /* renamed from: h  reason: collision with root package name */
    private final int f14635h;

    /* renamed from: i  reason: collision with root package name */
    private final int f14636i;

    /* renamed from: j  reason: collision with root package name */
    private final List<n> f14637j;

    h(Executor executor, @Nullable n1.m mVar, @Nullable n1.n nVar, @Nullable n1.o oVar, Rect rect, Matrix matrix, int i10, int i11, int i12, List<n> list) {
        if (executor != null) {
            this.f14628a = executor;
            this.f14629b = mVar;
            this.f14630c = nVar;
            this.f14631d = oVar;
            if (rect != null) {
                this.f14632e = rect;
                if (matrix != null) {
                    this.f14633f = matrix;
                    this.f14634g = i10;
                    this.f14635h = i11;
                    this.f14636i = i12;
                    if (list != null) {
                        this.f14637j = list;
                        return;
                    }
                    throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
                }
                throw new NullPointerException("Null sensorToBufferTransform");
            }
            throw new NullPointerException("Null cropRect");
        }
        throw new NullPointerException("Null appExecutor");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Executor d() {
        return this.f14628a;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f14636i;
    }

    public boolean equals(Object obj) {
        n1.m mVar;
        n1.n nVar;
        n1.o oVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (!this.f14628a.equals(p0Var.d()) || ((mVar = this.f14629b) != null ? !mVar.equals(p0Var.g()) : p0Var.g() != null) || ((nVar = this.f14630c) != null ? !nVar.equals(p0Var.i()) : p0Var.i() != null) || ((oVar = this.f14631d) != null ? !oVar.equals(p0Var.j()) : p0Var.j() != null) || !this.f14632e.equals(p0Var.f()) || !this.f14633f.equals(p0Var.l()) || this.f14634g != p0Var.k() || this.f14635h != p0Var.h() || this.f14636i != p0Var.e() || !this.f14637j.equals(p0Var.m())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect f() {
        return this.f14632e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n1.m g() {
        return this.f14629b;
    }

    /* access modifiers changed from: package-private */
    public int h() {
        return this.f14635h;
    }

    public int hashCode() {
        int i10;
        int i11;
        int hashCode = (this.f14628a.hashCode() ^ 1000003) * 1000003;
        n1.m mVar = this.f14629b;
        int i12 = 0;
        if (mVar == null) {
            i10 = 0;
        } else {
            i10 = mVar.hashCode();
        }
        int i13 = (hashCode ^ i10) * 1000003;
        n1.n nVar = this.f14630c;
        if (nVar == null) {
            i11 = 0;
        } else {
            i11 = nVar.hashCode();
        }
        int i14 = (i13 ^ i11) * 1000003;
        n1.o oVar = this.f14631d;
        if (oVar != null) {
            i12 = oVar.hashCode();
        }
        return ((((((((((((i14 ^ i12) * 1000003) ^ this.f14632e.hashCode()) * 1000003) ^ this.f14633f.hashCode()) * 1000003) ^ this.f14634g) * 1000003) ^ this.f14635h) * 1000003) ^ this.f14636i) * 1000003) ^ this.f14637j.hashCode();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n1.n i() {
        return this.f14630c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n1.o j() {
        return this.f14631d;
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f14634g;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Matrix l() {
        return this.f14633f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<n> m() {
        return this.f14637j;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f14628a + ", inMemoryCallback=" + this.f14629b + ", onDiskCallback=" + this.f14630c + ", outputFileOptions=" + this.f14631d + ", cropRect=" + this.f14632e + ", sensorToBufferTransform=" + this.f14633f + ", rotationDegrees=" + this.f14634g + ", jpegQuality=" + this.f14635h + ", captureMode=" + this.f14636i + ", sessionConfigCameraCaptureCallbacks=" + this.f14637j + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
