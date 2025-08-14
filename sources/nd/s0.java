package nd;

import ae.u2;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import ge.l;
import java.util.List;
import le.r0;
import org.jetbrains.annotations.NotNull;
import we.i;

public final class s0 extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<r0> f27401f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final l f27402g;

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final u2 f27403d;

        /* renamed from: e  reason: collision with root package name */
        private s9 f27404e = new C0402a(this);

        /* renamed from: nd.s0$a$a  reason: collision with other inner class name */
        public static final class C0402a implements s9 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27405a;

            C0402a(a aVar) {
                this.f27405a = aVar;
            }

            public void c0() {
                this.f27405a.n();
            }
        }

        public a(@NotNull u2 u2Var) {
            super(u2Var.b());
            this.f27403d = u2Var;
            n();
            y7.e().d(this.f27404e);
        }

        /* access modifiers changed from: private */
        public final void n() {
            d.K(this.f27403d.b(), w1.L(y7.e().h("@r2d-suggested-address-item-style")));
        }

        @NotNull
        public final u2 o() {
            return this.f27403d;
        }

        public final void p() {
            y7.e().n(this.f27404e);
        }
    }

    public static final class b implements View.OnTouchListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final GestureDetector f27406a;

        public static final class a extends GestureDetector.SimpleOnGestureListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27407a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ s0 f27408b;

            a(a aVar, s0 s0Var) {
                this.f27407a = aVar;
                this.f27408b = s0Var;
            }

            public boolean onDoubleTap(@NotNull MotionEvent motionEvent) {
                int absoluteAdapterPosition;
                if (motionEvent.getAction() == 0 && (absoluteAdapterPosition = this.f27407a.getAbsoluteAdapterPosition()) != -1) {
                    this.f27408b.G().get(absoluteAdapterPosition).c(true);
                    this.f27408b.f27402g.u(absoluteAdapterPosition, this.f27408b.G().get(absoluteAdapterPosition).b());
                }
                return true;
            }

            public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
                int absoluteAdapterPosition;
                if (motionEvent.getAction() == 0 && (absoluteAdapterPosition = this.f27407a.getAbsoluteAdapterPosition()) != -1) {
                    this.f27408b.G().get(absoluteAdapterPosition).c(true);
                    this.f27408b.f27402g.v(absoluteAdapterPosition, this.f27408b.G().get(absoluteAdapterPosition).b());
                }
                return true;
            }
        }

        b(ConstraintLayout constraintLayout, a aVar, s0 s0Var) {
            this.f27406a = new GestureDetector(constraintLayout.getContext(), new a(aVar, s0Var));
        }

        public boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            this.f27406a.onTouchEvent(motionEvent);
            return true;
        }
    }

    public s0(@NotNull List<r0> list, @NotNull l lVar) {
        this.f27401f = list;
        this.f27402g = lVar;
    }

    private final void F(View view, boolean z10) {
        String str;
        if (z10) {
            str = "@r2d-suggested-address-item-selected";
        } else {
            str = "@r2d-suggested-address-item";
        }
        d.h(view, w1.L(y7.e().h(str)));
    }

    @NotNull
    public final List<r0> G() {
        return this.f27401f;
    }

    /* renamed from: H */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        boolean b10 = this.f27401f.get(i10).b();
        u2 o10 = aVar.o();
        o10.f20242e.setText(this.f27401f.get(i10).a().b());
        ConstraintLayout constraintLayout = o10.f20239b;
        F(o10.f20241d, b10);
        constraintLayout.setOnTouchListener(new b(constraintLayout, aVar, this));
        if (b10) {
            i.e(i.f28681a, o10.b(), (a1) null, 2, (Object) null);
        }
    }

    @NotNull
    /* renamed from: I */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(u2.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    /* renamed from: J */
    public void onViewDetachedFromWindow(@NotNull a aVar) {
        aVar.p();
        super.onViewDetachedFromWindow(aVar);
    }

    public int getItemCount() {
        return this.f27401f.size();
    }
}
