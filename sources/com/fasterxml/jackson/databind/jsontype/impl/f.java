package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.type.TypeFactory;

public abstract class f implements d {

    /* renamed from: a  reason: collision with root package name */
    protected final TypeFactory f10169a;

    /* renamed from: b  reason: collision with root package name */
    protected final JavaType f10170b;

    protected f(JavaType javaType, TypeFactory typeFactory) {
        this.f10170b = javaType;
        this.f10169a = typeFactory;
    }

    public void c(JavaType javaType) {
    }

    public String f() {
        return e((Object) null, this.f10170b.p());
    }
}
