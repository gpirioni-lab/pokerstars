package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;
import r6.a;

@a
public class p extends n<String> {

    /* renamed from: d  reason: collision with root package name */
    public static final p f9952d = new p();
    private static final long serialVersionUID = 1;

    public p() {
        super((Class<?>) String.class);
    }

    /* renamed from: D */
    public String d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String h12;
        if (jsonParser.l1(h.VALUE_STRING)) {
            return jsonParser.X0();
        }
        h W = jsonParser.W();
        if (W == h.START_ARRAY) {
            return (String) _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (W == h.VALUE_EMBEDDED_OBJECT) {
            Object b02 = jsonParser.b0();
            if (b02 == null) {
                return null;
            }
            if (b02 instanceof byte[]) {
                return deserializationContext.B().f((byte[]) b02, false);
            }
            return b02.toString();
        } else if (!W.isScalarValue() || (h12 = jsonParser.h1()) == null) {
            return (String) deserializationContext.P(this.f9880a, jsonParser);
        } else {
            return h12;
        }
    }

    /* renamed from: E */
    public String f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return d(jsonParser, deserializationContext);
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return "";
    }

    public boolean n() {
        return true;
    }
}
