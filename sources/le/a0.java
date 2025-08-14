package le;

import androidx.privacysandbox.ads.adservices.topics.a;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class a0 extends y {
    @SerializedName("titles")
    @NotNull
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f26812g = new ArrayList();
    @SerializedName("variant")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private String f26813h;
    @SerializedName("subtitle")
    @Expose

    /* renamed from: i  reason: collision with root package name */
    private final String f26814i;
    @SerializedName("icon")
    @Expose

    /* renamed from: j  reason: collision with root package name */
    private final r f26815j;
    @SerializedName("action")
    @Expose

    /* renamed from: k  reason: collision with root package name */
    private JsonObject f26816k;
    @SerializedName("custom")
    @Expose

    /* renamed from: l  reason: collision with root package name */
    private final j f26817l;
    @SerializedName("hasVersion")
    @Expose

    /* renamed from: m  reason: collision with root package name */
    private final boolean f26818m;
    @SerializedName("hasBack")
    @Expose

    /* renamed from: n  reason: collision with root package name */
    private final boolean f26819n;
    @SerializedName("data")
    @NotNull
    @Expose

    /* renamed from: o  reason: collision with root package name */
    private final List<Object> f26820o = new ArrayList();
    @SerializedName("extras")
    @Expose

    /* renamed from: p  reason: collision with root package name */
    private JsonObject f26821p;
    @SerializedName("mosaicRules")
    @Expose

    /* renamed from: q  reason: collision with root package name */
    private final JsonArray f26822q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f26823r;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0) || !super.equals(obj)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (Intrinsics.a(this.f26812g, a0Var.f26812g) && Intrinsics.a(this.f26813h, a0Var.f26813h) && Intrinsics.a(this.f26814i, a0Var.f26814i) && Intrinsics.a(this.f26815j, a0Var.f26815j) && Intrinsics.a(this.f26816k, a0Var.f26816k) && Intrinsics.a(this.f26817l, a0Var.f26817l) && Intrinsics.a(this.f26820o, a0Var.f26820o) && Intrinsics.a(this.f26821p, a0Var.f26821p) && Intrinsics.a(this.f26822q, a0Var.f26822q) && this.f26823r == a0Var.f26823r) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int hashCode = ((super.hashCode() * 31) + this.f26812g.hashCode()) * 31;
        String str = this.f26813h;
        int i16 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i17 = (hashCode + i10) * 31;
        String str2 = this.f26814i;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i18 = (i17 + i11) * 31;
        r rVar = this.f26815j;
        if (rVar != null) {
            i12 = rVar.hashCode();
        } else {
            i12 = 0;
        }
        int i19 = (i18 + i12) * 31;
        JsonObject jsonObject = this.f26816k;
        if (jsonObject != null) {
            i13 = jsonObject.hashCode();
        } else {
            i13 = 0;
        }
        int i20 = (i19 + i13) * 31;
        j jVar = this.f26817l;
        if (jVar != null) {
            i14 = jVar.hashCode();
        } else {
            i14 = 0;
        }
        int a10 = (((((((i20 + i14) * 31) + a.a(this.f26818m)) * 31) + a.a(this.f26819n)) * 31) + this.f26820o.hashCode()) * 31;
        JsonObject jsonObject2 = this.f26821p;
        if (jsonObject2 != null) {
            i15 = jsonObject2.hashCode();
        } else {
            i15 = 0;
        }
        int i21 = (a10 + i15) * 31;
        JsonArray jsonArray = this.f26822q;
        if (jsonArray != null) {
            i16 = jsonArray.hashCode();
        }
        return ((i21 + i16) * 31) + a.a(this.f26823r);
    }

    public final JsonObject n() {
        return this.f26816k;
    }

    public final j o() {
        return this.f26817l;
    }

    public final JsonObject p() {
        return this.f26821p;
    }

    public final boolean q() {
        return this.f26819n;
    }

    public final boolean r() {
        return this.f26818m;
    }

    public final r s() {
        return this.f26815j;
    }

    public final JsonArray t() {
        return this.f26822q;
    }

    public final String u() {
        return this.f26814i;
    }

    public final String v() {
        return this.f26813h;
    }

    public final boolean w() {
        return this.f26823r;
    }

    public final void x(JsonObject jsonObject) {
        this.f26816k = jsonObject;
    }

    public final void y(boolean z10) {
        this.f26823r = z10;
    }

    public final void z(String str) {
        this.f26813h = str;
    }
}
