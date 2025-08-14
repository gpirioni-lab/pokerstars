package r4;

import java.util.Arrays;
import java.util.List;
import y4.a;

abstract class n<V, O> implements m<V, O> {

    /* renamed from: a  reason: collision with root package name */
    final List<a<V>> f14268a;

    n(List<a<V>> list) {
        this.f14268a = list;
    }

    public List<a<V>> b() {
        return this.f14268a;
    }

    public boolean d() {
        return this.f14268a.isEmpty() || (this.f14268a.size() == 1 && this.f14268a.get(0).i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f14268a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f14268a.toArray()));
        }
        return sb2.toString();
    }
}
