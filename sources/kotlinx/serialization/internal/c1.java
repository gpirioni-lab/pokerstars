package kotlinx.serialization.internal;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003:\u0001\u0017B#\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/c1;", "K", "V", "Lkotlinx/serialization/internal/t0;", "", "key", "value", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map$Entry;", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "d", "(Ljava/util/Map$Entry;)Ljava/lang/Object;", "e", "Lwn/c;", "keySerializer", "valueSerializer", "<init>", "(Lwn/c;Lwn/c;)V", "a", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class c1<K, V> extends t0<K, V, Map.Entry<? extends K, ? extends V>> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43478c;

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u0010\u001a\u00028\u0002\u0012\u0006\u0010\u0013\u001a\u00028\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u001a\u0010\u0010\u001a\u00028\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00028\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, d2 = {"Lkotlinx/serialization/internal/c1$a;", "K", "V", "", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "key", "b", "getValue", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    private static final class a<K, V> implements Map.Entry<K, V>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private final K f43479a;

        /* renamed from: b  reason: collision with root package name */
        private final V f43480b;

        public a(K k10, V v10) {
            this.f43479a = k10;
            this.f43480b = v10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(getKey(), aVar.getKey()) && Intrinsics.a(getValue(), aVar.getValue());
        }

        public K getKey() {
            return this.f43479a;
        }

        public V getValue() {
            return this.f43480b;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = (getKey() == null ? 0 : getKey().hashCode()) * 31;
            if (getValue() != null) {
                i10 = getValue().hashCode();
            }
            return hashCode + i10;
        }

        public V setValue(V v10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @NotNull
        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"K", "V", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c<K> f43481l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ c<V> f43482m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c<K> cVar, c<V> cVar2) {
            super(1);
            this.f43481l = cVar;
            this.f43482m = cVar2;
        }

        public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
            kotlinx.serialization.descriptors.a aVar2 = aVar;
            kotlinx.serialization.descriptors.a.b(aVar2, "key", this.f43481l.getDescriptor(), (List) null, false, 12, (Object) null);
            kotlinx.serialization.descriptors.a.b(aVar2, "value", this.f43482m.getDescriptor(), (List) null, false, 12, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlinx.serialization.descriptors.a) obj);
            return Unit.f39065a;
        }
    }

    public c1(@NotNull c<K> cVar, @NotNull c<V> cVar2) {
        super(cVar, cVar2, (DefaultConstructorMarker) null);
        this.f43478c = h.c("kotlin.collections.Map.Entry", j.c.f43446a, new f[0], new b(cVar, cVar2));
    }

    /* access modifiers changed from: protected */
    /* renamed from: d */
    public K a(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        return entry.getKey();
    }

    /* access modifiers changed from: protected */
    /* renamed from: e */
    public V b(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        return entry.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public Map.Entry<K, V> c(K k10, V v10) {
        return new a(k10, v10);
    }

    @NotNull
    public f getDescriptor() {
        return this.f43478c;
    }
}
