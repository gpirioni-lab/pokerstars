package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.camera.core.e3;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class i extends e3.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f2226a;

    /* renamed from: b  reason: collision with root package name */
    private final e3 f2227b;

    i(int i10, e3 e3Var) {
        this.f2226a = i10;
        if (e3Var != null) {
            this.f2227b = e3Var;
            return;
        }
        throw new NullPointerException("Null surfaceOutput");
    }

    public int a() {
        return this.f2226a;
    }

    @NonNull
    public e3 b() {
        return this.f2227b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e3.a)) {
            return false;
        }
        e3.a aVar = (e3.a) obj;
        if (this.f2226a != aVar.a() || !this.f2227b.equals(aVar.b())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f2226a ^ 1000003) * 1000003) ^ this.f2227b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f2226a + ", surfaceOutput=" + this.f2227b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
