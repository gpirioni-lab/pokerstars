package we;

import android.graphics.Typeface;
import android.icu.text.MessageFormat;
import android.os.Build;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import ld.f0;
import ld.l1;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class p1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p1 f28760a = new p1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f28761b = o.a(a.f28762l);

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f28762l = new a();

        a() {
            super(0);
        }

        public final String invoke() {
            return StandardCharsets.UTF_8.name();
        }
    }

    public static final class b extends URLSpan {
        b(String str) {
            super(str);
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    private p1() {
    }

    @NotNull
    public static final String B(Object obj) {
        return obj instanceof String ? E((String) obj, "") : "";
    }

    @NotNull
    public static final String C(String str) {
        return str == null ? "" : str;
    }

    @NotNull
    public static final Map<String, String> D(Map<String, Object> map) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                String str2 = (String) next.getKey();
                Object value = next.getValue();
                if (value instanceof String) {
                    linkedHashMap.put(str2, value);
                } else {
                    if (value == null || (str = value.toString()) == null) {
                        str = "";
                    }
                    linkedHashMap.put(str2, str);
                }
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public static final String E(String str, @NotNull String str2) {
        return !(str == null || str.length() == 0) ? str : str2;
    }

    @NotNull
    public static final String[] F(@NotNull String str, @NotNull String str2) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @NotNull
    public static final String G(@NotNull String str) {
        String str2;
        String str3 = str;
        if (!s.W(str3, "<a href=\"\">", false, 2, (Object) null)) {
            return str3;
        }
        String str4 = "";
        for (String str5 : s.O0(str, new String[]{"<a href="}, false, 0, 6, (Object) null)) {
            if (r.R(str5, "\"", false, 2, (Object) null)) {
                str2 = "<a href=";
            } else {
                str2 = "";
            }
            String str6 = str2 + str5;
            if (s.W(str6, "<a href=\"\">", false, 2, (Object) null)) {
                str4 = str4 + r.L(r.L(str6, "<a href=\"\">", "", false, 4, (Object) null), "</a>", "", false, 4, (Object) null);
            } else if (r.R(str6, "<a href=", false, 2, (Object) null)) {
                str4 = str4 + str6;
            } else {
                str4 = str4 + str5;
            }
        }
        return str4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001b, code lost:
        r0 = r7;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String H(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            java.lang.CharSequence r7 = kotlin.text.s.n1(r7)
            java.lang.String r7 = r7.toString()
            boolean r0 = kotlin.text.r.E(r7)
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x003c
            r0 = 0
            r1 = 2
            r2 = 0
            java.lang.String r3 = " "
            boolean r0 = kotlin.text.s.W(r7, r3, r0, r1, r2)
            if (r0 == 0) goto L_0x003c
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            java.lang.String r1 = " "
            r0 = r7
            int r6 = kotlin.text.s.l0(r0, r1, r2, r3, r4, r5)
            java.lang.String r1 = " "
            int r0 = kotlin.text.s.q0(r0, r1, r2, r3, r4, r5)
            if (r6 == r0) goto L_0x003c
            int r1 = r0 + 1
            java.lang.CharSequence r7 = kotlin.text.s.D0(r7, r0, r1)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = H(r7)
        L_0x003c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: we.p1.H(java.lang.String):java.lang.String");
    }

    public static /* synthetic */ String c(p1 p1Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return p1Var.a(i10, z10);
    }

    @NotNull
    public static final SpannableString d(@NotNull String str, @NotNull Set<? extends CharacterStyle> set) {
        SpannableString spannableString = new SpannableString(str);
        e(set, spannableString, 0, str.length());
        return spannableString;
    }

    public static final void e(@NotNull Set<? extends CharacterStyle> set, @NotNull Spannable spannable, int i10, int i11) {
        for (CharacterStyle span : set) {
            spannable.setSpan(span, i10, i11, 33);
        }
    }

    @NotNull
    public static final String f(@NotNull String str) {
        boolean z10;
        String[] F = F(str.toLowerCase(Locale.ROOT), StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        StringBuilder sb2 = new StringBuilder();
        int length = F.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = F[i10];
            if (i10 > 0) {
                if (str2.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                }
            }
            String upperCase = str2.substring(0, 1).toUpperCase(Locale.ROOT);
            String substring = str2.substring(1);
            sb2.append(upperCase + substring);
        }
        return sb2.toString();
    }

    @NotNull
    public static final String i(String str, String str2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (str2 == null || str2.length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                s0 s0Var = s0.f39155a;
                return String.format("%s, %s", Arrays.copyOf(new Object[]{str, str2}, 2));
            }
        }
        if (str == null || str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return str;
        }
        if (str2 == null || str2.length() == 0) {
            z13 = true;
        }
        if (!z13) {
            return str2;
        }
        return "";
    }

    public static final boolean j(String str, String str2) {
        return r.B(str, str2, true);
    }

    @NotNull
    public static final String k(String str) {
        boolean z10;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || str.length() != 2) {
            return "";
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        String str2 = new String(Character.toChars((Character.codePointAt(upperCase, 0) - 65) + 127462));
        String str3 = new String(Character.toChars((Character.codePointAt(upperCase, 1) - 65) + 127462));
        return str2 + str3;
    }

    @NotNull
    public static final String l(@NotNull String str, @NotNull String... strArr) {
        boolean z10;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!j.f(z10)) {
            return "";
        }
        String str2 = str;
        int i10 = 0;
        for (String C : strArr) {
            str2 = r.L(str2, "%" + i10, C(C), false, 4, (Object) null);
            i10 = (i10 + 1) % 10;
        }
        return str2;
    }

    @NotNull
    public static final String m(@NotNull String str, int i10, @NotNull Object obj) {
        s0 s0Var = s0.f39155a;
        String w02 = s.w0(str, i10, 0, 2, (Object) null);
        return String.format(w02 + " - %s", Arrays.copyOf(new Object[]{obj}, 1));
    }

    @NotNull
    public static final Spanned n(@NotNull String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, 0);
        }
        return Html.fromHtml(str);
    }

    @NotNull
    public static final String r() {
        return (String) f28761b.getValue();
    }

    @NotNull
    public static final String s(@NotNull String str) {
        int k02 = s.k0(str, '?', 0, false, 6, (Object) null);
        if (k02 > 0) {
            str = str.substring(0, k02);
        }
        if (r.A(str, "/", false, 2, (Object) null)) {
            return str;
        }
        return str + "/";
    }

    public static final boolean t(@NotNull String str) {
        return r.B(str, mpsrvConstants.PYRC2LTrue, true) || r.B(str, mpsrvConstants.PYRC2LFalse, true);
    }

    public static final boolean u(Object obj) {
        return (obj instanceof String) && ((String) obj).length() > 0;
    }

    @NotNull
    public static final String w(String str) {
        return new Regex("\\W+").replace(C(str), "").toLowerCase(Locale.ROOT);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r2 = new kotlin.text.Regex(android.util.Patterns.EMAIL_ADDRESS).replace(r2, "[REDACTED]");
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String x(java.lang.String r2) {
        /*
            if (r2 == 0) goto L_0x0011
            java.util.regex.Pattern r0 = android.util.Patterns.EMAIL_ADDRESS
            kotlin.text.Regex r1 = new kotlin.text.Regex
            r1.<init>((java.util.regex.Pattern) r0)
            java.lang.String r0 = "[REDACTED]"
            java.lang.String r2 = r1.replace(r2, r0)
            if (r2 != 0) goto L_0x0013
        L_0x0011:
            java.lang.String r2 = ""
        L_0x0013:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: we.p1.x(java.lang.String):java.lang.String");
    }

    @NotNull
    public static final String y(@NotNull String str) {
        return (!(str.length() > 0) || str.charAt(0) != '/') ? str : str.substring(1);
    }

    @NotNull
    public static final Spannable z(@NotNull Spannable spannable) {
        for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
            spannable.setSpan(new b(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
        }
        return spannable;
    }

    @NotNull
    @VisibleForTesting
    public final String A(@NotNull String str) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (Character.isLetterOrDigit(charAt)) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    @NotNull
    public final String a(int i10, boolean z10) {
        return b((long) i10, z10);
    }

    @NotNull
    public final String b(long j10, boolean z10) {
        boolean z11;
        long j11 = j10;
        boolean z12 = false;
        if (Build.VERSION.SDK_INT >= 24) {
            String format = MessageFormat.format("{0,ordinal}", Long.valueOf(j10));
            if (z10) {
                return MessageFormat.autoQuoteApostrophe(format);
            }
            return format;
        }
        String[] strArr = {"th", CmcdConfiguration.KEY_STREAM_TYPE, "nd", "rd", "th", "th", "th", "th", "th", "th"};
        long j12 = j11 % ((long) 100);
        if (j12 == 11 || j12 == 12) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || j12 == 13) {
            z12 = true;
        }
        if (z12) {
            return j11 + "th";
        }
        String str = strArr[(int) (j11 % 10)];
        return j11 + str;
    }

    @NotNull
    public final String g(@NotNull String str) {
        boolean z10;
        String str2;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char charAt = str.charAt(0);
        if (Character.isLowerCase(charAt)) {
            str2 = CharsKt__CharJVMKt.c(charAt, Locale.getDefault());
        } else {
            str2 = String.valueOf(charAt);
        }
        sb2.append(str2);
        sb2.append(str.substring(1));
        return sb2.toString();
    }

    @NotNull
    public final String h(@NotNull String str) {
        List<String> O0 = s.O0(str, new String[]{StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(s.u(O0, 10));
        for (String g10 : O0) {
            arrayList.add(f28760a.g(g10));
        }
        return z.r0(arrayList, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final String o(@NotNull String str) {
        return v(str);
    }

    public final Typeface p() {
        return f0.A0().getFontsCache().get(f0.y0(), l1.noto_color_emoji_compat, "noto_color_emoji_compat");
    }

    @NotNull
    public final String q(@NotNull String str) {
        return A(str);
    }

    @NotNull
    @VisibleForTesting
    public final String v(@NotNull String str) {
        return new Regex("[^\\p{ASCII}]").replace(Normalizer.normalize(str, Normalizer.Form.NFD), "");
    }
}
