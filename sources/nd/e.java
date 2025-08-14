package nd;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.MfGridLayoutManager;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ld.m1;
import ld.o1;
import le.d;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.g0;

public final class e extends RecyclerView.h<a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final Context f27243f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<d> f27244g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Function1<UUID, Unit> f27245h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Function0<Unit> f27246i;

    /* renamed from: j  reason: collision with root package name */
    private final int f27247j;

    /* renamed from: k  reason: collision with root package name */
    private String f27248k;

    /* renamed from: l  reason: collision with root package name */
    private int f27249l = 4;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private HashMap<UUID, Boolean> f27250m = new HashMap<>();

    public final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Function1<UUID, Unit> f27251d;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final Function0<Unit> f27252e;

        /* renamed from: f  reason: collision with root package name */
        private final TextView f27253f;

        /* renamed from: g  reason: collision with root package name */
        private final TextView f27254g;

        /* renamed from: h  reason: collision with root package name */
        private final RecyclerView f27255h;

        /* renamed from: nd.e$a$a  reason: collision with other inner class name */
        static final class C0398a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f27257l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ e f27258m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0398a(a aVar, e eVar) {
                super(0);
                this.f27257l = aVar;
                this.f27258m = eVar;
            }

            public final void invoke() {
                this.f27257l.f27252e.invoke();
                this.f27258m.notifyDataSetChanged();
            }
        }

        public a(@NotNull View view, @NotNull Function1<? super UUID, Unit> function1, @NotNull Function0<Unit> function0) {
            super(view);
            this.f27251d = function1;
            this.f27252e = function0;
            this.f27253f = (TextView) view.findViewById(m1.tvCategoryName);
            this.f27254g = (TextView) view.findViewById(m1.tvSeeAll);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(m1.rvAvatars);
            this.f27255h = recyclerView;
            int[] r10 = r();
            if (recyclerView != null) {
                recyclerView.addItemDecoration(new qd.d(r10[0], r10[1], r10[2], r10[3]));
            }
        }

        /* access modifiers changed from: private */
        public static final void p(a aVar, d dVar, View view) {
            c.f28159a.q("seeAll");
            aVar.f27251d.invoke(dVar.b());
        }

        private final float q() {
            float applyDimension = TypedValue.applyDimension(1, w1.J(y7.f("avatar_dimensions").get("avatar_circle"), 96.0f), e.this.f27243f.getResources().getDisplayMetrics());
            int[] r10 = r();
            return applyDimension + ((float) r10[0]) + ((float) r10[2]);
        }

        private final int[] r() {
            return com.pokerstars.casinog.views.d.g0(w1.O(y7.f("avatar_dimensions").get(StyleConstants.PropertyNames.PADDING), "0 0 0 0"));
        }

        public final void o(@NotNull Context context, @NotNull d dVar) {
            TextView textView;
            TextView textView2 = this.f27253f;
            if (textView2 != null) {
                textView2.setText(dVar.d());
            }
            TextView textView3 = this.f27254g;
            if (textView3 != null) {
                textView3.setText(z2.r("TXTMOB_See_All", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            TextView textView4 = this.f27254g;
            if (textView4 != null) {
                textView4.setOnClickListener(new d(this, dVar));
            }
            if (!TextUtils.isEmpty(e.this.F())) {
                TextView textView5 = this.f27254g;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
            } else {
                Boolean bool = e.this.I().get(dVar.b());
                if (bool == null || !bool.booleanValue()) {
                    TextView textView6 = this.f27254g;
                    if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                } else {
                    TextView textView7 = this.f27254g;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                }
            }
            boolean F = g0.F();
            if (F && (textView = this.f27253f) != null) {
                textView.setGravity(1);
            }
            ArrayList<le.c> a10 = dVar.a();
            if (!a10.isEmpty()) {
                c cVar = new c(context, a10, new C0398a(this, e.this));
                if (F || !TextUtils.isEmpty(e.this.F())) {
                    cVar.K(true);
                    e eVar = e.this;
                    eVar.M((int) (((float) eVar.H()) / q()));
                    if (e.this.G() != 0) {
                        MfGridLayoutManager mfGridLayoutManager = new MfGridLayoutManager(context, e.this.G());
                        RecyclerView recyclerView = this.f27255h;
                        if (recyclerView != null) {
                            recyclerView.setLayoutManager(mfGridLayoutManager);
                        }
                    } else {
                        return;
                    }
                } else {
                    cVar.K(false);
                    e.this.M(a10.size());
                    MfGridLayoutManager mfGridLayoutManager2 = new MfGridLayoutManager(context, 1, 0, false);
                    RecyclerView recyclerView2 = this.f27255h;
                    if (recyclerView2 != null) {
                        recyclerView2.setLayoutManager(mfGridLayoutManager2);
                    }
                }
                RecyclerView recyclerView3 = this.f27255h;
                if (recyclerView3 != null) {
                    recyclerView3.setAdapter(cVar);
                }
            }
        }
    }

    public e(@NotNull Context context, @NotNull List<d> list, @NotNull Function1<? super UUID, Unit> function1, @NotNull Function0<Unit> function0, int i10) {
        this.f27243f = context;
        this.f27244g = list;
        this.f27245h = function1;
        this.f27246i = function0;
        this.f27247j = i10;
    }

    public final String F() {
        return this.f27248k;
    }

    public final int G() {
        return this.f27249l;
    }

    public final int H() {
        return this.f27247j;
    }

    @NotNull
    public final HashMap<UUID, Boolean> I() {
        return this.f27250m;
    }

    /* renamed from: J */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        aVar.o(this.f27243f, this.f27244g.get(i10));
    }

    @NotNull
    /* renamed from: K */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(o1.avatar_type_item, viewGroup, false);
        com.pokerstars.casinog.views.d.K(inflate, w1.L(y7.e().h("avatar_type_item")));
        return new a(inflate, this.f27245h, this.f27246i);
    }

    public final void L(String str) {
        this.f27248k = str;
    }

    public final void M(int i10) {
        this.f27249l = i10;
    }

    public final void N(@NotNull HashMap<UUID, Boolean> hashMap) {
        this.f27250m = hashMap;
    }

    public int getItemCount() {
        return this.f27244g.size();
    }
}
