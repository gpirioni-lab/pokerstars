package com.sumsub.sns.core.data.source.dynamic;

import cl.n;
import com.sumsub.sns.core.data.source.dynamic.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.j0;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003BR\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012,\u0010\u001b\u001a(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0017\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001b\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0001H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\nJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0001H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0006\u001a\u00020\r2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0001H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000eJ\u0013\u0010\u0006\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000fJ\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R=\u0010\u001b\u001a(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00178\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0006\u0010*\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/a;", "T", "P", "", "params", "Lln/y1;", "a", "(Ljava/lang/Object;)Lln/y1;", "", "reload", "(ZLjava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "b", "", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "value", "Lln/m0;", "Lln/m0;", "scope", "Lln/j0;", "Lln/j0;", "dispatcher", "Lkotlin/Function3;", "Lkotlin/coroutines/d;", "c", "Lcl/n;", "updater", "", "d", "Ljava/lang/String;", "tag", "e", "Lln/y1;", "updateJob", "Lon/w;", "f", "Lon/w;", "_flow", "Lon/b0;", "g", "Lon/b0;", "()Lon/b0;", "flow", "<init>", "(Lln/m0;Lln/j0;Lcl/n;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a<T, P> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f34313a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j0 f34314b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final n<P, T, d<? super T>, Object> f34315c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f34316d;

    /* renamed from: e  reason: collision with root package name */
    private y1 f34317e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final w<d<T>> f34318f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final b0<d<T>> f34319g;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.data.source.dynamic.DataKeeper", f = "DataKeeper.kt", l = {31, 32}, m = "get")
    /* renamed from: com.sumsub.sns.core.data.source.dynamic.a$a  reason: collision with other inner class name */
    static final class C0573a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34320a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34321b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a<T, P> f34322c;

        /* renamed from: d  reason: collision with root package name */
        int f34323d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0573a(a<T, P> aVar, d<? super C0573a> dVar) {
            super(dVar);
            this.f34322c = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34321b = obj;
            this.f34323d |= Integer.MIN_VALUE;
            return this.f34322c.a(false, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.data.source.dynamic.DataKeeper", f = "DataKeeper.kt", l = {42, 43}, m = "getAsResult")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34324a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34325b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a<T, P> f34326c;

        /* renamed from: d  reason: collision with root package name */
        int f34327d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a<T, P> aVar, d<? super b> dVar) {
            super(dVar);
            this.f34326c = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34325b = obj;
            this.f34327d |= Integer.MIN_VALUE;
            return this.f34326c.b(false, null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H@"}, d2 = {"T", "P", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.data.source.dynamic.DataKeeper$refreshInternal$1", f = "DataKeeper.kt", l = {61, 62, 66}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f34328a;

        /* renamed from: b  reason: collision with root package name */
        int f34329b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a<T, P> f34330c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ P f34331d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a<T, P> aVar, P p10, d<? super c> dVar) {
            super(2, dVar);
            this.f34330c = aVar;
            this.f34331d = p10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f34330c, this.f34331d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object f10 = d.f();
            int i10 = this.f34329b;
            if (i10 == 0) {
                u.b(obj);
                d dVar = (d) z.j0(this.f34330c.f34318f.b());
                if (dVar != null) {
                    obj2 = dVar.d();
                } else {
                    obj2 = null;
                }
                n b10 = this.f34330c.f34315c;
                P p10 = this.f34331d;
                this.f34328a = obj2;
                this.f34329b = 1;
                obj = b10.invoke(p10, obj2, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                obj2 = this.f34328a;
                u.b(obj);
            } else if (i10 == 2) {
                obj2 = this.f34328a;
                try {
                    u.b(obj);
                    wg.a.c(com.sumsub.log.a.f32454a, this.f34330c.f34316d, "Updated", (Throwable) null, 4, (Object) null);
                } catch (Throwable th2) {
                    wg.a.b(com.sumsub.log.a.f32454a, this.f34330c.f34316d, String.valueOf(th2.getMessage()), (Throwable) null, 4, (Object) null);
                    w c10 = this.f34330c.f34318f;
                    d.c a10 = d.f34467a.a(obj2, th2);
                    this.f34328a = null;
                    this.f34329b = 3;
                    if (c10.emit(a10, this) == f10) {
                        return f10;
                    }
                }
                return Unit.f39065a;
            } else if (i10 == 3) {
                u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w c11 = this.f34330c.f34318f;
            d.C0578d a11 = d.f34467a.a(obj);
            this.f34328a = obj2;
            this.f34329b = 2;
            if (c11.emit(a11, this) == f10) {
                return f10;
            }
            wg.a.c(com.sumsub.log.a.f32454a, this.f34330c.f34316d, "Updated", (Throwable) null, 4, (Object) null);
            return Unit.f39065a;
        }
    }

    public a(@NotNull m0 m0Var, @NotNull j0 j0Var, @NotNull n<? super P, ? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> nVar, @NotNull String str) {
        this.f34313a = m0Var;
        this.f34314b = j0Var;
        this.f34315c = nVar;
        this.f34316d = str;
        w<d<T>> b10 = d0.b(1, 0, (nn.a) null, 6, (Object) null);
        this.f34318f = b10;
        this.f34319g = b10;
    }

    @NotNull
    public final b0<d<T>> a() {
        return this.f34319g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0074 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0075 A[PHI: r8 
      PHI: (r8v2 java.lang.Object) = (r8v3 java.lang.Object), (r8v1 java.lang.Object) binds: [B:29:0x0072, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(boolean r6, P r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<T>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.data.source.dynamic.a.b
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.data.source.dynamic.a$b r0 = (com.sumsub.sns.core.data.source.dynamic.a.b) r0
            int r1 = r0.f34327d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34327d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.a$b r0 = new com.sumsub.sns.core.data.source.dynamic.a$b
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f34325b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34327d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r8)
            goto L_0x0075
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.f34324a
            com.sumsub.sns.core.data.source.dynamic.a r6 = (com.sumsub.sns.core.data.source.dynamic.a) r6
            sk.u.b(r8)
            goto L_0x0067
        L_0x003c:
            sk.u.b(r8)
            if (r6 != 0) goto L_0x005b
            on.w<com.sumsub.sns.core.data.source.dynamic.d<T>> r6 = r5.f34318f
            java.util.List r6 = r6.b()
            java.lang.Object r6 = kotlin.collections.z.j0(r6)
            com.sumsub.sns.core.data.source.dynamic.d r6 = (com.sumsub.sns.core.data.source.dynamic.d) r6
            if (r6 == 0) goto L_0x0057
            boolean r8 = r6.b()
            if (r8 != r4) goto L_0x0057
            r8 = 1
            goto L_0x0058
        L_0x0057:
            r8 = 0
        L_0x0058:
            if (r8 == 0) goto L_0x005b
            return r6
        L_0x005b:
            r0.f34324a = r5
            r0.f34327d = r4
            java.lang.Object r6 = r5.a(r7, r0)
            if (r6 != r1) goto L_0x0066
            return r1
        L_0x0066:
            r6 = r5
        L_0x0067:
            on.w<com.sumsub.sns.core.data.source.dynamic.d<T>> r6 = r6.f34318f
            r7 = 0
            r0.f34324a = r7
            r0.f34327d = r3
            java.lang.Object r8 = on.h.x(r6, r0)
            if (r8 != r1) goto L_0x0075
            return r1
        L_0x0075:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.a.b(boolean, java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(boolean r7, P r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.sumsub.sns.core.data.source.dynamic.a.C0573a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.sumsub.sns.core.data.source.dynamic.a$a r0 = (com.sumsub.sns.core.data.source.dynamic.a.C0573a) r0
            int r1 = r0.f34323d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34323d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.a$a r0 = new com.sumsub.sns.core.data.source.dynamic.a$a
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f34321b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34323d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 == r5) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            sk.u.b(r9)
            goto L_0x0072
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            java.lang.Object r7 = r0.f34320a
            com.sumsub.sns.core.data.source.dynamic.a r7 = (com.sumsub.sns.core.data.source.dynamic.a) r7
            sk.u.b(r9)
            goto L_0x0065
        L_0x003d:
            sk.u.b(r9)
            if (r7 != 0) goto L_0x0059
            on.w<com.sumsub.sns.core.data.source.dynamic.d<T>> r7 = r6.f34318f
            java.util.List r7 = r7.b()
            java.lang.Object r7 = kotlin.collections.z.j0(r7)
            com.sumsub.sns.core.data.source.dynamic.d r7 = (com.sumsub.sns.core.data.source.dynamic.d) r7
            if (r7 == 0) goto L_0x0055
            java.lang.Object r7 = r7.d()
            goto L_0x0056
        L_0x0055:
            r7 = r3
        L_0x0056:
            if (r7 == 0) goto L_0x0059
            return r7
        L_0x0059:
            r0.f34320a = r6
            r0.f34323d = r5
            java.lang.Object r7 = r6.a(r8, r0)
            if (r7 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r7 = r6
        L_0x0065:
            on.w<com.sumsub.sns.core.data.source.dynamic.d<T>> r7 = r7.f34318f
            r0.f34320a = r3
            r0.f34323d = r4
            java.lang.Object r9 = on.h.x(r7, r0)
            if (r9 != r1) goto L_0x0072
            return r1
        L_0x0072:
            com.sumsub.sns.core.data.source.dynamic.d r9 = (com.sumsub.sns.core.data.source.dynamic.d) r9
            java.lang.Object r7 = r9.e()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.a.a(boolean, java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    public static /* synthetic */ Object b(a aVar, boolean z10, Object obj, kotlin.coroutines.d dVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return aVar.b(z10, obj, dVar);
    }

    public static /* synthetic */ Object a(a aVar, boolean z10, Object obj, kotlin.coroutines.d dVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return aVar.a(z10, obj, dVar);
    }

    public final Object b(T t10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object emit = this.f34318f.emit(d.f34467a.a(t10), dVar);
        return emit == d.f() ? emit : Unit.f39065a;
    }

    public static /* synthetic */ Object a(a aVar, Object obj, kotlin.coroutines.d dVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return aVar.a(obj, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(P r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            ln.y1 r0 = r8.f34317e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 != 0) goto L_0x0032
            ln.y1 r0 = r8.f34317e
            if (r0 == 0) goto L_0x001c
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x001c
            r1 = 1
        L_0x001c:
            if (r1 == 0) goto L_0x001f
            goto L_0x0032
        L_0x001f:
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = r8.f34316d
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r4 = "Updating"
            wg.a.c(r2, r3, r4, r5, r6, r7)
            ln.y1 r9 = r8.a(r9)
            r8.f34317e = r9
            goto L_0x003e
        L_0x0032:
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.String r1 = r8.f34316d
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r2 = "Waiting for update complete"
            wg.a.c(r0, r1, r2, r3, r4, r5)
        L_0x003e:
            ln.y1 r9 = r8.f34317e
            if (r9 == 0) goto L_0x0050
            java.lang.Object r9 = r9.q0(r10)
            java.lang.Object r10 = vk.d.f()
            if (r9 != r10) goto L_0x004d
            return r9
        L_0x004d:
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        L_0x0050:
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.a.a(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    private final y1 a(P p10) {
        return k.d(this.f34313a, this.f34314b, (o0) null, new c(this, p10, (kotlin.coroutines.d<? super c>) null), 2, (Object) null);
    }

    public final Object a(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        d dVar2 = (d) z.j0(this.f34318f.b());
        if (dVar2 != null && dVar2.b()) {
            return Unit.f39065a;
        }
        Object a10 = a(this, (Object) null, dVar, 1, (Object) null);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
