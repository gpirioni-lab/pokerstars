package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.io.e;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.c;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.b;
import com.fasterxml.jackson.databind.util.m;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import r6.a;

@a
public class BeanPropertyWriter extends i {
    private static final long serialVersionUID = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final Object f10253u = n.a.NON_EMPTY;

    /* renamed from: d  reason: collision with root package name */
    protected final e f10254d;

    /* renamed from: e  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.n f10255e;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f10256f;

    /* renamed from: g  reason: collision with root package name */
    protected final JavaType f10257g;

    /* renamed from: h  reason: collision with root package name */
    protected JavaType f10258h;

    /* renamed from: i  reason: collision with root package name */
    protected final transient b f10259i;

    /* renamed from: j  reason: collision with root package name */
    protected final d f10260j;

    /* renamed from: k  reason: collision with root package name */
    protected transient Method f10261k;

    /* renamed from: l  reason: collision with root package name */
    protected transient Field f10262l;

    /* renamed from: m  reason: collision with root package name */
    protected h<Object> f10263m;

    /* renamed from: n  reason: collision with root package name */
    protected h<Object> f10264n;

    /* renamed from: o  reason: collision with root package name */
    protected TypeSerializer f10265o;

    /* renamed from: p  reason: collision with root package name */
    protected transient f f10266p;

    /* renamed from: q  reason: collision with root package name */
    protected final boolean f10267q;

    /* renamed from: r  reason: collision with root package name */
    protected final Object f10268r;

    /* renamed from: s  reason: collision with root package name */
    protected final Class<?>[] f10269s;

    /* renamed from: t  reason: collision with root package name */
    protected transient HashMap<Object, Object> f10270t;

    public BeanPropertyWriter(j jVar, d dVar, b bVar, JavaType javaType, h<?> hVar, TypeSerializer typeSerializer, JavaType javaType2, boolean z10, Object obj, Class<?>[] clsArr) {
        super(jVar);
        this.f10260j = dVar;
        this.f10259i = bVar;
        this.f10254d = new e(jVar.getName());
        this.f10255e = jVar.D();
        this.f10256f = javaType;
        this.f10263m = hVar;
        this.f10266p = hVar == null ? f.c() : null;
        this.f10265o = typeSerializer;
        this.f10257g = javaType2;
        if (dVar instanceof c) {
            this.f10261k = null;
            this.f10262l = (Field) dVar.m();
        } else if (dVar instanceof com.fasterxml.jackson.databind.introspect.e) {
            this.f10261k = (Method) dVar.m();
            this.f10262l = null;
        } else {
            this.f10261k = null;
            this.f10262l = null;
        }
        this.f10267q = z10;
        this.f10268r = obj;
        this.f10264n = null;
        this.f10269s = clsArr;
    }

    /* access modifiers changed from: protected */
    public void _depositSchemaProperty(ObjectNode objectNode, JsonNode jsonNode) {
        objectNode.K(getName(), jsonNode);
    }

    /* access modifiers changed from: protected */
    public h<Object> _findAndAddDynamic(f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d dVar;
        JavaType javaType = this.f10258h;
        if (javaType != null) {
            dVar = fVar.f(serializerProvider.a(javaType, cls), serializerProvider, this);
        } else {
            dVar = fVar.g(cls, serializerProvider, this);
        }
        f fVar2 = dVar.f10342b;
        if (fVar != fVar2) {
            this.f10266p = fVar2;
        }
        return dVar.f10341a;
    }

    /* access modifiers changed from: protected */
    public boolean _handleSelfReference(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<?> hVar) throws JsonMappingException {
        if (!serializerProvider.U(q.FAIL_ON_SELF_REFERENCES) || hVar.i() || !(hVar instanceof BeanSerializerBase)) {
            return false;
        }
        serializerProvider.i(getType(), "Direct self-reference leading to cycle");
        return false;
    }

    /* access modifiers changed from: protected */
    public BeanPropertyWriter _new(com.fasterxml.jackson.databind.n nVar) {
        return new BeanPropertyWriter(this, nVar);
    }

    public d a() {
        return this.f10260j;
    }

    public com.fasterxml.jackson.databind.n d() {
        return new com.fasterxml.jackson.databind.n(this.f10254d.getValue());
    }

    public void f(h<Object> hVar) {
        h<Object> hVar2 = this.f10264n;
        if (hVar2 == null || hVar2 == hVar) {
            this.f10264n = hVar;
        } else {
            throw new IllegalStateException(String.format("Cannot override _nullSerializer: had a %s, trying to set to %s", new Object[]{ClassUtil.d(this.f10264n), ClassUtil.d(hVar)}));
        }
    }

    public String getName() {
        return this.f10254d.getValue();
    }

