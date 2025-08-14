package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import java.io.IOException;
import java.util.Map;
import q6.b;

@r6.a
public class MapEntrySerializer extends ContainerSerializer<Map.Entry<?, ?>> implements f {

    /* renamed from: n  reason: collision with root package name */
    public static final Object f10303n = n.a.NON_EMPTY;

    /* renamed from: c  reason: collision with root package name */
    protected final c f10304c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f10305d;

    /* renamed from: e  reason: collision with root package name */
    protected final JavaType f10306e;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f10307f;

    /* renamed from: g  reason: collision with root package name */
    protected final JavaType f10308g;

    /* renamed from: h  reason: collision with root package name */
    protected h<Object> f10309h;

    /* renamed from: i  reason: collision with root package name */
    protected h<Object> f10310i;

    /* renamed from: j  reason: collision with root package name */
    protected final TypeSerializer f10311j;

    /* renamed from: k  reason: collision with root package name */
    protected f f10312k;

    /* renamed from: l  reason: collision with root package name */
    protected final Object f10313l;

    /* renamed from: m  reason: collision with root package name */
    protected final boolean f10314m;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10315a;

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
                f10315a = r0
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10315a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_ABSENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10315a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10315a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10315a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10315a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.ALWAYS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.a.<clinit>():void");
        }
    }

    public MapEntrySerializer(JavaType javaType, JavaType javaType2, JavaType javaType3, boolean z10, TypeSerializer typeSerializer, c cVar) {
        super(javaType);
        this.f10306e = javaType;
        this.f10307f = javaType2;
        this.f10308g = javaType3;
        this.f10305d = z10;
        this.f10311j = typeSerializer;
        this.f10304c = cVar;
        this.f10312k = f.c();
        this.f10313l = null;
        this.f10314m = false;
    }

    /* renamed from: A */
    public void g(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.V(entry);
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(entry, com.fasterxml.jackson.core.h.START_OBJECT));
        z(entry, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    public MapEntrySerializer B(Object obj, boolean z10) {
        if (this.f10313l == obj && this.f10314m == z10) {
            return this;
        }
        return new MapEntrySerializer(this, this.f10304c, this.f10311j, this.f10309h, this.f10310i, obj, z10);
    }

    public MapEntrySerializer C(c cVar, h<?> hVar, h<?> hVar2, Object obj, boolean z10) {
        return new MapEntrySerializer(this, cVar, this.f10311j, hVar, hVar2, obj, z10);
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d k10 = fVar.k(cls, serializerProvider, this.f10304c);
        f fVar2 = k10.f10342b;
        if (fVar != fVar2) {
            this.f10312k = fVar2;
        }
        return k10.f10341a;
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new MapEntrySerializer(this, this.f10304c, typeSerializer, this.f10309h, this.f10310i, this.f10313l, this.f10314m);
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        d dVar;
        h hVar;
        h hVar2;
        h hVar3;
        boolean z10;
        Object obj;
        n.b g10;
        n.a f10;
        AnnotationIntrospector F = serializerProvider.F();
        Object obj2 = null;
        if (cVar == null) {
            dVar = null;
        } else {
            dVar = cVar.a();
        }
        if (dVar == null || F == null) {
            hVar2 = null;
            hVar = null;
        } else {
            Object r10 = F.r(dVar);
            if (r10 != null) {
                hVar = serializerProvider.c0(dVar, r10);
            } else {
                hVar = null;
            }
            Object d10 = F.d(dVar);
            if (d10 != null) {
                hVar2 = serializerProvider.c0(dVar, d10);
            } else {
                hVar2 = null;
            }
        }
        if (hVar2 == null) {
            hVar2 = this.f10310i;
        }
        h k10 = k(serializerProvider, cVar, hVar2);
        if (k10 == null && this.f10305d && !this.f10308g.G()) {
            k10 = serializerProvider.B(this.f10308g, cVar);
        }
        h hVar4 = k10;
        if (hVar == null) {
            hVar = this.f10309h;
        }
        if (hVar == null) {
            hVar3 = serializerProvider.r(this.f10307f, cVar);
        } else {
            hVar3 = serializerProvider.Q(hVar, cVar);
        }
        h hVar5 = hVar3;
        Object obj3 = this.f10313l;
        boolean z11 = this.f10314m;
        if (cVar == null || (g10 = cVar.g(serializerProvider.d(), (Class<?>) null)) == null || (f10 = g10.f()) == n.a.USE_DEFAULTS) {
            obj = obj3;
            z10 = z11;
        } else {
            int i10 = a.f10315a[f10.ordinal()];
            if (i10 == 1) {
                obj2 = com.fasterxml.jackson.databind.util.d.a(this.f10308g);
                if (obj2 != null && obj2.getClass().isArray()) {
                    obj2 = ArrayBuilders.a(obj2);
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    obj2 = f10303n;
                } else if (i10 == 4) {
                    obj2 = serializerProvider.R((j) null, g10.e());
                    if (obj2 != null) {
                        z10 = serializerProvider.S(obj2);
                        obj = obj2;
                    }
                } else if (i10 != 5) {
                    obj = null;
                    z10 = false;
                }
            } else if (this.f10308g.b()) {
                obj2 = f10303n;
            }
            obj = obj2;
            z10 = true;
        }
        return C(cVar, hVar5, hVar4, obj, z10);
    }

    public JavaType w() {
        return this.f10308g;
    }

    /* renamed from: x */
    public boolean d(SerializerProvider serializerProvider, Map.Entry<?, ?> entry) {
        Object value = entry.getValue();
        if (value == null) {
            return this.f10314m;
        }
        if (this.f10313l == null) {
            return false;
        }
        h<Object> hVar = this.f10310i;
        if (hVar == null) {
            Class<?> cls = value.getClass();
            h<Object> m10 = this.f10312k.m(cls);
            if (m10 == null) {
                try {
                    hVar = _findAndAddDynamic(this.f10312k, cls, serializerProvider);
                } catch (JsonMappingException unused) {
                    return false;
                }
            } else {
                hVar = m10;
            }
        }
        Object obj = this.f10313l;
        if (obj == f10303n) {
            return hVar.d(serializerProvider, value);
        }
        return obj.equals(value);
    }

    /* renamed from: y */
    public void f(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.z1(entry);
        z(entry, jsonGenerator, serializerProvider);
        jsonGenerator.a1();
    }

    /* access modifiers changed from: protected */
    public void z(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        h<Object> hVar2;
        TypeSerializer typeSerializer = this.f10311j;
        Object key = entry.getKey();
        if (key == null) {
            hVar = serializerProvider.t(this.f10307f, this.f10304c);
        } else {
            hVar = this.f10309h;
        }
        Object value = entry.getValue();
        if (value != null) {
            hVar2 = this.f10310i;
            if (hVar2 == null) {
                Class<?> cls = value.getClass();
                h<Object> m10 = this.f10312k.m(cls);
                if (m10 != null) {
                    hVar2 = m10;
                } else if (this.f10308g.v()) {
                    hVar2 = _findAndAddDynamic(this.f10312k, serializerProvider.a(this.f10308g, cls), serializerProvider);
                } else {
                    hVar2 = _findAndAddDynamic(this.f10312k, cls, serializerProvider);
                }
            }
            Object obj = this.f10313l;
            if (obj != null && ((obj == f10303n && hVar2.d(serializerProvider, value)) || this.f10313l.equals(value))) {
                return;
            }
        } else if (!this.f10314m) {
            hVar2 = serializerProvider.I();
        } else {
            return;
        }
        hVar.f(key, jsonGenerator, serializerProvider);
        if (typeSerializer == null) {
            try {
                hVar2.f(value, jsonGenerator, serializerProvider);
            } catch (Exception e10) {
                t(serializerProvider, e10, entry, "" + key);
            }
        } else {
            hVar2.g(value, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(f fVar, JavaType javaType, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d j10 = fVar.j(javaType, serializerProvider, this.f10304c);
        f fVar2 = j10.f10342b;
        if (fVar != fVar2) {
            this.f10312k = fVar2;
        }
        return j10.f10341a;
    }

    protected MapEntrySerializer(MapEntrySerializer mapEntrySerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, h<?> hVar2, Object obj, boolean z10) {
        super(Map.class, false);
        this.f10306e = mapEntrySerializer.f10306e;
        this.f10307f = mapEntrySerializer.f10307f;
        this.f10308g = mapEntrySerializer.f10308g;
        this.f10305d = mapEntrySerializer.f10305d;
        this.f10311j = mapEntrySerializer.f10311j;
        this.f10309h = hVar;
        this.f10310i = hVar2;
        this.f10312k = f.c();
        this.f10304c = mapEntrySerializer.f10304c;
        this.f10313l = obj;
        this.f10314m = z10;
    }
}
