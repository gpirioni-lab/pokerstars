package m5;

import b5.o;
import c5.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB/\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lm5/d;", "Lb5/o$c;", "", "c", "J", "getStartMillis", "()J", "startMillis", "d", "getEndMillis", "endMillis", "", "e", "I", "getStatusCode", "()I", "statusCode", "", "Lc5/e;", "f", "Ljava/util/List;", "getHeaders", "()Ljava/util/List;", "headers", "Lb5/o$d;", "getKey", "()Lb5/o$d;", "key", "<init>", "(JJILjava/util/List;)V", "g", "a", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class d implements o.c {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f12367g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final long f12368c;

    /* renamed from: d  reason: collision with root package name */
    private final long f12369d;

    /* renamed from: e  reason: collision with root package name */
    private final int f12370e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<e> f12371f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lm5/d$a;", "Lb5/o$d;", "Lm5/d;", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a implements o.d<d> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(long j10, long j11, int i10, @NotNull List<e> list) {
        this.f12368c = j10;
        this.f12369d = j11;
        this.f12370e = i10;
        this.f12371f = list;
    }

    public <E extends o.c> E a(@NotNull o.d<E> dVar) {
        return o.c.a.b(this, dVar);
    }

    @NotNull
    public o b(@NotNull o oVar) {
        return o.c.a.d(this, oVar);
    }

    @NotNull
    public o c(@NotNull o.d<?> dVar) {
        return o.c.a.c(this, dVar);
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super o.c, ? extends R> function2) {
        return o.c.a.a(this, r10, function2);
    }

    @NotNull
    public o.d<?> getKey() {
        return f12367g;
    }
}
