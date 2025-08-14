package v;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import b.c;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f15624a;

    public a(int i10) {
        this.f15624a = i10;
    }

    @RequiresApi
    public int a(@Nullable String str) {
        if (!c.o(str)) {
            return Integer.parseInt(str);
        }
        return 2;
    }

    @NonNull
    public String b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return !c.o(str) ? str : !c.o(str2) ? str2 : this.f15624a == 11 ? str4 : str3;
    }

    @NonNull
    public String c(@Nullable String str, @NonNull String str2, @Nullable JSONObject jSONObject) {
        return (str == null || c.o(str)) ? jSONObject != null ? jSONObject.optString(str2) : "#E8E8E8" : str;
    }
}
