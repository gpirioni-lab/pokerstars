package a5;

import b5.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.j0;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0018\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"La5/c;", "Lb5/o$c;", "Lln/j0;", "c", "Lln/j0;", "e", "()Lln/j0;", "dispatcher", "Lln/m0;", "d", "Lln/m0;", "()Lln/m0;", "coroutineScope", "Lb5/o$d;", "getKey", "()Lb5/o$d;", "key", "<init>", "(Lln/j0;Lln/m0;)V", "a", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class c implements o.c {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f367e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final j0 f368c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m0 f369d;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"La5/c$a;", "Lb5/o$d;", "La5/c;", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a implements o.d<c> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull j0 j0Var, @NotNull m0 m0Var) {
        this.f368c = j0Var;
        this.f369d = m0Var;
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

    @NotNull
    public final m0 d() {
        return this.f369d;
    }

    @NotNull
    public final j0 e() {
        return this.f368c;
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super o.c, ? extends R> function2) {
        return o.c.a.a(this, r10, function2);
    }

    @NotNull
    public o.d<?> getKey() {
        return f367e;
    }
}
