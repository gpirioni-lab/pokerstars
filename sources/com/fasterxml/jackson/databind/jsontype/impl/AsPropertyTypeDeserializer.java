package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.util.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;

public class AsPropertyTypeDeserializer extends AsArrayTypeDeserializer {
    private static final long serialVersionUID = 1;

    /* renamed from: i  reason: collision with root package name */
    protected final x.a f10140i;

    public AsPropertyTypeDeserializer(JavaType javaType, d dVar, String str, boolean z10, JavaType javaType2, x.a aVar) {
        super(javaType, dVar, str, z10, javaType2);
        this.f10140i = aVar;
    }

    /* access modifiers changed from: protected */
    public Object _deserializeTypedForId(JsonParser jsonParser, DeserializationContext deserializationContext, TokenBuffer tokenBuffer) throws IOException {
        String X0 = jsonParser.X0();
        f<Object> _findDeserializer = _findDeserializer(deserializationContext, X0);
        if (this.f10149f) {
            if (tokenBuffer == null) {
                tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
            }
            tokenBuffer.d1(jsonParser.V());
            tokenBuffer.B1(X0);
        }
        if (tokenBuffer != null) {
            jsonParser.d();
            jsonParser = h.E1(false, tokenBuffer.K1(jsonParser), jsonParser);
        }
        jsonParser.t1();
        return _findDeserializer.d(jsonParser, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeTypedUsingDefaultImpl(JsonParser jsonParser, DeserializationContext deserializationContext, TokenBuffer tokenBuffer) throws IOException {
        f<Object> _findDefaultImplDeserializer = _findDefaultImplDeserializer(deserializationContext);
        if (_findDefaultImplDeserializer == null) {
            Object a10 = c.a(jsonParser, deserializationContext, this.f10145b);
            if (a10 != null) {
                return a10;
            }
            if (jsonParser.o1()) {
                return super.c(jsonParser, deserializationContext);
            }
            if (jsonParser.l1(com.fasterxml.jackson.core.h.VALUE_STRING) && deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.X0().trim().isEmpty()) {
                return null;
            }
            String format = String.format("missing type id property '%s'", new Object[]{this.f10148e});
            com.fasterxml.jackson.databind.c cVar = this.f10146c;
            if (cVar != null) {
                format = String.format("%s (for POJO property '%s')", new Object[]{format, cVar.getName()});
            }
            JavaType _handleMissingTypeId = _handleMissingTypeId(deserializationContext, format);
            if (_handleMissingTypeId == null) {
                return null;
            }
            _findDefaultImplDeserializer = deserializationContext.s(_handleMissingTypeId, this.f10146c);
        }
        if (tokenBuffer != null) {
            tokenBuffer.a1();
            jsonParser = tokenBuffer.K1(jsonParser);
            jsonParser.t1();
        }
        return _findDefaultImplDeserializer.d(jsonParser, deserializationContext);
    }

    public Object c(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.W() == com.fasterxml.jackson.core.h.START_ARRAY) {
            return super.d(jsonParser, deserializationContext);
        }
        return e(jsonParser, deserializationContext);
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object c12;
        if (jsonParser.b() && (c12 = jsonParser.c1()) != null) {
            return _deserializeWithNativeTypeId(jsonParser, deserializationContext, c12);
        }
        com.fasterxml.jackson.core.h W = jsonParser.W();
        TokenBuffer tokenBuffer = null;
        if (W == com.fasterxml.jackson.core.h.START_OBJECT) {
            W = jsonParser.t1();
        } else if (W != com.fasterxml.jackson.core.h.FIELD_NAME) {
            return _deserializeTypedUsingDefaultImpl(jsonParser, deserializationContext, (TokenBuffer) null);
        }
        while (W == com.fasterxml.jackson.core.h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            if (V.equals(this.f10148e)) {
                return _deserializeTypedForId(jsonParser, deserializationContext, tokenBuffer);
            }
            if (tokenBuffer == null) {
                tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
            }
            tokenBuffer.d1(V);
            tokenBuffer.O1(jsonParser);
            W = jsonParser.t1();
        }
        return _deserializeTypedUsingDefaultImpl(jsonParser, deserializationContext, tokenBuffer);
    }

    public c g(com.fasterxml.jackson.databind.c cVar) {
        return cVar == this.f10146c ? this : new AsPropertyTypeDeserializer(this, cVar);
    }

    public x.a k() {
        return this.f10140i;
    }

    public AsPropertyTypeDeserializer(AsPropertyTypeDeserializer asPropertyTypeDeserializer, com.fasterxml.jackson.databind.c cVar) {
        super(asPropertyTypeDeserializer, cVar);
        this.f10140i = asPropertyTypeDeserializer.f10140i;
    }
}
