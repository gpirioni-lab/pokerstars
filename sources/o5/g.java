package o5;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lo5/g;", "Lo5/d;", "", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "cause", "", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "<init>", "(Ljava/lang/Throwable;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class g implements d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f13241a;

    /* renamed from: b  reason: collision with root package name */
    private final String f13242b;

    public g(@NotNull Throwable th2) {
        this.f13241a = th2;
    }

    @NotNull
    public final Throwable a() {
        return this.f13241a;
    }

    public String getId() {
        return this.f13242b;
    }
}
