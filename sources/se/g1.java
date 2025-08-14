package se;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import xo.a;
import xo.f;
import xo.i;
import xo.o;
import xo.t;
import xo.u;
import xo.y;

public interface g1 {
    @NotNull
    @o("/clbservice/races/acceptTerms")
    b<String> a(@NotNull @u Map<String, String> map);

    @NotNull
    @f
    b<JsonObject> b(@NotNull @i("Authorization") String str, @NotNull @y String str2, @NotNull @t("fiscalCode") String str3);

    @NotNull
    @f("/clbservice/games/launch")
    b<JsonObject> c(@NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/races/user")
    b<JsonArray> d(@NotNull @u Map<String, String> map, @NotNull @a String str);

    @NotNull
    @f
    b<JsonObject> e(@NotNull @i("Authorization") String str, @NotNull @y String str2, @NotNull @t("bonusCode") String str3);

    @NotNull
    @f("/clbservice/utils/messages")
    b<JsonObject> f();

    @NotNull
    @o
    b<JsonObject> g(@NotNull @y String str, @NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/player/logout")
    b<JsonObject> h();

    @NotNull
    @o("/clbservice/player/appdata")
    b<String> i(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/player/esgamesession")
    b<String> j(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/utils/auxstatus")
    b<JsonObject> k();

    @NotNull
    @f("/clbservice/games/resume")
    b<JsonObject> l(@NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/player/activebonus2")
    b<JsonElement> m(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/main/getfsb")
    b<JsonObject> n(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/games/select/all?l=0&platform=4")
    b<JsonObject> o(@NotNull @t("config") String str, @NotNull @t("country") String str2, @NotNull @t("pathname") String str3);

    @NotNull
    @f("/clbservice/races/leaderboard")
    b<List<mf.b>> p(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/races/join")
    b<mf.a> q(@NotNull @u Map<String, String> map);

    @NotNull
    @f
    b<String> r(@NotNull @y String str, @NotNull @u Map<String, String> map);

    @NotNull
    @f
    b<JsonObject> s(@NotNull @y String str, @NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/player/login")
    b<JsonObject> t(@NotNull @u Map<String, String> map);

    @NotNull
    @f("/clbservice/player/firstfsb")
    b<JsonObject> u(@NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/player/logout")
    b<JsonObject> v(@NotNull @u Map<String, String> map);

    @NotNull
    @o("/clbservice/races/all")
    b<JsonArray> w(@NotNull @u Map<String, String> map, @NotNull @a String str);

    @NotNull
    @f("/clbservice/games/select/live_casino?l=0&platform=4")
    b<JsonObject> x(@NotNull @t("config") String str, @NotNull @t("country") String str2, @NotNull @t("pathname") String str3);

    @NotNull
    @o("/clbservice/player/activebonus")
    b<JsonElement> y(@NotNull @u Map<String, String> map);
}
