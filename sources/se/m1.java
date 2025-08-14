package se;

import com.google.gson.JsonObject;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import xo.f;
import xo.u;

public interface m1 {
    @NotNull
    @f("/crmservice/content")
    b<JsonObject> a(@NotNull @u Map<String, String> map);
}
