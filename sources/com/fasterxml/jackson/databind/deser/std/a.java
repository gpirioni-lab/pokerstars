package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;

public class a extends CollectionDeserializer {
    private static final long serialVersionUID = 1;

    public a(JavaType javaType, f<Object> fVar, c cVar, ValueInstantiator valueInstantiator) {
        super(javaType, fVar, cVar, valueInstantiator);
    }

    /* access modifiers changed from: protected */
    public Collection<Object> H(DeserializationContext deserializationContext) throws IOException {
        return null;
    }

    /* renamed from: J */
    public Collection<Object> e(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        if (collection != null) {
            return super.e(jsonParser, deserializationContext, collection);
        }
        if (!jsonParser.o1()) {
            return K(jsonParser, deserializationContext, new ArrayBlockingQueue(1));
        }
        Collection<Object> J = super.e(jsonParser, deserializationContext, new ArrayList());
        return new ArrayBlockingQueue(J.size(), false, J);
    }

    /* access modifiers changed from: protected */
    /* renamed from: M */
    public a L(f<?> fVar, f<?> fVar2, c cVar, i iVar, Boolean bool) {
        return new a(this.f9928d, fVar2, cVar, this.f9795j, fVar, iVar, bool);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.d(jsonParser, deserializationContext);
    }

    protected a(JavaType javaType, f<Object> fVar, c cVar, ValueInstantiator valueInstantiator, f<Object> fVar2, i iVar, Boolean bool) {
        super(javaType, fVar, cVar, valueInstantiator, fVar2, iVar, bool);
    }
}
