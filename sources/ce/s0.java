package ce;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRAccountReinstateType;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import java.util.List;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import tf.k;
import tf.q;

public final class s0 extends jf.a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f20785e = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final boolean f20786c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final PYRAccountReinstateType f20787d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b extends o7.b {
        public b() {
            setStateClassToFinishOnDismiss(s0.class);
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s0 f20788l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f20789m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(s0 s0Var, boolean z10) {
            super(0);
            this.f20788l = s0Var;
            this.f20789m = z10;
        }

        public final void invoke() {
            this.f20788l.W(this.f20789m);
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s0 f20790l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(s0 s0Var) {
            super(0);
            this.f20790l = s0Var;
        }

        public final void invoke() {
            this.f20790l.X(false);
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s0 f20791l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(s0 s0Var) {
            super(0);
            this.f20791l = s0Var;
        }

        public final void invoke() {
            this.f20791l.X(true);
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s0 f20792l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(s0 s0Var) {
            super(0);
            this.f20792l = s0Var;
        }

        public final void invoke() {
            this.f20792l.X(false);
        }
    }

    public s0() {
        this(false, (PYRAccountReinstateType) null, 3, (DefaultConstructorMarker) null);
    }

    public s0(boolean z10, @NotNull PYRAccountReinstateType pYRAccountReinstateType) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f20786c = z10;
        this.f20787d = pYRAccountReinstateType;
    }

    /* access modifiers changed from: private */
    public final void W(boolean z10) {
        if (z10) {
            d0();
        } else {
            X(true);
        }
    }

    /* access modifiers changed from: private */
    public final void X(boolean z10) {
        if (!z10) {
            Authentication.requestLogout(true);
        }
    }

    private final void Y(Fragment fragment, Navigator.DialogPriority dialogPriority) {
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class<? extends BaseActivityImpl>) null, (Object) null);
        presentationRequest.setPriority(dialogPriority);
        g3.w(presentationRequest);
    }

