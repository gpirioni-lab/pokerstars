package com.fasterxml.jackson.databind.util;

public abstract class PrimitiveArrayBuilder<T> {

    /* renamed from: a  reason: collision with root package name */
    protected T f10563a;

    /* renamed from: b  reason: collision with root package name */
    protected a<T> f10564b;

    /* renamed from: c  reason: collision with root package name */
    protected a<T> f10565c;

    /* renamed from: d  reason: collision with root package name */
    protected int f10566d;

    static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        final T f10567a;

        /* renamed from: b  reason: collision with root package name */
        final int f10568b;

        /* renamed from: c  reason: collision with root package name */
        a<T> f10569c;

        public a(T t10, int i10) {
            this.f10567a = t10;
            this.f10568b = i10;
        }

        public int a(T t10, int i10) {
            System.arraycopy(this.f10567a, 0, t10, i10, this.f10568b);
            return i10 + this.f10568b;
        }

        public T b() {
            return this.f10567a;
        }

        public void c(a<T> aVar) {
            if (this.f10569c == null) {
                this.f10569c = aVar;
                return;
            }
            throw new IllegalStateException();
        }

        public a<T> d() {
            return this.f10569c;
        }
    }

    protected PrimitiveArrayBuilder() {
    }

    /* access modifiers changed from: protected */
    public abstract T _constructArray(int i10);

    /* access modifiers changed from: protected */
    public void _reset() {
        a<T> aVar = this.f10565c;
        if (aVar != null) {
            this.f10563a = aVar.b();
        }
        this.f10565c = null;
        this.f10564b = null;
        this.f10566d = 0;
    }

    public final T a(T t10, int i10) {
        int i11;
        a<T> aVar = new a<>(t10, i10);
        if (this.f10564b == null) {
            this.f10565c = aVar;
            this.f10564b = aVar;
        } else {
            this.f10565c.c(aVar);
            this.f10565c = aVar;
        }
        this.f10566d += i10;
        if (i10 < 16384) {
            i11 = i10 + i10;
        } else {
            i11 = i10 + (i10 >> 2);
        }
        return _constructArray(i11);
    }

    public int b() {
        return this.f10566d;
    }

    public T c(T t10, int i10) {
        int i11 = this.f10566d + i10;
        T _constructArray = _constructArray(i11);
        int i12 = 0;
        for (a<T> aVar = this.f10564b; aVar != null; aVar = aVar.d()) {
            i12 = aVar.a(_constructArray, i12);
        }
        System.arraycopy(t10, 0, _constructArray, i12, i10);
        int i13 = i12 + i10;
        if (i13 == i11) {
            return _constructArray;
        }
        throw new IllegalStateException("Should have gotten " + i11 + " entries, got " + i13);
    }

    public T d() {
        _reset();
        T t10 = this.f10563a;
        if (t10 == null) {
            return _constructArray(12);
        }
        return t10;
    }
}
