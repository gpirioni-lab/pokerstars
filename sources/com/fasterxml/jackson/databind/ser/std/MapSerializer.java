package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import q6.b;

@r6.a
public class MapSerializer extends ContainerSerializer<Map<?, ?>> implements f {

    /* renamed from: p  reason: collision with root package name */
    protected static final JavaType f10395p = TypeFactory.q();

    /* renamed from: q  reason: collision with root package name */
    public static final Object f10396q = n.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final c f10397c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f10398d;

    /* renamed from: e  reason: collision with root package name */
    protected final JavaType f10399e;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f10400f;

    /* renamed from: g  reason: collision with root package name */
    protected h<Object> f10401g;

    /* renamed from: h  reason: collision with root package name */
    protected h<Object> f10402h;

    /* renamed from: i  reason: collision with root package name */
    protected final TypeSerializer f10403i;

    /* renamed from: j  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.ser.impl.f f10404j;

    /* renamed from: k  reason: collision with root package name */
    protected final Set<String> f10405k;

    /* renamed from: l  reason: collision with root package name */
    protected final Object f10406l;

    /* renamed from: m  reason: collision with root package name */
    protected final Object f10407m;

    /* renamed from: n  reason: collision with root package name */
    protected final boolean f10408n;

    /* renamed from: o  reason: collision with root package name */
    protected final boolean f10409o;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10410a;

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
                f10410a = r0
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10410a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_ABSENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10410a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10410a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10410a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10410a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.ALWAYS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.a.<clinit>():void");
        }
    }

    protected MapSerializer(Set<String> set, JavaType javaType, JavaType javaType2, boolean z10, TypeSerializer typeSerializer, h<?> hVar, h<?> hVar2) {
        super(Map.class, false);
        this.f10405k = (set == null || set.isEmpty()) ? null : set;
        this.f10399e = javaType;
        this.f10400f = javaType2;
        this.f10398d = z10;
        this.f10403i = typeSerializer;
        this.f10401g = hVar;
        this.f10402h = hVar2;
        this.f10404j = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10397c = null;
        this.f10406l = null;
        this.f10409o = false;
        this.f10407m = null;
        this.f10408n = false;
    }

    private final h<Object> _findSerializer(SerializerProvider serializerProvider, Object obj) throws JsonMappingException {
        Class<?> cls = obj.getClass();
        h<Object> m10 = this.f10404j.m(cls);
        if (m10 != null) {
            return m10;
        }
        if (this.f10400f.v()) {
            return _findAndAddDynamic(this.f10404j, serializerProvider.a(this.f10400f, cls), serializerProvider);
        }
        return _findAndAddDynamic(this.f10404j, cls, serializerProvider);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.fasterxml.jackson.databind.ser.std.MapSerializer w(java.util.Set<java.lang.String> r9, com.fasterxml.jackson.databind.JavaType r10, boolean r11, com.fasterxml.jackson.databind.jsontype.TypeSerializer r12, com.fasterxml.jackson.databind.h<java.lang.Object> r13, com.fasterxml.jackson.databind.h<java.lang.Object> r14, java.lang.Object r15) {
        /*
            if (r10 != 0) goto L_0x0007
            com.fasterxml.jackson.databind.JavaType r10 = f10395p
            r3 = r10
            r4 = r3
            goto L_0x0011
        L_0x0007:
            com.fasterxml.jackson.databind.JavaType r0 = r10.o()
            com.fasterxml.jackson.databind.JavaType r10 = r10.k()
            r4 = r10
            r3 = r0
        L_0x0011:
            r10 = 0
            if (r11 != 0) goto L_0x0021
            if (r4 == 0) goto L_0x001f
            boolean r11 = r4.E()
            if (r11 == 0) goto L_0x001f
            r10 = 1
            r11 = 1
            goto L_0x002b
        L_0x001f:
            r11 = 0
            goto L_0x002b
        L_0x0021:
            java.lang.Class r0 = r4.p()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto L_0x002b
            r5 = 0
            goto L_0x002c
        L_0x002b:
            r5 = r11
        L_0x002c:
            com.fasterxml.jackson.databind.ser.std.MapSerializer r10 = new com.fasterxml.jackson.databind.ser.std.MapSerializer
            r1 = r10
            r2 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            if (r15 == 0) goto L_0x003c
            com.fasterxml.jackson.databind.ser.std.MapSerializer r10 = r10.I(r15)
        L_0x003c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.w(java.util.Set, com.fasterxml.jackson.databind.JavaType, boolean, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.h, com.fasterxml.jackson.databind.h, java.lang.Object):com.fasterxml.jackson.databind.ser.std.MapSerializer");
    }

    public void A(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object obj = null;
        if (this.f10403i != null) {
            F(map, jsonGenerator, serializerProvider, (Object) null);
            return;
        }
        h<Object> hVar = this.f10401g;
        Set<String> set = this.f10405k;
        try {
            Object obj2 = null;
            for (Map.Entry next : map.entrySet()) {
                try {
                    Object value = next.getValue();
                    obj2 = next.getKey();
                    if (obj2 == null) {
                        serializerProvider.t(this.f10399e, this.f10397c).f(null, jsonGenerator, serializerProvider);
                    } else if (set == null || !set.contains(obj2)) {
                        hVar.f(obj2, jsonGenerator, serializerProvider);
                    }
                    if (value == null) {
                        serializerProvider.p(jsonGenerator);
                    } else {
                        h<Object> hVar2 = this.f10402h;
                        if (hVar2 == null) {
                            hVar2 = _findSerializer(serializerProvider, value);
                        }
                        hVar2.f(value, jsonGenerator, serializerProvider);
                    }
                } catch (Exception e10) {
                    e = e10;
                    obj = obj2;
                    t(serializerProvider, e, map, String.valueOf(obj));
                }
            }
        } catch (Exception e11) {
            e = e11;
            t(serializerProvider, e, map, String.valueOf(obj));
        }
    }

    public void B(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<Object> hVar) throws IOException {
        h<Object> hVar2 = this.f10401g;
        Set<String> set = this.f10405k;
        TypeSerializer typeSerializer = this.f10403i;
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    serializerProvider.t(this.f10399e, this.f10397c).f(null, jsonGenerator, serializerProvider);
                } else {
                    hVar2.f(key, jsonGenerator, serializerProvider);
                }
                Object value = next.getValue();
                if (value == null) {
                    serializerProvider.p(jsonGenerator);
                } else if (typeSerializer == null) {
                    try {
                        hVar.f(value, jsonGenerator, serializerProvider);
                    } catch (Exception e10) {
                        t(serializerProvider, e10, map, String.valueOf(key));
                    }
                } else {
                    hVar.g(value, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    public void C(SerializerProvider serializerProvider, JsonGenerator jsonGenerator, Object obj, Map<?, ?> map, com.fasterxml.jackson.databind.ser.h hVar, Object obj2) throws IOException {
        boolean z10;
        h<Object> hVar2;
        h<Object> hVar3;
        Set<String> set = this.f10405k;
        h hVar4 = new h(this.f10403i, this.f10397c);
        if (f10396q == obj2) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    hVar2 = serializerProvider.t(this.f10399e, this.f10397c);
                } else {
                    hVar2 = this.f10401g;
                }
                Object value = next.getValue();
                if (value != null) {
                    hVar3 = this.f10402h;
                    if (hVar3 == null) {
                        hVar3 = _findSerializer(serializerProvider, value);
                    }
                    if (z10) {
                        if (hVar3.d(serializerProvider, value)) {
                        }
                    } else if (obj2 != null && obj2.equals(value)) {
                    }
                } else if (!this.f10408n) {
                    hVar3 = serializerProvider.I();
                }
                hVar4.f(key, value, hVar2, hVar3);
                try {
                    hVar.b(obj, jsonGenerator, serializerProvider, hVar4);
                } catch (Exception e10) {
                    t(serializerProvider, e10, map, String.valueOf(key));
                }
            }
        }
    }

    public void D(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.h hVar, Object obj) throws IOException {
        boolean z10;
        h<Object> hVar2;
        h<Object> hVar3;
        Set<String> set = this.f10405k;
        h hVar4 = new h(this.f10403i, this.f10397c);
        if (f10396q == obj) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    hVar2 = serializerProvider.t(this.f10399e, this.f10397c);
                } else {
                    hVar2 = this.f10401g;
                }
                Object value = next.getValue();
                if (value != null) {
                    hVar3 = this.f10402h;
                    if (hVar3 == null) {
                        hVar3 = _findSerializer(serializerProvider, value);
                    }
                    if (z10) {
                        if (hVar3.d(serializerProvider, value)) {
                        }
                    } else if (obj != null && obj.equals(value)) {
                    }
                } else if (!this.f10408n) {
                    hVar3 = serializerProvider.I();
                }
                hVar4.f(key, value, hVar2, hVar3);
                try {
                    hVar.b(map, jsonGenerator, serializerProvider, hVar4);
                } catch (Exception e10) {
                    t(serializerProvider, e10, map, String.valueOf(key));
                }
            }
        }
    }

    public void E(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        boolean z10;
        h<Object> hVar;
        h<Object> hVar2;
        if (this.f10403i != null) {
            F(map, jsonGenerator, serializerProvider, obj);
            return;
        }
        Set<String> set = this.f10405k;
        if (f10396q == obj) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (key == null) {
                hVar = serializerProvider.t(this.f10399e, this.f10397c);
            } else if (set == null || !set.contains(key)) {
                hVar = this.f10401g;
            }
            Object value = next.getValue();
            if (value != null) {
                hVar2 = this.f10402h;
                if (hVar2 == null) {
                    hVar2 = _findSerializer(serializerProvider, value);
                }
                if (z10) {
                    if (hVar2.d(serializerProvider, value)) {
                    }
                } else if (obj != null && obj.equals(value)) {
                }
            } else if (!this.f10408n) {
                hVar2 = serializerProvider.I();
            }
            try {
                hVar.f(key, jsonGenerator, serializerProvider);
                hVar2.f(value, jsonGenerator, serializerProvider);
            } catch (Exception e10) {
                t(serializerProvider, e10, map, String.valueOf(key));
            }
        }
    }

    public void F(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        boolean z10;
        h<Object> hVar;
        h<Object> hVar2;
        Set<String> set = this.f10405k;
        if (f10396q == obj) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (key == null) {
                hVar = serializerProvider.t(this.f10399e, this.f10397c);
            } else if (set == null || !set.contains(key)) {
                hVar = this.f10401g;
            }
            Object value = next.getValue();
            if (value != null) {
                hVar2 = this.f10402h;
                if (hVar2 == null) {
                    hVar2 = _findSerializer(serializerProvider, value);
                }
                if (z10) {
                    if (hVar2.d(serializerProvider, value)) {
                    }
                } else if (obj != null && obj.equals(value)) {
                }
            } else if (!this.f10408n) {
                hVar2 = serializerProvider.I();
            }
            hVar.f(key, jsonGenerator, serializerProvider);
            try {
                hVar2.g(value, jsonGenerator, serializerProvider, this.f10403i);
            } catch (Exception e10) {
                t(serializerProvider, e10, map, String.valueOf(key));
            }
        }
    }

    /* renamed from: G */
    public void g(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        com.fasterxml.jackson.databind.ser.h o10;
        jsonGenerator.V(map);
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(map, com.fasterxml.jackson.core.h.START_OBJECT));
        if (!map.isEmpty()) {
            if (this.f10409o || serializerProvider.U(q.ORDER_MAP_ENTRIES_BY_KEYS)) {
                map = _orderEntries(map, jsonGenerator, serializerProvider);
            }
            Map<?, ?> map2 = map;
            Object obj = this.f10406l;
            if (obj == null || (o10 = o(serializerProvider, obj, map2)) == null) {
                Object obj2 = this.f10407m;
                if (obj2 != null || this.f10408n) {
                    E(map2, jsonGenerator, serializerProvider, obj2);
                } else {
                    h<Object> hVar = this.f10402h;
                    if (hVar != null) {
                        B(map2, jsonGenerator, serializerProvider, hVar);
                    } else {
                        A(map2, jsonGenerator, serializerProvider);
                    }
                }
            } else {
                D(map2, jsonGenerator, serializerProvider, o10, this.f10407m);
            }
        }
        typeSerializer.h(jsonGenerator, g10);
    }

    public MapSerializer H(Object obj, boolean z10) {
        if (obj == this.f10407m && z10 == this.f10408n) {
            return this;
        }
        _ensureOverride("withContentInclusion");
        return new MapSerializer(this, this.f10403i, obj, z10);
    }

    public MapSerializer I(Object obj) {
        if (this.f10406l == obj) {
            return this;
        }
        _ensureOverride("withFilterId");
        return new MapSerializer(this, obj, this.f10409o);
    }

    public MapSerializer J(c cVar, h<?> hVar, h<?> hVar2, Set<String> set, boolean z10) {
        _ensureOverride("withResolved");
        MapSerializer mapSerializer = new MapSerializer(this, cVar, hVar, hVar2, set);
        if (z10 != mapSerializer.f10409o) {
            return new MapSerializer(mapSerializer, this.f10406l, z10);
        }
        return mapSerializer;
    }

    /* access modifiers changed from: protected */
    public void _ensureOverride(String str) {
        ClassUtil.g0(MapSerializer.class, this, str);
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(com.fasterxml.jackson.databind.ser.impl.f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d k10 = fVar.k(cls, serializerProvider, this.f10397c);
        com.fasterxml.jackson.databind.ser.impl.f fVar2 = k10.f10342b;
        if (fVar != fVar2) {
            this.f10404j = fVar2;
        }
        return k10.f10341a;
    }

    /* access modifiers changed from: protected */
    public boolean _hasNullKey(Map<?, ?> map) {
        return (map instanceof HashMap) && map.containsKey((Object) null);
    }

    /* access modifiers changed from: protected */
    public Map<?, ?> _orderEntries(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (map instanceof SortedMap) {
            return map;
        }
        if (!_hasNullKey(map)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry next : map.entrySet()) {
            Object key = next.getKey();
            if (key == null) {
                _writeNullKeyedEntry(jsonGenerator, serializerProvider, next.getValue());
            } else {
                treeMap.put(key, next.getValue());
            }
        }
        return treeMap;
    }

    /* access modifiers changed from: protected */
    public void _writeNullKeyedEntry(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, Object obj) throws IOException {
        h<Object> hVar;
        h<Object> t10 = serializerProvider.t(this.f10399e, this.f10397c);
        if (obj != null) {
            hVar = this.f10402h;
            if (hVar == null) {
                hVar = _findSerializer(serializerProvider, obj);
            }
            Object obj2 = this.f10407m;
            if (obj2 == f10396q) {
                if (hVar.d(serializerProvider, obj)) {
                    return;
                }
            } else if (obj2 != null && obj2.equals(obj)) {
                return;
            }
        } else if (!this.f10408n) {
            hVar = serializerProvider.I();
        } else {
            return;
        }
        try {
            t10.f(null, jsonGenerator, serializerProvider);
            hVar.f(obj, jsonGenerator, serializerProvider);
        } catch (Exception e10) {
            t(serializerProvider, e10, obj, "");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00fa, code lost:
        if (r0 != 5) goto L_0x0133;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r13, com.fasterxml.jackson.databind.c r14) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r12 = this;
            com.fasterxml.jackson.databind.AnnotationIntrospector r0 = r13.F()
            r1 = 0
            if (r14 != 0) goto L_0x0009
            r2 = r1
            goto L_0x000d
        L_0x0009:
            com.fasterxml.jackson.databind.introspect.d r2 = r14.a()
        L_0x000d:
            boolean r3 = com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(r2, r0)
            if (r3 == 0) goto L_0x002c
            java.lang.Object r3 = r0.r(r2)
            if (r3 == 0) goto L_0x001e
            com.fasterxml.jackson.databind.h r3 = r13.c0(r2, r3)
            goto L_0x001f
        L_0x001e:
            r3 = r1
        L_0x001f:
            java.lang.Object r4 = r0.d(r2)
            if (r4 == 0) goto L_0x002a
            com.fasterxml.jackson.databind.h r4 = r13.c0(r2, r4)
            goto L_0x002e
        L_0x002a:
            r4 = r1
            goto L_0x002e
        L_0x002c:
            r3 = r1
            r4 = r3
        L_0x002e:
            if (r4 != 0) goto L_0x0032
            com.fasterxml.jackson.databind.h<java.lang.Object> r4 = r12.f10402h
        L_0x0032:
            com.fasterxml.jackson.databind.h r4 = r12.k(r13, r14, r4)
            if (r4 != 0) goto L_0x004a
            boolean r5 = r12.f10398d
            if (r5 == 0) goto L_0x004a
            com.fasterxml.jackson.databind.JavaType r5 = r12.f10400f
            boolean r5 = r5.G()
            if (r5 != 0) goto L_0x004a
            com.fasterxml.jackson.databind.JavaType r4 = r12.f10400f
            com.fasterxml.jackson.databind.h r4 = r13.B(r4, r14)
        L_0x004a:
            r8 = r4
            if (r3 != 0) goto L_0x004f
            com.fasterxml.jackson.databind.h<java.lang.Object> r3 = r12.f10401g
        L_0x004f:
            if (r3 != 0) goto L_0x0058
            com.fasterxml.jackson.databind.JavaType r3 = r12.f10399e
            com.fasterxml.jackson.databind.h r3 = r13.r(r3, r14)
            goto L_0x005c
        L_0x0058:
            com.fasterxml.jackson.databind.h r3 = r13.Q(r3, r14)
        L_0x005c:
            r7 = r3
            java.util.Set<java.lang.String> r3 = r12.f10405k
            boolean r4 = com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(r2, r0)
            r11 = 0
            if (r4 == 0) goto L_0x00a4
            com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value r4 = r0.G(r2)
            if (r4 == 0) goto L_0x0098
            java.util.Set r4 = r4.d()
            boolean r5 = com.fasterxml.jackson.databind.ser.std.StdSerializer._nonEmpty(r4)
            if (r5 == 0) goto L_0x0098
            if (r3 != 0) goto L_0x007e
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            goto L_0x0084
        L_0x007e:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>(r3)
            r3 = r5
        L_0x0084:
            java.util.Iterator r4 = r4.iterator()
        L_0x0088:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0098
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            r3.add(r5)
            goto L_0x0088
        L_0x0098:
            java.lang.Boolean r2 = r0.P(r2)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = r4.equals(r2)
            r9 = r3
            goto L_0x00a6
        L_0x00a4:
            r9 = r3
            r2 = 0
        L_0x00a6:
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r12.n(r13, r14, r3)
            if (r3 == 0) goto L_0x00ba
            com.fasterxml.jackson.annotation.JsonFormat$a r4 = com.fasterxml.jackson.annotation.JsonFormat.a.WRITE_SORTED_MAP_ENTRIES
            java.lang.Boolean r3 = r3.b(r4)
            if (r3 == 0) goto L_0x00ba
            boolean r2 = r3.booleanValue()
        L_0x00ba:
            r10 = r2
            r5 = r12
            r6 = r14
            com.fasterxml.jackson.databind.ser.std.MapSerializer r2 = r5.J(r6, r7, r8, r9, r10)
            if (r14 == 0) goto L_0x0137
            com.fasterxml.jackson.databind.introspect.d r3 = r14.a()
            if (r3 == 0) goto L_0x00d3
            java.lang.Object r0 = r0.l(r3)
            if (r0 == 0) goto L_0x00d3
            com.fasterxml.jackson.databind.ser.std.MapSerializer r2 = r2.I(r0)
        L_0x00d3:
            com.fasterxml.jackson.databind.SerializationConfig r0 = r13.d()
            com.fasterxml.jackson.annotation.n$b r14 = r14.g(r0, r1)
            if (r14 == 0) goto L_0x0137
            com.fasterxml.jackson.annotation.n$a r0 = r14.f()
            com.fasterxml.jackson.annotation.n$a r3 = com.fasterxml.jackson.annotation.n.a.USE_DEFAULTS
            if (r0 == r3) goto L_0x0137
            int[] r3 = com.fasterxml.jackson.databind.ser.std.MapSerializer.a.f10410a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r3 = 1
            if (r0 == r3) goto L_0x011c
            r4 = 2
            if (r0 == r4) goto L_0x0110
            r4 = 3
            if (r0 == r4) goto L_0x010d
            r4 = 4
            if (r0 == r4) goto L_0x00fd
            r13 = 5
            if (r0 == r13) goto L_0x0132
            goto L_0x0133
        L_0x00fd:
            java.lang.Class r14 = r14.e()
            java.lang.Object r1 = r13.R(r1, r14)
            if (r1 != 0) goto L_0x0108
            goto L_0x0132
        L_0x0108:
            boolean r11 = r13.S(r1)
            goto L_0x0133
        L_0x010d:
            java.lang.Object r1 = f10396q
            goto L_0x0132
        L_0x0110:
            com.fasterxml.jackson.databind.JavaType r13 = r12.f10400f
            boolean r13 = r13.b()
            if (r13 == 0) goto L_0x0132
            java.lang.Object r13 = f10396q
            r1 = r13
            goto L_0x0132
        L_0x011c:
            com.fasterxml.jackson.databind.JavaType r13 = r12.f10400f
            java.lang.Object r1 = com.fasterxml.jackson.databind.util.d.a(r13)
            if (r1 == 0) goto L_0x0132
            java.lang.Class r13 = r1.getClass()
            boolean r13 = r13.isArray()
            if (r13 == 0) goto L_0x0132
            java.lang.Object r1 = com.fasterxml.jackson.databind.util.ArrayBuilders.a(r1)
        L_0x0132:
            r11 = 1
        L_0x0133:
            com.fasterxml.jackson.databind.ser.std.MapSerializer r2 = r2.H(r1, r11)
        L_0x0137:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    public JavaType x() {
        return this.f10400f;
    }

    /* renamed from: y */
    public boolean d(SerializerProvider serializerProvider, Map<?, ?> map) {
        boolean z10;
        if (map.isEmpty()) {
            return true;
        }
        Object obj = this.f10407m;
        if (obj == null && !this.f10408n) {
            return false;
        }
        h<Object> hVar = this.f10402h;
        if (f10396q == obj) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (hVar != null) {
            for (Object next : map.values()) {
                if (next == null) {
                    if (!this.f10408n) {
                        return false;
                    }
                } else if (z10) {
                    if (!hVar.d(serializerProvider, next)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            }
            return true;
        }
        for (Object next2 : map.values()) {
            if (next2 != null) {
                try {
                    h<Object> _findSerializer = _findSerializer(serializerProvider, next2);
                    if (!z10) {
                        if (obj != null && obj.equals(map)) {
                        }
                        return false;
                    } else if (!_findSerializer.d(serializerProvider, next2)) {
                        return false;
                    }
                } catch (JsonMappingException unused) {
                }
            } else if (!this.f10408n) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: z */
    public void f(Map<?, ?> map, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        com.fasterxml.jackson.databind.ser.h o10;
        jsonGenerator.z1(map);
        if (!map.isEmpty()) {
            if (this.f10409o || serializerProvider.U(q.ORDER_MAP_ENTRIES_BY_KEYS)) {
                map = _orderEntries(map, jsonGenerator, serializerProvider);
            }
            Map<?, ?> map2 = map;
            Object obj = this.f10406l;
            if (obj == null || (o10 = o(serializerProvider, obj, map2)) == null) {
                Object obj2 = this.f10407m;
                if (obj2 != null || this.f10408n) {
                    E(map2, jsonGenerator, serializerProvider, obj2);
                } else {
                    h<Object> hVar = this.f10402h;
                    if (hVar != null) {
                        B(map2, jsonGenerator, serializerProvider, hVar);
                    } else {
                        A(map2, jsonGenerator, serializerProvider);
                    }
                }
            } else {
                D(map2, jsonGenerator, serializerProvider, o10, this.f10407m);
            }
        }
        jsonGenerator.a1();
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void _ensureOverride() {
        _ensureOverride("N/A");
    }

    public MapSerializer _withValueTypeSerializer(TypeSerializer typeSerializer) {
        if (this.f10403i == typeSerializer) {
            return this;
        }
        _ensureOverride("_withValueTypeSerializer");
        return new MapSerializer(this, typeSerializer, this.f10407m, this.f10408n);
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(com.fasterxml.jackson.databind.ser.impl.f fVar, JavaType javaType, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d j10 = fVar.j(javaType, serializerProvider, this.f10397c);
        com.fasterxml.jackson.databind.ser.impl.f fVar2 = j10.f10342b;
        if (fVar != fVar2) {
            this.f10404j = fVar2;
        }
        return j10.f10341a;
    }

    protected MapSerializer(MapSerializer mapSerializer, c cVar, h<?> hVar, h<?> hVar2, Set<String> set) {
        super(Map.class, false);
        this.f10405k = (set == null || set.isEmpty()) ? null : set;
        this.f10399e = mapSerializer.f10399e;
        this.f10400f = mapSerializer.f10400f;
        this.f10398d = mapSerializer.f10398d;
        this.f10403i = mapSerializer.f10403i;
        this.f10401g = hVar;
        this.f10402h = hVar2;
        this.f10404j = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10397c = cVar;
        this.f10406l = mapSerializer.f10406l;
        this.f10409o = mapSerializer.f10409o;
        this.f10407m = mapSerializer.f10407m;
        this.f10408n = mapSerializer.f10408n;
    }

    protected MapSerializer(MapSerializer mapSerializer, TypeSerializer typeSerializer, Object obj, boolean z10) {
        super(Map.class, false);
        this.f10405k = mapSerializer.f10405k;
        this.f10399e = mapSerializer.f10399e;
        this.f10400f = mapSerializer.f10400f;
        this.f10398d = mapSerializer.f10398d;
        this.f10403i = typeSerializer;
        this.f10401g = mapSerializer.f10401g;
        this.f10402h = mapSerializer.f10402h;
        this.f10404j = mapSerializer.f10404j;
        this.f10397c = mapSerializer.f10397c;
        this.f10406l = mapSerializer.f10406l;
        this.f10409o = mapSerializer.f10409o;
        this.f10407m = obj;
        this.f10408n = z10;
    }

    protected MapSerializer(MapSerializer mapSerializer, Object obj, boolean z10) {
        super(Map.class, false);
        this.f10405k = mapSerializer.f10405k;
        this.f10399e = mapSerializer.f10399e;
        this.f10400f = mapSerializer.f10400f;
        this.f10398d = mapSerializer.f10398d;
        this.f10403i = mapSerializer.f10403i;
        this.f10401g = mapSerializer.f10401g;
        this.f10402h = mapSerializer.f10402h;
        this.f10404j = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10397c = mapSerializer.f10397c;
        this.f10406l = obj;
        this.f10409o = z10;
        this.f10407m = mapSerializer.f10407m;
        this.f10408n = mapSerializer.f10408n;
    }
}
