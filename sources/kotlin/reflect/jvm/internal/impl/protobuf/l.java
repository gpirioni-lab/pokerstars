package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

public class l extends m {

    /* renamed from: e  reason: collision with root package name */
    private final q f42729e;

    static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: a  reason: collision with root package name */
        private Map.Entry<K, l> f42730a;

        public K getKey() {
            return this.f42730a.getKey();
        }

        public Object getValue() {
            l value = this.f42730a.getValue();
            if (value == null) {
                return null;
            }
            return value.e();
        }

        public Object setValue(Object obj) {
            if (obj instanceof q) {
                return this.f42730a.getValue().d((q) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, l> entry) {
            this.f42730a = entry;
        }
    }

    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a  reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f42731a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f42731a = it;
        }

        /* renamed from: a */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f42731a.next();
            if (next.getValue() instanceof l) {
                return new b(next);
            }
            return next;
        }

        public boolean hasNext() {
            return this.f42731a.hasNext();
        }

        public void remove() {
            this.f42731a.remove();
        }
    }

    public q e() {
        return c(this.f42729e);
    }

    public boolean equals(Object obj) {
        return e().equals(obj);
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return e().toString();
    }
}
