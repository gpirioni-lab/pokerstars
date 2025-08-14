package s0;

import a1.l;
import android.util.Size;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.m;

final class b extends m.a {

    /* renamed from: c  reason: collision with root package name */
    private final Size f14596c;

    /* renamed from: d  reason: collision with root package name */
    private final int f14597d;

    /* renamed from: e  reason: collision with root package name */
    private final l<b0> f14598e;

    b(Size size, int i10, l<b0> lVar) {
        if (size != null) {
            this.f14596c = size;
            this.f14597d = i10;
            if (lVar != null) {
                this.f14598e = lVar;
                return;
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null size");
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f14597d;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public l<b0> d() {
        return this.f14598e;
    }

    /* access modifiers changed from: package-private */
    public Size e() {
        return this.f14596c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m.a)) {
            return false;
        }
        m.a aVar = (m.a) obj;
        if (!this.f14596c.equals(aVar.e()) || this.f14597d != aVar.c() || !this.f14598e.equals(aVar.d())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.f14596c.hashCode() ^ 1000003) * 1000003) ^ this.f14597d) * 1000003) ^ this.f14598e.hashCode();
    }

    public String toString() {
        return "In{size=" + this.f14596c + ", format=" + this.f14597d + ", requestEdge=" + this.f14598e + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
