package h5;

import c5.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.g;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lh5/b;", "Lh5/a;", "", "a", "I", "getStatusCode", "()I", "statusCode", "", "Lc5/e;", "b", "Ljava/util/List;", "getHeaders", "()Ljava/util/List;", "headers", "Lokio/g;", "c", "Lokio/g;", "getBody", "()Lokio/g;", "body", "", "message", "", "cause", "<init>", "(ILjava/util/List;Lokio/g;Ljava/lang/String;Ljava/lang/Throwable;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final int f11560a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<e> f11561b;

    /* renamed from: c  reason: collision with root package name */
    private final g f11562c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, List list, g gVar, String str, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, gVar, str, (i11 & 16) != 0 ? null : th2);
    }

    public b(int i10, @NotNull List<e> list, g gVar, @NotNull String str, Throwable th2) {
        super(str, th2);
        this.f11560a = i10;
        this.f11561b = list;
        this.f11562c = gVar;
    }
}
