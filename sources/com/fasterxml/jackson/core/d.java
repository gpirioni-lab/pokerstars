package com.fasterxml.jackson.core;

public class d extends f {
    private static final long serialVersionUID = 123;

    /* renamed from: b  reason: collision with root package name */
    protected transient JsonGenerator f9078b;

    public d(String str, JsonGenerator jsonGenerator) {
        super(str, (JsonLocation) null);
        this.f9078b = jsonGenerator;
    }

    /* renamed from: e */
    public JsonGenerator d() {
        return this.f9078b;
    }
}
