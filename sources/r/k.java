package r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import org.json.JSONObject;

public class k {
    @NonNull
    public String a(int i10, @NonNull String str, @NonNull String str2) {
        return i10 == 11 ? c.o(str2) ? "" : str2 : c.o(str) ? "" : str;
    }

    @Nullable
    public JSONObject b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) {
        if (!jSONObject.has(str)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        if (jSONObject2.has(str2)) {
            return jSONObject2.getJSONObject(str2);
        }
        return null;
    }
}
