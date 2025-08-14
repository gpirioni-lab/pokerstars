package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final d0<?> f10359a;

    /* renamed from: b  reason: collision with root package name */
    public Object f10360b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f10361c = false;

    public l(d0<?> d0Var) {
        this.f10359a = d0Var;
    }

    public Object a(Object obj) {
        if (this.f10360b == null) {
            this.f10360b = this.f10359a.c(obj);
        }
        return this.f10360b;
    }

    public void b(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, d dVar) throws IOException {
        this.f10361c = true;
        if (jsonGenerator.d()) {
            jsonGenerator.n1(String.valueOf(this.f10360b));
            return;
        }
        k kVar = dVar.f10328b;
        if (kVar != null) {
            jsonGenerator.c1(kVar);
            dVar.f10330d.f(this.f10360b, jsonGenerator, serializerProvider);
        }
    }

    public boolean c(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, d dVar) throws IOException {
        if (this.f10360b == null) {
            return false;
        }
        if (!this.f10361c && !dVar.f10331e) {
            return false;
        }
        if (jsonGenerator.d()) {
            jsonGenerator.o1(String.valueOf(this.f10360b));
            return true;
        }
        dVar.f10330d.f(this.f10360b, jsonGenerator, serializerProvider);
        return true;
    }
}
