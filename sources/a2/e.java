package a2;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"La2/e;", "T", "", "a", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class e<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f130a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\t\u001a\u00020\b\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJL\u0010\r\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"La2/e$a;", "", "T", "", "La2/d;", "migrations", "La2/i;", "api", "", "c", "(Ljava/util/List;La2/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "<init>", "()V", "datastore-core"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H@"}, d2 = {"T", "La2/i;", "api", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
        /* renamed from: a2.e$a$a  reason: collision with other inner class name */
        static final class C0000a extends l implements Function2<i<T>, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f131q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f132r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ List<d<T>> f133s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0000a(List<? extends d<T>> list, d<? super C0000a> dVar) {
                super(2, dVar);
                this.f133s = list;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0000a aVar = new C0000a(this.f133s, dVar);
                aVar.f132r = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f131q;
                if (i10 == 0) {
                    u.b(obj);
                    a aVar = e.f130a;
                    List<d<T>> list = this.f133s;
                    this.f131q = 1;
                    if (aVar.c(list, (i) this.f132r, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }

            /* renamed from: l */
            public final Object invoke(@NotNull i<T> iVar, d<? super Unit> dVar) {
                return ((C0000a) create(iVar, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
        static final class b<T> extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            Object f134q;

            /* renamed from: r  reason: collision with root package name */
            Object f135r;

            /* renamed from: s  reason: collision with root package name */
            /* synthetic */ Object f136s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ a f137t;

            /* renamed from: u  reason: collision with root package name */
            int f138u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(a aVar, d<? super b> dVar) {
                super(dVar);
                this.f137t = aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f136s = obj;
                this.f138u |= Integer.MIN_VALUE;
                return this.f137t.c((List) null, (i) null, this);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0001H@"}, d2 = {"T", "startingData", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
        static final class c extends l implements Function2<T, d<? super T>, Object> {

            /* renamed from: q  reason: collision with root package name */
            Object f139q;

            /* renamed from: r  reason: collision with root package name */
            Object f140r;

            /* renamed from: s  reason: collision with root package name */
            Object f141s;

            /* renamed from: t  reason: collision with root package name */
            int f142t;

            /* renamed from: u  reason: collision with root package name */
            /* synthetic */ Object f143u;

            /* renamed from: v  reason: collision with root package name */
            final /* synthetic */ List<d<T>> f144v;

            /* renamed from: w  reason: collision with root package name */
            final /* synthetic */ List<Function1<d<? super Unit>, Object>> f145w;

            @Metadata(bv = {}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000H@"}, d2 = {"T", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
            @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
            /* renamed from: a2.e$a$c$a  reason: collision with other inner class name */
            static final class C0001a extends l implements Function1<d<? super Unit>, Object> {

                /* renamed from: q  reason: collision with root package name */
                int f146q;

                /* renamed from: r  reason: collision with root package name */
                final /* synthetic */ d<T> f147r;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0001a(d<T> dVar, d<? super C0001a> dVar2) {
                    super(1, dVar2);
                    this.f147r = dVar;
                }

                @NotNull
                public final d<Unit> create(@NotNull d<?> dVar) {
                    return new C0001a(this.f147r, dVar);
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    Object f10 = d.f();
                    int i10 = this.f146q;
                    if (i10 == 0) {
                        u.b(obj);
                        d<T> dVar = this.f147r;
                        this.f146q = 1;
                        if (dVar.b(this) == f10) {
                            return f10;
                        }
                    } else if (i10 == 1) {
                        u.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.f39065a;
                }

                /* renamed from: l */
                public final Object invoke(d<? super Unit> dVar) {
                    return ((C0001a) create(dVar)).invokeSuspend(Unit.f39065a);
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(List<? extends d<T>> list, List<Function1<d<? super Unit>, Object>> list2, d<? super c> dVar) {
                super(2, dVar);
                this.f144v = list;
                this.f145w = list2;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                c cVar = new c(this.f144v, this.f145w, dVar);
                cVar.f143u = obj;
                return cVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:11:0x004e  */
            /* JADX WARNING: Removed duplicated region for block: B:17:0x0072  */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = vk.d.f()
                    int r1 = r10.f142t
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L_0x003a
                    if (r1 == r3) goto L_0x0024
                    if (r1 != r2) goto L_0x001c
                    java.lang.Object r1 = r10.f139q
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r10.f143u
                    java.util.List r4 = (java.util.List) r4
                    sk.u.b(r11)
                    r7 = r10
                    goto L_0x008c
                L_0x001c:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L_0x0024:
                    java.lang.Object r1 = r10.f141s
                    java.lang.Object r4 = r10.f140r
                    a2.d r4 = (a2.d) r4
                    java.lang.Object r5 = r10.f139q
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r10.f143u
                    java.util.List r6 = (java.util.List) r6
                    sk.u.b(r11)
                    r7 = r10
                    r9 = r6
                    r6 = r4
                    r4 = r9
                    goto L_0x006a
                L_0x003a:
                    sk.u.b(r11)
                    java.lang.Object r11 = r10.f143u
                    java.util.List<a2.d<T>> r1 = r10.f144v
                    java.util.List<kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super kotlin.Unit>, java.lang.Object>> r4 = r10.f145w
                    java.util.Iterator r1 = r1.iterator()
                    r5 = r10
                L_0x0048:
                    boolean r6 = r1.hasNext()
                    if (r6 == 0) goto L_0x0091
                    java.lang.Object r6 = r1.next()
                    a2.d r6 = (a2.d) r6
                    r5.f143u = r4
                    r5.f139q = r1
                    r5.f140r = r6
                    r5.f141s = r11
                    r5.f142t = r3
                    java.lang.Object r7 = r6.a(r11, r5)
                    if (r7 != r0) goto L_0x0065
                    return r0
                L_0x0065:
                    r9 = r1
                    r1 = r11
                    r11 = r7
                    r7 = r5
                    r5 = r9
                L_0x006a:
                    java.lang.Boolean r11 = (java.lang.Boolean) r11
                    boolean r11 = r11.booleanValue()
                    if (r11 == 0) goto L_0x008e
                    a2.e$a$c$a r11 = new a2.e$a$c$a
                    r8 = 0
                    r11.<init>(r6, r8)
                    r4.add(r11)
                    r7.f143u = r4
                    r7.f139q = r5
                    r7.f140r = r8
                    r7.f141s = r8
                    r7.f142t = r2
                    java.lang.Object r11 = r6.c(r1, r7)
                    if (r11 != r0) goto L_0x008f
                    return r0
                L_0x008c:
                    r5 = r7
                    goto L_0x0048
                L_0x008e:
                    r11 = r1
                L_0x008f:
                    r1 = r5
                    goto L_0x008c
                L_0x0091:
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: a2.e.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: l */
            public final Object invoke(T t10, d<? super T> dVar) {
                return ((c) create(t10, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0097  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final <T> java.lang.Object c(java.util.List<? extends a2.d<T>> r7, a2.i<T> r8, kotlin.coroutines.d<? super kotlin.Unit> r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof a2.e.a.b
                if (r0 == 0) goto L_0x0013
                r0 = r9
                a2.e$a$b r0 = (a2.e.a.b) r0
                int r1 = r0.f138u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f138u = r1
                goto L_0x0018
            L_0x0013:
                a2.e$a$b r0 = new a2.e$a$b
                r0.<init>(r6, r9)
            L_0x0018:
                java.lang.Object r9 = r0.f136s
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f138u
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0046
                if (r2 == r4) goto L_0x003e
                if (r2 != r3) goto L_0x0036
                java.lang.Object r7 = r0.f135r
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r0.f134q
                kotlin.jvm.internal.m0 r8 = (kotlin.jvm.internal.m0) r8
                sk.u.b(r9)     // Catch:{ all -> 0x0034 }
                goto L_0x0069
            L_0x0034:
                r9 = move-exception
                goto L_0x0082
            L_0x0036:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x003e:
                java.lang.Object r7 = r0.f134q
                java.util.List r7 = (java.util.List) r7
                sk.u.b(r9)
                goto L_0x0060
            L_0x0046:
                sk.u.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                a2.e$a$c r2 = new a2.e$a$c
                r5 = 0
                r2.<init>(r7, r9, r5)
                r0.f134q = r9
                r0.f138u = r4
                java.lang.Object r7 = r8.a(r2, r0)
                if (r7 != r1) goto L_0x005f
                return r1
            L_0x005f:
                r7 = r9
            L_0x0060:
                kotlin.jvm.internal.m0 r8 = new kotlin.jvm.internal.m0
                r8.<init>()
                java.util.Iterator r7 = r7.iterator()
            L_0x0069:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L_0x0091
                java.lang.Object r9 = r7.next()
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                r0.f134q = r8     // Catch:{ all -> 0x0034 }
                r0.f135r = r7     // Catch:{ all -> 0x0034 }
                r0.f138u = r3     // Catch:{ all -> 0x0034 }
                java.lang.Object r9 = r9.invoke(r0)     // Catch:{ all -> 0x0034 }
                if (r9 != r1) goto L_0x0069
                return r1
            L_0x0082:
                T r2 = r8.f39149a
                if (r2 != 0) goto L_0x0089
                r8.f39149a = r9
                goto L_0x0069
            L_0x0089:
                T r2 = r8.f39149a
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                sk.f.a(r2, r9)
                goto L_0x0069
            L_0x0091:
                T r7 = r8.f39149a
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 != 0) goto L_0x009a
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x009a:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: a2.e.a.c(java.util.List, a2.i, kotlin.coroutines.d):java.lang.Object");
        }

        @NotNull
        public final <T> Function2<i<T>, d<? super Unit>, Object> b(@NotNull List<? extends d<T>> list) {
            return new C0000a(list, (d<? super C0000a>) null);
        }
    }
}
