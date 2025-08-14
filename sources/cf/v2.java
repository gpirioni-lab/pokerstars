package cf;

import ae.i4;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.w1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.a0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import vf.b0;
import we.p1;

public final class v2 extends o {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f30110h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final i4 f30111d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f30112e;

    /* renamed from: f  reason: collision with root package name */
    private MfPreferencesDelegate f30113f;

    /* renamed from: g  reason: collision with root package name */
    private MfPokerSettingsDelegate f30114g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(String str, String str2, boolean z10) {
            if (Intrinsics.a(str, "prefs-action-toggle")) {
                f4.f31157e.a().z(str2, z10);
            } else if (Intrinsics.a(str, "prefs-poker-action-toggle")) {
                b0.f40106c.B(str2, z10);
            }
        }
    }

    public static final class b extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30115a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v2 f30116b;

        b(String str, v2 v2Var) {
            this.f30115a = str;
            this.f30116b = v2Var;
        }

        public void c(@NotNull String str) {
            if (p1.u(this.f30115a) && Intrinsics.a(this.f30115a, str) && !Intrinsics.a("mfprefs_participate_in_upcoming_on", str)) {
                boolean k10 = f4.k(f4.f31157e.a(), this.f30115a, false, 2, (Object) null);
                if (k10 != this.f30116b.f30111d.f19661b.isChecked() && !this.f30116b.f30112e) {
                    this.f30116b.f30111d.f19661b.setChecked(k10);
                }
                this.f30116b.f30112e = false;
                sd.c.f28159a.x(str, d.a.kBEInputType_switch, String.valueOf(k10));
            }
        }
    }

    public static final class c extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30117a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v2 f30118b;

        c(String str, v2 v2Var) {
            this.f30117a = str;
            this.f30118b = v2Var;
        }

        public void e(@NotNull String str, boolean z10) {
            if (p1.u(this.f30117a) && Intrinsics.a(this.f30117a, str) && !Intrinsics.a("mfprefs_participate_in_upcoming_on", str)) {
                boolean k10 = f4.k(f4.f31157e.a(), this.f30117a, false, 2, (Object) null);
                if (k10 != this.f30118b.f30111d.f19661b.isChecked() && !this.f30118b.f30112e) {
                    this.f30118b.f30111d.f19661b.setChecked(k10);
                }
                this.f30118b.f30112e = false;
            }
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30119l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f30119l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30119l;
            return "Invalid switch action: " + str;
        }
    }

    public v2(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f30111d = i4.a(view);
    }

    /* access modifiers changed from: private */
    public static final void y(v2 v2Var, String str, String str2, CompoundButton compoundButton, boolean z10) {
        v2Var.f30112e = true;
        f30110h.b(str, str2, z10);
    }

    public void n(@NotNull a0 a0Var) {
        boolean z10;
        super.n(a0Var);
        this.f30111d.f19662c.setText(a0Var.d());
        this.f30111d.f19664e.setText(a0Var.u());
        String z11 = w1.z(a0Var.n(), "d");
        String z12 = w1.z(a0Var.n(), "uuid");
        if (z11 != null) {
            if (Intrinsics.a(z12, "prefs-action-toggle")) {
                this.f30113f = new b(z11, this);
                z10 = f4.k(f4.f31157e.a(), z11, false, 2, (Object) null);
            } else if (Intrinsics.a(z12, "prefs-poker-action-toggle")) {
                this.f30114g = new c(z11, this);
                z10 = b0.p(b0.f40106c, z11, false, 2, (Object) null);
            } else {
                a3.F(a3.f30956a, this, (f) null, (e) null, (f[]) null, new d(z12), 7, (Object) null);
                z10 = false;
            }
            SwitchCompat switchCompat = this.f30111d.f19661b;
            switchCompat.setVisibility(0);
            switchCompat.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            switchCompat.setChecked(z10);
            switchCompat.setOnCheckedChangeListener(new u2(this, z12, z11));
        }
    }
}
