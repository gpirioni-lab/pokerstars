package f4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \b2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001:\u0003\u0013\u0019\bB\u001d\b\u0002\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\u0016\u0010\u0017B\t\b\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u0006\u0010\u0006\u001a\u00020\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007J\u001b\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\tH\u0002J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0006\u0010\u0012\u001a\u00020\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lf4/l;", "", "Lkotlin/Pair;", "", "Lf4/l$c;", "", "isEmpty", "", "c", "", "iterator", "", "other", "equals", "", "hashCode", "toString", "Lf4/l$a;", "d", "a", "Ljava/util/Map;", "map", "<init>", "(Ljava/util/Map;)V", "()V", "b", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class l implements Iterable<Pair<? extends String, ? extends c>>, dl.a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final l f11248b = new l();

    /* renamed from: c  reason: collision with root package name */
    public static final b f11249c = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, c> f11250a;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0003\u001a\u00020\u0002R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007¨\u0006\f"}, d2 = {"Lf4/l$a;", "", "Lf4/l;", "a", "", "", "Lf4/l$c;", "Ljava/util/Map;", "map", "parameters", "<init>", "(Lf4/l;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, c> f11251a;

        public a(@NotNull l lVar) {
            this.f11251a = n0.z(lVar.f11250a);
        }

        @NotNull
        public final l a() {
            return new l(n0.v(this.f11251a), (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lf4/l$b;", "", "Lf4/l;", "EMPTY", "Lf4/l;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lf4/l$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "value", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Object f11252a;

        /* renamed from: b  reason: collision with root package name */
        private final String f11253b;

        public final String a() {
            return this.f11253b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f11252a, cVar.f11252a) && Intrinsics.a(this.f11253b, cVar.f11253b);
        }

        public int hashCode() {
            Object obj = this.f11252a;
            int i10 = 0;
            int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
            String str = this.f11253b;
            if (str != null) {
                i10 = str.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "Entry(value=" + this.f11252a + ", cacheKey=" + this.f11253b + ")";
        }
    }

    private l(Map<String, c> map) {
        this.f11250a = map;
    }

    @NotNull
    public final Map<String, String> c() {
        if (isEmpty()) {
            return n0.i();
        }
        Map<String, c> map = this.f11250a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            String a10 = ((c) next.getValue()).a();
            if (a10 != null) {
                linkedHashMap.put(next.getKey(), a10);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final a d() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof l) && Intrinsics.a(this.f11250a, ((l) obj).f11250a));
    }

    public int hashCode() {
        return this.f11250a.hashCode();
    }

    public final boolean isEmpty() {
        return this.f11250a.isEmpty();
    }

    @NotNull
    public Iterator<Pair<String, c>> iterator() {
        Map<String, c> map = this.f11250a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            arrayList.add(y.a((String) next.getKey(), (c) next.getValue()));
        }
        return arrayList.iterator();
    }

    @NotNull
    public String toString() {
        return "Parameters(map=" + this.f11250a + ')';
    }

    public /* synthetic */ l(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public l() {
        this(n0.i());
    }
}
