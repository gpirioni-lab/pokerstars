package com.pokerstars.mf;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import le.m;
import org.jetbrains.annotations.NotNull;
import qe.e;
import qe.f;
import qe.g;
import qe.h;
import tf.q;
import we.j;
import wf.s0;

public final class j4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final j4 f31247a = new j4();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final MfLobbyService f31248b = MfLobbyService.n1();

    private j4() {
    }

    private final JsonArray a(String str) {
        JsonObject t02 = f31248b.t0();
        return w1.n(t02, "native_pam_screens.r2d." + str);
    }

    private final boolean b(String str, boolean z10) {
        JsonObject t02 = f31248b.t0();
        return w1.p(t02, "native_pam_screens.r2d." + str, z10);
    }

    private final int c(String str, int i10) {
        JsonObject t02 = f31248b.t0();
        return w1.r(t02, "native_pam_screens.r2d." + str, i10);
    }

    private final long d(String str, long j10) {
        JsonObject t02 = f31248b.t0();
        return w1.w(t02, "native_pam_screens.r2d." + str, j10);
    }

    private final JsonObject e(String str) {
        JsonObject t02 = f31248b.t0();
        return w1.u(t02, "native_pam_screens.r2d." + str);
    }

    private final String f(String str) {
        JsonObject t02 = f31248b.t0();
        return w1.z(t02, "native_pam_screens.r2d." + str);
    }

    private final String g(String str, String str2) {
        JsonObject t02 = f31248b.t0();
        String z10 = w1.z(t02, "native_pam_screens.r2d." + str);
        return z10 == null ? str2 : z10;
    }

    private final boolean h0(String str) {
        if (!T()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("native_pam_screens.r2d.");
        sb2.append(str);
        return b2.k(sb2.toString(), false, false, 4, (Object) null);
    }

    public static final boolean l0(@NotNull JsonObject jsonObject) {
        boolean z10;
        boolean z11;
        j4 j4Var = f31247a;
        boolean U = j4Var.U();
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || !F2.getFirstDeposit()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean I = w1.I(jsonObject.get("IS_FROM_R2D"), false);
        if (j4Var.m0() || j4Var.p() == m.StarsWebCashier || j4Var.J()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!U || z10 || I || !z11) {
            return false;
        }
        return true;
    }

    private final List<x1> u(String str) {
        JsonArray a10 = a(str);
        IntRange r10 = m.r(0, a10.size());
        ArrayList arrayList = new ArrayList(s.u(r10, 10));
        Iterator it = r10.iterator();
        while (it.hasNext()) {
            JsonObject L = w1.L(a10.get(((h0) it).nextInt()));
            String z10 = w1.z(L, "value");
            if (z10 == null) {
                z10 = "";
            }
            arrayList.add(new x1(z10, w1.z(L, "prefix"), w1.z(L, "suffix")));
        }
        return arrayList;
    }

    public final long A() {
        return d("smsResendCountdown", 30000);
    }

    public final boolean B() {
        return b("withVerifyMyAccount.defaultDepositCTA", false);
    }

    public final boolean C() {
        return b("withVerifyMyAccount.hideExploreCTA", false);
    }

    public final boolean D() {
        return h0("withActionButtonNextBehaviour");
    }

    public final boolean E() {
        return h0("withAddressLookup");
    }

    public final boolean F() {
        return h0("withAddressLookupResultsNormalize");
    }

    public final boolean G() {
        return h0("withAddressPicker");
    }

    public final boolean H() {
        return h0("withAddressPickerPropertyNumber");
    }

    public final boolean I() {
        return h0("withAddressTownPicker");
    }

    public final boolean J() {
        return h0("withAlternativeDepositLimits");
    }

    public final boolean K() {
        return h0("withCashierBeforeRMF");
    }

    public final boolean L() {
        return h0("withChallengeQuestions");
    }

    public final boolean M() {
        return h0("withChallengeQuestionsLocking");
    }

    public final boolean N() {
        return h0("withDateOfBirthUpdate");
    }

    public final boolean O() {
        if (!h0("withDepositLimits") || (!Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_RMFDepositLimit) && !q.f39876r0 && !h0("withRMFDepositLimits"))) {
            return false;
        }
        return true;
    }

    public final boolean P() {
        return h0("withDepositLimitsLocalCurrency");
    }

    public final boolean Q() {
        return h0("withFiscalCode") && Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_FiscalCode);
    }

    public final boolean R() {
        return h0("forbiddenCharsToastRules");
    }

    public final boolean S() {
        return h0("withGamingLimits");
    }

    public final boolean T() {
        return b2.k("native_pam_screens.r2d", false, false, 4, (Object) null);
    }

    public final boolean U() {
        return h0("rmf");
    }

    public final boolean V() {
        return h0(mpsrvConstants.PYRErrorContextSignUp);
    }

    public final boolean W() {
        return h0("withPlaceOfBirthPicker");
    }

    public final boolean X() {
        return h0("withProofOfID");
    }

    public final boolean Y() {
        return h0("withRMFEndDialog");
    }

    public final boolean Z() {
        return h0("withSMSValidation");
    }

    public final boolean a0() {
        return h0("withSaveData");
    }

    public final boolean b0() {
        return h0("withSingletonFlows");
    }

    public final boolean c0() {
        return h0("withUpperCaseBonusCodeInput");
    }

    public final boolean d0() {
        return h0("withVerifyAccountOnAddressChanged");
    }

    public final boolean e0() {
        return h0("withVerifyMyAccount");
    }

    public final boolean f0() {
        return h0("withWelcomeBonusValidation");
    }

    public final boolean g0() {
        return h0("withWidgetHapticOnSuccess");
    }

    @NotNull
    public final f h(@NotNull s0 s0Var) {
        String name = s0Var.name();
        JsonObject e10 = e("fields-rules." + name);
        j.c(e10, "Validation rule " + s0Var + " is not defined in \"fields-rules\" json config.");
        boolean z10 = true;
        int r10 = w1.r(e10, "min", 1);
        int r11 = w1.r(e10, "max", (int) Authentication.maxNumCharsForUpdateType(s0Var.toPYRUserDataUpdateType()));
        ArrayList<String> c10 = w1.c(w1.n(e10, "charsets"));
        String z11 = w1.z(e10, "forbidden");
        if (z11 == null) {
            z11 = "";
        }
        String str = z11;
        String z12 = w1.z(e10, "regex");
        Regex regex = null;
        if (z12 != null) {
            if (z12.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                regex = new Regex(z12);
            }
        }
        return new f(r10, r11, (String) null, c10, str, regex, 4, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Map<String, String> i() {
        return w1.x(e("addressLookupIncorrectCityMap"));
    }

    public final boolean i0() {
        return h0("isNoDepositLimitsSelected");
    }

    @NotNull
    public final Map<String, String> j() {
        return w1.x(e("addressLookupIncorrectProvincesMap"));
    }

    public final boolean j0() {
        return h0("isWelcomeBonusSelected");
    }

    public final long k() {
        return d("addressPickerDebounceTimeoutMillis", 1000);
    }

    @NotNull
    public final g k0(@NotNull String str) {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        JsonObject e10 = e("number-fields-rules." + str);
        int r10 = w1.r(e10, "min", Integer.MIN_VALUE);
        int r11 = w1.r(e10, "max", Integer.MAX_VALUE);
        String z10 = w1.z(e10, "minValue");
        if (z10 != null) {
            bigDecimal = p.k(z10);
        } else {
            bigDecimal = null;
        }
        String z11 = w1.z(e10, "maxValue");
        if (z11 != null) {
            bigDecimal2 = p.k(z11);
        } else {
            bigDecimal2 = null;
        }
        return new g(r10, r11, w1.z(e10, "prefix"), bigDecimal, bigDecimal2);
    }

    @NotNull
    public final List<x1> l() {
        return u("automatic-withdrawal-limits");
    }

    @NotNull
    public final JsonObject m() {
        return e("r2dBonuses");
    }

    public final boolean m0() {
        boolean z10;
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || !F2.getIsRealMoneyOk()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean K = f31247a.K();
        if (z10 || K) {
            return false;
        }
        return true;
    }

    @NotNull
    public final e n() {
        JsonObject e10 = e("dateConfig");
        String z10 = w1.z(e10, "pattern");
        if (z10 == null) {
            z10 = "dd/MM/yyyy";
        }
        String str = z10;
        String z11 = w1.z(e10, "hint");
        if (z11 == null) {
            z11 = "DD/MM/YYYY";
        }
        String str2 = z11;
        String z12 = w1.z(e10, StyleConstants.PropertyNames.PADDING);
        if (z12 == null) {
            z12 = "01/01/2000";
        }
        return new e(str, str2, z12, w1.r(e10, "minAge", 18), w1.r(e10, "maxAge", 100));
    }

    @NotNull
    public final JsonObject o() {
        return e("deposit-limits-rules");
    }

    @NotNull
    public final m p() {
        m a10 = m.Companion.a(g("depositVariant", "none"));
        return a10 == null ? m.None : a10;
    }

    @NotNull
    public final JsonArray q() {
        return a("filtered-countries");
    }

    @NotNull
    public final String r() {
        String f10 = f("fiscal-code-format");
        return f10 == null ? "*** ******** *****" : f10;
    }

    public final long s() {
        return d("forbiddenCharsToastDuration", ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public final boolean t() {
        return h0("hasCountyLabel");
    }

    public final long v() {
        return d("forbiddenCharsToastRules.millisecondsBetweenChars", C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    public final long w() {
        return d("forbiddenCharsToastRules.minConsecutiveChars", 3);
    }

    public final int x() {
        return c("phone-limit-max", 15);
    }

    @NotNull
    public final List<x1> y() {
        return u("poker-time-limits");
    }

    @NotNull
    public final h z() {
        JsonObject e10 = e("postcode_limits");
        int r10 = w1.r(e10, "min", 7);
        int r11 = w1.r(e10, "max", 7);
        String z10 = w1.z(e10, "prefix");
        boolean p10 = w1.p(e10, "whitespace_separator_allowed", false);
        boolean p11 = w1.p(e10, "hyphen_separator_allowed", false);
        String z11 = w1.z(e10, "allowed_characters");
        if (z11 == null) {
            z11 = "alpha_numeric";
        }
        return new h(r10, r11, z10, p10, p11, z11, w1.p(e10, "trim_whitespace", true));
    }
}
