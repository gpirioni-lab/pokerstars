package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.util.d;
import com.fasterxml.jackson.core.util.i;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.k;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;

public class ObjectWriter implements Serializable {

    /* renamed from: g  reason: collision with root package name */
    protected static final j f9453g = new i();
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final SerializationConfig f9454a;

    /* renamed from: b  reason: collision with root package name */
    protected final DefaultSerializerProvider f9455b;

    /* renamed from: c  reason: collision with root package name */
    protected final k f9456c;

    /* renamed from: d  reason: collision with root package name */
    protected final JsonFactory f9457d;

    /* renamed from: e  reason: collision with root package name */
    protected final GeneratorSettings f9458e;

    /* renamed from: f  reason: collision with root package name */
    protected final a f9459f;

    public static final class GeneratorSettings implements Serializable {

        /* renamed from: d  reason: collision with root package name */
        public static final GeneratorSettings f9460d = new GeneratorSettings((j) null, (b) null, (com.fasterxml.jackson.core.io.b) null, (com.fasterxml.jackson.core.k) null);
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        public final j f9461a;

        /* renamed from: b  reason: collision with root package name */
        public final b f9462b;

        /* renamed from: c  reason: collision with root package name */
        public final com.fasterxml.jackson.core.k f9463c;

        public GeneratorSettings(j jVar, b bVar, com.fasterxml.jackson.core.io.b bVar2, com.fasterxml.jackson.core.k kVar) {
            this.f9461a = jVar;
            this.f9462b = bVar;
            this.f9463c = kVar;
        }

        private final String _rootValueSeparatorAsString() {
            com.fasterxml.jackson.core.k kVar = this.f9463c;
            if (kVar == null) {
                return null;
            }
            return kVar.getValue();
        }

        public void a(JsonGenerator jsonGenerator) {
            j jVar = this.f9461a;
            if (jVar != null) {
                if (jVar == ObjectWriter.f9453g) {
                    jsonGenerator.Y((j) null);
                } else {
                    if (jVar instanceof d) {
                        jVar = (j) ((d) jVar).i();
                    }
                    jsonGenerator.Y(jVar);
                }
            }
            b bVar = this.f9462b;
            if (bVar != null) {
                jsonGenerator.b0(bVar);
            }
            com.fasterxml.jackson.core.k kVar = this.f9463c;
            if (kVar != null) {
                jsonGenerator.a0(kVar);
            }
        }
    }

    public static final class a implements Serializable {

        /* renamed from: d  reason: collision with root package name */
        public static final a f9464d = new a((JavaType) null, (h<Object>) null, (TypeSerializer) null);
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        private final JavaType f9465a;

        /* renamed from: b  reason: collision with root package name */
        private final h<Object> f9466b;

        /* renamed from: c  reason: collision with root package name */
        private final TypeSerializer f9467c;

        private a(JavaType javaType, h<Object> hVar, TypeSerializer typeSerializer) {
            this.f9465a = javaType;
            this.f9466b = hVar;
            this.f9467c = typeSerializer;
        }

        public a a(ObjectWriter objectWriter, JavaType javaType) {
            boolean z10;
            if (javaType == null || javaType.G()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (this.f9465a == null || this.f9466b == null) {
                    return this;
                }
                return new a((JavaType) null, (h<Object>) null, this.f9467c);
            } else if (javaType.equals(this.f9465a)) {
                return this;
            } else {
                if (objectWriter.a(q.EAGER_SERIALIZER_FETCH)) {
                    try {
                        h<Object> y10 = objectWriter._serializerProvider().y(javaType, true, (c) null);
                        if (y10 instanceof com.fasterxml.jackson.databind.ser.impl.i) {
                            return new a(javaType, (h<Object>) null, ((com.fasterxml.jackson.databind.ser.impl.i) y10).j());
                        }
                        return new a(javaType, y10, (TypeSerializer) null);
                    } catch (f unused) {
                    }
                }
                return new a(javaType, (h<Object>) null, this.f9467c);
            }
        }

        public final TypeSerializer b() {
            return this.f9467c;
        }

        public final h<Object> c() {
            return this.f9466b;
        }

        public void d(JsonGenerator jsonGenerator, Object obj, DefaultSerializerProvider defaultSerializerProvider) throws IOException {
            TypeSerializer typeSerializer = this.f9467c;
            if (typeSerializer != null) {
                defaultSerializerProvider.f0(jsonGenerator, obj, this.f9465a, this.f9466b, typeSerializer);
                return;
            }
            h<Object> hVar = this.f9466b;
            if (hVar != null) {
                defaultSerializerProvider.i0(jsonGenerator, obj, this.f9465a, hVar);
                return;
            }
            JavaType javaType = this.f9465a;
            if (javaType != null) {
                defaultSerializerProvider.h0(jsonGenerator, obj, javaType);
            } else {
                defaultSerializerProvider.g0(jsonGenerator, obj);
            }
        }
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig, JavaType javaType, j jVar) {
        this.f9454a = serializationConfig;
        this.f9455b = objectMapper.f9436g;
        this.f9456c = objectMapper.f9437h;
        this.f9457d = objectMapper.f9430a;
        this.f9458e = jVar == null ? GeneratorSettings.f9460d : new GeneratorSettings(jVar, (b) null, (com.fasterxml.jackson.core.io.b) null, (com.fasterxml.jackson.core.k) null);
        if (javaType == null || javaType.x(Object.class)) {
            this.f9459f = a.f9464d;
        } else {
            this.f9459f = a.f9464d.a(this, javaType.S());
        }
    }

