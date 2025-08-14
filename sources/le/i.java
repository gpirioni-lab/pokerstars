package le;

import android.content.Context;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.t0;
import we.v;

public final class i implements Comparable<i> {
    @SerializedName("iso-code")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26887a;
    @SerializedName("provinces")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f26888b;

    public i(@NotNull String str, Map<String, String> map) {
        this.f26887a = str;
        this.f26888b = map;
    }

    /* renamed from: a */
    public int compareTo(@NotNull i iVar) {
        return v.f28792a.a(this.f26887a, iVar.f26887a);
    }

    @NotNull
    public final String c() {
        return this.f26887a;
    }

    @NotNull
    public final String d(@NotNull Context context) {
        return new Locale(t0.f28787a.a(context).getLanguage(), this.f26887a).getDisplayCountry();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f26887a, iVar.f26887a) && Intrinsics.a(this.f26888b, iVar.f26888b);
    }

    public final void g(@NotNull String str) {
        this.f26887a = str;
    }

    public int hashCode() {
        int hashCode = this.f26887a.hashCode() * 31;
        Map<String, String> map = this.f26888b;
        return hashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.f26887a;
        Map<String, String> map = this.f26888b;
        return "Country(isoCode=" + str + ", provinces=" + map + ")";
    }

    public i(@NotNull String str) {
        this(str, (Map<String, String>) null);
    }
}
