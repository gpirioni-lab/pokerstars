package bo;

import bo.a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t0;
import kotlin.reflect.d;
import kotlinx.serialization.internal.n1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B×\u0001\u0012\u0016\u0010\u001a\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00180\u0017\u0012*\u0010\u001b\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00170\u0017\u0012.\u0010\u001f\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u001cj\u0006\u0012\u0002\b\u0003`\u001d0\u0017\u0012&\u0010 \u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00170\u0017\u00122\u0010\"\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\f0\u001cj\u0006\u0012\u0002\b\u0003`!0\u0017¢\u0006\u0004\b#\u0010$J9\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\b\b\u0000\u0010\u0003*\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ6\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J:\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R$\u0010\u001a\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R8\u0010\u001b\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00170\u00178\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R<\u0010\u001f\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u001cj\u0006\u0012\u0002\b\u0003`\u001d0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R4\u0010 \u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00170\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R@\u0010\"\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\f0\u001cj\u0006\u0012\u0002\b\u0003`!0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006%"}, d2 = {"Lbo/b;", "Lbo/d;", "", "T", "Lkotlin/reflect/d;", "baseClass", "value", "Lwn/l;", "e", "(Lkotlin/reflect/d;Ljava/lang/Object;)Lwn/l;", "", "serializedClassName", "Lwn/b;", "d", "kClass", "", "Lwn/c;", "typeArgumentsSerializers", "b", "Lbo/g;", "collector", "", "a", "", "Lbo/a;", "Ljava/util/Map;", "class2ContextualFactory", "polyBase2Serializers", "Lkotlin/Function1;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "c", "polyBase2DefaultSerializerProvider", "polyBase2NamedSerializers", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class b extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<d<?>, a> f41443a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Map<d<?>, Map<d<?>, c<?>>> f41444b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<d<?>, Function1<?, l<?>>> f41445c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<d<?>, Map<String, c<?>>> f41446d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<d<?>, Function1<String, wn.b<?>>> f41447e;

    public b(@NotNull Map<d<?>, ? extends a> map, @NotNull Map<d<?>, ? extends Map<d<?>, ? extends c<?>>> map2, @NotNull Map<d<?>, ? extends Function1<?, ? extends l<?>>> map3, @NotNull Map<d<?>, ? extends Map<String, ? extends c<?>>> map4, @NotNull Map<d<?>, ? extends Function1<? super String, ? extends wn.b<?>>> map5) {
        super((DefaultConstructorMarker) null);
        this.f41443a = map;
        this.f41444b = map2;
        this.f41445c = map3;
        this.f41446d = map4;
        this.f41447e = map5;
    }

    public void a(@NotNull g gVar) {
        for (Map.Entry next : this.f41443a.entrySet()) {
            d dVar = (d) next.getKey();
            a aVar = (a) next.getValue();
            if (aVar instanceof a.C0741a) {
                gVar.b(dVar, ((a.C0741a) aVar).b());
            } else if (aVar instanceof a.b) {
                gVar.e(dVar, ((a.b) aVar).b());
            }
        }
        for (Map.Entry next2 : this.f41444b.entrySet()) {
            d dVar2 = (d) next2.getKey();
            for (Map.Entry entry : ((Map) next2.getValue()).entrySet()) {
                gVar.d(dVar2, (d) entry.getKey(), (c) entry.getValue());
            }
        }
        for (Map.Entry next3 : this.f41445c.entrySet()) {
            gVar.c((d) next3.getKey(), (Function1) t0.f((Function1) next3.getValue(), 1));
        }
        for (Map.Entry next4 : this.f41447e.entrySet()) {
            gVar.a((d) next4.getKey(), (Function1) t0.f((Function1) next4.getValue(), 1));
        }
    }

    public <T> c<T> b(@NotNull d<T> dVar, @NotNull List<? extends c<?>> list) {
        a aVar = this.f41443a.get(dVar);
        c<?> a10 = aVar != null ? aVar.a(list) : null;
        if (a10 instanceof c) {
            return a10;
        }
        return null;
    }

    public <T> wn.b<? extends T> d(@NotNull d<? super T> dVar, String str) {
        c cVar;
        Function1 function1;
        Map map = this.f41446d.get(dVar);
        if (map != null) {
            cVar = (c) map.get(str);
        } else {
            cVar = null;
        }
        if (!(cVar instanceof c)) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        Function1<String, wn.b<?>> function12 = this.f41447e.get(dVar);
        if (t0.m(function12, 1)) {
            function1 = function12;
        } else {
            function1 = null;
        }
        if (function1 != null) {
            return (wn.b) function1.invoke(str);
        }
        return null;
    }

    public <T> l<T> e(@NotNull d<? super T> dVar, @NotNull T t10) {
        c cVar;
        Function1 function1;
        if (!n1.i(t10, dVar)) {
            return null;
        }
        Map map = this.f41444b.get(dVar);
        if (map != null) {
            cVar = (c) map.get(n0.b(t10.getClass()));
        } else {
            cVar = null;
        }
        if (!(cVar instanceof l)) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        Function1<?, l<?>> function12 = this.f41445c.get(dVar);
        if (t0.m(function12, 1)) {
            function1 = function12;
        } else {
            function1 = null;
        }
        if (function1 != null) {
            return (l) function1.invoke(t10);
        }
        return null;
    }
}
