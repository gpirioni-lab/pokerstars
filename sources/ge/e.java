package ge;

import ae.w1;
import ag.g;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.casinog.fragments.k7;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.views.MfStarsWebCashierView;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.f;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import jf.r0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.f0;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.g0;
import we.p1;
import wf.b0;
import wf.e0;
import wf.i;
import wf.k;
import wf.p;
import wf.u;

public final class e extends r implements f {
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    public static final a f26014m0 = new a((DefaultConstructorMarker) null);
    private w1 Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public l0 f26015a0;
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private final m f26016f0 = o.a(new c(this));
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final m f26017g0 = o.a(new f(this));
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private final m f26018h0 = o.a(d.f26025l);

    /* renamed from: i0  reason: collision with root package name */
    private String f26019i0;

    /* renamed from: j0  reason: collision with root package name */
    private Boolean f26020j0;
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    private WeakReference<MfStarsWebCashierView> f26021k0 = new WeakReference<>((Object) null);

    /* renamed from: l0  reason: collision with root package name */
    private WeakReference<k7> f26022l0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(@NotNull e0 e0Var) {
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putString("flow", e0Var.name());
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f26023a;

        b(e eVar) {
            this.f26023a = eVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                f.a.a(this.f26023a, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }
    }

    static final class c extends t implements Function0<e0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f26024l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(e eVar) {
            super(0);
            this.f26024l = eVar;
        }

        /* renamed from: b */
        public final e0 invoke() {
            e0.a aVar = e0.Companion;
            Bundle arguments = this.f26024l.getArguments();
            return aVar.a(arguments != null ? arguments.getString("flow") : null);
        }
    }

    static final class d extends t implements Function0<JsonObject> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f26025l = new d();

