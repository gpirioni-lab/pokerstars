package androidx.room;

import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.i;
import ln.j0;
import ln.m0;
import ln.o;
import ln.o0;
import ln.p;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/f;", "", "a", "room-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f6606a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ?\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Landroidx/room/f$a;", "", "R", "Landroidx/room/m0;", "db", "", "inTransaction", "Ljava/util/concurrent/Callable;", "callable", "b", "(Landroidx/room/m0;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "a", "(Landroidx/room/m0;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<init>", "()V", "room-ktx_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"R", "Lln/m0;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 6, 0})
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.CoroutinesRoom$Companion$execute$2", f = "CoroutinesRoom.kt", l = {}, m = "invokeSuspend")
        /* renamed from: androidx.room.f$a$a  reason: collision with other inner class name */
        static final class C0099a extends l implements Function2<m0, d<? super R>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f6607q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ Callable<R> f6608r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0099a(Callable<R> callable, d<? super C0099a> dVar) {
                super(2, dVar);
                this.f6608r = callable;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0099a(this.f6608r, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super R> dVar) {
                return ((C0099a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f6607q == 0) {
                    u.b(obj);
                    return this.f6608r.call();
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "it", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 6, 0})
        static final class b extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ CancellationSignal f6609l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ y1 f6610m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(CancellationSignal cancellationSignal, y1 y1Var) {
                super(1);
                this.f6609l = cancellationSignal;
                this.f6610m = y1Var;
            }

            public final void b(Throwable th2) {
                c3.b.a(this.f6609l);
                y1.a.a(this.f6610m, (CancellationException) null, 1, (Object) null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"R", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 6, 0})
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", f = "CoroutinesRoom.kt", l = {}, m = "invokeSuspend")
        static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f6611q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ Callable<R> f6612r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ o<R> f6613s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(Callable<R> callable, o<? super R> oVar, d<? super c> dVar) {
                super(2, dVar);
                this.f6612r = callable;
                this.f6613s = oVar;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new c(this.f6612r, this.f6613s, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f6611q == 0) {
                    u.b(obj);
                    try {
                        this.f6613s.resumeWith(sk.t.b(this.f6612r.call()));
                    } catch (Throwable th2) {
                        o<R> oVar = this.f6613s;
                        t.a aVar = sk.t.f39789b;
                        oVar.resumeWith(sk.t.b(u.a(th2)));
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <R> Object a(@NotNull m0 m0Var, boolean z10, @NotNull CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull d<? super R> dVar) {
            j0 j0Var;
            j0 j0Var2;
            if (m0Var.isOpen() && m0Var.inTransaction()) {
                return callable.call();
            }
            t0 t0Var = (t0) dVar.getContext().get(t0.f6757b);
            if (t0Var == null) {
                j0Var = null;
            } else {
                j0Var = t0Var.c();
            }
            if (j0Var == null) {
                if (z10) {
                    j0Var2 = g.b(m0Var);
                } else {
                    j0Var2 = g.a(m0Var);
                }
                j0Var = j0Var2;
            }
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            pVar.e(new b(cancellationSignal, k.d(r1.f43825a, j0Var, (o0) null, new c(callable, pVar, (d<? super c>) null), 2, (Object) null)));
            Object z11 = pVar.z();
            if (z11 == d.f()) {
                h.c(dVar);
            }
            return z11;
        }

        public final <R> Object b(@NotNull m0 m0Var, boolean z10, @NotNull Callable<R> callable, @NotNull d<? super R> dVar) {
            j0 j0Var;
            j0 j0Var2;
            if (m0Var.isOpen() && m0Var.inTransaction()) {
                return callable.call();
            }
            t0 t0Var = (t0) dVar.getContext().get(t0.f6757b);
            if (t0Var == null) {
                j0Var = null;
            } else {
                j0Var = t0Var.c();
            }
            if (j0Var == null) {
                if (z10) {
                    j0Var2 = g.b(m0Var);
                } else {
                    j0Var2 = g.a(m0Var);
                }
                j0Var = j0Var2;
            }
            return i.g(j0Var, new C0099a(callable, (d<? super C0099a>) null), dVar);
        }
    }

    public static final <R> Object a(@NotNull m0 m0Var, boolean z10, @NotNull CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull d<? super R> dVar) {
        return f6606a.a(m0Var, z10, cancellationSignal, callable, dVar);
    }

    public static final <R> Object b(@NotNull m0 m0Var, boolean z10, @NotNull Callable<R> callable, @NotNull d<? super R> dVar) {
        return f6606a.b(m0Var, z10, callable, dVar);
    }
}
