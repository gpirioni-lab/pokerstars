package s0;

import a1.o;
import androidx.camera.core.v1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.n;

final class d extends n.a {

    /* renamed from: a  reason: collision with root package name */
    private final o<v1> f14611a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14612b;

    d(o<v1> oVar, int i10) {
        if (oVar != null) {
            this.f14611a = oVar;
            this.f14612b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f14612b;
    }

    /* access modifiers changed from: package-private */
    public o<v1> b() {
        return this.f14611a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n.a)) {
            return false;
        }
        n.a aVar = (n.a) obj;
        if (!this.f14611a.equals(aVar.b()) || this.f14612b != aVar.a()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f14611a.hashCode() ^ 1000003) * 1000003) ^ this.f14612b;
    }

    public String toString() {
        return "In{packet=" + this.f14611a + ", jpegQuality=" + this.f14612b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
