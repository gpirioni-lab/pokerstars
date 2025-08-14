package wf;

import android.os.Bundle;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import ce.n;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.AdaptiveDialogActivity;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.components.StarsWebCashierWebViewContainer;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.GameLimitsUpdateReply;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.MapStringString;
import com.pokerstars.mpsrv.MapUserDataUpdateToString;
import com.pokerstars.mpsrv.PYRErrCodes;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRPGADErrorCodes;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorLimitInfo;
import com.pokerstars.mpsrv.VectorLimitInfoUpdateReply;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.f;
import hf.u0;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.l0;
import le.m;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i1;
import we.j1;
import we.p1;
import we.z;
import wf.e0;

public final class p {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f40672j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final ge.f f40673a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final l0 f40674b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f40675c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Button f40676d;

    /* renamed from: e  reason: collision with root package name */
    private Authentication.Listener f40677e;

    /* renamed from: f  reason: collision with root package name */
    private MfCashierServiceDelegate f40678f;

    /* renamed from: g  reason: collision with root package name */
    private t6 f40679g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f40680h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f40681i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40682a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mpsrv.PYRLimitType[] r0 = com.pokerstars.mpsrv.PYRLimitType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_PokerTimeLimit     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_AutoWithdrawalLimit     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_PokerAccumulatedBuyIn     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_SportAccumulatedLimit     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f40682a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wf.p.b.<clinit>():void");
        }
    }

    public static final class c extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f40683a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p f40684b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ LinkedList<String> f40685c;

        c(boolean z10, p pVar, LinkedList<String> linkedList) {
            this.f40683a = z10;
            this.f40684b = pVar;
            this.f40685c = linkedList;
        }

        private final void c(String str) {
            this.f40684b.u();
            Button h10 = this.f40684b.f40676d;
            if (h10 != null) {
                h10.setEnabled(true);
            }
            we.h.j(str, (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
            ge.f j10 = this.f40684b.f40673a;
            if (j10 != null) {
                j10.f0(false);
            }
        }

        private final void d() {
            this.f40684b.u();
            this.f40684b.z(this.f40685c);
        }

        /* access modifiers changed from: private */
        public static final void e() {
        }

        /* access modifiers changed from: private */
        public static final void f() {
        }

        public void onCreateNewAccount(long j10) {
            super.onCreateNewAccount(j10);
            f4 a10 = f4.f31157e.a();
            a10.z("mfprefs_touchid_on", false);
            a10.z("mfprefs_touchid_prompt_done", false);
        }

        public void onCreateNewAccountError(@NotNull Error error) {
            boolean z10;
            super.onCreateNewAccountError(error);
            String C = p1.C(error.getErrStr());
            if (C.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                C = p1.C(Translation.translate("TXTCLI_Internal_Error_XN0_N1XX_Please_ELL", "-999", "SIGNUP.CREATE"));
            }
            c(C);
        }

        public void onSetGameLimits(long j10, GameLimitsUpdateReply gameLimitsUpdateReply) {
            Error error;
            super.onSetGameLimits(j10, gameLimitsUpdateReply);
            if (gameLimitsUpdateReply != null) {
                error = gameLimitsUpdateReply.getError();
            } else {
                error = null;
            }
            if (error == null || error.getCode() == 0) {
                d();
                return;
            }
            String errStr = error.getErrStr();
            short errCode = error.getErrCode();
            c(errStr + " Error: " + errCode);
        }

        public void onUpdateUserData(long j10) {
            super.onUpdateUserData(j10);
            d();
        }

        public void onUpdateUserDataError(@NotNull Error error) {
            Collection values;
            super.onUpdateUserDataError(error);
            boolean z10 = false;
            String str = null;
            if (error.getInfo().containsKey(String.valueOf(PYRPGADErrorCodes.PYRPGAD_ReplyExistingAccount.swigValue())) || error.getInfo().containsKey(String.valueOf(PYRPGADErrorCodes.PYRPGAD_ReplyUserHasAccount.swigValue()))) {
                f0 f0Var = f0.f28664a;
                StringBuilder sb2 = new StringBuilder();
                String str2 = (String) z.i0(error.getInfo().keySet());
                if (str2 != null) {
                    sb2.append(z2.r("TXTWCL_Error_Code_N0", str2, (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                    sb2.append(10);
                    sb2.append(10);
                }
                sb2.append(z2.r("TXTWCL_This_error_indicates_that_you__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                sb2.append(10);
                String str3 = (String) z.i0(error.getInfo().keySet());
                if (str3 != null) {
                    sb2.append(10);
                    sb2.append(z2.r(MfLobbyService.n1().a1(str3), (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                }
                String sb3 = sb2.toString();
                String title = error.getTitle();
                MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new q());
                Bundle g10 = this.f40684b.f40675c;
                if (g10 != null) {
                    str = g10.getString("navigatorTag");
                }
                f0Var.h(sb3, title, alertScreenButton, str);
                this.f40684b.u();
                Button h10 = this.f40684b.f40676d;
                if (h10 != null) {
                    h10.setEnabled(true);
                }
                ge.f j10 = this.f40684b.f40673a;
                if (j10 != null) {
                    j10.f0(false);
                }
            } else if (error.getInfo().containsKey(String.valueOf(PYRPGADErrorCodes.PYRPGAD_ReplyUnknownPerson.swigValue())) || error.getInfo().containsKey(String.valueOf(PYRPGADErrorCodes.PYRPGAD_ReplyInvalidPersonalData.swigValue()))) {
                f0 f0Var2 = f0.f28664a;
                StringBuilder sb4 = new StringBuilder();
                String str4 = (String) z.i0(error.getInfo().keySet());
                if (str4 != null) {
                    sb4.append(z2.r("TXTWCL_Error_Code_N0", str4, (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                    sb4.append(10);
                    sb4.append(10);
                }
                sb4.append(z2.r("TXTWCL_AAMS_were_unable_to_provide_a__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                sb4.append(10);
                sb4.append(10);
                sb4.append(z2.r("TXTWCL_Your_details_MUST_be_submitted_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                sb4.append(10);
                String str5 = (String) z.i0(error.getInfo().keySet());
                if (str5 != null) {
                    sb4.append(10);
                    sb4.append(z2.r(MfLobbyService.n1().a1(str5), MfLobbyService.n1().V1(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                    sb4.append(10);
                }
                String sb5 = sb4.toString();
                String title2 = error.getTitle();
                Bundle g11 = this.f40684b.f40675c;
                if (g11 != null) {
                    str = g11.getString("navigatorTag");
                }
                f0.k(f0Var2, sb5, true, title2, false, false, "@r2d-info-dialog-style", str, (Navigator.DialogPriority) null, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, (Object) null);
                this.f40684b.u();
                Button h11 = this.f40684b.f40676d;
                if (h11 != null) {
                    h11.setEnabled(true);
                }
                ge.f j11 = this.f40684b.f40673a;
                if (j11 != null) {
                    j11.f0(false);
                }
            } else if (error.getCode() == PYRErrCodes.PYRERR_PlayerBlacklisted.swigValue()) {
                f0 f0Var3 = f0.f28664a;
                String str6 = z2.r("TXTMOB_Your_account_has_been_restrict_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + z2.r("TXTMOB_You_can_Xa_hrefXXN0XXcontact_A_ELL", MfLobbyService.n1().g0(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + 10 + 10 + z2.r("TXTMOB_Please_visit_our_Xa_hrefXXN0XX_ELL", MfLobbyService.n1().f1(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                Bundle g12 = this.f40684b.f40675c;
                if (g12 != null) {
                    str = g12.getString("navigatorTag");
                }
                f0.k(f0Var3, str6, false, (String) null, false, false, "@r2d-info-dialog-style", str, (Navigator.DialogPriority) null, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, (Object) null);
                this.f40684b.u();
                Authentication.requestLogout(true);
            } else if (error.getCode() == PYRErrCodes.PYRERR_PGADAccountOpen.swigValue() || error.getCode() == PYRErrCodes.PYRERR_PGADAccountUpdate.swigValue()) {
                f0 f0Var4 = f0.f28664a;
                StringBuilder sb6 = new StringBuilder();
                String str7 = (String) z.i0(error.getInfo().keySet());
                if (str7 != null) {
                    sb6.append(z2.r("TXTWCL_Error_Code_N0", str7, (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                    sb6.append(10);
                    sb6.append(10);
                }
                sb6.append(error.getMessage());
                String sb7 = sb6.toString();
                String title3 = error.getTitle();
                MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new r());
                Bundle g13 = this.f40684b.f40675c;
                if (g13 != null) {
                    str = g13.getString("navigatorTag");
                }
                f0Var4.h(sb7, title3, alertScreenButton2, str);
                this.f40684b.u();
                Button h12 = this.f40684b.f40676d;
                if (h12 != null) {
                    h12.setEnabled(true);
                }
                ge.f j12 = this.f40684b.f40673a;
                if (j12 != null) {
                    j12.f0(false);
                }
            } else {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("Error: ");
                sb8.append(Short.valueOf(error.getErrCode()));
                sb8.append(10);
                sb8.append(10);
                String errStr = error.getErrStr();
                if (errStr.length() == 0) {
                    z10 = true;
                }
                if (z10) {
                    MapStringString info = error.getInfo();
                    if (!(info == null || (values = info.values()) == null)) {
                        str = z.r0(values, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                    errStr = str;
                }
                sb8.append(errStr);
                c(s.n1(sb8.toString()).toString());
            }
        }

        public void onUserInfoUpdated(long j10, @NotNull UserInfo userInfo) {
            super.onUserInfoUpdated(j10, userInfo);
            if (Regulator.isReloginRequested()) {
                Logger.log(true, "R2D Re-login requested");
            } else if (this.f40683a) {
                d();
            }
        }
    }

    public static final class d extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f40686a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LinkedList<String> f40687b;

        d(p pVar, LinkedList<String> linkedList) {
            this.f40686a = pVar;
            this.f40687b = linkedList;
        }

        public void v(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
            super.v(j10, vectorLimitInfoUpdateReply);
            this.f40686a.v();
            this.f40686a.z(this.f40687b);
        }

        public void w(@NotNull Error error) {
            boolean z10;
            super.w(error);
            String C = p1.C(error.getErrStr());
            if (C.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                C = p1.C(Translation.translate("TXTCLI_Internal_Error_XN0_N1XX_Please_ELL", "-999", "SIGNUP.CREATE"));
            }
            String str = C;
            this.f40686a.v();
            Button h10 = this.f40686a.f40676d;
            if (h10 != null) {
                h10.setEnabled(true);
            }
            we.h.j(str, (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
        }
    }

    public static final class e extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f40688a;

        e(p pVar) {
            this.f40688a = pVar;
        }

        public void H(@NotNull String str) {
            super.H(str);
            if (this.f40688a.f40681i) {
                this.f40688a.f40681i = false;
                this.f40688a.Q();
                this.f40688a.x();
            }
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f40689l = new f();

        f() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    public static final class g implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f40690a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p f40691b;

        g(m mVar, p pVar) {
            this.f40690a = mVar;
            this.f40691b = pVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            if (this.f40690a != m.LegacyCashier) {
                return;
            }
            if (!MfRAMService.R1().B3()) {
                this.f40691b.f40681i = true;
                this.f40691b.t();
                return;
            }
            this.f40691b.Q();
        }
    }

    public static final class h implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f40692a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LinkedList<String> f40693b;

        h(p pVar, LinkedList<String> linkedList) {
            this.f40692a = pVar;
            this.f40693b = linkedList;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0086, code lost:
            if (r7 == true) goto L_0x008a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e5, code lost:
            if (r7 == true) goto L_0x00e9;
         */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x007d  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(java.lang.Object r5, java.lang.Object r6, com.pokerstars.mpsrv.Error r7) {
            /*
                r4 = this;
                if (r7 != 0) goto L_0x00ee
                boolean r5 = r6 instanceof com.google.gson.JsonObject
                if (r5 == 0) goto L_0x00ee
                wf.p r5 = r4.f40692a
                le.l0 r5 = r5.f40674b
                if (r5 == 0) goto L_0x00ee
                com.google.gson.JsonElement r6 = (com.google.gson.JsonElement) r6
                com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.L(r6)
                java.lang.String r7 = "provinceCities"
                com.google.gson.JsonArray r7 = com.pokerstars.mf.w1.n(r6, r7)
                java.lang.String r0 = "countries"
                com.google.gson.JsonArray r6 = com.pokerstars.mf.w1.n(r6, r0)
                int r0 = r7.size()
                r1 = 0
                r2 = 1
                r3 = 0
                if (r0 <= 0) goto L_0x009f
                com.google.gson.JsonElement r6 = r7.get(r3)
                com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.L(r6)
                java.lang.String r7 = "province"
                com.google.gson.JsonElement r7 = r6.get(r7)
                java.lang.String r7 = com.pokerstars.mf.w1.N(r7)
                java.lang.String r0 = "city"
                com.google.gson.JsonElement r6 = r6.get(r0)
                java.lang.String r6 = com.pokerstars.mf.w1.N(r6)
                com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
                java.lang.String r0 = r0.G2()
                r5.v0(r0)
                r5.h1(r1)
                r5.u0(r1)
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                r5.Z0(r0)
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                r5.a1(r1)
                r5.Y0(r1)
                if (r7 == 0) goto L_0x0072
                int r1 = r7.length()
                if (r1 <= 0) goto L_0x006d
                r1 = 1
                goto L_0x006e
            L_0x006d:
                r1 = 0
            L_0x006e:
                if (r1 != r2) goto L_0x0072
                r1 = 1
                goto L_0x0073
            L_0x0072:
                r1 = 0
            L_0x0073:
                if (r1 == 0) goto L_0x007b
                r5.a1(r0)
                r5.h1(r7)
            L_0x007b:
                if (r6 == 0) goto L_0x0089
                int r7 = r6.length()
                if (r7 <= 0) goto L_0x0085
                r7 = 1
                goto L_0x0086
            L_0x0085:
                r7 = 0
            L_0x0086:
                if (r7 != r2) goto L_0x0089
                goto L_0x008a
            L_0x0089:
                r2 = 0
            L_0x008a:
                if (r2 == 0) goto L_0x00ee
                we.p1 r7 = we.p1.f28760a
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toLowerCase(r1)
                java.lang.String r6 = r7.h(r6)
                r5.u0(r6)
                r5.Y0(r0)
                goto L_0x00ee
            L_0x009f:
                int r7 = r6.size()
                if (r7 <= 0) goto L_0x00ee
                com.google.gson.JsonElement r6 = r6.get(r3)
                com.google.gson.JsonObject r6 = com.pokerstars.mf.w1.L(r6)
                java.lang.String r7 = "countryCode"
                com.google.gson.JsonElement r6 = r6.get(r7)
                java.lang.String r6 = com.pokerstars.mf.w1.N(r6)
                com.pokerstars.mf.MfRAMService r7 = com.pokerstars.mf.MfRAMService.R1()
                java.lang.String r7 = r7.G2()
                r5.v0(r7)
                r5.h1(r1)
                r5.u0(r1)
                java.lang.Boolean r7 = java.lang.Boolean.TRUE
                r5.Z0(r7)
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
                r5.a1(r7)
                r5.Y0(r7)
                wf.w r7 = wf.w.f40773a
                r7.v()
                if (r6 == 0) goto L_0x00e8
                int r7 = r6.length()
                if (r7 <= 0) goto L_0x00e4
                r7 = 1
                goto L_0x00e5
            L_0x00e4:
                r7 = 0
            L_0x00e5:
                if (r7 != r2) goto L_0x00e8
                goto L_0x00e9
            L_0x00e8:
                r2 = 0
            L_0x00e9:
                if (r2 == 0) goto L_0x00ee
                r5.v0(r6)
            L_0x00ee:
                wf.p r5 = r4.f40692a
                java.util.LinkedList<java.lang.String> r6 = r4.f40693b
                r5.z(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wf.p.h.a(java.lang.Object, java.lang.Object, com.pokerstars.mpsrv.Error):void");
        }
    }

    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MapUserDataUpdateToString f40694l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(MapUserDataUpdateToString mapUserDataUpdateToString) {
            super(0);
            this.f40694l = mapUserDataUpdateToString;
        }

        @NotNull
        public final String invoke() {
            MapUserDataUpdateToString mapUserDataUpdateToString = this.f40694l;
            return "update user data - " + mapUserDataUpdateToString;
        }
    }

    static final class j extends t implements Function1<Fragment, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f40695l;

        public static final class a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p f40696a;

            /* renamed from: wf.p$j$a$a  reason: collision with other inner class name */
            static final class C0714a extends t implements Function0<Unit> {

                /* renamed from: l  reason: collision with root package name */
                public static final C0714a f40697l = new C0714a();

                C0714a() {
                    super(0);
                }

                public final void invoke() {
                    ke.a.f26474a.a();
                }
            }

            a(p pVar) {
                this.f40696a = pVar;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                ge.f j10 = this.f40696a.f40673a;
                if (j10 != null) {
                    f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
                }
                z.b(C0714a.f40697l);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(p pVar) {
            super(1);
            this.f40695l = pVar;
        }

        public final void a(Fragment fragment) {
            if (fragment != null) {
                Fragment fragment2 = fragment;
                Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, fragment2, Navigator.AnimationType.FADE_IN_OUT, new a(this.f40695l), AdaptiveDialogActivity.class, (Object) null, 32, (DefaultConstructorMarker) null);
                presentationRequest.setPriority(Navigator.DialogPriority.HIGH);
                g3.w(presentationRequest);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Fragment) obj);
            return Unit.f39065a;
        }
    }

    public static final class k implements i1.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f40698a;

        k(p pVar) {
            this.f40698a = pVar;
        }

        public void a() {
            hf.i.j().g((Fragment) null, u0.I("sn.deposit"));
            ge.f j10 = this.f40698a.f40673a;
            if (j10 != null) {
                f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void b() {
            ge.f j10 = this.f40698a.f40673a;
            if (j10 != null) {
                f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void c() {
        }
    }

    public static final class l implements i1.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f40699a;

        l(p pVar) {
            this.f40699a = pVar;
        }

        public void a() {
            hf.i.j().g((Fragment) null, u0.I("sn.deposit"));
            ge.f j10 = this.f40699a.f40673a;
            if (j10 != null) {
                f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void b() {
            ge.f j10 = this.f40699a.f40673a;
            if (j10 != null) {
                f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }

        public void c() {
            sd.a.h("sn.r2d.verify-account-id-scan");
            hf.i.j().g((Fragment) null, u0.I("sn.verify-account-idscan"));
            ge.f j10 = this.f40699a.f40673a;
            if (j10 != null) {
                f.a.a(j10, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }
    }

    public p(ge.f fVar, l0 l0Var, Bundle bundle, Button button) {
        this.f40673a = fVar;
        this.f40674b = l0Var;
        this.f40675c = bundle;
        this.f40676d = button;
    }

    private final void A(LinkedList<String> linkedList) {
        if (j4.f31247a.U()) {
            z(linkedList);
            return;
        }
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            f.a.a(fVar, (Navigator.OnCompletedListener) null, 1, (Object) null);
        }
    }

    private final void B(LinkedList<String> linkedList) {
        if (j4.f31247a.N()) {
            K(linkedList, n0.f40665a.g(this.f40674b));
        } else {
            z(linkedList);
        }
    }

    private final void C(LinkedList<String> linkedList) {
        String str;
        m p10 = j4.f31247a.p();
        if (p10 == m.StarsWebCashier || !k1.SW_DEPOSIT.off()) {
            e0.a aVar = e0.Companion;
            Bundle bundle = this.f40675c;
            if (bundle != null) {
                str = bundle.getString("ARG_FLOW");
            } else {
                str = null;
            }
            if (aVar.a(str) == e0.RMFCashier) {
                StarsWebCashierWebViewContainer.broadcastRmfCompleted();
            }
            z(linkedList);
            return;
        }
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            fVar.b(new g(p10, this));
        }
    }

    private final void D() {
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            f.a.a(fVar, (Navigator.OnCompletedListener) null, 1, (Object) null);
        }
    }

    private final void E() {
        Integer num;
        Button button = this.f40676d;
        if (button != null) {
            button.setEnabled(true);
        }
        Bundle bundle = this.f40675c;
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("ARG_POSITION"));
        } else {
            num = null;
        }
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            fVar.l(num);
        }
        ge.f fVar2 = this.f40673a;
        if (fVar2 != null) {
            fVar2.f0(false);
        }
    }

    private final void F(LinkedList<String> linkedList) {
        String str;
        String str2;
        String str3;
        UserInfo F2 = MfRAMService.R1().F2();
        String str4 = null;
        if (F2 != null) {
            str = F2.getCountryOfBirth();
        } else {
            str = null;
        }
        if (p1.u(str)) {
            if (F2 != null) {
                str2 = F2.getStateOfBirth();
            } else {
                str2 = null;
            }
            if (p1.u(str2)) {
                if (F2 != null) {
                    str3 = F2.getCityOfBirth();
                } else {
                    str3 = null;
                }
                if (p1.u(str3)) {
                    z(linkedList);
                    return;
                }
            }
        }
        c0 c0Var = c0.f40605a;
        l0 l0Var = this.f40674b;
        if (l0Var != null) {
            str4 = l0Var.L();
        }
        c0Var.c(p1.C(str4), new h(this, linkedList));
    }

    private final void G(LinkedList<String> linkedList) {
        String str;
        String str2;
        String str3;
        boolean z10;
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            fVar.f0(true);
        }
        q(linkedList, true);
        Button button = this.f40676d;
        if (button != null) {
            button.setEnabled(false);
        }
        j1 j1Var = j1.f28696a;
        l0 l0Var = this.f40674b;
        String str4 = null;
        if (l0Var != null) {
            str = l0Var.d0();
        } else {
            str = null;
        }
        String C = p1.C(str);
        l0 l0Var2 = this.f40674b;
        if (l0Var2 != null) {
            str2 = l0Var2.P();
        } else {
            str2 = null;
        }
        String C2 = p1.C(str2);
        l0 l0Var3 = this.f40674b;
        if (l0Var3 != null) {
            str3 = l0Var3.B();
        } else {
            str3 = null;
        }
        String C3 = p1.C(str3);
        l0 l0Var4 = this.f40674b;
        if (l0Var4 != null) {
            z10 = l0Var4.O();
        } else {
            z10 = false;
        }
        l0 l0Var5 = this.f40674b;
        if (l0Var5 != null) {
            str4 = l0Var5.V();
        }
        j1.b(j1Var, C, C2, C3, z10, p1.C(str4), false, (Date) null, (Long) null, (String) null, 480, (Object) null);
    }

    private final void H() {
        ge.f fVar = this.f40673a;
        if (fVar != null) {
            fVar.e0();
        }
    }

    private final void I(LinkedList<String> linkedList) {
        boolean z10;
        if (j4.f31247a.O()) {
            l0 l0Var = this.f40674b;
            if (l0Var == null || l0Var.N()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                s(linkedList);
                Button button = this.f40676d;
                if (button != null) {
                    button.setEnabled(false);
                }
                Cashier.setDepositLimits(n());
                return;
            }
        }
        z(linkedList);
    }

    private final void J(LinkedList<String> linkedList) {
        j4 j4Var = j4.f31247a;
        if (j4Var.S()) {
            r(this, linkedList, false, 2, (Object) null);
            Button button = this.f40676d;
            if (button != null) {
                button.setEnabled(false);
            }
            VectorLimitInfo o10 = o(j4Var.a0());
            if (!o10.isEmpty()) {
                Authentication.setGameLimits(o10);
            } else {
                z(linkedList);
            }
        } else {
            z(linkedList);
        }
    }

    private final void K(LinkedList<String> linkedList, MapUserDataUpdateToString mapUserDataUpdateToString) {
        if (!mapUserDataUpdateToString.isEmpty()) {
            r(this, linkedList, false, 2, (Object) null);
            Button button = this.f40676d;
            if (button != null) {
                button.setEnabled(false);
            }
            Authentication.updateUserData(mapUserDataUpdateToString);
            this.f40680h = true;
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new i(mapUserDataUpdateToString), 7, (Object) null);
            return;
        }
        z(linkedList);
    }

    private final void L(LinkedList<String> linkedList) {
        String str;
        e0.a aVar = e0.Companion;
        Bundle bundle = this.f40675c;
        if (bundle != null) {
            str = bundle.getString("ARG_FLOW");
        } else {
            str = null;
        }
        e0 a10 = aVar.a(str);
        boolean U = j4.f31247a.U();
        if (a10 != e0.SignUp || !U) {
            z(linkedList);
        } else {
            b0.f40588a.k(new j(this));
        }
    }

    private final void M(LinkedList<String> linkedList) {
        String str;
        LinkedList<String> linkedList2 = linkedList;
        e0.a aVar = e0.Companion;
        Bundle bundle = this.f40675c;
        String str2 = null;
        if (bundle != null) {
            str = bundle.getString("ARG_FLOW");
        } else {
            str = null;
        }
        if (aVar.a(str) != e0.ChangeAddress || !j4.f31247a.d0() || !this.f40680h) {
            z(linkedList);
            return;
        }
        UserInfo F2 = MfRAMService.R1().F2();
        boolean z10 = true;
        boolean z11 = false;
        if (F2 == null || !F2.hasUserFlag(PYRUserFlags.PYRFLG_AgeVerified)) {
            z10 = false;
        }
        if (F2 != null) {
            z11 = F2.getIsRealMoneyOk();
        }
        if (z10) {
            String str3 = z2.r("TXTCLI_Thank_youX_your_address_has_be_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_Please_note_that_in_accordance_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_You_must_verify_your_address_b_ELL_3", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + z2.r("TXTCLI_OtherwiseX_your_account_will_b_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + z2.r("TXTCLI_You_will_not_be_able_to_make_w_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10;
            f0 f0Var = f0.f28664a;
            MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Verify_My_Account", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "verifyMyAccount", new n(this, linkedList2));
            Bundle bundle2 = this.f40675c;
            if (bundle2 != null) {
                str2 = bundle2.getString("navigatorTag");
            }
            f0.i(f0Var, str3, (String) null, alertScreenButton, str2, 2, (Object) null);
        } else if (z11) {
            String str4 = z2.r("TXTCLI_Thank_youX_your_address_has_be_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_Our_system_shows_that_you_have_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_You_will_be_prompted_to_do_so__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + z2.r("TXTMOB_Once_we_receive_ID_document_an_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + z2.r("TXTMOB_Failure_to_provide_documents_w_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10;
            f0 f0Var2 = f0.f28664a;
            MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new o(this, linkedList2));
            Bundle bundle3 = this.f40675c;
            if (bundle3 != null) {
                str2 = bundle3.getString("navigatorTag");
            }
            f0.i(f0Var2, str4, (String) null, alertScreenButton2, str2, 2, (Object) null);
        } else {
            z(linkedList);
        }
    }

    /* access modifiers changed from: private */
    public static final void N(p pVar, LinkedList linkedList) {
        pVar.z(linkedList);
        hf.i.j().g((Fragment) null, u0.I("sn.verify-account-idscan"));
    }

    /* access modifiers changed from: private */
    public static final void O(p pVar, LinkedList linkedList) {
        pVar.z(linkedList);
    }

    private final Long P(PYRLimitType pYRLimitType) {
        int i10;
        BigDecimal T;
        BigDecimal e10;
        BigDecimal S;
        l0 l0Var;
        BigDecimal a02;
        if (pYRLimitType == null) {
            i10 = -1;
        } else {
            i10 = b.f40682a[pYRLimitType.ordinal()];
        }
        if (i10 == 1) {
            l0 l0Var2 = this.f40674b;
            if (l0Var2 == null || (T = l0Var2.T()) == null) {
                return null;
            }
            return Long.valueOf(g0.f40636a.l(T));
        } else if (i10 == 2) {
            l0 l0Var3 = this.f40674b;
            if (l0Var3 == null || (e10 = l0Var3.e()) == null) {
                return null;
            }
            return Long.valueOf(g0.f40636a.k(e10));
        } else if (i10 == 3) {
            l0 l0Var4 = this.f40674b;
            if (l0Var4 == null || (S = l0Var4.S()) == null) {
                return null;
            }
            return Long.valueOf(g0.f40636a.k(S));
        } else if (i10 != 4 || (l0Var = this.f40674b) == null || (a02 = l0Var.a0()) == null) {
            return null;
        } else {
            return Long.valueOf(g0.f40636a.k(a02));
        }
    }

    /* access modifiers changed from: private */
    public final void Q() {
        j4 j4Var = j4.f31247a;
        if (j4Var.e0()) {
            S();
        } else if (j4Var.J()) {
            JsonObject I = u0.I("sn.deposit");
            I.addProperty("IS_FROM_R2D", Boolean.TRUE);
            hf.i.j().g((Fragment) null, I);
        } else if (j4Var.Y()) {
            R();
        } else {
            new n().D0();
        }
    }

    private final void R() {
        f0.f28664a.p(new k(this), (String) null);
    }

    private final void S() {
        f0.f28664a.s(new l(this), (String) null);
    }

    private final VectorLimitInfo n() {
        long j10;
        long j11;
        e1 i10 = z.f40782a.i();
        VectorLimitInfo vectorLimitInfo = new VectorLimitInfo();
        LimitInfo limitInfo = new LimitInfo();
        limitInfo.setType(PYRLimitType.PYRLT_DailyDepositLimit);
        limitInfo.setCurrency(i10.getCode());
        l0 l0Var = this.f40674b;
        long j12 = -1;
        if (l0Var != null) {
            j10 = l0Var.r();
        } else {
            j10 = -1;
        }
        limitInfo.setAmount(j10);
        vectorLimitInfo.add(limitInfo);
        LimitInfo limitInfo2 = new LimitInfo();
        limitInfo2.setType(PYRLimitType.PYRLT_WeeklyDepositLimit);
        limitInfo2.setCurrency(i10.getCode());
        l0 l0Var2 = this.f40674b;
        if (l0Var2 != null) {
            j11 = l0Var2.v();
        } else {
            j11 = -1;
        }
        limitInfo2.setAmount(j11);
        vectorLimitInfo.add(limitInfo2);
        LimitInfo limitInfo3 = new LimitInfo();
        limitInfo3.setType(PYRLimitType.PYRLT_MonthlyDepositLimit);
        limitInfo3.setCurrency(i10.getCode());
        l0 l0Var3 = this.f40674b;
        if (l0Var3 != null) {
            j12 = l0Var3.t();
        }
        limitInfo3.setAmount(j12);
        vectorLimitInfo.add(limitInfo3);
        return vectorLimitInfo;
    }

    private final VectorLimitInfo o(boolean z10) {
        Boolean bool;
        HashMap<PYRLimitType, Boolean> Y;
        VectorLimitInfo vectorLimitInfo = new VectorLimitInfo();
        Map<PYRLimitType, LimitInfo> g10 = g0.f40636a.g();
        if (g10 != null) {
            for (Map.Entry next : g10.entrySet()) {
                PYRLimitType pYRLimitType = (PYRLimitType) next.getKey();
                LimitInfo limitInfo = (LimitInfo) next.getValue();
                if (z10) {
                    l0 l0Var = this.f40674b;
                    if (l0Var == null || (Y = l0Var.Y()) == null || (bool = Y.get(pYRLimitType)) == null) {
                        bool = Boolean.TRUE;
                    }
                    if (!bool.booleanValue()) {
                    }
                }
                LimitInfo p10 = p(limitInfo);
                if (p10 != null) {
                    vectorLimitInfo.add(p10);
                }
            }
        }
        return vectorLimitInfo;
    }

    private final LimitInfo p(LimitInfo limitInfo) {
        Long P = P(limitInfo.getType());
        if (limitInfo.getAmount() > 0 || P == null) {
            return null;
        }
        LimitInfo limitInfo2 = new LimitInfo();
        limitInfo2.setType(limitInfo.getType());
        limitInfo2.setCurrency(limitInfo.getCurrency());
        limitInfo2.setAmount(P.longValue());
        return limitInfo2;
    }

    private final void q(LinkedList<String> linkedList, boolean z10) {
        this.f40677e = new c(z10, this, linkedList);
    }

    static /* synthetic */ void r(p pVar, LinkedList linkedList, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        pVar.q(linkedList, z10);
    }

    private final void s(LinkedList<String> linkedList) {
        this.f40678f = new d(this, linkedList);
    }

    /* access modifiers changed from: private */
    public final void t() {
        this.f40679g = new e(this);
    }

    /* access modifiers changed from: private */
    public final void u() {
        Authentication.Listener listener = this.f40677e;
        if (listener != null) {
            listener.delete();
        }
        this.f40677e = null;
    }

    /* access modifiers changed from: private */
    public final void v() {
        MfCashierServiceDelegate mfCashierServiceDelegate = this.f40678f;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
        }
        this.f40678f = null;
    }

    /* access modifiers changed from: private */
    public final void x() {
        t6 t6Var = this.f40679g;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f40679g = null;
    }

    public final void w() {
        u();
        v();
    }

    public final void y(@NotNull String str) {
        z(new LinkedList(q.e(str)));
    }

    public final void z(@NotNull LinkedList<String> linkedList) {
        if (linkedList.isEmpty()) {
            E();
            z.b(f.f40689l);
            return;
        }
        String pop = linkedList.pop();
        if (pop != null) {
            switch (pop.hashCode()) {
                case -2022530434:
                    if (pop.equals("DEPOSIT")) {
                        C(linkedList);
                        return;
                    }
                    break;
                case -1905312150:
                    if (pop.equals("DISMISS")) {
                        D();
                        return;
                    }
                    break;
                case -1662149326:
                    if (pop.equals("UPDATE_GAMING_LIMITS")) {
                        J(linkedList);
                        return;
                    }
                    break;
                case -1657799574:
                    if (pop.equals("UPDATE_USER_DATA_ALL")) {
                        K(linkedList, n0.f40665a.b(this.f40674b));
                        return;
                    }
                    break;
                case -1657783212:
                    if (pop.equals("UPDATE_USER_DATA_RMF")) {
                        K(linkedList, n0.f40665a.m(this.f40674b));
                        return;
                    }
                    break;
                case -1488690083:
                    if (pop.equals("SIGN_UP")) {
                        G(linkedList);
                        return;
                    }
                    break;
                case -1267668074:
                    if (pop.equals("VALIDATE_BONUS")) {
                        L(linkedList);
                        return;
                    }
                    break;
                case -972655167:
                    if (pop.equals("VERIFY_ACCOUNT_ON_ADDRESS_CHANGED")) {
                        M(linkedList);
                        return;
                    }
                    break;
                case -454595708:
                    if (pop.equals("COUNTRY_SPECIFIC_CHECK")) {
                        A(linkedList);
                        return;
                    }
                    break;
                case 317933359:
                    if (pop.equals("UPDATE_DEPOSIT_LIMITS")) {
                        I(linkedList);
                        return;
                    }
                    break;
                case 615805324:
                    if (pop.equals("SKIP_STEP")) {
                        H();
                        return;
                    }
                    break;
                case 1078539634:
                    if (pop.equals("POPULATE_BIRTH_PLACE")) {
                        F(linkedList);
                        return;
                    }
                    break;
                case 1152813629:
                    if (pop.equals("UPDATE_USER_DATA_ADDRESS")) {
                        K(linkedList, n0.f40665a.a(this.f40674b));
                        return;
                    }
                    break;
                case 1280845670:
                    if (pop.equals("UPDATE_USER_DATA_RMF_WITH_ADDRESS")) {
                        K(linkedList, n0.f40665a.n(this.f40674b));
                        return;
                    }
                    break;
                case 1832526312:
                    if (pop.equals("UPDATE_USER_DATA_DOB_UPDATE")) {
                        B(linkedList);
                        return;
                    }
                    break;
            }
        }
        z(linkedList);
    }
}
