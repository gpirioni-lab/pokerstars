package s0;

import a1.l;
import androidx.camera.core.v1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.m;

final class c extends m.b {

    /* renamed from: a  reason: collision with root package name */
    private final l<v1> f14607a;

    /* renamed from: b  reason: collision with root package name */
    private final l<b0> f14608b;

    /* renamed from: c  reason: collision with root package name */
    private final int f14609c;

    c(l<v1> lVar, l<b0> lVar2, int i10) {
        if (lVar != null) {
            this.f14607a = lVar;
            if (lVar2 != null) {
                this.f14608b = lVar2;
                this.f14609c = i10;
                return;
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null imageEdge");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f14609c;
    }

    /* access modifiers changed from: package-private */
    public l<v1> b() {
        return this.f14607a;
    }

    /* access modifiers changed from: package-private */
    public l<b0> c() {
        return this.f14608b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m.b)) {
            return false;
        }
        m.b bVar = (m.b) obj;
        if (!this.f14607a.equals(bVar.b()) || !this.f14608b.equals(bVar.c()) || this.f14609c != bVar.a()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.f14607a.hashCode() ^ 1000003) * 1000003) ^ this.f14608b.hashCode()) * 1000003) ^ this.f14609c;
    }

    public String toString() {
        return "Out{imageEdge=" + this.f14607a + ", requestEdge=" + this.f14608b + ", format=" + this.f14609c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
