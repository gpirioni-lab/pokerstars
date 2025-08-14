package a2;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import nn.g;
import nn.h;
import nn.n;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00040\u0018\u0012\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00040\u000b\u0012\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR3\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"La2/l;", "T", "", "msg", "", "e", "(Ljava/lang/Object;)V", "Lln/m0;", "a", "Lln/m0;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "b", "Lkotlin/jvm/functions/Function2;", "consumeMessage", "Lnn/d;", "c", "Lnn/d;", "messageQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "remainingMessages", "Lkotlin/Function1;", "", "onComplete", "onUndeliveredElement", "<init>", "(Lln/m0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class l<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m0 f151a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function2<T, d<? super Unit>, Object> f152b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final nn.d<T> f153c = g.b(Integer.MAX_VALUE, (nn.a) null, (Function1) null, 6, (Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final AtomicInteger f154d = new AtomicInteger(0);

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"T", "", "ex", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function1<Throwable, Unit> f155l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ l<T> f156m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ Function2<T, Throwable, Unit> f157n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function1<? super Throwable, Unit> function1, l<T> lVar, Function2<? super T, ? super Throwable, Unit> function2) {
            super(1);
            this.f155l = function1;
            this.f156m = lVar;
            this.f157n = function2;
        }

        public final void b(Throwable th2) {
            Unit unit;
            this.f155l.invoke(th2);
            this.f156m.f153c.s(th2);
            do {
                Object f10 = h.f(this.f156m.f153c.n());
                if (f10 == null) {
                    unit = null;
                    continue;
                } else {
                    this.f157n.invoke(f10, th2);
                    unit = Unit.f39065a;
                    continue;
                }
            } while (unit != null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {122, 122}, m = "invokeSuspend")
    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f158q;

        /* renamed from: r  reason: collision with root package name */
        int f159r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ l<T> f160s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l<T> lVar, d<? super b> dVar) {
            super(2, dVar);
            this.f160s = lVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f160s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:21:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f159r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0026
                if (r1 == r3) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                sk.u.b(r8)
                r8 = r7
                goto L_0x006e
            L_0x0013:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x001b:
                java.lang.Object r1 = r7.f158q
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                sk.u.b(r8)
                r4 = r1
                r1 = r0
                r0 = r7
                goto L_0x0060
            L_0x0026:
                sk.u.b(r8)
                a2.l<T> r8 = r7.f160s
                java.util.concurrent.atomic.AtomicInteger r8 = r8.f154d
                int r8 = r8.get()
                if (r8 <= 0) goto L_0x0037
                r8 = 1
                goto L_0x0038
            L_0x0037:
                r8 = 0
            L_0x0038:
                if (r8 == 0) goto L_0x007d
                r8 = r7
            L_0x003b:
                a2.l<T> r1 = r8.f160s
                ln.m0 r1 = r1.f151a
                ln.n0.g(r1)
                a2.l<T> r1 = r8.f160s
                kotlin.jvm.functions.Function2 r1 = r1.f152b
                a2.l<T> r4 = r8.f160s
                nn.d r4 = r4.f153c
                r8.f158q = r1
                r8.f159r = r3
                java.lang.Object r4 = r4.c(r8)
                if (r4 != r0) goto L_0x005b
                return r0
            L_0x005b:
                r6 = r0
                r0 = r8
                r8 = r4
                r4 = r1
                r1 = r6
            L_0x0060:
                r5 = 0
                r0.f158q = r5
                r0.f159r = r2
                java.lang.Object r8 = r4.invoke(r8, r0)
                if (r8 != r1) goto L_0x006c
                return r1
            L_0x006c:
                r8 = r0
                r0 = r1
            L_0x006e:
                a2.l<T> r1 = r8.f160s
                java.util.concurrent.atomic.AtomicInteger r1 = r1.f154d
                int r1 = r1.decrementAndGet()
                if (r1 != 0) goto L_0x003b
                kotlin.Unit r8 = kotlin.Unit.f39065a
                return r8
            L_0x007d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: a2.l.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public l(@NotNull m0 m0Var, @NotNull Function1<? super Throwable, Unit> function1, @NotNull Function2<? super T, ? super Throwable, Unit> function2, @NotNull Function2<? super T, ? super d<? super Unit>, ? extends Object> function22) {
        this.f151a = m0Var;
        this.f152b = function22;
        y1 y1Var = (y1) m0Var.W().get(y1.f43843c0);
        if (y1Var != null) {
            y1Var.V(new a(function1, this, function2));
        }
    }

    public final void e(T t10) {
        Object k10 = this.f153c.k(t10);
        if (k10 instanceof h.a) {
            Throwable e10 = h.e(k10);
            if (e10 == null) {
                e10 = new n("Channel was closed normally");
            }
            throw e10;
        } else if (!h.i(k10)) {
            throw new IllegalStateException("Check failed.".toString());
        } else if (this.f154d.getAndIncrement() == 0) {
            y1 unused = k.d(this.f151a, (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
        }
    }
}
