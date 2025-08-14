package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class g extends g2 {

    /* renamed from: a  reason: collision with root package name */
    private final Surface f2296a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f2297b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2298c;

    g(Surface surface, Size size, int i10) {
        if (surface != null) {
            this.f2296a = surface;
            if (size != null) {
                this.f2297b = size;
                this.f2298c = i10;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surface");
    }

    public int b() {
        return this.f2298c;
    }

    @NonNull
    public Size c() {
        return this.f2297b;
    }

    @NonNull
    public Surface d() {
        return this.f2296a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        if (!this.f2296a.equals(g2Var.d()) || !this.f2297b.equals(g2Var.c()) || this.f2298c != g2Var.b()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.f2296a.hashCode() ^ 1000003) * 1000003) ^ this.f2297b.hashCode()) * 1000003) ^ this.f2298c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f2296a + ", size=" + this.f2297b + ", imageFormat=" + this.f2298c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
