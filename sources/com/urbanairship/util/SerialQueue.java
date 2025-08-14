package com.urbanairship.util;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.n0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/urbanairship/util/SerialQueue;", "", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "operation", "run", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicLong;", "a", "Ljava/util/concurrent/atomic/AtomicLong;", "nextTaskNumber", "b", "currentTaskNumber", "Lln/y1;", "c", "Lln/y1;", "job", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class SerialQueue {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private AtomicLong f38063a = new AtomicLong(0);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public AtomicLong f38064b = new AtomicLong(0);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public volatile y1 f38065c;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.util.SerialQueue$run$2", f = "SerialQueue.kt", l = {29, 31, 44}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super T>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f38066q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f38067r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ SerialQueue f38068s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ long f38069t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Function1<d<? super T>, Object> f38070u;

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.urbanairship.util.SerialQueue$a$a  reason: collision with other inner class name */
        static final class C0657a extends t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ SerialQueue f38071l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0657a(SerialQueue serialQueue) {
                super(1);
                this.f38071l = serialQueue;
            }

            public final void b(Throwable th2) {
                this.f38071l.f38064b.incrementAndGet();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.urbanairship.util.SerialQueue$run$2$deferred$1", f = "SerialQueue.kt", l = {36}, m = "invokeSuspend")
        static final class b extends l implements Function2<m0, d<? super T>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f38072q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ Function1<d<? super T>, Object> f38073r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Function1<? super d<? super T>, ? extends Object> function1, d<? super b> dVar) {
                super(2, dVar);
                this.f38073r = function1;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new b(this.f38073r, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super T> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f38072q;
                if (i10 == 0) {
                    u.b(obj);
                    Function1<d<? super T>, Object> function1 = this.f38073r;
                    this.f38072q = 1;
                    obj = function1.invoke(this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(SerialQueue serialQueue, long j10, Function1<? super d<? super T>, ? extends Object> function1, d<? super a> dVar) {
            super(2, dVar);
            this.f38068s = serialQueue;
            this.f38069t = j10;
            this.f38070u = function1;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f38068s, this.f38069t, this.f38070u, dVar);
            aVar.f38067r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super T> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x007a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f38066q
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0031
                if (r1 == r4) goto L_0x0028
                if (r1 == r3) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                sk.u.b(r12)
                goto L_0x00a4
            L_0x0016:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x001e:
                java.lang.Object r1 = r11.f38067r
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)
                r12 = r11
                r5 = r1
                goto L_0x003a
            L_0x0028:
                java.lang.Object r1 = r11.f38067r
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r12)
                r12 = r11
                goto L_0x005e
            L_0x0031:
                sk.u.b(r12)
                java.lang.Object r12 = r11.f38067r
                ln.m0 r12 = (ln.m0) r12
                r5 = r12
                r12 = r11
            L_0x003a:
                com.urbanairship.util.SerialQueue r1 = r12.f38068s
                java.util.concurrent.atomic.AtomicLong r1 = r1.f38064b
                long r6 = r1.get()
                long r8 = r12.f38069t
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 == 0) goto L_0x007a
                com.urbanairship.util.SerialQueue r1 = r12.f38068s
                ln.y1 r1 = r1.f38065c
                if (r1 == 0) goto L_0x005f
                r12.f38067r = r5
                r12.f38066q = r4
                java.lang.Object r1 = r1.q0(r12)
                if (r1 != r0) goto L_0x005d
                return r0
            L_0x005d:
                r1 = r5
            L_0x005e:
                r5 = r1
            L_0x005f:
                com.urbanairship.util.SerialQueue r1 = r12.f38068s
                java.util.concurrent.atomic.AtomicLong r1 = r1.f38064b
                long r6 = r1.get()
                long r8 = r12.f38069t
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 == 0) goto L_0x003a
                r12.f38067r = r5
                r12.f38066q = r3
                java.lang.Object r1 = ln.i3.a(r12)
                if (r1 != r0) goto L_0x003a
                return r0
            L_0x007a:
                r6 = 0
                r7 = 0
                com.urbanairship.util.SerialQueue$a$b r8 = new com.urbanairship.util.SerialQueue$a$b
                kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super T>, java.lang.Object> r1 = r12.f38070u
                r3 = 0
                r8.<init>(r1, r3)
                r9 = 3
                r10 = 0
                ln.t0 r1 = ln.k.b(r5, r6, r7, r8, r9, r10)
                com.urbanairship.util.SerialQueue r4 = r12.f38068s
                r4.f38065c = r1
                com.urbanairship.util.SerialQueue$a$a r4 = new com.urbanairship.util.SerialQueue$a$a
                com.urbanairship.util.SerialQueue r5 = r12.f38068s
                r4.<init>(r5)
                r1.V(r4)
                r12.f38067r = r3
                r12.f38066q = r2
                java.lang.Object r12 = r1.L(r12)
                if (r12 != r0) goto L_0x00a4
                return r0
            L_0x00a4:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.util.SerialQueue.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final <T> Object run(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull d<? super T> dVar) {
        return n0.f(new a(this, this.f38063a.getAndIncrement(), function1, (d<? super a>) null), dVar);
    }
}