    private final void _writeCloseable(JsonGenerator jsonGenerator, Object obj) throws IOException {
        Closeable closeable;
        Exception e10;
        Closeable closeable2 = (Closeable) obj;
        try {
            this.f9459f.d(jsonGenerator, obj, _serializerProvider());
            closeable = null;
            try {
                closeable2.close();
                jsonGenerator.close();
            } catch (Exception e11) {
                e10 = e11;
                ClassUtil.f(jsonGenerator, closeable, e10);
            }
        } catch (Exception e12) {
            Closeable closeable3 = closeable2;
            e10 = e12;
            closeable = closeable3;
            ClassUtil.f(jsonGenerator, closeable, e10);
        }
    }

    /* access modifiers changed from: protected */
    public final void _configAndWriteValue(JsonGenerator jsonGenerator, Object obj) throws IOException {
        _configureGenerator(jsonGenerator);
        if (!this.f9454a.Y(q.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            try {
                this.f9459f.d(jsonGenerator, obj, _serializerProvider());
                jsonGenerator.close();
            } catch (Exception e10) {
                ClassUtil.g(jsonGenerator, e10);
            }
        } else {
            _writeCloseable(jsonGenerator, obj);
        }
    }

    /* access modifiers changed from: protected */
    public final void _configureGenerator(JsonGenerator jsonGenerator) {
        this.f9454a.W(jsonGenerator);
        this.f9458e.a(jsonGenerator);
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _new(ObjectWriter objectWriter, JsonFactory jsonFactory) {
        return new ObjectWriter(objectWriter, jsonFactory);
    }

    /* access modifiers changed from: protected */
    public SequenceWriter _newSequenceWriter(boolean z10, JsonGenerator jsonGenerator, boolean z11) throws IOException {
        _configureGenerator(jsonGenerator);
        return new SequenceWriter(_serializerProvider(), jsonGenerator, z11, this.f9459f).a(z10);
    }

    /* access modifiers changed from: protected */
    public DefaultSerializerProvider _serializerProvider() {
        return this.f9455b.e0(this.f9454a, this.f9456c);
    }

    /* access modifiers changed from: protected */
    public void _verifySchemaType(b bVar) {
        if (bVar != null && !this.f9457d.b(bVar)) {
            throw new IllegalArgumentException("Cannot use FormatSchema of type " + bVar.getClass().getName() + " for format " + this.f9457d.h());
        }
    }

    public boolean a(q qVar) {
        return this.f9454a.Y(qVar);
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _new(ObjectWriter objectWriter, SerializationConfig serializationConfig) {
        if (serializationConfig == this.f9454a) {
            return this;
        }
        return new ObjectWriter(objectWriter, serializationConfig);
    }

    /* access modifiers changed from: protected */
    public ObjectWriter _new(GeneratorSettings generatorSettings, a aVar) {
        if (this.f9458e == generatorSettings && this.f9459f == aVar) {
            return this;
        }
        return new ObjectWriter(this, this.f9454a, generatorSettings, aVar);
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig) {
        this.f9454a = serializationConfig;
        this.f9455b = objectMapper.f9436g;
        this.f9456c = objectMapper.f9437h;
        this.f9457d = objectMapper.f9430a;
        this.f9458e = GeneratorSettings.f9460d;
        this.f9459f = a.f9464d;
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig, b bVar) {
        this.f9454a = serializationConfig;
        this.f9455b = objectMapper.f9436g;
        this.f9456c = objectMapper.f9437h;
        this.f9457d = objectMapper.f9430a;
        this.f9458e = bVar == null ? GeneratorSettings.f9460d : new GeneratorSettings((j) null, bVar, (com.fasterxml.jackson.core.io.b) null, (com.fasterxml.jackson.core.k) null);
        this.f9459f = a.f9464d;
    }

    protected ObjectWriter(ObjectWriter objectWriter, SerializationConfig serializationConfig, GeneratorSettings generatorSettings, a aVar) {
        this.f9454a = serializationConfig;
        this.f9455b = objectWriter.f9455b;
        this.f9456c = objectWriter.f9456c;
        this.f9457d = objectWriter.f9457d;
        this.f9458e = generatorSettings;
        this.f9459f = aVar;
    }

    protected ObjectWriter(ObjectWriter objectWriter, SerializationConfig serializationConfig) {
        this.f9454a = serializationConfig;
        this.f9455b = objectWriter.f9455b;
        this.f9456c = objectWriter.f9456c;
        this.f9457d = objectWriter.f9457d;
        this.f9458e = objectWriter.f9458e;
        this.f9459f = objectWriter.f9459f;
    }

    protected ObjectWriter(ObjectWriter objectWriter, JsonFactory jsonFactory) {
        this.f9454a = (SerializationConfig) objectWriter.f9454a.R(j.SORT_PROPERTIES_ALPHABETICALLY, jsonFactory.k());
        this.f9455b = objectWriter.f9455b;
        this.f9456c = objectWriter.f9456c;
        this.f9457d = jsonFactory;
        this.f9458e = objectWriter.f9458e;
        this.f9459f = objectWriter.f9459f;
    }
}
