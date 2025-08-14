package cf;

import ae.h3;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.l5;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h0;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.UserInfo;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.d0;
import org.jetbrains.annotations.NotNull;
import we.h;
import we.l1;

public final class l3 extends n implements t9 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f29818e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final h3 f29819f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f29820g;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l3 f29821l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l3 l3Var) {
            super(0);
            this.f29821l = l3Var;
        }

        public final void invoke() {
            this.f29821l.z();
        }
    }

    public l3(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29818e = str;
        this.f29819f = h3.a(view);
        view.setId(View.generateViewId());
    }

    /* access modifiers changed from: private */
    public static final void A() {
        i.j().g((Fragment) null, u0.I("sn.rmf"));
    }

    /* access modifiers changed from: private */
    public final void z() {
        boolean z10;
        UserInfo F2;
        if (MfRAMService.R1().B3()) {
            UserInfo F22 = MfRAMService.R1().F2();
            boolean z11 = true;
            if (F22 == null || !F22.getIsSelfExcluded()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                h.j(z2.r("TXTCLI_Your_account_is_currently_unde_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), g3.r(), true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                return;
            }
            MfRAMService R1 = MfRAMService.R1();
            if (R1 == null || (F2 = R1.F2()) == null || !F2.getIsRealMoneyOk()) {
                z11 = false;
            }
            if (z11) {
                d0 d0Var = (d0) z.k0(h0.f31202a.k(), 0);
                if (d0Var != null) {
                    i.B(new l5().I0(d0Var), new v6("sn.casino.bonus.game", 1, 4, (String) null, 8, (DefaultConstructorMarker) null), (Fragment) null, (JsonObject) null);
                    return;
                }
                return;
            }
            i.H(new k3());
        }
    }

    public void F() {
        int i10 = 0;
        d0 d0Var = (d0) z.k0(h0.f31202a.k(), 0);
        l1.f28720a.a(this.f29819f.f19616h, d0Var);
        if (this.f29820g) {
            if (d0Var != null) {
                i10 = d0Var.e();
            }
        } else if (d0Var != null) {
            i10 = d0Var.h();
        }
        TextView textView = this.f29819f.f19618j;
        if (textView != null) {
            textView.setText(y(i10));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(@org.jetbrains.annotations.NotNull com.google.gson.JsonObject r12, int r13) {
        /*
            r11 = this;
            super.m(r12, r13)
            com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
            boolean r12 = r12.Q4()
            r11.f29820g = r12
            com.pokerstars.mf.h0 r12 = com.pokerstars.mf.h0.f31202a
            java.util.List r13 = r12.k()
            r0 = 0
            java.lang.Object r13 = kotlin.collections.z.k0(r13, r0)
            le.d0 r13 = (le.d0) r13
            boolean r1 = r11.f29820g
            if (r1 == 0) goto L_0x0025
            if (r13 == 0) goto L_0x002c
            int r1 = r13.e()
            goto L_0x002d
        L_0x0025:
            if (r13 == 0) goto L_0x002c
            int r1 = r13.h()
            goto L_0x002d
        L_0x002c:
            r1 = 0
        L_0x002d:
            ae.h3 r2 = r11.f29819f
            android.widget.TextView r2 = r2.f19618j
            if (r2 != 0) goto L_0x0034
            goto L_0x003b
        L_0x0034:
            java.lang.String r1 = r11.y(r1)
            r2.setText(r1)
        L_0x003b:
            we.l1 r3 = we.l1.f28720a
            ae.h3 r1 = r11.f29819f
            android.widget.TextView r1 = r1.f19616h
            r3.a(r1, r13)
            ae.h3 r13 = r11.f29819f
            androidx.cardview.widget.CardView r4 = r13.f19610b
            if (r4 == 0) goto L_0x0056
            r5 = 0
            cf.l3$a r7 = new cf.l3$a
            r7.<init>(r11)
            r8 = 1
            r9 = 0
            sf.e.r(r4, r5, r7, r8, r9)
        L_0x0056:
            com.pokerstars.mf.c8 r13 = com.pokerstars.mf.c8.f31045a
            r13.b(r11)
            ae.h3 r13 = r11.f29819f
            com.pokerstars.casinog.views.AspectRatioImageView r4 = r13.f19611c
            java.util.List r12 = r12.k()
            java.lang.Object r12 = kotlin.collections.z.k0(r12, r0)
            le.d0 r12 = (le.d0) r12
            if (r12 == 0) goto L_0x0070
            java.lang.String r12 = r12.g()
            goto L_0x0071
        L_0x0070:
            r12 = 0
        L_0x0071:
            r5 = r12
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r12.h0()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "ic_spinoftheday_wide"
            r13.append(r0)
            r13.append(r12)
            java.lang.String r12 = ".png"
            r13.append(r12)
            java.lang.String r6 = r13.toString()
            int r7 = ld.k1.ic_spinoftheday_wide
            r12 = 0
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            int r8 = we.o0.c(r12)
            ae.h3 r12 = r11.f29819f
            androidx.constraintlayout.widget.ConstraintLayout r12 = r12.b()
            int r9 = r12.getHeight()
            r10 = 1073993482(0x4003d70a, float:2.06)
            r3.b(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.l3.m(com.google.gson.JsonObject, int):void");
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            c8.f31045a.b(this);
        } else {
            c8.f31045a.d(this);
        }
    }

    @NotNull
    public final String y(int i10) {
        Object obj;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (!this.f29820g) {
            if (i10 == 1) {
                str5 = null;
                str4 = null;
                str3 = null;
                str2 = null;
                str = null;
                i11 = 62;
                obj = null;
                str6 = "TXTCLI_1_ticket";
            } else {
                str5 = String.valueOf(i10);
                str4 = null;
                str3 = null;
                str2 = null;
                str = null;
                i11 = 60;
                obj = null;
                str6 = "TXTCLI_N0_tickets";
            }
            return z2.r(str6, str5, str4, str3, str2, str, i11, obj);
        } else if (i10 == 1) {
            return z2.r("TXTWCL_1_Spin", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            return z2.r("TXTWCL_N0_Spins", String.valueOf(i10), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        }
    }
}
