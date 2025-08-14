package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class f extends g1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2293a;

    f(Object obj) {
        if (obj != null) {
            this.f2293a = obj;
            return;
        }
        throw new NullPointerException("Null value");
    }

    @NonNull
    public Object b() {
        return this.f2293a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g1) {
            return this.f2293a.equals(((g1) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f2293a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f2293a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
