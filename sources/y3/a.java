package y3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\tB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0002J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0002J(\u0010\t\u001a\u00020\u0006\"\u0004\b\u0002\u0010\u0001\"\u0004\b\u0003\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004H\u0002J(\u0010\n\u001a\u00020\u0006\"\u0004\b\u0002\u0010\u0001\"\u0004\b\u0003\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004H\u0002J\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0014\u001a\u00020\u0013H\u0016R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015RH\u0010\u001a\u001a6\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0017j\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001d"}, d2 = {"Ly3/a;", "K", "V", "", "Ly3/a$a;", "entry", "", "b", "c", "a", "e", "key", "value", "d", "(Ljava/lang/Object;Ljava/lang/Object;)V", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "", "toString", "Ly3/a$a;", "head", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "entries", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final C0223a<K, V> f16213a = new C0223a<>(null);

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<K, C0223a<K, V>> f16214b = new HashMap<>();

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00018\u0002¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u0004\u001a\u0004\u0018\u00018\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0003¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR.\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0019\u0010\u0018\u001a\u0004\u0018\u00018\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\r\u0010\u0005R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Ly3/a$a;", "K", "V", "", "f", "()Ljava/lang/Object;", "value", "", "a", "(Ljava/lang/Object;)V", "", "Ljava/util/List;", "values", "b", "Ly3/a$a;", "d", "()Ly3/a$a;", "h", "(Ly3/a$a;)V", "prev", "c", "g", "next", "Ljava/lang/Object;", "key", "", "e", "()I", "size", "<init>", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: y3.a$a  reason: collision with other inner class name */
    private static final class C0223a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private List<V> f16215a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private C0223a<K, V> f16216b = this;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private C0223a<K, V> f16217c = this;

        /* renamed from: d  reason: collision with root package name */
        private final K f16218d;

        public C0223a(K k10) {
            this.f16218d = k10;
        }

        public final void a(V v10) {
            List list = this.f16215a;
            if (list == null) {
                list = new ArrayList();
                this.f16215a = list;
            }
            list.add(v10);
        }

        public final K b() {
            return this.f16218d;
        }

        @NotNull
        public final C0223a<K, V> c() {
            return this.f16217c;
        }

        @NotNull
        public final C0223a<K, V> d() {
            return this.f16216b;
        }

        public final int e() {
            List<V> list = this.f16215a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public final V f() {
            List<V> list = this.f16215a;
            if (list != null) {
                return w.H(list);
            }
            return null;
        }

        public final void g(@NotNull C0223a<K, V> aVar) {
            this.f16217c = aVar;
        }

        public final void h(@NotNull C0223a<K, V> aVar) {
            this.f16216b = aVar;
        }
    }

    private final <K, V> void a(C0223a<K, V> aVar) {
        aVar.c().h(aVar);
        aVar.d().g(aVar);
    }

    private final void b(C0223a<K, V> aVar) {
        e(aVar);
        aVar.h(this.f16213a);
        aVar.g(this.f16213a.c());
        a(aVar);
    }

    private final void c(C0223a<K, V> aVar) {
        e(aVar);
        aVar.h(this.f16213a.d());
        aVar.g(this.f16213a);
        a(aVar);
    }

    private final <K, V> void e(C0223a<K, V> aVar) {
        aVar.d().g(aVar.c());
        aVar.c().h(aVar.d());
    }

    public final void d(K k10, V v10) {
        HashMap<K, C0223a<K, V>> hashMap = this.f16214b;
        C0223a<K, V> aVar = hashMap.get(k10);
        if (aVar == null) {
            aVar = new C0223a<>(k10);
            c(aVar);
            hashMap.put(k10, aVar);
        }
        aVar.a(v10);
    }

    public final V f() {
        C0223a<K, V> d10 = this.f16213a.d();
        while (!Intrinsics.a(d10, this.f16213a)) {
            V f10 = d10.f();
            if (f10 != null) {
                return f10;
            }
            e(d10);
            HashMap<K, C0223a<K, V>> hashMap = this.f16214b;
            K b10 = d10.b();
            if (hashMap != null) {
                t0.d(hashMap).remove(b10);
                d10 = d10.d();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
            }
        }
        return null;
    }

    public final V g(K k10) {
        HashMap<K, C0223a<K, V>> hashMap = this.f16214b;
        C0223a<K, V> aVar = hashMap.get(k10);
        if (aVar == null) {
            aVar = new C0223a<>(k10);
            hashMap.put(k10, aVar);
        }
        C0223a aVar2 = aVar;
        b(aVar2);
        return aVar2.f();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LinkedMultimap( ");
        C0223a<K, V> c10 = this.f16213a.c();
        while (!Intrinsics.a(c10, this.f16213a)) {
            sb2.append('{');
            sb2.append(c10.b());
            sb2.append(':');
            sb2.append(c10.e());
            sb2.append('}');
            c10 = c10.c();
            if (!Intrinsics.a(c10, this.f16213a)) {
                sb2.append(", ");
            }
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
