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

public class AsWrapperTypeDeserializer extends TypeDeserializerBase {
    private static final long serialVersionUID = 1;

    public AsWrapperTypeDeserializer(JavaType javaType, d dVar, String str, boolean z10, JavaType javaType2) {
        super(javaType, dVar, str, z10, javaType2);
    }

    /* access modifiers changed from: protected */
    public Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object c12;
        if (jsonParser.b() && (c12 = jsonParser.c1()) != null) {
            return _deserializeWithNativeTypeId(jsonParser, deserializationContext, c12);
        }
        h W = jsonParser.W();
        h hVar = h.START_OBJECT;
        if (W == hVar) {
            h t12 = jsonParser.t1();
            h hVar2 = h.FIELD_NAME;
            if (t12 != hVar2) {
                JavaType l10 = l();
                deserializationContext.o0(l10, hVar2, "need JSON String that contains type id (for subtype of " + m() + ")", new Object[0]);
            }
        } else if (W != h.FIELD_NAME) {
            JavaType l11 = l();
            deserializationContext.o0(l11, hVar, "need JSON Object to contain As.WRAPPER_OBJECT type information for class " + m(), new Object[0]);
        }
        String X0 = jsonParser.X0();
        f<Object> _findDeserializer = _findDeserializer(deserializationContext, X0);
        jsonParser.t1();
        if (this.f10149f && jsonParser.W() == hVar) {
            TokenBuffer tokenBuffer = new TokenBuffer((i) null, false);
            tokenBuffer.y1();
            tokenBuffer.d1(this.f10148e);
            tokenBuffer.B1(X0);
            jsonParser.d();
            jsonParser = com.fasterxml.jackson.core.util.h.E1(false, tokenBuffer.K1(jsonParser), jsonParser);
            jsonParser.t1();
        }
        Object d10 = _findDeserializer.d(jsonParser, deserializationContext);
        h t13 = jsonParser.t1();
        h hVar3 = h.END_OBJECT;
        if (t13 != hVar3) {
            deserializationContext.o0(l(), hVar3, "expected closing END_OBJECT after type information and deserialized value", new Object[0]);
        }
        return d10;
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
        return cVar == this.f10146c ? this : new AsWrapperTypeDeserializer(this, cVar);
    }

    public x.a k() {
        return x.a.WRAPPER_OBJECT;
    }

    protected AsWrapperTypeDeserializer(AsWrapperTypeDeserializer asWrapperTypeDeserializer, com.fasterxml.jackson.databind.c cVar) {
        super(asWrapperTypeDeserializer, cVar);
    }
}
