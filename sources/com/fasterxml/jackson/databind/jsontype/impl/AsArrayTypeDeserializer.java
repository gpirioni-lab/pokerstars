package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;

public class AsArrayTypeDeserializer extends TypeDeserializerBase {
    private static final long serialVersionUID = 1;

    public AsArrayTypeDeserializer(JavaType javaType, d dVar, String str, boolean z10, JavaType javaType2) {
        super(javaType, dVar, str, z10, javaType2);
    }

    /* access modifiers changed from: protected */
    public Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h hVar;
        Object c12;
        if (jsonParser.b() && (c12 = jsonParser.c1()) != null) {
            return _deserializeWithNativeTypeId(jsonParser, deserializationContext, c12);
        }
        boolean o12 = jsonParser.o1();
        String _locateTypeId = _locateTypeId(jsonParser, deserializationContext);
        f<Object> _findDeserializer = _findDeserializer(deserializationContext, _locateTypeId);
        if (this.f10149f && !_usesExternalId() && jsonParser.W() == h.START_OBJECT) {
            TokenBuffer tokenBuffer = new TokenBuffer((i) null, false);
            tokenBuffer.y1();
            tokenBuffer.d1(this.f10148e);
            tokenBuffer.B1(_locateTypeId);
            jsonParser.d();
            jsonParser = com.fasterxml.jackson.core.util.h.E1(false, tokenBuffer.K1(jsonParser), jsonParser);
            jsonParser.t1();
        }
        Object d10 = _findDeserializer.d(jsonParser, deserializationContext);
        if (o12 && jsonParser.t1() != (hVar = h.END_ARRAY)) {
            deserializationContext.o0(l(), hVar, "expected closing END_ARRAY after type information and deserialized value", new Object[0]);
        }
        return d10;
    }

    /* access modifiers changed from: protected */
    public String _locateTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.o1()) {
            h t12 = jsonParser.t1();
            h hVar = h.VALUE_STRING;
            if (t12 == hVar) {
                String X0 = jsonParser.X0();
                jsonParser.t1();
                return X0;
            } else if (this.f10147d != null) {
                return this.f10144a.f();
            } else {
                deserializationContext.o0(l(), hVar, "need JSON String that contains type id (for subtype of %s)", m());
                return null;
            }
        } else if (this.f10147d != null) {
            return this.f10144a.f();
        } else {
            JavaType l10 = l();
            h hVar2 = h.START_ARRAY;
            deserializationContext.o0(l10, hVar2, "need JSON Array to contain As.WRAPPER_ARRAY type information for class " + m(), new Object[0]);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public boolean _usesExternalId() {
        return false;
    }

    public Object c(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserialize(jsonParser, deserializationContext);
    }

    public c g(com.fasterxml.jackson.databind.c cVar) {
        return cVar == this.f10146c ? this : new AsArrayTypeDeserializer(this, cVar);
    }

    public x.a k() {
        return x.a.WRAPPER_ARRAY;
    }

    public AsArrayTypeDeserializer(AsArrayTypeDeserializer asArrayTypeDeserializer, com.fasterxml.jackson.databind.c cVar) {
        super(asArrayTypeDeserializer, cVar);
    }
}
