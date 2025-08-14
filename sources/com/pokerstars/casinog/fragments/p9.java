package com.pokerstars.casinog.fragments;

import ag.s;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.n0;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebRamFragmentImpl;
import com.pokerstars.mpsrv.PYRWebClientDialogType;
import java.util.List;
import jf.o0;
import jf.p0;
import jf.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i2;
import we.j;
import we.p1;
import we.z;
import ze.g;

public final class p9 extends WebRamFragment implements NavigationBarDelegate, z7, i4 {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public boolean I;
    private x3 K;
    private t6 L;
    /* access modifiers changed from: private */
    public WebComponentsEnums.WebRamMode O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle a(@NotNull String str, long j10, boolean z10, boolean z11, @NotNull String str2) {
            Bundle genericSWBundle = WebRamFragment.getGenericSWBundle(str, j10, z10, z11);
            genericSWBundle.putString("SCREEN_NAME_ID", str2);
            return genericSWBundle;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24342a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode[] r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.CHANGE_PASSWORD_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.RESTRICT_DEPOSIT_LIMIT_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.RESTRICT_DEPOSIT_EXTENDED_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f24342a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.p9.b.<clinit>():void");
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p9 f24343a;

        c(p9 p9Var) {
            this.f24343a = p9Var;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off() && this.f24343a.O == WebComponentsEnums.WebRamMode.CHANGE_PASSWORD_SETTINGS) {
                g3.f(this.f24343a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p9 f24344l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f24345m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(p9 p9Var, boolean z10) {
            super(0);
            this.f24344l = p9Var;
            this.f24345m = z10;
        }

        public final void invoke() {
            boolean B0 = this.f24344l.I;
            boolean z10 = this.f24345m;
            if (B0 != z10) {
                ke.a aVar = ke.a.f26474a;
                if (z10) {
                    aVar.c();
                } else {
                    aVar.a();
                }
            }
        }
    }

    private final void E0(WebComponentsEnums.WebRamMode webRamMode, String str) {
        String str2;
        boolean z10;
        String a10 = s.a(webRamMode.getScreenName());
        this.O = webRamMode;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(y6.f31842a, p1.C(a10));
        if (str != null) {
            str2 = z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            str = str2;
        }
        arguments.putString("ARG_TITLE", str);
        setArguments(arguments);
    }

    /* renamed from: D0 */
    public p9 getNavigationBarDelegate() {
        if (!Intrinsics.a(getScreenName(), "sn.migration") || b2.k("showNavigationBarForMigration", false, false, 4, (Object) null)) {
            return this;
        }
        return null;
    }

    @NotNull
    /* renamed from: F0 */
    public p9 initCompleteAccountVerification(@NotNull String str) {
        initImpl(WebComponentsEnums.WebRamMode.COMPLETE_ACCOUNT_VERIFICATION, str, "TXTCLI_Verify_My_Account", PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    @NotNull
    /* renamed from: G0 */
    public p9 initConfirmAccountDetails() {
        initImpl(WebComponentsEnums.WebRamMode.CONFIRM_ACCOUNT_DETAILS, (String) null, "TXTCLI_Your_Account_Details", PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    @NotNull
    public final p9 H0() {
        initImpl(WebComponentsEnums.WebRamMode.NET_DEPOSIT_LIMIT, (String) null, "TXTWCL_Net_Deposit_Limit_4", PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    @NotNull
    /* renamed from: I0 */
    public p9 initRestrictCasinoLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_CASINO_LIMIT_SETTINGS, (String) null, "TXTCLI_Restrict_Casino_Limit", PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    @NotNull
    public final p9 J0() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_DAILY_LOGIN_TIME);
        return this;
    }

    @NotNull
    public final p9 K0(@NotNull String str) {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_TIME_BETWEEN_LOGIN, (String) null, str, PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    @NotNull
    public final p9 L0(@NotNull String str) {
        initImpl(WebComponentsEnums.WebRamMode.VALIDATE_AVC, (String) null, str, PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
        return this;
    }

    public void close() {
        super.close();
        if (Intrinsics.a(i0(), "sn.change.pass")) {
            f4.f31157e.a().z("mfprefs_touchid_on", false);
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
        if (r3 == true) goto L_0x001f;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getScreenName() {
        /*
            r4 = this;
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L_0x000d
            java.lang.String r1 = "SCREEN_NAME_ID"
            java.lang.String r0 = r0.getString(r1)
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001e
            int r3 = r0.length()
            if (r3 <= 0) goto L_0x001a
            r3 = 1
            goto L_0x001b
        L_0x001a:
            r3 = 0
        L_0x001b:
            if (r3 != r1) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 == 0) goto L_0x0022
            goto L_0x0026
        L_0x0022:
            java.lang.String r0 = super.getScreenName()
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.p9.getScreenName():java.lang.String");
    }

    @NotNull
    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        String str;
        Class<o0> cls = o0.class;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(WebRamFragmentImpl.PATH);
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "/embedded/modal/auth/password-recovery")) {
            return p0.class;
        }
        if (Intrinsics.a("sn.migration", getScreenName())) {
            return x0.class;
        }
        return cls;
    }

    public String getStyleName() {
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            str = arguments.getString(BaseWebScreen.STYLE_NAME, (String) null);
        }
        if (p1.u(str)) {
            return str;
        }
        return "@wide-screen-dialog";
    }

    public String getTitleText() {
        String str;
        BaseWebViewContainer baseWebViewContainer;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("ARG_TITLE")) == null) {
            str = y6.f(i0());
        }
        if (!TextUtils.isEmpty(str) || !hasWebViewTitle() || (baseWebViewContainer = this.webViewContainer) == null) {
            return str;
        }
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getWebViewTitle();
        }
        return null;
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getString(com.pokerstars.mf.y6.f31842a);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String i0() {
        /*
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = com.pokerstars.mf.y6.f31842a
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = "sn.gai.dontsend"
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.p9.i0():java.lang.String");
    }

    /* access modifiers changed from: protected */
    public void init(@NotNull Bundle bundle, @NotNull WebComponentsEnums.WebRamMode webRamMode, String str) {
        super.init(bundle, webRamMode, str);
        E0(webRamMode, str);
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        View view2;
        View view3 = null;
        if (!MfRAMService.R1().B3() && this.O == WebComponentsEnums.WebRamMode.CHANGE_PASSWORD_SETTINGS) {
            g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
        this.L = new c(this);
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.K = x3Var;
        View x10 = x3Var.x(onCreateView, layoutInflater, bundle);
        if (g0.F()) {
            Window window = requireActivity().getWindow();
            if (window != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                view2 = view.findViewById(16908290);
            } else {
                view2 = null;
            }
            if (view2 instanceof ViewGroup) {
                view3 = (ViewGroup) view2;
            }
        } else {
            view3 = x10.getRootView();
        }
        g gVar = new g(requireActivity().getWindow());
        if (view3 != null) {
            n0.J0(view3, gVar);
            n0.S0(view3, gVar);
        }
        return x10;
    }

    public void onDestroyView() {
        i2.l(getView());
        t6 t6Var = this.L;
        if (t6Var != null) {
            t6Var.b();
        }
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.B(z10);
        }
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        WebComponentsEnums.WebRamMode webRamMode;
        x3 x3Var;
        super.onViewCreated(view, bundle);
        if (j.e(this.K)) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                webRamMode = (WebComponentsEnums.WebRamMode) BundleCompat.getSerializable(arguments, WebRamFragmentImpl.MODE, WebComponentsEnums.WebRamMode.class);
            } else {
                webRamMode = null;
            }
            if (webRamMode != null) {
                int i10 = b.f24342a[webRamMode.ordinal()];
                if (i10 != 1 && i10 != 2 && i10 != 3 && (x3Var = this.K) != null) {
                    x3Var.D(getActivity());
                    return;
                }
                return;
            }
            x3 x3Var2 = this.K;
            if (x3Var2 != null) {
                x3Var2.D(getActivity());
            }
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.E(z10);
        }
        z.b(new d(this, z10));
        this.I = z10;
    }
}