    public JavaType getType() {
        return this.f10256f;
    }

    public void h(h<Object> hVar) {
        h<Object> hVar2 = this.f10263m;
        if (hVar2 == null || hVar2 == hVar) {
            this.f10263m = hVar;
        } else {
            throw new IllegalStateException(String.format("Cannot override _serializer: had a %s, trying to set to %s", new Object[]{ClassUtil.d(this.f10263m), ClassUtil.d(hVar)}));
        }
    }

    public void i(TypeSerializer typeSerializer) {
        this.f10265o = typeSerializer;
    }

    public void j(SerializationConfig serializationConfig) {
        this.f10260j.i(serializationConfig.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public final Object k(Object obj) throws Exception {
        Method method = this.f10261k;
        if (method == null) {
            return this.f10262l.get(obj);
        }
        return method.invoke(obj, (Object[]) null);
    }

    public JavaType l() {
        return this.f10257g;
    }

    public TypeSerializer m() {
        return this.f10265o;
    }

    public Class<?>[] n() {
        return this.f10269s;
    }

    public boolean o() {
        return this.f10264n != null;
    }

    public boolean p() {
        return this.f10263m != null;
    }

    public BeanPropertyWriter q(m mVar) {
        String c10 = mVar.c(this.f10254d.getValue());
        if (c10.equals(this.f10254d.toString())) {
            return this;
        }
        return _new(com.fasterxml.jackson.databind.n.a(c10));
    }

    public void r(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object obj2;
        Method method = this.f10261k;
        if (method == null) {
            obj2 = this.f10262l.get(obj);
        } else {
            obj2 = method.invoke(obj, (Object[]) null);
        }
        if (obj2 == null) {
            h<Object> hVar = this.f10264n;
            if (hVar != null) {
                hVar.f(null, jsonGenerator, serializerProvider);
            } else {
                jsonGenerator.e1();
            }
        } else {
            h<Object> hVar2 = this.f10263m;
            if (hVar2 == null) {
                Class<?> cls = obj2.getClass();
                f fVar = this.f10266p;
                h<Object> m10 = fVar.m(cls);
                if (m10 == null) {
                    hVar2 = _findAndAddDynamic(fVar, cls, serializerProvider);
                } else {
                    hVar2 = m10;
                }
            }
            Object obj3 = this.f10268r;
            if (obj3 != null) {
                if (f10253u == obj3) {
                    if (hVar2.d(serializerProvider, obj2)) {
                        u(obj, jsonGenerator, serializerProvider);
                        return;
                    }
                } else if (obj3.equals(obj2)) {
                    u(obj, jsonGenerator, serializerProvider);
                    return;
                }
            }
            if (obj2 != obj || !_handleSelfReference(obj, jsonGenerator, serializerProvider, hVar2)) {
                TypeSerializer typeSerializer = this.f10265o;
                if (typeSerializer == null) {
                    hVar2.f(obj2, jsonGenerator, serializerProvider);
                } else {
                    hVar2.g(obj2, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        d dVar = this.f10260j;
        if (dVar instanceof c) {
            this.f10261k = null;
            this.f10262l = (Field) dVar.m();
        } else if (dVar instanceof com.fasterxml.jackson.databind.introspect.e) {
            this.f10261k = (Method) dVar.m();
            this.f10262l = null;
        }
        if (this.f10263m == null) {
            this.f10266p = f.c();
        }
        return this;
    }

    public void s(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object obj2;
        Method method = this.f10261k;
        if (method == null) {
            obj2 = this.f10262l.get(obj);
        } else {
            obj2 = method.invoke(obj, (Object[]) null);
        }
        if (obj2 != null) {
            h<Object> hVar = this.f10263m;
            if (hVar == null) {
                Class<?> cls = obj2.getClass();
                f fVar = this.f10266p;
                h<Object> m10 = fVar.m(cls);
                if (m10 == null) {
                    hVar = _findAndAddDynamic(fVar, cls, serializerProvider);
                } else {
                    hVar = m10;
                }
            }
            Object obj3 = this.f10268r;
            if (obj3 != null) {
                if (f10253u == obj3) {
                    if (hVar.d(serializerProvider, obj2)) {
                        return;
                    }
                } else if (obj3.equals(obj2)) {
                    return;
                }
            }
            if (obj2 != obj || !_handleSelfReference(obj, jsonGenerator, serializerProvider, hVar)) {
                jsonGenerator.c1(this.f10254d);
                TypeSerializer typeSerializer = this.f10265o;
                if (typeSerializer == null) {
                    hVar.f(obj2, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(obj2, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        } else if (this.f10264n != null) {
            jsonGenerator.c1(this.f10254d);
            this.f10264n.f(null, jsonGenerator, serializerProvider);
        }
    }

    public void t(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        if (!jsonGenerator.a()) {
            jsonGenerator.p1(this.f10254d.getValue());
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("property '");
        sb2.append(getName());
        sb2.append("' (");
        if (this.f10261k != null) {
            sb2.append("via method ");
            sb2.append(this.f10261k.getDeclaringClass().getName());
            sb2.append(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
            sb2.append(this.f10261k.getName());
        } else if (this.f10262l != null) {
            sb2.append("field \"");
            sb2.append(this.f10262l.getDeclaringClass().getName());
            sb2.append(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
            sb2.append(this.f10262l.getName());
        } else {
            sb2.append("virtual");
        }
        if (this.f10263m == null) {
            sb2.append(", no static serializer");
        } else {
            sb2.append(", static serializer of type " + this.f10263m.getClass().getName());
        }
        sb2.append(')');
        return sb2.toString();
    }

    public void u(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        h<Object> hVar = this.f10264n;
        if (hVar != null) {
            hVar.f(null, jsonGenerator, serializerProvider);
        } else {
            jsonGenerator.e1();
        }
    }

    public void v(JavaType javaType) {
        this.f10258h = javaType;
    }

    public BeanPropertyWriter w(m mVar) {
        return new UnwrappingBeanPropertyWriter(this, mVar);
    }

    public boolean x() {
        return this.f10267q;
    }

    public boolean y(com.fasterxml.jackson.databind.n nVar) {
        com.fasterxml.jackson.databind.n nVar2 = this.f10255e;
        if (nVar2 != null) {
            return nVar2.equals(nVar);
        }
        if (!nVar.f(this.f10254d.getValue()) || nVar.d()) {
            return false;
        }
        return true;
    }

    protected BeanPropertyWriter() {
        super(com.fasterxml.jackson.databind.m.f10173j);
        this.f10260j = null;
        this.f10259i = null;
        this.f10254d = null;
        this.f10255e = null;
        this.f10269s = null;
        this.f10256f = null;
        this.f10263m = null;
        this.f10266p = null;
        this.f10265o = null;
        this.f10257g = null;
        this.f10261k = null;
        this.f10262l = null;
        this.f10267q = false;
        this.f10268r = null;
        this.f10264n = null;
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter) {
        this(beanPropertyWriter, beanPropertyWriter.f10254d);
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.n nVar) {
        super((i) beanPropertyWriter);
        this.f10254d = new e(nVar.c());
        this.f10255e = beanPropertyWriter.f10255e;
        this.f10259i = beanPropertyWriter.f10259i;
        this.f10256f = beanPropertyWriter.f10256f;
        this.f10260j = beanPropertyWriter.f10260j;
        this.f10261k = beanPropertyWriter.f10261k;
        this.f10262l = beanPropertyWriter.f10262l;
        this.f10263m = beanPropertyWriter.f10263m;
        this.f10264n = beanPropertyWriter.f10264n;
        if (beanPropertyWriter.f10270t != null) {
            this.f10270t = new HashMap<>(beanPropertyWriter.f10270t);
        }
        this.f10257g = beanPropertyWriter.f10257g;
        this.f10266p = beanPropertyWriter.f10266p;
        this.f10267q = beanPropertyWriter.f10267q;
        this.f10268r = beanPropertyWriter.f10268r;
        this.f10269s = beanPropertyWriter.f10269s;
        this.f10265o = beanPropertyWriter.f10265o;
        this.f10258h = beanPropertyWriter.f10258h;
    }

    protected BeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, e eVar) {
        super((i) beanPropertyWriter);
        this.f10254d = eVar;
        this.f10255e = beanPropertyWriter.f10255e;
        this.f10260j = beanPropertyWriter.f10260j;
        this.f10259i = beanPropertyWriter.f10259i;
        this.f10256f = beanPropertyWriter.f10256f;
        this.f10261k = beanPropertyWriter.f10261k;
        this.f10262l = beanPropertyWriter.f10262l;
        this.f10263m = beanPropertyWriter.f10263m;
        this.f10264n = beanPropertyWriter.f10264n;
        if (beanPropertyWriter.f10270t != null) {
            this.f10270t = new HashMap<>(beanPropertyWriter.f10270t);
        }
        this.f10257g = beanPropertyWriter.f10257g;
        this.f10266p = beanPropertyWriter.f10266p;
        this.f10267q = beanPropertyWriter.f10267q;
        this.f10268r = beanPropertyWriter.f10268r;
        this.f10269s = beanPropertyWriter.f10269s;
        this.f10265o = beanPropertyWriter.f10265o;
        this.f10258h = beanPropertyWriter.f10258h;
    }
}
