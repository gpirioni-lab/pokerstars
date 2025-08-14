package xl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import ml.k;
import nm.c;
import nm.d;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f46817a = new g();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<c, f> f46818b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<f, List<f>> f46819c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Set<c> f46820d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Set<f> f46821e;

    static {
        d dVar = k.a.f43961s;
        c cVar = k.a.Z;
        Map<c, f> l10 = n0.l(y.a(h.d(dVar, AppMeasurementSdk.ConditionalUserProperty.NAME), f.m(AppMeasurementSdk.ConditionalUserProperty.NAME)), y.a(h.d(dVar, "ordinal"), f.m("ordinal")), y.a(h.c(k.a.V, "size"), f.m("size")), y.a(h.c(cVar, "size"), f.m("size")), y.a(h.d(k.a.f43937g, "length"), f.m("length")), y.a(h.c(cVar, UserMetadata.KEYDATA_FILENAME), f.m("keySet")), y.a(h.c(cVar, "values"), f.m("values")), y.a(h.c(cVar, RemoteConfigConstants.ResponseFieldKey.ENTRIES), f.m("entrySet")));
        f46818b = l10;
        Set<Map.Entry<c, f>> entrySet = l10.entrySet();
        ArrayList<Pair> arrayList = new ArrayList<>(s.u(entrySet, 10));
        for (Map.Entry entry : entrySet) {
            arrayList.add(new Pair(((c) entry.getKey()).g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            f fVar = (f) pair.d();
            Object obj = linkedHashMap.get(fVar);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(fVar, obj);
            }
            ((List) obj).add((f) pair.c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), z.Y((Iterable) entry2.getValue()));
        }
        f46819c = linkedHashMap2;
        Set<c> keySet = f46818b.keySet();
        f46820d = keySet;
        ArrayList arrayList2 = new ArrayList(s.u(keySet, 10));
        for (c g10 : keySet) {
            arrayList2.add(g10.g());
        }
        f46821e = z.X0(arrayList2);
    }

    private g() {
    }

    @NotNull
    public final Map<c, f> a() {
        return f46818b;
    }

    @NotNull
    public final List<f> b(@NotNull f fVar) {
        List<f> list = f46819c.get(fVar);
        return list == null ? r.j() : list;
    }

    @NotNull
    public final Set<c> c() {
        return f46820d;
    }

    @NotNull
    public final Set<f> d() {
        return f46821e;
    }
}
