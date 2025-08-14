package j5;

import b5.j;
import com.pokerstars.mpsrv.mpsrvConstants;
import f5.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.t0;
import okio.g;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\"\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u0004H\u0002J<\u0010\f\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u0004H\u0002J\"\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J2\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002J \u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00042\u0006\u0010\u0013\u001a\u00020\rJ2\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00042\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u0004J\u0006\u0010\u0016\u001a\u00020\u0006R&\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R)\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001f\u0010$R$\u0010*\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b\u0019\u0010)R$\u0010+\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b#\u0010)¨\u0006."}, d2 = {"Lj5/d;", "", "", "", "Lcom/apollographql/apollo3/internal/JsonMap;", "incrementalItem", "", "h", "", "Lcom/apollographql/apollo3/internal/MutableJsonMap;", "destination", "map", "a", "Lokio/g;", "json", "e", "", "path", "i", "payload", "g", "f", "j", "Ljava/util/Map;", "_merged", "b", "getMerged", "()Ljava/util/Map;", "merged", "", "Lb5/j;", "c", "Ljava/util/Set;", "_mergedFragmentIds", "", "d", "()Ljava/util/Set;", "mergedFragmentIds", "", "<set-?>", "Z", "()Z", "hasNext", "isEmptyPayload", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f11762a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f11763b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Set<j> f11764c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Set<j> f11765d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11766e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11767f;

    public d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f11762a = linkedHashMap;
        this.f11763b = linkedHashMap;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f11764c = linkedHashSet;
        this.f11765d = linkedHashSet;
    }

    private final void a(Map<String, Object> map, Map<String, ? extends Object> map2) {
        Map map3;
        for (Map.Entry next : map2.entrySet()) {
            String str = (String) next.getKey();
            Object value = next.getValue();
            if (!map.containsKey(str) || !t0.n(map.get(str))) {
                map.put(str, value);
            } else {
                Map d10 = t0.d(map.get(str));
                if (value instanceof Map) {
                    map3 = (Map) value;
                } else {
                    map3 = null;
                }
                if (map3 != null) {
                    a(d10, map3);
                } else {
                    throw new IllegalStateException(('\'' + str + "' is an object in destination but not in map").toString());
                }
            }
        }
    }

    private final Map<String, Object> e(g gVar) {
        return (Map) a.d(new f5.d(gVar));
    }

    private final void h(Map<String, ? extends Object> map) {
        Map map2 = (Map) map.get("data");
        List list = (List) map.get(mpsrvConstants.PYRInfoParamPath);
        Map map3 = (Map) this.f11763b.get("data");
        if (map2 != null) {
            a(t0.d(i(map3, list)), map2);
            this.f11764c.add(new j(list, (String) map.get("label")));
        }
    }

    private final Object i(Map<String, ? extends Object> map, List<? extends Object> list) {
        Object obj;
        Object obj2 = map;
        for (Object next : list) {
            if (obj2 instanceof List) {
                obj = ((List) obj2).get(((Integer) next).intValue());
            } else {
                obj = ((Map) obj2).get(next);
            }
            obj2 = obj;
        }
        return obj2;
    }

    public final boolean b() {
        return this.f11766e;
    }

    @NotNull
    public final Set<j> c() {
        return this.f11765d;
    }

    public final boolean d() {
        return this.f11767f;
    }

    @NotNull
    public final Map<String, Object> f(@NotNull Map<String, ? extends Object> map) {
        List<Map> list;
        List list2;
        Map map2;
        if (this.f11763b.isEmpty()) {
            this.f11762a.putAll(map);
            return this.f11763b;
        }
        Object obj = map.get("incremental");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        boolean z10 = false;
        if (list == null) {
            this.f11767f = true;
        } else {
            this.f11767f = false;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map map3 : list) {
                h(map3);
                Object obj2 = map3.get("errors");
                if (obj2 instanceof List) {
                    list2 = (List) obj2;
                } else {
                    list2 = null;
                }
                if (list2 != null) {
                    boolean unused = w.z(arrayList, list2);
                }
                Object obj3 = map3.get("extensions");
                if (obj3 instanceof Map) {
                    map2 = (Map) obj3;
                } else {
                    map2 = null;
                }
                if (map2 != null) {
                    arrayList2.add(map2);
                }
            }
            if (!arrayList.isEmpty()) {
                this.f11762a.put("errors", arrayList);
            } else {
                this.f11762a.remove("errors");
            }
            if (!arrayList2.isEmpty()) {
                this.f11762a.put("extensions", m0.f(y.a("incremental", arrayList2)));
            } else {
                this.f11762a.remove("extensions");
            }
        }
        Boolean bool = (Boolean) map.get("hasNext");
        if (bool != null) {
            z10 = bool.booleanValue();
        }
        this.f11766e = z10;
        return this.f11763b;
    }

    @NotNull
    public final Map<String, Object> g(@NotNull g gVar) {
        return f(e(gVar));
    }

    public final void j() {
        this.f11762a.clear();
        this.f11764c.clear();
        this.f11766e = true;
        this.f11767f = false;
    }
}
