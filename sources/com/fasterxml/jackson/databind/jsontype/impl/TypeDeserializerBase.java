package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.std.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class TypeDeserializerBase extends c implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final d f10144a;

    /* renamed from: b  reason: collision with root package name */
    protected final JavaType f10145b;

    /* renamed from: c  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.c f10146c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f10147d;

    /* renamed from: e  reason: collision with root package name */
    protected final String f10148e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f10149f;

    /* renamed from: g  reason: collision with root package name */
    protected final Map<String, f<Object>> f10150g;

    /* renamed from: h  reason: collision with root package name */
    protected f<Object> f10151h;

    protected TypeDeserializerBase(JavaType javaType, d dVar, String str, boolean z10, JavaType javaType2) {
        this.f10145b = javaType;
        this.f10144a = dVar;
        this.f10148e = ClassUtil.S(str);
        this.f10149f = z10;
        this.f10150g = new ConcurrentHashMap(16, 0.75f, 2);
        this.f10147d = javaType2;
        this.f10146c = null;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Object _deserializeWithNativeTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserializeWithNativeTypeId(jsonParser, deserializationContext, jsonParser.c1());
    }

    /* access modifiers changed from: protected */
    public final f<Object> _findDefaultImplDeserializer(DeserializationContext deserializationContext) throws IOException {
        f<Object> fVar;
        JavaType javaType = this.f10147d;
        if (javaType == null) {
            if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.FAIL_ON_INVALID_SUBTYPE)) {
                return i.f9939d;
            }
            return null;
        } else if (ClassUtil.H(javaType.p())) {
            return i.f9939d;
        } else {
            synchronized (this.f10147d) {
                if (this.f10151h == null) {
                    this.f10151h = deserializationContext.s(this.f10147d, this.f10146c);
                }
                fVar = this.f10151h;
            }
            return fVar;
        }
    }

    /* access modifiers changed from: protected */
    public final f<Object> _findDeserializer(DeserializationContext deserializationContext, String str) throws IOException {
        f<Object> fVar;
        f<Object> fVar2 = this.f10150g.get(str);
        if (fVar2 == null) {
            JavaType d10 = this.f10144a.d(deserializationContext, str);
            if (d10 == null) {
                fVar2 = _findDefaultImplDeserializer(deserializationContext);
                if (fVar2 == null) {
                    JavaType _handleUnknownTypeId = _handleUnknownTypeId(deserializationContext, str);
                    if (_handleUnknownTypeId == null) {
                        return null;
                    }
                    fVar = deserializationContext.s(_handleUnknownTypeId, this.f10146c);
                }
                this.f10150g.put(str, fVar2);
            } else {
                JavaType javaType = this.f10145b;
                if (javaType != null && javaType.getClass() == d10.getClass() && !d10.v()) {
                    d10 = deserializationContext.e().i(this.f10145b, d10.p());
                }
                fVar = deserializationContext.s(d10, this.f10146c);
            }
            fVar2 = fVar;
            this.f10150g.put(str, fVar2);
        }
        return fVar2;
    }

    /* access modifiers changed from: protected */
    public JavaType _handleMissingTypeId(DeserializationContext deserializationContext, String str) throws IOException {
        return deserializationContext.M(this.f10145b, this.f10144a, str);
    }

    /* access modifiers changed from: protected */
    public JavaType _handleUnknownTypeId(DeserializationContext deserializationContext, String str) throws IOException {
        String str2;
        String b10 = this.f10144a.b();
        if (b10 == null) {
            str2 = "type ids are not statically known";
        } else {
            str2 = "known type ids = " + b10;
        }
        com.fasterxml.jackson.databind.c cVar = this.f10146c;
        if (cVar != null) {
            str2 = String.format("%s (for POJO property '%s')", new Object[]{str2, cVar.getName()});
        }
        return deserializationContext.S(this.f10145b, str, this.f10144a, str2);
    }

    public Class<?> h() {
        return ClassUtil.W(this.f10147d);
    }

    public final String i() {
        return this.f10148e;
    }

    public d j() {
        return this.f10144a;
    }

    public JavaType l() {
        return this.f10145b;
    }

    public String m() {
        return this.f10145b.p().getName();
    }

    public String toString() {
        return '[' + getClass().getName() + "; base-type:" + this.f10145b + "; id-resolver: " + this.f10144a + ']';
    }

    /* access modifiers changed from: protected */
    public Object _deserializeWithNativeTypeId(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        f<Object> fVar;
        if (obj == null) {
            fVar = _findDefaultImplDeserializer(deserializationContext);
            if (fVar == null) {
                return deserializationContext.j0(l(), "No (native) type id found when one was expected for polymorphic type handling", new Object[0]);
            }
        } else {
            fVar = _findDeserializer(deserializationContext, obj instanceof String ? (String) obj : String.valueOf(obj));
        }
        return fVar.d(jsonParser, deserializationContext);
    }

    protected TypeDeserializerBase(TypeDeserializerBase typeDeserializerBase, com.fasterxml.jackson.databind.c cVar) {
        this.f10145b = typeDeserializerBase.f10145b;
        this.f10144a = typeDeserializerBase.f10144a;
        this.f10148e = typeDeserializerBase.f10148e;
        this.f10149f = typeDeserializerBase.f10149f;
        this.f10150g = typeDeserializerBase.f10150g;
        this.f10147d = typeDeserializerBase.f10147d;
        this.f10151h = typeDeserializerBase.f10151h;
        this.f10146c = cVar;
    }
}
