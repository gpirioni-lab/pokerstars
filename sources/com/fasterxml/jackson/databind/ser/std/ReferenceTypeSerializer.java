package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.p;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.d;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import r6.f;

public abstract class ReferenceTypeSerializer<T> extends StdSerializer<T> implements f {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f10416k = n.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final JavaType f10417c;

    /* renamed from: d  reason: collision with root package name */
    protected final c f10418d;

    /* renamed from: e  reason: collision with root package name */
    protected final TypeSerializer f10419e;

    /* renamed from: f  reason: collision with root package name */
    protected final h<Object> f10420f;

    /* renamed from: g  reason: collision with root package name */
    protected final m f10421g;

    /* renamed from: h  reason: collision with root package name */
    protected transient com.fasterxml.jackson.databind.ser.impl.f f10422h;

    /* renamed from: i  reason: collision with root package name */
    protected final Object f10423i;

    /* renamed from: j  reason: collision with root package name */
    protected final boolean f10424j;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10425a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.annotation.n$a[] r0 = com.fasterxml.jackson.annotation.n.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10425a = r0
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10425a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_ABSENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10425a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10425a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10425a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10425a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.ALWAYS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer.a.<clinit>():void");
        }
    }

    public ReferenceTypeSerializer(ReferenceType referenceType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super((JavaType) referenceType);
        this.f10417c = referenceType.a();
        this.f10418d = null;
        this.f10419e = typeSerializer;
        this.f10420f = hVar;
        this.f10421g = null;
        this.f10423i = null;
        this.f10424j = false;
        this.f10422h = com.fasterxml.jackson.databind.ser.impl.f.c();
    }

    private final h<Object> _findCachedSerializer(SerializerProvider serializerProvider, Class<?> cls) throws JsonMappingException {
        h<Object> hVar;
        h<Object> m10 = this.f10422h.m(cls);
        if (m10 != null) {
            return m10;
        }
        if (this.f10417c.v()) {
            hVar = serializerProvider.B(serializerProvider.a(this.f10417c, cls), this.f10418d);
        } else {
            hVar = serializerProvider.D(cls, this.f10418d);
        }
        m mVar = this.f10421g;
        if (mVar != null) {
            hVar = hVar.h(mVar);
        }
        h<Object> hVar2 = hVar;
        this.f10422h = this.f10422h.l(cls, hVar2);
        return hVar2;
    }

    private final h<Object> _findSerializer(SerializerProvider serializerProvider, JavaType javaType, c cVar) throws JsonMappingException {
        return serializerProvider.B(javaType, cVar);
    }

    /* access modifiers changed from: protected */
    public abstract Object _getReferenced(T t10);

    /* access modifiers changed from: protected */
    public abstract Object _getReferencedIfPresent(T t10);

    /* access modifiers changed from: protected */
    public abstract boolean _isValuePresent(T t10);

    /* access modifiers changed from: protected */
    public boolean _useStatic(SerializerProvider serializerProvider, c cVar, JavaType javaType) {
        if (javaType.G()) {
            return false;
        }
        if (javaType.E() || javaType.N()) {
            return true;
        }
        AnnotationIntrospector F = serializerProvider.F();
        if (!(F == null || cVar == null || cVar.a() == null)) {
            f.b Q = F.Q(cVar.a());
            if (Q == f.b.STATIC) {
                return true;
            }
            if (Q == f.b.DYNAMIC) {
                return false;
            }
        }
        return serializerProvider.T(j.USE_STATIC_TYPING);
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        ReferenceTypeSerializer referenceTypeSerializer;
        n.b g10;
        n.a f10;
        TypeSerializer typeSerializer = this.f10419e;
        if (typeSerializer != null) {
            typeSerializer = typeSerializer.a(cVar);
        }
        h j10 = j(serializerProvider, cVar);
        if (j10 == null) {
            j10 = this.f10420f;
            if (j10 != null) {
                j10 = serializerProvider.P(j10, cVar);
            } else if (_useStatic(serializerProvider, cVar, this.f10417c)) {
                j10 = _findSerializer(serializerProvider, this.f10417c, cVar);
            }
        }
        if (this.f10418d == cVar && this.f10419e == typeSerializer && this.f10420f == j10) {
            referenceTypeSerializer = this;
        } else {
            referenceTypeSerializer = v(cVar, typeSerializer, j10, this.f10421g);
        }
        if (cVar == null || (g10 = cVar.g(serializerProvider.d(), c())) == null || (f10 = g10.f()) == n.a.USE_DEFAULTS) {
            return referenceTypeSerializer;
        }
        int i10 = a.f10425a[f10.ordinal()];
        Object obj = null;
        boolean z10 = true;
        if (i10 == 1) {
            obj = d.a(this.f10417c);
            if (obj != null && obj.getClass().isArray()) {
                obj = ArrayBuilders.a(obj);
            }
        } else if (i10 != 2) {
            if (i10 == 3) {
                obj = f10416k;
            } else if (i10 == 4) {
                obj = serializerProvider.R((com.fasterxml.jackson.databind.introspect.j) null, g10.e());
                if (obj != null) {
                    z10 = serializerProvider.S(obj);
                }
            } else if (i10 != 5) {
                z10 = false;
            }
        } else if (this.f10417c.b()) {
            obj = f10416k;
        }
        if (this.f10423i == obj && this.f10424j == z10) {
            return referenceTypeSerializer;
        }
        return referenceTypeSerializer.u(obj, z10);
    }

    public boolean d(SerializerProvider serializerProvider, T t10) {
        if (!_isValuePresent(t10)) {
            return true;
        }
        Object _getReferenced = _getReferenced(t10);
        if (_getReferenced == null) {
            return this.f10424j;
        }
        if (this.f10423i == null) {
            return false;
        }
        h<Object> hVar = this.f10420f;
        if (hVar == null) {
            try {
                hVar = _findCachedSerializer(serializerProvider, _getReferenced.getClass());
            } catch (JsonMappingException e10) {
                throw new p(e10);
            }
        }
        Object obj = this.f10423i;
        if (obj == f10416k) {
            return hVar.d(serializerProvider, _getReferenced);
        }
        return obj.equals(_getReferenced);
    }

    public boolean e() {
        return this.f10421g != null;
    }

    public void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object _getReferencedIfPresent = _getReferencedIfPresent(t10);
        if (_getReferencedIfPresent != null) {
            h<Object> hVar = this.f10420f;
            if (hVar == null) {
                hVar = _findCachedSerializer(serializerProvider, _getReferencedIfPresent.getClass());
            }
            TypeSerializer typeSerializer = this.f10419e;
            if (typeSerializer != null) {
                hVar.g(_getReferencedIfPresent, jsonGenerator, serializerProvider, typeSerializer);
            } else {
                hVar.f(_getReferencedIfPresent, jsonGenerator, serializerProvider);
            }
        } else if (this.f10421g == null) {
            serializerProvider.p(jsonGenerator);
        }
    }

    public void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        Object _getReferencedIfPresent = _getReferencedIfPresent(t10);
        if (_getReferencedIfPresent != null) {
            h<Object> hVar = this.f10420f;
            if (hVar == null) {
                hVar = _findCachedSerializer(serializerProvider, _getReferencedIfPresent.getClass());
            }
            hVar.g(_getReferencedIfPresent, jsonGenerator, serializerProvider, typeSerializer);
        } else if (this.f10421g == null) {
            serializerProvider.p(jsonGenerator);
        }
    }

    public h<T> h(m mVar) {
        h<Object> hVar = this.f10420f;
        if (hVar != null) {
            hVar = hVar.h(mVar);
        }
        m mVar2 = this.f10421g;
        if (mVar2 != null) {
            mVar = m.a(mVar, mVar2);
        }
        if (this.f10420f == hVar && this.f10421g == mVar) {
            return this;
        }
        return v(this.f10418d, this.f10419e, hVar, mVar);
    }

    public abstract ReferenceTypeSerializer<T> u(Object obj, boolean z10);

    /* access modifiers changed from: protected */
    public abstract ReferenceTypeSerializer<T> v(c cVar, TypeSerializer typeSerializer, h<?> hVar, m mVar);

    protected ReferenceTypeSerializer(ReferenceTypeSerializer<?> referenceTypeSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, m mVar, Object obj, boolean z10) {
        super((StdSerializer<?>) referenceTypeSerializer);
        this.f10417c = referenceTypeSerializer.f10417c;
        this.f10422h = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10418d = cVar;
        this.f10419e = typeSerializer;
        this.f10420f = hVar;
        this.f10421g = mVar;
        this.f10423i = obj;
        this.f10424j = z10;
    }
}
