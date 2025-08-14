package nd;

import ae.c0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.List;
import le.l;
import org.jetbrains.annotations.NotNull;

public final class p extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<l> f27373f;

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final c0 f27374d;

        /* renamed from: e  reason: collision with root package name */
        private s9 f27375e = new C0400a(this);

        /* renamed from: nd.p$a$a  reason: collision with other inner class name */
        public static final class C0400a implements s9 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27376a;

            C0400a(a aVar) {
                this.f27376a = aVar;
            }

            public void c0() {
                this.f27376a.n();
            }
        }

        public a(@NotNull c0 c0Var) {
            super(c0Var.b());
            this.f27374d = c0Var;
            n();
            y7.e().d(this.f27375e);
        }

        /* access modifiers changed from: private */
        public final void n() {
            d.K(this.itemView, w1.L(y7.e().h("@r2d-deposit-limits-explained-item-style")));
        }

        @NotNull
        public final c0 o() {
            return this.f27374d;
        }

        public final void p() {
            y7.e().n(this.f27375e);
        }
    }

    public p(@NotNull List<l> list) {
        this.f27373f = list;
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        aVar.o().f19293d.setText(this.f27373f.get(i10).b());
        aVar.o().f19292c.setText(this.f27373f.get(i10).a());
    }

    @NotNull
    /* renamed from: F */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(c0.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    /* renamed from: G */
    public void onViewDetachedFromWindow(@NotNull a aVar) {
        aVar.p();
        super.onViewDetachedFromWindow(aVar);
    }

    public int getItemCount() {
        return this.f27373f.size();
    }
}
