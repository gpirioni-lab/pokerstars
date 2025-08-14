package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.filter.FilteringParserDelegate;
import com.fasterxml.jackson.core.filter.TokenFilter;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.databind.deser.DataFormatReaders;
import com.fasterxml.jackson.databind.deser.d;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;

public class ObjectReader extends i implements Serializable {

    /* renamed from: l  reason: collision with root package name */
    private static final JavaType f9441l = SimpleType.W(JsonNode.class);
    private static final long serialVersionUID = 2;

    /* renamed from: a  reason: collision with root package name */
    protected final DeserializationConfig f9442a;

    /* renamed from: b  reason: collision with root package name */
    protected final d f9443b;

    /* renamed from: c  reason: collision with root package name */
    protected final JsonFactory f9444c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f9445d;

    /* renamed from: e  reason: collision with root package name */
    private final TokenFilter f9446e;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f9447f;

    /* renamed from: g  reason: collision with root package name */
    protected final f<Object> f9448g;

    /* renamed from: h  reason: collision with root package name */
    protected final Object f9449h;

    /* renamed from: i  reason: collision with root package name */
    protected final b f9450i;

    /* renamed from: j  reason: collision with root package name */
    protected final DataFormatReaders f9451j;

    /* renamed from: k  reason: collision with root package name */
    protected final ConcurrentHashMap<JavaType, f<Object>> f9452k;

    protected ObjectReader(ObjectMapper objectMapper, DeserializationConfig deserializationConfig) {
        this(objectMapper, deserializationConfig, (JavaType) null, (Object) null, (b) null, (e) null);
    }

