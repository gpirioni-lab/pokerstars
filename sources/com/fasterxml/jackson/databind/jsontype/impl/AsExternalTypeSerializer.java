package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.d;
import java.io.IOException;

public class AsExternalTypeSerializer extends TypeSerializerBase {

    /* renamed from: c  reason: collision with root package name */
    protected final String f10139c;

    public AsExternalTypeSerializer(d dVar, c cVar, String str) {
        super(dVar, cVar);
        this.f10139c = str;
    }

    /* access modifiers changed from: protected */
    public final void _writeArrayPrefix(Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.w1();
    }

    /* access modifiers changed from: protected */
    public final void _writeArraySuffix(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        jsonGenerator.Z0();
        if (str != null) {
            jsonGenerator.D1(this.f10139c, str);
        }
    }

    /* access modifiers changed from: protected */
    public final void _writeObjectPrefix(Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.y1();
    }

    /* access modifiers changed from: protected */
    public final void _writeObjectSuffix(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        jsonGenerator.a1();
        if (str != null) {
            jsonGenerator.D1(this.f10139c, str);
        }
    }

    /* access modifiers changed from: protected */
    public final void _writeScalarPrefix(Object obj, JsonGenerator jsonGenerator) throws IOException {
    }

    /* access modifiers changed from: protected */
    public final void _writeScalarSuffix(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        if (str != null) {
            jsonGenerator.D1(this.f10139c, str);
        }
    }

    public String b() {
        return this.f10139c;
    }

    public x.a c() {
        return x.a.EXTERNAL_PROPERTY;
    }

    /* renamed from: l */
    public AsExternalTypeSerializer a(c cVar) {
        return this.f10156b == cVar ? this : new AsExternalTypeSerializer(this.f10155a, cVar, this.f10139c);
    }
}
