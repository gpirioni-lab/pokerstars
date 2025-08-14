package we;

import android.net.Uri;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.plaid.internal.f;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.b;
import org.joda.time.l;
import org.joda.time.w;
import tf.q;

public final class e1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e1 f28649a = new e1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static b f28650b = new b();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final MfRAMService f28651c = MfRAMService.R1();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final JsonElement f28652d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f28653e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f28654f;

    /* renamed from: g  reason: collision with root package name */
    private static final int f28655g;

    /* renamed from: h  reason: collision with root package name */
    private static final int f28656h;

    /* renamed from: i  reason: collision with root package name */
    private static final int f28657i;

    /* renamed from: j  reason: collision with root package name */
    private static final int f28658j;

    /* renamed from: k  reason: collision with root package name */
    private static final int f28659k;

    /* renamed from: l  reason: collision with root package name */
    private static final int f28660l;

    /* renamed from: m  reason: collision with root package name */
    private static final int f28661m;

    /* renamed from: n  reason: collision with root package name */
    private static final int f28662n;

    static {
        JsonElement jsonElement = MfLobbyService.n1().t0().get("nps-widget");
        f28652d = jsonElement;
        String z10 = w1.z(jsonElement, "base_url");
        if (z10 == null) {
            z10 = "https://surveys.rationalgroup.com/index.php/437288/newtest/Y";
        }
        f28653e = z10;
        f28654f = w1.r(jsonElement, "auto_dismiss_seconds", 5);
        f28655g = w1.r(jsonElement, "inactivity_time_seconds", 3);
        f28656h = w1.r(jsonElement, "min_login_time_seconds", f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE);
        f28657i = w1.r(jsonElement, "login_counter_grater_than", 15);
        f28658j = w1.r(jsonElement, "has_logged_last_x_days", 7);
        f28659k = w1.r(jsonElement, "has_scored_last_x_days", 90);
        f28660l = w1.r(jsonElement, "has_dismissed_last_x_days", 3);
        f28661m = w1.r(jsonElement, "unhappy_range_value", 6);
        f28662n = w1.r(jsonElement, "happy_range_value", 8);
    }

    private e1() {
    }

    public static final int f() {
        return f28655g;
    }

    private final boolean i() {
        long n10 = f4.f31157e.a().n("mfprefs_nps_timestamp_on_dismiss");
        if (n10 > 0) {
            return new b(n10).G().toInstant().m(new b().B(f28660l).G().toInstant());
        }
        return false;
    }

    private final boolean j() {
        Long V1 = f28651c.V1();
        if (V1 == null) {
            V1 = -1L;
        }
        long longValue = V1.longValue();
        if (!w1.f28803a.z(longValue)) {
            return false;
        }
        b bVar = new b((Object) w1.G(longValue, false, 2, (Object) null));
        l instant = new b().B(f28658j).G().toInstant();
        l instant2 = new b().G().toInstant();
        if (!bVar.m(instant) || !bVar.f(instant2)) {
            return false;
        }
        return true;
    }

    private final boolean k() {
        long n10 = f4.f31157e.a().n("mfprefs_nps_timestamp_on_score");
        if (n10 > 0) {
            return new b(n10).G().toInstant().m(new b().B(f28659k).G().toInstant());
        }
        return false;
    }

    private final boolean l() {
        if (w.p(new b((Object) f28650b).toInstant(), new b().toInstant()).n() >= f28656h) {
            return true;
        }
        return false;
    }

    private final boolean m() {
        if (f4.f31157e.a().n("mfprefs_app_login_counter") > ((long) f28657i)) {
            return true;
        }
        return false;
    }

    public final boolean a() {
        if (!k1.NPS.on() || k() || i() || !l() || !j() || !m()) {
            return false;
        }
        return true;
    }

    @NotNull
    public final String b() {
        return f28653e;
    }

    @NotNull
    public final String c() {
        String z10 = w1.z(w1.u(f28652d, "dismiss"), "baseUrl");
        if (z10 == null) {
            return "https://surveys.rationalgroup.com/index.php/988931";
        }
        return z10;
    }

    public final String d(@NotNull String str, int i10) {
        String str2;
        String lastPathSegment = UrlUtils.safeParseUri("NpsUtils - 1", str).getLastPathSegment();
        if (lastPathSegment == null) {
            return null;
        }
        JsonObject u10 = w1.u(f28652d, "full_survey");
        String valueOf = String.valueOf(w1.r(u10, "questionId", 1258));
        String valueOf2 = String.valueOf(w1.r(u10, "paramScore", 9936));
        String valueOf3 = String.valueOf(w1.r(u10, "paramWebId", 9937));
        String valueOf4 = String.valueOf(w1.r(u10, "paramTest", 9938));
        String z10 = w1.z(u10, "paramLanguage");
        if (z10 == null) {
            z10 = "lang";
        }
        String str3 = lastPathSegment + "X" + valueOf;
        MfRAMService R1 = MfRAMService.R1();
        Uri.Builder appendQueryParameter = UrlUtils.safeParseUri("NpsUtils - 1", str).buildUpon().appendQueryParameter(z10, u.B1(f0.D0(), 2));
        String str4 = str3 + "X" + valueOf3;
        UserInfo F2 = R1.F2();
        if (F2 == null || (str2 = F2.getWebId()) == null) {
            str2 = "";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter(str4, str2).appendQueryParameter(str3 + "X" + valueOf2, String.valueOf(i10));
        if (!MfRAMService.R1().N3().booleanValue()) {
            appendQueryParameter2.appendQueryParameter(str3 + "X" + valueOf4, mpsrvConstants.PYRC2LTrue);
        }
        return appendQueryParameter2.build().toString();
    }

    public final int e() {
        return f28662n;
    }

    @NotNull
    public final Map<String, String> g(int i10) {
        String str;
        JsonObject u10 = w1.u(f28652d, "dismiss");
        String valueOf = String.valueOf(w1.r(u10, "surveyId", 988931));
        String valueOf2 = String.valueOf(w1.r(u10, "questionId", 1256));
        String valueOf3 = String.valueOf(w1.r(u10, "paramWebId", 9921));
        String valueOf4 = String.valueOf(w1.r(u10, "paramPlatform", 9922));
        String valueOf5 = String.valueOf(w1.r(u10, "paramVertical", 9923));
        String valueOf6 = String.valueOf(w1.r(u10, "paramBrand", 9924));
        String valueOf7 = String.valueOf(w1.r(u10, "paramLicense", 9929));
        String valueOf8 = String.valueOf(w1.r(u10, "paramTest", 9931));
        String valueOf9 = String.valueOf(w1.r(u10, "paramScreen", 9925));
        String str2 = valueOf + "X" + valueOf2;
        MfRAMService R1 = MfRAMService.R1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = str2 + "X" + valueOf3;
        UserInfo F2 = R1.F2();
        if (F2 == null || (str = F2.getWebId()) == null) {
            str = "";
        }
        linkedHashMap.put(str3, str);
        linkedHashMap.put(str2 + "X" + valueOf4, "mobile");
        linkedHashMap.put(str2 + "X" + valueOf5, l1.a().toLowerCase(Locale.ROOT));
        linkedHashMap.put(str2 + "X" + valueOf6, l1.e());
        linkedHashMap.put(str2 + "X" + valueOf7, q.f39874p0.c().o());
        linkedHashMap.put(str2 + "X" + valueOf9, String.valueOf(i10));
        if (!MfRAMService.R1().N3().booleanValue()) {
            linkedHashMap.put(str2 + "X" + valueOf8, mpsrvConstants.PYRC2LTrue);
        }
        return linkedHashMap;
    }

    public final int h() {
        return f28661m;
    }

    public final void n() {
        f28650b = new b();
    }
}
