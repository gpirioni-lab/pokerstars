package cf;

import ae.j4;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.j;
import le.r;
import org.jetbrains.annotations.NotNull;
import vf.b0;
import we.o0;

public final class f2 extends s {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f29574k = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final j4 f29575e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f29576f;

    /* renamed from: g  reason: collision with root package name */
    private MfPreferencesDelegate f29577g;

    /* renamed from: h  reason: collision with root package name */
    private MfPokerSettingsDelegate f29578h;

    /* renamed from: i  reason: collision with root package name */
    private String f29579i;

    /* renamed from: j  reason: collision with root package name */
    private long f29580j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f2 f29581a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29582b;

        b(f2 f2Var, String str) {
            this.f29581a = f2Var;
            this.f29582b = str;
        }

        public void c(@NotNull String str) {
            this.f29581a.A(this.f29582b, str);
        }
    }

    public static final class c extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f2 f29583a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29584b;

        c(f2 f2Var, String str) {
            this.f29583a = f2Var;
            this.f29584b = str;
        }

        public void e(@NotNull String str, boolean z10) {
            this.f29583a.A(this.f29584b, str);
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f29585l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f29585l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f29585l;
            return "Invalid switch action: " + str;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f2 f29586l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(f2 f2Var) {
            super(0);
            this.f29586l = f2Var;
        }

        @NotNull
        public final String invoke() {
            String d10 = this.f29586l.p().d();
            return "Mf - onClick: " + d10;
        }
    }

    public f2(@NotNull View view) {
        super(view);
        this.f29575e = j4.a(view);
    }

    /* access modifiers changed from: private */
    public final void A(String str, String str2) {
        boolean z10;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && Intrinsics.a(str, str2) && !Intrinsics.a("mfprefs_participate_in_upcoming_on", str2)) {
            boolean k10 = f4.k(f4.f31157e.a(), str, false, 2, (Object) null);
            if (k10 != this.f29575e.f19719b.isChecked() && !this.f29576f) {
                this.f29575e.f19719b.setChecked(k10);
            }
            this.f29576f = false;
        }
    }

    /* access modifiers changed from: private */
    public static final void B(j4 j4Var, f2 f2Var, View view) {
        a3.v(a3.f30956a, j4Var, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new e(f2Var), 7, (Object) null);
        j4Var.f19719b.toggle();
    }

    /* access modifiers changed from: private */
    public static final void y(f2 f2Var, String str, String str2, CompoundButton compoundButton, boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        if (f2Var.f29580j + 1000 < currentTimeMillis) {
            f2Var.f29580j = currentTimeMillis;
            f2Var.f29576f = true;
            if (Intrinsics.a(str, "prefs-action-toggle")) {
                f4.f31157e.a().z(str2, z10);
            } else if (Intrinsics.a(str, "prefs-poker-action-toggle")) {
                b0.f40106c.B(str2, z10);
            }
        } else {
            SwitchCompat switchCompat = f2Var.f29575e.f19719b;
            switchCompat.setChecked(!switchCompat.isChecked());
        }
    }

    private final void z(String str) {
        JsonObject L = w1.L(w1.L(y7.e().h(p().c())).get(str));
        int i10 = 4;
        if (Intrinsics.a(str, "iconLeft")) {
            ImageView imageView = this.f29575e.f19720c;
            if (!w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                i10 = 0;
            }
            imageView.setVisibility(i10);
        } else if (Intrinsics.a(str, "iconRight")) {
            ImageView imageView2 = this.f29575e.f19721d;
            if (!w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                i10 = 0;
            }
            imageView2.setVisibility(i10);
        }
    }

    public void q() {
        String z10 = w1.z(p().n(), "uuid");
        String str = this.f29579i;
        if (str != null) {
            boolean z11 = false;
            if (Intrinsics.a(z10, "prefs-action-toggle")) {
                this.f29577g = new b(this, str);
                z11 = f4.k(f4.f31157e.a(), str, false, 2, (Object) null);
            } else if (Intrinsics.a(z10, "prefs-poker-action-toggle")) {
                this.f29578h = new c(this, str);
                z11 = b0.p(b0.f40106c, str, false, 2, (Object) null);
            } else {
                a3.F(a3.f30956a, this, (f) null, (com.pokerstars.mf.e) null, (f[]) null, new d(z10), 7, (Object) null);
            }
            this.f29575e.f19719b.setChecked(z11);
            this.f29575e.f19719b.setOnCheckedChangeListener(new e2(this, z10, str));
        }
    }

    public void r() {
        this.f29575e.f19719b.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        MfPreferencesDelegate mfPreferencesDelegate = this.f29577g;
        if (mfPreferencesDelegate != null) {
            mfPreferencesDelegate.b();
        }
        this.f29577g = null;
        MfPokerSettingsDelegate mfPokerSettingsDelegate = this.f29578h;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
        }
        this.f29578h = null;
    }

    public void u(Fragment fragment) {
        boolean z10;
        r b10;
        String a10;
        r a11;
        String a12;
        this.f29579i = w1.z(p().n(), "d");
        j4 j4Var = this.f29575e;
        String d10 = p().d();
        boolean z11 = true;
        if (d10 == null || d10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            j4Var.f19724g.setVisibility(0);
            j4Var.f19724g.setText(p().d());
        } else {
            j4Var.f19724g.setVisibility(8);
        }
        String u10 = p().u();
        if (!(u10 == null || u10.length() == 0)) {
            z11 = false;
        }
        if (!z11) {
            j4Var.f19723f.setVisibility(0);
            j4Var.f19723f.setText(p().u());
        } else {
            j4Var.f19723f.setVisibility(8);
        }
        j o10 = p().o();
        if (!(o10 == null || (a11 = o10.a()) == null || (a12 = a11.a()) == null)) {
            z("iconLeft");
            j4Var.f19720c.setImageDrawable(d0.a.b(j4Var.f19720c.getContext(), o0.m(a12)));
        }
        j o11 = p().o();
        if (!(o11 == null || (b10 = o11.b()) == null || (a10 = b10.a()) == null)) {
            z("iconRight");
            j4Var.f19721d.setImageDrawable(d0.a.b(j4Var.f19721d.getContext(), o0.m(a10)));
        }
        this.itemView.setOnClickListener(new d2(j4Var, this));
        j4Var.f19719b.setVisibility(0);
    }
}
