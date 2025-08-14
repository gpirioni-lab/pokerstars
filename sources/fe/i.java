package fe;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.PYRPinAction;
import com.pokerstars.mpsrv.PYRPinStatus;
import com.pokerstars.mpsrv.PYRUserDataUpdateErrorType;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.p1;

public final class i extends r {
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    public static final b f25346j0 = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public static String f25347k0;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public static String f25348l0;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public static boolean f25349m0;

    /* renamed from: n0  reason: collision with root package name */
    private static boolean f25350n0;
    private boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    private MfPreferencesDelegate f25351a0;

    /* renamed from: f0  reason: collision with root package name */
    private b f25352f0;
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public a f25353g0;
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public c f25354h0;
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private final Navigator.OnPresentationChangeListener f25355i0 = new h(this);

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final PYRPinAction f25356a;

        /* renamed from: b  reason: collision with root package name */
        private final long f25357b;

        public a(@NotNull PYRPinAction pYRPinAction, long j10) {
            this.f25356a = pYRPinAction;
            this.f25357b = j10;
        }

        @NotNull
        public final PYRPinAction a() {
            return this.f25356a;
        }

        public final long b() {
            return this.f25357b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return i.f25347k0;
        }

        public final String b() {
            return i.f25348l0;
        }

        @NotNull
        public final i c(@NotNull d dVar) {
            i iVar = new i();
            Bundle arguments = iVar.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putSerializable("CHANGE_PIN_ARG_STAGE", dVar);
            iVar.setArguments(arguments);
            return iVar;
        }

        public final void d(String str) {
            i.f25347k0 = str;
        }

        public final void e(String str) {
            i.f25348l0 = str;
        }

