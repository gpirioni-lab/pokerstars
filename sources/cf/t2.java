package cf;

import ag.g;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.p1;
import ze.i;

public final class t2 extends n {

    /* renamed from: e  reason: collision with root package name */
    private final ViewGroup f30058e;

    public t2(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30058e = (ViewGroup) view.findViewById(m1.mainLayout);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        ViewGroup viewGroup = this.f30058e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        JsonArray n10 = w1.n(jsonObject, ProductAction.ACTION_DETAIL);
        int size = n10.size();
        Fragment u10 = u();
        if (u10 != null) {
            for (int i11 = 0; i11 < size; i11++) {
                JsonObject L = w1.L(n10.get(i11));
                if (g.c(L.get("visibility"), false, 2, (Object) null)) {
                    String C = p1.C(w1.z(L, "uuid"));
                    ViewGroup viewGroup2 = this.f30058e;
                    if (viewGroup2 != null) {
                        o d10 = i.f40865a.d(C, "pkr-common-launcher-widget-item-style", viewGroup2, u10);
                        this.f30058e.addView(d10.itemView);
                        d10.m(L, i11);
                    }
                }
            }
        }
    }
}
