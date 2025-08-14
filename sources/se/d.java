package se;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import xo.f;
import xo.t;

public interface d {
    @NotNull
    @f("Capture/Interactive/Find/v1.10/json3.ws?Key=HN42-DU11-NY29-AC11")
    b<JsonObject> a(@NotNull @t("Text") String str, @t("IsMiddleware") Boolean bool, @t("Container") String str2, @t("Origin") String str3, @t("Countries") String str4, @t("Limit") Integer num, @t("Language") String str5, @t("Bias") Boolean bool2, @t("Filters") String str6, @t("GeoFence") String str7);

    @NotNull
    @f("/Capture/Interactive/Retrieve/v1.20/json3.ws?Key=HN42-DU11-NY29-AC11")
    b<JsonObject> b(@NotNull @t("Id") String str);
}
