package ce;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.internal.ViewUtils;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.j7;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.PKRBuyInMoneyInfo;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.PKRHandType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mppoker.WebWidgetView;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import we.b2;
import we.i2;

public final class x extends c implements NavigationBarDelegate, View.OnClickListener, s9 {
    @NotNull

    /* renamed from: r0  reason: collision with root package name */
    public static final a f20801r0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    public static final String f20802s0 = b2.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    public static final String f20803t0 = b2.a();
    private boolean K;
    @NotNull
    private CharSequence L = "";
    @NotNull
    private com.pokerstars.mf.e1 O = com.pokerstars.mf.e1.PLAY;
    private int P = 2;
    private boolean Q;
    private boolean R;
    private int S;
    /* access modifiers changed from: private */
    public int T;
    private Long X;
    @NotNull
    private String Y = "";
    /* access modifiers changed from: private */
    public WebWidgetView Z;

    /* renamed from: a0  reason: collision with root package name */
    private ae.f f20804a0;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f20805f0;
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final d f20806g0 = new d(this);

    /* renamed from: h0  reason: collision with root package name */
    private MfCashierServiceDelegate f20807h0;

    /* renamed from: i0  reason: collision with root package name */
    private MfPokerDelegate f20808i0;

    /* renamed from: j0  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f20809j0;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f20810k0;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f20811l0;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public boolean f20812m0;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f20813n0;

    /* renamed from: o0  reason: collision with root package name */
    private boolean f20814o0;

    /* renamed from: p0  reason: collision with root package name */
    private long f20815p0;
    /* access modifiers changed from: private */

