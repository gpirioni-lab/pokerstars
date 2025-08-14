package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.f;
import java.io.IOException;
import java.util.EnumSet;

public class EnumSetDeserializer extends StdDeserializer<EnumSet<?>> implements b {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9819d;

    /* renamed from: e  reason: collision with root package name */
    protected final Class<Enum> f9820e;

    /* renamed from: f  reason: collision with root package name */
    protected f<Enum<?>> f9821f;

    /* renamed from: g  reason: collision with root package name */
    protected final Boolean f9822g;

    public EnumSetDeserializer(JavaType javaType, f<?> fVar) {
        super((Class<?>) EnumSet.class);
        this.f9819d = javaType;
        Class<?> p10 = javaType.p();
        this.f9820e = p10;
        if (p10.isEnum()) {
            this.f9821f = fVar;
            this.f9822g = null;
            return;
        }
        throw new IllegalArgumentException("Type " + javaType + " not Java Enum type");
    }

    private EnumSet D() {
        return EnumSet.noneOf(this.f9820e);
    }

    /* renamed from: E */
    public EnumSet<?> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        EnumSet D = D();
        if (!jsonParser.o1()) {
            return G(jsonParser, deserializationContext, D);
        }
        return _deserialize(jsonParser, deserializationContext, D);
    }

    /* renamed from: F */
    public EnumSet<?> e(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet<?> enumSet) throws IOException {
        if (!jsonParser.o1()) {
            return G(jsonParser, deserializationContext, enumSet);
        }
        return _deserialize(jsonParser, deserializationContext, enumSet);
    }

    /* access modifiers changed from: protected */
    public EnumSet<?> G(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet enumSet) throws IOException {
        boolean z10;
        Boolean bool = this.f9822g;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return (EnumSet) deserializationContext.P(EnumSet.class, jsonParser);
        }
        if (jsonParser.l1(h.VALUE_NULL)) {
            return (EnumSet) deserializationContext.P(this.f9820e, jsonParser);
        }
        try {
            Enum d10 = this.f9821f.d(jsonParser, deserializationContext);
            if (d10 != null) {
                enumSet.add(d10);
            }
            return enumSet;
        } catch (Exception e10) {
            throw JsonMappingException.o(e10, enumSet, enumSet.size());
        }
    }

    public EnumSetDeserializer H(f<?> fVar, Boolean bool) {
        if (this.f9822g == bool && this.f9821f == fVar) {
            return this;
        }
        return new EnumSetDeserializer(this, fVar, bool);
    }

    /* access modifiers changed from: protected */
    public final EnumSet<?> _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, EnumSet enumSet) throws IOException {
        while (true) {
            try {
                h t12 = jsonParser.t1();
                if (t12 == h.END_ARRAY) {
                    return enumSet;
                }
                if (t12 == h.VALUE_NULL) {
                    return (EnumSet) deserializationContext.P(this.f9820e, jsonParser);
                }
                Enum d10 = this.f9821f.d(jsonParser, deserializationContext);
                if (d10 != null) {
                    enumSet.add(d10);
                }
            } catch (Exception e10) {
                throw JsonMappingException.o(e10, enumSet, enumSet.size());
            }
        }
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        f fVar;
        Boolean u10 = u(deserializationContext, cVar, EnumSet.class, JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        f fVar2 = this.f9821f;
        if (fVar2 == null) {
            fVar = deserializationContext.s(this.f9819d, cVar);
        } else {
            fVar = deserializationContext.O(fVar2, cVar, this.f9819d);
        }
        return H(fVar, u10);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException, com.fasterxml.jackson.core.f {
        return cVar.d(jsonParser, deserializationContext);
    }

    public boolean n() {
        return this.f9819d.t() == null;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    protected EnumSetDeserializer(EnumSetDeserializer enumSetDeserializer, f<?> fVar, Boolean bool) {
        super((StdDeserializer<?>) enumSetDeserializer);
        this.f9819d = enumSetDeserializer.f9819d;
        this.f9820e = enumSetDeserializer.f9820e;
        this.f9821f = fVar;
        this.f9822g = bool;
    }
}
