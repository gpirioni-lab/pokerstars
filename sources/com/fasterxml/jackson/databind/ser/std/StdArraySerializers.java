package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;
import java.util.HashMap;
import q6.b;
import r6.a;

public class StdArraySerializers {

    /* renamed from: a  reason: collision with root package name */
    protected static final HashMap<String, h<?>> f10427a;

    @a
    public static class BooleanArraySerializer extends ArraySerializerBase<boolean[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10428e = TypeFactory.l().p(Boolean.class);

        public BooleanArraySerializer() {
            super(boolean[].class);
        }

        /* renamed from: A */
        public void w(boolean[] zArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (boolean X0 : zArr) {
                jsonGenerator.X0(X0);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new BooleanArraySerializer(this, cVar, bool);
        }

        public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
            return this;
        }

        /* renamed from: x */
        public boolean u(boolean[] zArr) {
            return zArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, boolean[] zArr) {
            return zArr.length == 0;
        }

        /* renamed from: z */
        public final void f(boolean[] zArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            int length = zArr.length;
            if (length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.x1(length);
                jsonGenerator.V(zArr);
                w(zArr, jsonGenerator, serializerProvider);
                jsonGenerator.Z0();
                return;
            }
            w(zArr, jsonGenerator, serializerProvider);
        }

        protected BooleanArraySerializer(BooleanArraySerializer booleanArraySerializer, c cVar, Boolean bool) {
            super(booleanArraySerializer, cVar, bool);
        }
    }

    @a
    public static class CharArraySerializer extends StdSerializer<char[]> {
        public CharArraySerializer() {
            super(char[].class);
        }

        private final void _writeArrayContents(JsonGenerator jsonGenerator, char[] cArr) throws IOException {
            int length = cArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                jsonGenerator.C1(cArr, i10, 1);
            }
        }

        /* renamed from: u */
        public boolean d(SerializerProvider serializerProvider, char[] cArr) {
            return cArr.length == 0;
        }

