package bc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\b\u0010\u0006¨\u0006\f"}, d2 = {"Lbc/c;", "", "", "toString", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "consumerId", "b", "issuer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f20597a;

    /* renamed from: b  reason: collision with root package name */
    private final String f20598b;

    public c() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public c(String str, String str2) {
        this.f20597a = str;
        this.f20598b = str2;
    }

    public final String a() {
        return this.f20597a;
    }

    public final String b() {
        return this.f20598b;
    }

    @NotNull
    public String toString() {
        return "{consumerId=" + this.f20597a + ", issuer=" + this.f20598b + '}';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }
}
