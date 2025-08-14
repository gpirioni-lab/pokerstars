package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    protected ForwardingList() {
    }

    public void add(int i10, @ParametricNullness E e10) {
        delegate().add(i10, e10);
    }

    @CanIgnoreReturnValue
    public boolean addAll(int i10, Collection<? extends E> collection) {
        return delegate().addAll(i10, collection);
    }

    /* access modifiers changed from: protected */
    public abstract List<E> delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @ParametricNullness
    public E get(int i10) {
        return delegate().get(i10);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public int indexOf(Object obj) {
        return delegate().indexOf(obj);
    }

    public int lastIndexOf(Object obj) {
        return delegate().lastIndexOf(obj);
    }

    public ListIterator<E> listIterator() {
        return delegate().listIterator();
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    public E remove(int i10) {
        return delegate().remove(i10);
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    public E set(int i10, @ParametricNullness E e10) {
        return delegate().set(i10, e10);
    }

    /* access modifiers changed from: protected */
    public boolean standardAdd(@ParametricNullness E e10) {
        add(size(), e10);
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean standardAddAll(int i10, Iterable<? extends E> iterable) {
        return Lists.addAllImpl(this, i10, iterable);
    }

    /* access modifiers changed from: protected */
    @Beta
    public boolean standardEquals(Object obj) {
        return Lists.equalsImpl(this, obj);
    }

    /* access modifiers changed from: protected */
    @Beta
    public int standardHashCode() {
        return Lists.hashCodeImpl(this);
    }

    /* access modifiers changed from: protected */
    public int standardIndexOf(Object obj) {
        return Lists.indexOfImpl(this, obj);
    }

    /* access modifiers changed from: protected */
    public Iterator<E> standardIterator() {
        return listIterator();
    }

    /* access modifiers changed from: protected */
    public int standardLastIndexOf(Object obj) {
        return Lists.lastIndexOfImpl(this, obj);
    }

    /* access modifiers changed from: protected */
    public ListIterator<E> standardListIterator() {
        return listIterator(0);
    }

    /* access modifiers changed from: protected */
    @Beta
    public List<E> standardSubList(int i10, int i11) {
        return Lists.subListImpl(this, i10, i11);
    }

    public List<E> subList(int i10, int i11) {
        return delegate().subList(i10, i11);
    }

    public ListIterator<E> listIterator(int i10) {
        return delegate().listIterator(i10);
    }

    /* access modifiers changed from: protected */
    @Beta
    public ListIterator<E> standardListIterator(int i10) {
        return Lists.listIteratorImpl(this, i10);
    }
}
