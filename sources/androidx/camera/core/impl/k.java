package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class k extends u2 {

    /* renamed from: a  reason: collision with root package name */
    private final Size f2311a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f2312b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2313c;

    k(Size size, Size size2, Size size3) {
        if (size != null) {
            this.f2311a = size;
            if (size2 != null) {
                this.f2312b = size2;
                if (size3 != null) {
                    this.f2313c = size3;
                    return;
                }
                throw new NullPointerException("Null recordSize");
            }
            throw new NullPointerException("Null previewSize");
        }
        throw new NullPointerException("Null analysisSize");
    }

    @NonNull
    public Size b() {
        return this.f2311a;
    }

    @NonNull
    public Size c() {
        return this.f2312b;
    }

    @NonNull
    public Size d() {
        return this.f2313c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        if (!this.f2311a.equals(u2Var.b()) || !this.f2312b.equals(u2Var.c()) || !this.f2313c.equals(u2Var.d())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.f2311a.hashCode() ^ 1000003) * 1000003) ^ this.f2312b.hashCode()) * 1000003) ^ this.f2313c.hashCode();
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f2311a + ", previewSize=" + this.f2312b + ", recordSize=" + this.f2313c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
