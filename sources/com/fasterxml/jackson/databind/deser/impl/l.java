package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.n;
import java.io.IOException;
import java.io.Serializable;

public class l implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final JavaType f9755a;

    /* renamed from: b  reason: collision with root package name */
    public final n f9756b;

    /* renamed from: c  reason: collision with root package name */
    public final d0<?> f9757c;

    /* renamed from: d  reason: collision with root package name */
    public final h0 f9758d;

    /* renamed from: e  reason: collision with root package name */
    protected final f<Object> f9759e;

    /* renamed from: f  reason: collision with root package name */
    public final SettableBeanProperty f9760f;

    protected l(JavaType javaType, n nVar, d0<?> d0Var, f<?> fVar, SettableBeanProperty settableBeanProperty, h0 h0Var) {
        this.f9755a = javaType;
        this.f9756b = nVar;
        this.f9757c = d0Var;
        this.f9758d = h0Var;
        this.f9759e = fVar;
        this.f9760f = settableBeanProperty;
    }

    public static l a(JavaType javaType, n nVar, d0<?> d0Var, f<?> fVar, SettableBeanProperty settableBeanProperty, h0 h0Var) {
        return new l(javaType, nVar, d0Var, fVar, settableBeanProperty, h0Var);
    }

    public f<Object> b() {
        return this.f9759e;
    }

    public JavaType c() {
        return this.f9755a;
    }

    public boolean d(String str, JsonParser jsonParser) {
        return this.f9757c.e(str, jsonParser);
    }

    public boolean e() {
        return this.f9757c.g();
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return this.f9759e.d(jsonParser, deserializationContext);
    }
}
