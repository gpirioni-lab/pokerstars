package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.j;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@r6.a
public class UntypedObjectDeserializer extends StdDeserializer<Object> implements j, b {

    /* renamed from: k  reason: collision with root package name */
    protected static final Object[] f9918k = new Object[0];
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected f<Object> f9919d;

    /* renamed from: e  reason: collision with root package name */
    protected f<Object> f9920e;

    /* renamed from: f  reason: collision with root package name */
    protected f<Object> f9921f;

    /* renamed from: g  reason: collision with root package name */
    protected f<Object> f9922g;

    /* renamed from: h  reason: collision with root package name */
    protected JavaType f9923h;

    /* renamed from: i  reason: collision with root package name */
    protected JavaType f9924i;

    /* renamed from: j  reason: collision with root package name */
    protected final boolean f9925j;

    @r6.a
    public static class a extends StdDeserializer<Object> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f9926e = new a();
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        protected final boolean f9927d;

        public a() {
            this(false);
        }

        public static a D(boolean z10) {
            if (z10) {
                return new a(true);
            }
            return f9926e;
        }

        /* access modifiers changed from: protected */
        public Object E(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            Object d10 = d(jsonParser, deserializationContext);
            h t12 = jsonParser.t1();
            h hVar = h.END_ARRAY;
            int i10 = 2;
            if (t12 == hVar) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(d10);
                return arrayList;
            }
            Object d11 = d(jsonParser, deserializationContext);
            if (jsonParser.t1() == hVar) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(d10);
                arrayList2.add(d11);
                return arrayList2;
            }
            ObjectBuffer c02 = deserializationContext.c0();
            Object[] g10 = c02.g();
            g10[0] = d10;
            g10[1] = d11;
            int i11 = 2;
            while (true) {
                Object d12 = d(jsonParser, deserializationContext);
                i10++;
                if (i11 >= g10.length) {
                    g10 = c02.a(g10);
                    i11 = 0;
                }
                int i12 = i11 + 1;
                g10[i11] = d12;
                if (jsonParser.t1() == h.END_ARRAY) {
                    ArrayList arrayList3 = new ArrayList(i10);
                    c02.c(g10, i12, arrayList3);
                    return arrayList3;
                }
                i11 = i12;
            }
        }

        /* access modifiers changed from: protected */
        public Object[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            ObjectBuffer c02 = deserializationContext.c0();
            Object[] g10 = c02.g();
            int i10 = 0;
            while (true) {
                Object d10 = d(jsonParser, deserializationContext);
                if (i10 >= g10.length) {
                    g10 = c02.a(g10);
                    i10 = 0;
                }
                int i11 = i10 + 1;
                g10[i10] = d10;
                if (jsonParser.t1() == h.END_ARRAY) {
                    return c02.d(g10, i11);
                }
                i10 = i11;
            }
        }

        /* access modifiers changed from: protected */
        public Object G(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            String X0 = jsonParser.X0();
            jsonParser.t1();
            Object d10 = d(jsonParser, deserializationContext);
            String r12 = jsonParser.r1();
            if (r12 == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(2);
                linkedHashMap.put(X0, d10);
                return linkedHashMap;
            }
            jsonParser.t1();
            Object d11 = d(jsonParser, deserializationContext);
            String r13 = jsonParser.r1();
            if (r13 == null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
                linkedHashMap2.put(X0, d10);
                linkedHashMap2.put(r12, d11);
                return linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(X0, d10);
            linkedHashMap3.put(r12, d11);
            do {
                jsonParser.t1();
                linkedHashMap3.put(r13, d(jsonParser, deserializationContext));
                r13 = jsonParser.r1();
            } while (r13 != null);
            return linkedHashMap3;
        }

        public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            switch (jsonParser.X()) {
                case 1:
                    if (jsonParser.t1() == h.END_OBJECT) {
                        return new LinkedHashMap(2);
                    }
                    break;
                case 2:
                    return new LinkedHashMap(2);
                case 3:
                    if (jsonParser.t1() == h.END_ARRAY) {
                        if (deserializationContext.Z(d.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                            return UntypedObjectDeserializer.f9918k;
                        }
                        return new ArrayList(2);
                    } else if (deserializationContext.Z(d.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                        return F(jsonParser, deserializationContext);
                    } else {
                        return E(jsonParser, deserializationContext);
                    }
                case 5:
                    break;
                case 6:
                    return jsonParser.X0();
                case 7:
                    if (deserializationContext.X(StdDeserializer.f9878b)) {
                        return _coerceIntegral(jsonParser, deserializationContext);
                    }
                    return jsonParser.q0();
                case 8:
                    if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                        return jsonParser.Y();
                    }
                    return jsonParser.q0();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return jsonParser.b0();
                default:
                    return deserializationContext.P(Object.class, jsonParser);
            }
            return G(jsonParser, deserializationContext);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x001a, code lost:
            if (r0 != 5) goto L_0x006f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object e(com.fasterxml.jackson.core.JsonParser r5, com.fasterxml.jackson.databind.DeserializationContext r6, java.lang.Object r7) throws java.io.IOException {
            /*
                r4 = this;
                boolean r0 = r4.f9927d
                if (r0 == 0) goto L_0x0009
                java.lang.Object r5 = r4.d(r5, r6)
                return r5
            L_0x0009:
                int r0 = r5.X()
                r1 = 1
                if (r0 == r1) goto L_0x003d
                r1 = 2
                if (r0 == r1) goto L_0x003c
                r1 = 3
                if (r0 == r1) goto L_0x001d
                r1 = 4
                if (r0 == r1) goto L_0x003c
                r1 = 5
                if (r0 == r1) goto L_0x0046
                goto L_0x006f
            L_0x001d:
                com.fasterxml.jackson.core.h r0 = r5.t1()
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_ARRAY
                if (r0 != r1) goto L_0x0026
                return r7
            L_0x0026:
                boolean r0 = r7 instanceof java.util.Collection
                if (r0 == 0) goto L_0x006f
                r0 = r7
                java.util.Collection r0 = (java.util.Collection) r0
            L_0x002d:
                java.lang.Object r1 = r4.d(r5, r6)
                r0.add(r1)
                com.fasterxml.jackson.core.h r1 = r5.t1()
                com.fasterxml.jackson.core.h r2 = com.fasterxml.jackson.core.h.END_ARRAY
                if (r1 != r2) goto L_0x002d
            L_0x003c:
                return r7
            L_0x003d:
                com.fasterxml.jackson.core.h r0 = r5.t1()
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_OBJECT
                if (r0 != r1) goto L_0x0046
                return r7
            L_0x0046:
                boolean r0 = r7 instanceof java.util.Map
                if (r0 == 0) goto L_0x006f
                r0 = r7
                java.util.Map r0 = (java.util.Map) r0
                java.lang.String r1 = r5.V()
            L_0x0051:
                r5.t1()
                java.lang.Object r2 = r0.get(r1)
                if (r2 == 0) goto L_0x005f
                java.lang.Object r3 = r4.e(r5, r6, r2)
                goto L_0x0063
            L_0x005f:
                java.lang.Object r3 = r4.d(r5, r6)
            L_0x0063:
                if (r3 == r2) goto L_0x0068
                r0.put(r1, r3)
            L_0x0068:
                java.lang.String r1 = r5.r1()
                if (r1 != 0) goto L_0x0051
                return r7
            L_0x006f:
                java.lang.Object r5 = r4.d(r5, r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.a.e(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.lang.Object):java.lang.Object");
        }

        public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
            int X = jsonParser.X();
            if (!(X == 1 || X == 3)) {
                switch (X) {
                    case 5:
                        break;
                    case 6:
                        return jsonParser.X0();
                    case 7:
                        if (deserializationContext.Z(d.USE_BIG_INTEGER_FOR_INTS)) {
                            return jsonParser.p();
                        }
                        return jsonParser.q0();
                    case 8:
                        if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                            return jsonParser.Y();
                        }
                        return jsonParser.q0();
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    case 12:
                        return jsonParser.b0();
                    default:
                        return deserializationContext.P(Object.class, jsonParser);
                }
            }
            return cVar.c(jsonParser, deserializationContext);
        }

        public Boolean o(DeserializationConfig deserializationConfig) {
            if (this.f9927d) {
                return Boolean.FALSE;
            }
            return null;
        }

        protected a(boolean z10) {
            super((Class<?>) Object.class);
            this.f9927d = z10;
        }
    }

    @Deprecated
    public UntypedObjectDeserializer() {
        this((JavaType) null, (JavaType) null);
    }

    /* access modifiers changed from: protected */
    public Object D(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h t12 = jsonParser.t1();
        h hVar = h.END_ARRAY;
        int i10 = 2;
        if (t12 == hVar) {
            return new ArrayList(2);
        }
        Object d10 = d(jsonParser, deserializationContext);
        if (jsonParser.t1() == hVar) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(d10);
            return arrayList;
        }
        Object d11 = d(jsonParser, deserializationContext);
        if (jsonParser.t1() == hVar) {
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(d10);
            arrayList2.add(d11);
            return arrayList2;
        }
        ObjectBuffer c02 = deserializationContext.c0();
        Object[] g10 = c02.g();
        g10[0] = d10;
        g10[1] = d11;
        int i11 = 2;
        while (true) {
            Object d12 = d(jsonParser, deserializationContext);
            i10++;
            if (i11 >= g10.length) {
                g10 = c02.a(g10);
                i11 = 0;
            }
            int i12 = i11 + 1;
            g10[i11] = d12;
            if (jsonParser.t1() == h.END_ARRAY) {
                ArrayList arrayList3 = new ArrayList(i10);
                c02.c(g10, i12, arrayList3);
                return arrayList3;
            }
            i11 = i12;
        }
    }

    /* access modifiers changed from: protected */
    public Object E(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        while (jsonParser.t1() != h.END_ARRAY) {
            collection.add(d(jsonParser, deserializationContext));
        }
        return collection;
    }

    /* access modifiers changed from: protected */
    public Object[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.t1() == h.END_ARRAY) {
            return f9918k;
        }
        ObjectBuffer c02 = deserializationContext.c0();
        Object[] g10 = c02.g();
        int i10 = 0;
        while (true) {
            Object d10 = d(jsonParser, deserializationContext);
            if (i10 >= g10.length) {
                g10 = c02.a(g10);
                i10 = 0;
            }
            int i11 = i10 + 1;
            g10[i10] = d10;
            if (jsonParser.t1() == h.END_ARRAY) {
                return c02.d(g10, i11);
            }
            i10 = i11;
        }
    }

    /* access modifiers changed from: protected */
    public Object G(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        h W = jsonParser.W();
        if (W == h.START_OBJECT) {
            str = jsonParser.r1();
        } else if (W == h.FIELD_NAME) {
            str = jsonParser.V();
        } else if (W != h.END_OBJECT) {
            return deserializationContext.P(m(), jsonParser);
        } else {
            str = null;
        }
        if (str == null) {
            return new LinkedHashMap(2);
        }
        jsonParser.t1();
        Object d10 = d(jsonParser, deserializationContext);
        String r12 = jsonParser.r1();
        if (r12 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(2);
            linkedHashMap.put(str, d10);
            return linkedHashMap;
        }
        jsonParser.t1();
        Object d11 = d(jsonParser, deserializationContext);
        String r13 = jsonParser.r1();
        if (r13 == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            linkedHashMap2.put(str, d10);
            linkedHashMap2.put(r12, d11);
            return linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(str, d10);
        linkedHashMap3.put(r12, d11);
        do {
            jsonParser.t1();
            linkedHashMap3.put(r13, d(jsonParser, deserializationContext));
            r13 = jsonParser.r1();
        } while (r13 != null);
        return linkedHashMap3;
    }

    /* access modifiers changed from: protected */
    public Object H(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        Object obj;
        h W = jsonParser.W();
        if (W == h.START_OBJECT) {
            W = jsonParser.t1();
        }
        if (W == h.END_OBJECT) {
            return map;
        }
        String V = jsonParser.V();
        do {
            jsonParser.t1();
            Object obj2 = map.get(V);
            if (obj2 != null) {
                obj = e(jsonParser, deserializationContext, obj2);
            } else {
                obj = d(jsonParser, deserializationContext);
            }
            if (obj != obj2) {
                map.put(V, obj);
            }
            V = jsonParser.r1();
        } while (V != null);
        return map;
    }

    /* access modifiers changed from: protected */
    public f<Object> _clearIfStdImpl(f<Object> fVar) {
        if (ClassUtil.K(fVar)) {
            return null;
        }
        return fVar;
    }

    /* access modifiers changed from: protected */
    public f<Object> _findCustomDeser(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        return deserializationContext.v(javaType);
    }

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        boolean z10;
        if (cVar != null || !Boolean.FALSE.equals(deserializationContext.d().K(Object.class))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.f9921f == null && this.f9922g == null && this.f9919d == null && this.f9920e == null && getClass() == UntypedObjectDeserializer.class) {
            return a.D(z10);
        }
        if (z10 != this.f9925j) {
            return new UntypedObjectDeserializer(this, z10);
        }
        return this;
    }

    public void c(DeserializationContext deserializationContext) throws JsonMappingException {
        JavaType o10 = deserializationContext.o(Object.class);
        JavaType o11 = deserializationContext.o(String.class);
        TypeFactory e10 = deserializationContext.e();
        JavaType javaType = this.f9923h;
        if (javaType == null) {
            this.f9920e = _clearIfStdImpl(_findCustomDeser(deserializationContext, e10.c(List.class, o10)));
        } else {
            this.f9920e = _findCustomDeser(deserializationContext, javaType);
        }
        JavaType javaType2 = this.f9924i;
        if (javaType2 == null) {
            this.f9919d = _clearIfStdImpl(_findCustomDeser(deserializationContext, e10.g(Map.class, o11, o10)));
        } else {
            this.f9919d = _findCustomDeser(deserializationContext, javaType2);
        }
        this.f9921f = _clearIfStdImpl(_findCustomDeser(deserializationContext, o11));
        this.f9922g = _clearIfStdImpl(_findCustomDeser(deserializationContext, e10.j(Number.class)));
        JavaType q10 = TypeFactory.q();
        this.f9919d = deserializationContext.O(this.f9919d, (com.fasterxml.jackson.databind.c) null, q10);
        this.f9920e = deserializationContext.O(this.f9920e, (com.fasterxml.jackson.databind.c) null, q10);
        this.f9921f = deserializationContext.O(this.f9921f, (com.fasterxml.jackson.databind.c) null, q10);
        this.f9922g = deserializationContext.O(this.f9922g, (com.fasterxml.jackson.databind.c) null, q10);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        switch (jsonParser.X()) {
            case 1:
            case 2:
            case 5:
                f<Object> fVar = this.f9919d;
                if (fVar != null) {
                    return fVar.d(jsonParser, deserializationContext);
                }
                return G(jsonParser, deserializationContext);
            case 3:
                if (deserializationContext.Z(d.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return F(jsonParser, deserializationContext);
                }
                f<Object> fVar2 = this.f9920e;
                if (fVar2 != null) {
                    return fVar2.d(jsonParser, deserializationContext);
                }
                return D(jsonParser, deserializationContext);
            case 6:
                f<Object> fVar3 = this.f9921f;
                if (fVar3 != null) {
                    return fVar3.d(jsonParser, deserializationContext);
                }
                return jsonParser.X0();
            case 7:
                f<Object> fVar4 = this.f9922g;
                if (fVar4 != null) {
                    return fVar4.d(jsonParser, deserializationContext);
                }
                if (deserializationContext.X(StdDeserializer.f9878b)) {
                    return _coerceIntegral(jsonParser, deserializationContext);
                }
                return jsonParser.q0();
            case 8:
                f<Object> fVar5 = this.f9922g;
                if (fVar5 != null) {
                    return fVar5.d(jsonParser, deserializationContext);
                }
                if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    return jsonParser.Y();
                }
                return jsonParser.q0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return jsonParser.b0();
            default:
                return deserializationContext.P(Object.class, jsonParser);
        }
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (this.f9925j) {
            return d(jsonParser, deserializationContext);
        }
        switch (jsonParser.X()) {
            case 1:
            case 2:
            case 5:
                f<Object> fVar = this.f9919d;
                if (fVar != null) {
                    return fVar.e(jsonParser, deserializationContext, obj);
                }
                if (obj instanceof Map) {
                    return H(jsonParser, deserializationContext, (Map) obj);
                }
                return G(jsonParser, deserializationContext);
            case 3:
                f<Object> fVar2 = this.f9920e;
                if (fVar2 != null) {
                    return fVar2.e(jsonParser, deserializationContext, obj);
                }
                if (obj instanceof Collection) {
                    return E(jsonParser, deserializationContext, (Collection) obj);
                }
                if (deserializationContext.Z(d.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return F(jsonParser, deserializationContext);
                }
                return D(jsonParser, deserializationContext);
            case 6:
                f<Object> fVar3 = this.f9921f;
                if (fVar3 != null) {
                    return fVar3.e(jsonParser, deserializationContext, obj);
                }
                return jsonParser.X0();
            case 7:
                f<Object> fVar4 = this.f9922g;
                if (fVar4 != null) {
                    return fVar4.e(jsonParser, deserializationContext, obj);
                }
                if (deserializationContext.X(StdDeserializer.f9878b)) {
                    return _coerceIntegral(jsonParser, deserializationContext);
                }
                return jsonParser.q0();
            case 8:
                f<Object> fVar5 = this.f9922g;
                if (fVar5 != null) {
                    return fVar5.e(jsonParser, deserializationContext, obj);
                }
                if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    return jsonParser.Y();
                }
                return jsonParser.q0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return jsonParser.b0();
            default:
                return d(jsonParser, deserializationContext);
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        int X = jsonParser.X();
        if (!(X == 1 || X == 3)) {
            switch (X) {
                case 5:
                    break;
                case 6:
                    f<Object> fVar = this.f9921f;
                    if (fVar != null) {
                        return fVar.d(jsonParser, deserializationContext);
                    }
                    return jsonParser.X0();
                case 7:
                    f<Object> fVar2 = this.f9922g;
                    if (fVar2 != null) {
                        return fVar2.d(jsonParser, deserializationContext);
                    }
                    if (deserializationContext.X(StdDeserializer.f9878b)) {
                        return _coerceIntegral(jsonParser, deserializationContext);
                    }
                    return jsonParser.q0();
                case 8:
                    f<Object> fVar3 = this.f9922g;
                    if (fVar3 != null) {
                        return fVar3.d(jsonParser, deserializationContext);
                    }
                    if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                        return jsonParser.Y();
                    }
                    return jsonParser.q0();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return jsonParser.b0();
                default:
                    return deserializationContext.P(Object.class, jsonParser);
            }
        }
        return cVar.c(jsonParser, deserializationContext);
    }

    public boolean n() {
        return true;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return null;
    }

    public UntypedObjectDeserializer(JavaType javaType, JavaType javaType2) {
        super((Class<?>) Object.class);
        this.f9923h = javaType;
        this.f9924i = javaType2;
        this.f9925j = false;
    }

    protected UntypedObjectDeserializer(UntypedObjectDeserializer untypedObjectDeserializer, boolean z10) {
        super((Class<?>) Object.class);
        this.f9919d = untypedObjectDeserializer.f9919d;
        this.f9920e = untypedObjectDeserializer.f9920e;
        this.f9921f = untypedObjectDeserializer.f9921f;
        this.f9922g = untypedObjectDeserializer.f9922g;
        this.f9923h = untypedObjectDeserializer.f9923h;
        this.f9924i = untypedObjectDeserializer.f9924i;
        this.f9925j = z10;
    }
}
