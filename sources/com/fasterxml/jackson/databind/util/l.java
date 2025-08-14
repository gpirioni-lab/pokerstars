package com.fasterxml.jackson.databind.util;

public final class l<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f10634a;

    /* renamed from: b  reason: collision with root package name */
    private l<T> f10635b;

    public l(T t10, l<T> lVar) {
        this.f10634a = t10;
        this.f10635b = lVar;
    }

    public void a(l<T> lVar) {
        if (this.f10635b == null) {
            this.f10635b = lVar;
            return;
        }
        throw new IllegalStateException();
    }

    public l<T> b() {
        return this.f10635b;
    }

    public T c() {
        return this.f10634a;
    }
}
