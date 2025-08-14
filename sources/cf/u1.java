package cf;

import ae.r;
import ag.g;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.RefillChipsButtonView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import hf.i;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sd.c;

public final class u1 extends m {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final r f30083e;

    public u1(@NotNull View view) {
        super(view);
        r a10 = r.a(view);
        this.f30083e = a10;
        a10.f20111b.setStretchAllColumns(true);
    }

    private final TextView w(Context context, JsonObject jsonObject, Fragment fragment) {
        TextView textView;
        boolean z10;
        String O = w1.O(jsonObject.get(SessionDescription.ATTR_TYPE), "text");
        if (Intrinsics.a(O, "button")) {
            textView = new Button(context);
        } else if (Intrinsics.a(O, "reloadChipsButton")) {
            textView = new RefillChipsButtonView(context);
        } else {
            textView = new TextView(context);
        }
        textView.setText(w1.O(jsonObject.get("title"), ""));
        String N = w1.N(jsonObject.get(TtmlNode.TAG_STYLE));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams();
        layoutParams.weight = 1.0f;
        textView.setLayoutParams(layoutParams);
        if (N == null || N.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            d.h(textView, w1.L(y7.e().h(N)));
        }
        if (jsonObject.has("action")) {
            textView.setOnClickListener(new t1(w1.L(jsonObject.get("action")), fragment));
        }
        return textView;
    }

    /* access modifiers changed from: private */
    public static final void x(JsonObject jsonObject, Fragment fragment, View view) {
        c.f28159a.q(s.a1(d.f30691a.g(jsonObject.get("d")), "sn.", (String) null, 2, (Object) null));
        i.j().g(fragment, jsonObject);
    }

    public void u(Fragment fragment) {
        JsonObject f10 = y7.f(p().c());
        this.f30083e.f20111b.removeAllViews();
        int K = w1.K(f10.get("columnCount"), 2);
        JsonArray H = w1.H(w1.L(p().p()).get(FirebaseAnalytics.Param.ITEMS));
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(-1, -2);
        TableRow tableRow = new TableRow(this.f30083e.f20111b.getContext());
        tableRow.setLayoutParams(layoutParams);
        Iterator<JsonElement> it = H.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (g.c(w1.L(it.next()).get("visibility"), false, 2, (Object) null)) {
                i10++;
            }
        }
        Iterator<JsonElement> it2 = H.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            JsonObject L = w1.L(it2.next());
            TextView w10 = w(tableRow.getContext(), L, fragment);
            if (g.c(L.get("visibility"), false, 2, (Object) null)) {
                tableRow.addView(w10);
                int i12 = i11 + 1;
                if (i12 % K == 0 || i11 == i10 - 1) {
                    this.f30083e.f20111b.addView(tableRow);
                    tableRow = new TableRow(this.f30083e.f20111b.getContext());
                    tableRow.setLayoutParams(layoutParams);
                }
                i11 = i12;
            }
        }
    }
}
