package nd;

import ae.p3;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.TournamentProvider;
import java.util.ArrayList;
import java.util.List;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import vf.r0;
import we.g1;
import we.p1;

public final class b0 extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<TournamentProvider.Player> f27220f = new ArrayList();

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final p3 f27221d;

        public a(@NotNull p3 p3Var) {
            super(p3Var.b());
            this.f27221d = p3Var;
            d.K(this.itemView, w1.L(y7.e().h("poker-tournament-inplay-players-item-style")));
        }

        @NotNull
        public final p3 m() {
            return this.f27221d;
        }
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        boolean z10;
        float f10;
        String str;
        r0 r0Var = r0.f40477a;
        long j10 = (long) i10;
        TournamentProvider.Player h12 = r0Var.h1(j10);
        int f02 = r0Var.f0();
        if (r0Var.F() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        p3 m10 = aVar.m();
        if (h12 != null) {
            String k10 = p1.k(h12.getCountryCode());
            m10.f20029f.setText(h12.getRank());
            TextView textView = m10.f20028e;
            String name = h12.getName();
            textView.setText(k10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + name);
            TextView textView2 = m10.f20026c;
            if (!z10) {
                str = "";
            } else if (r.E(h12.getBounty())) {
                str = "---";
            } else {
                str = h12.getBounty();
            }
            textView2.setText(str);
            m10.f20027d.setText(h12.getChipsOrPrize());
        }
        TextView textView3 = m10.f20028e;
        if (i10 == f02) {
            textView3.setTypeface((Typeface) null, 1);
        } else {
            textView3.setTypeface((Typeface) null, 0);
        }
        TextView textView4 = m10.f20027d;
        if (i10 == f02) {
            textView4.setTypeface((Typeface) null, 1);
        } else {
            textView4.setTypeface((Typeface) null, 0);
        }
        TextView textView5 = m10.f20026c;
        if (i10 == f02) {
            textView5.setTypeface((Typeface) null, 1);
        } else {
            textView5.setTypeface((Typeface) null, 0);
        }
        TextView textView6 = m10.f20029f;
        if (i10 == f02) {
            textView6.setTypeface((Typeface) null, 1);
        } else {
            textView6.setTypeface((Typeface) null, 0);
        }
        LinearLayout linearLayout = m10.f20025b;
        if (i10 == f02) {
            linearLayout.setBackgroundColor(androidx.core.content.a.getColor(linearLayout.getContext(), j1.leaderboard_current_player));
        } else if (i10 % 2 == 0) {
            linearLayout.setBackgroundColor(androidx.core.content.a.getColor(linearLayout.getContext(), j1.leaderboard_stripe));
        } else {
            linearLayout.setBackgroundColor(androidx.core.content.a.getColor(linearLayout.getContext(), j1.lobby_tab_background));
        }
        if (j10 >= r0Var.U()) {
            f10 = 0.5f;
        } else {
            f10 = 1.0f;
        }
        linearLayout.setAlpha(f10);
    }

    @NotNull
    /* renamed from: F */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(p3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public final void G(@NotNull List<? extends TournamentProvider.Player> list) {
        h.e b10 = h.b(new g1(this.f27220f, list));
        this.f27220f.clear();
        this.f27220f.addAll(list);
        b10.c(this);
    }

    public int getItemCount() {
        return this.f27220f.size();
    }
}
