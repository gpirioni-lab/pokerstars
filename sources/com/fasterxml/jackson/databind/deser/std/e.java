package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.j;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public abstract class e<T> extends StdDeserializer<T> {

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9928d;

    /* renamed from: e  reason: collision with root package name */
    protected final i f9929e;

    /* renamed from: f  reason: collision with root package name */
    protected final Boolean f9930f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f9931g;

    protected e(JavaType javaType, i iVar, Boolean bool) {
        super(javaType);
        this.f9928d = javaType;
        this.f9930f = bool;
        this.f9929e = iVar;
        this.f9931g = j.c(iVar);
    }

    public abstract f<Object> D();

    public ValueInstantiator E() {
        return null;
    }

    /* access modifiers changed from: protected */
    public <BOGUS> BOGUS F(Throwable th2, Object obj, String str) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ClassUtil.a0(th2);
        if (!(th2 instanceof IOException) || (th2 instanceof JsonMappingException)) {
            throw JsonMappingException.p(th2, obj, (String) ClassUtil.R(str, "N/A"));
        }
        throw ((IOException) th2);
    }

    public SettableBeanProperty g(String str) {
        f<Object> D = D();
        if (D != null) {
            return D.g(str);
        }
        throw new IllegalArgumentException(String.format("Cannot handle managed/back reference '%s': type: container deserializer of type %s returned null for 'getContentDeserializer()'", new Object[]{str, getClass().getName()}));
    }

    public a h() {
        return a.DYNAMIC;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        ValueInstantiator E = E();
        if (E == null || !E.h()) {
            JavaType x10 = x();
            deserializationContext.i(x10, String.format("Cannot create empty instance of %s, no default Creator", new Object[]{x10}));
        }
        try {
            return E.s(deserializationContext);
        } catch (IOException e10) {
            return ClassUtil.Z(deserializationContext, e10);
        }
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    public JavaType x() {
        return this.f9928d;
    }

    protected e(JavaType javaType) {
        this(javaType, (i) null, (Boolean) null);
    }

    protected e(e<?> eVar) {
        this(eVar, eVar.f9929e, eVar.f9930f);
    }

    protected e(e<?> eVar, i iVar, Boolean bool) {
        super(eVar.f9928d);
        this.f9928d = eVar.f9928d;
        this.f9929e = iVar;
        this.f9930f = bool;
        this.f9931g = j.c(iVar);
    }
}
