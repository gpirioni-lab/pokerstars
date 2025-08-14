package pe;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

public final class b {
    @SerializedName("visibility")

    /* renamed from: a  reason: collision with root package name */
    private JsonElement f27702a;
    @SerializedName("title")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f27703b = "";
    @SerializedName("style")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f27704c = "";
    @SerializedName("icon")
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f27705d = "";
    @SerializedName("catId")
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f27706e = "";
    @SerializedName("filter")
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f27707f = "";
    @SerializedName("pageId")
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private String f27708g = "";

    @NotNull
    public final String a() {
        return this.f27706e;
    }

    @NotNull
    public final String b() {
        return this.f27707f;
    }

    @NotNull
    public final String c() {
        return this.f27708g;
    }

    @NotNull
    public final String d() {
        return this.f27705d;
    }

    @NotNull
    public final String e() {
        return this.f27704c;
    }

    @NotNull
    public final String f() {
        return this.f27703b;
    }

    public final JsonElement g() {
        return this.f27702a;
    }
}
