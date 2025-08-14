package ag;

import com.google.gson.JsonElement;
import com.pokerstars.mf.w1;

public final class g {
    public static final boolean a(JsonElement jsonElement) {
        return c(jsonElement, false, 2, (Object) null);
    }

    public static final boolean b(JsonElement jsonElement, boolean z10) {
        if (jsonElement == null) {
            return z10;
        }
        if (jsonElement.isJsonPrimitive()) {
            return w1.I(jsonElement, z10);
        }
        if (jsonElement.isJsonArray()) {
            return w1.U(jsonElement, (String) null);
        }
        return z10;
    }

    public static /* synthetic */ boolean c(JsonElement jsonElement, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return b(jsonElement, z10);
    }
}
