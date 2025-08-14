package s0;

import a1.l;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.a0;

final class f extends a0.a {

    /* renamed from: a  reason: collision with root package name */
    private final l<a0.b> f14621a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14622b;

    f(l<a0.b> lVar, int i10) {
        if (lVar != null) {
            this.f14621a = lVar;
            this.f14622b = i10;
            return;
        }
        throw new NullPointerException("Null edge");
    }

    /* access modifiers changed from: package-private */
    public l<a0.b> a() {
        return this.f14621a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f14622b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.a)) {
            return false;
        }
        a0.a aVar = (a0.a) obj;
        if (!this.f14621a.equals(aVar.a()) || this.f14622b != aVar.b()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f14621a.hashCode() ^ 1000003) * 1000003) ^ this.f14622b;
    }

    public String toString() {
        return "In{edge=" + this.f14621a + ", format=" + this.f14622b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
