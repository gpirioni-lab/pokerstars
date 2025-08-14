package kotlinx.serialization.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.d;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\u000f\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\r¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fR:\u0010\u000f\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR*\u0010\u0015\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/x;", "T", "Lkotlinx/serialization/internal/m1;", "Lkotlin/reflect/d;", "", "key", "", "Lkotlin/reflect/p;", "types", "Lsk/t;", "Lwn/c;", "a", "(Lkotlin/reflect/d;Ljava/util/List;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "compute", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lkotlinx/serialization/internal/l1;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
final class x<T> implements m1<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function2<d<Object>, List<? extends p>, c<T>> f43605a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Class<?>, l1<T>> f43606b = new ConcurrentHashMap<>();

    public x(@NotNull Function2<? super d<Object>, ? super List<? extends p>, ? extends c<T>> function2) {
        this.f43605a = function2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r2 = new kotlinx.serialization.internal.l1<>();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.reflect.d<java.lang.Object> r4, @org.jetbrains.annotations.NotNull java.util.List<? extends kotlin.reflect.p> r5) {
        /*
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, kotlinx.serialization.internal.l1<T>> r0 = r3.f43606b
            java.lang.Class r1 = bl.a.b(r4)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L_0x0019
            kotlinx.serialization.internal.l1 r2 = new kotlinx.serialization.internal.l1
            r2.<init>()
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r2 = r0
        L_0x0019:
            kotlinx.serialization.internal.l1 r2 = (kotlinx.serialization.internal.l1) r2
            java.util.concurrent.ConcurrentHashMap r0 = r2.f43552a
            java.lang.Object r1 = r0.get(r5)
            if (r1 != 0) goto L_0x004c
            sk.t$a r1 = sk.t.f39789b     // Catch:{ all -> 0x0034 }
            kotlin.jvm.functions.Function2<kotlin.reflect.d<java.lang.Object>, java.util.List<? extends kotlin.reflect.p>, wn.c<T>> r1 = r3.f43605a     // Catch:{ all -> 0x0034 }
            java.lang.Object r4 = r1.invoke(r4, r5)     // Catch:{ all -> 0x0034 }
            wn.c r4 = (wn.c) r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r4 = sk.t.b(r4)     // Catch:{ all -> 0x0034 }
            goto L_0x003f
        L_0x0034:
            r4 = move-exception
            sk.t$a r1 = sk.t.f39789b
            java.lang.Object r4 = sk.u.a(r4)
            java.lang.Object r4 = sk.t.b(r4)
        L_0x003f:
            sk.t r4 = sk.t.a(r4)
            java.lang.Object r5 = r0.putIfAbsent(r5, r4)
            if (r5 != 0) goto L_0x004b
            r1 = r4
            goto L_0x004c
        L_0x004b:
            r1 = r5
        L_0x004c:
            sk.t r1 = (sk.t) r1
            java.lang.Object r4 = r1.j()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.x.a(kotlin.reflect.d, java.util.List):java.lang.Object");
    }
}
