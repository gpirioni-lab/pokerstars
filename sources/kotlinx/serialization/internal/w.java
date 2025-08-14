package kotlinx.serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\n\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R,\u0010\n\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR*\u0010\u0010\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lkotlinx/serialization/internal/w;", "T", "Lkotlinx/serialization/internal/a2;", "Lkotlin/reflect/d;", "", "key", "Lwn/c;", "a", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "compute", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lkotlinx/serialization/internal/m;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
final class w<T> implements a2<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<d<?>, c<T>> f43602a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Class<?>, m<T>> f43603b = new ConcurrentHashMap<>();

    public w(@NotNull Function1<? super d<?>, ? extends c<T>> function1) {
        this.f43602a = function1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r2 = new kotlinx.serialization.internal.m<>(r4.f43602a.invoke(r5));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public wn.c<T> a(@org.jetbrains.annotations.NotNull kotlin.reflect.d<java.lang.Object> r5) {
        /*
            r4 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, kotlinx.serialization.internal.m<T>> r0 = r4.f43603b
            java.lang.Class r1 = bl.a.b(r5)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L_0x0021
            kotlinx.serialization.internal.m r2 = new kotlinx.serialization.internal.m
            kotlin.jvm.functions.Function1<kotlin.reflect.d<?>, wn.c<T>> r3 = r4.f43602a
            java.lang.Object r5 = r3.invoke(r5)
            wn.c r5 = (wn.c) r5
            r2.<init>(r5)
            java.lang.Object r5 = r0.putIfAbsent(r1, r2)
            if (r5 != 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r2 = r5
        L_0x0021:
            kotlinx.serialization.internal.m r2 = (kotlinx.serialization.internal.m) r2
            wn.c<T> r5 = r2.f43555a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.w.a(kotlin.reflect.d):wn.c");
    }
}
