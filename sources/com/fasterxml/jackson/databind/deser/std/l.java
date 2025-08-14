package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.d;
import java.io.IOException;

public class l extends n<StackTraceElement> {
    private static final long serialVersionUID = 1;

    public l() {
        super((Class<?>) StackTraceElement.class);
    }

    /* access modifiers changed from: protected */
    public StackTraceElement D(DeserializationContext deserializationContext, String str, String str2, String str3, int i10, String str4, String str5, String str6) {
        return new StackTraceElement(str, str2, str3, i10);
    }

    /* renamed from: E */
    public StackTraceElement d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int i10;
        h W = jsonParser.W();
        if (W == h.START_OBJECT) {
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = "";
            String str5 = str4;
            String str6 = str5;
            int i11 = -1;
            while (true) {
                h u12 = jsonParser.u1();
                if (u12 == h.END_OBJECT) {
                    return D(deserializationContext, str4, str5, str6, i11, str, str2, str3);
                }
                String V = jsonParser.V();
                if ("className".equals(V)) {
                    str4 = jsonParser.X0();
                } else if ("classLoaderName".equals(V)) {
                    str3 = jsonParser.X0();
                } else if ("fileName".equals(V)) {
                    str6 = jsonParser.X0();
                } else if ("lineNumber".equals(V)) {
                    if (u12.isNumeric()) {
                        i10 = jsonParser.f0();
                    } else {
                        i10 = _parseIntPrimitive(jsonParser, deserializationContext);
                    }
                    i11 = i10;
                } else if ("methodName".equals(V)) {
                    str5 = jsonParser.X0();
                } else if (!"nativeMethod".equals(V)) {
                    if ("moduleName".equals(V)) {
                        str = jsonParser.X0();
                    } else if ("moduleVersion".equals(V)) {
                        str2 = jsonParser.X0();
                    } else if (!"declaringClass".equals(V) && !"format".equals(V)) {
                        z(jsonParser, deserializationContext, this.f9880a, V);
                    }
                }
                jsonParser.C1();
            }
        } else if (W != h.START_ARRAY || !deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            return (StackTraceElement) deserializationContext.P(this.f9880a, jsonParser);
        } else {
            jsonParser.t1();
            StackTraceElement E = d(jsonParser, deserializationContext);
            if (jsonParser.t1() != h.END_ARRAY) {
                y(jsonParser, deserializationContext);
            }
            return E;
        }
    }
}
