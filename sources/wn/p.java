package wn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.d;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.k0;
import kotlinx.serialization.internal.m0;
import kotlinx.serialization.internal.n1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.w1;
import kotlinx.serialization.internal.x0;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.t;
import sk.x;
import xn.a;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001a\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u001c\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a-\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a2\u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0018\u00010\u000b*\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0000\u001a$\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u000e*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0007\u001a@\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u000bH\u0000\u001a9\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001aG\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\b\b\u0000\u0010\u000e*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lbo/d;", "Lkotlin/reflect/p;", "type", "Lwn/c;", "", "e", "g", "", "failOnMissingTypeArgSerializer", "f", "(Lbo/d;Lkotlin/reflect/p;Z)Lwn/c;", "", "typeArguments", "i", "T", "Lkotlin/reflect/d;", "h", "types", "serializers", "d", "b", "(Lkotlin/reflect/d;Ljava/util/List;)Lwn/c;", "a", "(Lkotlin/reflect/d;Ljava/util/List;Ljava/util/List;)Lwn/c;", "shouldBeNullable", "c", "(Lwn/c;Z)Lwn/c;", "kotlinx-serialization-core"}, k = 5, mv = {1, 7, 1}, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class p {
    private static final c<? extends Object> a(d<Object> dVar, List<? extends kotlin.reflect.p> list, List<? extends c<Object>> list2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (Intrinsics.a(dVar, n0.b(Collection.class))) {
            z10 = true;
        } else {
            z10 = Intrinsics.a(dVar, n0.b(List.class));
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = Intrinsics.a(dVar, n0.b(List.class));
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = Intrinsics.a(dVar, n0.b(ArrayList.class));
        }
        if (z12) {
            return new f((c) list2.get(0));
        }
        if (Intrinsics.a(dVar, n0.b(HashSet.class))) {
            return new m0((c) list2.get(0));
        }
        if (Intrinsics.a(dVar, n0.b(Set.class))) {
            z13 = true;
        } else {
            z13 = Intrinsics.a(dVar, n0.b(Set.class));
        }
        if (z13) {
            z14 = true;
        } else {
            z14 = Intrinsics.a(dVar, n0.b(LinkedHashSet.class));
        }
        if (z14) {
            return new x0((c) list2.get(0));
        }
        if (Intrinsics.a(dVar, n0.b(HashMap.class))) {
            return new k0((c) list2.get(0), (c) list2.get(1));
        }
        if (Intrinsics.a(dVar, n0.b(Map.class))) {
            z15 = true;
        } else {
            z15 = Intrinsics.a(dVar, n0.b(Map.class));
        }
        if (z15) {
            z16 = true;
        } else {
            z16 = Intrinsics.a(dVar, n0.b(LinkedHashMap.class));
        }
        if (z16) {
            return new v0((c) list2.get(0), (c) list2.get(1));
        }
        if (Intrinsics.a(dVar, n0.b(Map.Entry.class))) {
            return a.j((c) list2.get(0), (c) list2.get(1));
        }
        if (Intrinsics.a(dVar, n0.b(Pair.class))) {
            return a.l((c) list2.get(0), (c) list2.get(1));
        }
        if (Intrinsics.a(dVar, n0.b(x.class))) {
            return a.o((c) list2.get(0), (c) list2.get(1), (c) list2.get(2));
        }
        if (n1.l(dVar)) {
            return a.a((d) ((kotlin.reflect.p) list.get(0)).c(), (c) list2.get(0));
        }
        return null;
    }

    private static final c<? extends Object> b(d<Object> dVar, List<? extends c<Object>> list) {
        c[] cVarArr = (c[]) list.toArray(new c[0]);
        return n1.d(dVar, (c[]) Arrays.copyOf(cVarArr, cVarArr.length));
    }

    private static final <T> c<T> c(c<T> cVar, boolean z10) {
        return z10 ? a.t(cVar) : cVar;
    }

    public static final c<? extends Object> d(@NotNull d<Object> dVar, @NotNull List<? extends kotlin.reflect.p> list, @NotNull List<? extends c<Object>> list2) {
        c<? extends Object> a10 = a(dVar, list, list2);
        return a10 == null ? b(dVar, list2) : a10;
    }

    @NotNull
    public static final c<Object> e(@NotNull bo.d dVar, @NotNull kotlin.reflect.p pVar) {
        c<Object> f10 = f(dVar, pVar, true);
        if (f10 != null) {
            return f10;
        }
        n1.m(o1.c(pVar));
        throw new i();
    }

    private static final c<Object> f(bo.d dVar, kotlin.reflect.p pVar, boolean z10) {
        c<Object> cVar;
        c<? extends Object> cVar2;
        d<Object> c10 = o1.c(pVar);
        boolean a10 = pVar.a();
        List<KTypeProjection> e10 = pVar.e();
        ArrayList arrayList = new ArrayList(s.u(e10, 10));
        for (KTypeProjection c11 : e10) {
            kotlin.reflect.p c12 = c11.c();
            if (c12 != null) {
                arrayList.add(c12);
            } else {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + pVar).toString());
            }
        }
        if (arrayList.isEmpty()) {
            cVar = m.a(c10, a10);
        } else {
            Object b10 = m.b(c10, arrayList, a10);
            if (z10) {
                if (t.g(b10)) {
                    b10 = null;
                }
                cVar = (c) b10;
            } else if (t.e(b10) != null) {
                return null;
            } else {
                cVar = (c) b10;
            }
        }
        if (cVar != null) {
            return cVar;
        }
        if (arrayList.isEmpty()) {
            cVar2 = bo.d.c(dVar, c10, (List) null, 2, (Object) null);
        } else {
            List h10 = n.h(dVar, arrayList, z10);
            if (h10 == null) {
                return null;
            }
            c<? extends Object> a11 = n.a(c10, arrayList, h10);
            if (a11 == null) {
                cVar2 = dVar.b(c10, h10);
            } else {
                cVar2 = a11;
            }
        }
        if (cVar2 != null) {
            return c(cVar2, a10);
        }
        return null;
    }

    public static final c<Object> g(@NotNull bo.d dVar, @NotNull kotlin.reflect.p pVar) {
        return f(dVar, pVar, false);
    }

    public static final <T> c<T> h(@NotNull d<T> dVar) {
        c<T> b10 = n1.b(dVar);
        return b10 == null ? w1.b(dVar) : b10;
    }

    public static final List<c<Object>> i(@NotNull bo.d dVar, @NotNull List<? extends kotlin.reflect.p> list, boolean z10) {
        ArrayList arrayList;
        if (z10) {
            arrayList = new ArrayList(s.u(list, 10));
            for (kotlin.reflect.p c10 : list) {
                arrayList.add(n.c(dVar, c10));
            }
        } else {
            arrayList = new ArrayList(s.u(list, 10));
            for (kotlin.reflect.p f10 : list) {
                c<Object> f11 = n.f(dVar, f10);
                if (f11 == null) {
                    return null;
                }
                arrayList.add(f11);
            }
        }
        return arrayList;
    }
}
