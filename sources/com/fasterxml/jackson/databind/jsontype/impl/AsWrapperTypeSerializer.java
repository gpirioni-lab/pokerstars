package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;

public class AsWrapperTypeSerializer extends TypeSerializerBase {
    public AsWrapperTypeSerializer(d dVar, c cVar) {
        super(dVar, cVar);
    }

    /* access modifiers changed from: protected */
    public String _validTypeId(String str) {
        return ClassUtil.S(str);
    }

    /* access modifiers changed from: protected */
    public final void _writeTypeId(JsonGenerator jsonGenerator, String str) throws IOException {
        if (str != null) {
            jsonGenerator.E1(str);
        }
    }

    public x.a c() {
        return x.a.WRAPPER_OBJECT;
    }

    /* renamed from: l */
    public AsWrapperTypeSerializer a(c cVar) {
        return this.f10156b == cVar ? this : new AsWrapperTypeSerializer(this.f10155a, cVar);
    }
}
