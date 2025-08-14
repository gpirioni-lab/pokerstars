package zf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.n;
import com.pokerstars.mf.w1;
import org.jetbrains.annotations.NotNull;

public final class c implements o, n {

    /* renamed from: a  reason: collision with root package name */
    private JsonObject f40950a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f40951b = "cfg";

    public void a(@NotNull JsonObject jsonObject) {
        this.f40950a = jsonObject;
        MfLobbyService.n1().x3(jsonObject);
    }

    @NotNull
    public String getKey() {
        return this.f40951b;
    }

    public boolean staticTransformer() {
        return true;
    }

    @NotNull
    public String transform(@NotNull String str) {
        String str2;
        String str3;
        JsonObject jsonObject = this.f40950a;
        if (jsonObject != null) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
                str3 = String.valueOf(b2.g(jsonObject, str, false));
            } else {
                str3 = w1.N(jsonElement);
            }
            if (str3 != null) {
                return str3;
            }
        }
        JsonElement jsonElement2 = MfLobbyService.n1().t0().get(str);
        if (jsonElement2 == null || !jsonElement2.isJsonPrimitive()) {
            str2 = String.valueOf(b2.h(str));
        } else {
            str2 = w1.N(jsonElement2);
        }
        if (str2 == null) {
            return str;
        }
        return str2;
    }
}
