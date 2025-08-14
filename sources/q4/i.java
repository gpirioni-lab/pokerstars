package q4;

import androidx.annotation.Nullable;
import androidx.core.util.d;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class i<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    T f13917a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    T f13918b;

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void b(T t10, T t11) {
        this.f13917a = t10;
        this.f13918b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!a(dVar.f4668a, this.f13917a) || !a(dVar.f4669b, this.f13918b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        T t10 = this.f13917a;
        int i10 = 0;
        int hashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f13918b;
        if (t11 != null) {
            i10 = t11.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "Pair{" + this.f13917a + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f13918b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
