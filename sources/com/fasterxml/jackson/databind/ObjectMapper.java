package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.a;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.n;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.deser.BeanDeserializerFactory;
import com.fasterxml.jackson.databind.deser.d;
import com.fasterxml.jackson.databind.introspect.BasicClassIntrospector;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.introspect.p;
import com.fasterxml.jackson.databind.jsontype.b;
import com.fasterxml.jackson.databind.jsontype.e;
import com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver;
import com.fasterxml.jackson.databind.ser.BeanSerializerFactory;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.k;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.o;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import s6.f;

public class ObjectMapper extends i implements Serializable {

    /* renamed from: l  reason: collision with root package name */
    private static final JavaType f9427l = SimpleType.W(JsonNode.class);

    /* renamed from: m  reason: collision with root package name */
    protected static final AnnotationIntrospector f9428m;

    /* renamed from: n  reason: collision with root package name */
    protected static final BaseSettings f9429n;
    private static final long serialVersionUID = 2;

    /* renamed from: a  reason: collision with root package name */
    protected final JsonFactory f9430a;

    /* renamed from: b  reason: collision with root package name */
    protected TypeFactory f9431b;

    /* renamed from: c  reason: collision with root package name */
    protected b f9432c;

    /* renamed from: d  reason: collision with root package name */
    protected final ConfigOverrides f9433d;

    /* renamed from: e  reason: collision with root package name */
    protected p f9434e;

    /* renamed from: f  reason: collision with root package name */
    protected SerializationConfig f9435f;

    /* renamed from: g  reason: collision with root package name */
    protected DefaultSerializerProvider f9436g;

    /* renamed from: h  reason: collision with root package name */
    protected k f9437h;

    /* renamed from: i  reason: collision with root package name */
    protected DeserializationConfig f9438i;

    /* renamed from: j  reason: collision with root package name */
    protected d f9439j;

    /* renamed from: k  reason: collision with root package name */
    protected final ConcurrentHashMap<JavaType, f<Object>> f9440k;

    static {
        JacksonAnnotationIntrospector jacksonAnnotationIntrospector = new JacksonAnnotationIntrospector();
        f9428m = jacksonAnnotationIntrospector;
        f9429n = new BaseSettings((com.fasterxml.jackson.databind.introspect.k) null, jacksonAnnotationIntrospector, (o) null, TypeFactory.l(), (e<?>) null, StdDateFormat.f10578n, (com.fasterxml.jackson.databind.cfg.d) null, Locale.getDefault(), (TimeZone) null, a.a());
    }

    public ObjectMapper() {
        this((JsonFactory) null, (DefaultSerializerProvider) null, (d) null);
    }

