package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.j;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import java.io.IOException;

public class StdDelegatingDeserializer<T> extends StdDeserializer<T> implements b, j {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final h<Object, T> f9875d;

    /* renamed from: e  reason: collision with root package name */
    protected final JavaType f9876e;

    /* renamed from: f  reason: collision with root package name */
    protected final f<Object> f9877f;

    public StdDelegatingDeserializer(h<?, T> hVar) {
        super((Class<?>) Object.class);
        this.f9875d = hVar;
        this.f9876e = null;
        this.f9877f = null;
    }

    /* access modifiers changed from: protected */
    public T D(Object obj) {
        return this.f9875d.convert(obj);
    }

    /* access modifiers changed from: protected */
    public StdDelegatingDeserializer<T> E(h<Object, T> hVar, JavaType javaType, f<?> fVar) {
        ClassUtil.g0(StdDelegatingDeserializer.class, this, "withDelegate");
        return new StdDelegatingDeserializer<>(hVar, javaType, fVar);
    }

    /* access modifiers changed from: protected */
    public Object _handleIncompatibleUpdateValue(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)" + obj.getClass().getName(), new Object[]{this.f9876e}));
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        f<Object> fVar = this.f9877f;
        if (fVar != null) {
            f<?> O = deserializationContext.O(fVar, cVar, this.f9876e);
            if (O != this.f9877f) {
                return E(this.f9875d, this.f9876e, O);
            }
            return this;
        }
        JavaType a10 = this.f9875d.a(deserializationContext.e());
        return E(this.f9875d, a10, deserializationContext.s(a10, cVar));
    }

    public void c(DeserializationContext deserializationContext) throws JsonMappingException {
        f<Object> fVar = this.f9877f;
        if (fVar != null && (fVar instanceof j)) {
            ((j) fVar).c(deserializationContext);
        }
    }

    public T d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object d10 = this.f9877f.d(jsonParser, deserializationContext);
        if (d10 == null) {
            return null;
        }
        return D(d10);
    }

    public T e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (this.f9876e.p().isAssignableFrom(obj.getClass())) {
            return this.f9877f.e(jsonParser, deserializationContext, obj);
        }
        return _handleIncompatibleUpdateValue(jsonParser, deserializationContext, obj);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        Object d10 = this.f9877f.d(jsonParser, deserializationContext);
        if (d10 == null) {
            return null;
        }
        return D(d10);
    }

    public Class<?> m() {
        return this.f9877f.m();
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return this.f9877f.o(deserializationConfig);
    }

    public StdDelegatingDeserializer(h<Object, T> hVar, JavaType javaType, f<?> fVar) {
        super(javaType);
        this.f9875d = hVar;
        this.f9876e = javaType;
        this.f9877f = fVar;
    }
}
