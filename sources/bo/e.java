package bo;

import bo.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.c;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b0\u00101J.\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016JB\u0010\r\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042 \u0010\f\u001a\u001c\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\nH\u0016JF\u0010\u0013\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u0002\"\b\b\u0001\u0010\u000f*\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0016J<\u0010\u0016\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00140\nH\u0017J@\u0010\u001a\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001e\u0010\u0019\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00180\nH\u0017J2\u0010\u001f\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\f\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0001JD\u0010 \u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00140\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001JH\u0010!\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001e\u0010\u0019\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00180\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001JP\u0010$\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\u0002\"\b\b\u0001\u0010\u000f*\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0001J\b\u0010&\u001a\u00020%H\u0001R$\u0010)\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u001c0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010(R8\u0010*\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060'0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R<\u0010,\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00140\nj\u0006\u0012\u0002\b\u0003`+0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R4\u0010-\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060'0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R@\u0010/\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00180\nj\u0006\u0012\u0002\b\u0003`.0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010(¨\u00062"}, d2 = {"Lbo/e;", "Lbo/g;", "", "T", "Lkotlin/reflect/d;", "kClass", "Lwn/c;", "serializer", "", "b", "Lkotlin/Function1;", "", "provider", "e", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "d", "Lwn/l;", "defaultSerializerProvider", "c", "", "Lwn/b;", "defaultDeserializerProvider", "a", "forClass", "Lbo/a;", "", "allowOverwrite", "k", "h", "g", "concreteClass", "concreteSerializer", "i", "Lbo/d;", "f", "", "Ljava/util/Map;", "class2ContextualProvider", "polyBase2Serializers", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "polyBase2NamedSerializers", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class e implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<d<?>, a> f41448a = new HashMap();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<d<?>, Map<d<?>, c<?>>> f41449b = new HashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<d<?>, Function1<?, l<?>>> f41450c = new HashMap();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<d<?>, Map<String, c<?>>> f41451d = new HashMap();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<d<?>, Function1<String, b<?>>> f41452e = new HashMap();

    public static /* synthetic */ void j(e eVar, d dVar, d dVar2, c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        eVar.i(dVar, dVar2, cVar, z10);
    }

    public static /* synthetic */ void l(e eVar, d dVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        eVar.k(dVar, aVar, z10);
    }

    public <Base> void a(@NotNull d<Base> dVar, @NotNull Function1<? super String, ? extends b<? extends Base>> function1) {
        g(dVar, function1, false);
    }

    public <T> void b(@NotNull d<T> dVar, @NotNull c<T> cVar) {
        l(this, dVar, new a.C0741a(cVar), false, 4, (Object) null);
    }

    public <Base> void c(@NotNull d<Base> dVar, @NotNull Function1<? super Base, ? extends l<? super Base>> function1) {
        h(dVar, function1, false);
    }

    public <Base, Sub extends Base> void d(@NotNull d<Base> dVar, @NotNull d<Sub> dVar2, @NotNull c<Sub> cVar) {
        j(this, dVar, dVar2, cVar, false, 8, (Object) null);
    }

    public <T> void e(@NotNull d<T> dVar, @NotNull Function1<? super List<? extends c<?>>, ? extends c<?>> function1) {
        l(this, dVar, new a.b(function1), false, 4, (Object) null);
    }

    @NotNull
    public final d f() {
        return new b(this.f41448a, this.f41449b, this.f41450c, this.f41451d, this.f41452e);
    }

    public final <Base> void g(@NotNull d<Base> dVar, @NotNull Function1<? super String, ? extends b<? extends Base>> function1, boolean z10) {
        Function1 function12 = this.f41452e.get(dVar);
        if (function12 == null || Intrinsics.a(function12, function1) || z10) {
            this.f41452e.put(dVar, function1);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + dVar + " is already registered: " + function12);
    }

    public final <Base> void h(@NotNull d<Base> dVar, @NotNull Function1<? super Base, ? extends l<? super Base>> function1, boolean z10) {
        Function1 function12 = this.f41450c.get(dVar);
        if (function12 == null || Intrinsics.a(function12, function1) || z10) {
            this.f41450c.put(dVar, function1);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + dVar + " is already registered: " + function12);
    }

    public final <Base, Sub extends Base> void i(@NotNull d<Base> dVar, @NotNull d<Sub> dVar2, @NotNull c<Sub> cVar, boolean z10) {
        Object obj;
        boolean z11;
        String h10 = cVar.getDescriptor().h();
        Map<d<?>, Map<d<?>, c<?>>> map = this.f41449b;
        Map<d<?>, c<?>> map2 = map.get(dVar);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(dVar, map2);
        }
        Map map3 = map2;
        c cVar2 = (c) map3.get(dVar2);
        Map<d<?>, Map<String, c<?>>> map4 = this.f41451d;
        Map<String, c<?>> map5 = map4.get(dVar);
        if (map5 == null) {
            map5 = new HashMap<>();
            map4.put(dVar, map5);
        }
        Map map6 = map5;
        if (z10) {
            if (cVar2 != null) {
                map6.remove(cVar2.getDescriptor().h());
            }
            map3.put(dVar2, cVar);
            map6.put(h10, cVar);
            return;
        }
        if (cVar2 != null) {
            if (Intrinsics.a(cVar2, cVar)) {
                map6.remove(cVar2.getDescriptor().h());
            } else {
                throw new c(dVar, dVar2);
            }
        }
        c cVar3 = (c) map6.get(h10);
        if (cVar3 != null) {
            Iterator it = p0.A(this.f41449b.get(dVar)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Map.Entry) obj).getValue() == cVar3) {
                    z11 = true;
                    continue;
                } else {
                    z11 = false;
                    continue;
                }
                if (z11) {
                    break;
                }
            }
            throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + dVar + "' have the same serial name '" + h10 + "': '" + dVar2 + "' and '" + ((Map.Entry) obj) + '\'');
        }
        map3.put(dVar2, cVar);
        map6.put(h10, cVar);
    }

    public final <T> void k(@NotNull d<T> dVar, @NotNull a aVar, boolean z10) {
        a aVar2;
        if (z10 || (aVar2 = this.f41448a.get(dVar)) == null || Intrinsics.a(aVar2, aVar)) {
            this.f41448a.put(dVar, aVar);
            return;
        }
        throw new c("Contextual serializer or serializer provider for " + dVar + " already registered in this module");
    }
}
