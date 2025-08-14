package nd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cf.d;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import le.e;
import org.jetbrains.annotations.NotNull;

public final class a extends g {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final String f27207m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final JsonObject f27208n;

    /* renamed from: o  reason: collision with root package name */
    private final int f27209o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f27210p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final Pair<Integer, String> f27211q;

    /* renamed from: r  reason: collision with root package name */
    private final int f27212r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final String f27213s;

    /* renamed from: nd.a$a  reason: collision with other inner class name */
    public final class C0397a extends d {
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private final String f27214m;

        public C0397a(@NotNull View view, @NotNull String str, @NotNull JsonObject jsonObject) {
            super(view, jsonObject, e.DEFAULT);
            this.f27214m = str;
        }

        @NotNull
        public String w() {
            return this.f27214m;
        }
    }

    public a(@NotNull String str, @NotNull JsonObject jsonObject, int i10, JsonArray jsonArray, boolean z10) {
        super(str, jsonObject, (oe.d) null, r.j(), z10, 0, 32, (DefaultConstructorMarker) null);
        this.f27207m = str;
        this.f27208n = jsonObject;
        this.f27209o = i10;
        this.f27210p = z10;
        Pair<Integer, String> b10 = bf.a.f29255a.b(jsonArray);
        this.f27211q = b10;
        this.f27212r = b10.c().intValue();
        this.f27213s = b10.d();
    }

    /* renamed from: G */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        super.onBindViewHolder(dVar, i10);
        String str = this.f27213s;
        dVar.itemView.setLayoutParams(bf.a.f29255a.c(u.w1(str, i10 % str.length()), this.f27209o, this.f27212r));
    }

    @NotNull
    /* renamed from: H */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        C0397a aVar = new C0397a(LayoutInflater.from(viewGroup.getContext()).inflate(o1.cell_game_casino, viewGroup, false), this.f27207m, w1.L(this.f27208n.get("item")));
        aVar.r(this.f27210p);
        return aVar;
    }
}
