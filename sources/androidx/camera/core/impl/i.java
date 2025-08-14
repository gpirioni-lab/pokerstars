package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.r2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class i extends r2.a {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f2307a;

    i(Throwable th2) {
        if (th2 != null) {
            this.f2307a = th2;
            return;
        }
        throw new NullPointerException("Null error");
    }

    @NonNull
    public Throwable a() {
        return this.f2307a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2.a) {
            return this.f2307a.equals(((r2.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f2307a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f2307a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
