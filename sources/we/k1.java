package we;

import android.text.InputFilter;
import android.text.Spanned;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.text.Regex;

public final class k1 implements InputFilter {
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        String str;
        String str2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        String replace = new Regex("\\s+").replace(str, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        if (spanned != null) {
            str2 = spanned.toString();
        } else {
            str2 = null;
        }
        if (str2 != null) {
            str3 = str2;
        }
        Character v12 = u.v1(replace);
        boolean z15 = false;
        if (v12 == null || !CharsKt__CharJVMKt.b(v12.charValue())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (str3.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return s.n1(replace).toString();
            }
            if (i12 <= 0 || !CharsKt__CharJVMKt.b(str3.charAt(i12 - 1))) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (i13 >= str3.length() || !CharsKt__CharJVMKt.b(str3.charAt(i13))) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (i12 == 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z12 || z13 || z14) {
                return s.n1(replace).toString();
            }
        }
        if (charSequence != null && replace.length() == charSequence.length()) {
            z15 = true;
        }
        if (!z15) {
            return replace;
        }
        return null;
    }
}
