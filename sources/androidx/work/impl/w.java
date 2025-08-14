package androidx.work.impl;

import androidx.work.impl.model.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r3.l;
import r3.u;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/w;", "", "Lr3/l;", "id", "Landroidx/work/impl/v;", "e", "b", "", "workSpecId", "", "c", "", "a", "Landroidx/work/impl/model/a;", "spec", "d", "Ljava/lang/Object;", "lock", "", "Ljava/util/Map;", "runs", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f7700a = new Object();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<l, v> f7701b = new LinkedHashMap();

    public final boolean a(@NotNull l lVar) {
        boolean containsKey;
        synchronized (this.f7700a) {
            containsKey = this.f7701b.containsKey(lVar);
        }
        return containsKey;
    }

    public final v b(@NotNull l lVar) {
        v remove;
        synchronized (this.f7700a) {
            remove = this.f7701b.remove(lVar);
        }
        return remove;
    }

    @NotNull
    public final List<v> c(@NotNull String str) {
        List<v> T0;
        synchronized (this.f7700a) {
            Map<l, v> map = this.f7701b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : map.entrySet()) {
                if (Intrinsics.a(((l) next.getKey()).b(), str)) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            for (l remove : linkedHashMap.keySet()) {
                this.f7701b.remove(remove);
            }
            T0 = z.T0(linkedHashMap.values());
        }
        return T0;
    }

    @NotNull
    public final v d(@NotNull a aVar) {
        return e(u.a(aVar));
    }

    @NotNull
    public final v e(@NotNull l lVar) {
        v vVar;
        synchronized (this.f7700a) {
            Map<l, v> map = this.f7701b;
            v vVar2 = map.get(lVar);
            if (vVar2 == null) {
                vVar2 = new v(lVar);
                map.put(lVar, vVar2);
            }
            vVar = vVar2;
        }
        return vVar;
    }
}
