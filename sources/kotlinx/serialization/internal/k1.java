package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import sk.y;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B#\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/k1;", "K", "V", "Lkotlinx/serialization/internal/t0;", "Lkotlin/Pair;", "key", "value", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "d", "(Lkotlin/Pair;)Ljava/lang/Object;", "e", "Lwn/c;", "keySerializer", "valueSerializer", "<init>", "(Lwn/c;Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class k1<K, V> extends t0<K, V, Pair<? extends K, ? extends V>> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43546c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"K", "V", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c<K> f43547l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ c<V> f43548m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c<K> cVar, c<V> cVar2) {
            super(1);
            this.f43547l = cVar;
            this.f43548m = cVar2;
        }

        public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
            kotlinx.serialization.descriptors.a aVar2 = aVar;
            kotlinx.serialization.descriptors.a.b(aVar2, "first", this.f43547l.getDescriptor(), (List) null, false, 12, (Object) null);
            kotlinx.serialization.descriptors.a.b(aVar2, "second", this.f43548m.getDescriptor(), (List) null, false, 12, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlinx.serialization.descriptors.a) obj);
            return Unit.f39065a;
        }
    }

    public k1(@NotNull c<K> cVar, @NotNull c<V> cVar2) {
        super(cVar, cVar2, (DefaultConstructorMarker) null);
        this.f43546c = h.b("kotlin.Pair", new f[0], new a(cVar, cVar2));
    }

    /* access modifiers changed from: protected */
    /* renamed from: d */
    public K a(@NotNull Pair<? extends K, ? extends V> pair) {
        return pair.c();
    }

    /* access modifiers changed from: protected */
    /* renamed from: e */
    public V b(@NotNull Pair<? extends K, ? extends V> pair) {
        return pair.d();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public Pair<K, V> c(K k10, V v10) {
        return y.a(k10, v10);
    }

    @NotNull
    public f getDescriptor() {
        return this.f43546c;
    }
}
