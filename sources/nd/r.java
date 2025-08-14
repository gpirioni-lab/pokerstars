package nd;

import ae.m;
import ae.o;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import cf.d0;
import cf.e;
import cf.g1;
import com.google.gson.JsonObject;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class r extends RecyclerView.h<e> {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f27385l = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private List<o3> f27386f;

    /* renamed from: g  reason: collision with root package name */
    private final int f27387g;

    /* renamed from: h  reason: collision with root package name */
    private final int f27388h;

    /* renamed from: i  reason: collision with root package name */
    private final int f27389i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final JsonObject f27390j;

    /* renamed from: k  reason: collision with root package name */
    private final String f27391k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b extends h.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<o3> f27392a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<o3> f27393b;

        public b(@NotNull List<o3> list, @NotNull List<o3> list2) {
            this.f27392a = list;
            this.f27393b = list2;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            return Intrinsics.a(this.f27392a.get(i10).B(), this.f27393b.get(i11).B());
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return Intrinsics.a(this.f27392a.get(i10).E(), this.f27393b.get(i11).E());
        }

        public int getNewListSize() {
            return this.f27393b.size();
        }

        public int getOldListSize() {
            return this.f27392a.size();
        }
    }

    public r(@NotNull List<o3> list, int i10, int i11, int i12, @NotNull JsonObject jsonObject, String str) {
        this.f27386f = list;
        this.f27387g = i10;
        this.f27388h = i11;
        this.f27389i = i12;
        this.f27390j = jsonObject;
        this.f27391k = str;
    }

    private final int E(ViewGroup viewGroup, JsonObject jsonObject) {
        return (int) (((float) ((viewGroup.getWidth() / this.f27387g) - this.f27389i)) / w1.J(jsonObject.get("aspectRatio"), 2.7f));
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1) {
            eVar.itemView.setVisibility(0);
            eVar.v(i10, this.f27386f.get(i10), this.f27386f.size());
        } else if (itemViewType != 2) {
            eVar.itemView.setVisibility(8);
        } else {
            eVar.v(i10, this.f27386f.get(i10), this.f27386f.size());
        }
    }

    @NotNull
    /* renamed from: G */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        if (i10 == 2) {
            m c10 = m.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            JsonObject L = w1.L(this.f27390j.get("topCell"));
            return new d0(c10, L, E(viewGroup, L), this.f27391k);
        }
        o c11 = o.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        JsonObject L2 = w1.L(this.f27390j.get("item"));
        return new g1(c11, L2, E(viewGroup, L2), this.f27391k);
    }

    /* renamed from: H */
    public void onViewRecycled(@NotNull e eVar) {
        super.onViewRecycled(eVar);
        TextView textView = eVar.f29525f;
        if (textView != null) {
            textView.setTag((Object) null);
        }
    }

    public final void I(@NotNull List<o3> list) {
        h.e b10 = h.b(new b(this.f27386f, list));
        this.f27386f = list;
        b10.c(this);
    }

    public int getItemCount() {
        return this.f27386f.size();
    }

    public int getItemViewType(int i10) {
        return i10 < this.f27387g / this.f27388h ? 2 : 1;
    }
}
