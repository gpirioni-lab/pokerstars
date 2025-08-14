package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.jsontype.d;

public class c extends a {

    /* renamed from: c  reason: collision with root package name */
    protected final String f10157c;

    public c(d dVar, com.fasterxml.jackson.databind.c cVar, String str) {
        super(dVar, cVar);
        this.f10157c = str;
    }

    public String b() {
        return this.f10157c;
    }

    public x.a c() {
        return x.a.PROPERTY;
    }

    /* renamed from: m */
    public c l(com.fasterxml.jackson.databind.c cVar) {
        return this.f10156b == cVar ? this : new c(this.f10155a, cVar, this.f10157c);
    }
}
