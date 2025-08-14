package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.j;
import java.io.IOException;
import java.io.Serializable;

public class i implements j, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected String f9366a;

    /* renamed from: b  reason: collision with root package name */
    protected k f9367b;

    public i() {
        this(j.M.toString());
    }

    public void a(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1('{');
    }

    public void b(JsonGenerator jsonGenerator) throws IOException {
        String str = this.f9366a;
        if (str != null) {
            jsonGenerator.s1(str);
        }
    }

    public void c(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1(this.f9367b.b());
    }

    public void d(JsonGenerator jsonGenerator) throws IOException {
    }

    public void e(JsonGenerator jsonGenerator) throws IOException {
    }

    public void f(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1(this.f9367b.c());
    }

    public void g(JsonGenerator jsonGenerator, int i10) throws IOException {
        jsonGenerator.q1(']');
    }

    public void h(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1(this.f9367b.d());
    }

    public void j(JsonGenerator jsonGenerator, int i10) throws IOException {
        jsonGenerator.q1('}');
    }

    public void k(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1('[');
    }

    public i(String str) {
        this.f9366a = str;
        this.f9367b = j.J;
    }
}
