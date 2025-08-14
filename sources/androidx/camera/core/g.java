package androidx.camera.core;

import androidx.annotation.Nullable;
import androidx.camera.core.w;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class g extends w.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f2193a;

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f2194b;

    g(int i10, @Nullable Throwable th2) {
        this.f2193a = i10;
        this.f2194b = th2;
    }

    @Nullable
    public Throwable c() {
        return this.f2194b;
    }

    public int d() {
        return this.f2193a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w.a)) {
            return false;
        }
        w.a aVar = (w.a) obj;
        if (this.f2193a == aVar.d()) {
            Throwable th2 = this.f2194b;
            if (th2 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (th2.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = (this.f2193a ^ 1000003) * 1000003;
        Throwable th2 = this.f2194b;
        if (th2 == null) {
            i10 = 0;
        } else {
            i10 = th2.hashCode();
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "StateError{code=" + this.f2193a + ", cause=" + this.f2194b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
