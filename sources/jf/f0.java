package jf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRNetDepositLimitUserChoice;
import com.pokerstars.mpsrv.VectorLimitInfo;
import hf.i;
import java.util.Iterator;
import java.util.List;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;
import tf.q;
import we.p1;

public final class f0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f38929c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f38930d;

    /* renamed from: e  reason: collision with root package name */
    private final VectorLimitInfo f38931e;

    /* renamed from: f  reason: collision with root package name */
    private Navigator.OnPresentationChangeListener f38932f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public a f38933g = a.STATE_INFO;

    /* renamed from: h  reason: collision with root package name */
    private Fragment f38934h;

    public enum a {
        STATE_INFO,
        STATE_KEEP,
        STATE_SET
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f38935a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                jf.f0$a[] r0 = jf.f0.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                jf.f0$a r1 = jf.f0.a.STATE_INFO     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                jf.f0$a r1 = jf.f0.a.STATE_KEEP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                jf.f0$a r1 = jf.f0.a.STATE_SET     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f38935a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jf.f0.b.<clinit>():void");
        }
    }

    public static final class c implements Navigator.OnPresentationChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f38936a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f0 f38937b;

        c(String str, f0 f0Var) {
            this.f38936a = str;
            this.f38937b = f0Var;
        }

        public void onPresentationChange(@NotNull Navigator.PresentationChange presentationChange) {
            if (Intrinsics.a(presentationChange.getScreenTag(), this.f38936a) && presentationChange.getType() == Navigator.PresentationChangeType.DISMISS) {
                if (this.f38937b.f38933g == a.STATE_INFO) {
                    z.I(PYRNetDepositLimitUserChoice.PYRNDLC_Dismiss);
                }
                this.f38937b.T();
            }
        }
    }

    public f0(@NotNull String str, @NotNull String str2, VectorLimitInfo vectorLimitInfo) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f38929c = str;
        this.f38930d = str2;
        this.f38931e = vectorLimitInfo;
    }

    private final String S(VectorLimitInfo vectorLimitInfo) {
        if (vectorLimitInfo == null) {
            return "";
        }
        Iterator it = vectorLimitInfo.iterator();
        while (it.hasNext()) {
            LimitInfo limitInfo = (LimitInfo) it.next();
            if (limitInfo.getType() == PYRLimitType.PYRLT_MonthlyNetDepositLimit) {
                return f1.l(limitInfo.getAmount(), e1.Companion.a(limitInfo.getCurrency()), 0, 0, (q) null, false, 56, (Object) null);
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public final void T() {
        Navigator.OnPresentationChangeListener onPresentationChangeListener = this.f38932f;
        if (onPresentationChangeListener != null) {
            PlatformApplicationImpl.navigator().removeOnPresentationChangeListener(onPresentationChangeListener);
            this.f38932f = null;
        }
    }

    private final void U() {
        String str;
        String str2;
        List list;
        String str3;
        Class<f0> cls = f0.class;
        int i10 = b.f38935a[this.f38933g.ordinal()];
        if (i10 == 1) {
            str3 = z2.r("TXTCLI_Review_Net_Deposit_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            str2 = this.f38930d;
            list = r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Keep_net_deposit_limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "keepNetDepositLimit", new z(this)), new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Remove_net_deposit_limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "removeNetDepositLimit", new a0(this)));
            str = "sn.prompt-net-deposits-info";
            cls = null;
        } else if (i10 == 2) {
            str3 = z2.r("TXTCLI_Net_Deposit_Limit_Retained", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            str2 = z2.r("TXTCLI_Your_Net_Deposit_Limit_of_N0_w_ELL", S(this.f38931e), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + "\n\n" + z2.r("TXTWCL_You_can_track_and_manage_your__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTWCL_If_you_have_any_questions_cont_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            list = r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Okay", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "okay", new b0(this)), new MessageBoxFragment.AlertScreenButton(p1.n(z2.r("TXTWCL_Xa_hrefXXN0XXView_your_net_dep_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)).toString(), "viewYourNetDepositLimit", new c0(this)));
            str = "sn.prompt-net-deposits-keep";
        } else if (i10 == 3) {
            str3 = z2.r("TXTCLI_Net_Deposit_Limit_Removed", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            str2 = z2.r("TXTCLI_Your_current_Net_Deposit_Limit_ELL", S(this.f38931e), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTCLI_To_continue_playing_safelyX_ou_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            list = r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Set_Deposit_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "setNetDepositLimit", new d0(this)), new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Not_Now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "notNow", new e0(this)));
            str = "sn.prompt-net-deposits-set";
        } else {
            throw new r();
        }
        o7 o7Var = new o7();
        o7.b bVar = new o7.b();
        bVar.setTitle(str3);
        bVar.n(str2);
        bVar.setButtons(list);
        bVar.p("@net-deposits-info-style");
        bVar.k(true);
        bVar.q(true);
        bVar.setAutoDismissOnLogout(true);
        bVar.setScreenName(str);
        bVar.setStateClassToFinishOnDismiss(cls);
        Unit unit = Unit.f39065a;
        o7 X0 = o7.X0(o7Var, bVar, (String) null, 2, (Object) null);
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, X0, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 32, (DefaultConstructorMarker) null);
        presentationRequest.setPriority(Navigator.DialogPriority.REGULAR);
        c cVar = new c(g3.w(presentationRequest), this);
        PlatformApplicationImpl.navigator().addOnPresentationChangeListener(cVar);
        this.f38932f = cVar;
        this.f38934h = X0;
    }

    /* access modifiers changed from: private */
    public static final void V(f0 f0Var) {
        z.I(PYRNetDepositLimitUserChoice.PYRNDLC_Keep);
        f0Var.f38933g = a.STATE_KEEP;
        f0Var.U();
        f0Var.T();
    }

    /* access modifiers changed from: private */
    public static final void W(f0 f0Var) {
        z.I(PYRNetDepositLimitUserChoice.PYRNDLC_Remove);
        f0Var.f38933g = a.STATE_SET;
        f0Var.U();
        f0Var.T();
    }

    /* access modifiers changed from: private */
    public static final void X(f0 f0Var) {
        f0Var.T();
    }

    /* access modifiers changed from: private */
    public static final void Y(f0 f0Var) {
        i.j().J("sn.net.deposit.limits");
        f0Var.T();
    }

    /* access modifiers changed from: private */
    public static final void Z(f0 f0Var) {
        i.j().J("sn.change.deposit.limits");
        f0Var.T();
    }

    /* access modifiers changed from: private */
    public static final void a0(f0 f0Var) {
        f0Var.T();
    }

    public void m() {
        U();
    }

    public boolean q() {
        Fragment fragment = this.f38934h;
        if (fragment != null) {
            g3.h(fragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
        return super.q();
    }
}