    /* renamed from: q0  reason: collision with root package name */
    public Integer f20816q0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a(boolean z10, String str) {
            x xVar = new x();
            Bundle bundle = new Bundle();
            bundle.putBoolean(x.f20802s0, z10);
            bundle.putString(x.f20803t0, str);
            xVar.setArguments(bundle);
            return xVar;
        }
    }

    static final class a0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20817l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a0(vf.f fVar) {
            super(0);
            this.f20817l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20817l;
            String o10 = fVar != null ? fVar.o() : null;
            return "PKR - .gameTypeName       " + o10;
        }
    }

    static final class a1 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20818l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a1(vf.f fVar) {
            super(0);
            this.f20818l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20818l;
            String o10 = fVar != null ? fVar.o() : null;
            return "PKR - .gameTypeName       " + o10;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f20819a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f20820b;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        static {
            /*
                com.pokerstars.mppoker.PKRBuyInMoneyInfo[] r0 = com.pokerstars.mppoker.PKRBuyInMoneyInfo.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRBuyInMoneyInfo r2 = com.pokerstars.mppoker.PKRBuyInMoneyInfo.PKRBMI_Unknown     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRBuyInMoneyInfo r3 = com.pokerstars.mppoker.PKRBuyInMoneyInfo.PKRBMI_EnoughMoney     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f20819a = r0
                com.pokerstars.mppoker.PKRGameType[] r0 = com.pokerstars.mppoker.PKRGameType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRGameType r3 = com.pokerstars.mppoker.PKRGameType.PKRG_TempestHoldemNL     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.pokerstars.mppoker.PKRGameType r1 = com.pokerstars.mppoker.PKRGameType.PKRG_6PlusHoldemNL     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                f20820b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ce.x.b.<clinit>():void");
        }
    }

    static final class b0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20821l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b0(vf.m mVar) {
            super(0);
            this.f20821l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20821l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.a()) : null;
            return "PKR - .availableChips     " + valueOf;
        }
    }

    static final class b1 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20822l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b1(vf.m mVar) {
            super(0);
            this.f20822l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20822l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.a()) : null;
            return "PKR - .availableChips     " + valueOf;
        }
    }

    public static final class c extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20823a;

        c(x xVar) {
            this.f20823a = xVar;
        }

        public void B(@NotNull String str) {
            this.f20823a.n0(str);
        }

        public void Q(Error error) {
            this.f20823a.k1(error);
        }

        public void R() {
            this.f20823a.p1();
        }

        public void d(long j10, @NotNull String str) {
            this.f20823a.i1(j10);
        }

        public void e(Error error) {
            this.f20823a.k1(error);
        }

        public void g() {
            if (this.f20823a.T > 0) {
                this.f20823a.C1();
            }
        }

        public void x(Error error) {
            this.f20823a.n1();
        }
    }

    static final class c0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20824l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c0(vf.m mVar) {
            super(0);
            this.f20824l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20824l;
            Integer valueOf = mVar != null ? Integer.valueOf(mVar.e()) : null;
            return "PKR - .chipsQuantum       " + valueOf;
        }
    }

    static final class c1 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20825l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c1(vf.m mVar) {
            super(0);
            this.f20825l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20825l;
            Integer valueOf = mVar != null ? Integer.valueOf(mVar.e()) : null;
            return "PKR - .chipsQuantum       " + valueOf;
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20826a;

        d(x xVar) {
            this.f20826a = xVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                this.f20826a.dismiss();
            }
        }
    }

    static final class d0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20827l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d0(vf.m mVar) {
            super(0);
            this.f20827l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20827l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.i()) : null;
            return "PKR - .minBuyIn           " + valueOf;
        }
    }

    static final class d1 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20828l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d1(vf.m mVar) {
            super(0);
            this.f20828l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20828l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.i()) : null;
            return "PKR - .minBuyIn           " + valueOf;
        }
    }

    public static final class e implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20829a;

        e(x xVar) {
            this.f20829a = xVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            String str;
            vf.f B = vf.q.B();
            boolean z10 = true;
            if (B == null || !B.X()) {
                z10 = false;
            }
            if (z10) {
                str = "sn.freemium";
            } else {
                str = "sn.deposit";
            }
            JsonObject I = hf.u0.I(str);
            I.addProperty("isFromTabletBuyInDeposit", Boolean.valueOf(we.g0.F()));
            this.f20829a.W0();
            hf.i.j().g(g3.m(), I);
        }
    }

    public static final class e0 implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20830a;

        e0(String str) {
            this.f20830a = str;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            nf.d.f39372a.t(UrlUtils.safeParseUri("MfBuyInFragment", this.f20830a), (Fragment) null);
        }
    }

    static final class e1 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20831l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e1(vf.m mVar) {
            super(0);
            this.f20831l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20831l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.h()) : null;
            return "PKR - .maxBuyIn           " + valueOf;
        }
    }

    public static final class f extends Settings.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f20832a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x f20833b;

        f(kotlin.jvm.internal.l0 l0Var, x xVar) {
            this.f20832a = l0Var;
            this.f20833b = xVar;
        }

        public void onSetMultiCurrencyConvertOptions(long j10) {
            if (this.f20832a.f39148a == j10) {
                this.f20833b.f20812m0 = true;
                vf.q.f40310c.a0();
            }
        }
    }

    public static final class f0 implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20834a;

        f0(x xVar) {
            this.f20834a = xVar;
        }

        public void onProgressChanged(@NotNull SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                this.f20834a.f20816q0 = Integer.valueOf(i10);
            }
            this.f20834a.A1();
        }

        public void onStartTrackingTouch(@NotNull SeekBar seekBar) {
        }

        public void onStopTrackingTouch(@NotNull SeekBar seekBar) {
        }
    }

    static final class g extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Error f20835l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(Error error) {
            super(0);
            this.f20835l = error;
        }

        @NotNull
        public final String invoke() {
            short errCode = this.f20835l.getErrCode();
            return "PKR - onError() errorCode: " + errCode;
        }
    }

    public static final class g0 extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20836a;

        g0(x xVar) {
            this.f20836a = xVar;
        }

        public void s(@NotNull RefillPlayMoneyResult refillPlayMoneyResult) {
            this.f20836a.n1();
        }
    }

    public static final class h implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20837a;

        h(x xVar) {
            this.f20837a = xVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f20837a.Y0();
        }
    }

    public static final class h0 implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20838a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f20839b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f20840c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ x f20841d;

        h0(String str, Runnable runnable, String str2, x xVar) {
            this.f20838a = str;
            this.f20839b = runnable;
            this.f20840c = str2;
            this.f20841d = xVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new MessageBoxFragment.AlertScreenButton(this.f20838a, this.f20839b));
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null));
            we.h.j(this.f20840c, this.f20841d.getParentFragment(), true, (Runnable) null, arrayList, 0, (String) null, 96, (Object) null);
        }
    }

    public static final class i implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Error f20842a;

        i(Error error) {
            this.f20842a = error;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            we.z0.j(this.f20842a);
        }
    }

    public static final class i0 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f20843a;

        i0(x xVar) {
            this.f20843a = xVar;
        }

        public void onGlobalLayout() {
            ViewTreeObserver q10 = i2.q(this.f20843a.Z);
            if (q10 != null) {
                q10.removeOnGlobalLayoutListener(this);
            }
            this.f20843a.z1();
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20844l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(vf.m mVar) {
            super(0);
            this.f20844l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20844l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.h()) : null;
            return "PKR - .maxBuyIn           " + valueOf;
        }
    }

    public static final class j0 implements Navigator.OnCompletedListener {
        j0() {
        }

        /* access modifiers changed from: private */
        public static final void b() {
            hf.i.j().g((Fragment) null, hf.u0.I("sn.rmf"));
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            hf.i.H(new y());
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20845l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(vf.m mVar) {
            super(0);
            this.f20845l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20845l;
            long j10 = 0;
            long h10 = mVar != null ? mVar.h() : 0;
            vf.m mVar2 = this.f20845l;
            if (mVar2 != null) {
                j10 = mVar2.i();
            }
            String p10 = a3.p(Boolean.valueOf(h10 >= j10));
            return "PKR - .maxBuyIn.valid     " + p10;
        }
    }

    static final class k0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20846l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k0(vf.m mVar) {
            super(0);
            this.f20846l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20846l;
            long j10 = 0;
            long h10 = mVar != null ? mVar.h() : 0;
            vf.m mVar2 = this.f20846l;
            if (mVar2 != null) {
                j10 = mVar2.i();
            }
            String p10 = a3.p(Boolean.valueOf(h10 >= j10));
            return "PKR - .maxBuyIn.valid     " + p10;
        }
    }

    static final class l extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20847l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(vf.m mVar) {
            super(0);
            this.f20847l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20847l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.f()) : null;
            return "PKR - .defaultBuyIn       " + valueOf;
        }
    }

    static final class l0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20848l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l0(vf.m mVar) {
            super(0);
            this.f20848l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20848l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.f()) : null;
            return "PKR - .defaultBuyIn       " + valueOf;
        }
    }

    static final class m extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20849l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(vf.f fVar) {
            super(0);
            this.f20849l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20849l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.b()) : null;
            return "PKR - .ante               " + valueOf;
        }
    }

    static final class m0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20850l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m0(vf.f fVar) {
            super(0);
            this.f20850l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20850l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.b()) : null;
            return "PKR - .ante               " + valueOf;
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20851l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(vf.f fVar) {
            super(0);
            this.f20851l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20851l;
            String h10 = fVar != null ? fVar.h() : null;
            return "PKR - .currency           " + h10;
        }
    }

    static final class n0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20852l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n0(vf.f fVar) {
            super(0);
            this.f20852l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20852l;
            String h10 = fVar != null ? fVar.h() : null;
            return "PKR - .currency           " + h10;
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20853l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(vf.f fVar) {
            super(0);
            this.f20853l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20853l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.X()) : null);
            return "PKR - .isPlayMoney        " + p10;
        }
    }

    static final class o0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20854l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o0(vf.f fVar) {
            super(0);
            this.f20854l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20854l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.X()) : null);
            return "PKR - .isPlayMoney        " + p10;
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20855l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(vf.f fVar) {
            super(0);
            this.f20855l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20855l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.W()) : null);
            return "PKR - .isHiLo             " + p10;
        }
    }

    static final class p0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20856l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p0(vf.f fVar) {
            super(0);
            this.f20856l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20856l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.W()) : null);
            return "PKR - .isHiLo             " + p10;
        }
    }

    static final class q extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20857l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(vf.f fVar) {
            super(0);
            this.f20857l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20857l;
            PKRPotStructure F = fVar != null ? fVar.F() : null;
            return "PKR - .potStructure       " + F;
        }
    }

    static final class q0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20858l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q0(vf.f fVar) {
            super(0);
            this.f20858l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20858l;
            PKRPotStructure F = fVar != null ? fVar.F() : null;
            return "PKR - .potStructure       " + F;
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20859l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(vf.f fVar) {
            super(0);
            this.f20859l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20859l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.u()) : null;
            return "PKR - .loBet              " + valueOf;
        }
    }

    static final class r0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20860l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r0(vf.f fVar) {
            super(0);
            this.f20860l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20860l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.u()) : null;
            return "PKR - .loBet              " + valueOf;
        }
    }

    static final class s extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20861l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(vf.f fVar) {
            super(0);
            this.f20861l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20861l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.q()) : null;
            return "PKR - .hiBet              " + valueOf;
        }
    }

    static final class s0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20862l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s0(vf.f fVar) {
            super(0);
            this.f20862l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20862l;
            Long valueOf = fVar != null ? Long.valueOf(fVar.q()) : null;
            return "PKR - .hiBet              " + valueOf;
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20863l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(vf.f fVar) {
            super(0);
            this.f20863l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20863l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.Y()) : null);
            return "PKR - .isPwdProtected     " + p10;
        }
    }

    static final class t0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20864l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t0(vf.f fVar) {
            super(0);
            this.f20864l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20864l;
            String p10 = a3.p(fVar != null ? Boolean.valueOf(fVar.Y()) : null);
            return "PKR - .isPwdProtected     " + p10;
        }
    }

    static final class u extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20865l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(vf.m mVar) {
            super(0);
            this.f20865l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20865l;
            String p10 = a3.p(mVar != null ? Boolean.valueOf(mVar.c()) : null);
            return "PKR - .canBuyIn           " + p10;
        }
    }

    static final class u0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<String> f20866l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u0(kotlin.jvm.internal.m0<String> m0Var) {
            super(0);
            this.f20866l = m0Var;
        }

        @NotNull
        public final String invoke() {
            T t10 = this.f20866l.f39149a;
            return "PKR - BuyInProviderInfo    " + t10;
        }
    }

    static final class v extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20867l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(vf.m mVar) {
            super(0);
            this.f20867l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20867l;
            String p10 = a3.p(mVar != null ? Boolean.valueOf(mVar.d()) : null);
            return "PKR - .canLeave           " + p10;
        }
    }

    static final class v0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20868l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v0(vf.m mVar) {
            super(0);
            this.f20868l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20868l;
            String p10 = a3.p(mVar != null ? Boolean.valueOf(mVar.c()) : null);
            return "PKR - .canBuyIn           " + p10;
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20869l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(vf.m mVar) {
            super(0);
            this.f20869l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20869l;
            return "PKR - PokerBuyInInfo      " + mVar;
        }
    }

    static final class w0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20870l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w0(vf.m mVar) {
            super(0);
            this.f20870l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20870l;
            String p10 = a3.p(mVar != null ? Boolean.valueOf(mVar.d()) : null);
            return "PKR - .canLeave           " + p10;
        }
    }

    /* renamed from: ce.x$x  reason: collision with other inner class name */
    static final class C0286x extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20871l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0286x(vf.m mVar) {
            super(0);
            this.f20871l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20871l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.k()) : null;
            return "PKR - .placeInList        " + valueOf;
        }
    }

    static final class x0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.m f20872l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        x0(vf.m mVar) {
            super(0);
            this.f20872l = mVar;
        }

        @NotNull
        public final String invoke() {
            vf.m mVar = this.f20872l;
            Long valueOf = mVar != null ? Long.valueOf(mVar.k()) : null;
            return "PKR - .placeInList        " + valueOf;
        }
    }

    static final class y extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20873l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        y(vf.f fVar) {
            super(0);
            this.f20873l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20873l;
            PKRGameType n10 = fVar != null ? fVar.n() : null;
            return "PKR - .gameType           " + n10;
        }
    }

    static final class y0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20874l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        y0(vf.f fVar) {
            super(0);
            this.f20874l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20874l;
            PKRGameType n10 = fVar != null ? fVar.n() : null;
            return "PKR - .gameType           " + n10;
        }
    }

    static final class z extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20875l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        z(vf.f fVar) {
            super(0);
            this.f20875l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20875l;
            PKRHandType p10 = fVar != null ? fVar.p() : null;
            return "PKR - .handType           " + p10;
        }
    }

    static final class z0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vf.f f20876l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        z0(vf.f fVar) {
            super(0);
            this.f20876l = fVar;
        }

        @NotNull
        public final String invoke() {
            vf.f fVar = this.f20876l;
            PKRHandType p10 = fVar != null ? fVar.p() : null;
            return "PKR - .handType           " + p10;
        }
    }

    /* access modifiers changed from: private */
    public final void A1() {
        ae.f fVar = this.f20804a0;
        if (fVar != null) {
            fVar.A.setText(a1(true, true));
            fVar.f19433j.setText(z2.r("TXTMOB_You_are_buying_in_for_N0", a1(false, true).toString(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        }
    }

    private final void B1() {
        int i10;
        boolean z10;
        vf.m t10 = vf.q.t();
        vf.f B = vf.q.B();
        kotlin.jvm.internal.m0 m0Var = new kotlin.jvm.internal.m0();
        m0Var.f39149a = "";
        if (!(t10 == null || B == null)) {
            long i11 = t10.i();
            long e12 = e1();
            long Z0 = Z0();
            PKRBuyInMoneyInfo b10 = t10.b();
            if (b10 == null) {
                i10 = -1;
            } else {
                i10 = b.f20819a[b10.ordinal()];
            }
            int i12 = 2;
            boolean z11 = false;
            if (i10 == 1 ? B.l() <= 0 ? Z0 >= i11 : Z0 >= B.l() : i10 == 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (t10.b() == PKRBuyInMoneyInfo.PKRBMI_EnoughMoneyInOtherCurrencies) {
                z11 = true;
            }
            this.S = this.T;
            if (this.K) {
                m0Var.f39149a = "BuyInCashState: Showing Confirmation";
                i12 = 6;
            } else if (z10 && !z11) {
                m0Var.f39149a = "BuyInCashState: Insufficient Funds";
                i12 = 3;
            } else if (t10.c()) {
                if (B.a0()) {
                    m0Var.f39149a = "BuyInCashState: Restricted Table";
                } else if (B.Y()) {
                    m0Var.f39149a = "BuyInCashState: Restricted Table PwdProtected";
                } else if (i11 == e12) {
                    m0Var.f39149a = "BuyInCashState: Single Value";
                } else {
                    m0Var.f39149a = "BuyInCashState: Default";
                    i12 = 1;
                }
                i12 = 4;
            } else if (!z11 || !z10) {
                m0Var.f39149a = "BuyInCashState: Default Single Value";
            } else {
                m0Var.f39149a = "BuyInCashState: Multi Currency";
                i12 = 5;
            }
            this.T = i12;
        }
        a3 a3Var = a3.f30956a;
        u0 u0Var = new u0(m0Var);
        a3 a3Var2 = a3Var;
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, u0Var, 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new x0(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new y0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new z0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a1(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b1(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c1(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d1(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e1(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new k0(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new l0(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new m0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new n0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new q0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new s0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new t0(B), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new v0(t10), 7, (Object) null);
        a3.J(a3Var2, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new w0(t10), 7, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C1() {
        /*
            r33 = this;
            r6 = r33
            vf.m r7 = vf.q.t()
            vf.f r8 = vf.q.B()
            com.pokerstars.mf.z r0 = com.pokerstars.mf.z.f31853c
            com.pokerstars.mpsrv.BalanceInfoEx r0 = r0.o()
            if (r8 == 0) goto L_0x0431
            long r1 = r8.l()
            r3 = 0
            r9 = 1
            r10 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0020
            r11 = 1
            goto L_0x0021
        L_0x0020:
            r11 = 0
        L_0x0021:
            boolean r12 = r8.X()
            long r1 = r33.Z0()
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x0066
            vf.q r3 = vf.q.f40310c
            com.pokerstars.mppoker.BuyInProvider r3 = r3.u()
            if (r3 == 0) goto L_0x0066
            com.pokerstars.mppoker.BuyInProvider$Info r3 = r3.getInfo()
            if (r3 == 0) goto L_0x0066
            com.pokerstars.mppoker.VectorCurrencyBalance r3 = r3.getBalances()
            if (r3 == 0) goto L_0x0066
            java.util.Iterator r3 = r3.iterator()
        L_0x0045:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0066
            java.lang.Object r4 = r3.next()
            com.pokerstars.mppoker.CurrencyBalance r4 = (com.pokerstars.mppoker.CurrencyBalance) r4
            java.lang.String r5 = r4.getCurrency()
            com.pokerstars.mf.e1 r13 = r6.O
            java.lang.String r13 = r13.getCode()
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r13)
            if (r5 == 0) goto L_0x0045
            long r1 = r4.getChips()
            goto L_0x0045
        L_0x0066:
            ae.f r13 = r6.f20804a0
            if (r13 == 0) goto L_0x0431
            android.widget.TextView r3 = r13.f19431h
            r14 = 0
            if (r11 == 0) goto L_0x0076
            com.pokerstars.mf.f1 r0 = com.pokerstars.mf.f1.f31151a
            java.lang.CharSequence r0 = r0.o(r1, r14, r9)
            goto L_0x00a5
        L_0x0076:
            if (r12 == 0) goto L_0x007d
            long r1 = r0.getPlayMoneyBalance()
            goto L_0x0081
        L_0x007d:
            long r1 = r0.getRealMoneyBalance()
        L_0x0081:
            r15 = r1
            if (r12 == 0) goto L_0x0087
            com.pokerstars.mf.e1 r0 = com.pokerstars.mf.e1.PLAY
            goto L_0x0091
        L_0x0087:
            com.pokerstars.mf.e1$a r1 = com.pokerstars.mf.e1.Companion
            java.lang.String r0 = r0.getDefaultCurrency()
            com.pokerstars.mf.e1 r0 = r1.a(r0)
        L_0x0091:
            r17 = r0
            int r0 = r6.P
            r19 = 0
            tf.q$a r1 = tf.q.f39874p0
            tf.q r20 = r1.c()
            r21 = 1
            r18 = r0
            java.lang.String r0 = com.pokerstars.mf.f1.j(r15, r17, r18, r19, r20, r21)
        L_0x00a5:
            r3.setText(r0)
            int r0 = r6.T
            r1 = 3
            r15 = 8
            if (r0 == r1) goto L_0x00b9
            android.widget.Button r0 = r13.f19432i
            r0.setVisibility(r15)
            com.pokerstars.casinog.views.RefillChipsButtonView r0 = r13.D
            r0.setVisibility(r15)
        L_0x00b9:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r13.f19434k
            int r1 = r6.T
            r5 = 4
            if (r1 != r5) goto L_0x00c2
            r1 = 4
            goto L_0x00c3
        L_0x00c2:
            r1 = 0
        L_0x00c3:
            r0.setVisibility(r1)
            android.widget.TextView r0 = r13.f19430g
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 62
            r23 = 0
            java.lang.String r16 = "TXTCLI_Current_Balance"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            r0.setText(r1)
            android.widget.TextView r0 = r13.A
            r4 = 2
            java.lang.CharSequence r1 = b1(r6, r9, r10, r4, r14)
            r0.setText(r1)
            if (r7 == 0) goto L_0x0125
            int r0 = r7.m()
            if (r0 <= 0) goto L_0x0125
            androidx.emoji.widget.EmojiTextView r3 = r13.f19449z
            long r1 = (long) r0
            r16 = 0
            r17 = 2
            r18 = 0
            r0 = r33
            r14 = r3
            r3 = r16
            r4 = r17
            r5 = r18
            java.lang.CharSequence r0 = U0(r0, r1, r3, r4, r5)
            java.lang.String r26 = r0.toString()
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 60
            r32 = 0
            java.lang.String r25 = "TXTINT_TN0"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r25, r26, r27, r28, r29, r30, r31, r32)
            r14.setText(r0)
            androidx.emoji.widget.EmojiTextView r0 = r13.f19449z
            r0.setVisibility(r10)
        L_0x0125:
            java.lang.String r0 = r8.k()
            if (r0 == 0) goto L_0x0138
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0133
            r0 = 1
            goto L_0x0134
        L_0x0133:
            r0 = 0
        L_0x0134:
            if (r0 != r9) goto L_0x0138
            r0 = 1
            goto L_0x0139
        L_0x0138:
            r0 = 0
        L_0x0139:
            if (r0 == 0) goto L_0x0149
            boolean r0 = we.g0.F()
            if (r0 != 0) goto L_0x0147
            boolean r0 = we.g0.z()
            if (r0 == 0) goto L_0x0149
        L_0x0147:
            r0 = 1
            goto L_0x014a
        L_0x0149:
            r0 = 0
        L_0x014a:
            if (r0 == 0) goto L_0x0150
            r6.u1(r8)
            goto L_0x0155
        L_0x0150:
            android.widget.FrameLayout r0 = r13.f19440q
            r0.setVisibility(r15)
        L_0x0155:
            int r0 = r6.T
            switch(r0) {
                case 1: goto L_0x02e4;
                case 2: goto L_0x02e4;
                case 3: goto L_0x0202;
                case 4: goto L_0x01e3;
                case 5: goto L_0x0191;
                case 6: goto L_0x015c;
                default: goto L_0x015a;
            }
        L_0x015a:
            goto L_0x0431
        L_0x015c:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r13.f19434k
            r1 = 4
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r13.f19428e
            r0.setVisibility(r10)
            android.widget.ImageView r0 = r13.f19428e
            r1 = 0
            r0.setAlpha(r1)
            android.widget.ImageView r0 = r13.f19428e
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r1 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r0 = r0.alpha(r1)
            r0.start()
            android.widget.TextView r0 = r13.f19447x
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = "TXTMOB_You_have_a_seat"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.setText(r1)
            goto L_0x0431
        L_0x0191:
            r33.g1()
            android.widget.TextView r0 = r13.f19447x
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTCLI_Play_Now"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            android.widget.TextView r0 = r13.f19430g
            java.lang.String r14 = "TXTMOB_Total_Balance"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            androidx.emoji.widget.EmojiTextView r0 = r13.f19433j
            com.pokerstars.mf.e1 r1 = r6.O
            java.lang.String r15 = r1.getCode()
            r20 = 60
            java.lang.String r14 = "TXTMOB_You_have_insufficient_N0_avail_ELL"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            android.widget.Button r0 = r13.f19426c
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = "TXTMOB_Convert_and_Play"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.setText(r1)
            java.lang.String r0 = "Convert and play"
            r6.Y = r0
            goto L_0x0431
        L_0x01e3:
            android.widget.TextView r0 = r13.f19447x
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTMOB_This_is_a_restricted_tableX"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            androidx.constraintlayout.widget.Group r0 = r13.f19443t
            r0.setVisibility(r10)
            goto L_0x0431
        L_0x0202:
            r33.g1()
            android.widget.Button r0 = r13.f19426c
            r0.setVisibility(r15)
            android.widget.TextView r0 = r13.f19447x
            if (r11 == 0) goto L_0x0211
            java.lang.String r1 = "TXTCLI_StarsCoin"
            goto L_0x0213
        L_0x0211:
            java.lang.String r1 = "TXTCLI_Insufficient_Funds"
        L_0x0213:
            r24 = r1
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 62
            r31 = 0
            java.lang.String r1 = com.pokerstars.mf.z2.r(r24, r25, r26, r27, r28, r29, r30, r31)
            r0.setText(r1)
            android.widget.Button r0 = r13.f19432i
            if (r12 != 0) goto L_0x0250
            if (r11 != 0) goto L_0x0250
            r0.setVisibility(r10)
            com.pokerstars.casinog.views.RefillChipsButtonView r1 = r13.D
            r1.setVisibility(r15)
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 62
            r31 = 0
            java.lang.String r24 = "TXTCLI_Deposit"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r24, r25, r26, r27, r28, r29, r30, r31)
            r0.setText(r1)
            goto L_0x0282
        L_0x0250:
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            boolean r1 = r1.s3()
            if (r1 == 0) goto L_0x027a
            r0.setVisibility(r10)
            com.pokerstars.casinog.views.RefillChipsButtonView r1 = r13.D
            r1.setVisibility(r15)
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 62
            r31 = 0
            java.lang.String r24 = "TXTCLI_Buy_Chips"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r24, r25, r26, r27, r28, r29, r30, r31)
            r0.setText(r1)
            goto L_0x0282
        L_0x027a:
            r0.setVisibility(r15)
            com.pokerstars.casinog.views.RefillChipsButtonView r1 = r13.D
            r1.setVisibility(r10)
        L_0x0282:
            if (r11 != 0) goto L_0x028f
            if (r12 == 0) goto L_0x0290
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.IAP
            boolean r1 = r1.on()
            if (r1 == 0) goto L_0x028f
            goto L_0x0290
        L_0x028f:
            r9 = 0
        L_0x0290:
            r0.setEnabled(r9)
            if (r11 == 0) goto L_0x02a9
            androidx.emoji.widget.EmojiTextView r0 = r13.f19433j
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = "TXTMOB_You_donXt_have_enough_StarsCoi_ELL"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.setText(r1)
            goto L_0x02db
        L_0x02a9:
            if (r12 == 0) goto L_0x02bf
            androidx.emoji.widget.EmojiTextView r0 = r13.f19433j
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = "TXTMOB_You_balance_is_running_lowX_Wo_ELL"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.setText(r1)
            goto L_0x02db
        L_0x02bf:
            androidx.emoji.widget.EmojiTextView r0 = r13.f19433j
            r1 = 0
            r2 = 2
            java.lang.CharSequence r1 = b1(r6, r10, r10, r2, r1)
            java.lang.String r8 = r1.toString()
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 60
            r14 = 0
            java.lang.String r7 = "TXTCLI_The_minimum_amount_of_chips_re_ELL_1"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.setText(r1)
        L_0x02db:
            android.view.View r0 = r33.getView()
            we.i2.s(r0)
            goto L_0x0431
        L_0x02e4:
            r2 = 2
            int r0 = r6.S
            r1 = 6
            if (r0 != r1) goto L_0x02ef
            android.widget.ImageView r0 = r13.f19428e
            r0.setVisibility(r15)
        L_0x02ef:
            boolean r0 = r33.f1()
            if (r0 == 0) goto L_0x02ff
            boolean r0 = r6.Q
            if (r0 == 0) goto L_0x02fc
            java.lang.String r0 = "TXTCLI_Buy_In"
            goto L_0x0301
        L_0x02fc:
            java.lang.String r0 = "TXTCLI_Play_Now"
            goto L_0x0301
        L_0x02ff:
            java.lang.String r0 = "TXTCLI_Waiting"
        L_0x0301:
            r14 = r0
            android.widget.TextView r0 = r13.f19447x
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r1 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.setText(r1)
            if (r7 == 0) goto L_0x03e1
            boolean r0 = r7.j()
            if (r0 == 0) goto L_0x0382
            boolean r0 = r7.g()
            if (r0 != 0) goto L_0x0382
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTCLI_You_donXt_have_the_ticket_for__ELL"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            java.util.List r1 = r8.P()
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r9
            if (r1 == 0) goto L_0x0373
            kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r1 = new java.lang.Object[r9]
            com.pokerstars.mf.z2 r2 = com.pokerstars.mf.z2.f31909a
            java.util.List r3 = r8.P()
            java.lang.Object r3 = r3.get(r10)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = r2.a(r3)
            r1[r10] = r2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            java.lang.String r2 = " %s"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
        L_0x0373:
            androidx.emoji.widget.EmojiTextView r1 = r13.f19433j
            r1.setText(r0)
            android.widget.Button r0 = r13.f19426c
            r0.setEnabled(r10)
            r33.g1()
            goto L_0x0431
        L_0x0382:
            java.util.List r0 = vf.q.E()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x038f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x03ae
            java.lang.Object r3 = r0.next()
            r4 = r3
            le.u0 r4 = (le.u0) r4
            java.util.List r5 = r8.P()
            java.lang.String r4 = r4.e()
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L_0x038f
            r1.add(r3)
            goto L_0x038f
        L_0x03ae:
            boolean r0 = r7.g()
            if (r0 == 0) goto L_0x03e1
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ r9
            if (r0 == 0) goto L_0x03e1
            java.lang.Object r0 = r1.get(r10)
            le.u0 r0 = (le.u0) r0
            java.lang.String r0 = r0.e()
            androidx.emoji.widget.EmojiTextView r1 = r13.f19433j
            com.pokerstars.mf.z2 r2 = com.pokerstars.mf.z2.f31909a
            java.lang.String r8 = r2.a(r0)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 60
            r14 = 0
            java.lang.String r7 = "TXTMOB_By_confirmingX_N0_will_be_dedu_ELL"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r1.setText(r0)
            r33.g1()
            goto L_0x0431
        L_0x03e1:
            int r0 = r6.T
            if (r0 != r2) goto L_0x03e9
            r33.g1()
            goto L_0x03ec
        L_0x03e9:
            r33.r1()
        L_0x03ec:
            if (r7 == 0) goto L_0x03f3
            boolean r0 = r7.c()
            goto L_0x03f4
        L_0x03f3:
            r0 = 0
        L_0x03f4:
            if (r0 == 0) goto L_0x041d
            r33.A1()
            java.lang.String r1 = "Confirm"
            r6.Y = r1
            android.widget.Button r1 = r13.f19426c
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 62
            r21 = 0
            java.lang.String r14 = "TXTCLI_Confirm"
            java.lang.String r3 = com.pokerstars.mf.z2.r(r14, r15, r16, r17, r18, r19, r20, r21)
            r1.setText(r3)
            int r1 = r6.T
            if (r1 == r2) goto L_0x0420
            r33.w1()
            goto L_0x0420
        L_0x041d:
            r33.s1()
        L_0x0420:
            android.widget.Button r1 = r13.f19426c
            if (r0 != 0) goto L_0x042e
            vf.r0 r0 = vf.r0.f40477a
            boolean r0 = r0.r2()
            if (r0 == 0) goto L_0x042d
            goto L_0x042e
        L_0x042d:
            r9 = 0
        L_0x042e:
            r1.setEnabled(r9)
        L_0x0431:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ce.x.C1():void");
    }

    private final CharSequence T0(long j10, int i10) {
        int i11;
        String str;
        PKRGameItemType m10;
        long j11 = j10;
        int i12 = i10;
        vf.f B = vf.q.B();
        if (B != null && (m10 = B.m()) != null && 0 == j11 && !vf.e0.B(m10)) {
            return z2.f31909a.d();
        }
        if (this.O.isReal()) {
            i11 = 0;
        } else {
            i11 = 3;
        }
        if (j11 <= 0 || i12 <= 0) {
            return f1.j(j10, this.O, this.P, i11, tf.q.f39874p0.c(), true);
        }
        long j12 = (long) i12;
        long min = Math.min(j11, j12);
        long max = Math.max(j11 - j12, 0);
        String obj = U0(this, min, 0, 2, (Object) null).toString();
        String j13 = f1.j(max, this.O, this.P, i11, tf.q.f39874p0.c(), true);
        if (max > 0) {
            str = " + " + j13;
        } else {
            str = "";
        }
        return z2.r("TXTINT_TN0", obj + str, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    static /* synthetic */ CharSequence U0(x xVar, long j10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return xVar.T0(j10, i10);
    }

    private final long V0() {
        SeekBar seekBar;
        SeekBar seekBar2;
        vf.m t10 = vf.q.t();
        long j10 = 0;
        if (t10 == null) {
            return 0;
        }
        long i10 = t10.i();
        ae.f fVar = this.f20804a0;
        boolean z10 = false;
        if (!(fVar == null || (seekBar2 = fVar.f19445v) == null || seekBar2.getVisibility() != 0)) {
            z10 = true;
        }
        if (z10) {
            long j11 = this.f20815p0;
            ae.f fVar2 = this.f20804a0;
            if (fVar2 != null) {
                seekBar = fVar2.f19445v;
            } else {
                seekBar = null;
            }
            j10 = ((j11 * ((long) seekBar.getProgress())) / ((long) Integer.MAX_VALUE)) * ((long) x1());
        }
        return i10 + j10;
    }

    /* access modifiers changed from: private */
    public final void W0() {
        PKRGameItemType pKRGameItemType;
        vf.f B = vf.q.B();
        if (B != null) {
            pKRGameItemType = B.m();
        } else {
            pKRGameItemType = null;
        }
        if (pKRGameItemType != PKRGameItemType.PKRIT_SitAndGo) {
            vf.q.f40310c.l();
        }
    }

    private final void X0() {
        this.f20808i0 = new c(this);
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        PKRTableBuyInType pKRTableBuyInType;
        GameItem gameItem;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(z2.r("TXTCLI_You_are_blocked_from_joining_c_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        arrayList.add(z2.r("TXTCLI_You_are_not_able_to_join_this__ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        arrayList.add(z2.r("TXTMOB_Play_again_inX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(new MessageBoxFragment.AlertScreenButton(z2.f31909a.k(), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null));
        BuyInProvider u10 = vf.q.f40310c.u();
        if (u10 == null || (gameItem = u10.getGameItem()) == null || (pKRTableBuyInType = gameItem.getBuyInType()) == null) {
            pKRTableBuyInType = PKRTableBuyInType.PKRTBT_Unknown;
        }
        g3.z(j7.g1(new j7(), arrayList, arrayList2, (String) null, 1, (Runnable) null, (List) null, 0, pKRTableBuyInType, (String) null, (String) null, ViewUtils.EDGE_TO_EDGE_FLAGS, (Object) null), getParentFragment(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    private final long Z0() {
        long realMoneyBalance;
        vf.m t10 = vf.q.t();
        vf.f B = vf.q.B();
        if (t10 == null || B == null) {
            return 0;
        }
        long a10 = t10.a();
        if (a10 > 0) {
            return a10;
        }
        BalanceInfoEx o10 = com.pokerstars.mf.z.f31853c.o();
        if (t10.n()) {
            realMoneyBalance = o10.getFppBalance() / ((long) 100);
        } else if (B.X()) {
            realMoneyBalance = o10.getPlayMoneyBalance();
        } else {
            realMoneyBalance = o10.getRealMoneyBalance();
        }
        return realMoneyBalance;
    }

    private final CharSequence a1(boolean z10, boolean z11) {
        boolean z12;
        long j10;
        vf.m t10 = vf.q.t();
        vf.f B = vf.q.B();
        if (t10 == null || B == null) {
            return "---";
        }
        int i10 = 0;
        if (B.l() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            j10 = B.l();
        } else {
            j10 = V0();
        }
        if (t10.n()) {
            return f1.f31151a.o(j10, (Set<? extends CharacterStyle>) null, z10);
        }
        if (z11) {
            i10 = t10.m();
        }
        return T0(j10, i10);
    }

    static /* synthetic */ CharSequence b1(x xVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return xVar.a1(z10, z11);
    }

    private final CharSequence c1() {
        long e12 = e1();
        long Z0 = Z0();
        if (0 >= e12) {
            e12 = Z0;
        }
        long h10 = m.h(e12, Z0);
        if (vf.q.t() == null) {
            return "---";
        }
        long x12 = (long) x1();
        return U0(this, (h10 / x12) * x12, 0, 2, (Object) null);
    }

    private final CharSequence d1() {
        vf.m t10 = vf.q.t();
        if (t10 == null) {
            return "---";
        }
        return U0(this, t10.i(), 0, 2, (Object) null);
    }

    private final long e1() {
        vf.m t10 = vf.q.t();
        if (t10 != null) {
            return m.e(t10.i(), t10.h());
        }
        return 0;
    }

    private final boolean f1() {
        PKRTableBuyInType pKRTableBuyInType;
        boolean z10;
        boolean z11;
        vf.m t10 = vf.q.t();
        vf.f B = vf.q.B();
        if (B != null) {
            pKRTableBuyInType = B.e();
        } else {
            pKRTableBuyInType = null;
        }
        if (pKRTableBuyInType == PKRTableBuyInType.PKRTBT_SeatFinder) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return true;
        }
        if (t10 == null || !t10.c()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return true;
        }
        return false;
    }

    private final void g1() {
        ae.f fVar = this.f20804a0;
        if (fVar != null) {
            fVar.f19445v.setVisibility(8);
            fVar.f19439p.setVisibility(8);
            fVar.f19438o.setVisibility(8);
            fVar.f19437n.setVisibility(8);
            fVar.f19436m.setVisibility(8);
        }
    }

    @NotNull
    public static final x h1(boolean z10, String str) {
        return f20801r0.a(z10, str);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001c, code lost:
        if (r1 == false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i1(long r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            r3 = 0
            java.lang.CharSequence r2 = b1(r4, r0, r1, r2, r3)
            r4.L = r2
            boolean r2 = r4.f1()
            if (r2 == 0) goto L_0x001e
            java.lang.Long r2 = r4.X
            if (r2 == 0) goto L_0x001c
            long r2 = r2.longValue()
            int r3 = (int) r2
            if (r3 != 0) goto L_0x001c
            r1 = 1
        L_0x001c:
            if (r1 != 0) goto L_0x002b
        L_0x001e:
            java.lang.Long r1 = r4.X
            if (r1 != 0) goto L_0x0023
            goto L_0x0060
        L_0x0023:
            long r1 = r1.longValue()
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0060
        L_0x002b:
            r4.K = r0
            vf.f r5 = vf.q.B()
            if (r5 == 0) goto L_0x0046
            sd.c r6 = sd.c.f28159a
            java.lang.String r1 = r4.Y
            java.math.BigInteger r2 = r5.G()
            int r2 = r2.intValue()
            kotlin.Pair r2 = r6.e(r2)
            r6.s(r1, r2)
        L_0x0046:
            r4.K = r0
            r4.B1()
            r4.C1()
            ae.f r6 = r4.f20804a0
            if (r6 == 0) goto L_0x0060
            android.widget.TextView r6 = r6.f19447x
            if (r6 == 0) goto L_0x0060
            ce.w r0 = new ce.w
            r0.<init>(r4, r5)
            r1 = 1000(0x3e8, double:4.94E-321)
            r6.postDelayed(r0, r1)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ce.x.i1(long):void");
    }

    /* access modifiers changed from: private */
    public static final void j1(x xVar, vf.f fVar) {
        PKRGameType pKRGameType;
        int i10;
        xVar.K = false;
        if (fVar != null) {
            pKRGameType = fVar.n();
        } else {
            pKRGameType = null;
        }
        if (pKRGameType == null) {
            i10 = -1;
        } else {
            i10 = b.f20820b[pKRGameType.ordinal()];
        }
        if (i10 == 1 || i10 == 2) {
            if (xVar.isResumed()) {
                xVar.B1();
                xVar.C1();
            }
        } else if (!xVar.f20813n0) {
            xVar.dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(x xVar) {
        g3.z(new WebRamFragment().initAutomaticWithdrawLimit(), xVar.getParentFragment(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void m1() {
        hf.i.j().g((Fragment) null, hf.u0.J("sn.accumulated-buyin-limit", y6.b.DIALOG));
    }

    /* access modifiers changed from: private */
    public final void n0(String str) {
        this.f20813n0 = true;
        g3.f(this, Navigator.AnimationType.SYMMETRIC, new e0(str));
    }

    /* access modifiers changed from: private */
    public final void n1() {
        boolean z10;
        String str;
        boolean z11;
        vf.f B = vf.q.B();
        vf.m t10 = vf.q.t();
        if (!(t10 == null || B == null)) {
            B1();
            y1(B);
            C1();
            ae.f fVar = this.f20804a0;
            if (fVar != null) {
                fVar.f19442s.setVisibility(8);
                fVar.f19435l.post(new v(this));
            }
            if (!this.f20810k0) {
                String l10 = t10.l();
                if (l10 == null || l10.length() <= 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    str = t10.l();
                } else {
                    str = B.L();
                }
                if (str == null || str.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    this.f20810k0 = true;
                    i2.x(str, (String) null, (View.OnClickListener) null, 6, (Object) null);
                } else if (!this.f20811l0) {
                    this.f20811l0 = true;
                    if (B.f() > 0) {
                        String r10 = z2.r("TXTCLI_In_a_cap_game_no_player_can_be_ELL", f1.j(B.f(), com.pokerstars.mf.e1.Companion.a(B.h()), 2, 0, tf.q.f39874p0.c(), true), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                        kotlin.jvm.internal.s0 s0Var = kotlin.jvm.internal.s0.f39155a;
                        i2.x(String.format("%s\n%s", Arrays.copyOf(new Object[]{z2.r("TXTCLI_This_is_a_Cap_gameX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), r10}, 2)), (String) null, (View.OnClickListener) null, 6, (Object) null);
                    }
                }
            }
        }
        if (this.f20812m0) {
            this.f20812m0 = false;
            this.X = vf.q.f40310c.j(V0(), "");
        }
        a3 a3Var = a3.f30956a;
        a3 a3Var2 = a3Var;
        com.pokerstars.mf.f fVar2 = com.pokerstars.mf.f.POKER;
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new w(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0286x(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new y(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new z(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a0(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b0(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c0(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d0(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new j(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new k(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new l(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new m(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new n(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new q(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new s(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new t(B), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new u(t10), 6, (Object) null);
        a3.J(a3Var2, this, fVar2, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new v(t10), 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void o1(x xVar) {
        xVar.z1();
    }

    /* access modifiers changed from: private */
    public final void p1() {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void q1(x xVar, DialogInterface dialogInterface) {
        xVar.z1();
    }

    private final void r1() {
        int i10;
        vf.m t10 = vf.q.t();
        if (t10 != null) {
            long x12 = (long) x1();
            long i11 = t10.i() / x12;
            long e10 = m.e(m.h(Z0(), e1()) / x12, i11);
            long h10 = m.h(e10, m.e(t10.f() / x12, i11));
            this.f20815p0 = e10 - i11;
            ae.f fVar = this.f20804a0;
            if (fVar != null) {
                fVar.f19445v.setMax(Integer.MAX_VALUE);
                SeekBar seekBar = fVar.f19445v;
                Integer num = this.f20816q0;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = (int) m.f(2.147483647E9d, Math.ceil(((double) (((long) Integer.MAX_VALUE) * (h10 - i11))) / ((double) this.f20815p0)));
                }
                seekBar.setProgress(i10);
                fVar.f19439p.setText(d1());
                fVar.f19437n.setText(c1());
            }
        }
    }

    private final void s1() {
        String str;
        g1();
        if (this.Q) {
            str = "TXTCLI_Buy_In";
        } else if (f1()) {
            str = "TXTCLI_Play_Now";
        } else {
            str = "TXTCLI_Waiting";
        }
        String str2 = str;
        ae.f fVar = this.f20804a0;
        if (fVar != null) {
            fVar.f19447x.setText(z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (f1() || this.Q) {
                fVar.f19430g.setText(z2.r("TXTCLI_Current_Balance", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                fVar.A.setText(b1(this, true, false, 2, (Object) null));
                fVar.f19426c.setText(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                this.Y = "Confirm";
            } else {
                fVar.f19430g.setText(z2.r("TXTMOB_Starts_when_N0_players_registe_ELL_1", "2", (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                fVar.f19431h.setText("");
                fVar.f19426c.setText(z2.r("TXTCLI_Unregister", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                this.Y = "Unregister";
            }
            fVar.f19433j.setText(z2.r("TXTMOB_You_are_already_bought_inX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }

    private final void t1(String str, String str2, Runnable runnable) {
        this.f20813n0 = true;
        g3.f(this, Navigator.AnimationType.SYMMETRIC, new h0(str2, runnable, str, this));
    }

    private final void u1(vf.f fVar) {
        ae.f fVar2 = this.f20804a0;
        if (fVar2 != null) {
            WebWidgetView webWidgetView = new WebWidgetView(getContext(), fVar.k());
            this.Z = webWidgetView;
            fVar2.f19440q.addView(webWidgetView);
            WebWidgetView webWidgetView2 = this.Z;
            if (webWidgetView2 != null) {
                webWidgetView2.startSession();
            }
            fVar2.f19440q.setVisibility(0);
            i0 i0Var = new i0(this);
            this.f20809j0 = i0Var;
            i2.o(this.Z, i0Var);
        }
    }

    private final void v1() {
        this.f20813n0 = true;
        g3.f(this, Navigator.AnimationType.SYMMETRIC, new j0());
    }

    private final void w1() {
        ae.f fVar = this.f20804a0;
        if (fVar != null) {
            fVar.f19445v.setVisibility(0);
            fVar.f19439p.setVisibility(0);
            fVar.f19438o.setVisibility(0);
            fVar.f19437n.setVisibility(0);
            fVar.f19436m.setVisibility(0);
        }
    }

    private final int x1() {
        int i10;
        vf.m t10 = vf.q.t();
        if (t10 != null) {
            i10 = t10.e();
        } else {
            i10 = 1;
        }
        return m.d(1, i10);
    }

    private final void y1(vf.f fVar) {
        boolean z10;
        if (fVar.l() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean X2 = fVar.X();
        if (z10) {
            this.O = com.pokerstars.mf.e1.FPP;
            this.P = 0;
        } else if (X2) {
            this.O = com.pokerstars.mf.e1.PLAY;
            this.P = 2;
        } else if (!r.E(fVar.h())) {
            this.O = com.pokerstars.mf.e1.Companion.a(fVar.h());
        } else {
            this.O = com.pokerstars.mf.e1.Companion.a(com.pokerstars.mf.z.f31853c.o().getDefaultCurrency());
        }
    }

    /* access modifiers changed from: private */
    public final void z1() {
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

    public void c0() {
        View view = getView();
        if (view != null) {
            com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("buyin-dialog-style")));
        }
        vf.f B = vf.q.B();
        if (B != null) {
            sd.c cVar = sd.c.f28159a;
            cVar.D("buyin", cVar.e(B.G().intValue()));
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    public /* synthetic */ String getTitleText() {
        return com.pokerstars.mpbba.api.e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    public final void k1(Error error) {
        boolean z10;
        boolean z11;
        if (this.f20813n0) {
            return;
        }
        if (ag.c.f29162a.a(this, error)) {
            this.f20813n0 = true;
        } else if (error != null) {
            a3.J(a3.f30956a, error, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(error), 6, (Object) null);
            short errCode = error.getErrCode();
            boolean z12 = false;
            if (errCode != PKRBuyInRegErrorCode.PKRBIREC_EsRGLimitsNotSetShowPrompt.swigValue()) {
                if (errCode == PKRBuyInRegErrorCode.PKRBIREC_InsufficientFunds.swigValue() || errCode == PKRBuyInRegErrorCode.PKRBIREC_InsufficientPlaymoney.swigValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && errCode != PKRBuyInRegErrorCode.PKRBIREC_InsufficientStarcoins.swigValue()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11 || errCode == PKRBuyInRegErrorCode.PKRBIREC_InsufficientTickets.swigValue()) {
                    z12 = true;
                }
                if (z12) {
                    this.T = 3;
                    n1();
                } else if (errCode == PKRBuyInRegErrorCode.PKRBIREC_FundsConversion.swigValue()) {
                    this.T = 5;
                    n1();
                } else if (errCode == PKRBuyInRegErrorCode.PKRBIREC_RMOKRequired.swigValue()) {
                    v1();
                } else if (errCode == PKRBuyInRegErrorCode.PKRBIREC_RGWithdrawalLimitNotSet.swigValue()) {
                    t1(z2.r("TXTCLI_You_need_to_setup_your_automat_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTCLI_Set_Automatic_Withdrawal_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new t(this));
                } else if (errCode == PKRBuyInRegErrorCode.PKRBIREC_RGBuyInLimitNotSet.swigValue()) {
                    t1(z2.r("TXTCLI_You_need_to_setup_your_7_day_a_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTCLI_Set_Buy_In_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new u());
                } else if (errCode == PKRBuyInRegErrorCode.PKRBIREC_PoolBlocked.swigValue()) {
                    g3.f(this, Navigator.AnimationType.SYMMETRIC, new h(this));
                } else {
                    error.getErrStr();
                    this.f20813n0 = true;
                    g3.f(this, Navigator.AnimationType.SYMMETRIC, new i(error));
                }
            } else if (!this.f20814o0) {
                hf.u0.A0(this);
                this.f20814o0 = true;
            } else if (!this.f20805f0) {
                g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            } else {
                this.f20805f0 = false;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L_0x000c
            int r1 = r8.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x000d
        L_0x000c:
            r1 = r0
        L_0x000d:
            int r2 = ld.m1.buyInCancel
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L_0x0014
            goto L_0x001c
        L_0x0014:
            int r5 = r1.intValue()
            if (r5 != r2) goto L_0x001c
        L_0x001a:
            r5 = 1
            goto L_0x0029
        L_0x001c:
            int r5 = ld.m1.buyInOk
            if (r1 != 0) goto L_0x0021
            goto L_0x0028
        L_0x0021:
            int r6 = r1.intValue()
            if (r6 != r5) goto L_0x0028
            goto L_0x001a
        L_0x0028:
            r5 = 0
        L_0x0029:
            if (r5 == 0) goto L_0x0045
            int r8 = r8.getId()
            if (r8 != r2) goto L_0x0039
            sd.c r8 = sd.c.f28159a
            java.lang.String r0 = "cancel"
            r8.q(r0)
            goto L_0x0040
        L_0x0039:
            sd.c r8 = sd.c.f28159a
            java.lang.String r0 = r7.Y
            r8.q(r0)
        L_0x0040:
            r7.dismissAllowingStateLoss()
            goto L_0x00b5
        L_0x0045:
            int r8 = ld.m1.buyInDeposit
            if (r1 != 0) goto L_0x004a
            goto L_0x0062
        L_0x004a:
            int r2 = r1.intValue()
            if (r2 != r8) goto L_0x0062
            com.pokerstars.mpbba.api.Navigator$AnimationType r8 = com.pokerstars.mpbba.api.Navigator.AnimationType.SYMMETRIC
            ce.x$e r0 = new ce.x$e
            r0.<init>(r7)
            com.pokerstars.mf.g3.f(r7, r8, r0)
            sd.c r8 = sd.c.f28159a
            java.lang.String r0 = r7.Y
            r8.q(r0)
            goto L_0x00b5
        L_0x0062:
            int r8 = ld.m1.buyInButton
            if (r1 != 0) goto L_0x0067
            goto L_0x00b5
        L_0x0067:
            int r1 = r1.intValue()
            if (r1 != r8) goto L_0x00b5
            vf.r0 r8 = vf.r0.f40477a
            boolean r1 = r8.r2()
            if (r1 == 0) goto L_0x0081
            r8.x3()
            r7.T = r4
            r7.r1()
            r7.w1()
            goto L_0x00b5
        L_0x0081:
            int r8 = r7.T
            r1 = 5
            if (r8 != r1) goto L_0x009b
            kotlin.jvm.internal.l0 r8 = new kotlin.jvm.internal.l0
            r8.<init>()
            ce.x$f r1 = new ce.x$f
            r1.<init>(r8, r7)
            boolean r1 = com.pokerstars.mppoker.Settings.isConvertWinnings()
            long r1 = com.pokerstars.mppoker.Settings.setMultiCurrencyConvertOptions(r4, r1)
            r8.f39148a = r1
            goto L_0x00a9
        L_0x009b:
            vf.q r8 = vf.q.f40310c
            long r1 = r7.V0()
            java.lang.String r4 = ""
            java.lang.Long r8 = r8.j(r1, r4)
            r7.X = r8
        L_0x00a9:
            ae.f r8 = r7.f20804a0
            if (r8 == 0) goto L_0x00af
            android.widget.Button r0 = r8.f19426c
        L_0x00af:
            if (r0 != 0) goto L_0x00b2
            goto L_0x00b5
        L_0x00b2:
            r0.setEnabled(r3)
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ce.x.onClick(android.view.View):void");
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean(f20802s0);
        } else {
            z10 = false;
        }
        this.Q = z10;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ae.f c10 = ae.f.c(layoutInflater, viewGroup, false);
        this.f20804a0 = c10;
        return c10.b();
    }

    public void onDestroy() {
        this.f20806g0.b();
        super.onDestroy();
    }

    public void onDestroyView() {
        MfPokerDelegate mfPokerDelegate = this.f20808i0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        MfCashierServiceDelegate mfCashierServiceDelegate = this.f20807h0;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
        }
        this.f20807h0 = null;
        y7.e().n(this);
        i2.p(this.Z, this.f20809j0);
        this.f20809j0 = null;
        this.f20804a0 = null;
        this.Z = null;
        super.onDestroyView();
    }

    public void onResume() {
        if (!this.R) {
            this.R = true;
        } else {
            BuyInProvider u10 = vf.q.f40310c.u();
            if (u10 != null) {
                u10.restartBuyin();
            }
        }
        super.onResume();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        bundle.putBoolean("isAfterRestoreState", true);
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        androidx.fragment.app.s activity = getActivity();
        if (activity != null) {
            we.g0.M(activity, view, j1.lobby_tab_background, we.g0.d());
        }
        ae.f fVar = this.f20804a0;
        if (fVar != null) {
            fVar.f19434k.setVisibility(4);
            fVar.f19443t.setVisibility(8);
            fVar.f19445v.setOnSeekBarChangeListener(new f0(this));
            fVar.f19426c.setOnClickListener(this);
            fVar.f19427d.setOnClickListener(this);
            fVar.f19432i.setOnClickListener(this);
            fVar.f19441r.setOnClickListener(this);
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOnShowListener(new s(this));
            }
            c0();
            if (vf.q.f40310c.L()) {
                n1();
            } else {
                TextView textView = fVar.f19447x;
                Bundle arguments = getArguments();
                if (arguments == null || (str = arguments.getString(f20803t0)) == null) {
                    str = z2.r("TXTCLI_Waiting", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                textView.setText(str);
            }
        }
        X0();
        this.f20807h0 = new g0(this);
        y7.e().d(this);
    }

    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        boolean z10 = false;
        if (bundle != null) {
            z10 = bundle.getBoolean("isAfterRestoreState", false);
        }
        this.f20805f0 = z10;
    }

    public void y0() {
        W0();
        super.y0();
    }
}
