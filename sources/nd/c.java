package nd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ld.j1;
import ld.k1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.k;
import we.o0;
import we.p;

public final class c extends RecyclerView.h<a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList<le.c> f27222f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Function0<Unit> f27223g;

    /* renamed from: h  reason: collision with root package name */
    private int f27224h = 2;

    /* renamed from: i  reason: collision with root package name */
    private boolean f27225i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f27226j;

    public final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Function0<Unit> f27227d;

        /* renamed from: e  reason: collision with root package name */
        private final ImageView f27228e;

        /* renamed from: f  reason: collision with root package name */
        private final ImageView f27229f;

        /* renamed from: g  reason: collision with root package name */
        private final TextView f27230g;

        /* renamed from: h  reason: collision with root package name */
        private final View f27231h;

        public a(@NotNull View view, @NotNull Function0<Unit> function0) {
            super(view);
            this.f27227d = function0;
            this.f27228e = (ImageView) view.findViewById(m1.selectCircle);
            this.f27229f = (ImageView) view.findViewById(m1.ivAvatarIcon);
            this.f27230g = (TextView) view.findViewById(m1.tvAvatarName);
            this.f27231h = view.findViewById(m1.customAvatarSeparator);
        }

        /* access modifiers changed from: private */
        public static final void o(le.c cVar, a aVar, View view) {
            long j10;
            k.a aVar2 = k.f28700a;
            le.c b10 = aVar2.b();
            if (b10 != null) {
                j10 = b10.a();
            } else {
                j10 = -1;
            }
            if (j10 != cVar.a() || j10 == -1) {
                aVar2.e(cVar);
            }
            aVar.f27227d.invoke();
        }

        public final void n(int i10) {
            Long l10;
            int i11;
            le.c cVar = (le.c) c.this.f27222f.get(i10);
            le.c b10 = k.f28700a.b();
            if (b10 != null) {
                l10 = Long.valueOf(b10.a());
            } else {
                l10 = null;
            }
            long a10 = cVar.a();
            if (l10 != null && a10 == l10.longValue()) {
                ImageView imageView = this.f27228e;
                if (imageView != null) {
                    imageView.setImageResource(k1.avatar_selected);
                }
            } else {
                ImageView imageView2 = this.f27228e;
                if (imageView2 != null) {
                    imageView2.setImageResource(k1.avatar_unselected);
                }
            }
            if (cVar.a() != 0) {
                String Q1 = MfRAMService.R1().Q1(cVar.a());
                o0.h(Q1).x(new p()).l(this.f27229f, o0.e(Q1));
            }
            ImageView imageView3 = this.f27229f;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new b(cVar, this));
            }
            TextView textView = this.f27230g;
            if (textView != null) {
                textView.setText(cVar.b());
            }
            TextView textView2 = this.f27230g;
            if (textView2 != null) {
                if (c.this.H()) {
                    i11 = Integer.MAX_VALUE;
                } else {
                    i11 = c.this.G();
                }
                textView2.setMaxLines(i11);
            }
            if (cVar.c()) {
                TextView textView3 = this.f27230g;
                if (textView3 != null) {
                    textView3.setTextColor(c.this.f27226j);
                }
                View view = this.f27231h;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        }
    }

    public c(@NotNull Context context, @NotNull ArrayList<le.c> arrayList, @NotNull Function0<Unit> function0) {
        this.f27222f = arrayList;
        this.f27223g = function0;
        this.f27226j = androidx.core.content.a.getColor(context, j1.default_color_blue);
    }

    public final int G() {
        return this.f27224h;
    }

    public final boolean H() {
        return this.f27225i;
    }

    /* renamed from: I */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        aVar.n(i10);
    }

    @NotNull
    /* renamed from: J */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(o1.avatar_item, viewGroup, false);
        JsonObject L = w1.L(y7.e().h("avatar_item"));
        JsonElement s10 = w1.s(L, "customAvatarNameColor");
        if (s10 != null) {
            this.f27226j = d.f30691a.c0(s10);
        }
        d.K(inflate, L);
        this.f27224h = w1.r(w1.s(L, "tvAvatarName"), "maxLines", 2);
        return new a(inflate, this.f27223g);
    }

    public final void K(boolean z10) {
        this.f27225i = z10;
    }

    public int getItemCount() {
        return this.f27222f.size();
    }
}
