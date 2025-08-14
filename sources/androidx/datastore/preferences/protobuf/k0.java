package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
import java.io.IOException;

public class k0<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f5120a;

    /* renamed from: b  reason: collision with root package name */
    private final K f5121b;

    /* renamed from: c  reason: collision with root package name */
    private final V f5122c;

    static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public final t1.b f5123a;

        /* renamed from: b  reason: collision with root package name */
        public final K f5124b;

        /* renamed from: c  reason: collision with root package name */
        public final t1.b f5125c;

        /* renamed from: d  reason: collision with root package name */
        public final V f5126d;

        public a(t1.b bVar, K k10, t1.b bVar2, V v10) {
            this.f5123a = bVar;
            this.f5124b = k10;
            this.f5125c = bVar2;
            this.f5126d = v10;
        }
    }

    private k0(t1.b bVar, K k10, t1.b bVar2, V v10) {
        this.f5120a = new a<>(bVar, k10, bVar2, v10);
        this.f5121b = k10;
        this.f5122c = v10;
    }

    static <K, V> int b(a<K, V> aVar, K k10, V v10) {
        return u.d(aVar.f5123a, 1, k10) + u.d(aVar.f5125c, 2, v10);
    }

    public static <K, V> k0<K, V> d(t1.b bVar, K k10, t1.b bVar2, V v10) {
        return new k0<>(bVar, k10, bVar2, v10);
    }

    static <K, V> void e(k kVar, a<K, V> aVar, K k10, V v10) throws IOException {
        u.z(kVar, aVar.f5123a, 1, k10);
        u.z(kVar, aVar.f5125c, 2, v10);
    }

    public int a(int i10, K k10, V v10) {
        return k.V(i10) + k.C(b(this.f5120a, k10, v10));
    }

    /* access modifiers changed from: package-private */
    public a<K, V> c() {
        return this.f5120a;
    }
}
