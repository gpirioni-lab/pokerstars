package ce;

import ae.n4;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.CurrencyBalance;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mppoker.VectorCurrencyBalance;
import hf.u0;
import java.math.BigInteger;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l0;
import ld.f0;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import vf.r0;
import we.a2;
import we.g0;
import we.i2;
import we.p1;

public final class z0 extends c implements NavigationBarDelegate, s9 {
    @NotNull
    public static final a R = new a((DefaultConstructorMarker) null);
    private String K;
    @NotNull
    private b L = b.STATE_UNASSIGNED;
    private n4 O;
    private d8 P;
    private t6 Q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z0 a() {
            z0 z0Var = new z0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            z0Var.setArguments(bundle);
            return z0Var;
        }
    }

    public enum b {
        STATE_BUY_IN,
        STATE_DEPOSIT,
        STATE_RESTRICTED,
        STATE_GENDER_RESTRICTED,
        STATE_CURRENCY_CONVERSION,
        STATE_LIVE,
        STATE_PROGRESS,
        STATE_REGISTERED,
        STATE_UNASSIGNED,
        STATE_LOADING
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f20880a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f20881b;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(2:19|20)|21|23|24|25|27) */
        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|23|24|25|27) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                ce.z0$b[] r0 = ce.z0.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                ce.z0$b r2 = ce.z0.b.STATE_LIVE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ce.z0$b r2 = ce.z0.b.STATE_BUY_IN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r3 = 2
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ce.z0$b r2 = ce.z0.b.STATE_DEPOSIT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r3 = 3
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ce.z0$b r2 = ce.z0.b.STATE_CURRENCY_CONVERSION     // Catch:{ NoSuchFieldError -> 0x002b }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r3 = 4
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                ce.z0$b r2 = ce.z0.b.STATE_GENDER_RESTRICTED     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r3 = 5
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                ce.z0$b r2 = ce.z0.b.STATE_PROGRESS     // Catch:{ NoSuchFieldError -> 0x003d }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r3 = 6
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                ce.z0$b r2 = ce.z0.b.STATE_RESTRICTED     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r3 = 7
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                ce.z0$b r2 = ce.z0.b.STATE_REGISTERED     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r3 = 8
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                ce.z0$b r2 = ce.z0.b.STATE_UNASSIGNED     // Catch:{ NoSuchFieldError -> 0x005a }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r3 = 9
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                ce.z0$b r2 = ce.z0.b.STATE_LOADING     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r3 = 10
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                f20880a = r0
                com.pokerstars.mf.e1[] r0 = com.pokerstars.mf.e1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mf.e1 r2 = com.pokerstars.mf.e1.FPP     // Catch:{ NoSuchFieldError -> 0x0075 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0075 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0075 }
            L_0x0075:
                f20881b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ce.z0.c.<clinit>():void");
        }
    }

    public static final class d implements Navigator.OnCompletedListener {
        d() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            r0 r0Var = r0.f40477a;
            if (r0Var.O().isReal()) {
                JsonObject I = u0.I("sn.deposit");
                I.addProperty("isFromTabletBuyInDeposit", Boolean.valueOf(g0.F()));
                hf.i.j().g(g3.m(), I);
            } else if (r0Var.O() != e1.FPP && k1.IAP.on()) {
                hf.i.j().g((Fragment) null, u0.I("sn.freemium"));
            }
        }
    }

    public static final class e extends Settings.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l0 f20882a;

        e(l0 l0Var) {
            this.f20882a = l0Var;
        }

        public void onSetMultiCurrencyConvertOptions(long j10) {
            if (this.f20882a.f39148a == j10) {
                r0.m3(r0.f40477a, (String) null, 1, (Object) null);
            }
        }
    }

    public static final class f implements Navigator.OnCompletedListener {
        f() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            hf.i.j().g((Fragment) null, u0.I("sn.deposit"));
        }
    }

    public static final class g extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ z0 f20883b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, z0 z0Var) {
            super(str);
            this.f20883b = z0Var;
        }

        public void b(@NotNull Error error) {
            we.z0.j(error);
            this.f20883b.dismissAllowingStateLoss();
        }

        public void c(long j10) {
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0.I0(z0Var, (Error) null, 1, (Object) null));
        }

        public void d() {
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0.I0(z0Var, (Error) null, 1, (Object) null));
        }

        public void e() {
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0.I0(z0Var, (Error) null, 1, (Object) null));
        }

        public void g(long j10) {
            a2.f28618a.d();
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0.I0(z0Var, (Error) null, 1, (Object) null));
        }

        public void h(@NotNull Error error) {
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0Var.H0(error));
        }

        public void k() {
            z0 z0Var = this.f20883b;
            z0Var.Q0(z0.I0(z0Var, (Error) null, 1, (Object) null));
        }
    }

    public static final class h extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z0 f20884a;

        h(z0 z0Var) {
            this.f20884a = z0Var;
        }

        public void J() {
            this.f20884a.dismissAllowingStateLoss();
        }
    }

    static final class i extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20885l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(r0 r0Var) {
            super(0);
            this.f20885l = r0Var;
        }

        @NotNull
        public final String invoke() {
            int Y1 = this.f20885l.Y1();
            return "PKR - .spendLimit                 " + Y1;
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20886l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(r0 r0Var) {
            super(0);
            this.f20886l = r0Var;
        }

        @NotNull
        public final String invoke() {
            BigInteger m22 = this.f20886l.m2();
            return "PKR - tournamentId                " + m22;
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20887l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(r0 r0Var) {
            super(0);
            this.f20887l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20887l.W2()));
            return "PKR - .isRestricted               " + p10;
        }
    }

    static final class l extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20888l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(r0 r0Var) {
            super(0);
            this.f20888l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20888l.R2()));
            return "PKR - .isPwdProtected             " + p10;
        }
    }

    static final class m extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20889l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(r0 r0Var) {
            super(0);
            this.f20889l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20889l.S()));
            return "PKR - .canRegister                " + p10;
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20890l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(r0 r0Var) {
            super(0);
            this.f20890l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20890l.r2()));
            return "PKR - .userCanUnregister          " + p10;
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20891l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(r0 r0Var) {
            super(0);
            this.f20891l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20891l.f3()));
            return "PKR - .isUserRegistered           " + p10;
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20892l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(r0 r0Var) {
            super(0);
            this.f20892l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20892l.p2()));
            return "PKR - .userCanSitAtTable          " + p10;
        }
    }

    static final class q extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20893l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(r0 r0Var) {
            super(0);
            this.f20893l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String K = this.f20893l.K();
            return "PKR - .buyIn                      " + K;
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f20894l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(b bVar) {
            super(0);
            this.f20894l = bVar;
        }

        @NotNull
        public final String invoke() {
            b bVar = this.f20894l;
            return "PKR - .state                      " + bVar;
        }
    }

    static final class s extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20895l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(r0 r0Var) {
            super(0);
            this.f20895l = r0Var;
        }

        @NotNull
        public final String invoke() {
            Long y10 = this.f20895l.y();
            return "PKR - .availChips                 " + y10;
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20896l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(r0 r0Var) {
            super(0);
            this.f20896l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20896l.w0()));
            return "PKR - .hasEnoughFundsInOther      " + p10;
        }
    }

    static final class u extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20897l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(r0 r0Var) {
            super(0);
            this.f20897l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20897l.z0()));
            return "PKR - .hasTicket                  " + p10;
        }
    }

    static final class v extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20898l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(r0 r0Var) {
            super(0);
            this.f20898l = r0Var;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f20898l.M0()));
            return "PKR - .limitImposed               " + p10;
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f20899l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(r0 r0Var) {
            super(0);
            this.f20899l = r0Var;
        }

        @NotNull
        public final String invoke() {
            int X1 = this.f20899l.X1();
            return "PKR - .spendAmount                " + X1;
        }
    }

    /* access modifiers changed from: private */
    public final b H0(Error error) {
        boolean z10;
        if (!ag.c.f29162a.a(this, error) && error != null) {
            if (error.getCode() == PKRBuyInRegErrorCode.PKRBIREC_InsufficientFunds.swigValue()) {
                return b.STATE_DEPOSIT;
            }
            we.z0.i(error.getMessage(), f0.A0().getAppName(), (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 124, (Object) null);
            dismissAllowingStateLoss();
        }
        r0 r0Var = r0.f40477a;
        if (!r0Var.I2()) {
            return b.STATE_PROGRESS;
        }
        if (r0Var.f3()) {
            return b.STATE_REGISTERED;
        }
        if (r0Var.W2()) {
            return b.STATE_GENDER_RESTRICTED;
        }
        if (r0Var.R2()) {
            return b.STATE_RESTRICTED;
        }
        Long y10 = r0Var.y();
        if (y10 != null) {
            long longValue = y10.longValue();
            if (!r0Var.Z0() || !r0Var.z0()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (longValue < r0Var.L() && !z10) {
                if (r0Var.O().isReal() && r0Var.v0()) {
                    return b.STATE_BUY_IN;
                }
                if (!r0Var.O().isReal() || !r0Var.w0()) {
                    return b.STATE_DEPOSIT;
                }
                return b.STATE_CURRENCY_CONVERSION;
            }
        } else if (!r0Var.z()) {
            return b.STATE_LOADING;
        } else {
            b bVar = b.STATE_BUY_IN;
        }
        return b.STATE_BUY_IN;
    }

    static /* synthetic */ b I0(z0 z0Var, Error error, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            error = null;
        }
        return z0Var.H0(error);
    }

    private final String J0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    @NotNull
    public static final z0 K0() {
        return R.a();
    }

    /* access modifiers changed from: private */
    public static final void L0(z0 z0Var, View view) {
        z0Var.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void M0(z0 z0Var, View view) {
        int i10 = c.f20880a[z0Var.L.ordinal()];
        if (i10 == 1 || i10 == 2) {
            r0.m3(r0.f40477a, (String) null, 1, (Object) null);
            z0Var.Q0(b.STATE_PROGRESS);
        } else if (i10 == 3) {
            g3.f(z0Var, Navigator.AnimationType.SYMMETRIC, new d());
        } else if (i10 == 4) {
            l0 l0Var = new l0();
            new e(l0Var);
            l0Var.f39148a = Settings.setMultiCurrencyConvertOptions(true, Settings.isConvertWinnings());
            z0Var.Q0(b.STATE_PROGRESS);
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(z0 z0Var, n4 n4Var, View view) {
        int i10 = c.f20880a[z0Var.L.ordinal()];
        if (i10 == 4) {
            g3.f(z0Var, Navigator.AnimationType.SYMMETRIC, new f());
        } else if (i10 == 7) {
            r0.f40477a.l3(n4Var.f19931o.getText().toString());
            z0Var.Q0(b.STATE_PROGRESS);
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(DialogInterface dialogInterface) {
        ViewParent viewParent;
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (frameLayout != null) {
            viewParent = frameLayout.getParent();
        } else {
            viewParent = null;
        }
        BottomSheetBehavior.from(frameLayout).setPeekHeight(frameLayout.getHeight());
        ((View) viewParent).getParent().requestLayout();
    }

    private final void P0() {
        String J0 = J0();
        if (J0 != null) {
            this.P = new g(J0, this);
        }
        this.Q = new h(this);
    }

    /* access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void Q0(b bVar) {
        long j10;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        String str;
        String str2;
        VectorCurrencyBalance<CurrencyBalance> C;
        b bVar2 = bVar;
        n4 n4Var = this.O;
        if (n4Var != null) {
            b bVar3 = b.STATE_LOADING;
            b bVar4 = this.L;
            boolean z10 = bVar3 == bVar4 && bVar3 != bVar2;
            if (bVar4 != bVar2 || bVar3 == bVar2) {
                r0 r0Var = r0.f40477a;
                JsonElement h10 = y7.e().h("@tournament-buyin-balance-style");
                com.pokerstars.casinog.views.d dVar = com.pokerstars.casinog.views.d.f30691a;
                Set<CharacterStyle> b02 = dVar.b0(w1.u(h10, "integers"));
                Set<CharacterStyle> b03 = dVar.b0(w1.u(h10, "decimals"));
                Long y10 = r0Var.y();
                if (y10 != null) {
                    j10 = y10.longValue();
                    Unit unit = Unit.f39065a;
                } else {
                    j10 = 0;
                }
                if (0 == j10 && (C = r0Var.C()) != null) {
                    for (CurrencyBalance currencyBalance : C) {
                        if (Intrinsics.a(currencyBalance.getCurrency(), r0Var.O().getCode())) {
                            j10 = currencyBalance.getChips();
                        }
                    }
                    Unit unit2 = Unit.f39065a;
                }
                long j11 = j10;
                if (r0Var.c0() > 0) {
                    charSequence = f1.p(f1.f31151a, j11, b02, false, 4, (Object) null);
                } else {
                    charSequence = f1.f31151a.i(j11, r0Var.O(), 2, 0, b02, b03, tf.q.f39874p0.c(), true);
                }
                Integer c22 = r0Var.c2();
                CharSequence charSequence4 = null;
                if (c22 != null) {
                    int intValue = c22.intValue();
                    if (intValue > 0) {
                        charSequence2 = null;
                        charSequence4 = f1.k(f1.f31151a, (long) intValue, r0Var.O(), 2, 0, b02, b03, tf.q.f39874p0.c(), false, 128, (Object) null);
                    } else {
                        charSequence2 = null;
                    }
                    Unit unit3 = Unit.f39065a;
                } else {
                    charSequence2 = null;
                }
                String str3 = "@tournament-buyin-dialog-style";
                int i10 = 8;
                switch (c.f20880a[bVar.ordinal()]) {
                    case 1:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Live_Events", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19926j.setVisibility(8);
                        n4Var.f19931o.setVisibility(8);
                        n4Var.f19927k.setVisibility(8);
                        n4Var.f19928l.setVisibility(0);
                        n4Var.f19936t.setVisibility(8);
                        n4Var.f19930n.setVisibility(0);
                        n4Var.f19919c.setVisibility(0);
                        n4Var.f19928l.setText(z2.r("TXTMOB_You_are_registering_for_a_live_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19930n.setText(z2.r("TXTCLI_Terms_X_Conditions_applyX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19919c.setText(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        str3 = "@tournament-buyin-dialog-live-style";
                        break;
                    case 2:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Play_Now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19931o.setVisibility(8);
                        n4Var.f19928l.setVisibility(0);
                        n4Var.f19936t.setVisibility(0);
                        n4Var.f19930n.setVisibility(8);
                        n4Var.f19919c.setVisibility(8);
                        T0(charSequence, charSequence4);
                        if (r0Var.B2() && !r0Var.Z0()) {
                            charSequence3 = z2.r("TXTMOB_By_confirmingX_you_will_be_reg_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                        } else if (!r0Var.Z0() || !r0Var.z0()) {
                            charSequence3 = r.L(z2.r("TXTMOB_By_confirmingX_N0_will_be_dedu_ELL", "{0}", (String) null, (String) null, (String) null, (String) null, 60, (Object) null), "{0}", r0Var.R(), false, 4, (Object) null);
                        } else {
                            charSequence3 = z2.r("TXTMOB_By_confirmingX_N0_will_be_dedu_ELL", z2.f31909a.a(r0Var.X()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                        }
                        if (!r0Var.r2() && p1.u(r0Var.j1())) {
                            charSequence3 = TextUtils.concat(new CharSequence[]{charSequence3, "\n\n", p1.d(z2.r("TXTCLI_Players_who_win_seats_in_this__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), com.pokerstars.casinog.views.d.f30691a.b0(w1.L(y7.e().h("pkr-default-black-red-style"))))});
                        }
                        if (f4.k(f4.f31157e.a(), "mfprefs_is_german_player", false, 2, charSequence2) && (r0Var.a3() || r0Var.N2())) {
                            charSequence3 = TextUtils.concat(new CharSequence[]{charSequence3, "\n\n", p1.d(z2.r(r0Var.a3() ? "TXTCLI_Please_noteX_If_you_qualify_to_ELL" : "TXTCLI_Please_noteX_If_you_qualify_to_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), com.pokerstars.casinog.views.d.f30691a.b0(w1.L(y7.e().h("pkr-blue-info-style"))))});
                        }
                        TextView textView = n4Var.f19920d;
                        if (r0Var.M0() && r0Var.O().isReal()) {
                            n4Var.f19920d.setText(z2.r("TXTCLI_Remaining_Spend_LimitX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + f1.f31151a.i((long) (r0Var.Y1() - r0Var.X1()), r0Var.O(), 2, 0, b02, b03, tf.q.f39874p0.c(), true));
                            i10 = 0;
                        }
                        textView.setVisibility(i10);
                        n4Var.f19928l.setText(charSequence3);
                        n4Var.f19936t.setText(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        break;
                    case 3:
                        String str4 = "TXTCLI_Close";
                        if (c.f20881b[r0Var.O().ordinal()] == 1) {
                            str = z2.r("TXTMOB_The_amount_required_to_join_th_ELL", r0Var.R(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                        } else {
                            if (j11 == 0 || !r0Var.O().isReal()) {
                                str = z2.r("TXTMOB_The_amount_required_to_join_th_ELL", r0Var.R(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                            } else {
                                str = z2.r("TXTCLI_Your_balance_is_running_lowX_W_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            }
                            if (r0Var.O().isReal()) {
                                str4 = "TXTCLI_Deposit";
                            } else if (k1.IAP.on()) {
                                str4 = "TXTCLI_Buy_Chips";
                            }
                        }
                        String str5 = str4;
                        n4Var.f19933q.setText(z2.r("TXTCLI_Insufficient_Funds", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19931o.setVisibility(8);
                        n4Var.f19928l.setVisibility(0);
                        n4Var.f19936t.setVisibility(0);
                        n4Var.f19930n.setVisibility(8);
                        n4Var.f19919c.setVisibility(8);
                        T0(charSequence, charSequence4);
                        n4Var.f19928l.setText(str);
                        n4Var.f19936t.setText(z2.r(str5, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        i2.s(getView());
                        break;
                    case 4:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Insufficient_Funds", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19926j.setVisibility(0);
                        n4Var.f19931o.setVisibility(8);
                        n4Var.f19927k.setVisibility(0);
                        n4Var.f19928l.setVisibility(0);
                        n4Var.f19936t.setVisibility(0);
                        n4Var.f19930n.setVisibility(8);
                        n4Var.f19919c.setVisibility(0);
                        n4Var.f19926j.setText(z2.r("TXTCLI_Minimum_amount_requiredX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19927k.setText(r0Var.R());
                        n4Var.f19928l.setText(z2.r("TXTMOB_You_have_insufficient_N0_avail_ELL", r0Var.O().getCode(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                        n4Var.f19936t.setText(z2.r("TXTCLI_Convert_Funds_and_Continue", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19919c.setText(z2.r("TXTMOB_Make_a_deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        str3 = "@tournament-buyin-dialog-currency-conversion-style";
                        break;
                    case 5:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Restricted_Access", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19931o.setVisibility(8);
                        n4Var.f19928l.setVisibility(0);
                        n4Var.f19936t.setVisibility(0);
                        n4Var.f19930n.setVisibility(8);
                        n4Var.f19919c.setVisibility(8);
                        U0(this, charSequence2, charSequence2, 2, charSequence2);
                        n4Var.f19928l.setText(z2.r("TXTCLI_Only_female_players_are_permit_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19936t.setEnabled(false);
                        str3 = "@tournament-buyin-dialog-gender-restricted-style";
                        break;
                    case 6:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Play_Now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(0);
                        n4Var.f19925i.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        break;
                    case 7:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Restricted_Access", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19923g.setVisibility(8);
                        n4Var.f19925i.setVisibility(0);
                        n4Var.f19926j.setVisibility(0);
                        n4Var.f19931o.setVisibility(0);
                        n4Var.f19927k.setVisibility(8);
                        n4Var.f19928l.setVisibility(8);
                        n4Var.f19936t.setVisibility(8);
                        n4Var.f19930n.setVisibility(0);
                        n4Var.f19919c.setVisibility(0);
                        n4Var.f19926j.setText(z2.r("TXTMOB_Access_code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19928l.setText(z2.r("TXTMOB_Access_code_is_not_valid", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        TextView textView2 = n4Var.f19930n;
                        if (!r0Var.B2() || r0Var.Z0()) {
                            str2 = r.L(z2.r("TXTMOB_By_confirmingX_N0_will_be_dedu_ELL", "{0}", (String) null, (String) null, (String) null, (String) null, 60, (Object) null), "{0}", r0Var.R(), false, 4, (Object) null);
                        } else {
                            str2 = z2.r("TXTMOB_By_confirmingX_you_will_be_reg_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                        }
                        textView2.setText(str2);
                        n4Var.f19919c.setText(z2.r("TXTMOB_Unlock_and_Play", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        str3 = "@tournament-buyin-dialog-restricted-style";
                        break;
                    case 8:
                        n4Var.f19933q.setText(z2.r("TXTCLI_Registered", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                        n4Var.f19932p.setVisibility(8);
                        n4Var.f19925i.setVisibility(8);
                        n4Var.f19923g.setVisibility(0);
                        f0.M.postDelayed(new x0(this), 600);
                        break;
                    case 9:
                        break;
                    case 10:
                        if (b.STATE_UNASSIGNED == this.L) {
                            n4Var.f19933q.setText(z2.r("TXTCLI_Play_Now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                            n4Var.f19932p.setVisibility(0);
                            n4Var.f19925i.setVisibility(8);
                            n4Var.f19923g.setVisibility(8);
                        }
                        f0.M.postDelayed(new y0(this), 15);
                        break;
                    default:
                        throw new sk.r();
                }
                String str6 = str3;
                if (!Intrinsics.a(this.K, str6)) {
                    this.K = str6;
                    c0();
                }
                a3 a3Var = a3.f30956a;
                r0 r0Var2 = r0Var;
                com.pokerstars.mf.f fVar = com.pokerstars.mf.f.POKER;
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r(bVar2), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new s(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new t(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new u(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new v(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new w(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new i(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new j(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new k(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new l(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new m(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new n(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p(r0Var), 6, (Object) null);
                a3.J(a3Var, r0Var2, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new q(r0Var), 6, (Object) null);
                if (z10 && (getDialog() instanceof BottomSheetDialog)) {
                    BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) getDialog();
                    FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
                    if (frameLayout != null) {
                        bottomSheetDialog.getBehavior().setPeekHeight(frameLayout.getHeight());
                        bottomSheetDialog.getBehavior().setState(3);
                        bottomSheetDialog.getBehavior().setDraggable(false);
                        Unit unit4 = Unit.f39065a;
                    }
                }
                this.L = bVar2;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(z0 z0Var) {
        z0Var.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void S0(z0 z0Var) {
        z0Var.Q0(I0(z0Var, (Error) null, 1, (Object) null));
    }

    private final void T0(CharSequence charSequence, CharSequence charSequence2) {
        Unit unit;
        n4 n4Var = this.O;
        if (n4Var != null) {
            Unit unit2 = null;
            if (charSequence != null) {
                n4Var.f19926j.setVisibility(0);
                n4Var.f19927k.setVisibility(0);
                n4Var.f19926j.setText(z2.r("TXTCLI_Current_Balance", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                n4Var.f19927k.setText(charSequence);
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                n4Var.f19926j.setVisibility(8);
                n4Var.f19927k.setVisibility(8);
            }
            if (charSequence2 != null) {
                n4Var.f19926j.setVisibility(0);
                n4Var.f19935s.setVisibility(0);
                n4Var.f19926j.setText(z2.r("TXTCLI_Current_Balance", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                n4Var.f19935s.setText(z2.r("TXTINT_TN0", charSequence2.toString(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                unit2 = Unit.f39065a;
            }
            if (unit2 == null) {
                n4Var.f19935s.setVisibility(8);
            }
        }
    }

    static /* synthetic */ void U0(z0 z0Var, CharSequence charSequence, CharSequence charSequence2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charSequence2 = null;
        }
        z0Var.T0(charSequence, charSequence2);
    }

    public void c0() {
        ConstraintLayout b10;
        n4 n4Var = this.O;
        if (n4Var != null && (b10 = n4Var.b()) != null) {
            androidx.fragment.app.s activity = getActivity();
            if (activity != null) {
                g0.M(activity, b10, j1.lobby_tab_background, g0.d());
            }
            com.pokerstars.casinog.views.d.K(b10, y7.f(this.K));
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

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        n4 c10 = n4.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        d8 d8Var = this.P;
        if (d8Var != null) {
            d8Var.a();
        }
        this.P = null;
        t6 t6Var = this.Q;
        if (t6Var != null) {
            t6Var.b();
        }
        this.Q = null;
        this.K = null;
        this.L = b.STATE_UNASSIGNED;
        y7.e().n(this);
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        n4 n4Var = this.O;
        if (n4Var != null) {
            Q0(I0(this, (Error) null, 1, (Object) null));
            n4Var.f19922f.setOnClickListener(new t0(this));
            n4Var.f19936t.setOnClickListener(new u0(this));
            n4Var.f19919c.setOnClickListener(new v0(this, n4Var));
        }
        if (getDialog() instanceof BottomSheetDialog) {
            ((BottomSheetDialog) getDialog()).setOnShowListener(new w0());
        }
        P0();
        y7.e().d(this);
    }
}
