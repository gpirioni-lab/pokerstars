package j5;

import cl.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a^\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022.\u0010\b\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"T", "R", "Lon/f;", "Lkotlin/Function3;", "Lon/g;", "Lkotlin/coroutines/d;", "", "", "transform", "a", "(Lon/f;Lcl/n;)Lon/f;", "apollo-runtime"}, k = 2, mv = {1, 5, 1})
public final class g {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H@"}, d2 = {"T", "R", "Lon/g;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.internal.FlowsKt$transformWhile$1", f = "flows.kt", l = {61}, m = "invokeSuspend")
    static final class a extends l implements Function2<on.g<? super R>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f11769q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f11770r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ on.f<T> f11771s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ n<on.g<? super R>, T, d<? super Boolean>, Object> f11772t;

        @Metadata(bv = {}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"j5/g$a$a", "Lon/g;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
        /* renamed from: j5.g$a$a  reason: collision with other inner class name */
        public static final class C0153a implements on.g<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ n f11773a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ on.g f11774b;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @f(c = "com.apollographql.apollo3.internal.FlowsKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "flows.kt", l = {53}, m = "emit")
            /* renamed from: j5.g$a$a$a  reason: collision with other inner class name */
            public static final class C0154a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                Object f11775q;

                /* renamed from: r  reason: collision with root package name */
                /* synthetic */ Object f11776r;

                /* renamed from: s  reason: collision with root package name */
                int f11777s;

                /* renamed from: t  reason: collision with root package name */
                final /* synthetic */ C0153a f11778t;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0154a(C0153a aVar, d dVar) {
                    super(dVar);
                    this.f11778t = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f11776r = obj;
                    this.f11777s |= Integer.MIN_VALUE;
                    return this.f11778t.emit(null, this);
                }
            }

            public C0153a(n nVar, on.g gVar) {
                this.f11773a = nVar;
                this.f11774b = gVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
            /* JADX WARNING: Removed duplicated region for block: B:18:0x0058  */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x005b  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof j5.g.a.C0153a.C0154a
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    j5.g$a$a$a r0 = (j5.g.a.C0153a.C0154a) r0
                    int r1 = r0.f11777s
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f11777s = r1
                    goto L_0x0018
                L_0x0013:
                    j5.g$a$a$a r0 = new j5.g$a$a$a
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.f11776r
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f11777s
                    r3 = 1
                    if (r2 == 0) goto L_0x0035
                    if (r2 != r3) goto L_0x002d
                    java.lang.Object r5 = r0.f11775q
                    j5.g$a$a r5 = (j5.g.a.C0153a) r5
                    sk.u.b(r6)
                    goto L_0x0050
                L_0x002d:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0035:
                    sk.u.b(r6)
                    cl.n r6 = r4.f11773a
                    on.g r2 = r4.f11774b
                    r0.f11775q = r4
                    r0.f11777s = r3
                    r3 = 6
                    kotlin.jvm.internal.q.c(r3)
                    java.lang.Object r6 = r6.invoke(r2, r5, r0)
                    r5 = 7
                    kotlin.jvm.internal.q.c(r5)
                    if (r6 != r1) goto L_0x004f
                    return r1
                L_0x004f:
                    r5 = r4
                L_0x0050:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r6 = r6.booleanValue()
                    if (r6 == 0) goto L_0x005b
                    kotlin.Unit r5 = kotlin.Unit.f39065a
                    return r5
                L_0x005b:
                    j5.a r6 = new j5.a
                    r6.<init>(r5)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: j5.g.a.C0153a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        public static final class b<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ C0153a f11779a;

            public b(C0153a aVar) {
                this.f11779a = aVar;
            }

            public final Object emit(T t10, @NotNull d<? super Unit> dVar) {
                Object emit = this.f11779a.emit(t10, dVar);
                return emit == d.f() ? emit : Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(on.f<? extends T> fVar, n<? super on.g<? super R>, ? super T, ? super d<? super Boolean>, ? extends Object> nVar, d<? super a> dVar) {
            super(2, dVar);
            this.f11771s = fVar;
            this.f11772t = nVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f11771s, this.f11772t, dVar);
            aVar.f11770r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull on.g<? super R> gVar, d<? super Unit> dVar) {
            return ((a) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            C0153a aVar;
            Object f10 = d.f();
            int i10 = this.f11769q;
            if (i10 == 0) {
                u.b(obj);
                on.f<T> fVar = this.f11771s;
                C0153a aVar2 = new C0153a(this.f11772t, (on.g) this.f11770r);
                try {
                    b bVar = new b(aVar2);
                    this.f11770r = aVar2;
                    this.f11769q = 1;
                    if (fVar.collect(bVar, this) == f10) {
                        return f10;
                    }
                } catch (a e10) {
                    e = e10;
                    aVar = aVar2;
                    e.a(aVar);
                    return Unit.f39065a;
                }
            } else if (i10 == 1) {
                aVar = (C0153a) this.f11770r;
                try {
                    u.b(obj);
                } catch (a e11) {
                    e = e11;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <T, R> on.f<R> a(@NotNull on.f<? extends T> fVar, @NotNull n<? super on.g<? super R>, ? super T, ? super d<? super Boolean>, ? extends Object> nVar) {
        return h.z(new a(fVar, nVar, (d<? super a>) null));
    }
}
