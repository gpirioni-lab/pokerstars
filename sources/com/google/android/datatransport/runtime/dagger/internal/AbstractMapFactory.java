package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import qk.a;

abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    /* access modifiers changed from: private */
    public final Map<K, a<V>> contributingMap;

    public static abstract class Builder<K, V, V2> {
        final LinkedHashMap<K, a<V>> map;

        Builder(int i10) {
            this.map = DaggerCollections.newLinkedHashMapWithExpectedSize(i10);
        }

        /* access modifiers changed from: package-private */
        public Builder<K, V, V2> put(K k10, a<V> aVar) {
            this.map.put(Preconditions.checkNotNull(k10, "key"), Preconditions.checkNotNull(aVar, "provider"));
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder<K, V, V2> putAll(a<Map<K, V2>> aVar) {
            if (aVar instanceof DelegateFactory) {
                return putAll(((DelegateFactory) aVar).getDelegate());
            }
            this.map.putAll(((AbstractMapFactory) aVar).contributingMap);
            return this;
        }
    }

    AbstractMapFactory(Map<K, a<V>> map) {
        this.contributingMap = Collections.unmodifiableMap(map);
    }

    /* access modifiers changed from: package-private */
    public final Map<K, a<V>> contributingMap() {
        return this.contributingMap;
    }

    public abstract /* synthetic */ Object get();
}
