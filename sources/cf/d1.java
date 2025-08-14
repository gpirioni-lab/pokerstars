package cf;

import ae.w3;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.reflect.g;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sk.y;
import vf.r0;

public final class d1 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final w3 f29534d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final JsonObject f29535e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, g<CharSequence>> f29536f = n0.l(y.a("TXTCLI_Place", new a(this)), y.a("TXTCLI_Prize", new b(this)));

    /* synthetic */ class a extends p implements Function2<List<? extends Pair<? extends CharSequence, ? extends CharSequence>>, Integer, CharSequence> {
        a(Object obj) {
            super(2, obj, d1.class, "getPlace", "getPlace(Ljava/util/List;I)Ljava/lang/CharSequence;", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j((List) obj, ((Number) obj2).intValue());
        }

        @NotNull
        public final CharSequence j(@NotNull List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list, int i10) {
            return ((d1) this.receiver).x(list, i10);
        }
    }

    /* synthetic */ class b extends p implements Function2<List<? extends Pair<? extends CharSequence, ? extends CharSequence>>, Integer, CharSequence> {
        b(Object obj) {
            super(2, obj, d1.class, "getPrize", "getPrize(Ljava/util/List;I)Ljava/lang/CharSequence;", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j((List) obj, ((Number) obj2).intValue());
        }

        @NotNull
        public final CharSequence j(@NotNull List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list, int i10) {
            return ((d1) this.receiver).y(list, i10);
        }
    }

    public d1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29534d = w3.a(view);
        this.f29535e = y7.f(str);
    }

    private final void w(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        TextView textView;
        String str;
        int i11;
        View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(o1.poker_prize_line_item, this.f29534d.f20300b, false);
        if (inflate instanceof TextView) {
            textView = (TextView) inflate;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setText(charSequence);
        }
        if (z10) {
            str = "title";
        } else {
            str = "value";
        }
        d.h(inflate, w1.L(this.f29535e.get(str)));
        inflate.setBackgroundColor(d.f30691a.c0(this.f29535e.get("bgndLineEven")));
        if (z11) {
            i11 = 5;
        } else {
            i11 = 6;
        }
        inflate.setTextAlignment(i11);
        this.f29534d.f20300b.addView(inflate);
    }

    /* access modifiers changed from: private */
    public final CharSequence x(List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list, int i10) {
        return (CharSequence) ((Pair) list.get(i10)).c();
    }

    /* access modifiers changed from: private */
    public final CharSequence y(List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list, int i10) {
        return (CharSequence) ((Pair) list.get(i10)).d();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String O = w1.O(jsonObject.get("uuid"), "");
        boolean z10 = true;
        if (Intrinsics.a(O, "prize-line-widget")) {
            boolean z11 = true;
            for (String r10 : this.f29536f.keySet()) {
                w(z2.r(r10, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, i10, z11);
                z11 = !z11;
            }
        } else if (Intrinsics.a(O, "tournament-prizepool-widget")) {
            List<Pair<CharSequence, CharSequence>> r02 = r0.f40477a.r0();
            Iterator<g<CharSequence>> it = this.f29536f.values().iterator();
            while (it.hasNext()) {
                w((CharSequence) ((Function2) it.next()).invoke(r02, Integer.valueOf(i10)), false, i10, z10);
                z10 = !z10;
            }
        }
    }
}
