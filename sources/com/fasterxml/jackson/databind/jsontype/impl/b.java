package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.d;

public class b extends c {
    public b(d dVar, c cVar, String str) {
        super(dVar, cVar, str);
    }

    public x.a c() {
        return x.a.EXISTING_PROPERTY;
    }

    /* renamed from: n */
    public b m(c cVar) {
        return this.f10156b == cVar ? this : new b(this.f10155a, cVar, this.f10157c);
    }
}
