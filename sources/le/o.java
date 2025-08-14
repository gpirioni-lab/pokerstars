package le;

import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class o {
    @SerializedName("loader")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private z f26966a;
    @SerializedName("md5")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f26967b;

    public o(@NotNull z zVar, String str) {
        this.f26966a = zVar;
        this.f26967b = str;
    }

    @NotNull
    public final z a() {
        return this.f26966a;
    }

    @NotNull
    public final JsonObject b() {
        return w1.L(this.f26966a.a());
    }

    public final String c() {
        return this.f26967b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.a(this.f26966a, oVar.f26966a) && Intrinsics.a(this.f26967b, oVar.f26967b);
    }

    public int hashCode() {
        int hashCode = this.f26966a.hashCode() * 31;
        String str = this.f26967b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        z zVar = this.f26966a;
        String str = this.f26967b;
        return "GameLoaderDoc(loader=" + zVar + ", md5=" + str + ")";
    }
}
