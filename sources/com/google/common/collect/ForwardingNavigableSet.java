package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    @Beta
    protected class StandardDescendingSet extends Sets.DescendingSet<E> {
        public StandardDescendingSet(ForwardingNavigableSet forwardingNavigableSet) {
            super(forwardingNavigableSet);
        }
    }

    protected ForwardingNavigableSet() {
    }

    public E ceiling(@ParametricNullness E e10) {
        return delegate().ceiling(e10);
    }

    /* access modifiers changed from: protected */
    public abstract NavigableSet<E> delegate();

    public Iterator<E> descendingIterator() {
        return delegate().descendingIterator();
    }

    public NavigableSet<E> descendingSet() {
        return delegate().descendingSet();
    }

    public E floor(@ParametricNullness E e10) {
        return delegate().floor(e10);
    }

    public NavigableSet<E> headSet(@ParametricNullness E e10, boolean z10) {
        return delegate().headSet(e10, z10);
    }

    public E higher(@ParametricNullness E e10) {
        return delegate().higher(e10);
    }

    public E lower(@ParametricNullness E e10) {
        return delegate().lower(e10);
    }

    public E pollFirst() {
        return delegate().pollFirst();
    }

    public E pollLast() {
        return delegate().pollLast();
    }

    /* access modifiers changed from: protected */
    public E standardCeiling(@ParametricNullness E e10) {
        return Iterators.getNext(tailSet(e10, true).iterator(), null);
    }

    /* access modifiers changed from: protected */
    @ParametricNullness
    public E standardFirst() {
        return iterator().next();
    }

    /* access modifiers changed from: protected */
    public E standardFloor(@ParametricNullness E e10) {
        return Iterators.getNext(headSet(e10, true).descendingIterator(), null);
    }

    /* access modifiers changed from: protected */
    public SortedSet<E> standardHeadSet(@ParametricNullness E e10) {
        return headSet(e10, false);
    }

    /* access modifiers changed from: protected */
    public E standardHigher(@ParametricNullness E e10) {
        return Iterators.getNext(tailSet(e10, false).iterator(), null);
    }

    /* access modifiers changed from: protected */
    @ParametricNullness
    public E standardLast() {
        return descendingIterator().next();
    }

    /* access modifiers changed from: protected */
    public E standardLower(@ParametricNullness E e10) {
        return Iterators.getNext(headSet(e10, false).descendingIterator(), null);
    }

    /* access modifiers changed from: protected */
    public E standardPollFirst() {
        return Iterators.pollNext(iterator());
    }

    /* access modifiers changed from: protected */
    public E standardPollLast() {
        return Iterators.pollNext(descendingIterator());
    }

    /* access modifiers changed from: protected */
    @Beta
    public NavigableSet<E> standardSubSet(@ParametricNullness E e10, boolean z10, @ParametricNullness E e11, boolean z11) {
        return tailSet(e10, z10).headSet(e11, z11);
    }

    /* access modifiers changed from: protected */
    public SortedSet<E> standardTailSet(@ParametricNullness E e10) {
        return tailSet(e10, true);
    }

    public NavigableSet<E> subSet(@ParametricNullness E e10, boolean z10, @ParametricNullness E e11, boolean z11) {
        return delegate().subSet(e10, z10, e11, z11);
    }

    public NavigableSet<E> tailSet(@ParametricNullness E e10, boolean z10) {
        return delegate().tailSet(e10, z10);
    }

    /* access modifiers changed from: protected */
    public SortedSet<E> standardSubSet(@ParametricNullness E e10, @ParametricNullness E e11) {
        return subSet(e10, true, e11, false);
    }
}
