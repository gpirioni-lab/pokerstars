package jo;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f42429a = Pattern.compile("[\\\\&]");

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f42430b = Pattern.compile("\\\\[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]|&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f42431c = Pattern.compile("(%[a-fA-F0-9]{0,2}|[^:/?#@!$&'()*+,;=a-zA-Z0-9\\-._~])");
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final char[] f42432d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f42433e = Pattern.compile("[ \t\r\n]+");

    /* renamed from: f  reason: collision with root package name */
    private static final c f42434f = new C0772a();

    /* renamed from: g  reason: collision with root package name */
    private static final c f42435g = new b();

    /* renamed from: jo.a$a  reason: collision with other inner class name */
    static class C0772a implements c {
        C0772a() {
        }

        public void a(String str, StringBuilder sb2) {
            if (str.charAt(0) == '\\') {
                sb2.append(str, 1, str.length());
            } else {
                sb2.append(b.a(str));
            }
        }
    }

    static class b implements c {
        b() {
        }

        public void a(String str, StringBuilder sb2) {
            if (!str.startsWith("%")) {
                for (byte b10 : str.getBytes(Charset.forName(WebComponentsConstants.UTF_8))) {
                    sb2.append('%');
                    sb2.append(a.f42432d[(b10 >> 4) & 15]);
                    sb2.append(a.f42432d[b10 & 15]);
                }
            } else if (str.length() == 3) {
                sb2.append(str);
            } else {
                sb2.append("%25");
                sb2.append(str, 1, str.length());
            }
        }
    }

    private interface c {
        void a(String str, StringBuilder sb2);
    }

    public static String b(String str) {
        return f42433e.matcher(str.trim().toLowerCase(Locale.ROOT)).replaceAll(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
    }

    public static String c(String str) {
        return b(str.substring(1, str.length() - 1));
    }

    private static String d(Pattern pattern, String str, c cVar) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 16);
        int i10 = 0;
        do {
            sb2.append(str, i10, matcher.start());
            cVar.a(matcher.group(), sb2);
            i10 = matcher.end();
        } while (matcher.find());
        if (i10 != str.length()) {
            sb2.append(str, i10, str.length());
        }
        return sb2.toString();
    }

    public static String e(String str) {
        if (f42429a.matcher(str).find()) {
            return d(f42430b, str, f42434f);
        }
        return str;
    }
}