        /* renamed from: v */
        public void f(char[] cArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            if (serializerProvider.U(q.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                jsonGenerator.x1(cArr.length);
                jsonGenerator.V(cArr);
                _writeArrayContents(jsonGenerator, cArr);
                jsonGenerator.Z0();
                return;
            }
            jsonGenerator.C1(cArr, 0, cArr.length);
        }

        /* renamed from: w */
        public void g(char[] cArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
            b bVar;
            if (serializerProvider.U(q.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                bVar = typeSerializer.g(jsonGenerator, typeSerializer.d(cArr, com.fasterxml.jackson.core.h.START_ARRAY));
                _writeArrayContents(jsonGenerator, cArr);
            } else {
                bVar = typeSerializer.g(jsonGenerator, typeSerializer.d(cArr, com.fasterxml.jackson.core.h.VALUE_STRING));
                jsonGenerator.C1(cArr, 0, cArr.length);
            }
            typeSerializer.h(jsonGenerator, bVar);
        }
    }

    @a
    public static class DoubleArraySerializer extends ArraySerializerBase<double[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10429e = TypeFactory.l().p(Double.TYPE);

        public DoubleArraySerializer() {
            super(double[].class);
        }

        /* renamed from: A */
        public void w(double[] dArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (double f12 : dArr) {
                jsonGenerator.f1(f12);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new DoubleArraySerializer(this, cVar, bool);
        }

        public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
            return this;
        }

        /* renamed from: x */
        public boolean u(double[] dArr) {
            return dArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, double[] dArr) {
            return dArr.length == 0;
        }

        /* renamed from: z */
        public final void f(double[] dArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            if (dArr.length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.V(dArr);
                jsonGenerator.c0(dArr, 0, dArr.length);
                return;
            }
            w(dArr, jsonGenerator, serializerProvider);
        }

        protected DoubleArraySerializer(DoubleArraySerializer doubleArraySerializer, c cVar, Boolean bool) {
            super(doubleArraySerializer, cVar, bool);
        }
    }

    @a
    public static class FloatArraySerializer extends TypedPrimitiveArraySerializer<float[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10430e = TypeFactory.l().p(Float.TYPE);

        public FloatArraySerializer() {
            super(float[].class);
        }

        /* renamed from: A */
        public void w(float[] fArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (float g12 : fArr) {
                jsonGenerator.g1(g12);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new FloatArraySerializer(this, cVar, bool);
        }

        /* renamed from: x */
        public boolean u(float[] fArr) {
            return fArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, float[] fArr) {
            return fArr.length == 0;
        }

        /* renamed from: z */
        public final void f(float[] fArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            int length = fArr.length;
            if (length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.x1(length);
                jsonGenerator.V(fArr);
                w(fArr, jsonGenerator, serializerProvider);
                jsonGenerator.Z0();
                return;
            }
            w(fArr, jsonGenerator, serializerProvider);
        }

        public FloatArraySerializer(FloatArraySerializer floatArraySerializer, c cVar, Boolean bool) {
            super(floatArraySerializer, cVar, bool);
        }
    }

    @a
    public static class IntArraySerializer extends ArraySerializerBase<int[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10431e = TypeFactory.l().p(Integer.TYPE);

        public IntArraySerializer() {
            super(int[].class);
        }

        /* renamed from: A */
        public void w(int[] iArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (int h12 : iArr) {
                jsonGenerator.h1(h12);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new IntArraySerializer(this, cVar, bool);
        }

        public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
            return this;
        }

        /* renamed from: x */
        public boolean u(int[] iArr) {
            return iArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, int[] iArr) {
            return iArr.length == 0;
        }

        /* renamed from: z */
        public final void f(int[] iArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            if (iArr.length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.V(iArr);
                jsonGenerator.f0(iArr, 0, iArr.length);
                return;
            }
            w(iArr, jsonGenerator, serializerProvider);
        }

        protected IntArraySerializer(IntArraySerializer intArraySerializer, c cVar, Boolean bool) {
            super(intArraySerializer, cVar, bool);
        }
    }

    @a
    public static class LongArraySerializer extends TypedPrimitiveArraySerializer<long[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10432e = TypeFactory.l().p(Long.TYPE);

        public LongArraySerializer() {
            super(long[].class);
        }

        /* renamed from: A */
        public void w(long[] jArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (long i12 : jArr) {
                jsonGenerator.i1(i12);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new LongArraySerializer(this, cVar, bool);
        }

        /* renamed from: x */
        public boolean u(long[] jArr) {
            return jArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, long[] jArr) {
            return jArr.length == 0;
        }

        /* renamed from: z */
        public final void f(long[] jArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            if (jArr.length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.V(jArr);
                jsonGenerator.g0(jArr, 0, jArr.length);
                return;
            }
            w(jArr, jsonGenerator, serializerProvider);
        }

        public LongArraySerializer(LongArraySerializer longArraySerializer, c cVar, Boolean bool) {
            super(longArraySerializer, cVar, bool);
        }
    }

    @a
    public static class ShortArraySerializer extends TypedPrimitiveArraySerializer<short[]> {

        /* renamed from: e  reason: collision with root package name */
        private static final JavaType f10433e = TypeFactory.l().p(Short.TYPE);

        public ShortArraySerializer() {
            super(short[].class);
        }

        /* renamed from: A */
        public void w(short[] sArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            for (short h12 : sArr) {
                jsonGenerator.h1(h12);
            }
        }

        public h<?> _withResolved(c cVar, Boolean bool) {
            return new ShortArraySerializer(this, cVar, bool);
        }

        /* renamed from: x */
        public boolean u(short[] sArr) {
            return sArr.length == 1;
        }

        /* renamed from: y */
        public boolean d(SerializerProvider serializerProvider, short[] sArr) {
            return sArr.length == 0;
        }

        /* renamed from: z */
        public final void f(short[] sArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            int length = sArr.length;
            if (length != 1 || !_shouldUnwrapSingle(serializerProvider)) {
                jsonGenerator.x1(length);
                jsonGenerator.V(sArr);
                w(sArr, jsonGenerator, serializerProvider);
                jsonGenerator.Z0();
                return;
            }
            w(sArr, jsonGenerator, serializerProvider);
        }

        public ShortArraySerializer(ShortArraySerializer shortArraySerializer, c cVar, Boolean bool) {
            super(shortArraySerializer, cVar, bool);
        }
    }

    protected static abstract class TypedPrimitiveArraySerializer<T> extends ArraySerializerBase<T> {
        protected TypedPrimitiveArraySerializer(Class<T> cls) {
            super(cls);
        }

        public final ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
            return this;
        }

        protected TypedPrimitiveArraySerializer(TypedPrimitiveArraySerializer<T> typedPrimitiveArraySerializer, c cVar, Boolean bool) {
            super(typedPrimitiveArraySerializer, cVar, bool);
        }
    }

    static {
        HashMap<String, h<?>> hashMap = new HashMap<>();
        f10427a = hashMap;
        hashMap.put(boolean[].class.getName(), new BooleanArraySerializer());
        hashMap.put(byte[].class.getName(), new b());
        hashMap.put(char[].class.getName(), new CharArraySerializer());
        hashMap.put(short[].class.getName(), new ShortArraySerializer());
        hashMap.put(int[].class.getName(), new IntArraySerializer());
        hashMap.put(long[].class.getName(), new LongArraySerializer());
        hashMap.put(float[].class.getName(), new FloatArraySerializer());
        hashMap.put(double[].class.getName(), new DoubleArraySerializer());
    }

    public static h<?> a(Class<?> cls) {
        return f10427a.get(cls.getName());
    }
}
