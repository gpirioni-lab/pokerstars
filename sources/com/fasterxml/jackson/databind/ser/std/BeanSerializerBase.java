package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.e;
import com.fasterxml.jackson.databind.ser.impl.l;
import com.fasterxml.jackson.databind.ser.j;
import com.fasterxml.jackson.databind.util.m;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import q6.b;

public abstract class BeanSerializerBase extends StdSerializer<Object> implements f, j {

    /* renamed from: k  reason: collision with root package name */
    protected static final n f10371k = new n("#object-ref");

    /* renamed from: l  reason: collision with root package name */
    protected static final BeanPropertyWriter[] f10372l = new BeanPropertyWriter[0];

    /* renamed from: c  reason: collision with root package name */
    protected final JavaType f10373c;

    /* renamed from: d  reason: collision with root package name */
    protected final BeanPropertyWriter[] f10374d;

    /* renamed from: e  reason: collision with root package name */
    protected final BeanPropertyWriter[] f10375e;

    /* renamed from: f  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.ser.a f10376f;

    /* renamed from: g  reason: collision with root package name */
    protected final Object f10377g;

    /* renamed from: h  reason: collision with root package name */
    protected final d f10378h;

    /* renamed from: i  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.ser.impl.d f10379i;

    /* renamed from: j  reason: collision with root package name */
    protected final JsonFormat.c f10380j;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10381a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.fasterxml.jackson.annotation.JsonFormat$c[] r0 = com.fasterxml.jackson.annotation.JsonFormat.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10381a = r0
                com.fasterxml.jackson.annotation.JsonFormat$c r1 = com.fasterxml.jackson.annotation.JsonFormat.c.STRING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10381a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.JsonFormat$c r1 = com.fasterxml.jackson.annotation.JsonFormat.c.NUMBER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10381a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.JsonFormat$c r1 = com.fasterxml.jackson.annotation.JsonFormat.c.NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.a.<clinit>():void");
        }
    }

    protected BeanSerializerBase(JavaType javaType, com.fasterxml.jackson.databind.ser.d dVar, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(javaType);
        this.f10373c = javaType;
        this.f10374d = beanPropertyWriterArr;
        this.f10375e = beanPropertyWriterArr2;
        JsonFormat.c cVar = null;
        if (dVar == null) {
            this.f10378h = null;
            this.f10376f = null;
            this.f10377g = null;
            this.f10379i = null;
            this.f10380j = null;
            return;
        }
        this.f10378h = dVar.h();
        this.f10376f = dVar.c();
        this.f10377g = dVar.e();
        this.f10379i = dVar.f();
        JsonFormat.Value g10 = dVar.d().g((JsonFormat.Value) null);
        this.f10380j = g10 != null ? g10.f() : cVar;
    }

    private static final BeanPropertyWriter[] w(BeanPropertyWriter[] beanPropertyWriterArr, m mVar) {
        if (beanPropertyWriterArr == null || beanPropertyWriterArr.length == 0 || mVar == null || mVar == m.f10636a) {
            return beanPropertyWriterArr;
        }
        int length = beanPropertyWriterArr.length;
        BeanPropertyWriter[] beanPropertyWriterArr2 = new BeanPropertyWriter[length];
        for (int i10 = 0; i10 < length; i10++) {
            BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i10];
            if (beanPropertyWriter != null) {
                beanPropertyWriterArr2[i10] = beanPropertyWriter.q(mVar);
            }
        }
        return beanPropertyWriterArr2;
    }

    /* access modifiers changed from: protected */
    public abstract BeanSerializerBase A(Set<String> set);

    public abstract BeanSerializerBase B(com.fasterxml.jackson.databind.ser.impl.d dVar);

    /* access modifiers changed from: protected */
    @Deprecated
    public final String _customTypeId(Object obj) {
        Object n10 = this.f10378h.n(obj);
        if (n10 == null) {
            return "";
        }
        if (n10 instanceof String) {
            return (String) n10;
        }
        return n10.toString();
    }

    /* access modifiers changed from: protected */
    public void _serializeObjectId(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer, l lVar) throws IOException {
        com.fasterxml.jackson.databind.ser.impl.d dVar = this.f10379i;
        b _typeIdDef = _typeIdDef(typeSerializer, obj, h.START_OBJECT);
        typeSerializer.g(jsonGenerator, _typeIdDef);
        lVar.b(jsonGenerator, serializerProvider, dVar);
        if (this.f10377g != null) {
            y(obj, jsonGenerator, serializerProvider);
        } else {
            x(obj, jsonGenerator, serializerProvider);
        }
        typeSerializer.h(jsonGenerator, _typeIdDef);
    }

    /* access modifiers changed from: protected */
    public final void _serializeWithObjectId(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, boolean z10) throws IOException {
        com.fasterxml.jackson.databind.ser.impl.d dVar = this.f10379i;
        l v10 = serializerProvider.v(obj, dVar.f10329c);
        if (!v10.c(jsonGenerator, serializerProvider, dVar)) {
            Object a10 = v10.a(obj);
            if (dVar.f10331e) {
                dVar.f10330d.f(a10, jsonGenerator, serializerProvider);
                return;
            }
            if (z10) {
                jsonGenerator.z1(obj);
            }
            v10.b(jsonGenerator, serializerProvider, dVar);
            if (this.f10377g != null) {
                y(obj, jsonGenerator, serializerProvider);
            } else {
                x(obj, jsonGenerator, serializerProvider);
            }
            if (z10) {
                jsonGenerator.a1();
            }
        }
    }

    /* access modifiers changed from: protected */
    public final b _typeIdDef(TypeSerializer typeSerializer, Object obj, h hVar) {
        d dVar = this.f10378h;
        if (dVar == null) {
            return typeSerializer.d(obj, hVar);
        }
        Object n10 = dVar.n(obj);
        if (n10 == null) {
            n10 = "";
        }
        return typeSerializer.e(obj, hVar, n10);
    }

    public void a(SerializerProvider serializerProvider) throws JsonMappingException {
        int i10;
        BeanPropertyWriter beanPropertyWriter;
        TypeSerializer typeSerializer;
        com.fasterxml.jackson.databind.h<Object> u10;
        BeanPropertyWriter beanPropertyWriter2;
        BeanPropertyWriter[] beanPropertyWriterArr = this.f10375e;
        if (beanPropertyWriterArr == null) {
            i10 = 0;
        } else {
            i10 = beanPropertyWriterArr.length;
        }
        int length = this.f10374d.length;
        for (int i11 = 0; i11 < length; i11++) {
            BeanPropertyWriter beanPropertyWriter3 = this.f10374d[i11];
            if (!beanPropertyWriter3.x() && !beanPropertyWriter3.o() && (u10 = serializerProvider.u(beanPropertyWriter3)) != null) {
                beanPropertyWriter3.f(u10);
                if (i11 < i10 && (beanPropertyWriter2 = this.f10375e[i11]) != null) {
                    beanPropertyWriter2.f(u10);
                }
            }
            if (!beanPropertyWriter3.p()) {
                com.fasterxml.jackson.databind.h<Object> v10 = v(serializerProvider, beanPropertyWriter3);
                if (v10 == null) {
                    JavaType l10 = beanPropertyWriter3.l();
                    if (l10 == null) {
                        l10 = beanPropertyWriter3.getType();
                        if (!l10.E()) {
                            if (l10.C() || l10.g() > 0) {
                                beanPropertyWriter3.v(l10);
                            }
                        }
                    }
                    com.fasterxml.jackson.databind.h<Object> B = serializerProvider.B(l10, beanPropertyWriter3);
                    if (!l10.C() || (typeSerializer = (TypeSerializer) l10.k().s()) == null || !(B instanceof ContainerSerializer)) {
                        v10 = B;
                    } else {
                        v10 = ((ContainerSerializer) B).v(typeSerializer);
                    }
                }
                if (i11 >= i10 || (beanPropertyWriter = this.f10375e[i11]) == null) {
                    beanPropertyWriter3.h(v10);
                } else {
                    beanPropertyWriter.h(v10);
                }
            }
        }
        com.fasterxml.jackson.databind.ser.a aVar = this.f10376f;
        if (aVar != null) {
            aVar.d(serializerProvider);
        }
    }

    public com.fasterxml.jackson.databind.h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        d dVar;
        JsonFormat.c cVar2;
        Object obj;
        BeanSerializerBase beanSerializerBase;
        com.fasterxml.jackson.databind.ser.impl.d c10;
        Set<String> set;
        Object obj2;
        com.fasterxml.jackson.databind.ser.impl.d dVar2;
        BeanPropertyWriter beanPropertyWriter;
        o y10;
        SerializerProvider serializerProvider2 = serializerProvider;
        c cVar3 = cVar;
        AnnotationIntrospector F = serializerProvider.F();
        Set<String> set2 = null;
        if (cVar3 == null || F == null) {
            dVar = null;
        } else {
            dVar = cVar.a();
        }
        SerializationConfig H = serializerProvider.d();
        JsonFormat.Value n10 = n(serializerProvider2, cVar3, c());
        int i10 = 2;
        if (n10 == null || !n10.j()) {
            cVar2 = null;
        } else {
            cVar2 = n10.f();
            if (!(cVar2 == JsonFormat.c.ANY || cVar2 == this.f10380j)) {
                if (this.f10443a.isEnum()) {
                    int i11 = a.f10381a[cVar2.ordinal()];
                    if (i11 == 1 || i11 == 2 || i11 == 3) {
                        return serializerProvider2.P(EnumSerializer.u(this.f10373c.p(), serializerProvider.d(), H.z(this.f10373c), n10), cVar3);
                    }
                } else if (cVar2 == JsonFormat.c.NATURAL && ((!this.f10373c.H() || !Map.class.isAssignableFrom(this.f10443a)) && Map.Entry.class.isAssignableFrom(this.f10443a))) {
                    JavaType i12 = this.f10373c.i(Map.Entry.class);
                    return serializerProvider2.P(new MapEntrySerializer(this.f10373c, i12.h(0), i12.h(1), false, (TypeSerializer) null, cVar), cVar3);
                }
            }
        }
        com.fasterxml.jackson.databind.ser.impl.d dVar3 = this.f10379i;
        if (dVar != null) {
            JsonIgnoreProperties.Value G = F.G(dVar);
            if (G != null) {
                set = G.d();
            } else {
                set = null;
            }
            o x10 = F.x(dVar);
            if (x10 == null) {
                if (!(dVar3 == null || (y10 = F.y(dVar, (o) null)) == null)) {
                    dVar3 = this.f10379i.b(y10.b());
                }
                obj = null;
            } else {
                o y11 = F.y(dVar, x10);
                Class<? extends d0<?>> c11 = y11.c();
                JavaType javaType = serializerProvider.e().n(serializerProvider2.b(c11), d0.class)[0];
                if (c11 == g0.class) {
                    String c12 = y11.d().c();
                    int length = this.f10374d.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 == length) {
                            JavaType javaType2 = this.f10373c;
                            Object[] objArr = new Object[i10];
                            objArr[0] = c().getName();
                            objArr[1] = c12;
                            serializerProvider2.i(javaType2, String.format("Invalid Object Id definition for %s: cannot find property with name '%s'", objArr));
                        }
                        beanPropertyWriter = this.f10374d[i13];
                        if (c12.equals(beanPropertyWriter.getName())) {
                            break;
                        }
                        i13++;
                        i10 = 2;
                    }
                    if (i13 > 0) {
                        BeanPropertyWriter[] beanPropertyWriterArr = this.f10374d;
                        System.arraycopy(beanPropertyWriterArr, 0, beanPropertyWriterArr, 1, i13);
                        this.f10374d[0] = beanPropertyWriter;
                        BeanPropertyWriter[] beanPropertyWriterArr2 = this.f10375e;
                        if (beanPropertyWriterArr2 != null) {
                            BeanPropertyWriter beanPropertyWriter2 = beanPropertyWriterArr2[i13];
                            System.arraycopy(beanPropertyWriterArr2, 0, beanPropertyWriterArr2, 1, i13);
                            this.f10375e[0] = beanPropertyWriter2;
                        }
                    }
                    obj = null;
                    dVar2 = com.fasterxml.jackson.databind.ser.impl.d.a(beanPropertyWriter.getType(), (n) null, new e(y11, beanPropertyWriter), y11.b());
                } else {
                    obj = null;
                    dVar2 = com.fasterxml.jackson.databind.ser.impl.d.a(javaType, y11.d(), serializerProvider2.g(dVar, y11), y11.b());
                }
                dVar3 = dVar2;
            }
            Object l10 = F.l(dVar);
            if (l10 != null && ((obj2 = this.f10377g) == null || !l10.equals(obj2))) {
                obj = l10;
            }
            set2 = set;
        } else {
            obj = null;
        }
        if (dVar3 == null || (c10 = dVar3.c(serializerProvider2.B(dVar3.f10327a, cVar3))) == this.f10379i) {
            beanSerializerBase = this;
        } else {
            beanSerializerBase = B(c10);
        }
        if (set2 != null && !set2.isEmpty()) {
            beanSerializerBase = beanSerializerBase.A(set2);
        }
        if (obj != null) {
            beanSerializerBase = beanSerializerBase.z(obj);
        }
        if (cVar2 == null) {
            cVar2 = this.f10380j;
        }
        if (cVar2 == JsonFormat.c.ARRAY) {
            return beanSerializerBase.u();
        }
        return beanSerializerBase;
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (this.f10379i != null) {
            jsonGenerator.V(obj);
            _serializeWithObjectId(obj, jsonGenerator, serializerProvider, typeSerializer);
            return;
        }
        jsonGenerator.V(obj);
        b _typeIdDef = _typeIdDef(typeSerializer, obj, h.START_OBJECT);
        typeSerializer.g(jsonGenerator, _typeIdDef);
        if (this.f10377g != null) {
            y(obj, jsonGenerator, serializerProvider);
        } else {
            x(obj, jsonGenerator, serializerProvider);
        }
        typeSerializer.h(jsonGenerator, _typeIdDef);
    }

    public boolean i() {
        return this.f10379i != null;
    }

    /* access modifiers changed from: protected */
    public abstract BeanSerializerBase u();

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.h<Object> v(SerializerProvider serializerProvider, BeanPropertyWriter beanPropertyWriter) throws JsonMappingException {
        d a10;
        Object N;
        AnnotationIntrospector F = serializerProvider.F();
        com.fasterxml.jackson.databind.h<Object> hVar = null;
        if (F == null || (a10 = beanPropertyWriter.a()) == null || (N = F.N(a10)) == null) {
            return null;
        }
        com.fasterxml.jackson.databind.util.h<Object, Object> c10 = serializerProvider.c(beanPropertyWriter.a(), N);
        JavaType b10 = c10.b(serializerProvider.e());
        if (!b10.G()) {
            hVar = serializerProvider.B(b10, beanPropertyWriter);
        }
        return new StdDelegatingSerializer(c10, b10, hVar);
    }

    /* access modifiers changed from: protected */
    public void x(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr;
        String str = "[anySetter]";
        if (this.f10375e == null || serializerProvider.E() == null) {
            beanPropertyWriterArr = this.f10374d;
        } else {
            beanPropertyWriterArr = this.f10375e;
        }
        try {
            for (BeanPropertyWriter beanPropertyWriter : beanPropertyWriterArr) {
                if (beanPropertyWriter != null) {
                    beanPropertyWriter.s(obj, jsonGenerator, serializerProvider);
                }
            }
            com.fasterxml.jackson.databind.ser.a aVar = this.f10376f;
            if (aVar != null) {
                aVar.c(obj, jsonGenerator, serializerProvider);
            }
        } catch (Exception e10) {
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            t(serializerProvider, e10, obj, str);
        } catch (StackOverflowError e11) {
            JsonMappingException jsonMappingException = new JsonMappingException((Closeable) jsonGenerator, "Infinite recursion (StackOverflowError)", (Throwable) e11);
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            jsonMappingException.l(new JsonMappingException.a(obj, str));
            throw jsonMappingException;
        }
    }

    /* access modifiers changed from: protected */
    public void y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, com.fasterxml.jackson.core.d {
        BeanPropertyWriter[] beanPropertyWriterArr;
        String str = "[anySetter]";
        if (this.f10375e == null || serializerProvider.E() == null) {
            beanPropertyWriterArr = this.f10374d;
        } else {
            beanPropertyWriterArr = this.f10375e;
        }
        com.fasterxml.jackson.databind.ser.h o10 = o(serializerProvider, this.f10377g, obj);
        if (o10 == null) {
            x(obj, jsonGenerator, serializerProvider);
            return;
        }
        try {
            for (BeanPropertyWriter beanPropertyWriter : beanPropertyWriterArr) {
                if (beanPropertyWriter != null) {
                    o10.b(obj, jsonGenerator, serializerProvider, beanPropertyWriter);
                }
            }
            com.fasterxml.jackson.databind.ser.a aVar = this.f10376f;
            if (aVar != null) {
                aVar.b(obj, jsonGenerator, serializerProvider, o10);
            }
        } catch (Exception e10) {
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            t(serializerProvider, e10, obj, str);
        } catch (StackOverflowError e11) {
            JsonMappingException jsonMappingException = new JsonMappingException((Closeable) jsonGenerator, "Infinite recursion (StackOverflowError)", (Throwable) e11);
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            jsonMappingException.l(new JsonMappingException.a(obj, str));
            throw jsonMappingException;
        }
    }

    public abstract BeanSerializerBase z(Object obj);

    /* access modifiers changed from: protected */
    public final void _serializeWithObjectId(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        com.fasterxml.jackson.databind.ser.impl.d dVar = this.f10379i;
        l v10 = serializerProvider.v(obj, dVar.f10329c);
        if (!v10.c(jsonGenerator, serializerProvider, dVar)) {
            Object a10 = v10.a(obj);
            if (dVar.f10331e) {
                dVar.f10330d.f(a10, jsonGenerator, serializerProvider);
            } else {
                _serializeObjectId(obj, jsonGenerator, serializerProvider, typeSerializer, v10);
            }
        }
    }

    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(beanSerializerBase.f10443a);
        this.f10373c = beanSerializerBase.f10373c;
        this.f10374d = beanPropertyWriterArr;
        this.f10375e = beanPropertyWriterArr2;
        this.f10378h = beanSerializerBase.f10378h;
        this.f10376f = beanSerializerBase.f10376f;
        this.f10379i = beanSerializerBase.f10379i;
        this.f10377g = beanSerializerBase.f10377g;
        this.f10380j = beanSerializerBase.f10380j;
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, com.fasterxml.jackson.databind.ser.impl.d dVar) {
        this(beanSerializerBase, dVar, beanSerializerBase.f10377g);
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, com.fasterxml.jackson.databind.ser.impl.d dVar, Object obj) {
        super(beanSerializerBase.f10443a);
        this.f10373c = beanSerializerBase.f10373c;
        this.f10374d = beanSerializerBase.f10374d;
        this.f10375e = beanSerializerBase.f10375e;
        this.f10378h = beanSerializerBase.f10378h;
        this.f10376f = beanSerializerBase.f10376f;
        this.f10379i = dVar;
        this.f10377g = obj;
        this.f10380j = beanSerializerBase.f10380j;
    }

    /* JADX WARNING: type inference failed for: r11v11, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected BeanSerializerBase(com.fasterxml.jackson.databind.ser.std.BeanSerializerBase r10, java.util.Set<java.lang.String> r11) {
        /*
            r9 = this;
            java.lang.Class<T> r0 = r10.f10443a
            r9.<init>(r0)
            com.fasterxml.jackson.databind.JavaType r0 = r10.f10373c
            r9.f10373c = r0
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r0 = r10.f10374d
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r1 = r10.f10375e
            int r2 = r0.length
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r4 = 0
            if (r1 != 0) goto L_0x0018
            r5 = r4
            goto L_0x001d
        L_0x0018:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
        L_0x001d:
            r6 = 0
        L_0x001e:
            if (r6 >= r2) goto L_0x003c
            r7 = r0[r6]
            if (r11 == 0) goto L_0x002f
            java.lang.String r8 = r7.getName()
            boolean r8 = r11.contains(r8)
            if (r8 == 0) goto L_0x002f
            goto L_0x0039
        L_0x002f:
            r3.add(r7)
            if (r1 == 0) goto L_0x0039
            r7 = r1[r6]
            r5.add(r7)
        L_0x0039:
            int r6 = r6 + 1
            goto L_0x001e
        L_0x003c:
            int r11 = r3.size()
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r11 = new com.fasterxml.jackson.databind.ser.BeanPropertyWriter[r11]
            java.lang.Object[] r11 = r3.toArray(r11)
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r11 = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter[]) r11
            r9.f10374d = r11
            if (r5 != 0) goto L_0x004d
            goto L_0x005a
        L_0x004d:
            int r11 = r5.size()
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r11 = new com.fasterxml.jackson.databind.ser.BeanPropertyWriter[r11]
            java.lang.Object[] r11 = r5.toArray(r11)
            r4 = r11
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter[] r4 = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter[]) r4
        L_0x005a:
            r9.f10375e = r4
            com.fasterxml.jackson.databind.introspect.d r11 = r10.f10378h
            r9.f10378h = r11
            com.fasterxml.jackson.databind.ser.a r11 = r10.f10376f
            r9.f10376f = r11
            com.fasterxml.jackson.databind.ser.impl.d r11 = r10.f10379i
            r9.f10379i = r11
            java.lang.Object r11 = r10.f10377g
            r9.f10377g = r11
            com.fasterxml.jackson.annotation.JsonFormat$c r10 = r10.f10380j
            r9.f10380j = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.<init>(com.fasterxml.jackson.databind.ser.std.BeanSerializerBase, java.util.Set):void");
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, m mVar) {
        this(beanSerializerBase, w(beanSerializerBase.f10374d, mVar), w(beanSerializerBase.f10375e, mVar));
    }
}
