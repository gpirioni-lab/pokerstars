package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.k0;
import java.util.Map;

class n0 implements m0 {
    n0() {
    }

    private static <K, V> int a(int i10, Object obj, Object obj2) {
        l0 l0Var = (l0) obj;
        k0 k0Var = (k0) obj2;
        int i11 = 0;
        if (l0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : l0Var.entrySet()) {
            i11 += k0Var.a(i10, entry.getKey(), entry.getValue());
        }
        return i11;
    }

    private static <K, V> l0<K, V> b(Object obj, Object obj2) {
        l0<K, V> l0Var = (l0) obj;
        l0 l0Var2 = (l0) obj2;
        if (!l0Var2.isEmpty()) {
            if (!l0Var.j()) {
                l0Var = l0Var.m();
            }
            l0Var.l(l0Var2);
        }
        return l0Var;
    }

    public Map<?, ?> forMapData(Object obj) {
        return (l0) obj;
    }

    public k0.a<?, ?> forMapMetadata(Object obj) {
        return ((k0) obj).c();
    }

    public Map<?, ?> forMutableMapData(Object obj) {
        return (l0) obj;
    }

    public int getSerializedSize(int i10, Object obj, Object obj2) {
        return a(i10, obj, obj2);
    }

    public boolean isImmutable(Object obj) {
        return !((l0) obj).j();
    }

    public Object mergeFrom(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    public Object newMapField(Object obj) {
        return l0.e().m();
    }

    public Object toImmutable(Object obj) {
        ((l0) obj).k();
        return obj;
    }
}