        d() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final JsonObject invoke() {
            return com.pokerstars.mf.w1.L(y7.e().h("@r2d-fragment-style"));
        }
    }

    /* renamed from: ge.e$e  reason: collision with other inner class name */
    public static final class C0369e extends FragmentStateAdapter {

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ e f26026o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ m0<String> f26027p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0369e(e eVar, m0<String> m0Var, FragmentManager fragmentManager, androidx.lifecycle.m mVar) {
            super(fragmentManager, mVar);
            this.f26026o = eVar;
            this.f26027p = m0Var;
        }

        @NotNull
        public Fragment G(int i10) {
            int i11 = i10;
            k a10 = k.Z.a((JsonElement) this.f26026o.l1().get(i10), i11, this.f26026o.i1(), (String) this.f26027p.f39149a, this.f26026o.getTag());
            e eVar = this.f26026o;
            a10.X0(eVar);
            a10.V0(eVar.f26015a0);
            return a10;
        }

        public int getItemCount() {
            return this.f26026o.l1().size();
        }

        public long getItemId(int i10) {
            return (long) i10;
        }
    }

    static final class f extends t implements Function0<List<? extends JsonElement>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f26028l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(e eVar) {
            super(0);
            this.f26028l = eVar;
        }

        @NotNull
        public final List<JsonElement> invoke() {
            MfLobbyService.n1().P();
            JsonArray H = com.pokerstars.mf.w1.H(MfLobbyService.n1().C0().get("r2d"));
            e eVar = this.f26028l;
            ArrayList arrayList = new ArrayList();
            for (Object next : H) {
                JsonElement jsonElement = (JsonElement) next;
                boolean z10 = false;
                String str = null;
                boolean c10 = g.c(com.pokerstars.mf.w1.s(jsonElement, "visibility"), false, 2, (Object) null);
                ArrayList<String> c11 = com.pokerstars.mf.w1.c(com.pokerstars.mf.w1.n(jsonElement, "flows"));
                if (c10) {
                    e0 b12 = eVar.i1();
                    if (b12 != null) {
                        str = b12.getValue();
                    }
                    if (z.X(c11, str)) {
                        z10 = true;
                    }
                }
                if (z10) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
    }

    private final boolean e1(Integer num) {
        ViewPager2 viewPager2;
        int i10;
        boolean z10;
        w1 w1Var = this.Z;
        if (w1Var == null || (viewPager2 = w1Var.f20286c) == null) {
            return true;
        }
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = viewPager2.getCurrentItem();
        }
        if (i10 > 0 || i1() == e0.ChangeAddress) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return z10;
        }
        boolean p10 = com.pokerstars.mf.w1.p(l1().get(viewPager2.getCurrentItem()), "showWebViewBackButton", true);
        Boolean bool = this.f26020j0;
        if (!p10 || bool == null) {
            return z10;
        }
        return bool.booleanValue();
    }

    static /* synthetic */ boolean f1(e eVar, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        return eVar.e1(num);
    }

    private final View g1() {
        ImageView imageView = new ImageView(getActivity());
        imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        imageView.setOnClickListener(new c(this));
        com.pokerstars.casinog.views.d.h(imageView, j1().get("ivBonusSummary"));
        return imageView;
    }

    /* access modifiers changed from: private */
    public static final void h1(e eVar, View view) {
        String str;
        sd.c.f28159a.q("bonusSummary");
        l0 l0Var = eVar.f26015a0;
        Boolean bool = null;
        if (l0Var != null) {
            str = l0Var.g();
        } else {
            str = null;
        }
        l0 l0Var2 = eVar.f26015a0;
        if (l0Var2 != null) {
            bool = Boolean.valueOf(l0Var2.h0());
        }
        new ce.e(str, bool).D0();
    }

    /* access modifiers changed from: private */
    public final e0 i1() {
        return (e0) this.f26016f0.getValue();
    }

    private final JsonObject j1() {
        return (JsonObject) this.f26018h0.getValue();
    }

    private final k k1(int i10) {
        Fragment fragment;
        if (l1().size() > i10) {
            fragment = getChildFragmentManager().n0("f" + i10);
        } else {
            fragment = null;
        }
        if (fragment instanceof k) {
            return (k) fragment;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final List<JsonElement> l1() {
        return (List) this.f26017g0.getValue();
    }

    private final void m1() {
        String str;
        boolean z10;
        e0 i12 = i1();
        if (i12 != null) {
            str = i12.getCategory();
        } else {
            str = null;
        }
        boolean a10 = Intrinsics.a(str, e0.RMF.getCategory());
        UserInfo F2 = MfRAMService.R1().F2();
        boolean b10 = sf.f.b(F2);
        if (F2 != null) {
            z10 = F2.hasUserFlag(PYRUserFlags.PYRFLG_LicenseMobileVerified);
        } else {
            z10 = false;
        }
        if (a10 && b10 && !z10) {
            Authentication.requestLogout(true);
        }
    }

    private final void o1(int i10) {
        ViewPager2 viewPager2;
        w1 w1Var = this.Z;
        if (w1Var != null) {
            viewPager2 = w1Var.f20286c;
        } else {
            viewPager2 = null;
        }
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i10);
        }
        updateNavigationElements();
    }

    /* access modifiers changed from: private */
    public static final void p1() {
        b0.f40588a.l(false);
    }

    private final boolean q1() {
        ViewPager2 viewPager2;
        String str;
        boolean z10;
        boolean z11;
        w1 w1Var = this.Z;
        if (w1Var == null || (viewPager2 = w1Var.f20286c) == null) {
            return false;
        }
        boolean p10 = com.pokerstars.mf.w1.p(l1().get(viewPager2.getCurrentItem()), "showBonusSummary", false);
        u uVar = u.f40749a;
        l0 l0Var = this.f26015a0;
        Boolean bool = null;
        if (l0Var != null) {
            str = l0Var.g();
        } else {
            str = null;
        }
        l0 l0Var2 = this.f26015a0;
        if (l0Var2 != null) {
            bool = Boolean.valueOf(l0Var2.h0());
        }
        if (uVar.k(str, bool) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        MfStarsWebCashierView mfStarsWebCashierView = this.f26021k0.get();
        if (mfStarsWebCashierView != null) {
            z11 = mfStarsWebCashierView.getDepositBonusVisibility();
        } else {
            z11 = true;
        }
        if (!p10 || !z10 || !z11) {
            return false;
        }
        return true;
    }

    private final boolean r1() {
        return f1(this, (Integer) null, 1, (Object) null) && i1() != e0.ChangeAddress;
    }

    private final void s1() {
        String r10 = z2.r("TXTCLI_Exit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Exit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "exit", new b(this)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null));
        g3.K(b8.K0(new b8(), r10, z2.r("TXTWCL_You_may_lose_your_progress_if__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + " \n " + z2.r("TXTMOB_Are_you_sure_you_want_to_exitX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, arrayList, Boolean.FALSE, 0, 32, (Object) null), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void t1(e eVar) {
        f.a.a(eVar, (Navigator.OnCompletedListener) null, 1, (Object) null);
    }

    private final void u1() {
        String str;
        e0 i12 = i1();
        if (i12 != null) {
            str = i12.getCategory();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, e0.RMF.getCategory())) {
            p pVar = new p((f) null, this.f26015a0, (Bundle) null, (Button) null);
            pVar.y("UPDATE_USER_DATA_ALL");
            pVar.y("UPDATE_GAMING_LIMITS");
        }
    }

    public void a(String str) {
        if (p1.u(str)) {
            this.f26019i0 = str;
            updateNavigationElements();
        }
    }

    public void b(Navigator.OnCompletedListener onCompletedListener) {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, onCompletedListener);
    }

    public void c(View view, boolean z10) {
        this.f26021k0 = (!(view instanceof MfStarsWebCashierView) || !z10) ? new WeakReference<>((Object) null) : new WeakReference<>(view);
    }

    public void e(boolean z10) {
        this.f26020j0 = Boolean.valueOf(z10);
        updateNavigationElements();
    }

    public void e0() {
        ViewPager2 viewPager2;
        w1 w1Var = this.Z;
        if (w1Var != null && (viewPager2 = w1Var.f20286c) != null) {
            l(Integer.valueOf(viewPager2.getCurrentItem() + 1));
        }
    }

    public void f0(boolean z10) {
        k7 k7Var;
        if (z10) {
            WeakReference<k7> weakReference = new WeakReference<>(new k7());
            this.f26022l0 = weakReference;
            k7 k7Var2 = weakReference.get();
            if (k7Var2 != null) {
                g3.y(k7Var2, this, Navigator.DialogPriority.NONE, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 16, (Object) null);
                return;
            }
            return;
        }
        WeakReference<k7> weakReference2 = this.f26022l0;
        if (!(weakReference2 == null || (k7Var = weakReference2.get()) == null)) {
            g3.h(k7Var, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
        WeakReference<k7> weakReference3 = this.f26022l0;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        this.f26022l0 = null;
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public List<View> getRightButtons() {
        BaseActivityImpl baseActivityImpl;
        View createRightBackButton;
        ArrayList arrayList = new ArrayList();
        if (q1()) {
            arrayList.add(g1());
        }
        if (r1()) {
            s activity = getActivity();
            if (activity instanceof BaseActivityImpl) {
                baseActivityImpl = (BaseActivityImpl) activity;
            } else {
                baseActivityImpl = null;
            }
            if (!(baseActivityImpl == null || (createRightBackButton = baseActivityImpl.createRightBackButton()) == null)) {
                arrayList.add(createRightBackButton);
            }
        }
        return arrayList;
    }

    public Class<r0> getStateToFinishOnDismiss() {
        if (i1() == e0.SignUp) {
            return r0.class;
        }
        return null;
    }

    @NotNull
    public String getStyleName() {
        if (l1.h()) {
            return "@wide-screen-dialog-custom-close-button";
        }
        if (g0.F()) {
            return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
        }
        return "@r2d-dark-wide-screen-dialog-custom-close-button";
    }

    @NotNull
    public String getTitleText() {
        ViewPager2 viewPager2;
        w1 w1Var = this.Z;
        if (w1Var != null) {
            viewPager2 = w1Var.f20286c;
        } else {
            viewPager2 = null;
        }
        if (l1().isEmpty() || viewPager2 == null) {
            return p1.C(super.getTitleText());
        }
        JsonElement jsonElement = l1().get(viewPager2.getCurrentItem());
        String C = p1.C(com.pokerstars.mf.w1.z(jsonElement, "title"));
        if (!com.pokerstars.mf.w1.p(jsonElement, "showWebViewTitle", false) || !p1.u(this.f26019i0)) {
            return z2.v(z2.f31909a, C, (String) null, 2, (Object) null);
        }
        return p1.C(this.f26019i0);
    }

    public void i(boolean z10) {
        ProgressBar progressBar;
        int i10;
        w1 w1Var = this.Z;
        if (w1Var != null) {
            progressBar = w1Var.f20285b;
        } else {
            progressBar = null;
        }
        if (progressBar != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            progressBar.setVisibility(i10);
        }
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void l(Integer num) {
        ViewPager2 viewPager2;
        int i10;
        Integer num2;
        w1 w1Var = this.Z;
        if (w1Var != null && (viewPager2 = w1Var.f20286c) != null) {
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = viewPager2.getCurrentItem();
            }
            int i11 = i10 + 1;
            RecyclerView.h adapter = viewPager2.getAdapter();
            if (adapter != null) {
                num2 = Integer.valueOf(adapter.getItemCount());
            } else {
                num2 = null;
            }
            if (num2 != null && i11 == num2.intValue()) {
                f.a.a(this, (Navigator.OnCompletedListener) null, 1, (Object) null);
                return;
            }
            k k12 = k1(i11);
            if (k12 != null) {
                k12.d1(true);
                k12.c1(false);
            }
            o1(i11);
        }
    }

    public void n1(Integer num) {
        ViewPager2 viewPager2;
        int i10;
        w1 w1Var = this.Z;
        if (w1Var != null && (viewPager2 = w1Var.f20286c) != null) {
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = viewPager2.getCurrentItem();
            }
            k k12 = k1(i10);
            if (k12 != null) {
                k12.d1(false);
                k12.c1(false);
            }
            int i11 = i10 - 1;
            k k13 = k1(i11);
            if (k13 != null) {
                k13.c1(false);
            }
            sd.c.f28159a.q("back");
            if (viewPager2.getCurrentItem() <= 0) {
                return;
            }
            if (e1(num)) {
                o1(i11);
            } else {
                f.a.a(this, (Navigator.OnCompletedListener) null, 1, (Object) null);
            }
        }
    }

    public boolean onBackPressed() {
        ViewPager2 viewPager2;
        w1 w1Var = this.Z;
        if (w1Var == null || (viewPager2 = w1Var.f20286c) == null) {
            return super.onBackPressed();
        }
        int currentItem = viewPager2.getCurrentItem();
        if (currentItem <= 0) {
            return super.onBackPressed();
        }
        k k12 = k1(currentItem);
        boolean z10 = false;
        if (k12 != null && k12.handleBackPressed()) {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        n1(Integer.valueOf(currentItem));
        return true;
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        e0 i12 = i1();
        if (i12 != null) {
            str = i12.getCategory();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "rmf")) {
            b0.f40588a.l(true);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        w1 c10 = w1.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroy() {
        String str;
        super.onDestroy();
        l8.f31330a.k();
        e0 i12 = i1();
        if (i12 != null) {
            str = i12.getCategory();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "rmf")) {
            f0.M.postDelayed(new d(), 2500);
        }
        u1();
        m1();
        e0 i13 = i1();
        if (i13 != null) {
            wf.f0.f40628a.c(i13);
        }
    }

    public void onDestroyView() {
        i(false);
        this.Z = null;
        super.onDestroyView();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("data_state", this.f26015a0);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        l0 l0Var;
        ViewPager2 viewPager2;
        String string;
        Bundle bundle2 = bundle;
        super.onViewCreated(view, bundle);
        if (bundle2 == null || !bundle2.containsKey("data_state")) {
            l0Var = new l0((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (Date) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (Long) null, (String) null, (String) null, (wf.b) null, (String) null, (String) null, (BigDecimal) null, (BigDecimal) null, (BigDecimal) null, (BigDecimal) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (i) null, (String) null, (Date) null, (Date) null, (k) null, (String) null, (Long) null, (String) null, (Long) null, (String) null, (HashMap) null, (HashMap) null, -1, 536870911, (DefaultConstructorMarker) null);
        } else {
            l0Var = (l0) bundle2.getParcelable("data_state");
        }
        this.f26015a0 = l0Var;
        m0 m0Var = new m0();
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("action-payload")) == null)) {
            m0Var.f39149a = com.pokerstars.mf.w1.O(com.pokerstars.mf.w1.G(string).get("params"), "");
        }
        w1 w1Var = this.Z;
        if (!(w1Var == null || (viewPager2 = w1Var.f20286c) == null)) {
            viewPager2.setOffscreenPageLimit(l1().size());
            viewPager2.setUserInputEnabled(false);
            viewPager2.setOrientation(0);
            viewPager2.setAdapter(new C0369e(this, m0Var, getChildFragmentManager(), getViewLifecycleOwner().getLifecycle()));
        }
        if (bundle2 != null) {
            int size = l1().size();
            for (int i10 = 0; i10 < size; i10++) {
                k k12 = k1(i10);
                if (k12 != null) {
                    k12.X0(this);
                    k12.V0(this.f26015a0);
                }
            }
        }
    }

    public boolean shouldClose() {
        if (i1() == e0.ChangeAddress || i1() == e0.NativeRSAToken) {
            return true;
        }
        sd.c.f28159a.q("close");
        MfStarsWebCashierView mfStarsWebCashierView = this.f26021k0.get();
        if (mfStarsWebCashierView != null) {
            mfStarsWebCashierView.shouldClose();
            return false;
        }
        s1();
        return false;
    }

    public boolean showLeftBackButton() {
        return f1(this, (Integer) null, 1, (Object) null);
    }

    public void updateNavigationElements() {
        g3.X(this, (Navigator.OnCompletedListener) null);
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, j1());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
