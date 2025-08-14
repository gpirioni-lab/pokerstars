package we;

import android.text.format.DateFormat;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Configuration;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.b;
import org.joda.time.f;
import org.joda.time.format.a;
import org.joda.time.format.p;
import org.joda.time.g;
import org.joda.time.o;
import org.joda.time.s;

public final class w1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w1 f28803a = new w1();

    private w1() {
    }

    public static final long A(@NotNull String str) {
        if (q.q(str) != null) {
            return ((long) Integer.parseInt(str)) * 1000;
        }
        return 0;
    }

    @NotNull
    public static final String B(long j10) {
        boolean z10;
        Pair D = D(j10, 0, 2, (Object) null);
        if (((CharSequence) D.d()).length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return z2.r("TXTCLI_Re_entry_open_for_N0XN1", (String) D.c(), (String) D.d(), (String) null, (String) null, (String) null, 56, (Object) null);
        }
        return z2.r("TXTCLI_Re_entry_available_until_N0", (String) D.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    @NotNull
    @VisibleForTesting
    public static final Pair<String, String> C(long j10, long j11) {
        String str;
        long j12 = j10 - j11;
        String str2 = "00";
        if (j12 > 0) {
            long j13 = (long) 60;
            long j14 = j12 / j13;
            long j15 = j14 / j13;
            if (j15 / ((long) 24) >= 1) {
                str2 = new SimpleDateFormat("MMM dd HH:mm", Locale.getDefault()).format(new Date(System.currentTimeMillis() + (((long) 1000) * j12)));
                str = "";
            } else if (j15 >= 1 || j14 >= 10) {
                String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j15)}, 1));
                str2 = format;
                str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j14 % j13)}, 1));
            } else {
                String format2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j14)}, 1));
                str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j12 % j13)}, 1));
                str2 = format2;
            }
        } else {
            str = str2;
        }
        return new Pair<>(str2, str);
    }

    public static /* synthetic */ Pair D(long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = Configuration.getServerTime();
        }
        return C(j10, j11);
    }

    @NotNull
    public static final b E(long j10) {
        return G(j10, false, 2, (Object) null);
    }

    @NotNull
    public static final b F(long j10, boolean z10) {
        return new b(f28803a.t(j10, z10), f.k());
    }

    public static /* synthetic */ b G(long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return F(j10, z10);
    }

    public static /* synthetic */ String I(w1 w1Var, long j10, long j11, boolean z10, int i10, Object obj) {
        return w1Var.H(j10, j11, (i10 & 4) != 0 ? false : z10);
    }

    @NotNull
    public static final String J(long j10) {
        return K(j10, Configuration.getServerTime(), f28803a.w(), false);
    }

    @NotNull
    public static final String K(long j10, long j11, boolean z10, boolean z11) {
        b F = F(j10, z11);
        b G = G(j11, false, 2, (Object) null);
        g gVar = new g((s) G, (s) F);
        o c10 = gVar.c();
        if (F.compareTo(G) < 0) {
            return "---";
        }
        if (gVar.compareTo(new o(24, 0, 0, 0).i(G)) < 0) {
            return f28803a.Q(c10, true, true);
        }
        if (gVar.compareTo(new o(48, 0, 0, 0).i(G)) < 0) {
            return z2.r("TXTCLI_1_day", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        return z2.r("TXTCLI_N0_days", String.valueOf(((int) gVar.g()) / 24), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    @NotNull
    public static final String L(long j10, boolean z10) {
        return f28803a.M(new o(j10 * 1000), z10);
    }

    private final String M(o oVar, boolean z10) {
        int i10;
        if (oVar.k() > 0) {
            i10 = 2;
        } else {
            i10 = 1;
        }
        p n10 = new p().e().o(" h", " hrs").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).v(i10).g().n(" min");
        if (z10) {
            n10.k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).i().n(" sec").x();
        }
        return n10.y().e(oVar);
    }

    public static /* synthetic */ String N(long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return L(j10, z10);
    }

    @NotNull
    public static final String O(long j10) {
        return f28803a.P(new o(j10 * 1000));
    }

    private final String P(o oVar) {
        boolean z10 = true;
        if (oVar.k() >= 1) {
            z10 = false;
        }
        p pVar = new p();
        if (oVar.k() > 0) {
            pVar.e().o(CmcdHeadersFactory.STREAMING_FORMAT_HLS, "hrs").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        pVar.g().n("'");
        if (z10) {
            pVar.k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).v(2).i().n("\"");
        }
        return pVar.y().e(oVar);
    }

    private final String Q(o oVar, boolean z10, boolean z11) {
        p pVar = new p();
        if (z11) {
            pVar.v(2).w().e().k(":");
        }
        pVar.v(2).w().g();
        if (z10) {
            pVar.k(":").v(2).i();
        }
        return pVar.y().e(oVar);
    }

    @NotNull
    public static final String R(long j10) {
        return T(f28803a, new o(j10 * 1000), false, false, 6, (Object) null);
    }

    private final String S(o oVar, boolean z10, boolean z11) {
        p pVar = new p();
        if (z11 && oVar.k() > 0) {
            pVar.e().o(CmcdHeadersFactory.STREAMING_FORMAT_HLS, "hrs").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        pVar.w().g().n("'");
        if (z10) {
            pVar.k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).v(2).i().n("\"");
        }
        return pVar.y().e(oVar);
    }

    static /* synthetic */ String T(w1 w1Var, o oVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return w1Var.S(oVar, z10, z11);
    }

    @NotNull
    public static final String V(long j10) {
        if (f28803a.z(j10)) {
            return G(j10, false, 2, (Object) null).r(a.f().q(Locale.getDefault()));
        }
        return "---";
    }

    public static /* synthetic */ String Y(w1 w1Var, long j10, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return w1Var.X(j10, z10, z11);
    }

    @NotNull
    public static final String a(long j10) {
        return c(j10, Configuration.getServerTime(), true, false, 8, (Object) null);
    }

    @NotNull
    @VisibleForTesting
    public static final String b(long j10, long j11, boolean z10, boolean z11) {
        String str;
        b F = F(j10, z10);
        String a10 = p1.f28760a.a(F.A().a(), true);
        int a11 = F.H().a();
        int a12 = F(j11, z10).H().a();
        if (z11) {
            str = " yyyy";
        } else if (a11 != a12) {
            str = " ''yy";
        } else {
            str = "";
        }
        return F.u("MMM '" + a10 + "'" + str);
    }

    public static /* synthetic */ String c(long j10, long j11, boolean z10, boolean z11, int i10, Object obj) {
        return b(j10, j11, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? false : z11);
    }

    @NotNull
    public static final String d(long j10) {
        return e(j10, f28803a.w(), Configuration.getServerTime(), true);
    }

    @NotNull
    @VisibleForTesting
    public static final String e(long j10, boolean z10, long j11, boolean z11) {
        String c10 = c(j10, j11, z11, false, 8, (Object) null);
        String j12 = j(j10, z10, z11);
        return c10 + ", " + j12;
    }

    @NotNull
    public static final String f(long j10) {
        return b(j10, Configuration.getServerTime(), true, true);
    }

    @NotNull
    public static final String g(long j10, long j11) {
        return h(j10, j11, f28803a.w(), true);
    }

    @NotNull
    public static final String h(long j10, long j11, boolean z10, boolean z11) {
        String str;
        boolean z12 = z11;
        b F = F(j10, z12);
        b F2 = F(j11, z12);
        g gVar = new g((s) F2, (s) F);
        if (z10) {
            str = "HH:mm";
        } else {
            str = "hh:mm a";
        }
        if (gVar.compareTo(new o(12, 0, 0, 0).i(F2)) < 0) {
            return F.u(str);
        }
        o oVar = r9;
        o oVar2 = new o(0, 0, 0, 7, 0, 0, 0, 0);
        if (gVar.compareTo(oVar.i(F2)) >= 0) {
            return e(j10, z10, j11, z11);
        }
        return F.u("E, " + str);
    }

    @NotNull
    public static final String i(long j10) {
        return l(j10, f28803a.w(), false, 4, (Object) null);
    }

    @NotNull
    @VisibleForTesting
    public static final String j(long j10, boolean z10, boolean z11) {
        return f28803a.k(F(j10, z11), z10);
    }

    public static /* synthetic */ String l(long j10, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return j(j10, z10, z11);
    }

    public static /* synthetic */ String m(w1 w1Var, b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = w1Var.w();
        }
        return w1Var.k(bVar, z10);
    }

    public static /* synthetic */ Calendar o(w1 w1Var, String str, String str2, Locale locale, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            locale = Locale.getDefault();
        }
        return w1Var.n(str, str2, locale);
    }

    public static /* synthetic */ long q(w1 w1Var, String str, String str2, Locale locale, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            locale = Locale.getDefault();
        }
        return w1Var.p(str, str2, locale);
    }

    private final long t(long j10, boolean z10) {
        if (z10) {
            return ((j10 * 1000) - ((long) f.g("US/Eastern").t((s) null))) + ((long) f.k().t((s) null));
        }
        return j10 * 1000;
    }

    static /* synthetic */ long u(w1 w1Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return w1Var.t(j10, z10);
    }

    private final boolean w() {
        return DateFormat.is24HourFormat(f0.y0());
    }

    @NotNull
    public final String H(long j10, long j11, boolean z10) {
        g gVar = new g((s) G(j10, false, 2, (Object) null), (s) G(Math.max(j10, j11), false, 2, (Object) null));
        p pVar = new p();
        if (gVar.g() == 0) {
            pVar.w();
        } else {
            pVar.e();
            if (z10) {
                pVar.k(":");
            } else {
                pVar.o(CmcdHeadersFactory.STREAMING_FORMAT_HLS, "hrs").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            pVar.w().v(2);
        }
        pVar.g();
        if (z10) {
            pVar.k(":");
        } else {
            pVar.n("'").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        pVar.v(2).i();
        if (!z10) {
            pVar.n("\"");
        }
        try {
            return pVar.y().e(gVar.c());
        } catch (RuntimeException unused) {
            return "";
        }
    }

    @NotNull
    public final String U(long j10, long j11, boolean z10) {
        long j12 = j10;
        long j13 = j11;
        if (j13 - j12 <= 0) {
            return "0\"";
        }
        g gVar = new g(j12, j13);
        p pVar = new p();
        if (gVar.d() <= 0 || !z10) {
            if (gVar.g() == 0) {
                pVar.w();
            } else {
                pVar.e().n(CmcdHeadersFactory.STREAMING_FORMAT_HLS).k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).w().v(2);
            }
            pVar.g().n("'").k(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).v(2).i().n("\"");
        } else {
            String r10 = z2.r("TXTCLI_days", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r11 = z2.r("TXTCLI_day", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            pVar.b().o(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r11, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r10);
        }
        try {
            return pVar.y().e(gVar.c().r(org.joda.time.p.a()));
        } catch (RuntimeException unused) {
            return "";
        }
    }

    @NotNull
    @VisibleForTesting
    public final String W(long j10, long j11, boolean z10, boolean z11, boolean z12) {
        b bVar;
        if (!z12) {
            bVar = new b(1000 * j10, f.k());
        } else {
            bVar = G(j10, false, 2, (Object) null);
        }
        b G = G(j11, false, 2, (Object) null);
        g gVar = new g((s) G, (s) bVar);
        boolean z13 = true;
        if (gVar.compareTo(new o(0).i(G)) < 0) {
            o c10 = gVar.l().c();
            if (z10) {
                return M(c10, true);
            }
            return T(this, c10, false, false, 6, (Object) null);
        } else if (gVar.compareTo(new o(0, 3, 0, 0).i(G)) < 0) {
            return T(this, gVar.c(), false, false, 6, (Object) null);
        } else if (gVar.compareTo(new o(2, 0, 0, 0).i(G)) >= 0) {
            return h(j10, j11, z11, true);
        } else {
            if (!z10 && new o(0, 30, 0, 0).i(G).compareTo(gVar) >= 0) {
                z13 = false;
            }
            o c11 = gVar.c();
            if (z13) {
                return M(c11, false);
            }
            return T(this, c11, false, false, 6, (Object) null);
        }
    }

    @NotNull
    public final String X(long j10, boolean z10, boolean z11) {
        return W(j10, Configuration.getServerTime(), z10, w(), z11);
    }

    @NotNull
    public final String k(@NotNull b bVar, boolean z10) {
        return bVar.u(z10 ? "HH:mm" : "hh:mm a");
    }

    public final Calendar n(String str, @NotNull String str2, @NotNull Locale locale) {
        Long l10;
        if (str != null) {
            try {
                Date parse = new SimpleDateFormat(str2, locale).parse(str);
                if (parse != null) {
                    l10 = Long.valueOf(parse.getTime());
                } else {
                    l10 = null;
                }
                Calendar instance = Calendar.getInstance();
                if (l10 != null) {
                    instance.setTimeInMillis(l10.longValue());
                    return instance;
                }
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    public final long p(String str, @NotNull String str2, @NotNull Locale locale) {
        if (str == null) {
            return 0;
        }
        try {
            Date parse = new SimpleDateFormat(str2, locale).parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0;
        } catch (ParseException unused) {
            return 0;
        }
    }

    @NotNull
    public final String r(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(j10);
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(timeUnit.toSeconds(j10) - TimeUnit.MINUTES.toSeconds(minutes))}, 2));
    }

    @NotNull
    public final Date s() {
        return new b(u(this, Configuration.getServerTime(), false, 2, (Object) null)).o();
    }

    @NotNull
    public final b v() {
        return new b(Configuration.getServerTime() * 1000);
    }

    public final boolean x(long j10) {
        return y(j10, Configuration.getServerTime());
    }

    @VisibleForTesting
    public final boolean y(long j10, long j11) {
        b G = G(j10, false, 2, (Object) null);
        b G2 = G(j11, false, 2, (Object) null);
        if (new g((s) G2, (s) G).compareTo(new o(2, 0, 0, 0).i(G2)) < 0) {
            return true;
        }
        return false;
    }

    public final boolean z(long j10) {
        return j10 != -1;
    }
}