    private final void _configAndWriteCloseable(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            _serializerProvider(serializationConfig).g0(jsonGenerator, obj);
            try {
                closeable.close();
                jsonGenerator.close();
            } catch (Exception e10) {
                e = e10;
                closeable = null;
                ClassUtil.f(jsonGenerator, closeable, e);
            }
        } catch (Exception e11) {
            e = e11;
            ClassUtil.f(jsonGenerator, closeable, e);
        }
    }

    private final void _writeCloseableValue(JsonGenerator jsonGenerator, Object obj, SerializationConfig serializationConfig) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            _serializerProvider(serializationConfig).g0(jsonGenerator, obj);
            if (serializationConfig.Y(q.FLUSH_AFTER_WRITE_VALUE)) {
                jsonGenerator.flush();
            }
            closeable.close();
        } catch (Exception e10) {
            ClassUtil.f((JsonGenerator) null, closeable, e10);
        }
    }

    /* access modifiers changed from: protected */
    public void _checkInvalidCopy(Class<?> cls) {
        if (getClass() != cls) {
            throw new IllegalStateException("Failed copy(): " + getClass().getName() + " (version: " + i() + ") does not override copy(); it has to");
        }
    }

    /* access modifiers changed from: protected */
    public final void _configAndWriteValue(JsonGenerator jsonGenerator, Object obj) throws IOException {
        SerializationConfig f10 = f();
        f10.W(jsonGenerator);
        if (!f10.Y(q.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            try {
                _serializerProvider(f10).g0(jsonGenerator, obj);
                jsonGenerator.close();
            } catch (Exception e10) {
                ClassUtil.g(jsonGenerator, e10);
            }
        } else {
            _configAndWriteCloseable(jsonGenerator, obj, f10);
        }
    }

    /* access modifiers changed from: protected */
    public Object _convert(Object obj, JavaType javaType) throws IllegalArgumentException {
        Object obj2;
        Class<?> p10;
        if (obj != null && (p10 = javaType.p()) != Object.class && !javaType.v() && p10.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        TokenBuffer tokenBuffer = new TokenBuffer((i) this, false);
        if (g(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
            tokenBuffer = tokenBuffer.R1(true);
        }
        try {
            _serializerProvider(f().Z(q.WRAP_ROOT_VALUE)).g0(tokenBuffer, obj);
            JsonParser J1 = tokenBuffer.J1();
            DeserializationConfig e10 = e();
            h _initForReading = _initForReading(J1, javaType);
            if (_initForReading == h.VALUE_NULL) {
                d c10 = c(J1, e10);
                obj2 = _findRootDeserializer(c10, javaType).b(c10);
            } else {
                if (_initForReading != h.END_ARRAY) {
                    if (_initForReading != h.END_OBJECT) {
                        d c11 = c(J1, e10);
                        obj2 = _findRootDeserializer(c11, javaType).d(J1, c11);
                    }
                }
                obj2 = null;
            }
            J1.close();
            return obj2;
        } catch (IOException e11) {
            throw new IllegalArgumentException(e11.getMessage(), e11);
        }
    }

    /* access modifiers changed from: protected */
    public f<Object> _findRootDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        f<Object> fVar = this.f9440k.get(javaType);
        if (fVar != null) {
            return fVar;
        }
        f<Object> x10 = deserializationContext.x(javaType);
        if (x10 == null) {
            return (f) deserializationContext.i(javaType, "Cannot find a deserializer for type " + javaType);
        }
        this.f9440k.put(javaType, x10);
        return x10;
    }

    /* access modifiers changed from: protected */
    public h _initForReading(JsonParser jsonParser, JavaType javaType) throws IOException {
        this.f9438i.Y(jsonParser);
        h W = jsonParser.W();
        if (W != null || (W = jsonParser.t1()) != null) {
            return W;
        }
        throw f.q(jsonParser, javaType, "No content to map due to end-of-input");
    }

    /* access modifiers changed from: protected */
    public ObjectReader _newReader(DeserializationConfig deserializationConfig) {
        return new ObjectReader(this, deserializationConfig);
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _newWriter(SerializationConfig serializationConfig) {
        return new ObjectWriter(this, serializationConfig);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
        if (r10 != null) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r10.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0059, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005a, code lost:
        r11.addSuppressed(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object _readMapAndClose(com.fasterxml.jackson.core.JsonParser r10, com.fasterxml.jackson.databind.JavaType r11) throws java.io.IOException {
        /*
            r9 = this;
            com.fasterxml.jackson.core.h r0 = r9._initForReading(r10, r11)     // Catch:{ all -> 0x0050 }
            com.fasterxml.jackson.databind.DeserializationConfig r7 = r9.e()     // Catch:{ all -> 0x0050 }
            com.fasterxml.jackson.databind.deser.d r8 = r9.c(r10, r7)     // Catch:{ all -> 0x0050 }
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ all -> 0x0050 }
            if (r0 != r1) goto L_0x0019
            com.fasterxml.jackson.databind.f r0 = r9._findRootDeserializer(r8, r11)     // Catch:{ all -> 0x0050 }
            java.lang.Object r0 = r0.b(r8)     // Catch:{ all -> 0x0050 }
            goto L_0x003f
        L_0x0019:
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_ARRAY     // Catch:{ all -> 0x0050 }
            if (r0 == r1) goto L_0x003e
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_OBJECT     // Catch:{ all -> 0x0050 }
            if (r0 != r1) goto L_0x0022
            goto L_0x003e
        L_0x0022:
            com.fasterxml.jackson.databind.f r6 = r9._findRootDeserializer(r8, r11)     // Catch:{ all -> 0x0050 }
            boolean r0 = r7.d0()     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x0036
            r1 = r9
            r2 = r10
            r3 = r8
            r4 = r7
            r5 = r11
            java.lang.Object r0 = r1._unwrapAndDeserialize(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0050 }
            goto L_0x003a
        L_0x0036:
            java.lang.Object r0 = r6.d(r10, r8)     // Catch:{ all -> 0x0050 }
        L_0x003a:
            r8.m()     // Catch:{ all -> 0x0050 }
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            com.fasterxml.jackson.databind.d r1 = com.fasterxml.jackson.databind.d.FAIL_ON_TRAILING_TOKENS     // Catch:{ all -> 0x0050 }
            boolean r1 = r7.c0(r1)     // Catch:{ all -> 0x0050 }
            if (r1 == 0) goto L_0x004a
            r9._verifyNoTrailingTokens(r10, r8, r11)     // Catch:{ all -> 0x0050 }
        L_0x004a:
            if (r10 == 0) goto L_0x004f
            r10.close()
        L_0x004f:
            return r0
        L_0x0050:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r0 = move-exception
            if (r10 == 0) goto L_0x005d
            r10.close()     // Catch:{ all -> 0x0059 }
            goto L_0x005d
        L_0x0059:
            r10 = move-exception
            r11.addSuppressed(r10)
        L_0x005d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ObjectMapper._readMapAndClose(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.JavaType):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0056, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0057, code lost:
        if (r7 != null) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        r0.addSuppressed(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0061, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.JsonNode _readTreeAndClose(com.fasterxml.jackson.core.JsonParser r7) throws java.io.IOException {
        /*
            r6 = this;
            com.fasterxml.jackson.databind.JavaType r4 = f9427l     // Catch:{ all -> 0x0054 }
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r6.e()     // Catch:{ all -> 0x0054 }
            r3.Y(r7)     // Catch:{ all -> 0x0054 }
            com.fasterxml.jackson.core.h r0 = r7.W()     // Catch:{ all -> 0x0054 }
            if (r0 != 0) goto L_0x001a
            com.fasterxml.jackson.core.h r0 = r7.t1()     // Catch:{ all -> 0x0054 }
            if (r0 != 0) goto L_0x001a
            r0 = 0
            r7.close()
            return r0
        L_0x001a:
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ all -> 0x0054 }
            if (r0 != r1) goto L_0x002a
            com.fasterxml.jackson.databind.node.JsonNodeFactory r0 = r3.W()     // Catch:{ all -> 0x0054 }
            com.fasterxml.jackson.databind.node.m r0 = r0.d()     // Catch:{ all -> 0x0054 }
            r7.close()
            return r0
        L_0x002a:
            com.fasterxml.jackson.databind.deser.d r2 = r6.c(r7, r3)     // Catch:{ all -> 0x0054 }
            com.fasterxml.jackson.databind.f r5 = r6._findRootDeserializer(r2, r4)     // Catch:{ all -> 0x0054 }
            boolean r0 = r3.d0()     // Catch:{ all -> 0x0054 }
            if (r0 == 0) goto L_0x003f
            r0 = r6
            r1 = r7
            java.lang.Object r0 = r0._unwrapAndDeserialize(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0054 }
            goto L_0x004e
        L_0x003f:
            java.lang.Object r0 = r5.d(r7, r2)     // Catch:{ all -> 0x0054 }
            com.fasterxml.jackson.databind.d r1 = com.fasterxml.jackson.databind.d.FAIL_ON_TRAILING_TOKENS     // Catch:{ all -> 0x0054 }
            boolean r1 = r3.c0(r1)     // Catch:{ all -> 0x0054 }
            if (r1 == 0) goto L_0x004e
            r6._verifyNoTrailingTokens(r7, r2, r4)     // Catch:{ all -> 0x0054 }
        L_0x004e:
            com.fasterxml.jackson.databind.JsonNode r0 = (com.fasterxml.jackson.databind.JsonNode) r0     // Catch:{ all -> 0x0054 }
            r7.close()
            return r0
        L_0x0054:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0056 }
        L_0x0056:
            r1 = move-exception
            if (r7 == 0) goto L_0x0061
            r7.close()     // Catch:{ all -> 0x005d }
            goto L_0x0061
        L_0x005d:
            r7 = move-exception
            r0.addSuppressed(r7)
        L_0x0061:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ObjectMapper._readTreeAndClose(com.fasterxml.jackson.core.JsonParser):com.fasterxml.jackson.databind.JsonNode");
    }

    /* access modifiers changed from: protected */
    public Object _readValue(DeserializationConfig deserializationConfig, JsonParser jsonParser, JavaType javaType) throws IOException {
        Object obj;
        h _initForReading = _initForReading(jsonParser, javaType);
        d c10 = c(jsonParser, deserializationConfig);
        if (_initForReading == h.VALUE_NULL) {
            obj = _findRootDeserializer(c10, javaType).b(c10);
        } else if (_initForReading == h.END_ARRAY || _initForReading == h.END_OBJECT) {
            obj = null;
        } else {
            f<Object> _findRootDeserializer = _findRootDeserializer(c10, javaType);
            if (deserializationConfig.d0()) {
                obj = _unwrapAndDeserialize(jsonParser, c10, deserializationConfig, javaType, _findRootDeserializer);
            } else {
                obj = _findRootDeserializer.d(jsonParser, c10);
            }
        }
        jsonParser.d();
        if (deserializationConfig.c0(d.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, c10, javaType);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public DefaultSerializerProvider _serializerProvider(SerializationConfig serializationConfig) {
        return this.f9436g.e0(serializationConfig, this.f9437h);
    }

    /* access modifiers changed from: protected */
    public Object _unwrapAndDeserialize(JsonParser jsonParser, DeserializationContext deserializationContext, DeserializationConfig deserializationConfig, JavaType javaType, f<Object> fVar) throws IOException {
        String c10 = deserializationConfig.G(javaType).c();
        h W = jsonParser.W();
        h hVar = h.START_OBJECT;
        if (W != hVar) {
            deserializationContext.o0(javaType, hVar, "Current token not START_OBJECT (needed to unwrap root name '%s'), but %s", c10, jsonParser.W());
        }
        h t12 = jsonParser.t1();
        h hVar2 = h.FIELD_NAME;
        if (t12 != hVar2) {
            deserializationContext.o0(javaType, hVar2, "Current token not FIELD_NAME (to contain expected root name '%s'), but %s", c10, jsonParser.W());
        }
        String V = jsonParser.V();
        if (!c10.equals(V)) {
            deserializationContext.j0(javaType, "Root name '%s' does not match expected ('%s') for type %s", V, c10, javaType);
        }
        jsonParser.t1();
        Object d10 = fVar.d(jsonParser, deserializationContext);
        h t13 = jsonParser.t1();
        h hVar3 = h.END_OBJECT;
        if (t13 != hVar3) {
            deserializationContext.o0(javaType, hVar3, "Current token not END_OBJECT (to match wrapper object with root name '%s'), but %s", c10, jsonParser.W());
        }
        if (deserializationConfig.c0(d.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, deserializationContext, javaType);
        }
        return d10;
    }

    /* access modifiers changed from: protected */
    public final void _verifyNoTrailingTokens(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws IOException {
        h t12 = jsonParser.t1();
        if (t12 != null) {
            deserializationContext.m0(ClassUtil.W(javaType), jsonParser, t12);
        }
    }

    /* access modifiers changed from: protected */
    public void _verifySchemaType(com.fasterxml.jackson.core.b bVar) {
        if (bVar != null && !this.f9430a.b(bVar)) {
            throw new IllegalArgumentException("Cannot use FormatSchema of type " + bVar.getClass().getName() + " for format " + this.f9430a.h());
        }
    }

    public void a(JsonGenerator jsonGenerator, Object obj) throws IOException, com.fasterxml.jackson.core.d, JsonMappingException {
        SerializationConfig f10 = f();
        if (f10.Y(q.INDENT_OUTPUT) && jsonGenerator.D() == null) {
            jsonGenerator.Y(f10.U());
        }
        if (!f10.Y(q.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            _serializerProvider(f10).g0(jsonGenerator, obj);
            if (f10.Y(q.FLUSH_AFTER_WRITE_VALUE)) {
                jsonGenerator.flush();
                return;
            }
            return;
        }
        _writeCloseableValue(jsonGenerator, obj, f10);
    }

    public ObjectMapper b(j jVar, boolean z10) {
        MapperConfigBase mapperConfigBase;
        MapperConfigBase mapperConfigBase2;
        if (z10) {
            mapperConfigBase = this.f9435f.S(jVar);
        } else {
            mapperConfigBase = this.f9435f.T(jVar);
        }
        this.f9435f = (SerializationConfig) mapperConfigBase;
        if (z10) {
            mapperConfigBase2 = this.f9438i.S(jVar);
        } else {
            mapperConfigBase2 = this.f9438i.T(jVar);
        }
        this.f9438i = (DeserializationConfig) mapperConfigBase2;
        return this;
    }

    /* access modifiers changed from: protected */
    public d c(JsonParser jsonParser, DeserializationConfig deserializationConfig) {
        return this.f9439j.y0(deserializationConfig, jsonParser, (e) null);
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.introspect.k d() {
        return new BasicClassIntrospector();
    }

    public DeserializationConfig e() {
        return this.f9438i;
    }

    public SerializationConfig f() {
        return this.f9435f;
    }

    public boolean g(d dVar) {
        return this.f9438i.c0(dVar);
    }

    public JsonNode h(String str) throws IOException {
        return _readTreeAndClose(this.f9430a.e(str));
    }

    public n i() {
        return com.fasterxml.jackson.databind.cfg.f.f9559a;
    }

    public ObjectMapper(JsonFactory jsonFactory) {
        this(jsonFactory, (DefaultSerializerProvider) null, (d) null);
    }

    /* access modifiers changed from: protected */
    public ObjectReader _newReader(DeserializationConfig deserializationConfig, JavaType javaType, Object obj, com.fasterxml.jackson.core.b bVar, e eVar) {
        return new ObjectReader(this, deserializationConfig, javaType, obj, bVar, eVar);
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _newWriter(SerializationConfig serializationConfig, com.fasterxml.jackson.core.b bVar) {
        return new ObjectWriter(this, serializationConfig, bVar);
    }

    public ObjectMapper(JsonFactory jsonFactory, DefaultSerializerProvider defaultSerializerProvider, d dVar) {
        this.f9440k = new ConcurrentHashMap<>(64, 0.6f, 2);
        if (jsonFactory == null) {
            this.f9430a = new k(this);
        } else {
            this.f9430a = jsonFactory;
            if (jsonFactory.g() == null) {
                jsonFactory.l(this);
            }
        }
        this.f9432c = new StdSubtypeResolver();
        o oVar = new o();
        this.f9431b = TypeFactory.l();
        p pVar = new p((k.a) null);
        this.f9434e = pVar;
        BaseSettings k10 = f9429n.k(d());
        ConfigOverrides configOverrides = new ConfigOverrides();
        this.f9433d = configOverrides;
        BaseSettings baseSettings = k10;
        p pVar2 = pVar;
        o oVar2 = oVar;
        ConfigOverrides configOverrides2 = configOverrides;
        this.f9435f = new SerializationConfig(baseSettings, this.f9432c, pVar2, oVar2, configOverrides2);
        this.f9438i = new DeserializationConfig(baseSettings, this.f9432c, pVar2, oVar2, configOverrides2);
        boolean k11 = this.f9430a.k();
        SerializationConfig serializationConfig = this.f9435f;
        j jVar = j.SORT_PROPERTIES_ALPHABETICALLY;
        if (serializationConfig.C(jVar) ^ k11) {
            b(jVar, k11);
        }
        this.f9436g = defaultSerializerProvider == null ? new DefaultSerializerProvider.a() : defaultSerializerProvider;
        this.f9439j = dVar == null ? new d.a(BeanDeserializerFactory.f9623l) : dVar;
        this.f9437h = BeanSerializerFactory.f10271d;
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _newWriter(SerializationConfig serializationConfig, JavaType javaType, j jVar) {
        return new ObjectWriter(this, serializationConfig, javaType, jVar);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public h _initForReading(JsonParser jsonParser) throws IOException {
        return _initForReading(jsonParser, (JavaType) null);
    }
}
