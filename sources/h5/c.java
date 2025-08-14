package h5;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lh5/c;", "Lh5/a;", "", "a", "Ljava/lang/Object;", "getPlatformCause", "()Ljava/lang/Object;", "platformCause", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f11563a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : obj);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(String str, Object obj) {
        super(str, obj instanceof Throwable ? (Throwable) obj : null);
        this.f11563a = obj;
    }
}
