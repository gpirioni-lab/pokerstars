package zn;

import androidx.privacysandbox.ads.adservices.topics.a;
import ao.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0017R\u001a\u0010\u000e\u001a\u00020\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0016"}, d2 = {"Lzn/o;", "Lkotlinx/serialization/json/JsonPrimitive;", "", "toString", "", "other", "", "equals", "", "hashCode", "a", "Z", "c", "()Z", "isString", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "content", "body", "<init>", "(Ljava/lang/Object;Z)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class o extends JsonPrimitive {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f47178a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f47179b;

    public o(@NotNull Object obj, boolean z10) {
        super((DefaultConstructorMarker) null);
        this.f47178a = z10;
        this.f47179b = obj.toString();
    }

    @NotNull
    public String b() {
        return this.f47179b;
    }

    public boolean c() {
        return this.f47178a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(n0.b(o.class), n0.b(obj.getClass()))) {
            return false;
        }
        o oVar = (o) obj;
        if (c() == oVar.c() && Intrinsics.a(b(), oVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (a.a(c()) * 31) + b().hashCode();
    }

    @NotNull
    public String toString() {
        if (!c()) {
            return b();
        }
        StringBuilder sb2 = new StringBuilder();
        w0.c(sb2, b());
        return sb2.toString();
    }
}
