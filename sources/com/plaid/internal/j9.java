package com.plaid.internal;

import android.util.LruCache;
import org.jetbrains.annotations.NotNull;

public final class j9<K, V> implements k1<K, V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final LruCache<K, V> f22577a = new LruCache<>(10);

    public void a(K k10, V v10) {
        this.f22577a.put(k10, v10);
    }

    public void clear() {
        this.f22577a.evictAll();
    }

    public V a(K k10) {
        return this.f22577a.get(k10);
    }
}
