package rb;

import java.util.List;
import kotlin.Metadata;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0004\u001a\u0012\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004*\u00020\u0000H\u0002\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007¨\u0006\t"}, d2 = {"", "value", "", "a", "", "b", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "VERSION_REGEX", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Regex f27795a = new Regex("^\\d+(\\.\\d+)?(\\.\\d+)?");

    public static final boolean a(@NotNull String str, @NotNull String str2) {
        int i10;
        Integer q10;
        Integer q11;
        if ((!r.E(str)) && f27795a.g(str) && r.E(str2)) {
            return true;
        }
        if ((r.E(str) && (!r.E(str2)) && f27795a.g(str2)) || str.equals(str2)) {
            return false;
        }
        List<String> b10 = b(str);
        List<String> b11 = b(str2);
        int max = Math.max(b10.size(), b11.size());
        for (int i11 = 0; i11 < max; i11++) {
            String str3 = (String) z.k0(b10, i11);
            int i12 = Integer.MAX_VALUE;
            if (str3 == null || (q11 = q.q(str3)) == null) {
                i10 = Integer.MAX_VALUE;
            } else {
                i10 = q11.intValue();
            }
            String str4 = (String) z.k0(b11, i11);
            if (!(str4 == null || (q10 = q.q(str4)) == null)) {
                i12 = q10.intValue();
            }
            if (i10 > i12) {
                return true;
            }
        }
        return false;
    }

    private static final List<String> b(String str) {
        String value;
        MatchResult matchResult = (MatchResult) q.A(Regex.e(f27795a, str, 0, 2, (Object) null));
        if (!(matchResult == null || (value = matchResult.getValue()) == null)) {
            System.out.println(value);
            List<String> O0 = s.O0(value, new String[]{"."}, false, 0, 6, (Object) null);
            if (O0 != null) {
                return O0;
            }
        }
        return q.e("-2147483648");
    }
}
