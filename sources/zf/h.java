package zf;

import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import sk.r;
import we.p1;

public final class h implements o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40961a = "i18n";

    private enum a {
        CAPITALIZE("^"),
        UPPERCASE("+"),
        LOWERCASE("-"),
        REMOVE_NEW_LINES("!"),
        CONDENSED_SPACES("="),
        NON_DYNAMIC(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
        
        @NotNull
        private final String value;

        private a(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40962a;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                zf.h$a[] r0 = zf.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                zf.h$a r1 = zf.h.a.CAPITALIZE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                zf.h$a r1 = zf.h.a.UPPERCASE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                zf.h$a r1 = zf.h.a.LOWERCASE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                zf.h$a r1 = zf.h.a.REMOVE_NEW_LINES     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                zf.h$a r1 = zf.h.a.CONDENSED_SPACES     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                zf.h$a r1 = zf.h.a.NON_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f40962a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: zf.h.b.<clinit>():void");
        }
    }

    private final a a(String str) {
        for (a aVar : a.values()) {
            if (s.W(str, aVar.getValue(), false, 2, (Object) null)) {
                return aVar;
            }
        }
        return null;
    }

    @NotNull
    public String getKey() {
        return this.f40961a;
    }

    public boolean staticTransformer() {
        return true;
    }

    @NotNull
    public String transform(@NotNull String str) {
        String str2;
        a a10 = a(str);
        if (a10 != null) {
            String L = r.L(str, a10.getValue(), "", false, 4, (Object) null);
            String r10 = z2.r(L, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            switch (b.f40962a[a10.ordinal()]) {
                case 1:
                    str2 = p1.f(r10);
                    break;
                case 2:
                    str2 = r10.toUpperCase(Locale.ROOT);
                    break;
                case 3:
                    str2 = r10.toLowerCase(Locale.ROOT);
                    break;
                case 4:
                    str2 = r.L(r10, "\n", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null);
                    break;
                case 5:
                    str2 = r.L(r10, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, " ", false, 4, (Object) null);
                    break;
                case 6:
                    str2 = z2.x(L, false, 2, (Object) null);
                    break;
                default:
                    throw new r();
            }
            if (str2 != null) {
                return str2;
            }
        }
        return z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }
}
