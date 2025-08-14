package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.util.j;
import java.io.IOException;
import r6.a;

@a
public class EnumSerializer extends q<Enum<?>> implements f {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final j f10387c;

    /* renamed from: d  reason: collision with root package name */
    protected final Boolean f10388d;

    public EnumSerializer(j jVar, Boolean bool) {
        super(jVar.b(), false);
        this.f10387c = jVar;
        this.f10388d = bool;
    }

    protected static Boolean _isShapeWrittenUsingIndex(Class<?> cls, JsonFormat.Value value, boolean z10, Boolean bool) {
        JsonFormat.c cVar;
        String str;
        if (value == null) {
            cVar = null;
        } else {
            cVar = value.f();
        }
        if (cVar == null || cVar == JsonFormat.c.ANY || cVar == JsonFormat.c.SCALAR) {
            return bool;
        }
        if (cVar == JsonFormat.c.STRING || cVar == JsonFormat.c.NATURAL) {
            return Boolean.FALSE;
        }
        if (cVar.isNumeric() || cVar == JsonFormat.c.ARRAY) {
            return Boolean.TRUE;
        }
        Object[] objArr = new Object[3];
        objArr[0] = cVar;
        objArr[1] = cls.getName();
        if (z10) {
            str = "class";
        } else {
            str = "property";
        }
        objArr[2] = str;
        throw new IllegalArgumentException(String.format("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", objArr));
    }

    public static EnumSerializer u(Class<?> cls, SerializationConfig serializationConfig, b bVar, JsonFormat.Value value) {
        return new EnumSerializer(j.a(serializationConfig, cls), _isShapeWrittenUsingIndex(cls, value, true, (Boolean) null));
    }

    /* access modifiers changed from: protected */
    public final boolean _serializeAsIndex(SerializerProvider serializerProvider) {
        Boolean bool = this.f10388d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return serializerProvider.U(q.WRITE_ENUMS_USING_INDEX);
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        Boolean _isShapeWrittenUsingIndex;
        JsonFormat.Value n10 = n(serializerProvider, cVar, c());
        if (n10 == null || (_isShapeWrittenUsingIndex = _isShapeWrittenUsingIndex(c(), n10, false, this.f10388d)) == this.f10388d) {
            return this;
        }
        return new EnumSerializer(this.f10387c, _isShapeWrittenUsingIndex);
    }

    /* renamed from: v */
    public final void f(Enum<?> enumR, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (_serializeAsIndex(serializerProvider)) {
            jsonGenerator.h1(enumR.ordinal());
        } else if (serializerProvider.U(q.WRITE_ENUMS_USING_TO_STRING)) {
            jsonGenerator.B1(enumR.toString());
        } else {
            jsonGenerator.A1(this.f10387c.c(enumR));
        }
    }
}
