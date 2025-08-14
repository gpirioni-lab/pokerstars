package nd;

import android.graphics.Color;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Configuration;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.w1;

public final class u0 extends RecyclerView.h<a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public List<le.u0> f27420f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final Function1<le.u0, Unit> f27421g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final Function1<Boolean, Unit> f27422h;

    /* renamed from: i  reason: collision with root package name */
    private final String f27423i = u0.class.getSimpleName();

    public final class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        private final TextView f27424d;

        /* renamed from: e  reason: collision with root package name */
        private final TextView f27425e;

        /* renamed from: f  reason: collision with root package name */
        private final TextView f27426f;

        /* renamed from: g  reason: collision with root package name */
        private final TextView f27427g;

        /* renamed from: h  reason: collision with root package name */
        private final TextView f27428h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public final TextView f27429i;

        /* renamed from: j  reason: collision with root package name */
        private final Button f27430j;

        /* renamed from: k  reason: collision with root package name */
        private final TextView f27431k;

        /* renamed from: nd.u0$a$a  reason: collision with other inner class name */
        static final class C0403a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ClassCastException f27433l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0403a(ClassCastException classCastException) {
                super(0);
                this.f27433l = classCastException;
            }

            @NotNull
            public final String invoke() {
                String message = this.f27433l.getMessage();
                return "Color is not defined in the stylesheet: " + message;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ IllegalArgumentException f27434l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(IllegalArgumentException illegalArgumentException) {
                super(0);
                this.f27434l = illegalArgumentException;
            }

            @NotNull
            public final String invoke() {
                String message = this.f27434l.getMessage();
                return "Invalid color: " + message;
            }
        }

        public static final class c extends CountDownTimer {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27435a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ le.u0 f27436b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ u0 f27437c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f27438d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(long j10, a aVar, le.u0 u0Var, u0 u0Var2, int i10, long j11) {
                super(j10, j11);
                this.f27435a = aVar;
                this.f27436b = u0Var;
                this.f27437c = u0Var2;
                this.f27438d = i10;
            }

            public void onFinish() {
                this.f27437c.f27420f.remove(this.f27436b);
                this.f27437c.notifyItemRemoved(this.f27438d);
                this.f27437c.f27422h.invoke(Boolean.TRUE);
            }

            public void onTick(long j10) {
                TextView n10 = this.f27435a.f27429i;
                if (n10 != null) {
                    n10.setText(w1.Y(w1.f28803a, this.f27436b.a(), false, false, 6, (Object) null));
                }
            }
        }

        public a(@NotNull View view) {
            super(view);
            this.f27424d = (TextView) view.findViewById(m1.labelExpiresSoon);
            this.f27425e = (TextView) view.findViewById(m1.ticketName);
            this.f27426f = (TextView) view.findViewById(m1.labelTournaments);
            this.f27427g = (TextView) view.findViewById(m1.labelExpires);
            this.f27428h = (TextView) view.findViewById(m1.numberOfTickets);
            this.f27429i = (TextView) view.findViewById(m1.expiryDate);
            this.f27430j = (Button) view.findViewById(m1.viewTournamentsButton);
            this.f27431k = (TextView) view.findViewById(m1.issuedDate);
        }

        /* access modifiers changed from: private */
        public static final void p(u0 u0Var, int i10, View view) {
            u0Var.f27421g.invoke(u0Var.f27420f.get(i10));
        }

        private final void q() {
            int color = androidx.core.content.a.getColor(f0.y0(), j1.starsRed);
            try {
                color = Color.parseColor(y7.e().h("tournament_ticket_expiry_time_warning_color").getAsString());
            } catch (ClassCastException e10) {
                a3.F(a3.f30956a, this, (f) null, (e) null, (f[]) null, new C0403a(e10), 7, (Object) null);
            } catch (IllegalArgumentException e11) {
                a3.F(a3.f30956a, this, (f) null, (e) null, (f[]) null, new b(e11), 7, (Object) null);
            }
            TextView textView = this.f27429i;
            if (textView != null) {
                textView.setTextColor(color);
            }
        }

        private final void r(le.u0 u0Var, int i10) {
            long j10 = (long) 1000;
            new c((u0Var.a() - Configuration.getServerTime()) * j10, this, u0Var, u0.this, i10, j10).start();
        }

        public final void o(int i10) {
            boolean z10;
            boolean z11;
            TextView textView = this.f27426f;
            if (textView != null) {
                textView.setText(z2.r("TXTMOB_TournamentsX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            TextView textView2 = this.f27427g;
            if (textView2 != null) {
                textView2.setText(z2.r("TXTMOB_ExpiresX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            Button button = this.f27430j;
            if (button != null) {
                button.setText(z2.r("TXTMOB_View_Tournaments", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            TextView textView3 = this.f27424d;
            if (textView3 != null) {
                textView3.setText(z2.r("TXTMOB_EXPIRES_SOON", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            le.u0 u0Var = (le.u0) u0.this.f27420f.get(i10);
            TextView textView4 = this.f27425e;
            if (textView4 != null) {
                textView4.setText(u0Var.e());
            }
            TextView textView5 = this.f27431k;
            if (textView5 != null) {
                String r10 = z2.r("TXTCLI_Issued", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                String d10 = w1.d(u0Var.b());
                textView5.setText(r10 + ": " + d10);
            }
            TextView textView6 = this.f27429i;
            if (textView6 != null) {
                textView6.setText(w1.Y(w1.f28803a, u0Var.a(), false, false, 6, (Object) null));
            }
            TextView textView7 = this.f27428h;
            if (textView7 != null) {
                textView7.setText(String.valueOf(u0Var.f() + u0Var.d()));
            }
            Button button2 = this.f27430j;
            boolean z12 = true;
            if (button2 != null) {
                if (u0Var.f() > 0 || u0Var.d() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                button2.setEnabled(z11);
            }
            Button button3 = this.f27430j;
            if (button3 != null) {
                button3.setOnClickListener(new t0(u0.this, i10));
            }
            long a10 = (u0Var.a() - Configuration.getServerTime()) / ((long) 60);
            int i11 = (0 > a10 ? 1 : (0 == a10 ? 0 : -1));
            if (i11 > 0 || a10 >= 31) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                TextView textView8 = this.f27424d;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
                q();
                if (i11 > 0 || a10 >= 3) {
                    z12 = false;
                }
                if (z12) {
                    r(u0Var, i10);
                    return;
                }
                return;
            }
            TextView textView9 = this.f27424d;
            if (textView9 != null) {
                textView9.setVisibility(4);
            }
        }
    }

    public u0(@NotNull List<le.u0> list, @NotNull Function1<? super le.u0, Unit> function1, @NotNull Function1<? super Boolean, Unit> function12) {
        this.f27420f = list;
        this.f27421g = function1;
        this.f27422h = function12;
    }

    /* renamed from: H */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        aVar.o(i10);
    }

    @NotNull
    /* renamed from: I */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(o1.tournament_ticket_item, viewGroup, false);
        d.K(inflate, com.pokerstars.mf.w1.L(y7.e().h("tournament_ticket_item")));
        return new a(inflate);
    }

    public final void J(@NotNull List<le.u0> list) {
        this.f27420f.clear();
        this.f27420f.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f27420f.size();
    }
}
