package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;

public class i extends StdDeserializer<Object> {

    /* renamed from: d  reason: collision with root package name */
    public static final i f9939d = new i();
    private static final long serialVersionUID = 1;

    public i() {
        super((Class<?>) Object.class);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.FIELD_NAME)) {
            while (true) {
                h t12 = jsonParser.t1();
                if (t12 == null || t12 == h.END_OBJECT) {
                    return null;
                }
                jsonParser.C1();
            }
        } else {
            jsonParser.C1();
            return null;
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        int X = jsonParser.X();
        if (X == 1 || X == 3 || X == 5) {
            return cVar.c(jsonParser, deserializationContext);
        }
        return null;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }
}
