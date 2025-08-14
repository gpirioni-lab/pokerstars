package nd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cf.k0;
import cf.l;
import cf.r0;
import cf.s0;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.viewholders.RacesHeaderViewHolder;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.o1;
import mf.c;
import mf.d;
import org.jetbrains.annotations.NotNull;
import qd.g;
import we.g0;

public final class h extends RecyclerView.h<l> implements g.a {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final b f27271l = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<mf.a> f27272f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f27273g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f27274h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f27275i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Function0<Unit> f27276j;

    /* renamed from: k  reason: collision with root package name */
    private View f27277k;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f27278l = new a();

        a() {
            super(0);
        }

        public final void invoke() {
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull mf.a aVar) {
            y6.b bVar;
            if (g0.D()) {
                bVar = y6.b.PUSHED;
            } else {
                bVar = y6.b.DIALOG;
            }
            JsonObject J = u0.J("sn.casinoraces.leaderboard", bVar);
            J.addProperty("KEY_RACE_ID", aVar.c());
            i.j().g(g3.r(), J);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(List list, boolean z10, boolean z11, boolean z12, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, z12, (i10 & 16) != 0 ? a.f27278l : function0);
    }

    private final void E() {
        c cVar = r0;
        c cVar2 = new c("", "", 0);
        JsonObject jsonObject = r1;
        JsonObject jsonObject2 = new JsonObject();
        JsonArray jsonArray = r1;
        JsonArray jsonArray2 = new JsonArray();
        List j10 = r.j();
        mf.b bVar = r19;
        mf.b bVar2 = new mf.b("", 0, 0, (d) null, 0, false);
        mf.a aVar = r0;
        mf.a aVar2 = new mf.a(SessionDescription.SUPPORTED_SDP_VERSION, "", 0, 0, cVar, 0, "", "", jsonObject, jsonArray, 0, 0, "", j10, bVar, 0, (String) null, (String) null, 196608, (DefaultConstructorMarker) null);
        this.f27272f.add(0, aVar);
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull l lVar, int i10) {
        if (lVar instanceof r0) {
            ((r0) lVar).A(i10);
        } else if (lVar instanceof k0) {
            ((k0) lVar).t(i10);
        } else if (lVar instanceof RacesHeaderViewHolder) {
            ((RacesHeaderViewHolder) lVar).q();
        } else if (lVar instanceof s0) {
            ((s0) lVar).p();
        }
    }

    @NotNull
    /* renamed from: G */
    public l onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i10 == 0 || i10 == 2) {
            return new r0(from.inflate(o1.casino_race_item_active, viewGroup, false), this, this.f27272f, this.f27274h, this.f27276j);
        } else if (i10 == 3) {
            return new RacesHeaderViewHolder(from.inflate(o1.casino_races_header, viewGroup, false), this.f27275i);
        } else {
            if (i10 != 4) {
                return new k0(from.inflate(o1.casino_race_item_completed, viewGroup, false), this.f27272f);
            }
            return new s0(from.inflate(o1.legal_footer_item, viewGroup, false), this.f27273g, this.f27275i);
        }
    }

    /* renamed from: H */
    public void onViewAttachedToWindow(@NotNull l lVar) {
        lVar.m();
    }

    /* renamed from: I */
    public void onViewDetachedFromWindow(@NotNull l lVar) {
        lVar.n();
    }

    public final void J(@NotNull List<mf.a> list) {
        this.f27272f.clear();
        if (this.f27273g) {
            E();
        }
        this.f27272f.addAll(list);
        notifyDataSetChanged();
    }

    public View b() {
        return this.f27277k;
    }

    public int getItemCount() {
        return this.f27272f.size() + 1;
    }

    public int getItemViewType(int i10) {
        if (i10 == 0 && this.f27273g) {
            return 3;
        }
        if (i10 == this.f27272f.size()) {
            return 4;
        }
        if (this.f27272f.get(i10).v()) {
            return 0;
        }
        if (this.f27274h) {
            return 2;
        }
        return 1;
    }

    public void r(View view) {
        this.f27277k = view;
    }

    public h(@NotNull List<mf.a> list, boolean z10, boolean z11, boolean z12, @NotNull Function0<Unit> function0) {
        this.f27272f = list;
        this.f27273g = z10;
        this.f27274h = z11;
        this.f27275i = z12;
        this.f27276j = function0;
        if (z10) {
            E();
        }
    }
}