    /* access modifiers changed from: protected */
    public Object _bind(JsonParser jsonParser, Object obj) throws IOException {
        d b10 = b(jsonParser);
        h _initForReading = _initForReading(b10, jsonParser);
        if (_initForReading == h.VALUE_NULL) {
            if (obj == null) {
                obj = _findRootDeserializer(b10).b(b10);
            }
        } else if (!(_initForReading == h.END_ARRAY || _initForReading == h.END_OBJECT)) {
            f<Object> _findRootDeserializer = _findRootDeserializer(b10);
            if (this.f9445d) {
                obj = _unwrapAndDeserialize(jsonParser, b10, this.f9447f, _findRootDeserializer);
            } else if (obj == null) {
                obj = _findRootDeserializer.d(jsonParser, b10);
            } else {
                obj = _findRootDeserializer.e(jsonParser, b10, obj);
            }
        }
        jsonParser.d();
        if (this.f9442a.c0(d.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, b10, this.f9447f);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0059, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005a, code lost:
        if (r5 != null) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0060, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0061, code lost:
        r0.addSuppressed(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0064, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object _bindAndClose(com.fasterxml.jackson.core.JsonParser r5) throws java.io.IOException {
        /*
            r4 = this;
            com.fasterxml.jackson.databind.deser.d r0 = r4.b(r5)     // Catch:{ all -> 0x0057 }
            com.fasterxml.jackson.core.h r1 = r4._initForReading(r0, r5)     // Catch:{ all -> 0x0057 }
            com.fasterxml.jackson.core.h r2 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ all -> 0x0057 }
            if (r1 != r2) goto L_0x0019
            java.lang.Object r1 = r4.f9449h     // Catch:{ all -> 0x0057 }
            if (r1 != 0) goto L_0x0042
            com.fasterxml.jackson.databind.f r1 = r4._findRootDeserializer(r0)     // Catch:{ all -> 0x0057 }
            java.lang.Object r1 = r1.b(r0)     // Catch:{ all -> 0x0057 }
            goto L_0x0042
        L_0x0019:
            com.fasterxml.jackson.core.h r2 = com.fasterxml.jackson.core.h.END_ARRAY     // Catch:{ all -> 0x0057 }
            if (r1 == r2) goto L_0x0040
            com.fasterxml.jackson.core.h r2 = com.fasterxml.jackson.core.h.END_OBJECT     // Catch:{ all -> 0x0057 }
            if (r1 != r2) goto L_0x0022
            goto L_0x0040
        L_0x0022:
            com.fasterxml.jackson.databind.f r1 = r4._findRootDeserializer(r0)     // Catch:{ all -> 0x0057 }
            boolean r2 = r4.f9445d     // Catch:{ all -> 0x0057 }
            if (r2 == 0) goto L_0x0031
            com.fasterxml.jackson.databind.JavaType r2 = r4.f9447f     // Catch:{ all -> 0x0057 }
            java.lang.Object r1 = r4._unwrapAndDeserialize(r5, r0, r2, r1)     // Catch:{ all -> 0x0057 }
            goto L_0x0042
        L_0x0031:
            java.lang.Object r2 = r4.f9449h     // Catch:{ all -> 0x0057 }
            if (r2 != 0) goto L_0x003a
            java.lang.Object r1 = r1.d(r5, r0)     // Catch:{ all -> 0x0057 }
            goto L_0x0042
        L_0x003a:
            r1.e(r5, r0, r2)     // Catch:{ all -> 0x0057 }
            java.lang.Object r1 = r4.f9449h     // Catch:{ all -> 0x0057 }
            goto L_0x0042
        L_0x0040:
            java.lang.Object r1 = r4.f9449h     // Catch:{ all -> 0x0057 }
        L_0x0042:
            com.fasterxml.jackson.databind.DeserializationConfig r2 = r4.f9442a     // Catch:{ all -> 0x0057 }
            com.fasterxml.jackson.databind.d r3 = com.fasterxml.jackson.databind.d.FAIL_ON_TRAILING_TOKENS     // Catch:{ all -> 0x0057 }
            boolean r2 = r2.c0(r3)     // Catch:{ all -> 0x0057 }
            if (r2 == 0) goto L_0x0051
            com.fasterxml.jackson.databind.JavaType r2 = r4.f9447f     // Catch:{ all -> 0x0057 }
            r4._verifyNoTrailingTokens(r5, r0, r2)     // Catch:{ all -> 0x0057 }
        L_0x0051:
            if (r5 == 0) goto L_0x0056
            r5.close()
        L_0x0056:
            return r1
        L_0x0057:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0059 }
        L_0x0059:
            r1 = move-exception
            if (r5 == 0) goto L_0x0064
            r5.close()     // Catch:{ all -> 0x0060 }
            goto L_0x0064
        L_0x0060:
            r5 = move-exception
            r0.addSuppressed(r5)
        L_0x0064:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ObjectReader._bindAndClose(com.fasterxml.jackson.core.JsonParser):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0014, code lost:
        r0.addSuppressed(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0017, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r3 != null) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.databind.JsonNode _bindAndCloseAsTree(com.fasterxml.jackson.core.JsonParser r3) throws java.io.IOException {
        /*
            r2 = this;
            com.fasterxml.jackson.databind.JsonNode r0 = r2._bindAsTree(r3)     // Catch:{ all -> 0x000a }
            if (r3 == 0) goto L_0x0009
            r3.close()
        L_0x0009:
            return r0
        L_0x000a:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x000c }
        L_0x000c:
            r1 = move-exception
            if (r3 == 0) goto L_0x0017
            r3.close()     // Catch:{ all -> 0x0013 }
            goto L_0x0017
        L_0x0013:
            r3 = move-exception
            r0.addSuppressed(r3)
        L_0x0017:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ObjectReader._bindAndCloseAsTree(com.fasterxml.jackson.core.JsonParser):com.fasterxml.jackson.databind.JsonNode");
    }

    /* access modifiers changed from: protected */
    public <T> MappingIterator<T> _bindAndReadValues(JsonParser jsonParser) throws IOException {
        d b10 = b(jsonParser);
        _initForMultiRead(b10, jsonParser);
        jsonParser.t1();
        return _newIterator(jsonParser, b10, _findRootDeserializer(b10), true);
    }

    /* access modifiers changed from: protected */
    public final JsonNode _bindAsTree(JsonParser jsonParser) throws IOException {
        Object obj;
        this.f9442a.Y(jsonParser);
        b bVar = this.f9450i;
        if (bVar != null) {
            jsonParser.B1(bVar);
        }
        h W = jsonParser.W();
        if (W == null && (W = jsonParser.t1()) == null) {
            return null;
        }
        d b10 = b(jsonParser);
        if (W == h.VALUE_NULL) {
            return b10.H().d();
        }
        f<Object> _findTreeDeserializer = _findTreeDeserializer(b10);
        if (this.f9445d) {
            obj = _unwrapAndDeserialize(jsonParser, b10, f9441l, _findTreeDeserializer);
        } else {
            Object d10 = _findTreeDeserializer.d(jsonParser, b10);
            if (this.f9442a.c0(d.FAIL_ON_TRAILING_TOKENS)) {
                _verifyNoTrailingTokens(jsonParser, b10, f9441l);
            }
            obj = d10;
        }
        return (JsonNode) obj;
    }

    /* access modifiers changed from: protected */
    public JsonParser _considerFilter(JsonParser jsonParser, boolean z10) {
        return (this.f9446e == null || FilteringParserDelegate.class.isInstance(jsonParser)) ? jsonParser : new FilteringParserDelegate(jsonParser, this.f9446e, false, z10);
    }

    /* access modifiers changed from: protected */
    public Object _detectBindAndClose(byte[] bArr, int i10, int i11) throws IOException {
        DataFormatReaders.b b10 = this.f9451j.b(bArr, i10, i11);
        if (!b10.d()) {
            _reportUnkownFormat(this.f9451j, b10);
        }
        return b10.c()._bindAndClose(b10.a());
    }

    /* access modifiers changed from: protected */
    public JsonNode _detectBindAndCloseAsTree(InputStream inputStream) throws IOException {
        DataFormatReaders.b a10 = this.f9451j.a(inputStream);
        if (!a10.d()) {
            _reportUnkownFormat(this.f9451j, a10);
        }
        JsonParser a11 = a10.a();
        a11.m(JsonParser.a.AUTO_CLOSE_SOURCE);
        return a10.c()._bindAndCloseAsTree(a11);
    }

    /* access modifiers changed from: protected */
    public <T> MappingIterator<T> _detectBindAndReadValues(DataFormatReaders.b bVar, boolean z10) throws IOException {
        if (!bVar.d()) {
            _reportUnkownFormat(this.f9451j, bVar);
        }
        JsonParser a10 = bVar.a();
        if (z10) {
            a10.m(JsonParser.a.AUTO_CLOSE_SOURCE);
        }
        return bVar.c()._bindAndReadValues(a10);
    }

    /* access modifiers changed from: protected */
    public f<Object> _findRootDeserializer(DeserializationContext deserializationContext) throws JsonMappingException {
        f<Object> fVar = this.f9448g;
        if (fVar != null) {
            return fVar;
        }
        JavaType javaType = this.f9447f;
        if (javaType == null) {
            deserializationContext.i((JavaType) null, "No value type configured for ObjectReader");
        }
        f<Object> fVar2 = this.f9452k.get(javaType);
        if (fVar2 != null) {
            return fVar2;
        }
        f<Object> x10 = deserializationContext.x(javaType);
        if (x10 == null) {
            deserializationContext.i(javaType, "Cannot find a deserializer for type " + javaType);
        }
        this.f9452k.put(javaType, x10);
        return x10;
    }

    /* access modifiers changed from: protected */
    public f<Object> _findTreeDeserializer(DeserializationContext deserializationContext) throws JsonMappingException {
        ConcurrentHashMap<JavaType, f<Object>> concurrentHashMap = this.f9452k;
        JavaType javaType = f9441l;
        f<Object> fVar = concurrentHashMap.get(javaType);
        if (fVar == null) {
            fVar = deserializationContext.x(javaType);
            if (fVar == null) {
                deserializationContext.i(javaType, "Cannot find a deserializer for type " + javaType);
            }
            this.f9452k.put(javaType, fVar);
        }
        return fVar;
    }

    /* access modifiers changed from: protected */
    public void _initForMultiRead(DeserializationContext deserializationContext, JsonParser jsonParser) throws IOException {
        b bVar = this.f9450i;
        if (bVar != null) {
            jsonParser.B1(bVar);
        }
        this.f9442a.Y(jsonParser);
    }

    /* access modifiers changed from: protected */
    public h _initForReading(DeserializationContext deserializationContext, JsonParser jsonParser) throws IOException {
        b bVar = this.f9450i;
        if (bVar != null) {
            jsonParser.B1(bVar);
        }
        this.f9442a.Y(jsonParser);
        h W = jsonParser.W();
        if (W == null && (W = jsonParser.t1()) == null) {
            deserializationContext.j0(this.f9447f, "No content to map due to end-of-input", new Object[0]);
        }
        return W;
    }

    /* access modifiers changed from: protected */
    public InputStream _inputStream(URL url) throws IOException {
        return FirebasePerfUrlConnection.openStream(url);
    }

    /* access modifiers changed from: protected */
    public ObjectReader _new(ObjectReader objectReader, JsonFactory jsonFactory) {
        return new ObjectReader(objectReader, jsonFactory);
    }

    /* access modifiers changed from: protected */
    public <T> MappingIterator<T> _newIterator(JsonParser jsonParser, DeserializationContext deserializationContext, f<?> fVar, boolean z10) {
        return new MappingIterator(this.f9447f, jsonParser, deserializationContext, fVar, z10, this.f9449h);
    }

    /* access modifiers changed from: protected */
    public f<Object> _prefetchRootDeserializer(JavaType javaType) {
        if (javaType == null || !this.f9442a.c0(d.EAGER_DESERIALIZER_FETCH)) {
            return null;
        }
        f<Object> fVar = this.f9452k.get(javaType);
        if (fVar == null) {
            try {
                fVar = b((JsonParser) null).x(javaType);
                if (fVar != null) {
                    this.f9452k.put(javaType, fVar);
                }
            } catch (f unused) {
            }
        }
        return fVar;
    }

    /* access modifiers changed from: protected */
    public void _reportUndetectableSource(Object obj) throws f {
        throw new e((JsonParser) null, "Cannot use source of type " + obj.getClass().getName() + " with format auto-detection: must be byte- not char-based");
    }

    /* access modifiers changed from: protected */
    public void _reportUnkownFormat(DataFormatReaders dataFormatReaders, DataFormatReaders.b bVar) throws f {
        throw new e((JsonParser) null, "Cannot detect format from input, does not look like any of detectable formats " + dataFormatReaders.toString());
    }

    /* access modifiers changed from: protected */
    public Object _unwrapAndDeserialize(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType, f<Object> fVar) throws IOException {
        Object obj;
        String c10 = this.f9442a.G(javaType).c();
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
        Object obj2 = this.f9449h;
        if (obj2 == null) {
            obj = fVar.d(jsonParser, deserializationContext);
        } else {
            fVar.e(jsonParser, deserializationContext, obj2);
            obj = this.f9449h;
        }
        h t13 = jsonParser.t1();
        h hVar3 = h.END_OBJECT;
        if (t13 != hVar3) {
            deserializationContext.o0(javaType, hVar3, "Current token not END_OBJECT (to match wrapper object with root name '%s'), but %s", c10, jsonParser.W());
        }
        if (this.f9442a.c0(d.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, deserializationContext, this.f9447f);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public final void _verifyNoTrailingTokens(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws IOException {
        Object obj;
        h t12 = jsonParser.t1();
        if (t12 != null) {
            Class<?> W = ClassUtil.W(javaType);
            if (W == null && (obj = this.f9449h) != null) {
                W = obj.getClass();
            }
            deserializationContext.m0(W, jsonParser, t12);
        }
    }

    /* access modifiers changed from: protected */
    public void _verifySchemaType(b bVar) {
        if (bVar != null && !this.f9444c.b(bVar)) {
            throw new IllegalArgumentException("Cannot use FormatSchema of type " + bVar.getClass().getName() + " for format " + this.f9444c.h());
        }
    }

    /* access modifiers changed from: protected */
    public ObjectReader _with(DeserializationConfig deserializationConfig) {
        if (deserializationConfig == this.f9442a) {
            return this;
        }
        ObjectReader _new = _new(this, deserializationConfig);
        DataFormatReaders dataFormatReaders = this.f9451j;
        if (dataFormatReaders != null) {
            return _new.e(dataFormatReaders.c(deserializationConfig));
        }
        return _new;
    }

    public void a(JsonGenerator jsonGenerator, Object obj) throws IOException {
        throw new UnsupportedOperationException("Not implemented for ObjectReader");
    }

    /* access modifiers changed from: protected */
    public d b(JsonParser jsonParser) {
        return this.f9443b.y0(this.f9442a, jsonParser, (e) null);
    }

    public JsonFactory c() {
        return this.f9444c;
    }

    public ObjectReader d(DeserializationConfig deserializationConfig) {
        return _with(deserializationConfig);
    }

    public ObjectReader e(DataFormatReaders dataFormatReaders) {
        return _new(this, this.f9442a, this.f9447f, this.f9448g, this.f9449h, this.f9450i, (e) null, dataFormatReaders);
    }

    protected ObjectReader(ObjectMapper objectMapper, DeserializationConfig deserializationConfig, JavaType javaType, Object obj, b bVar, e eVar) {
        this.f9442a = deserializationConfig;
        this.f9443b = objectMapper.f9439j;
        this.f9452k = objectMapper.f9440k;
        this.f9444c = objectMapper.f9430a;
        this.f9447f = javaType;
        this.f9449h = obj;
        this.f9450i = bVar;
        this.f9445d = deserializationConfig.d0();
        this.f9448g = _prefetchRootDeserializer(javaType);
        this.f9451j = null;
        this.f9446e = null;
    }

    /* access modifiers changed from: protected */
    public InputStream _inputStream(File file) throws IOException {
        return new FileInputStream(file);
    }

    /* access modifiers changed from: protected */
    public ObjectReader _new(ObjectReader objectReader, DeserializationConfig deserializationConfig) {
        return new ObjectReader(objectReader, deserializationConfig);
    }

    /* access modifiers changed from: protected */
    public ObjectReader _new(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, f<Object> fVar, Object obj, b bVar, e eVar, DataFormatReaders dataFormatReaders) {
        return new ObjectReader(objectReader, deserializationConfig, javaType, fVar, obj, bVar, eVar, dataFormatReaders);
    }

    /* access modifiers changed from: protected */
    public Object _detectBindAndClose(DataFormatReaders.b bVar, boolean z10) throws IOException {
        if (!bVar.d()) {
            _reportUnkownFormat(this.f9451j, bVar);
        }
        JsonParser a10 = bVar.a();
        if (z10) {
            a10.m(JsonParser.a.AUTO_CLOSE_SOURCE);
        }
        return bVar.c()._bindAndClose(a10);
    }

    protected ObjectReader(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, f<Object> fVar, Object obj, b bVar, e eVar, DataFormatReaders dataFormatReaders) {
        this.f9442a = deserializationConfig;
        this.f9443b = objectReader.f9443b;
        this.f9452k = objectReader.f9452k;
        this.f9444c = objectReader.f9444c;
        this.f9447f = javaType;
        this.f9448g = fVar;
        this.f9449h = obj;
        this.f9450i = bVar;
        this.f9445d = deserializationConfig.d0();
        this.f9451j = dataFormatReaders;
        this.f9446e = objectReader.f9446e;
    }

    protected ObjectReader(ObjectReader objectReader, DeserializationConfig deserializationConfig) {
        this.f9442a = deserializationConfig;
        this.f9443b = objectReader.f9443b;
        this.f9452k = objectReader.f9452k;
        this.f9444c = objectReader.f9444c;
        this.f9447f = objectReader.f9447f;
        this.f9448g = objectReader.f9448g;
        this.f9449h = objectReader.f9449h;
        this.f9450i = objectReader.f9450i;
        this.f9445d = deserializationConfig.d0();
        this.f9451j = objectReader.f9451j;
        this.f9446e = objectReader.f9446e;
    }

    protected ObjectReader(ObjectReader objectReader, JsonFactory jsonFactory) {
        this.f9442a = (DeserializationConfig) objectReader.f9442a.R(j.SORT_PROPERTIES_ALPHABETICALLY, jsonFactory.k());
        this.f9443b = objectReader.f9443b;
        this.f9452k = objectReader.f9452k;
        this.f9444c = jsonFactory;
        this.f9447f = objectReader.f9447f;
        this.f9448g = objectReader.f9448g;
        this.f9449h = objectReader.f9449h;
        this.f9450i = objectReader.f9450i;
        this.f9445d = objectReader.f9445d;
        this.f9451j = objectReader.f9451j;
        this.f9446e = objectReader.f9446e;
    }
}
