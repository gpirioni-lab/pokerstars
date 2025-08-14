package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.cfg.g;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.BasicBeanDescription;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.jsontype.e;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.CollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSetSerializer;
import com.fasterxml.jackson.databind.ser.std.IterableSerializer;
import com.fasterxml.jackson.databind.ser.std.JsonValueSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.j;
import com.fasterxml.jackson.databind.ser.std.k;
import com.fasterxml.jackson.databind.ser.std.m;
import com.fasterxml.jackson.databind.ser.std.o;
import com.fasterxml.jackson.databind.ser.std.r;
import com.fasterxml.jackson.databind.ser.std.s;
import com.fasterxml.jackson.databind.ser.std.t;
import com.fasterxml.jackson.databind.ser.std.u;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.d;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import r6.f;

public abstract class BasicSerializerFactory extends k implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    protected static final HashMap<String, h<?>> f10248b;

    /* renamed from: c  reason: collision with root package name */
    protected static final HashMap<String, Class<? extends h<?>>> f10249c;

    /* renamed from: a  reason: collision with root package name */
    protected final g f10250a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10251a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10252b;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0064 */
        static {
            /*
                com.fasterxml.jackson.annotation.n$a[] r0 = com.fasterxml.jackson.annotation.n.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10252b = r0
                r1 = 1
                com.fasterxml.jackson.annotation.n$a r2 = com.fasterxml.jackson.annotation.n.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10252b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.n$a r3 = com.fasterxml.jackson.annotation.n.a.NON_ABSENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10252b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.n$a r4 = com.fasterxml.jackson.annotation.n.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f10252b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.n$a r4 = com.fasterxml.jackson.annotation.n.a.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r3 = f10252b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.n$a r4 = com.fasterxml.jackson.annotation.n.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5 = 5
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r3 = f10252b     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.n$a r4 = com.fasterxml.jackson.annotation.n.a.USE_DEFAULTS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r5 = 6
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                com.fasterxml.jackson.annotation.JsonFormat$c[] r3 = com.fasterxml.jackson.annotation.JsonFormat.c.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f10251a = r3
                com.fasterxml.jackson.annotation.JsonFormat$c r4 = com.fasterxml.jackson.annotation.JsonFormat.c.STRING     // Catch:{ NoSuchFieldError -> 0x005a }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                int[] r1 = f10251a     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.fasterxml.jackson.annotation.JsonFormat$c r3 = com.fasterxml.jackson.annotation.JsonFormat.c.OBJECT     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                int[] r0 = f10251a     // Catch:{ NoSuchFieldError -> 0x006e }
                com.fasterxml.jackson.annotation.JsonFormat$c r1 = com.fasterxml.jackson.annotation.JsonFormat.c.ARRAY     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.a.<clinit>():void");
        }
    }

    static {
        HashMap<String, Class<? extends h<?>>> hashMap = new HashMap<>();
        HashMap<String, h<?>> hashMap2 = new HashMap<>();
        hashMap2.put(String.class.getName(), new r());
        t tVar = t.f10467c;
        hashMap2.put(StringBuffer.class.getName(), tVar);
        hashMap2.put(StringBuilder.class.getName(), tVar);
        hashMap2.put(Character.class.getName(), tVar);
        hashMap2.put(Character.TYPE.getName(), tVar);
        k.a(hashMap2);
        hashMap2.put(Boolean.TYPE.getName(), new com.fasterxml.jackson.databind.ser.std.a(true));
        hashMap2.put(Boolean.class.getName(), new com.fasterxml.jackson.databind.ser.std.a(false));
        hashMap2.put(BigInteger.class.getName(), new j(BigInteger.class));
        hashMap2.put(BigDecimal.class.getName(), new j(BigDecimal.class));
        hashMap2.put(Calendar.class.getName(), CalendarSerializer.f10382f);
        hashMap2.put(Date.class.getName(), DateSerializer.f10383f);
        for (Map.Entry next : o.a()) {
            Object value = next.getValue();
            if (value instanceof h) {
                hashMap2.put(((Class) next.getKey()).getName(), (h) value);
            } else {
                hashMap.put(((Class) next.getKey()).getName(), (Class) value);
            }
        }
        hashMap.put(TokenBuffer.class.getName(), u.class);
        f10248b = hashMap2;
        f10249c = hashMap;
    }

    protected BasicSerializerFactory(g gVar) {
        this.f10250a = gVar == null ? new g() : gVar;
    }

    /* access modifiers changed from: protected */
    public boolean A(Class<?> cls) {
        return RandomAccess.class.isAssignableFrom(cls);
    }

    /* access modifiers changed from: protected */
    public boolean B(SerializationConfig serializationConfig, b bVar, TypeSerializer typeSerializer) {
        if (typeSerializer != null) {
            return false;
        }
        f.b Q = serializationConfig.g().Q(bVar.u());
        if (Q == null || Q == f.b.DEFAULT_TYPING) {
            return serializationConfig.C(com.fasterxml.jackson.databind.j.USE_STATIC_TYPING);
        }
        if (Q == f.b.STATIC) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public MapSerializer _checkMapContentInclusion(SerializerProvider serializerProvider, b bVar, MapSerializer mapSerializer) throws JsonMappingException {
        n.a aVar;
        JavaType x10 = mapSerializer.x();
        n.b _findInclusionWithContent = _findInclusionWithContent(serializerProvider, bVar, x10, Map.class);
        if (_findInclusionWithContent == null) {
            aVar = n.a.USE_DEFAULTS;
        } else {
            aVar = _findInclusionWithContent.f();
        }
        boolean z10 = true;
        Object obj = null;
        if (aVar != n.a.USE_DEFAULTS && aVar != n.a.ALWAYS) {
            int i10 = a.f10252b[aVar.ordinal()];
            if (i10 == 1) {
                obj = d.a(x10);
                if (obj != null && obj.getClass().isArray()) {
                    obj = ArrayBuilders.a(obj);
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    obj = MapSerializer.f10396q;
                } else if (i10 == 4 && (obj = serializerProvider.R((com.fasterxml.jackson.databind.introspect.j) null, _findInclusionWithContent.e())) != null) {
                    z10 = serializerProvider.S(obj);
                }
            } else if (x10.b()) {
                obj = MapSerializer.f10396q;
            }
            return mapSerializer.H(obj, z10);
        } else if (!serializerProvider.U(q.WRITE_NULL_MAP_VALUES)) {
            return mapSerializer.H((Object) null, true);
        } else {
            return mapSerializer;
        }
    }

    /* access modifiers changed from: protected */
    public h<Object> _findContentSerializer(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object d10 = serializerProvider.F().d(aVar);
        if (d10 != null) {
            return serializerProvider.c0(aVar, d10);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public n.b _findInclusionWithContent(SerializerProvider serializerProvider, b bVar, JavaType javaType, Class<?> cls) throws JsonMappingException {
        SerializationConfig H = serializerProvider.d();
        n.b q10 = H.q(cls, bVar.p(H.N()));
        n.b q11 = H.q(javaType.p(), (n.b) null);
        if (q11 == null) {
            return q10;
        }
        int i10 = a.f10252b[q11.h().ordinal()];
        if (i10 == 4) {
            return q10.k(q11.e());
        }
        if (i10 != 6) {
            return q10.l(q11.h());
        }
        return q10;
    }

    /* access modifiers changed from: protected */
    public h<Object> _findKeySerializer(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object r10 = serializerProvider.F().r(aVar);
        if (r10 != null) {
            return serializerProvider.c0(aVar, r10);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001b A[LOOP:0: B:3:0x001b->B:6:0x002b, LOOP_START, PHI: r2 
      PHI: (r2v10 com.fasterxml.jackson.databind.h<?>) = (r2v0 com.fasterxml.jackson.databind.h<?>), (r2v13 com.fasterxml.jackson.databind.h<?>) binds: [B:2:0x0011, B:6:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<java.lang.Object> a(com.fasterxml.jackson.databind.SerializationConfig r5, com.fasterxml.jackson.databind.JavaType r6, com.fasterxml.jackson.databind.h<java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.Class r0 = r6.p()
            com.fasterxml.jackson.databind.b r0 = r5.A(r0)
            com.fasterxml.jackson.databind.cfg.g r1 = r4.f10250a
            boolean r1 = r1.a()
            r2 = 0
            if (r1 == 0) goto L_0x002d
            com.fasterxml.jackson.databind.cfg.g r1 = r4.f10250a
            java.lang.Iterable r1 = r1.c()
            java.util.Iterator r1 = r1.iterator()
        L_0x001b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x002d
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.l r2 = (com.fasterxml.jackson.databind.ser.l) r2
            com.fasterxml.jackson.databind.h r2 = r2.c(r5, r6, r0)
            if (r2 == 0) goto L_0x001b
        L_0x002d:
            if (r2 != 0) goto L_0x0071
            if (r7 != 0) goto L_0x0072
            java.lang.Class r7 = r6.p()
            r1 = 0
            com.fasterxml.jackson.databind.h r7 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.b(r5, r7, r1)
            if (r7 != 0) goto L_0x0072
            com.fasterxml.jackson.databind.b r0 = r5.X(r6)
            com.fasterxml.jackson.databind.introspect.d r7 = r0.j()
            if (r7 == 0) goto L_0x0068
            java.lang.Class r1 = r7.e()
            r2 = 1
            com.fasterxml.jackson.databind.h r1 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.b(r5, r1, r2)
            boolean r2 = r5.b()
            if (r2 == 0) goto L_0x0062
            java.lang.reflect.Member r2 = r7.m()
            com.fasterxml.jackson.databind.j r3 = com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r3 = r5.C(r3)
            com.fasterxml.jackson.databind.util.ClassUtil.c(r2, r3)
        L_0x0062:
            com.fasterxml.jackson.databind.ser.std.JsonValueSerializer r2 = new com.fasterxml.jackson.databind.ser.std.JsonValueSerializer
            r2.<init>(r7, r1)
            goto L_0x0071
        L_0x0068:
            java.lang.Class r7 = r6.p()
            com.fasterxml.jackson.databind.h r7 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.a(r5, r7)
            goto L_0x0072
        L_0x0071:
            r7 = r2
        L_0x0072:
            com.fasterxml.jackson.databind.cfg.g r1 = r4.f10250a
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x0095
            com.fasterxml.jackson.databind.cfg.g r1 = r4.f10250a
            java.lang.Iterable r1 = r1.d()
            java.util.Iterator r1 = r1.iterator()
        L_0x0084:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0095
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.e r2 = (com.fasterxml.jackson.databind.ser.e) r2
            com.fasterxml.jackson.databind.h r7 = r2.f(r5, r6, r0, r7)
            goto L_0x0084
        L_0x0095:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.a(com.fasterxml.jackson.databind.SerializationConfig, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.h):com.fasterxml.jackson.databind.h");
    }

    public TypeSerializer c(SerializationConfig serializationConfig, JavaType javaType) {
        Collection<com.fasterxml.jackson.databind.jsontype.a> collection;
        AnnotatedClass u10 = serializationConfig.A(javaType.p()).u();
        e<?> V = serializationConfig.g().V(serializationConfig, u10, javaType);
        if (V == null) {
            V = serializationConfig.s(javaType);
            collection = null;
        } else {
            collection = serializationConfig.Q().a(serializationConfig, u10);
        }
        if (V == null) {
            return null;
        }
        return V.f(serializationConfig, javaType, collection);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x000d A[LOOP:0: B:1:0x000d->B:4:0x0022, LOOP_START, PHI: r0 
      PHI: (r0v2 com.fasterxml.jackson.databind.h<?>) = (r0v1 com.fasterxml.jackson.databind.h<?>), (r0v15 com.fasterxml.jackson.databind.h<?>) binds: [B:0:0x0000, B:4:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> d(com.fasterxml.jackson.databind.SerializerProvider r8, com.fasterxml.jackson.databind.type.ArrayType r9, com.fasterxml.jackson.databind.b r10, boolean r11, com.fasterxml.jackson.databind.jsontype.TypeSerializer r12, com.fasterxml.jackson.databind.h<java.lang.Object> r13) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.SerializationConfig r8 = r8.d()
            java.lang.Iterable r0 = r7.p()
            java.util.Iterator r6 = r0.iterator()
            r0 = 0
        L_0x000d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0024
            java.lang.Object r0 = r6.next()
            com.fasterxml.jackson.databind.ser.l r0 = (com.fasterxml.jackson.databind.ser.l) r0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r12
            r5 = r13
            com.fasterxml.jackson.databind.h r0 = r0.f(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x000d
        L_0x0024:
            if (r0 != 0) goto L_0x0048
            java.lang.Class r1 = r9.p()
            if (r13 == 0) goto L_0x0032
            boolean r2 = com.fasterxml.jackson.databind.util.ClassUtil.K(r13)
            if (r2 == 0) goto L_0x003d
        L_0x0032:
            java.lang.Class<java.lang.String[]> r0 = java.lang.String[].class
            if (r0 != r1) goto L_0x0039
            com.fasterxml.jackson.databind.ser.impl.StringArraySerializer r0 = com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.f10320g
            goto L_0x003d
        L_0x0039:
            com.fasterxml.jackson.databind.h r0 = com.fasterxml.jackson.databind.ser.std.StdArraySerializers.a(r1)
        L_0x003d:
            if (r0 != 0) goto L_0x0048
            com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer r0 = new com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer
            com.fasterxml.jackson.databind.JavaType r1 = r9.k()
            r0.<init>(r1, r11, r12, r13)
        L_0x0048:
            com.fasterxml.jackson.databind.cfg.g r11 = r7.f10250a
            boolean r11 = r11.b()
            if (r11 == 0) goto L_0x006b
            com.fasterxml.jackson.databind.cfg.g r11 = r7.f10250a
            java.lang.Iterable r11 = r11.d()
            java.util.Iterator r11 = r11.iterator()
        L_0x005a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x006b
            java.lang.Object r12 = r11.next()
            com.fasterxml.jackson.databind.ser.e r12 = (com.fasterxml.jackson.databind.ser.e) r12
            com.fasterxml.jackson.databind.h r0 = r12.b(r8, r9, r10, r0)
            goto L_0x005a
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.d(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.type.ArrayType, com.fasterxml.jackson.databind.b, boolean, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.h):com.fasterxml.jackson.databind.h");
    }

    /* access modifiers changed from: protected */
    public h<?> e(SerializerProvider serializerProvider, ReferenceType referenceType, b bVar, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) throws JsonMappingException {
        n.a aVar;
        JavaType q10 = referenceType.a();
        n.b _findInclusionWithContent = _findInclusionWithContent(serializerProvider, bVar, q10, AtomicReference.class);
        if (_findInclusionWithContent == null) {
            aVar = n.a.USE_DEFAULTS;
        } else {
            aVar = _findInclusionWithContent.f();
        }
        boolean z11 = true;
        Object obj = null;
        if (aVar == n.a.USE_DEFAULTS || aVar == n.a.ALWAYS) {
            z11 = false;
        } else {
            int i10 = a.f10252b[aVar.ordinal()];
            if (i10 == 1) {
                obj = d.a(q10);
                if (obj != null && obj.getClass().isArray()) {
                    obj = ArrayBuilders.a(obj);
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    obj = MapSerializer.f10396q;
                } else if (i10 == 4 && (obj = serializerProvider.R((com.fasterxml.jackson.databind.introspect.j) null, _findInclusionWithContent.e())) != null) {
                    z11 = serializerProvider.S(obj);
                }
            } else if (q10.b()) {
                obj = MapSerializer.f10396q;
            }
        }
        return new AtomicReferenceSerializer(referenceType, z10, typeSerializer, hVar).u(obj, z11);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0019 A[LOOP:0: B:1:0x0019->B:4:0x0032, LOOP_START, PHI: r1 
      PHI: (r1v2 com.fasterxml.jackson.databind.h<?>) = (r1v1 com.fasterxml.jackson.databind.h<?>), (r1v20 com.fasterxml.jackson.databind.h<?>) binds: [B:0:0x0000, B:4:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> f(com.fasterxml.jackson.databind.SerializerProvider r16, com.fasterxml.jackson.databind.type.CollectionType r17, com.fasterxml.jackson.databind.b r18, boolean r19, com.fasterxml.jackson.databind.jsontype.TypeSerializer r20, com.fasterxml.jackson.databind.h<java.lang.Object> r21) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r15 = this;
            r0 = r15
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            com.fasterxml.jackson.databind.SerializationConfig r12 = r16.d()
            java.lang.Iterable r1 = r15.p()
            java.util.Iterator r13 = r1.iterator()
            r14 = 0
            r1 = r14
        L_0x0019:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L_0x0034
            java.lang.Object r1 = r13.next()
            com.fasterxml.jackson.databind.ser.l r1 = (com.fasterxml.jackson.databind.ser.l) r1
            r2 = r12
            r3 = r17
            r4 = r18
            r5 = r20
            r6 = r21
            com.fasterxml.jackson.databind.h r1 = r1.g(r2, r3, r4, r5, r6)
            if (r1 == 0) goto L_0x0019
        L_0x0034:
            if (r1 != 0) goto L_0x009e
            com.fasterxml.jackson.databind.h r1 = r15.w(r16, r17, r18)
            if (r1 != 0) goto L_0x009e
            com.fasterxml.jackson.annotation.JsonFormat$Value r2 = r7.g(r14)
            if (r2 == 0) goto L_0x004b
            com.fasterxml.jackson.annotation.JsonFormat$c r2 = r2.f()
            com.fasterxml.jackson.annotation.JsonFormat$c r3 = com.fasterxml.jackson.annotation.JsonFormat.c.OBJECT
            if (r2 != r3) goto L_0x004b
            return r14
        L_0x004b:
            java.lang.Class r2 = r17.p()
            java.lang.Class<java.util.EnumSet> r3 = java.util.EnumSet.class
            boolean r3 = r3.isAssignableFrom(r2)
            if (r3 == 0) goto L_0x0068
            com.fasterxml.jackson.databind.JavaType r1 = r17.k()
            boolean r2 = r1.D()
            if (r2 != 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r14 = r1
        L_0x0063:
            com.fasterxml.jackson.databind.h r1 = r15.j(r14)
            goto L_0x009e
        L_0x0068:
            com.fasterxml.jackson.databind.JavaType r3 = r17.k()
            java.lang.Class r3 = r3.p()
            boolean r2 = r15.A(r2)
            if (r2 == 0) goto L_0x008a
            if (r3 != r11) goto L_0x0081
            boolean r2 = com.fasterxml.jackson.databind.util.ClassUtil.K(r21)
            if (r2 == 0) goto L_0x0094
            com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer r1 = com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer.f10302d
            goto L_0x0094
        L_0x0081:
            com.fasterxml.jackson.databind.JavaType r1 = r17.k()
            com.fasterxml.jackson.databind.ser.ContainerSerializer r1 = r15.k(r1, r8, r9, r10)
            goto L_0x0094
        L_0x008a:
            if (r3 != r11) goto L_0x0094
            boolean r2 = com.fasterxml.jackson.databind.util.ClassUtil.K(r21)
            if (r2 == 0) goto L_0x0094
            com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer r1 = com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.f10322d
        L_0x0094:
            if (r1 != 0) goto L_0x009e
            com.fasterxml.jackson.databind.JavaType r1 = r17.k()
            com.fasterxml.jackson.databind.ser.ContainerSerializer r1 = r15.g(r1, r8, r9, r10)
        L_0x009e:
            com.fasterxml.jackson.databind.cfg.g r2 = r0.f10250a
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x00c3
            com.fasterxml.jackson.databind.cfg.g r2 = r0.f10250a
            java.lang.Iterable r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
        L_0x00b0:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00c3
            java.lang.Object r3 = r2.next()
            com.fasterxml.jackson.databind.ser.e r3 = (com.fasterxml.jackson.databind.ser.e) r3
            r4 = r17
            com.fasterxml.jackson.databind.h r1 = r3.d(r12, r4, r7, r1)
            goto L_0x00b0
        L_0x00c3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.f(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.type.CollectionType, com.fasterxml.jackson.databind.b, boolean, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.h):com.fasterxml.jackson.databind.h");
    }

    public ContainerSerializer<?> g(JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        return new CollectionSerializer(javaType, z10, typeSerializer, hVar);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e A[LOOP:0: B:21:0x006e->B:24:0x0088, LOOP_START, PHI: r3 
      PHI: (r3v13 com.fasterxml.jackson.databind.h<?>) = (r3v1 com.fasterxml.jackson.databind.h<?>), (r3v21 com.fasterxml.jackson.databind.h<?>) binds: [B:20:0x0066, B:24:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> h(com.fasterxml.jackson.databind.SerializerProvider r19, com.fasterxml.jackson.databind.JavaType r20, com.fasterxml.jackson.databind.b r21, boolean r22) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r18 = this;
            r8 = r18
            r1 = r19
            r7 = r21
            com.fasterxml.jackson.databind.SerializationConfig r0 = r19.d()
            if (r22 != 0) goto L_0x0024
            boolean r2 = r20.N()
            if (r2 == 0) goto L_0x0024
            boolean r2 = r20.C()
            if (r2 == 0) goto L_0x0022
            com.fasterxml.jackson.databind.JavaType r2 = r20.k()
            boolean r2 = r2.G()
            if (r2 != 0) goto L_0x0024
        L_0x0022:
            r2 = 1
            goto L_0x0026
        L_0x0024:
            r2 = r22
        L_0x0026:
            com.fasterxml.jackson.databind.JavaType r3 = r20.k()
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r16 = r8.c(r0, r3)
            if (r16 == 0) goto L_0x0033
            r2 = 0
            r4 = 0
            goto L_0x0034
        L_0x0033:
            r4 = r2
        L_0x0034:
            com.fasterxml.jackson.databind.introspect.AnnotatedClass r2 = r21.u()
            com.fasterxml.jackson.databind.h r17 = r8._findContentSerializer(r1, r2)
            boolean r2 = r20.H()
            r3 = 0
            if (r2 == 0) goto L_0x00b6
            r2 = r20
            com.fasterxml.jackson.databind.type.MapLikeType r2 = (com.fasterxml.jackson.databind.type.MapLikeType) r2
            com.fasterxml.jackson.databind.introspect.AnnotatedClass r5 = r21.u()
            com.fasterxml.jackson.databind.h r5 = r8._findKeySerializer(r1, r5)
            boolean r6 = r2.W()
            if (r6 == 0) goto L_0x0066
            com.fasterxml.jackson.databind.type.MapType r2 = (com.fasterxml.jackson.databind.type.MapType) r2
            r0 = r18
            r1 = r19
            r3 = r21
            r6 = r16
            r7 = r17
            com.fasterxml.jackson.databind.h r0 = r0.o(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L_0x0066:
            java.lang.Iterable r4 = r18.p()
            java.util.Iterator r4 = r4.iterator()
        L_0x006e:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x008a
            java.lang.Object r3 = r4.next()
            r9 = r3
            com.fasterxml.jackson.databind.ser.l r9 = (com.fasterxml.jackson.databind.ser.l) r9
            r10 = r0
            r11 = r2
            r12 = r21
            r13 = r5
            r14 = r16
            r15 = r17
            com.fasterxml.jackson.databind.h r3 = r9.b(r10, r11, r12, r13, r14, r15)
            if (r3 == 0) goto L_0x006e
        L_0x008a:
            if (r3 != 0) goto L_0x0090
            com.fasterxml.jackson.databind.h r3 = r18.w(r19, r20, r21)
        L_0x0090:
            if (r3 == 0) goto L_0x00b5
            com.fasterxml.jackson.databind.cfg.g r1 = r8.f10250a
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x00b5
            com.fasterxml.jackson.databind.cfg.g r1 = r8.f10250a
            java.lang.Iterable r1 = r1.d()
            java.util.Iterator r1 = r1.iterator()
        L_0x00a4:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00b5
            java.lang.Object r4 = r1.next()
            com.fasterxml.jackson.databind.ser.e r4 = (com.fasterxml.jackson.databind.ser.e) r4
            com.fasterxml.jackson.databind.h r3 = r4.g(r0, r2, r7, r3)
            goto L_0x00a4
        L_0x00b5:
            return r3
        L_0x00b6:
            boolean r2 = r20.A()
            if (r2 == 0) goto L_0x012b
            r9 = r20
            com.fasterxml.jackson.databind.type.CollectionLikeType r9 = (com.fasterxml.jackson.databind.type.CollectionLikeType) r9
            boolean r2 = r9.W()
            if (r2 == 0) goto L_0x00d8
            r2 = r9
            com.fasterxml.jackson.databind.type.CollectionType r2 = (com.fasterxml.jackson.databind.type.CollectionType) r2
            r0 = r18
            r1 = r19
            r3 = r21
            r5 = r16
            r6 = r17
            com.fasterxml.jackson.databind.h r0 = r0.f(r1, r2, r3, r4, r5, r6)
            return r0
        L_0x00d8:
            java.lang.Iterable r2 = r18.p()
            java.util.Iterator r10 = r2.iterator()
        L_0x00e0:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00fe
            java.lang.Object r2 = r10.next()
            com.fasterxml.jackson.databind.ser.l r2 = (com.fasterxml.jackson.databind.ser.l) r2
            r3 = r0
            r4 = r9
            r5 = r21
            r6 = r16
            r11 = r7
            r7 = r17
            com.fasterxml.jackson.databind.h r3 = r2.e(r3, r4, r5, r6, r7)
            if (r3 == 0) goto L_0x00fc
            goto L_0x00ff
        L_0x00fc:
            r7 = r11
            goto L_0x00e0
        L_0x00fe:
            r11 = r7
        L_0x00ff:
            if (r3 != 0) goto L_0x0105
            com.fasterxml.jackson.databind.h r3 = r18.w(r19, r20, r21)
        L_0x0105:
            if (r3 == 0) goto L_0x012a
            com.fasterxml.jackson.databind.cfg.g r1 = r8.f10250a
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x012a
            com.fasterxml.jackson.databind.cfg.g r1 = r8.f10250a
            java.lang.Iterable r1 = r1.d()
            java.util.Iterator r1 = r1.iterator()
        L_0x0119:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x012a
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.e r2 = (com.fasterxml.jackson.databind.ser.e) r2
            com.fasterxml.jackson.databind.h r3 = r2.c(r0, r9, r11, r3)
            goto L_0x0119
        L_0x012a:
            return r3
        L_0x012b:
            r11 = r7
            boolean r0 = r20.z()
            if (r0 == 0) goto L_0x0145
            r2 = r20
            com.fasterxml.jackson.databind.type.ArrayType r2 = (com.fasterxml.jackson.databind.type.ArrayType) r2
            r0 = r18
            r1 = r19
            r3 = r21
            r5 = r16
            r6 = r17
            com.fasterxml.jackson.databind.h r0 = r0.d(r1, r2, r3, r4, r5, r6)
            return r0
        L_0x0145:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.h(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.b, boolean):com.fasterxml.jackson.databind.h");
    }

    /* access modifiers changed from: protected */
    public h<?> i(SerializationConfig serializationConfig, JavaType javaType, b bVar) throws JsonMappingException {
        JsonFormat.Value g10 = bVar.g((JsonFormat.Value) null);
        if (g10 == null || g10.f() != JsonFormat.c.OBJECT) {
            h<?> u10 = EnumSerializer.u(javaType.p(), serializationConfig, bVar, g10);
            if (this.f10250a.b()) {
                for (e e10 : this.f10250a.d()) {
                    u10 = e10.e(serializationConfig, javaType, bVar, u10);
                }
            }
            return u10;
        }
        ((BasicBeanDescription) bVar).K("declaringClass");
        return null;
    }

    public h<?> j(JavaType javaType) {
        return new EnumSetSerializer(javaType);
    }

    public ContainerSerializer<?> k(JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        return new IndexedListSerializer(javaType, z10, typeSerializer, hVar);
    }

    /* access modifiers changed from: protected */
    public h<?> l(SerializationConfig serializationConfig, JavaType javaType, b bVar, boolean z10, JavaType javaType2) throws JsonMappingException {
        return new IterableSerializer(javaType2, z10, c(serializationConfig, javaType2));
    }

    /* access modifiers changed from: protected */
    public h<?> m(SerializationConfig serializationConfig, JavaType javaType, b bVar, boolean z10, JavaType javaType2) throws JsonMappingException {
        return new IteratorSerializer(javaType2, z10, c(serializationConfig, javaType2));
    }

    /* access modifiers changed from: protected */
    public h<?> n(SerializerProvider serializerProvider, JavaType javaType, b bVar, boolean z10, JavaType javaType2, JavaType javaType3) throws JsonMappingException {
        n.a aVar;
        Object obj = null;
        if (JsonFormat.Value.l(bVar.g((JsonFormat.Value) null), serializerProvider.J(Map.Entry.class)).f() == JsonFormat.c.OBJECT) {
            return null;
        }
        MapEntrySerializer mapEntrySerializer = new MapEntrySerializer(javaType3, javaType2, javaType3, z10, c(serializerProvider.d(), javaType3), (c) null);
        JavaType w10 = mapEntrySerializer.w();
        n.b _findInclusionWithContent = _findInclusionWithContent(serializerProvider, bVar, w10, Map.Entry.class);
        if (_findInclusionWithContent == null) {
            aVar = n.a.USE_DEFAULTS;
        } else {
            aVar = _findInclusionWithContent.f();
        }
        if (aVar == n.a.USE_DEFAULTS || aVar == n.a.ALWAYS) {
            return mapEntrySerializer;
        }
        int i10 = a.f10252b[aVar.ordinal()];
        boolean z11 = true;
        if (i10 == 1) {
            obj = d.a(w10);
            if (obj != null && obj.getClass().isArray()) {
                obj = ArrayBuilders.a(obj);
            }
        } else if (i10 != 2) {
            if (i10 == 3) {
                obj = MapSerializer.f10396q;
            } else if (i10 == 4 && (obj = serializerProvider.R((com.fasterxml.jackson.databind.introspect.j) null, _findInclusionWithContent.e())) != null) {
                z11 = serializerProvider.S(obj);
            }
        } else if (w10.b()) {
            obj = MapSerializer.f10396q;
        }
        return mapEntrySerializer.B(obj, z11);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0021 A[LOOP:0: B:6:0x0021->B:9:0x003c, LOOP_START, PHI: r1 
      PHI: (r1v3 com.fasterxml.jackson.databind.h<?>) = (r1v2 com.fasterxml.jackson.databind.h<?>), (r1v16 com.fasterxml.jackson.databind.h<?>) binds: [B:5:0x0014, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> o(com.fasterxml.jackson.databind.SerializerProvider r19, com.fasterxml.jackson.databind.type.MapType r20, com.fasterxml.jackson.databind.b r21, boolean r22, com.fasterxml.jackson.databind.h<java.lang.Object> r23, com.fasterxml.jackson.databind.jsontype.TypeSerializer r24, com.fasterxml.jackson.databind.h<java.lang.Object> r25) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r18 = this;
            r0 = r18
            r8 = r21
            r9 = 0
            com.fasterxml.jackson.annotation.JsonFormat$Value r1 = r8.g(r9)
            if (r1 == 0) goto L_0x0014
            com.fasterxml.jackson.annotation.JsonFormat$c r1 = r1.f()
            com.fasterxml.jackson.annotation.JsonFormat$c r2 = com.fasterxml.jackson.annotation.JsonFormat.c.OBJECT
            if (r1 != r2) goto L_0x0014
            return r9
        L_0x0014:
            com.fasterxml.jackson.databind.SerializationConfig r10 = r19.d()
            java.lang.Iterable r1 = r18.p()
            java.util.Iterator r11 = r1.iterator()
            r1 = r9
        L_0x0021:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L_0x003e
            java.lang.Object r1 = r11.next()
            com.fasterxml.jackson.databind.ser.l r1 = (com.fasterxml.jackson.databind.ser.l) r1
            r2 = r10
            r3 = r20
            r4 = r21
            r5 = r23
            r6 = r24
            r7 = r25
            com.fasterxml.jackson.databind.h r1 = r1.d(r2, r3, r4, r5, r6, r7)
            if (r1 == 0) goto L_0x0021
        L_0x003e:
            if (r1 != 0) goto L_0x0070
            com.fasterxml.jackson.databind.h r1 = r18.w(r19, r20, r21)
            if (r1 != 0) goto L_0x0070
            java.lang.Object r17 = r0.s(r10, r8)
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            com.fasterxml.jackson.databind.introspect.AnnotatedClass r2 = r21.u()
            com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value r1 = r10.M(r1, r2)
            if (r1 != 0) goto L_0x0057
            goto L_0x005b
        L_0x0057:
            java.util.Set r9 = r1.d()
        L_0x005b:
            r11 = r9
            r12 = r20
            r13 = r22
            r14 = r24
            r15 = r23
            r16 = r25
            com.fasterxml.jackson.databind.ser.std.MapSerializer r1 = com.fasterxml.jackson.databind.ser.std.MapSerializer.w(r11, r12, r13, r14, r15, r16, r17)
            r2 = r19
            com.fasterxml.jackson.databind.ser.std.MapSerializer r1 = r0._checkMapContentInclusion(r2, r8, r1)
        L_0x0070:
            com.fasterxml.jackson.databind.cfg.g r2 = r0.f10250a
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x0095
            com.fasterxml.jackson.databind.cfg.g r2 = r0.f10250a
            java.lang.Iterable r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
        L_0x0082:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0095
            java.lang.Object r3 = r2.next()
            com.fasterxml.jackson.databind.ser.e r3 = (com.fasterxml.jackson.databind.ser.e) r3
            r4 = r20
            com.fasterxml.jackson.databind.h r1 = r3.h(r10, r4, r8, r1)
            goto L_0x0082
        L_0x0095:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.o(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.type.MapType, com.fasterxml.jackson.databind.b, boolean, com.fasterxml.jackson.databind.h, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.h):com.fasterxml.jackson.databind.h");
    }

    /* access modifiers changed from: protected */
    public abstract Iterable<l> p();

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.util.h<Object, Object> q(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object N = serializerProvider.F().N(aVar);
        if (N == null) {
            return null;
        }
        return serializerProvider.c(aVar, N);
    }

    /* access modifiers changed from: protected */
    public h<?> r(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.a aVar, h<?> hVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.util.h<Object, Object> q10 = q(serializerProvider, aVar);
        if (q10 == null) {
            return hVar;
        }
        return new StdDelegatingSerializer(q10, q10.b(serializerProvider.e()), hVar);
    }

    /* access modifiers changed from: protected */
    public Object s(SerializationConfig serializationConfig, b bVar) {
        return serializationConfig.g().l(bVar.u());
    }

    /* access modifiers changed from: protected */
    public h<?> t(SerializerProvider serializerProvider, JavaType javaType, b bVar, boolean z10) throws JsonMappingException {
        return com.fasterxml.jackson.databind.ext.e.f9964d.b(serializerProvider.d(), javaType, bVar);
    }

    public h<?> u(SerializerProvider serializerProvider, ReferenceType referenceType, b bVar, boolean z10) throws JsonMappingException {
        JavaType k10 = referenceType.k();
        TypeSerializer typeSerializer = (TypeSerializer) k10.s();
        SerializationConfig H = serializerProvider.d();
        if (typeSerializer == null) {
            typeSerializer = c(H, k10);
        }
        TypeSerializer typeSerializer2 = typeSerializer;
        h hVar = (h) k10.t();
        for (l a10 : p()) {
            h<?> a11 = a10.a(H, referenceType, bVar, typeSerializer2, hVar);
            if (a11 != null) {
                return a11;
            }
        }
        if (referenceType.K(AtomicReference.class)) {
            return e(serializerProvider, referenceType, bVar, z10, typeSerializer2, hVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final h<?> v(SerializationConfig serializationConfig, JavaType javaType, b bVar, boolean z10) throws JsonMappingException {
        JavaType javaType2;
        JavaType javaType3;
        Class<?> p10 = javaType.p();
        if (Iterator.class.isAssignableFrom(p10)) {
            JavaType[] n10 = serializationConfig.y().n(javaType, Iterator.class);
            if (n10 == null || n10.length != 1) {
                javaType3 = TypeFactory.q();
            } else {
                javaType3 = n10[0];
            }
            return m(serializationConfig, javaType, bVar, z10, javaType3);
        } else if (Iterable.class.isAssignableFrom(p10)) {
            JavaType[] n11 = serializationConfig.y().n(javaType, Iterable.class);
            if (n11 == null || n11.length != 1) {
                javaType2 = TypeFactory.q();
            } else {
                javaType2 = n11[0];
            }
            return l(serializationConfig, javaType, bVar, z10, javaType2);
        } else if (CharSequence.class.isAssignableFrom(p10)) {
            return t.f10467c;
        } else {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public final h<?> w(SerializerProvider serializerProvider, JavaType javaType, b bVar) throws JsonMappingException {
        if (com.fasterxml.jackson.databind.g.class.isAssignableFrom(javaType.p())) {
            return m.f10466c;
        }
        com.fasterxml.jackson.databind.introspect.d j10 = bVar.j();
        if (j10 == null) {
            return null;
        }
        if (serializerProvider.l()) {
            ClassUtil.c(j10.m(), serializerProvider.T(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new JsonValueSerializer(j10, z(serializerProvider, j10));
    }

    /* access modifiers changed from: protected */
    public final h<?> x(JavaType javaType, SerializationConfig serializationConfig, b bVar, boolean z10) {
        Class cls;
        String name = javaType.p().getName();
        h<?> hVar = f10248b.get(name);
        if (hVar != null || (cls = f10249c.get(name)) == null) {
            return hVar;
        }
        return (h) ClassUtil.h(cls, false);
    }

    /* access modifiers changed from: protected */
    public final h<?> y(SerializerProvider serializerProvider, JavaType javaType, b bVar, boolean z10) throws JsonMappingException {
        Class<?> p10 = javaType.p();
        h<?> t10 = t(serializerProvider, javaType, bVar, z10);
        if (t10 != null) {
            return t10;
        }
        if (Calendar.class.isAssignableFrom(p10)) {
            return CalendarSerializer.f10382f;
        }
        if (Date.class.isAssignableFrom(p10)) {
            return DateSerializer.f10383f;
        }
        if (Map.Entry.class.isAssignableFrom(p10)) {
            JavaType i10 = javaType.i(Map.Entry.class);
            return n(serializerProvider, javaType, bVar, z10, i10.h(0), i10.h(1));
        } else if (ByteBuffer.class.isAssignableFrom(p10)) {
            return new com.fasterxml.jackson.databind.ser.std.c();
        } else {
            if (InetAddress.class.isAssignableFrom(p10)) {
                return new com.fasterxml.jackson.databind.ser.std.f();
            }
            if (InetSocketAddress.class.isAssignableFrom(p10)) {
                return new com.fasterxml.jackson.databind.ser.std.g();
            }
            if (TimeZone.class.isAssignableFrom(p10)) {
                return new s();
            }
            if (Charset.class.isAssignableFrom(p10)) {
                return t.f10467c;
            }
            if (Number.class.isAssignableFrom(p10)) {
                JsonFormat.Value g10 = bVar.g((JsonFormat.Value) null);
                if (g10 != null) {
                    int i11 = a.f10251a[g10.f().ordinal()];
                    if (i11 == 1) {
                        return t.f10467c;
                    }
                    if (i11 == 2 || i11 == 3) {
                        return null;
                    }
                }
                return j.f10456d;
            } else if (Enum.class.isAssignableFrom(p10)) {
                return i(serializerProvider.d(), javaType, bVar);
            } else {
                return null;
            }
        }
    }

    /* access modifiers changed from: protected */
    public h<Object> z(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object R = serializerProvider.F().R(aVar);
        if (R == null) {
            return null;
        }
        return r(serializerProvider, aVar, serializerProvider.c0(aVar, R));
    }
}
