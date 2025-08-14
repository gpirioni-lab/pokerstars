package dc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\t\u0010\u0011¨\u0006\u0017"}, d2 = {"Ldc/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "pageId", "Lorg/json/JSONArray;", "b", "Lorg/json/JSONArray;", "()Lorg/json/JSONArray;", "entryPoints", "c", "engagementAttributes", "<init>", "(Ljava/lang/String;Lorg/json/JSONArray;Lorg/json/JSONArray;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f24927a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONArray f24928b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONArray f24929c;

    public b() {
        this((String) null, (JSONArray) null, (JSONArray) null, 7, (DefaultConstructorMarker) null);
    }

    public b(String str, JSONArray jSONArray, JSONArray jSONArray2) {
        this.f24927a = str;
        this.f24928b = jSONArray;
        this.f24929c = jSONArray2;
    }

    public final JSONArray a() {
        return this.f24929c;
    }

    public final JSONArray b() {
        return this.f24928b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f24927a, bVar.f24927a) && Intrinsics.a(this.f24928b, bVar.f24928b) && Intrinsics.a(this.f24929c, bVar.f24929c);
    }

    public int hashCode() {
        String str = this.f24927a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONArray jSONArray = this.f24928b;
        int hashCode2 = (hashCode + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        JSONArray jSONArray2 = this.f24929c;
        if (jSONArray2 != null) {
            i10 = jSONArray2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "MonitoringParams(pageId=" + this.f24927a + ", entryPoints=" + this.f24928b + ", engagementAttributes=" + this.f24929c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, JSONArray jSONArray, JSONArray jSONArray2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : jSONArray, (i10 & 4) != 0 ? null : jSONArray2);
    }
}
