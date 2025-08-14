package s0;

import androidx.annotation.NonNull;
import androidx.camera.core.v1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.a0;

final class g extends a0.b {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f14624a;

    /* renamed from: b  reason: collision with root package name */
    private final v1 f14625b;

    g(b0 b0Var, v1 v1Var) {
        if (b0Var != null) {
            this.f14624a = b0Var;
            if (v1Var != null) {
                this.f14625b = v1Var;
                return;
            }
            throw new NullPointerException("Null imageProxy");
        }
        throw new NullPointerException("Null processingRequest");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public v1 a() {
        return this.f14625b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public b0 b() {
        return this.f14624a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0.b)) {
            return false;
        }
        a0.b bVar = (a0.b) obj;
        if (!this.f14624a.equals(bVar.b()) || !this.f14625b.equals(bVar.a())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f14624a.hashCode() ^ 1000003) * 1000003) ^ this.f14625b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f14624a + ", imageProxy=" + this.f14625b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
