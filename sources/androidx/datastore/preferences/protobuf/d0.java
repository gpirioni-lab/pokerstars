package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

public class d0 extends e0 {

    /* renamed from: f  reason: collision with root package name */
    private final r0 f5004f;

    static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: a  reason: collision with root package name */
        private Map.Entry<K, d0> f5005a;

        public d0 a() {
            return this.f5005a.getValue();
        }

        public K getKey() {
            return this.f5005a.getKey();
        }

        public Object getValue() {
            d0 value = this.f5005a.getValue();
            if (value == null) {
                return null;
            }
            return value.f();
        }

        public Object setValue(Object obj) {
            if (obj instanceof r0) {
                return this.f5005a.getValue().d((r0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, d0> entry) {
            this.f5005a = entry;
        }
    }

    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a  reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f5006a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f5006a = it;
        }

        /* renamed from: a */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f5006a.next();
            if (next.getValue() instanceof d0) {
                return new b(next);
            }
            return next;
        }

        public boolean hasNext() {
            return this.f5006a.hasNext();
        }

        public void remove() {
            this.f5006a.remove();
        }
    }

    public boolean equals(Object obj) {
        return f().equals(obj);
    }

    public r0 f() {
        return c(this.f5004f);
    }

    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f().toString();
    }
}
