package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class c<T> implements Iterator<T>, Iterable<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T[] f10619a;

    /* renamed from: b  reason: collision with root package name */
    private int f10620b = 0;

    public c(T[] tArr) {
        this.f10619a = tArr;
    }

    public boolean hasNext() {
        return this.f10620b < this.f10619a.length;
    }

    public Iterator<T> iterator() {
        return this;
    }

    public T next() {
        int i10 = this.f10620b;
        T[] tArr = this.f10619a;
        if (i10 < tArr.length) {
            this.f10620b = i10 + 1;
            return tArr[i10];
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
