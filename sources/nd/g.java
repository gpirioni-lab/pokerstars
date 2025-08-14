package nd;

import ae.k;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cf.y;
import cf.z;
import com.google.gson.JsonObject;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.e;
import oe.d;
import org.jetbrains.annotations.NotNull;

public class g extends y {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f27264f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final JsonObject f27265g;

    /* renamed from: h  reason: collision with root package name */
    private final d f27266h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private List<o3> f27267i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f27268j;

    /* renamed from: k  reason: collision with root package name */
    private final int f27269k;

    /* renamed from: l  reason: collision with root package name */
    private RecyclerView f27270l;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, JsonObject jsonObject, d dVar, List list, boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonObject, dVar, list, z10, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    public void E(boolean z10) {
        cf.d dVar;
        if (this.f27268j != z10) {
            this.f27268j = z10;
            RecyclerView recyclerView = this.f27270l;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    RecyclerView.f0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i10));
                    if (childViewHolder instanceof cf.d) {
                        dVar = (cf.d) childViewHolder;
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
        this.f27267i = list;
        notifyDataSetChanged();
    }

    /* renamed from: G */
    public void onBindViewHolder(@NotNull cf.d dVar, int i10) {
        dVar.v(i10, this.f27267i.get(i10), this.f27267i.size());
    }

    @NotNull
    /* renamed from: H */
    public cf.d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new z(k.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), this.f27264f, w1.L(this.f27265g.get("item")), this.f27266h, (e) null, 16, (DefaultConstructorMarker) null);
    }

    public int getItemCount() {
        return m.g(this.f27267i.size(), this.f27269k);
    }

    public long getItemId(int i10) {
        String E = this.f27267i.get(i10).E();
        return (long) (E != null ? E.hashCode() : 0);
    }

    public int getItemViewType(int i10) {
        String E = this.f27267i.get(i10).E();
        if (E != null) {
            return E.hashCode();
        }
        return 0;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27270l = recyclerView;
    }

    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        this.f27270l = null;
    }

    public g(@NotNull String str, @NotNull JsonObject jsonObject, d dVar, @NotNull List<o3> list, boolean z10, int i10) {
        this.f27264f = str;
        this.f27265g = jsonObject;
        this.f27266h = dVar;
        this.f27267i = list;
        this.f27268j = z10;
        this.f27269k = i10;
        setHasStableIds(k1.LOBBY_HORIZONTAL_ANIMATIONS.on());
    }
}
