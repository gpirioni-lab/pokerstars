package ce;

import ae.l3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.activity.l;
import androidx.appcompat.app.n;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Translation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.o1;
import ld.q1;
import le.h0;
import okhttp3.HttpUrl;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.u;
import se.r0;
import we.e1;
import we.w1;

public final class c0 extends n implements FragmentTagDelegate {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    @NotNull
    private final h0 I;
    private boolean K = true;
    /* access modifiers changed from: private */
    public int L = -1;
    private l3 O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f20735a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f20736b;

        public b(@NotNull String str, @NotNull String str2) {
            this.f20735a = str;
            this.f20736b = str2;
        }

        @NotNull
        public final String a() {
            return this.f20735a;
        }

        @NotNull
        public final String b() {
            return this.f20736b;
        }
    }

    public static final class c implements retrofit2.d<String> {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ retrofit2.b<String> f20737l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(retrofit2.b<String> bVar) {
                super(0);
                this.f20737l = bVar;
            }

            @NotNull
            public final String invoke() {
                HttpUrl url = this.f20737l.request().url();
                return "NPS-dismissed: " + url;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ retrofit2.b<String> f20738l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(retrofit2.b<String> bVar) {
                super(0);
                this.f20738l = bVar;
            }

            @NotNull
            public final String invoke() {
                HttpUrl url = this.f20738l.request().url();
                return "NPS-dismissed: " + url;
            }
        }

        c() {
        }

        public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
            d1.f(new Throwable("Cannot submit NPS-dismissed", th2));
            a3.k(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(bVar), 7, (Object) null);
        }

        public void onResponse(@NotNull retrofit2.b<String> bVar, @NotNull u<String> uVar) {
            if (!uVar.f()) {
                ResponseBody d10 = uVar.d();
                d1.f(new Throwable("Cannot submit NPS-dismissed: " + d10));
            }
            a3.f(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(bVar), 7, (Object) null);
        }
    }

    public static final class d extends BottomSheetDialog {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f20739a;

        public static final class a extends l {

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ c0 f20740d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c0 c0Var) {
                super(true);
                this.f20740d = c0Var;
            }

            public void b() {
                this.f20740d.dismissAllowingStateLoss();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(c0 c0Var, Context context, int i10) {
            super(context, i10);
            this.f20739a = c0Var;
        }

        /* access modifiers changed from: private */
        public static final void c(c0 c0Var) {
            c0Var.dismissAllowingStateLoss();
        }

        /* access modifiers changed from: protected */
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new d0(this.f20739a));
            } else {
                getOnBackPressedDispatcher().c(this, new a(this.f20739a));
            }
        }
    }

    public static final class e implements retrofit2.d<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f20741a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f20742b;

        e(c0 c0Var, int i10) {
            this.f20741a = c0Var;
            this.f20742b = i10;
        }

        public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
            d1.f(new Throwable("Cannot submit NPS", th2));
            this.f20741a.dismiss();
        }

        public void onResponse(@NotNull retrofit2.b<String> bVar, @NotNull u<String> uVar) {
            if (uVar.f()) {
                this.f20741a.L = this.f20742b;
                this.f20741a.O0(this.f20742b);
                sd.a.f("user", "scored", "nps-widget", (long) this.f20742b);
                return;
            }
            ResponseBody d10 = uVar.d();
            d1.f(new Throwable("Cannot submit NPS: " + d10));
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f20743l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ c0 f20744m;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f20745a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c0 f20746b;

            a(int i10, c0 c0Var) {
                this.f20745a = i10;
                this.f20746b = c0Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                if (g9.o(error, obj2)) {
                    String valueOf = String.valueOf(obj2);
                    if (URLUtil.isValidUrl(valueOf)) {
                        String d10 = e1.f28649a.d(valueOf, this.f20745a);
                        if (d10 != null) {
                            f0.A0().openExternalUrl(d10);
                        } else {
                            this.f20746b.H0();
                        }
                    } else {
                        this.f20746b.H0();
                    }
                } else {
                    this.f20746b.H0();
                }
                this.f20746b.F0();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(int i10, c0 c0Var) {
            super(0);
            this.f20743l = i10;
            this.f20744m = c0Var;
        }

        public final void invoke() {
            g9.n().z("nps-full-survey", PYRWebTokenType.PYRT_None, true, new a(this.f20743l, this.f20744m));
        }
    }

    public c0(@NotNull h0 h0Var) {
        this.I = h0Var;
    }

    /* access modifiers changed from: private */
    public final void F0() {
        this.K = false;
        dismiss();
    }

    private final b G0(int i10) {
        boolean z10;
        boolean z11 = true;
        if (i10 < 0 || i10 > e1.f28649a.h()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return new b(Translation.translate("TXTMOB_Thank_youX_WeXre_sorry_that_ou_ELL"), Translation.translate("TXTMOB_WeXd_love_to_hear_what_we_can__ELL"));
        }
        e1 e1Var = e1.f28649a;
        int h10 = e1Var.h() + 1;
        if (i10 > e1Var.e() || h10 > i10) {
            z11 = false;
        }
        if (z11) {
            return new b(Translation.translate("TXTMOB_Thank_youX_We_appreciate_your__ELL"), Translation.translate("TXTMOB_Is_there_anything_we_could_do__ELL"));
        }
        return new b(Translation.translate("TXTMOB_Thank_youX_We_value_your_loyal_ELL"), z2.r("TXTMOB_Want_to_share_what_you_like_ab_ELL", l1.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
    }

    /* access modifiers changed from: private */
    public final void H0() {
        sd.a.f("user", "nps-survey-failed", "nps-widget", 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.f19826h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean I0() {
        /*
            r2 = this;
            ae.l3 r0 = r2.O
            r1 = 0
            if (r0 == 0) goto L_0x0010
            android.widget.TextView r0 = r0.f19826h
            if (r0 == 0) goto L_0x0010
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0010
            r1 = 1
        L_0x0010:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ce.c0.I0():boolean");
    }

    private final void J0(int i10) {
        e1 e1Var = e1.f28649a;
        r0.f0().r(e1Var.c(), e1Var.g(i10)).enqueue(new c());
    }

    private final void K0() {
        f4.f31157e.a().B("mfprefs_nps_timestamp_on_dismiss", w1.f28803a.v().getMillis());
    }

    private final void L0() {
        f4.f31157e.a().B("mfprefs_nps_timestamp_on_score", w1.f28803a.v().getMillis());
    }

    private final void M0(int i10) {
        L0();
        r0.f0().r(e1.f28649a.b(), this.I.d(i10)).enqueue(new e(this, i10));
    }

    /* access modifiers changed from: private */
    public static final void N0(c0 c0Var, DialogInterface dialogInterface) {
        c0Var.V0();
    }

    /* access modifiers changed from: private */
    public final void O0(int i10) {
        l3 l3Var = this.O;
        if (l3Var != null) {
            l3Var.f19826h.setVisibility(4);
            l3Var.f19821c.setVisibility(4);
            b G0 = G0(i10);
            P0(i10);
            l3Var.f19827i.setText(G0.a());
            l3Var.f19825g.setText(G0.b());
            l3Var.f19820b.setText(Translation.translate("TXTMOB_Give_Feedback"));
            Q0(i10);
            l3Var.f19822d.setVisibility(0);
            l3Var.f19827i.setVisibility(0);
            l3Var.f19825g.setVisibility(0);
            l3Var.f19820b.setVisibility(0);
        }
    }

    private final void P0(int i10) {
        boolean z10;
        int i11;
        MfLottieAnimationView mfLottieAnimationView;
        boolean z11 = true;
        if (i10 < 0 || i10 > e1.f28649a.h()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i11 = q1.nps_emoji_sad;
        } else {
            e1 e1Var = e1.f28649a;
            int h10 = e1Var.h() + 1;
            if (i10 > e1Var.e() || h10 > i10) {
                z11 = false;
            }
            if (z11) {
                i11 = q1.nps_emoji_happy;
            } else {
                i11 = q1.nps_emoji_very_happy;
            }
        }
        l3 l3Var = this.O;
        if (l3Var != null && (mfLottieAnimationView = l3Var.f19822d) != null) {
            mfLottieAnimationView.setAnimation(i11);
        }
    }

    private final void Q0(int i10) {
        Button button;
        l3 l3Var = this.O;
        if (l3Var != null && (button = l3Var.f19820b) != null) {
            sf.e.q(button, 1000, new f(i10, this));
        }
    }

    private final void R0(int i10) {
        Button button;
        l3 l3Var = this.O;
        if (l3Var != null) {
            l3Var.f19824f.setOnClickListener(new a0(this));
            if (i10 == -1) {
                l3Var.f19826h.setText(this.I.c());
                JsonObject L2 = com.pokerstars.mf.w1.L(y7.e().h("nps-button-style"));
                int a10 = this.I.a();
                if (a10 >= 0) {
                    int i11 = 0;
                    while (true) {
                        View inflate = LayoutInflater.from(getContext()).inflate(o1.nps_widget_button, l3Var.f19821c, false);
                        if (inflate instanceof Button) {
                            button = (Button) inflate;
                        } else {
                            button = null;
                        }
                        if (button != null) {
                            button.setText(String.valueOf(i11));
                            button.setOnClickListener(new b0(this, i11));
                            com.pokerstars.casinog.views.d.h(button, L2);
                            l3Var.f19821c.addView(button);
                        }
                        if (i11 != a10) {
                            i11++;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                O0(i10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(c0 c0Var, View view) {
        c0Var.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void T0(c0 c0Var, int i10, View view) {
        c0Var.M0(i10);
    }

    private final void V0() {
        ViewParent viewParent;
        ViewParent parent;
        if (getDialog() instanceof BottomSheetDialog) {
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) getDialog()).findViewById(R.id.design_bottom_sheet);
            View view = null;
            if (frameLayout != null) {
                viewParent = frameLayout.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof View) {
                view = (View) viewParent;
            }
            if (frameLayout != null) {
                BottomSheetBehavior.from(frameLayout).setPeekHeight(frameLayout.getHeight());
            }
            if (view != null && (parent = view.getParent()) != null) {
                parent.requestLayout();
            }
        }
    }

    public final void U0() {
        if (!g3.W("MfNpsWidgetDialog")) {
            g3.H(this, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public void dismiss() {
        super.dismiss();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "MfNpsWidgetDialog";
    }

    public void onCancel(@NotNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        PlatformApplicationImpl.navigator().handleUserInteraction();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new d(this, requireContext(), getTheme());
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l3 c10 = l3.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        if (I0()) {
            K0();
        }
        if (this.K) {
            if (I0()) {
                sd.a.f("user", "question-dismissed", "nps-widget", 0);
                J0(1);
            } else {
                sd.a.f("user", "followup-dismissed", "nps-widget", 0);
                J0(2);
            }
        }
        super.onDismiss(dialogInterface);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        bundle.putInt("ARG_SCORED_VALUE", this.L);
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10 = -1;
        if (bundle != null) {
            i10 = bundle.getInt("ARG_SCORED_VALUE", -1);
        }
        R0(i10);
        com.pokerstars.casinog.views.d.K(view, com.pokerstars.mf.w1.L(y7.e().h("nps-dialog-style")));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new z(this));
        }
    }
}
