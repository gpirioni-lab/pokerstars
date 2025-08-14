package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.jsontype.d;

public class AsExternalTypeDeserializer extends AsArrayTypeDeserializer {
    private static final long serialVersionUID = 1;

    public AsExternalTypeDeserializer(JavaType javaType, d dVar, String str, boolean z10, JavaType javaType2) {
        super(javaType, dVar, str, z10, javaType2);
    }

    /* access modifiers changed from: protected */
    public boolean _usesExternalId() {
        return true;
    }

    public c g(com.fasterxml.jackson.databind.c cVar) {
        if (cVar == this.f10146c) {
            return this;
        }
        return new AsExternalTypeDeserializer(this, cVar);
    }

    public x.a k() {
        return x.a.EXTERNAL_PROPERTY;
    }

    public AsExternalTypeDeserializer(AsExternalTypeDeserializer asExternalTypeDeserializer, com.fasterxml.jackson.databind.c cVar) {
        super(asExternalTypeDeserializer, cVar);
    }
}
