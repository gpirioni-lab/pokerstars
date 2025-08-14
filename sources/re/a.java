package re;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a {
    @SerializedName("key")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f27852a;
    @SerializedName("wizardType")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final Integer f27853b;
    @SerializedName("wizardFilterTypeToCount")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final Integer f27854c;
    @SerializedName("wizardValues")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f27855d;

    public a() {
        this((String) null, (Integer) null, (Integer) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public a(String str, Integer num, Integer num2, List<String> list) {
        this.f27852a = str;
        this.f27853b = num;
        this.f27854c = num2;
        this.f27855d = list;
    }

    public final Integer a() {
        return this.f27854c;
    }

    public final String b() {
        return this.f27852a;
    }

    public final Integer c() {
        return this.f27853b;
    }

    public final List<String> d() {
        return this.f27855d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f27852a, aVar.f27852a) && Intrinsics.a(this.f27853b, aVar.f27853b) && Intrinsics.a(this.f27854c, aVar.f27854c) && Intrinsics.a(this.f27855d, aVar.f27855d);
    }

    public int hashCode() {
        String str = this.f27852a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f27853b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f27854c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.f27855d;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f27852a;
        Integer num = this.f27853b;
        Integer num2 = this.f27854c;
        List<String> list = this.f27855d;
        return "WizardData(key=" + str + ", type=" + num + ", filterTypeToCount=" + num2 + ", values=" + list + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, Integer num, Integer num2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : list);
    }
}
