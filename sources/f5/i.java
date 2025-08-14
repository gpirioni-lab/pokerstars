package f5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b(\u0010)J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001f\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\b\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\u000b\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\u0001H\u0016J\b\u0010\r\u001a\u00020\u0001H\u0016J\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0000H\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016R\u0018\u0010 \u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lf5/i;", "Lf5/g;", "", "other", "a", "T", "value", "E", "(Ljava/lang/Object;)Lf5/i;", "d", "i", "h", "f", "j", "", "name", "i0", "A", "", "D", "", "g", "", "m", "", "p", "Lf5/e;", "u", "b", "", "close", "Ljava/lang/Object;", "root", "Z", "rootSet", "", "Lf5/i$a;", "c", "Ljava/util/List;", "stack", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class i implements g {

    /* renamed from: a  reason: collision with root package name */
    private Object f11297a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11298b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<a> f11299c = new ArrayList();

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lf5/i$a;", "", "<init>", "()V", "a", "b", "Lf5/i$a$a;", "Lf5/i$a$b;", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static abstract class a {

        @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\f"}, d2 = {"Lf5/i$a$a;", "Lf5/i$a;", "", "toString", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "list", "<init>", "(Ljava/util/List;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
        /* renamed from: f5.i$a$a  reason: collision with other inner class name */
        public static final class C0143a extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final List<Object> f11300a;

            public C0143a(@NotNull List<Object> list) {
                super((DefaultConstructorMarker) null);
                this.f11300a = list;
            }

            @NotNull
            public final List<Object> a() {
                return this.f11300a;
            }

            @NotNull
            public String toString() {
                return "List (" + this.f11300a.size() + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u00002\u00020\u0001B'\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lf5/i$a$b;", "Lf5/i$a;", "", "toString", "", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "map", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "name", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
        public static final class b extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Map<String, Object> f11301a;

            /* renamed from: b  reason: collision with root package name */
            private String f11302b;

            public b(@NotNull Map<String, Object> map, String str) {
                super((DefaultConstructorMarker) null);
                this.f11301a = map;
                this.f11302b = str;
            }

            @NotNull
            public final Map<String, Object> a() {
                return this.f11301a;
            }

            public final String b() {
                return this.f11302b;
            }

            public final void c(String str) {
                this.f11302b = str;
            }

            @NotNull
            public String toString() {
                return "Map (" + this.f11302b + ')';
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final <T> i E(T t10) {
        a aVar = (a) z.v0(this.f11299c);
        boolean z10 = true;
        if (aVar instanceof a.b) {
            a.b bVar = (a.b) aVar;
            String b10 = bVar.b();
            if (b10 == null) {
                z10 = false;
            }
            if (z10) {
                if (bVar.a().containsKey(b10)) {
                    bVar.a().put(b10, a(bVar.a().get(b10), t10));
                } else {
                    bVar.a().put(b10, t10);
                }
                bVar.c((String) null);
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        } else if (aVar instanceof a.C0143a) {
            ((a.C0143a) aVar).a().add(t10);
        } else {
            this.f11297a = t10;
            this.f11298b = true;
        }
        return this;
    }

    private final Object a(Object obj, Object obj2) {
        boolean z10;
        if (obj == null) {
            return obj2;
        }
        if (obj2 == null) {
            return obj;
        }
        if (obj instanceof List) {
            if (obj2 instanceof List) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    IntRange k10 = r.k((Collection) obj);
                    ArrayList arrayList = new ArrayList(s.u(k10, 10));
                    Iterator it = k10.iterator();
                    while (it.hasNext()) {
                        int nextInt = ((h0) it).nextInt();
                        arrayList.add(a(list.get(nextInt), list2.get(nextInt)));
                    }
                    return arrayList;
                }
                throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
            }
            throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
        } else if (obj instanceof Map) {
            if (obj2 instanceof Map) {
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                Set<String> l10 = u0.l(map.keySet(), map2.keySet());
                ArrayList arrayList2 = new ArrayList(s.u(l10, 10));
                for (String str : l10) {
                    arrayList2.add(y.a(str, a(map.get(str), map2.get(str))));
                }
                return n0.t(arrayList2);
            }
            throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
        } else if (Intrinsics.a(obj, obj2)) {
            return obj;
        } else {
            throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
        }
    }

    @NotNull
    /* renamed from: A */
    public i s0(@NotNull String str) {
        return E(str);
    }

    @NotNull
    /* renamed from: D */
    public i M(boolean z10) {
        return E(Boolean.valueOf(z10));
    }

    @NotNull
    /* renamed from: b */
    public i R0() {
        return E((Object) null);
    }

    public void close() {
    }

    public final Object d() {
        if (this.f11298b) {
            return this.f11297a;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @NotNull
    public g f() {
        this.f11299c.add(new a.b(new LinkedHashMap(), (String) null));
        return this;
    }

    @NotNull
    /* renamed from: g */
    public i w(double d10) {
        return E(Double.valueOf(d10));
    }

    @NotNull
    public g h() {
        List<a> list = this.f11299c;
        a remove = list.remove(list.size() - 1);
        if (remove instanceof a.C0143a) {
            E(((a.C0143a) remove).a());
            return this;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @NotNull
    public g i() {
        this.f11299c.add(new a.C0143a(new ArrayList()));
        return this;
    }

    @NotNull
    public g i0(@NotNull String str) {
        boolean z10;
        a aVar = (a) z.t0(this.f11299c);
        if (aVar instanceof a.b) {
            a.b bVar = (a.b) aVar;
            if (bVar.b() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                bVar.c(str);
                return this;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @NotNull
    public g j() {
        List<a> list = this.f11299c;
        a remove = list.remove(list.size() - 1);
        if (remove instanceof a.b) {
            E(((a.b) remove).a());
            return this;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @NotNull
    /* renamed from: m */
    public i s(int i10) {
        return E(Integer.valueOf(i10));
    }

    @NotNull
    /* renamed from: p */
    public i r(long j10) {
        return E(Long.valueOf(j10));
    }

    @NotNull
    /* renamed from: u */
    public i I0(@NotNull e eVar) {
        return E(eVar);
    }
}
