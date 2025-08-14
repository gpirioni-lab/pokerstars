package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SetMultimap<K, V> extends Multimap<K, V> {
    Map<K, Collection<V>> asMap();

    /* bridge */ /* synthetic */ Collection entries();

    Set<Map.Entry<K, V>> entries();

    boolean equals(Object obj);

    /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj);

    Set<V> get(@ParametricNullness K k10);

    @CanIgnoreReturnValue
    /* bridge */ /* synthetic */ Collection removeAll(Object obj);

    @CanIgnoreReturnValue
    Set<V> removeAll(Object obj);

    @CanIgnoreReturnValue
    /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable);

    @CanIgnoreReturnValue
    Set<V> replaceValues(@ParametricNullness K k10, Iterable<? extends V> iterable);
}
