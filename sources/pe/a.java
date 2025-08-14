package pe;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

public final class a {
    @SerializedName("visibility")

    /* renamed from: a  reason: collision with root package name */
    private JsonElement f27698a;
    @SerializedName("style")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f27699b = "";
    @SerializedName("data")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private C0416a f27700c = new C0416a();

    /* renamed from: pe.a$a  reason: collision with other inner class name */
    public static final class C0416a {
        @SerializedName("zone")
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f27701a = "";

        @NotNull
        public final String a() {
            return this.f27701a;
        }
    }

    @NotNull
    public final C0416a a() {
        return this.f27700c;
    }

    @NotNull
    public final String b() {
        return this.f27699b;
    }

    public final JsonElement c() {
        return this.f27698a;
    }
}
