package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class b0 extends y {
    @SerializedName("auto_divider")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private List<b> f26826g;
    @SerializedName("auto_divider_start")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private Integer f26827h;

    public b0(b0 b0Var) {
        super(b0Var);
        List<b> list;
        int i10;
        Integer num;
        ArrayList arrayList = null;
        if (b0Var != null) {
            list = b0Var.f26826g;
        } else {
            list = null;
        }
        this.f26826g = list != null ? new ArrayList(list) : arrayList;
        if (b0Var == null || (num = b0Var.f26827h) == null) {
            i10 = 0;
        } else {
            i10 = num.intValue();
        }
        this.f26827h = Integer.valueOf(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0) || !super.equals(obj)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (Intrinsics.a(this.f26826g, b0Var.f26826g) && Intrinsics.a(this.f26827h, b0Var.f26827h)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        List<b> list = this.f26826g;
        int i11 = 0;
        if (list != null) {
            i10 = list.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        Integer num = this.f26827h;
        if (num != null) {
            i11 = num.intValue();
        }
        return i12 + i11;
    }

    public final List<b> n() {
        return this.f26826g;
    }

    public final Integer o() {
        return this.f26827h;
    }
}
