package org.apache.commons.collections4.iterators;

import eo.b;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class LoopingListIterator<E> implements ListIterator, b, Iterator {

    /* renamed from: a  reason: collision with root package name */
    private final List<E> f44656a;

    /* renamed from: b  reason: collision with root package name */
    private ListIterator<E> f44657b;

    private void _reset() {
        this.f44657b = this.f44656a.listIterator();
    }

    public void a() {
        _reset();
    }

    public void add(E e10) {
        this.f44657b.add(e10);
    }

    public boolean hasNext() {
        return !this.f44656a.isEmpty();
    }

    public boolean hasPrevious() {
        return !this.f44656a.isEmpty();
    }

    public E next() {
        if (!this.f44656a.isEmpty()) {
            if (!this.f44657b.hasNext()) {
                a();
            }
            return this.f44657b.next();
        }
        throw new NoSuchElementException("There are no elements for this iterator to loop on");
    }

    public int nextIndex() {
        if (this.f44656a.isEmpty()) {
            throw new NoSuchElementException("There are no elements for this iterator to loop on");
        } else if (!this.f44657b.hasNext()) {
            return 0;
        } else {
            return this.f44657b.nextIndex();
        }
    }

    public E previous() {
        if (this.f44656a.isEmpty()) {
            throw new NoSuchElementException("There are no elements for this iterator to loop on");
        } else if (this.f44657b.hasPrevious()) {
            return this.f44657b.previous();
        } else {
            E e10 = null;
            while (this.f44657b.hasNext()) {
                e10 = this.f44657b.next();
            }
            this.f44657b.previous();
            return e10;
        }
    }

    public int previousIndex() {
        if (this.f44656a.isEmpty()) {
            throw new NoSuchElementException("There are no elements for this iterator to loop on");
        } else if (!this.f44657b.hasPrevious()) {
            return this.f44656a.size() - 1;
        } else {
            return this.f44657b.previousIndex();
        }
    }

    public void remove() {
        this.f44657b.remove();
    }

    public void set(E e10) {
        this.f44657b.set(e10);
    }
}
