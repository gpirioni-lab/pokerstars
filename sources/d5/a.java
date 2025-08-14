package d5;

import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\u001a\f\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0000*\u00020\u0002H\u0002\"\u001a\u0010\u0007\u001a\u00020\u00008\u0002XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"", "b", "", "a", "Ljava/lang/String;", "getRESERVED_CHARS$annotations", "()V", "RESERVED_CHARS", "apollo-api"}, k = 2, mv = {1, 5, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f10975a = "!#$&'\"()*+,/:;=?@[]{}% ";

    private static final String a(char c10) {
        return ('%' + Integer.toString(c10, CharsKt__CharJVMKt.checkRadix(16))).toUpperCase(Locale.ROOT);
    }

    @NotNull
    public static final String b(@NotNull String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (s.V(f10975a, charAt, false, 2, (Object) null)) {
                sb2.append(a(charAt));
            } else {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }
}
