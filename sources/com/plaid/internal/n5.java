package com.plaid.internal;

import com.plaid.internal.j8;
import com.plaid.internal.xd;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.i;
import ln.m0;
import ln.o1;
import ln.z2;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class n5 implements m8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final nd f22907a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final zi.a<zn.a> f22908b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final o1 f22909c = z2.d("LinkStateStoreThreadSafe");

    /* renamed from: d  reason: collision with root package name */
    public j8 f22910d;

    @f(c = "com.plaid.internal.workflow.persistence.HybridLinkStateStore$getCurrentLinkState$2", f = "HybridLinkStateStore.kt", l = {}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super j8>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n5 f22911a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(n5 n5Var, d<? super a> dVar) {
            super(2, dVar);
            this.f22911a = n5Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22911a, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22911a, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0031 A[Catch:{ Exception -> 0x0055, all -> 0x0053 }] */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.String r0 = "plaid_link_state"
                java.lang.Object unused = vk.d.f()
                sk.u.b(r8)
                com.plaid.internal.n5 r8 = r7.f22911a
                com.plaid.internal.j8 r8 = r8.f22910d
                r1 = 2
                r2 = 0
                if (r8 != 0) goto L_0x006b
                com.plaid.internal.xd$a r8 = com.plaid.internal.xd.f23627a
                java.lang.String r3 = "Initializing statestore"
                com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r8, (java.lang.String) r3, (boolean) r2, (int) r1)
                com.plaid.internal.n5 r8 = r7.f22911a
                r8.getClass()
                r3 = 1
                com.plaid.internal.nd r4 = r8.f22907a     // Catch:{ Exception -> 0x0055 }
                java.lang.String r4 = r4.b(r0)     // Catch:{ Exception -> 0x0055 }
                if (r4 == 0) goto L_0x002e
                int r5 = r4.length()     // Catch:{ Exception -> 0x0055 }
                if (r5 != 0) goto L_0x002c
                goto L_0x002e
            L_0x002c:
                r5 = 0
                goto L_0x002f
            L_0x002e:
                r5 = 1
            L_0x002f:
                if (r5 != 0) goto L_0x004d
                zi.a<zn.a> r5 = r8.f22908b     // Catch:{ Exception -> 0x0055 }
                java.lang.Object r5 = r5.get()     // Catch:{ Exception -> 0x0055 }
                zn.a r5 = (zn.a) r5     // Catch:{ Exception -> 0x0055 }
                sk.m<wn.c<java.lang.Object>> r6 = com.plaid.internal.j8.f22525b     // Catch:{ Exception -> 0x0055 }
                java.lang.Object r6 = r6.getValue()     // Catch:{ Exception -> 0x0055 }
                wn.c r6 = (wn.c) r6     // Catch:{ Exception -> 0x0055 }
                java.lang.Object r4 = r5.b(r6, r4)     // Catch:{ Exception -> 0x0055 }
                com.plaid.internal.j8 r4 = (com.plaid.internal.j8) r4     // Catch:{ Exception -> 0x0055 }
                com.plaid.internal.nd r3 = r8.f22907a
                r3.a(r0)
                goto L_0x0062
            L_0x004d:
                com.plaid.internal.nd r3 = r8.f22907a
                r3.a(r0)
                goto L_0x0060
            L_0x0053:
                r1 = move-exception
                goto L_0x0065
            L_0x0055:
                r4 = move-exception
                com.plaid.internal.i9 r5 = com.plaid.internal.xd.f23628b     // Catch:{ all -> 0x0053 }
                r5.a(r4, r3)     // Catch:{ all -> 0x0053 }
                com.plaid.internal.nd r3 = r8.f22907a
                r3.a(r0)
            L_0x0060:
                com.plaid.internal.j8$j r4 = com.plaid.internal.j8.j.f22555c
            L_0x0062:
                r8.f22910d = r4
                goto L_0x006b
            L_0x0065:
                com.plaid.internal.nd r8 = r8.f22907a
                r8.a(r0)
                throw r1
            L_0x006b:
                com.plaid.internal.xd$a r8 = com.plaid.internal.xd.f23627a
                com.plaid.internal.n5 r0 = r7.f22911a
                com.plaid.internal.j8 r0 = r0.f22910d
                java.lang.String r3 = "Get current LinkState: "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r3, r0)
                com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r8, (java.lang.String) r0, (boolean) r2, (int) r1)
                com.plaid.internal.n5 r8 = r7.f22911a
                com.plaid.internal.j8 r8 = r8.f22910d
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.n5.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @f(c = "com.plaid.internal.workflow.persistence.HybridLinkStateStore$storeLinkState$2", f = "HybridLinkStateStore.kt", l = {}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j8 f22912a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ n5 f22913b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(j8 j8Var, n5 n5Var, d<? super b> dVar) {
            super(2, dVar);
            this.f22912a = j8Var;
            this.f22913b = n5Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f22912a, this.f22913b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22912a, this.f22913b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            xd.a.a(xd.f23627a, Intrinsics.i("Store LinkState: ", this.f22912a), false, 2);
            n5 n5Var = this.f22913b;
            j8 j8Var = this.f22912a;
            n5Var.f22910d = j8Var;
            if (!(j8Var instanceof j8.a)) {
                n5Var.f22907a.a("plaid_link_state", n5Var.f22908b.get().c(j8.f22525b.getValue(), j8Var));
            }
            return Unit.f39065a;
        }
    }

    public n5(@NotNull nd ndVar, @NotNull zi.a<zn.a> aVar) {
        this.f22907a = ndVar;
        this.f22908b = aVar;
    }

    public Object a(@NotNull d<? super j8> dVar) {
        return i.g(this.f22909c, new a(this, (d<? super a>) null), dVar);
    }

    public Object a(@NotNull j8 j8Var, @NotNull d<? super Unit> dVar) {
        Object g10 = i.g(this.f22909c, new b(j8Var, this, (d<? super b>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }
}
