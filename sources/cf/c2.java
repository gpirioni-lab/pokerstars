package cf;

import ae.h4;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.r;
import org.jetbrains.annotations.NotNull;
import sd.d;
import vf.b0;
import we.o0;
import we.p1;

public final class c2 extends s {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f29484l = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h4 f29485e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f29486f;

    /* renamed from: g  reason: collision with root package name */
    private MfPreferencesDelegate f29487g;

    /* renamed from: h  reason: collision with root package name */
    private MfPokerSettingsDelegate f29488h;

    /* renamed from: i  reason: collision with root package name */
    private t6 f29489i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f29490j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f29491k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29492a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h4 f29493b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c2 f29494c;

        b(String str, h4 h4Var, c2 c2Var) {
            this.f29492a = str;
            this.f29493b = h4Var;
            this.f29494c = c2Var;
        }

        public void c(@NotNull String str) {
            if (p1.u(this.f29492a) && Intrinsics.a(this.f29492a, str) && !Intrinsics.a("mfprefs_participate_in_upcoming_on", str)) {
                f4.b bVar = f4.f31157e;
                boolean k10 = f4.k(bVar.a(), this.f29492a, false, 2, (Object) null);
                if (k10 != this.f29493b.f19620b.isChecked() && !this.f29494c.f29486f) {
                    this.f29494c.f29491k = 0;
                    this.f29493b.f19620b.setChecked(k10);
                }
                if (Intrinsics.a("mfprefs_autoswitchtables_on", str)) {
                    boolean k11 = f4.k(bVar.a(), this.f29492a, false, 2, (Object) null);
                    String str2 = this.f29492a;
                    sd.c.f28159a.x("poker-prefs-" + str2, d.a.kBEInputType_switch, String.valueOf(k11));
                }
                this.f29494c.f29486f = false;
            }
        }
    }

    public static final class c extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c2 f29495a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29496b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h4 f29497c;

        c(c2 c2Var, String str, h4 h4Var) {
            this.f29495a = c2Var;
            this.f29496b = str;
            this.f29497c = h4Var;
        }

        public void e(@NotNull String str, boolean z10) {
            if (p1.u(this.f29495a.f29490j) && Intrinsics.a(this.f29495a.f29490j, str) && !Intrinsics.a("mfprefs_participate_in_upcoming_on", str)) {
                boolean k10 = f4.k(f4.f31157e.a(), this.f29496b, false, 2, (Object) null);
                if (k10 != this.f29497c.f19620b.isChecked() && !this.f29495a.f29486f) {
                    this.f29495a.f29491k = 0;
                    this.f29497c.f19620b.setChecked(k10);
                }
                this.f29495a.f29486f = false;
            }
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h4 f29498a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c2 f29499b;

        d(h4 h4Var, c2 c2Var) {
            this.f29498a = h4Var;
            this.f29499b = c2Var;
        }

        public void L(boolean z10) {
            if (z10 != this.f29498a.f19620b.isChecked() && !this.f29499b.f29486f) {
                this.f29499b.f29491k = 0;
                this.f29498a.f19620b.setChecked(z10);
                this.f29499b.f29486f = false;
            }
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f29500l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f29500l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f29500l;
            return "Invalid switch action: " + str;
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c2 f29501l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(c2 c2Var) {
            super(0);
            this.f29501l = c2Var;
        }

        @NotNull
        public final String invoke() {
            String d10 = this.f29501l.p().d();
            return "Mf - onClick: " + d10;
        }
    }

    public c2(@NotNull View view) {
        super(view);
        this.f29485e = h4.a(view);
    }

    /* access modifiers changed from: private */
    public static final void B(c2 c2Var, String str, String str2, h4 h4Var, CompoundButton compoundButton, boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        if (c2Var.f29491k + 1000 < currentTimeMillis) {
            c2Var.f29491k = currentTimeMillis;
            c2Var.f29486f = true;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1621025232) {
                    if (hashCode != -132293286) {
                        if (hashCode == 1349451374 && str.equals("prefs-action-toggle")) {
                            f4.f31157e.a().z(str2, z10);
                        }
                    } else if (str.equals("prefs-poker-action-toggle")) {
                        b0.f40106c.B(str2, z10);
                    }
                } else if (str.equals("action-autoaccept-button-toggle")) {
                    MfRAMService.R1().k6(z10);
                }
            }
        } else {
            SwitchCompat switchCompat = h4Var.f19620b;
            switchCompat.setChecked(!switchCompat.isChecked());
        }
    }

    /* access modifiers changed from: private */
    public static final void C(h4 h4Var, c2 c2Var, View view) {
        a3.f(a3.f30956a, h4Var, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(c2Var), 7, (Object) null);
        h4Var.f19620b.toggle();
    }

    public void q() {
        h4 h4Var = this.f29485e;
        String z10 = w1.z(p().n(), "uuid");
        String str = this.f29490j;
        if (str != null) {
            boolean z11 = false;
            if (z10 != null) {
                int hashCode = z10.hashCode();
                if (hashCode != -1621025232) {
                    if (hashCode != -132293286) {
                        if (hashCode == 1349451374 && z10.equals("prefs-action-toggle")) {
                            this.f29487g = new b(str, h4Var, this);
                            z11 = f4.k(f4.f31157e.a(), str, false, 2, (Object) null);
                            h4Var.f19620b.setChecked(z11);
                            h4Var.f19620b.setOnCheckedChangeListener(new b2(this, z10, str, h4Var));
                        }
                    } else if (z10.equals("prefs-poker-action-toggle")) {
                        this.f29488h = new c(this, str, h4Var);
                        z11 = b0.p(b0.f40106c, str, false, 2, (Object) null);
                        h4Var.f19620b.setChecked(z11);
                        h4Var.f19620b.setOnCheckedChangeListener(new b2(this, z10, str, h4Var));
                    }
                } else if (z10.equals("action-autoaccept-button-toggle")) {
                    this.f29489i = new d(h4Var, this);
                    MfRAMService.R1().J6();
                    z11 = MfRAMService.R1().r1();
                    h4Var.f19620b.setChecked(z11);
                    h4Var.f19620b.setOnCheckedChangeListener(new b2(this, z10, str, h4Var));
                }
            }
            a3.F(a3.f30956a, h4Var, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(z10), 7, (Object) null);
            h4Var.f19620b.setChecked(z11);
            h4Var.f19620b.setOnCheckedChangeListener(new b2(this, z10, str, h4Var));
        }
    }

    public void r() {
        this.f29485e.f19620b.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        MfPreferencesDelegate mfPreferencesDelegate = this.f29487g;
        if (mfPreferencesDelegate != null) {
            mfPreferencesDelegate.b();
        }
        this.f29487g = null;
        MfPokerSettingsDelegate mfPokerSettingsDelegate = this.f29488h;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
        }
        this.f29488h = null;
        t6 t6Var = this.f29489i;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f29489i = null;
    }

    public void u(Fragment fragment) {
        String a10;
        h4 h4Var = this.f29485e;
        this.f29490j = w1.z(p().n(), "d");
        if (p1.u(p().d())) {
            h4Var.f19625g.setVisibility(0);
            h4Var.f19624f.setVisibility(0);
            h4Var.f19625g.setText(p().d());
        } else {
            h4Var.f19625g.setVisibility(8);
        }
        if (p1.u(p().u())) {
            h4Var.f19623e.setVisibility(0);
            h4Var.f19624f.setVisibility(0);
            h4Var.f19623e.setText(p().u());
        } else {
            h4Var.f19623e.setVisibility(8);
        }
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            h4Var.f19621c.setVisibility(0);
            h4Var.f19621c.setImageDrawable(d0.a.b(h4Var.f19621c.getContext(), o0.m(a10)));
            if (w1.I(w1.L(w1.L(y7.e().h(p().c())).get("icon")).get(StyleConstants.PropertyNames.HIDDEN), false)) {
                h4Var.f19621c.setVisibility(4);
            }
        }
        this.itemView.setOnClickListener(new a2(h4Var, this));
        h4Var.f19620b.setVisibility(0);
    }
}