    static /* synthetic */ void Z(s0 s0Var, Fragment fragment, Navigator.DialogPriority dialogPriority, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            dialogPriority = Navigator.DialogPriority.TOP;
        }
        s0Var.Y(fragment, dialogPriority);
    }

    private final void a0() {
        boolean z10;
        String str;
        String str2;
        if (this.f20787d == PYRAccountReinstateType.PYRART_SelfExclusion) {
            z10 = true;
        } else {
            z10 = false;
        }
        o7 o7Var = new o7();
        b bVar = new b();
        bVar.k(false);
        bVar.q(true);
        bVar.s(false);
        bVar.p("@reinstate-base-info-style");
        if (z10) {
            str = "TXTWCL_Your_self_exclusion_has_ended_1";
        } else {
            str = "TXTWCL_Reinstate_your_account";
        }
        bVar.setTitle(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        if (z10) {
            str2 = z2.r("TXTWCL_If_you_want_to_reinstate_your__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + z2.r("TXTWCL_If_you_would_prefer_to_remain__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str2 = z2.r("TXTWCL_You_have_been_removed_from_the_ELL_3", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        bVar.l(str2);
        bVar.setButtons(r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Reinstate", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new l0(this)), new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Do_not_reinstate", "Do Not Reinstate", (String) null, (String) null, (String) null, (String) null, 60, (Object) null), "CANCEL_BTN", new m0(this, z10))));
        bVar.o(new c(this, z10));
        Z(this, o7Var.W0(bVar, "ReinstateBaseDialog"), (Navigator.DialogPriority) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void b0(s0 s0Var) {
        s0Var.k0();
    }

    /* access modifiers changed from: private */
    public static final void c0(s0 s0Var, boolean z10) {
        s0Var.W(z10);
    }

    private final void d0() {
        o7 o7Var = new o7();
        b bVar = new b();
        bVar.k(false);
        bVar.q(true);
        bVar.s(false);
        bVar.p("@reinstate-base-info-style");
        bVar.setTitle(z2.r("TXTWCL_You_have_opted_not_to_reinstat_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        bVar.l(z2.r("TXTWCL_You_have_opted_not_to_reinstat_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        bVar.setButtons(r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new p0(this)), new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTWCL_How_else_can_I_stay_safeX"), "CANCEL_BTN", new q0(this))));
        bVar.o(new d(this));
        Z(this, o7Var.W0(bVar, "ReinstateCancelDialog"), (Navigator.DialogPriority) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void e0(s0 s0Var) {
        s0Var.X(false);
    }

    /* access modifiers changed from: private */
    public static final void f0(s0 s0Var) {
        i.j().J("sn.responsiblegaming");
        s0Var.X(false);
    }

    /* access modifiers changed from: private */
    public static final void h0(s0 s0Var) {
        s0Var.X(true);
    }

    /* access modifiers changed from: private */
    public static final void i0(s0 s0Var) {
        i.j().J("sn.change.deposit.limits");
        s0Var.X(true);
    }

    /* access modifiers changed from: private */
    public static final void j0(s0 s0Var) {
        i.j().J("sn.responsiblegaming");
        s0Var.X(true);
    }

    private final void k0() {
        String str;
        o7 o7Var = new o7();
        b bVar = new b();
        bVar.k(false);
        bVar.q(false);
        bVar.s(false);
        bVar.r(false);
        bVar.p("@reinstate-confirm-info-style");
        bVar.setTitle(z2.r("TXTWCL_Confirm_you_want_to_reinstate__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        MessageBoxFragment.AlertScreenButton[] alertScreenButtonArr = new MessageBoxFragment.AlertScreenButton[2];
        if (this.f20787d == PYRAccountReinstateType.PYRART_SelfExclusion) {
            str = "TXTCLI_Reinstate";
        } else {
            str = "TXTMOB_Confirm_and_reinstate";
        }
        alertScreenButtonArr[0] = new MessageBoxFragment.AlertScreenButton(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new n0(this));
        alertScreenButtonArr[1] = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Cancel"), "CANCEL_BTN", new o0(this));
        bVar.setButtons(r.m(alertScreenButtonArr));
        Z(this, o7Var.W0(bVar, "ReinstateConfirmDialog"), (Navigator.DialogPriority) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void l0(s0 s0Var) {
        Regulator.requestReinstateAccount(s0Var.f20787d);
    }

    /* access modifiers changed from: private */
    public static final void m0(s0 s0Var) {
        s0Var.W(s0Var.f20787d == PYRAccountReinstateType.PYRART_SelfExclusion);
    }

    /* access modifiers changed from: private */
    public static final void o0(s0 s0Var) {
        s0Var.X(false);
    }

    public final void g0() {
        boolean z10;
        List list;
        if (this.f20787d == PYRAccountReinstateType.PYRART_BanByRegulator || (q.f39874p0.c() instanceof k)) {
            z10 = true;
        } else {
            z10 = false;
        }
        o7 o7Var = new o7();
        b bVar = new b();
        bVar.k(false);
        bVar.q(true);
        bVar.s(false);
        bVar.p("@reinstate-complete-info-style");
        bVar.setTitle(z2.r("TXTWCL_Your_account_has_been_reinstat_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        if (z10) {
            bVar.n(z2.r("TXTWCL_You_have_been_reinstated_and_c_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTMOB_If_you_want_to_better_understa_ELL", "pokerstars://account-history-statement", "pokerstars://help-center", (String) null, (String) null, (String) null, 56, (Object) null) + 10 + 10 + z2.r("TXTCLI_A_summary_of_your_pre_ban_acti_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTMOB_For_guidance_about_Gambling_ri_ELL", "pokerstars://responsible-gaming-settings", "{{#resolve}}mc_responsible{{/resolve}}", (String) null, (String) null, (String) null, 56, (Object) null) + 10);
        } else {
            bVar.l(z2.r("TXTCLI_To_continue_playing_safelyX_ou_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTWCL_Visit_our_Responsible_gaming_p_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10);
        }
        if (z10) {
            list = q.e(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new i0(this)));
        } else {
            list = r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Set_Deposit_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new j0(this)), new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Responsible_gaming", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CANCEL_BTN", new k0(this)));
        }
        bVar.setButtons(list);
        bVar.o(new e(this));
        Z(this, o7Var.W0(bVar, "ReinstateCompleteDialog"), (Navigator.DialogPriority) null, 2, (Object) null);
    }

    public void m() {
        if (this.f20786c) {
            g0();
        } else {
            a0();
        }
    }

    public final void n0() {
        o7 o7Var = new o7();
        b bVar = new b();
        bVar.k(false);
        bVar.q(true);
        bVar.p("@reinstate-base-info-style");
        bVar.setTitle("Self-exclusion cannot be removed due to system error");
        bVar.l("Process could not be completed, please try later");
        bVar.setButtons(q.e(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "CONFIRM_BTN", new r0(this))));
        bVar.o(new f(this));
        Z(this, o7Var.W0(bVar, "ReinstateErrorDialog"), (Navigator.DialogPriority) null, 2, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(boolean z10, PYRAccountReinstateType pYRAccountReinstateType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? PYRAccountReinstateType.PYRART_SelfExclusion : pYRAccountReinstateType);
    }
}
