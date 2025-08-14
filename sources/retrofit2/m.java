package retrofit2;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.o;
import ln.p;
import org.jetbrains.annotations.NotNull;
import sk.j;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00060\bj\u0002`\tH@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"", "T", "Lretrofit2/b;", "a", "(Lretrofit2/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "b", "Lretrofit2/u;", "c", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "d", "(Ljava/lang/Exception;Lkotlin/coroutines/d;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {1, 4, 0})
public final class m {

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "", "it", "", "b", "(Ljava/lang/Throwable;)V", "retrofit2/KotlinExtensions$await$2$1"}, k = 3, mv = {1, 4, 0})
    static final class a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f45972l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b bVar) {
            super(1);
            this.f45972l = bVar;
        }

        public final void b(Throwable th2) {
            this.f45972l.cancel();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "", "it", "", "b", "(Ljava/lang/Throwable;)V", "retrofit2/KotlinExtensions$await$4$1"}, k = 3, mv = {1, 4, 0})
    static final class b extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f45973l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(b bVar) {
            super(1);
            this.f45973l = bVar;
        }

        public final void b(Throwable th2) {
            this.f45973l.cancel();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/m$c", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/u;", "response", "", "onResponse", "", "t", "onFailure", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class c implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f45974a;

        c(o oVar) {
            this.f45974a = oVar;
        }

        public void onFailure(@NotNull b<T> bVar, @NotNull Throwable th2) {
            o oVar = this.f45974a;
            t.a aVar = sk.t.f39789b;
            oVar.resumeWith(sk.t.b(u.a(th2)));
        }

        public void onResponse(@NotNull b<T> bVar, @NotNull u<T> uVar) {
            if (uVar.f()) {
                T a10 = uVar.a();
                if (a10 == null) {
                    Object tag = bVar.request().tag(l.class);
                    if (tag == null) {
                        Intrinsics.j();
                    }
                    Method a11 = ((l) tag).a();
                    j jVar = new j("Response from " + a11.getDeclaringClass().getName() + '.' + a11.getName() + " was null but response body type was declared as non-null");
                    o oVar = this.f45974a;
                    t.a aVar = sk.t.f39789b;
                    oVar.resumeWith(sk.t.b(u.a(jVar)));
                    return;
                }
                this.f45974a.resumeWith(sk.t.b(a10));
                return;
            }
            o oVar2 = this.f45974a;
            j jVar2 = new j(uVar);
            t.a aVar2 = sk.t.f39789b;
            oVar2.resumeWith(sk.t.b(u.a(jVar2)));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J(\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016J \u0010\n\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/m$d", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/u;", "response", "", "onResponse", "", "t", "onFailure", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class d implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f45975a;

        d(o oVar) {
            this.f45975a = oVar;
        }

        public void onFailure(@NotNull b<T> bVar, @NotNull Throwable th2) {
            o oVar = this.f45975a;
            t.a aVar = sk.t.f39789b;
            oVar.resumeWith(sk.t.b(u.a(th2)));
        }

        public void onResponse(@NotNull b<T> bVar, @NotNull u<T> uVar) {
            if (uVar.f()) {
                this.f45975a.resumeWith(sk.t.b(uVar.a()));
                return;
            }
            o oVar = this.f45975a;
            j jVar = new j(uVar);
            t.a aVar = sk.t.f39789b;
            oVar.resumeWith(sk.t.b(u.a(jVar)));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "L;", "it", "", "invoke", "(L;)V", "kotlin/Throwable", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class e extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b f45976l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(b bVar) {
            super(1);
            this.f45976l = bVar;
        }

        public final void b(Throwable th2) {
            this.f45976l.cancel();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/m$f", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/u;", "response", "", "onResponse", "", "t", "onFailure", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class f implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f45977a;

        f(o oVar) {
            this.f45977a = oVar;
        }

        public void onFailure(@NotNull b<T> bVar, @NotNull Throwable th2) {
            o oVar = this.f45977a;
            t.a aVar = sk.t.f39789b;
            oVar.resumeWith(sk.t.b(u.a(th2)));
        }

        public void onResponse(@NotNull b<T> bVar, @NotNull u<T> uVar) {
            this.f45977a.resumeWith(sk.t.b(uVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "retrofit2/KotlinExtensions$suspendAndThrow$2$1"}, k = 3, mv = {1, 1, 15})
    static final class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlin.coroutines.d f45978a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Exception f45979b;

        g(kotlin.coroutines.d dVar, Exception exc) {
            this.f45978a = dVar;
            this.f45979b = exc;
        }

        public final void run() {
            kotlin.coroutines.d d10 = c.d(this.f45978a);
            Exception exc = this.f45979b;
            t.a aVar = sk.t.f39789b;
            d10.resumeWith(sk.t.b(u.a(exc)));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00060\u0000j\u0002`\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/coroutines/d;", "", "continuation", "", "suspendAndThrow"}, k = 3, mv = {1, 4, 0})
    @kotlin.coroutines.jvm.internal.f(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f45980q;

        /* renamed from: r  reason: collision with root package name */
        int f45981r;

        /* renamed from: s  reason: collision with root package name */
        Object f45982s;

        h(kotlin.coroutines.d dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f45980q = obj;
            this.f45981r |= Integer.MIN_VALUE;
            return m.d((Exception) null, this);
        }
    }

    public static final <T> Object a(@NotNull b<T> bVar, @NotNull kotlin.coroutines.d<? super T> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.e(new a(bVar));
        bVar.enqueue(new c(pVar));
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return z10;
    }

    public static final <T> Object b(@NotNull b<T> bVar, @NotNull kotlin.coroutines.d<? super T> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.e(new b(bVar));
        bVar.enqueue(new d(pVar));
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return z10;
    }

    public static final <T> Object c(@NotNull b<T> bVar, @NotNull kotlin.coroutines.d<? super u<T>> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.e(new e(bVar));
        bVar.enqueue(new f(pVar));
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object d(@org.jetbrains.annotations.NotNull java.lang.Exception r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<?> r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.m.h
            if (r0 == 0) goto L_0x0013
            r0 = r5
            retrofit2.m$h r0 = (retrofit2.m.h) r0
            int r1 = r0.f45981r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f45981r = r1
            goto L_0x0018
        L_0x0013:
            retrofit2.m$h r0 = new retrofit2.m$h
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.f45980q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f45981r
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.f45982s
            java.lang.Exception r4 = (java.lang.Exception) r4
            sk.u.b(r5)
            goto L_0x005c
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            sk.u.b(r5)
            r0.f45982s = r4
            r0.f45981r = r3
            ln.j0 r5 = ln.c1.a()
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            retrofit2.m$g r3 = new retrofit2.m$g
            r3.<init>(r0, r4)
            r5.X0(r2, r3)
            java.lang.Object r4 = vk.d.f()
            java.lang.Object r5 = vk.d.f()
            if (r4 != r5) goto L_0x0059
            kotlin.coroutines.jvm.internal.h.c(r0)
        L_0x0059:
            if (r4 != r1) goto L_0x005c
            return r1
        L_0x005c:
            kotlin.Unit r4 = kotlin.Unit.f39065a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.m.d(java.lang.Exception, kotlin.coroutines.d):java.lang.Object");
    }
}
