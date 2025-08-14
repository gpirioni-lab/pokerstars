package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedMap;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V> {

    @Beta
    protected class StandardDescendingMap extends Maps.DescendingMap<K, V> {
        public StandardDescendingMap() {
        }

        /* access modifiers changed from: protected */
        public Iterator<Map.Entry<K, V>> entryIterator() {
            return new Iterator<Map.Entry<K, V>>() {
                private Map.Entry<K, V> nextOrNull;
                private Map.Entry<K, V> toRemove = null;

                {
                    this.nextOrNull = StandardDescendingMap.this.forward().lastEntry();
                }

                public boolean hasNext() {
                    return this.nextOrNull != null;
                }

                public void remove() {
                    if (this.toRemove != null) {
                        StandardDescendingMap.this.forward().remove(this.toRemove.getKey());
                        this.toRemove = null;
                        return;
                    }
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }

                public Map.Entry<K, V> next() {
                    Map.Entry<K, V> entry = this.nextOrNull;
                    if (entry != null) {
                        this.toRemove = entry;
                        this.nextOrNull = StandardDescendingMap.this.forward().lowerEntry(this.nextOrNull.getKey());
                        return entry;
                    }
                    throw new NoSuchElementException();
                }
            };
        }

        /* access modifiers changed from: package-private */
        public NavigableMap<K, V> forward() {
            return ForwardingNavigableMap.this;
        }
    }

    @Beta
    protected class StandardNavigableKeySet extends Maps.NavigableKeySet<K, V> {
        public StandardNavigableKeySet(ForwardingNavigableMap forwardingNavigableMap) {
            super(forwardingNavigableMap);
        }
    }

    protected ForwardingNavigableMap() {
    }

    public Map.Entry<K, V> ceilingEntry(@ParametricNullness K k10) {
        return delegate().ceilingEntry(k10);
    }

    public K ceilingKey(@ParametricNullness K k10) {
        return delegate().ceilingKey(k10);
    }

    /* access modifiers changed from: protected */
    public abstract NavigableMap<K, V> delegate();

    public NavigableSet<K> descendingKeySet() {
        return delegate().descendingKeySet();
    }

    public NavigableMap<K, V> descendingMap() {
        return delegate().descendingMap();
    }

    public Map.Entry<K, V> firstEntry() {
        return delegate().firstEntry();
    }

    public Map.Entry<K, V> floorEntry(@ParametricNullness K k10) {
        return delegate().floorEntry(k10);
    }

    public K floorKey(@ParametricNullness K k10) {
        return delegate().floorKey(k10);
    }

    public NavigableMap<K, V> headMap(@ParametricNullness K k10, boolean z10) {
        return delegate().headMap(k10, z10);
    }

    public Map.Entry<K, V> higherEntry(@ParametricNullness K k10) {
        return delegate().higherEntry(k10);
    }

    public K higherKey(@ParametricNullness K k10) {
        return delegate().higherKey(k10);
    }

    public Map.Entry<K, V> lastEntry() {
        return delegate().lastEntry();
    }

    public Map.Entry<K, V> lowerEntry(@ParametricNullness K k10) {
        return delegate().lowerEntry(k10);
    }

    public K lowerKey(@ParametricNullness K k10) {
        return delegate().lowerKey(k10);
    }

    public NavigableSet<K> navigableKeySet() {
        return delegate().navigableKeySet();
    }

    public Map.Entry<K, V> pollFirstEntry() {
        return delegate().pollFirstEntry();
    }

    public Map.Entry<K, V> pollLastEntry() {
        return delegate().pollLastEntry();
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardCeilingEntry(@ParametricNullness K k10) {
        return tailMap(k10, true).firstEntry();
    }

    /* access modifiers changed from: protected */
    public K standardCeilingKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(ceilingEntry(k10));
    }

    /* access modifiers changed from: protected */
    @Beta
    public NavigableSet<K> standardDescendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardFirstEntry() {
        return (Map.Entry) Iterables.getFirst(entrySet(), null);
    }

    /* access modifiers changed from: protected */
    public K standardFirstKey() {
        Map.Entry firstEntry = firstEntry();
        if (firstEntry != null) {
            return firstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardFloorEntry(@ParametricNullness K k10) {
        return headMap(k10, true).lastEntry();
    }

    /* access modifiers changed from: protected */
    public K standardFloorKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(floorEntry(k10));
    }

    /* access modifiers changed from: protected */
    public SortedMap<K, V> standardHeadMap(@ParametricNullness K k10) {
        return headMap(k10, false);
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardHigherEntry(@ParametricNullness K k10) {
        return tailMap(k10, false).firstEntry();
    }

    /* access modifiers changed from: protected */
    public K standardHigherKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(higherEntry(k10));
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardLastEntry() {
        return (Map.Entry) Iterables.getFirst(descendingMap().entrySet(), null);
    }

    /* access modifiers changed from: protected */
    public K standardLastKey() {
        Map.Entry lastEntry = lastEntry();
        if (lastEntry != null) {
            return lastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardLowerEntry(@ParametricNullness K k10) {
        return headMap(k10, false).lastEntry();
    }

    /* access modifiers changed from: protected */
    public K standardLowerKey(@ParametricNullness K k10) {
        return Maps.keyOrNull(lowerEntry(k10));
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardPollFirstEntry() {
        return (Map.Entry) Iterators.pollNext(entrySet().iterator());
    }

    /* access modifiers changed from: protected */
    public Map.Entry<K, V> standardPollLastEntry() {
        return (Map.Entry) Iterators.pollNext(descendingMap().entrySet().iterator());
    }

    /* access modifiers changed from: protected */
    public SortedMap<K, V> standardSubMap(@ParametricNullness K k10, @ParametricNullness K k11) {
        return subMap(k10, true, k11, false);
    }

    /* access modifiers changed from: protected */
    public SortedMap<K, V> standardTailMap(@ParametricNullness K k10) {
        return tailMap(k10, true);
    }

    public NavigableMap<K, V> subMap(@ParametricNullness K k10, boolean z10, @ParametricNullness K k11, boolean z11) {
        return delegate().subMap(k10, z10, k11, z11);
    }

    public NavigableMap<K, V> tailMap(@ParametricNullness K k10, boolean z10) {
        return delegate().tailMap(k10, z10);
    }
}
