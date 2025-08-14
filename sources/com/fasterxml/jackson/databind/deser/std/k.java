package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.a;
import java.io.IOException;

public abstract class k<T> extends StdDeserializer<T> implements b {
    private static final long serialVersionUID = 2;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9945d;

    /* renamed from: e  reason: collision with root package name */
    protected final ValueInstantiator f9946e;

    /* renamed from: f  reason: collision with root package name */
    protected final c f9947f;

    /* renamed from: g  reason: collision with root package name */
    protected final f<Object> f9948g;

    public k(JavaType javaType, ValueInstantiator valueInstantiator, c cVar, f<?> fVar) {
        super(javaType);
        this.f9946e = valueInstantiator;
        this.f9945d = javaType;
        this.f9948g = fVar;
        this.f9947f = cVar;
    }

    public abstract Object D(T t10);

    public abstract T E(Object obj);

    public abstract T F(T t10, Object obj);

    /* access modifiers changed from: protected */
    public abstract k<T> G(c cVar, f<?> fVar);

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        f fVar;
        f fVar2 = this.f9948g;
        if (fVar2 == null) {
            fVar = deserializationContext.s(this.f9945d.a(), cVar);
        } else {
            fVar = deserializationContext.O(fVar2, cVar, this.f9945d.a());
        }
        c cVar2 = this.f9947f;
        if (cVar2 != null) {
            cVar2 = cVar2.g(cVar);
        }
        if (fVar == this.f9948g && cVar2 == this.f9947f) {
            return this;
        }
        return G(cVar2, fVar);
    }

    public abstract T b(DeserializationContext deserializationContext);

    public T d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        ValueInstantiator valueInstantiator = this.f9946e;
        if (valueInstantiator != null) {
            return e(jsonParser, deserializationContext, valueInstantiator.s(deserializationContext));
        }
        c cVar = this.f9947f;
        if (cVar == null) {
            obj = this.f9948g.d(jsonParser, deserializationContext);
        } else {
            obj = this.f9948g.f(jsonParser, deserializationContext, cVar);
        }
        return E(obj);
    }

    public T e(JsonParser jsonParser, DeserializationContext deserializationContext, T t10) throws IOException {
        Object obj;
        Object obj2;
        if (this.f9948g.o(deserializationContext.d()).equals(Boolean.FALSE) || this.f9947f != null) {
            c cVar = this.f9947f;
            if (cVar == null) {
                obj = this.f9948g.d(jsonParser, deserializationContext);
            } else {
                obj = this.f9948g.f(jsonParser, deserializationContext, cVar);
            }
        } else {
            Object D = D(t10);
            if (D == null) {
                c cVar2 = this.f9947f;
                if (cVar2 == null) {
                    obj2 = this.f9948g.d(jsonParser, deserializationContext);
                } else {
                    obj2 = this.f9948g.f(jsonParser, deserializationContext, cVar2);
                }
                return E(obj2);
            }
            obj = this.f9948g.e(jsonParser, deserializationContext, D);
        }
        return F(t10, obj);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        if (jsonParser.W() == h.VALUE_NULL) {
            return b(deserializationContext);
        }
        c cVar2 = this.f9947f;
        if (cVar2 == null) {
            return d(jsonParser, deserializationContext);
        }
        return E(cVar2.c(jsonParser, deserializationContext));
    }

    public a h() {
        return a.DYNAMIC;
    }

    public JavaType x() {
        return this.f9945d;
    }
}
