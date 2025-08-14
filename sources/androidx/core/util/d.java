package androidx.core.util;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class d<F, S> {

    /* renamed from: a  reason: collision with root package name */
    public final F f4668a;

    /* renamed from: b  reason: collision with root package name */
    public final S f4669b;

    public d(F f10, S s10) {
        this.f4668a = f10;
        this.f4669b = s10;
    }

    @NonNull
    public static <A, B> d<A, B> a(A a10, B b10) {
        return new d<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!c.a(dVar.f4668a, this.f4668a) || !c.a(dVar.f4669b, this.f4669b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        F f10 = this.f4668a;
        int i10 = 0;
        int hashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f4669b;
        if (s10 != null) {
            i10 = s10.hashCode();
        }
        return hashCode ^ i10;
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.f4668a + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f4669b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
