package se;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import xo.f;
import xo.k;
import xo.s;
import xo.t;

public interface o1 {
    @NotNull
    @k({"Cache-Control: no-store"})
    @f("_ver{version}/versions.json")
    b<JsonObject> a(@s("version") int i10, @t("random") String str);
}
