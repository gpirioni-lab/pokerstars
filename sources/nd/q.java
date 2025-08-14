package nd;

import ae.l;
import ae.m;
import ae.n;
import ae.o;
import ae.p;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import cf.a0;
import cf.c0;
import cf.d;
import cf.d0;
import cf.e0;
import cf.g1;
import cf.h1;
import com.google.gson.JsonObject;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import ld.o1;
import ld.r1;
import le.e;
import le.f;
import org.jetbrains.annotations.NotNull;

public final class q extends t<d, a0> {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f27377u = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private final int f27378n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final JsonObject f27379o;

    /* renamed from: p  reason: collision with root package name */
    private final int f27380p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final Fragment f27381q;

    /* renamed from: r  reason: collision with root package name */
    private final boolean f27382r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final e f27383s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f27384t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public q(@NotNull List<f> list, int i10, int i11, @NotNull JsonObject jsonObject, int i12, boolean z10, @NotNull Fragment fragment, boolean z11, @NotNull e eVar) {
        super(list, j.GTYPE_CATEGORY_ID, i10, z10);
        this.f27378n = i11;
        this.f27379o = jsonObject;
        this.f27380p = i12;
        this.f27381q = fragment;
        this.f27382r = z11;
        this.f27383s = eVar;
    }

    public int H(int i10) {
        if (L(i10)) {
            return 3;
        }
        if (i10 < G() / this.f27378n) {
            return 2;
        }
        return 1;
    }

    public final boolean L(int i10) {
        return this.f27382r && getItemCount() > 0 && i10 == getItemCount() - 1;
    }

    /* renamed from: M */
    public void i(@NotNull a0 a0Var, int i10) {
        String str;
        o3 c10;
        f fVar = F().get(i10);
        if (fVar == null || (c10 = fVar.c()) == null) {
            str = null;
        } else {
            str = c10.l();
        }
        a0Var.m(str);
    }

    /* renamed from: N */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        o3 c10;
        m3 o10;
        String str;
        d dVar2 = dVar;
        int i11 = i10;
        int itemViewType = getItemViewType(i11);
        String str2 = null;
        if (itemViewType == 1) {
            dVar2.itemView.setVisibility(0);
            f fVar = F().get(i11);
            if (fVar != null) {
                dVar2.v(i11, fVar.c(), F().size());
            }
        } else if (itemViewType == 2) {
            f fVar2 = F().get(i11);
            if (fVar2 != null) {
                dVar2.v(i11, fVar2.c(), F().size());
            }
        } else if (itemViewType != 3) {
            dVar2.itemView.setVisibility(8);
        } else {
            dVar2.v(i11, (o3) null, F().size());
            return;
        }
        f fVar3 = F().get(i11);
        if (fVar3 != null && (c10 = fVar3.c()) != null && (o10 = c10.o()) != null) {
            TextView textView = (TextView) dVar2.itemView.findViewById(m1.betLimits);
            boolean q10 = o10.q();
            o3 c11 = fVar3.c();
            String l10 = c11.l();
            if (q10 && Intrinsics.a("table_games", l10)) {
                long e10 = o10.e();
                long d10 = o10.d();
                e1 f10 = c11.f();
                if (f10 != null) {
                    str = f1.l(e10, f10, 2, 1, (tf.q) null, false, 48, (Object) null);
                } else {
                    str = null;
                }
                if (f10 != null) {
                    str2 = f1.l(d10, f10, 2, 1, (tf.q) null, false, 48, (Object) null);
                }
                String string = dVar2.itemView.getResources().getString(r1.s_s, new Object[]{str, str2});
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView != null) {
                    textView.setText(string);
                }
            } else if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    @NotNull
    /* renamed from: O */
    public a0 h(@NotNull ViewGroup viewGroup) {
        return new a0(LayoutInflater.from(viewGroup.getContext()).inflate(o1.vertical_category_item_header, viewGroup, false), w1.u(this.f27379o, "header"));
    }

    @NotNull
    /* renamed from: P */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        String str;
        if (i10 == 2) {
            str = "topCell";
        } else if (i10 != 3) {
            str = "item";
        } else {
            str = "bottomCell";
        }
        JsonObject L = w1.L(this.f27379o.get(str));
        int width = (int) (((float) ((viewGroup.getWidth() / G()) - this.f27380p)) / w1.J(L.get("aspectRatio"), 2.7f));
        if (i10 != 2) {
            if (i10 == 3) {
                return new c0(l.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), L, width, viewGroup, this.f27381q);
            } else if (this.f27383s == e.LIVE_CASINO) {
                return new h1(p.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), L, width, (String) null);
            } else {
                return new g1(o.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), L, width, (String) null);
            }
        } else if (this.f27383s == e.LIVE_CASINO) {
            return new e0(n.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), L, width, (String) null);
        } else {
            return new d0(m.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), L, width, (String) null);
        }
    }

    /* renamed from: Q */
    public void onViewRecycled(@NotNull d dVar) {
        super.onViewRecycled(dVar);
        TextView textView = dVar.f29525f;
        if (textView != null) {
            textView.setTag((Object) null);
        }
    }

    public final void R(@NotNull List<f> list) {
        K(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        int size = F().size();
        if (!this.f27382r || size <= 0) {
            return size;
        }
        return size + 1;
    }

    public long getItemId(int i10) {
        if (L(i10)) {
            return -1;
        }
        return super.getItemId(i10);
    }

    public long k(int i10) {
        if (i10 < G() || !this.f27384t) {
            return -1;
        }
        return super.k(i10);
    }
}
