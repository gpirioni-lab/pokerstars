package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import on.f;
import on.g;
import org.jetbrains.annotations.NotNull;

public final class q5 implements f<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f23157a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r5 f23158b;

    public static final class a<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f23159a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ r5 f23160b;

        @kotlin.coroutines.jvm.internal.f(c = "com.plaid.androidutils.rx.IndexedValueFlow$sharedFlow$$inlined$map$1$2", f = "IndexedValueFlow.kt", l = {224}, m = "emit")
        /* renamed from: com.plaid.internal.q5$a$a  reason: collision with other inner class name */
        public static final class C0337a extends d {

            /* renamed from: a  reason: collision with root package name */
            public /* synthetic */ Object f23161a;

            /* renamed from: b  reason: collision with root package name */
            public int f23162b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ a f23163c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0337a(a aVar, kotlin.coroutines.d dVar) {
                super(dVar);
                this.f23163c = aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f23161a = obj;
                this.f23162b |= Integer.MIN_VALUE;
                return this.f23163c.emit((Object) null, this);
            }
        }

        public a(g gVar, r5 r5Var) {
            this.f23159a = gVar;
            this.f23160b = r5Var;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.plaid.internal.q5.a.C0337a
                if (r0 == 0) goto L_0x0013
                r0 = r6
                com.plaid.internal.q5$a$a r0 = (com.plaid.internal.q5.a.C0337a) r0
                int r1 = r0.f23162b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f23162b = r1
                goto L_0x0018
            L_0x0013:
                com.plaid.internal.q5$a$a r0 = new com.plaid.internal.q5$a$a
                r0.<init>(r4, r6)
            L_0x0018:
                java.lang.Object r6 = r0.f23161a
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f23162b
                r3 = 1
                if (r2 == 0) goto L_0x0031
                if (r2 != r3) goto L_0x0029
                sk.u.b(r6)
                goto L_0x004d
            L_0x0029:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0031:
                sk.u.b(r6)
                on.g r6 = r4.f23159a
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                com.plaid.internal.r5 r2 = r4.f23160b
                java.util.List<? extends T> r2 = r2.f23214c
                java.lang.Object r5 = r2.get(r5)
                r0.f23162b = r3
                java.lang.Object r5 = r6.emit(r5, r0)
                if (r5 != r1) goto L_0x004d
                return r1
            L_0x004d:
                kotlin.Unit r5 = kotlin.Unit.f39065a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.q5.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public q5(f fVar, r5 r5Var) {
        this.f23157a = fVar;
        this.f23158b = r5Var;
    }

    public Object collect(@NotNull g gVar, @NotNull kotlin.coroutines.d dVar) {
        Object collect = this.f23157a.collect(new a(gVar, this.f23158b), dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }
}
