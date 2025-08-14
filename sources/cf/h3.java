package cf;

import ae.a3;
import ag.g;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import nd.v;
import org.jetbrains.annotations.NotNull;

public final class h3 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final v f29696e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonObject f29697f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a3 f29698g;

    public h3(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        v vVar = new v(fragment);
        this.f29696e = vVar;
        this.f29697f = y7.f(str);
        a3 a10 = a3.a(view);
        this.f29698g = a10;
        a10.f19216e.setLayoutManager(new MfLinearLayoutManager(fragment.getContext(), 0, false));
        a10.f19216e.setAdapter(vVar);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        int i11;
        String O = w1.O(jsonObject.get("lbl"), "");
        JsonObject L = w1.L(this.f29697f.get("title"));
        TextView textView = this.f29698g.f19219h;
        int i12 = 0;
        if (w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView.setVisibility(i11);
        this.f29698g.f19219h.setText(O);
        JsonArray n10 = w1.n(jsonObject, ProductAction.ACTION_DETAIL);
        JsonElement s10 = w1.s(jsonObject, "itemStyle");
        JsonArray jsonArray = new JsonArray();
        int size = n10.size();
        for (int i13 = 0; i13 < size; i13++) {
            JsonObject f10 = w1.f(w1.L(n10.get(i13)));
            if (g.c(f10.get("visibility"), false, 2, (Object) null)) {
                if (!f10.has(TtmlNode.TAG_STYLE)) {
                    f10.add(TtmlNode.TAG_STYLE, s10);
                }
                jsonArray.add((JsonElement) f10);
            }
        }
        this.f29696e.H(jsonArray);
        this.f29696e.notifyDataSetChanged();
        View view = this.itemView;
        if (jsonArray.size() == 0) {
            i12 = 8;
        }
        view.setVisibility(i12);
    }
}
