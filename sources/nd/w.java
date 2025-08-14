package nd;

import ae.p;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cf.d;
import cf.h1;
import cf.y;
import com.google.gson.JsonObject;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class w extends y {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f27450j = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonObject f27451f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private List<o3> f27452g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f27453h;

    /* renamed from: i  reason: collision with root package name */
    private RecyclerView f27454i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public w(@NotNull JsonObject jsonObject, @NotNull List<o3> list, boolean z10) {
        this.f27451f = jsonObject;
        this.f27452g = list;
        this.f27453h = z10;
    }

    public void E(boolean z10) {
        d dVar;
        if (this.f27453h != z10) {
            this.f27453h = z10;
            RecyclerView recyclerView = this.f27454i;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    RecyclerView.f0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i10));
                    if (childViewHolder instanceof d) {
                        dVar = (d) childViewHolder;
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        dVar.r(z10);
                    }
                }
            }
        }
    }

    public void F(@NotNull List<o3> list) {
        this.f27452g = list;
        notifyDataSetChanged();
    }

    /* renamed from: G */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        dVar.v(i10, this.f27452g.get(i10), this.f27452g.size());
    }

    @NotNull
    /* renamed from: H */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(o1.cell_game_casino_vertical_live_casino, viewGroup, false);
        return new h1(p.a(inflate), w1.L(this.f27451f.get("item")), 0, (String) null);
    }

    public int getItemCount() {
        return this.f27452g.size();
    }

    public long getItemId(int i10) {
        String E = this.f27452g.get(i10).E();
        return (long) (E != null ? E.hashCode() : 0);
    }

    public int getItemViewType(int i10) {
        String E = this.f27452g.get(i10).E();
        if (E != null) {
            return E.hashCode();
        }
        return 0;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27454i = recyclerView;
    }

    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27454i = null;
    }
}
