package com.fasterxml.jackson.annotation;

abstract class e0<T> extends d0<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final Class<?> f9004a;

    protected e0(Class<?> cls) {
        this.f9004a = cls;
    }

    public boolean a(d0<?> d0Var) {
        return d0Var.getClass() == getClass() && d0Var.d() == this.f9004a;
    }

    public Class<?> d() {
        return this.f9004a;
    }
}
