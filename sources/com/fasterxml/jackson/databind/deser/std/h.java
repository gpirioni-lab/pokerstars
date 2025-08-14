package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;
import r6.a;

@a
public class h extends e<Map.Entry<Object, Object>> implements b {
    private static final long serialVersionUID = 1;

    /* renamed from: h  reason: collision with root package name */
    protected final i f9936h;

    /* renamed from: i  reason: collision with root package name */
    protected final f<Object> f9937i;

    /* renamed from: j  reason: collision with root package name */
    protected final c f9938j;

    public h(JavaType javaType, i iVar, f<Object> fVar, c cVar) {
        super(javaType);
        if (javaType.g() == 2) {
            this.f9936h = iVar;
            this.f9937i = fVar;
            this.f9938j = cVar;
            return;
        }
        throw new IllegalArgumentException("Missing generic type information for " + javaType);
    }

    public f<Object> D() {
        return this.f9937i;
    }

    /* renamed from: G */
    public Map.Entry<Object, Object> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        com.fasterxml.jackson.core.h W = jsonParser.W();
        com.fasterxml.jackson.core.h hVar = com.fasterxml.jackson.core.h.START_OBJECT;
        if (W != hVar && W != com.fasterxml.jackson.core.h.FIELD_NAME && W != com.fasterxml.jackson.core.h.END_OBJECT) {
            return (Map.Entry) _deserializeFromEmpty(jsonParser, deserializationContext);
        }
        if (W == hVar) {
            W = jsonParser.t1();
        }
        if (W == com.fasterxml.jackson.core.h.FIELD_NAME) {
            i iVar = this.f9936h;
            f<Object> fVar = this.f9937i;
            c cVar = this.f9938j;
            String V = jsonParser.V();
            Object a10 = iVar.a(V, deserializationContext);
            try {
                if (jsonParser.t1() == com.fasterxml.jackson.core.h.VALUE_NULL) {
                    obj = fVar.b(deserializationContext);
                } else if (cVar == null) {
                    obj = fVar.d(jsonParser, deserializationContext);
                } else {
                    obj = fVar.f(jsonParser, deserializationContext, cVar);
                }
            } catch (Exception e10) {
                F(e10, Map.Entry.class, V);
                obj = null;
            }
            com.fasterxml.jackson.core.h t12 = jsonParser.t1();
            if (t12 == com.fasterxml.jackson.core.h.END_OBJECT) {
                return new AbstractMap.SimpleEntry(a10, obj);
            }
            if (t12 == com.fasterxml.jackson.core.h.FIELD_NAME) {
                deserializationContext.k0(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", jsonParser.V());
            } else {
                deserializationContext.k0(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + t12, new Object[0]);
            }
            return null;
        } else if (W == com.fasterxml.jackson.core.h.END_OBJECT) {
            return (Map.Entry) deserializationContext.k0(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]);
        } else {
            return (Map.Entry) deserializationContext.P(m(), jsonParser);
        }
    }

    /* renamed from: H */
    public Map.Entry<Object, Object> e(JsonParser jsonParser, DeserializationContext deserializationContext, Map.Entry<Object, Object> entry) throws IOException {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    /* access modifiers changed from: protected */
    public h I(i iVar, c cVar, f<?> fVar) {
        if (this.f9936h == iVar && this.f9937i == fVar && this.f9938j == cVar) {
            return this;
        }
        return new h(this, iVar, (f<Object>) fVar, cVar);
    }

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        f fVar;
        i iVar = this.f9936h;
        if (iVar == null) {
            iVar = deserializationContext.u(this.f9928d.f(0), cVar);
        } else if (iVar instanceof com.fasterxml.jackson.databind.deser.c) {
            iVar = ((com.fasterxml.jackson.databind.deser.c) iVar).a(deserializationContext, cVar);
        }
        f s10 = s(deserializationContext, cVar, this.f9937i);
        JavaType f10 = this.f9928d.f(1);
        if (s10 == null) {
            fVar = deserializationContext.s(f10, cVar);
        } else {
            fVar = deserializationContext.O(s10, cVar, f10);
        }
        c cVar2 = this.f9938j;
        if (cVar2 != null) {
            cVar2 = cVar2.g(cVar);
        }
        return I(iVar, cVar2, fVar);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.e(jsonParser, deserializationContext);
    }

    protected h(h hVar, i iVar, f<Object> fVar, c cVar) {
        super((e<?>) hVar);
        this.f9936h = iVar;
        this.f9937i = fVar;
        this.f9938j = cVar;
    }
}
