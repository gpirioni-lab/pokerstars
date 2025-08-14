package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.node.e;

public abstract class e<T extends e<T>> extends a {

    /* renamed from: a  reason: collision with root package name */
    protected final JsonNodeFactory f10225a;

    protected e(JsonNodeFactory jsonNodeFactory) {
        this.f10225a = jsonNodeFactory;
    }

    public final m G() {
        return this.f10225a.d();
    }

    public String g() {
        return "";
    }
}
