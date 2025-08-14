package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractNavigableMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> implements NavigableMap<K, V> {

    private final class DescendingMap extends Maps.DescendingMap<K, V> {
        private DescendingMap() {
        }

        /* access modifiers changed from: package-private */
        public Iterator<Map.Entry<K, V>> entryIterator() {
            return AbstractNavigableMap.this.descendingEntryIterator();
        }

        /* access modifiers changed from: package-private */
        public NavigableMap<K, V> forward() {
            return AbstractNavigableMap.this;
        }
    }

    AbstractNavigableMap() {
    }

    public Map.Entry<K, V> ceilingEntry(@ParametricNullness K k10) {
        return tailMap(k10, true).firstEntry();
    }

    public K ceilingKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(ceilingEntry(k10));
    }

    /* access modifiers changed from: package-private */
    public abstract Iterator<Map.Entry<K, V>> descendingEntryIterator();

    public NavigableSet<K> descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    public NavigableMap<K, V> descendingMap() {
        return new DescendingMap();
    }

    public Map.Entry<K, V> firstEntry() {
        return (Map.Entry) Iterators.getNext(entryIterator(), null);
    }

    @ParametricNullness
    public K firstKey() {
        Map.Entry firstEntry = firstEntry();
        if (firstEntry != null) {
            return firstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    public Map.Entry<K, V> floorEntry(@ParametricNullness K k10) {
        return headMap(k10, true).lastEntry();
    }

    public K floorKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(floorEntry(k10));
    }

    public abstract V get(Object obj);

    public SortedMap<K, V> headMap(@ParametricNullness K k10) {
        return headMap(k10, false);
    }

    public Map.Entry<K, V> higherEntry(@ParametricNullness K k10) {
        return tailMap(k10, false).firstEntry();
    }

    public K higherKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(higherEntry(k10));
    }

    public Set<K> keySet() {
        return navigableKeySet();
    }

    public Map.Entry<K, V> lastEntry() {
        return (Map.Entry) Iterators.getNext(descendingEntryIterator(), null);
    }

    @ParametricNullness
    public K lastKey() {
        Map.Entry lastEntry = lastEntry();
        if (lastEntry != null) {
            return lastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    public Map.Entry<K, V> lowerEntry(@ParametricNullness K k10) {
        return headMap(k10, false).lastEntry();
    }

    public K lowerKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(lowerEntry(k10));
    }

    public NavigableSet<K> navigableKeySet() {
        return new Maps.NavigableKeySet(this);
    }

    public Map.Entry<K, V> pollFirstEntry() {
        return (Map.Entry) Iterators.pollNext(entryIterator());
    }

    public Map.Entry<K, V> pollLastEntry() {
        return (Map.Entry) Iterators.pollNext(descendingEntryIterator());
    }

    public SortedMap<K, V> subMap(@ParametricNullness K k10, @ParametricNullness K k11) {
        return subMap(k10, true, k11, false);
    }

    public SortedMap<K, V> tailMap(@ParametricNullness K k10) {
        return tailMap(k10, true);
    }
}
