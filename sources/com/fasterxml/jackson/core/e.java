package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.j;

public class e extends f {
    private static final long serialVersionUID = 2;

    /* renamed from: b  reason: collision with root package name */
    protected transient JsonParser f9079b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(JsonParser jsonParser, String str) {
        super(str, jsonParser == null ? null : jsonParser.L());
        this.f9079b = jsonParser;
    }

    /* renamed from: e */
    public JsonParser d() {
        return this.f9079b;
    }

    public e f(j jVar) {
        return this;
    }

    public String getMessage() {
        return super.getMessage();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(JsonParser jsonParser, String str, Throwable th2) {
        super(str, jsonParser == null ? null : jsonParser.L(), th2);
        this.f9079b = jsonParser;
    }
}
