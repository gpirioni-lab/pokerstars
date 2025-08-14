package cf;

import ae.v2;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.c1;

public final class s0 extends l {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final v2 f30040d;

    /* renamed from: e  reason: collision with root package name */
    private ConstraintLayout f30041e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f30042f;

    /* renamed from: g  reason: collision with root package name */
    private w2 f30043g;

    public static final class a extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s0 f30044a;

        a(s0 s0Var) {
            this.f30044a = s0Var;
        }

        public void f() {
            this.f30044a.q();
            b();
            this.f30044a.r((w2) null);
        }
    }

    public s0(@NotNull View view, boolean z10, boolean z11) {
        super(view);
        boolean z12;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        this.f30040d = v2.a(view);
        this.f30041e = (ConstraintLayout) view.findViewById(m1.N9);
        if (z11 || !z10) {
            z12 = false;
        } else {
            z12 = true;
        }
        this.f30042f = z12;
        this.f30043g = new a(this);
        if (z12) {
            ConstraintLayout constraintLayout = this.f30041e;
            if (!(constraintLayout == null || (layoutParams2 = constraintLayout.getLayoutParams()) == null)) {
                layoutParams2.height = -2;
            }
            d.K(this.itemView, y7.f("legal-footer-casino-style"));
            return;
        }
        ConstraintLayout constraintLayout2 = this.f30041e;
        if (constraintLayout2 != null && (layoutParams = constraintLayout2.getLayoutParams()) != null) {
            layoutParams.height = 0;
        }
    }

    /* access modifiers changed from: private */
    public final void q() {
        if (this.f30042f) {
            JsonObject s12 = MfLobbyService.n1().s1();
            if (s12 != null) {
                String X0 = MfLobbyService.n1().X0("legal_footer_base_icon_url");
                if (X0 == null) {
                    X0 = "";
                }
                c1 c1Var = c1.f28629a;
                c1Var.h(s12, this.f30040d.f20269e);
                c1Var.i(this.itemView, s12, X0);
            }
            xf.d.g().post(new c1.a(this.f30040d.f20268d));
            return;
        }
        ConstraintLayout constraintLayout = this.f30041e;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public final void p() {
        q();
    }

    public final void r(w2 w2Var) {
        this.f30043g = w2Var;
    }
}
