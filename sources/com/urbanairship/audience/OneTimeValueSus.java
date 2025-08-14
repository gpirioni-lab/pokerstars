package com.urbanairship.audience;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import un.c;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B(\u0012\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0003\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004R/\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/audience/OneTimeValueSus;", "T", "", "getValue", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "a", "Lkotlin/jvm/functions/Function1;", "fetcher", "Lun/a;", "b", "Lun/a;", "lock", "c", "Ljava/lang/Object;", "cached", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class OneTimeValueSus<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Function1<? super d<? super T>, ? extends Object> f36715a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private un.a f36716b = c.b(false, 1, (Object) null);

    /* renamed from: c  reason: collision with root package name */
    private T f36717c;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.audience.OneTimeValueSus", f = "DeviceInfoProvider.kt", l = {180, 168}, m = "getValue")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36718q;

        /* renamed from: r  reason: collision with root package name */
        Object f36719r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36720s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ OneTimeValueSus<T> f36721t;

        /* renamed from: u  reason: collision with root package name */
        int f36722u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(OneTimeValueSus<T> oneTimeValueSus, d<? super a> dVar) {
            super(dVar);
            this.f36721t = oneTimeValueSus;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36720s = obj;
            this.f36722u |= Integer.MIN_VALUE;
            return this.f36721t.getValue(this);
        }
    }

    public OneTimeValueSus(@NotNull Function1<? super d<? super T>, ? extends Object> function1) {
        this.f36715a = function1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063 A[Catch:{ all -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getValue(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.urbanairship.audience.OneTimeValueSus.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.audience.OneTimeValueSus$a r0 = (com.urbanairship.audience.OneTimeValueSus.a) r0
            int r1 = r0.f36722u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36722u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.OneTimeValueSus$a r0 = new com.urbanairship.audience.OneTimeValueSus$a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f36720s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36722u
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x004c
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r1 = r0.f36719r
            un.a r1 = (un.a) r1
            java.lang.Object r0 = r0.f36718q
            com.urbanairship.audience.OneTimeValueSus r0 = (com.urbanairship.audience.OneTimeValueSus) r0
            sk.u.b(r7)     // Catch:{ all -> 0x0035 }
            goto L_0x0078
        L_0x0035:
            r7 = move-exception
            goto L_0x0081
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003f:
            java.lang.Object r2 = r0.f36719r
            un.a r2 = (un.a) r2
            java.lang.Object r4 = r0.f36718q
            com.urbanairship.audience.OneTimeValueSus r4 = (com.urbanairship.audience.OneTimeValueSus) r4
            sk.u.b(r7)
            r7 = r2
            goto L_0x005f
        L_0x004c:
            sk.u.b(r7)
            un.a r7 = r6.f36716b
            r0.f36718q = r6
            r0.f36719r = r7
            r0.f36722u = r4
            java.lang.Object r2 = r7.b(r5, r0)
            if (r2 != r1) goto L_0x005e
            return r1
        L_0x005e:
            r4 = r6
        L_0x005f:
            T r2 = r4.f36717c     // Catch:{ all -> 0x007e }
            if (r2 != 0) goto L_0x0075
            kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r2 = r4.f36715a     // Catch:{ all -> 0x007e }
            r0.f36718q = r4     // Catch:{ all -> 0x007e }
            r0.f36719r = r7     // Catch:{ all -> 0x007e }
            r0.f36722u = r3     // Catch:{ all -> 0x007e }
            java.lang.Object r0 = r2.invoke(r0)     // Catch:{ all -> 0x007e }
            if (r0 != r1) goto L_0x0072
            return r1
        L_0x0072:
            r1 = r7
            r7 = r0
            goto L_0x0077
        L_0x0075:
            r1 = r7
            r7 = r2
        L_0x0077:
            r0 = r4
        L_0x0078:
            r0.f36717c = r7     // Catch:{ all -> 0x0035 }
            r1.c(r5)
            return r7
        L_0x007e:
            r0 = move-exception
            r1 = r7
            r7 = r0
        L_0x0081:
            r1.c(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.OneTimeValueSus.getValue(kotlin.coroutines.d):java.lang.Object");
    }
}