        public final void f(boolean z10) {
            i.f25349m0 = z10;
        }
    }

    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f25358a;

        /* renamed from: b  reason: collision with root package name */
        private final long f25359b;

        public c(@NotNull String str, long j10) {
            this.f25358a = str;
            this.f25359b = j10;
        }

        @NotNull
        public final String a() {
            return this.f25358a;
        }

        public final long b() {
            return this.f25359b;
        }
    }

    public enum d {
        ONBOARDING,
        CREATE_PIN,
        CHANGE_PIN_CONFIRM,
        CHANGE_PIN_NEW,
        CHANGE_PIN_STATE
    }

    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25360a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f25361b;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0032 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
        static {
            /*
                com.pokerstars.mpsrv.PYRPinStatus[] r0 = com.pokerstars.mpsrv.PYRPinStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mpsrv.PYRPinStatus r2 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_EnabledStarsPin     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mpsrv.PYRPinStatus r3 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_Created     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f25360a = r0
                fe.i$d[] r0 = fe.i.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                fe.i$d r3 = fe.i.d.ONBOARDING     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                fe.i$d r1 = fe.i.d.CHANGE_PIN_CONFIRM     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                fe.i$d r1 = fe.i.d.CHANGE_PIN_STATE     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                fe.i$d r1 = fe.i.d.CHANGE_PIN_NEW     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                fe.i$d r1 = fe.i.d.CREATE_PIN     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                f25361b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fe.i.e.<clinit>():void");
        }
    }

    public static final class f extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f25362a;

        f(i iVar) {
            this.f25362a = iVar;
        }

        public void c(@NotNull String str) {
            if (Intrinsics.a(str, "mfprefs_touchid_on")) {
                i.n1(this.f25362a, (Boolean) null, 1, (Object) null);
            }
        }
    }

    public static final class g extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f25363a;

        g(i iVar) {
            this.f25363a = iVar;
        }

        public void d() {
            this.f25363a.m1(Boolean.FALSE);
        }

        public void e() {
        }

        public void f(long j10) {
            this.f25363a.r1(j10);
        }

        public void g(@NotNull Error error) {
            i iVar = this.f25363a;
            c e12 = iVar.f25354h0;
            iVar.x1(error, e12 != null ? Long.valueOf(e12.b()) : null);
        }

        public void j(long j10) {
            String str;
            m0 m0Var = new m0();
            a b12 = this.f25363a.f25353g0;
            if (b12 != null) {
                i iVar = this.f25363a;
                if (j10 == b12.b()) {
                    if (iVar.f25354h0 != null) {
                        if (iVar.q1() == d.CREATE_PIN) {
                            str = "TXTMOB_Your_new_PIN_is_now_createdX";
                        } else {
                            str = "TXTMOB_Your_new_PIN_has_been_changedX";
                        }
                    } else if (b12.a() == PYRPinAction.PYRPA_Enable) {
                        str = "TXTMOB_Your_PIN_is_currently_enabled";
                    } else {
                        str = "TXTMOB_Your_PIN_is_currently_disabled";
                    }
                    m0Var.f39149a = Translation.translate(str);
                }
            }
            this.f25363a.A1((CharSequence) m0Var.f39149a);
        }

        public void k(@NotNull Error error) {
            i iVar = this.f25363a;
            a b12 = iVar.f25353g0;
            iVar.x1(error, b12 != null ? Long.valueOf(b12.b()) : null);
        }

        public void l(long j10) {
            this.f25363a.r1(j10);
        }

        public void m(@NotNull Error error) {
            i iVar = this.f25363a;
            c e12 = iVar.f25354h0;
            iVar.x1(error, e12 != null ? Long.valueOf(e12.b()) : null);
        }
    }

    public static final class h implements Navigator.OnPresentationChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f25364a;

        h(i iVar) {
            this.f25364a = iVar;
        }

        public void onPresentationChange(@NotNull Navigator.PresentationChange presentationChange) {
            if (Intrinsics.a(presentationChange.getScreenTag(), this.f25364a.getTag()) && presentationChange.getType() == Navigator.PresentationChangeType.DISMISS) {
                this.f25364a.t1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void B1(CharSequence charSequence) {
        i2.x(charSequence, "alert-snackbar-green-style", (View.OnClickListener) null, 4, (Object) null);
    }

    private final void j1() {
        if (this.f25351a0 == null) {
            this.f25351a0 = new f(this);
        }
    }

    /* access modifiers changed from: private */
    public final void m1(Boolean bool) {
        boolean z10;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = t.f31659i.f().A(f0.y0());
        }
        boolean z11 = false;
        if (z10 && f4.k(f4.f31157e.a(), "mfprefs_touchid_on", false, 2, (Object) null)) {
            z11 = true;
        }
        this.Z = z11;
        b bVar = this.f25352f0;
        if (bVar != null) {
            bVar.g(z11);
        }
    }

    static /* synthetic */ void n1(i iVar, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = null;
        }
        iVar.m1(bool);
    }

    private final String p1(AcceptanceStatus acceptanceStatus) {
        String str;
        Iterator it = acceptanceStatus.getCriteria().iterator();
        while (it.hasNext()) {
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) it.next();
            if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeError) {
                String error = acceptanceCriterion.getError().getErrorDetails().getError();
                if (Intrinsics.a(error, PYRUserDataUpdateErrorType.PYRUPE_WrongInputLength.name())) {
                    str = "TXTMOB_Your_PIN_needs_to_be_6_digits__ELL";
                } else if (Intrinsics.a(error, PYRUserDataUpdateErrorType.PYRUPE_HasDigitsSequence.name())) {
                    str = "TXTMOB_Your_PIN_canXt_contain_sequent_ELL";
                } else if (Intrinsics.a(error, PYRUserDataUpdateErrorType.PYRUPE_NeedsDifferentDigits.name())) {
                    str = "TXTMOB_Your_PIN_canXt_contain_repetit_ELL";
                } else if (Intrinsics.a(error, PYRUserDataUpdateErrorType.PYRUPE_PinContainsDob.name())) {
                    str = "TXTMOB_Your_PIN_canXt_contain_your_da_ELL";
                } else {
                    str = acceptanceCriterion.getLabel();
                }
                return Translation.translate(str);
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void r1(long j10) {
        int i10;
        PYRPinStatus starsPinStatus = Authentication.getStarsPinStatus();
        if (starsPinStatus == null) {
            i10 = -1;
        } else {
            i10 = e.f25360a[starsPinStatus.ordinal()];
        }
        String str = null;
        if (i10 == 1) {
            c cVar = this.f25354h0;
            if (cVar != null && j10 == cVar.b()) {
                str = Translation.translate("TXTMOB_Your_new_PIN_has_been_changedX");
            }
            A1(str);
        } else if (i10 != 2) {
            A1((CharSequence) null);
        } else {
            c cVar2 = this.f25354h0;
            if (cVar2 != null && j10 == cVar2.b()) {
                l1(cVar2.a(), PYRPinAction.PYRPA_Enable, Configuration.getPassword());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u1(i iVar) {
        iVar.v1();
    }

    private final void v1() {
        le.m0.f26952a.a();
        hf.i.j().g(this, u0.K("sn.rsatoken-action", "ENABLE", y6.b.ADAPT));
    }

    public static /* synthetic */ void z1(i iVar, CharSequence charSequence, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        iVar.y1(charSequence, str, list);
    }

    public final void A1(CharSequence charSequence) {
        if (q1() == d.ONBOARDING || (q1() == d.CHANGE_PIN_STATE && ee.f0.f25243k0.a())) {
            g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
        if (charSequence != null) {
            f0.M.postDelayed(new g(charSequence), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public final boolean C1(@NotNull String str) {
        return Configuration.getPassword().equals(str);
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public String getTitleText() {
        String str;
        int i10 = e.f25361b[q1().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            str = "TXTMOB_Create_PIN";
                        } else {
                            throw new sk.r();
                        }
                    }
                } else if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
                    str = "TXTCLI_Disable_PIN";
                } else {
                    str = "TXTCLI_Enable_PIN";
                }
            }
            str = "TXTMOB_Change_PIN";
        } else {
            str = "TXTCLI_PIN";
        }
        return z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        int i10 = e.f25361b[q1().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return "sn.pin-change-confirm";
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    return "sn.pin-new";
                }
                if (i10 == 5) {
                    return "sn.pin-create";
                }
                throw new sk.r();
            } else if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
                return "sn.pin-enable";
            } else {
                return "sn.pin-disable";
            }
        } else if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_NotCreated) {
            return "sn.pin-onboarding-create";
        } else {
            return "sn.pin-onboarding-change";
        }
    }

    public final void k1(@NotNull String str, @NotNull String str2) {
        this.f25354h0 = new c(str2, Authentication.changeCustomPin(str, str2));
    }

    public final void l1(@NotNull String str, @NotNull PYRPinAction pYRPinAction, @NotNull String str2) {
        this.f25353g0 = new a(pYRPinAction, Authentication.changePinState(str, pYRPinAction, str2));
    }

    public final void o1(@NotNull String str) {
        this.f25354h0 = new c(str, Authentication.createCustomPin(str));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (q1() == d.CHANGE_PIN_CONFIRM) {
            PlatformApplicationImpl.navigator().addOnPresentationChangeListener(this.f25355i0);
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b bVar;
        d q12 = q1();
        int i10 = e.f25361b[q12.ordinal()];
        if (i10 == 1) {
            bVar = new s();
        } else if (i10 == 2 || i10 == 3) {
            bVar = new f(q12);
        } else if (i10 == 4) {
            bVar = new k();
        } else if (i10 == 5) {
            bVar = new o();
        } else {
            throw new sk.r();
        }
        this.f25352f0 = bVar;
        bVar.l(this);
        b bVar2 = this.f25352f0;
        if (bVar2 != null) {
            return bVar2.m(layoutInflater, viewGroup, bundle);
        }
        return null;
    }

    public void onDestroyView() {
        b bVar = this.f25352f0;
        if (bVar != null) {
            bVar.o();
        }
        b bVar2 = this.f25352f0;
        if (bVar2 != null) {
            bVar2.n();
        }
        MfPreferencesDelegate mfPreferencesDelegate = this.f25351a0;
        if (!(mfPreferencesDelegate == null || mfPreferencesDelegate == null)) {
            mfPreferencesDelegate.b();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10 && f25350n0) {
            f25350n0 = false;
            b bVar = this.f25352f0;
            if (bVar != null) {
                bVar.t(d.CHANGE_PIN_STATE);
            }
        }
    }

    public void onPause() {
        t.f31659i.f().M();
        i2.l(getView());
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        if (f25349m0) {
            f25349m0 = false;
            f25350n0 = true;
            f0.M.post(new h(this));
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        boolean z10;
        Bundle bundle2 = new Bundle();
        b bVar = this.f25352f0;
        if (bVar != null) {
            z10 = bVar.j();
        } else {
            z10 = false;
        }
        bundle2.putBoolean("IS_PIN_VISIBLE", z10);
        bundle.putBundle("VIEW_BUNDLE", bundle2);
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        Bundle bundle2;
        b bVar;
        super.onViewCreated(view, bundle);
        b bVar2 = this.f25352f0;
        if (bVar2 != null) {
            bVar2.x(view);
            bVar2.r();
        }
        if (!(bundle == null || (bundle2 = bundle.getBundle("VIEW_BUNDLE")) == null || (bVar = this.f25352f0) == null)) {
            bVar.w(bundle2.getBoolean("IS_PIN_VISIBLE"));
        }
        y7 e10 = y7.e();
        b bVar3 = this.f25352f0;
        if (bVar3 != null) {
            str = bVar3.k();
        } else {
            str = null;
        }
        com.pokerstars.casinog.views.d.L(view, w1.L(e10.h(str)), false);
        n1(this, (Boolean) null, 1, (Object) null);
        j1();
    }

    @NotNull
    public final d q1() {
        Bundle arguments = getArguments();
        d dVar = (d) (arguments != null ? arguments.getSerializable("CHANGE_PIN_ARG_STAGE") : null);
        return dVar == null ? d.ONBOARDING : dVar;
    }

    @NotNull
    public final ArrayList<MessageBoxFragment.AlertScreenButton> s1() {
        ArrayList<MessageBoxFragment.AlertScreenButton> arrayList = new ArrayList<>();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_OK"), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null));
        return arrayList;
    }

    public final void t1() {
        f25347k0 = null;
        f25348l0 = null;
    }

    public final void w1(@NotNull AcceptanceStatus acceptanceStatus) {
        String p12 = p1(acceptanceStatus);
        if (p12 != null) {
            z1(this, p1.n(p12), Translation.translate("TXTMOB_Invalid_PIN"), (List) null, 4, (Object) null);
        }
    }

    public final void x1(@NotNull Error error, Long l10) {
        long requestId = error.getRequestId();
        if (l10 != null && requestId == l10.longValue()) {
            z1(this, error.getMessage(), error.getTitle(), (List) null, 4, (Object) null);
        }
    }

    public final void y1(@NotNull CharSequence charSequence, String str, List<? extends MessageBoxFragment.AlertScreenButton> list) {
        o7 o7Var = new o7();
        o7.b bVar = new o7.b();
        if (TextUtils.isEmpty(str)) {
            str = Translation.translate("TXTCLI_Error");
        }
        bVar.setTitle(str);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = Translation.translate("TXTWCL_Sorry___an_error_has_occurred");
        }
        bVar.l(charSequence);
        if (list == null) {
            list = s1();
        }
        bVar.setButtons(list);
        bVar.p("@error-dialog-style");
        bVar.k(true);
        bVar.q(false);
        bVar.s(false);
        bVar.setAutoDismissOnLogout(true);
        bVar.setScreenName("sn.error-message");
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, o7.X0(o7Var, bVar, (String) null, 2, (Object) null), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 32, (DefaultConstructorMarker) null);
        presentationRequest.setParentFragment(this);
        g3.w(presentationRequest);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new g(this);
    }
}
