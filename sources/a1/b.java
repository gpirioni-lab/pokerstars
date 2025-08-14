package a1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.impl.w;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class b<T> extends o<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f28a;

    /* renamed from: b  reason: collision with root package name */
    private final i f29b;

    /* renamed from: c  reason: collision with root package name */
    private final int f30c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f31d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f32e;

    /* renamed from: f  reason: collision with root package name */
    private final int f33f;

    /* renamed from: g  reason: collision with root package name */
    private final Matrix f34g;

    /* renamed from: h  reason: collision with root package name */
    private final w f35h;

    b(T t10, @Nullable i iVar, int i10, Size size, Rect rect, int i11, Matrix matrix, w wVar) {
        if (t10 != null) {
            this.f28a = t10;
            this.f29b = iVar;
            this.f30c = i10;
            if (size != null) {
                this.f31d = size;
                if (rect != null) {
                    this.f32e = rect;
                    this.f33f = i11;
                    if (matrix != null) {
                        this.f34g = matrix;
                        if (wVar != null) {
                            this.f35h = wVar;
                            return;
                        }
                        throw new NullPointerException("Null cameraCaptureResult");
                    }
                    throw new NullPointerException("Null sensorToBufferTransform");
                }
                throw new NullPointerException("Null cropRect");
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null data");
    }

    @NonNull
    public w a() {
        return this.f35h;
    }

    @NonNull
    public Rect b() {
        return this.f32e;
    }

    @NonNull
    public T c() {
        return this.f28a;
    }

    @Nullable
    public i d() {
        return this.f29b;
    }

    public int e() {
        return this.f30c;
    }

    public boolean equals(Object obj) {
        i iVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!this.f28a.equals(oVar.c()) || ((iVar = this.f29b) != null ? !iVar.equals(oVar.d()) : oVar.d() != null) || this.f30c != oVar.e() || !this.f31d.equals(oVar.h()) || !this.f32e.equals(oVar.b()) || this.f33f != oVar.f() || !this.f34g.equals(oVar.g()) || !this.f35h.equals(oVar.a())) {
            return false;
        }
        return true;
    }

    public int f() {
        return this.f33f;
    }

    @NonNull
    public Matrix g() {
        return this.f34g;
    }

    @NonNull
    public Size h() {
        return this.f31d;
    }

    public int hashCode() {
        int i10;
        int hashCode = (this.f28a.hashCode() ^ 1000003) * 1000003;
        i iVar = this.f29b;
        if (iVar == null) {
            i10 = 0;
        } else {
            i10 = iVar.hashCode();
        }
        return ((((((((((((hashCode ^ i10) * 1000003) ^ this.f30c) * 1000003) ^ this.f31d.hashCode()) * 1000003) ^ this.f32e.hashCode()) * 1000003) ^ this.f33f) * 1000003) ^ this.f34g.hashCode()) * 1000003) ^ this.f35h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f28a + ", exif=" + this.f29b + ", format=" + this.f30c + ", size=" + this.f31d + ", cropRect=" + this.f32e + ", rotationDegrees=" + this.f33f + ", sensorToBufferTransform=" + this.f34g + ", cameraCaptureResult=" + this.f35h + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
