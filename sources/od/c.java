package od;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import cf.b0;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import ld.o1;
import le.g;
import le.n0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import wf.w;

public final class c extends b<g> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final b f27591o = new b((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private final boolean f27592m = q.f39874p0.c().K();

    /* renamed from: n  reason: collision with root package name */
    private final boolean f27593n = true;

    private static final class a extends b0 {

        /* renamed from: f  reason: collision with root package name */
        private final TextView f27594f;

        public a(@NotNull View view) {
            super(view);
            this.f27594f = (TextView) view.findViewById(m1.regionName);
            d.K(view, w1.L(y7.e().h("@sign-up-region-header-style")));
        }

        public final TextView o() {
            return this.f27594f;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull List<g> list, g gVar, @NotNull Function1<? super g, Unit> function1) {
        super(list, gVar, function1);
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f27593n;
    }

    /* access modifiers changed from: protected */
    public boolean L() {
        return this.f27592m;
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        a aVar;
        TextView textView;
        super.onBindViewHolder(b0Var, i10);
        g gVar = (g) getItem(i10);
        if (U(i10)) {
            String str = null;
            if (b0Var instanceof a) {
                aVar = (a) b0Var;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                textView = aVar.o();
            } else {
                textView = null;
            }
            if (textView != null) {
                n0 h10 = w.f40773a.h(gVar.c());
                if (h10 != null) {
                    str = h10.c();
                }
                textView.setText(str);
            }
        }
        TextView n10 = b0Var.n();
        if (n10 != null) {
            n10.setText(gVar.a());
        }
    }

    @NotNull
    /* renamed from: O */
    public b0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        View inflate = from.inflate(o1.item_selection, viewGroup, false);
        if (i10 != 0) {
            return new a(inflate);
        }
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new RecyclerView.q(-1, -2));
        linearLayout.addView(from.inflate(o1.item_region_header, viewGroup, false));
        linearLayout.addView(inflate);
        return new a(linearLayout);
    }

    /* renamed from: R */
    public boolean H(@NotNull g gVar, @NotNull g gVar2) {
        return Intrinsics.a(gVar.a(), gVar2.a());
    }

    /* renamed from: S */
    public boolean I(@NotNull g gVar, @NotNull CharSequence charSequence) {
        String b10 = gVar.b();
        if (b10 == null) {
            b10 = "";
        }
        return s.U(b10, charSequence, true);
    }

    public final int T(int i10) {
        return ((g) getItem(i10)).hashCode();
    }

    public final boolean U(int i10) {
        boolean z10;
        g gVar = (g) getItem(i10);
        String c10 = gVar.c();
        if (c10 == null || c10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        if (i10 == 0) {
            return true;
        }
        return !Intrinsics.a(gVar.c(), ((g) getItem(i10 - 1)).c());
    }

    public int getItemViewType(int i10) {
        return U(i10) ^ true ? 1 : 0;
    }
}
