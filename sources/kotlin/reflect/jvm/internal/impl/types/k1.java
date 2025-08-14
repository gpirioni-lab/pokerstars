package kotlin.reflect.jvm.internal.impl.types;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

public abstract class k1 implements j1 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (a() == j1Var.a() && b() == j1Var.b() && getType().equals(j1Var.getType())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = b().hashCode();
        if (r1.w(getType())) {
            return (hashCode * 31) + 19;
        }
        int i11 = hashCode * 31;
        if (a()) {
            i10 = 17;
        } else {
            i10 = getType().hashCode();
        }
        return i11 + i10;
    }

    public String toString() {
        if (a()) {
            return StyleConstants.SpecialSymbols.WILD_CARD;
        }
        if (b() == v1.INVARIANT) {
            return getType().toString();
        }
        return b() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + getType();
    }
}
