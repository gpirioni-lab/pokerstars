package zf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.n;
import com.pokerstars.mf.w1;
import org.jetbrains.annotations.NotNull;

public final class g implements o, n {

    /* renamed from: a  reason: collision with root package name */
    private JsonObject f40959a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f40960b = "l10n";

    public void a(@NotNull JsonObject jsonObject) {
        this.f40959a = jsonObject;
    }

    @NotNull
    public String getKey() {
        return this.f40960b;
    }

    public boolean staticTransformer() {
        return true;
    }

    @NotNull
    public String transform(@NotNull String str) {
        JsonObject jsonObject = this.f40959a;
        if (jsonObject != null && jsonObject.has(str)) {
            return w1.O(jsonObject.get(str), str);
        }
        JsonObject B0 = MfLobbyService.n1().B0();
        if (B0.has(str)) {
            return w1.O(B0.get(str), str);
        }
        return str;
    }
}
