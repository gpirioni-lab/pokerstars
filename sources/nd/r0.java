package nd;

import ae.g3;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.l5;
import com.pokerstars.casinog.views.AspectRatioImageView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.h0;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.UserInfo;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.k1;
import le.d0;
import org.jetbrains.annotations.NotNull;
import sf.e;
import tf.q;
import we.h;
import we.l1;
import we.o0;

public final class r0 extends RecyclerView.h<a> {

    public final class a extends RecyclerView.f0 implements t9 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final g3 f27394d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f27395e = -1;

        /* renamed from: nd.r0$a$a  reason: collision with other inner class name */
        static final class C0401a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f27397l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0401a(a aVar) {
                super(0);
                this.f27397l = aVar;
            }

            /* access modifiers changed from: private */
            public static final void c() {
                i.j().g((Fragment) null, u0.I("sn.rmf"));
            }

            public final void invoke() {
                UserInfo F2;
                if (MfRAMService.R1().B3()) {
                    UserInfo F22 = MfRAMService.R1().F2();
                    boolean z10 = true;
                    if (F22 != null && F22.getIsSelfExcluded()) {
                        h.j(z2.r("TXTCLI_Your_account_is_currently_unde_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), com.pokerstars.mf.g3.r(), true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                    } else {
                        MfRAMService R1 = MfRAMService.R1();
                        if (R1 == null || (F2 = R1.F2()) == null || !F2.getIsRealMoneyOk()) {
                            z10 = false;
                        }
                        if (z10) {
                            d0 d0Var = (d0) z.k0(h0.f31202a.k(), this.f27397l.f27395e);
                            if (d0Var != null) {
                                i.B(new l5().I0(d0Var), new v6("sn.casino.bonus.game", 1, 4, (String) null, 8, (DefaultConstructorMarker) null), (Fragment) null, (JsonObject) null);
                                return;
                            }
                            return;
                        }
                        i.H(new q0());
                        return;
                    }
                }
            }
        }

        public a(@NotNull g3 g3Var) {
            super(g3Var.b());
            this.f27394d = g3Var;
        }

        public void F() {
            l1.f28720a.a(this.f27394d.f19574f, (d0) z.k0(h0.f31202a.k(), this.f27395e));
        }

        public final void n(int i10) {
            int i11;
            String str;
            String str2;
            this.f27395e = i10;
            d0 d0Var = (d0) z.k0(h0.f31202a.k(), this.f27395e);
            if (d0Var != null) {
                i11 = d0Var.e();
            } else {
                i11 = 0;
            }
            TextView textView = this.f27394d.f19576h;
            if (i11 == 1) {
                str = z2.r("TXTWCL_1_Spin", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str = z2.r("TXTWCL_N0_Spins", String.valueOf(i11), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            }
            textView.setText(str);
            l1 l1Var = l1.f28720a;
            l1Var.a(this.f27394d.f19574f, d0Var);
            e.r(this.itemView, 0, new C0401a(this), 1, (Object) null);
            this.f27394d.f19571c.setAspectRatio(1.0f);
            d.K(this.itemView, w1.L(y7.e().h("lobby-sotd-item-style")));
            AspectRatioImageView aspectRatioImageView = this.f27394d.f19571c;
            if (d0Var != null) {
                str2 = d0Var.g();
            } else {
                str2 = null;
            }
            String str3 = str2;
            String h02 = q.f39874p0.c().h0();
            l1Var.b(aspectRatioImageView, str3, "ic_spinoftheday_square" + h02 + ".png", k1.ic_spinoftheday, o0.c(0L), this.f27394d.f19570b.getHeight(), 1.0f);
        }

        public final void o() {
            c8.f31045a.b(this);
        }

        public final void p() {
            c8.f31045a.d(this);
        }
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        aVar.n(i10);
    }

    @NotNull
    /* renamed from: F */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(g3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    /* renamed from: G */
    public void onViewAttachedToWindow(@NotNull a aVar) {
        super.onViewAttachedToWindow(aVar);
        aVar.o();
    }

    /* renamed from: H */
    public void onViewDetachedFromWindow(@NotNull a aVar) {
        super.onViewDetachedFromWindow(aVar);
        aVar.p();
    }

    public int getItemCount() {
        return h0.f31202a.k().size();
    }
}
