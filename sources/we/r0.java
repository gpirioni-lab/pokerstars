package we;

import androidx.recyclerview.widget.h;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.Intrinsics;

public final class r0 extends h.b {

    /* renamed from: a  reason: collision with root package name */
    private final JsonArray f28772a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonArray f28773b;

    public r0(JsonArray jsonArray, JsonArray jsonArray2) {
        this.f28772a = jsonArray;
        this.f28773b = jsonArray2;
    }

    public boolean areContentsTheSame(int i10, int i11) {
        JsonElement jsonElement;
        JsonArray jsonArray = this.f28772a;
        JsonElement jsonElement2 = null;
        if (jsonArray != null) {
            jsonElement = jsonArray.get(i10);
        } else {
            jsonElement = null;
        }
        JsonObject L = w1.L(jsonElement);
        JsonArray jsonArray2 = this.f28773b;
        if (jsonArray2 != null) {
            jsonElement2 = jsonArray2.get(i11);
        }
        return Intrinsics.a(w1.L(jsonElement2), L);
    }

    public boolean areItemsTheSame(int i10, int i11) {
        JsonElement jsonElement;
        JsonArray jsonArray = this.f28772a;
        JsonElement jsonElement2 = null;
        if (jsonArray != null) {
            jsonElement = jsonArray.get(i10);
        } else {
            jsonElement = null;
        }
        JsonObject L = w1.L(jsonElement);
        JsonArray jsonArray2 = this.f28773b;
        if (jsonArray2 != null) {
            jsonElement2 = jsonArray2.get(i11);
        }
        JsonObject L2 = w1.L(jsonElement2);
        if (!Intrinsics.a(w1.O(L.get("uuid"), ""), w1.O(L2.get("uuid"), "")) || !Intrinsics.a(w1.O(L.get("catId"), ""), w1.O(L2.get("catId"), "")) || !Intrinsics.a(w1.O(L.get("visibility"), ""), w1.O(L2.get("visibility"), "")) || !Intrinsics.a(w1.L(L.get("data")), w1.L(L2.get("data"))) || !Intrinsics.a(w1.L(L.get("orientation")), w1.L(L2.get("orientation")))) {
            return false;
        }
        JsonArray H = w1.H(L.get(ProductAction.ACTION_DETAIL));
        JsonArray H2 = w1.H(L2.get(ProductAction.ACTION_DETAIL));
        if (H.size() != H2.size() || !Intrinsics.a(w1.O(L.get("footerSublicense"), ""), w1.O(L2.get("footerSublicense"), ""))) {
            return false;
        }
        int size = H.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (!Intrinsics.a(w1.O(w1.L(H.get(i12)).get("visibility"), ""), w1.O(w1.L(H2.get(i12)).get("visibility"), ""))) {
                return false;
            }
        }
        return true;
    }

    public int getNewListSize() {
        JsonArray jsonArray = this.f28773b;
        if (jsonArray != null) {
            return jsonArray.size();
        }
        return 0;
    }

    public int getOldListSize() {
        JsonArray jsonArray = this.f28772a;
        if (jsonArray != null) {
            return jsonArray.size();
        }
        return 0;
    }
}
