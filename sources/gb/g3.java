package gb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0016"}, d2 = {"Lgb/g3;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getField", "()Ljava/lang/String;", "field", "b", "type", "c", "userId", "d", "role", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class g3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f25641a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f25642b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f25643c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f25644d;

    public g3(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        this.f25641a = str;
        this.f25642b = str2;
        this.f25643c = str3;
        this.f25644d = str4;
    }

    @NotNull
    public final String a() {
        return this.f25644d;
    }

    @NotNull
    public final String b() {
        return this.f25642b;
    }

    @NotNull
    public final String c() {
        return this.f25643c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return Intrinsics.a(this.f25641a, g3Var.f25641a) && Intrinsics.a(this.f25642b, g3Var.f25642b) && Intrinsics.a(this.f25643c, g3Var.f25643c) && Intrinsics.a(this.f25644d, g3Var.f25644d);
    }

    public int hashCode() {
        return (((((this.f25641a.hashCode() * 31) + this.f25642b.hashCode()) * 31) + this.f25643c.hashCode()) * 31) + this.f25644d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationField(field=" + this.f25641a + ", type=" + this.f25642b + ", userId=" + this.f25643c + ", role=" + this.f25644d + ')';
    }
}
