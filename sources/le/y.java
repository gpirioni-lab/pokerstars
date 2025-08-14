package le;

import ag.g;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public abstract class y {
    @SerializedName("uuid")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f27037a;
    @SerializedName("items")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private List<? extends a0> f27038b = r.j();
    @SerializedName("style")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private String f27039c;
    @SerializedName("visibility")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private JsonElement f27040d;
    @SerializedName("detail")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private n f27041e;
    @SerializedName("title")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private String f27042f;

    public y() {
    }

    public final n a() {
        return this.f27041e;
    }

    public final List<a0> b() {
        return this.f27038b;
    }

    public final String c() {
        return this.f27039c;
    }

    public final String d() {
        return this.f27042f;
    }

    public final long e() {
        return (long) hashCode();
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        y yVar = (y) obj;
        if (Intrinsics.a(this.f27037a, yVar.f27037a) && Intrinsics.a(this.f27038b, yVar.f27038b) && Intrinsics.a(this.f27039c, yVar.f27039c) && Intrinsics.a(this.f27040d, yVar.f27040d) && Intrinsics.a(this.f27041e, yVar.f27041e) && Intrinsics.a(this.f27042f, yVar.f27042f)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f27037a;
    }

    public final boolean g() {
        return g.c(this.f27040d, false, 2, (Object) null);
    }

    public final void h(n nVar) {
        this.f27041e = nVar;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.f27037a;
        int i15 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i16 = i10 * 31;
        List<? extends a0> list = this.f27038b;
        if (list != null) {
            i11 = list.hashCode();
        } else {
            i11 = 0;
        }
        int i17 = (i16 + i11) * 31;
        String str2 = this.f27039c;
        if (str2 != null) {
            i12 = str2.hashCode();
        } else {
            i12 = 0;
        }
        int i18 = (i17 + i12) * 31;
        JsonElement jsonElement = this.f27040d;
        if (jsonElement != null) {
            i13 = jsonElement.hashCode();
        } else {
            i13 = 0;
        }
        int i19 = (i18 + i13) * 31;
        n nVar = this.f27041e;
        if (nVar != null) {
            i14 = nVar.hashCode();
        } else {
            i14 = 0;
        }
        int i20 = (i19 + i14) * 31;
        String str3 = this.f27042f;
        if (str3 != null) {
            i15 = str3.hashCode();
        }
        return i20 + i15;
    }

    public final void i(List<? extends a0> list) {
        this.f27038b = list;
    }

    public final void j(String str) {
        this.f27039c = str;
    }

    public final void k(String str) {
        this.f27042f = str;
    }

    public final void l(String str) {
        this.f27037a = str;
    }

    public final void m(boolean z10) {
        this.f27040d = new JsonPrimitive(Boolean.valueOf(z10));
    }

    public y(b0 b0Var) {
        n a10;
        List<a0> j10;
        String str = null;
        this.f27039c = b0Var != null ? b0Var.c() : null;
        m(b0Var != null ? b0Var.g() : false);
        this.f27037a = b0Var != null ? b0Var.f() : null;
        this.f27038b = new ArrayList((b0Var == null || (j10 = b0Var.b()) == null) ? r.j() : j10);
        if (!(b0Var == null || (a10 = b0Var.a()) == null)) {
            this.f27041e = (n) w1.g(a10, n.class);
        }
        this.f27042f = b0Var != null ? b0Var.d() : str;
    }
}
