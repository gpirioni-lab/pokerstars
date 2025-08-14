package b1;

import androidx.annotation.NonNull;
import b1.z0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class l extends z0 {

    /* renamed from: d  reason: collision with root package name */
    private final int f7858d;

    /* renamed from: e  reason: collision with root package name */
    private final z0.a f7859e;

    l(int i10, z0.a aVar) {
        this.f7858d = i10;
        if (aVar != null) {
            this.f7859e = aVar;
            return;
        }
        throw new NullPointerException("Null streamState");
    }

    public int a() {
        return this.f7858d;
    }

    @NonNull
    public z0.a b() {
        return this.f7859e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (this.f7858d != z0Var.a() || !this.f7859e.equals(z0Var.b())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f7858d ^ 1000003) * 1000003) ^ this.f7859e.hashCode();
    }

    public String toString() {
        return "StreamInfo{id=" + this.f7858d + ", streamState=" + this.f7859e + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
