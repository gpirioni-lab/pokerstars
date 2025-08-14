package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.d;

public class a extends TypeSerializerBase {
    public a(d dVar, c cVar) {
        super(dVar, cVar);
    }

    public x.a c() {
        return x.a.WRAPPER_ARRAY;
    }

    /* renamed from: l */
    public a a(c cVar) {
        return this.f10156b == cVar ? this : new a(this.f10155a, cVar);
    }
}
