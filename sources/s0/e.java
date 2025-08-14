package s0;

import a1.o;
import androidx.annotation.NonNull;
import androidx.camera.core.n1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.r;

final class e extends r.a {

    /* renamed from: a  reason: collision with root package name */
    private final o<byte[]> f14618a;

    /* renamed from: b  reason: collision with root package name */
    private final n1.o f14619b;

    e(o<byte[]> oVar, n1.o oVar2) {
        if (oVar != null) {
            this.f14618a = oVar;
            if (oVar2 != null) {
                this.f14619b = oVar2;
                return;
            }
            throw new NullPointerException("Null outputFileOptions");
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public n1.o a() {
        return this.f14619b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public o<byte[]> b() {
        return this.f14618a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.a)) {
            return false;
        }
        r.a aVar = (r.a) obj;
        if (!this.f14618a.equals(aVar.b()) || !this.f14619b.equals(aVar.a())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f14618a.hashCode() ^ 1000003) * 1000003) ^ this.f14619b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f14618a + ", outputFileOptions=" + this.f14619b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
