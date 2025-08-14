package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.c0;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.j;
import com.fasterxml.jackson.databind.deser.impl.k;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import r6.a;

public abstract class PrimitiveArrayDeserializers<T> extends StdDeserializer<T> implements b {

    /* renamed from: d  reason: collision with root package name */
    protected final Boolean f9870d;

    /* renamed from: e  reason: collision with root package name */
    private transient Object f9871e;

    /* renamed from: f  reason: collision with root package name */
    protected final i f9872f;

    @a
    static final class BooleanDeser extends PrimitiveArrayDeserializers<boolean[]> {
        private static final long serialVersionUID = 1;

        public BooleanDeser() {
            super(boolean[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new BooleanDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public boolean[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            boolean z10;
            if (!jsonParser.o1()) {
                return (boolean[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.BooleanBuilder b10 = deserializationContext.A().b();
            boolean[] zArr = (boolean[]) b10.d();
            int i10 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (boolean[]) b10.c(zArr, i10);
                    }
                    if (t12 == h.VALUE_TRUE) {
                        z10 = true;
                    } else {
                        if (t12 != h.VALUE_FALSE) {
                            if (t12 == h.VALUE_NULL) {
                                i iVar = this.f9872f;
                                if (iVar != null) {
                                    iVar.b(deserializationContext);
                                } else {
                                    _verifyNullForPrimitive(deserializationContext);
                                }
                            } else {
                                z10 = _parseBooleanPrimitive(jsonParser, deserializationContext);
                            }
                        }
                        z10 = false;
                    }
                    if (i10 >= zArr.length) {
                        zArr = (boolean[]) b10.a(zArr, i10);
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    try {
                        zArr[i10] = z10;
                        i10 = i11;
                    } catch (Exception e10) {
                        e = e10;
                        i10 = i11;
                        throw JsonMappingException.o(e, zArr, b10.b() + i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, zArr, b10.b() + i10);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public boolean[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new boolean[]{_parseBooleanPrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public boolean[] _constructEmpty() {
            return new boolean[0];
        }

        protected BooleanDeser(BooleanDeser booleanDeser, i iVar, Boolean bool) {
            super(booleanDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public boolean[] _concat(boolean[] zArr, boolean[] zArr2) {
            int length = zArr.length;
            int length2 = zArr2.length;
            boolean[] copyOf = Arrays.copyOf(zArr, length + length2);
            System.arraycopy(zArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class ByteDeser extends PrimitiveArrayDeserializers<byte[]> {
        private static final long serialVersionUID = 1;

        public ByteDeser() {
            super(byte[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new ByteDeser(this, iVar, bool);
        }

        /* JADX WARNING: Removed duplicated region for block: B:42:0x008b A[Catch:{ Exception -> 0x00a3 }] */
        /* renamed from: H */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public byte[] d(com.fasterxml.jackson.core.JsonParser r7, com.fasterxml.jackson.databind.DeserializationContext r8) throws java.io.IOException {
            /*
                r6 = this;
                com.fasterxml.jackson.core.h r0 = r7.W()
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_STRING
                r2 = 0
                if (r0 != r1) goto L_0x002e
                com.fasterxml.jackson.core.Base64Variant r1 = r8.B()     // Catch:{ e -> 0x0012 }
                byte[] r7 = r7.A(r1)     // Catch:{ e -> 0x0012 }
                return r7
            L_0x0012:
                r1 = move-exception
                java.lang.String r1 = r1.c()
                java.lang.String r3 = "base64"
                boolean r3 = r1.contains(r3)
                if (r3 == 0) goto L_0x002e
                java.lang.Class<byte[]> r0 = byte[].class
                java.lang.String r7 = r7.X0()
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.Object r7 = r8.W(r0, r7, r1, r2)
                byte[] r7 = (byte[]) r7
                return r7
            L_0x002e:
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_EMBEDDED_OBJECT
                if (r0 != r1) goto L_0x0041
                java.lang.Object r0 = r7.b0()
                if (r0 != 0) goto L_0x003a
                r7 = 0
                return r7
            L_0x003a:
                boolean r1 = r0 instanceof byte[]
                if (r1 == 0) goto L_0x0041
                byte[] r0 = (byte[]) r0
                return r0
            L_0x0041:
                boolean r0 = r7.o1()
                if (r0 != 0) goto L_0x004e
                java.lang.Object r7 = r6.E(r7, r8)
                byte[] r7 = (byte[]) r7
                return r7
            L_0x004e:
                com.fasterxml.jackson.databind.util.ArrayBuilders r0 = r8.A()
                com.fasterxml.jackson.databind.util.ArrayBuilders$ByteBuilder r0 = r0.c()
                java.lang.Object r1 = r0.d()
                byte[] r1 = (byte[]) r1
                r3 = 0
            L_0x005d:
                com.fasterxml.jackson.core.h r4 = r7.t1()     // Catch:{ Exception -> 0x00a3 }
                com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.END_ARRAY     // Catch:{ Exception -> 0x00a3 }
                if (r4 == r5) goto L_0x009c
                com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT     // Catch:{ Exception -> 0x00a3 }
                if (r4 == r5) goto L_0x0084
                com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT     // Catch:{ Exception -> 0x00a3 }
                if (r4 != r5) goto L_0x006e
                goto L_0x0084
            L_0x006e:
                com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ Exception -> 0x00a3 }
                if (r4 != r5) goto L_0x007f
                com.fasterxml.jackson.databind.deser.i r4 = r6.f9872f     // Catch:{ Exception -> 0x00a3 }
                if (r4 == 0) goto L_0x007a
                r4.b(r8)     // Catch:{ Exception -> 0x00a3 }
                goto L_0x005d
            L_0x007a:
                r6._verifyNullForPrimitive(r8)     // Catch:{ Exception -> 0x00a3 }
                r4 = 0
                goto L_0x0088
            L_0x007f:
                byte r4 = r6._parseBytePrimitive(r7, r8)     // Catch:{ Exception -> 0x00a3 }
                goto L_0x0088
            L_0x0084:
                byte r4 = r7.D()     // Catch:{ Exception -> 0x00a3 }
            L_0x0088:
                int r5 = r1.length     // Catch:{ Exception -> 0x00a3 }
                if (r3 < r5) goto L_0x0093
                java.lang.Object r5 = r0.a(r1, r3)     // Catch:{ Exception -> 0x00a3 }
                byte[] r5 = (byte[]) r5     // Catch:{ Exception -> 0x00a3 }
                r1 = r5
                r3 = 0
            L_0x0093:
                int r5 = r3 + 1
                r1[r3] = r4     // Catch:{ Exception -> 0x0099 }
                r3 = r5
                goto L_0x005d
            L_0x0099:
                r7 = move-exception
                r3 = r5
                goto L_0x00a4
            L_0x009c:
                java.lang.Object r7 = r0.c(r1, r3)
                byte[] r7 = (byte[]) r7
                return r7
            L_0x00a3:
                r7 = move-exception
            L_0x00a4:
                int r8 = r0.b()
                int r8 = r8 + r3
                com.fasterxml.jackson.databind.JsonMappingException r7 = com.fasterxml.jackson.databind.JsonMappingException.o(r7, r1, r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers.ByteDeser.d(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext):byte[]");
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public byte[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            byte b10;
            h W = jsonParser.W();
            if (W == h.VALUE_NUMBER_INT || W == h.VALUE_NUMBER_FLOAT) {
                b10 = jsonParser.D();
            } else if (W == h.VALUE_NULL) {
                i iVar = this.f9872f;
                if (iVar != null) {
                    iVar.b(deserializationContext);
                    return (byte[]) i(deserializationContext);
                }
                _verifyNullForPrimitive(deserializationContext);
                return null;
            } else {
                b10 = ((Number) deserializationContext.P(this.f9880a.getComponentType(), jsonParser)).byteValue();
            }
            return new byte[]{b10};
        }

        /* access modifiers changed from: protected */
        public byte[] _constructEmpty() {
            return new byte[0];
        }

        protected ByteDeser(ByteDeser byteDeser, i iVar, Boolean bool) {
            super(byteDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public byte[] _concat(byte[] bArr, byte[] bArr2) {
            int length = bArr.length;
            int length2 = bArr2.length;
            byte[] copyOf = Arrays.copyOf(bArr, length + length2);
            System.arraycopy(bArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class CharDeser extends PrimitiveArrayDeserializers<char[]> {
        private static final long serialVersionUID = 1;

        public CharDeser() {
            super(char[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return this;
        }

        /* renamed from: H */
        public char[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            String str;
            h W = jsonParser.W();
            if (W == h.VALUE_STRING) {
                char[] Y0 = jsonParser.Y0();
                int a12 = jsonParser.a1();
                int Z0 = jsonParser.Z0();
                char[] cArr = new char[Z0];
                System.arraycopy(Y0, a12, cArr, 0, Z0);
                return cArr;
            } else if (jsonParser.o1()) {
                StringBuilder sb2 = new StringBuilder(64);
                while (true) {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return sb2.toString().toCharArray();
                    }
                    if (t12 == h.VALUE_STRING) {
                        str = jsonParser.X0();
                    } else if (t12 == h.VALUE_NULL) {
                        i iVar = this.f9872f;
                        if (iVar != null) {
                            iVar.b(deserializationContext);
                        } else {
                            _verifyNullForPrimitive(deserializationContext);
                            str = "\u0000";
                        }
                    } else {
                        str = ((CharSequence) deserializationContext.P(Character.TYPE, jsonParser)).toString();
                    }
                    if (str.length() != 1) {
                        deserializationContext.k0(this, "Cannot convert a JSON String of length %d into a char element of char array", Integer.valueOf(str.length()));
                    }
                    sb2.append(str.charAt(0));
                }
            } else {
                if (W == h.VALUE_EMBEDDED_OBJECT) {
                    Object b02 = jsonParser.b0();
                    if (b02 == null) {
                        return null;
                    }
                    if (b02 instanceof char[]) {
                        return (char[]) b02;
                    }
                    if (b02 instanceof String) {
                        return ((String) b02).toCharArray();
                    }
                    if (b02 instanceof byte[]) {
                        return com.fasterxml.jackson.core.a.a().f((byte[]) b02, false).toCharArray();
                    }
                }
                return (char[]) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public char[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return (char[]) deserializationContext.P(this.f9880a, jsonParser);
        }

        /* access modifiers changed from: protected */
        public char[] _constructEmpty() {
            return new char[0];
        }

        /* access modifiers changed from: protected */
        public char[] _concat(char[] cArr, char[] cArr2) {
            int length = cArr.length;
            int length2 = cArr2.length;
            char[] copyOf = Arrays.copyOf(cArr, length + length2);
            System.arraycopy(cArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class DoubleDeser extends PrimitiveArrayDeserializers<double[]> {
        private static final long serialVersionUID = 1;

        public DoubleDeser() {
            super(double[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new DoubleDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public double[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            i iVar;
            if (!jsonParser.o1()) {
                return (double[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.DoubleBuilder d10 = deserializationContext.A().d();
            double[] dArr = (double[]) d10.d();
            int i10 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (double[]) d10.c(dArr, i10);
                    }
                    if (t12 != h.VALUE_NULL || (iVar = this.f9872f) == null) {
                        double _parseDoublePrimitive = _parseDoublePrimitive(jsonParser, deserializationContext);
                        if (i10 >= dArr.length) {
                            dArr = (double[]) d10.a(dArr, i10);
                            i10 = 0;
                        }
                        int i11 = i10 + 1;
                        try {
                            dArr[i10] = _parseDoublePrimitive;
                            i10 = i11;
                        } catch (Exception e10) {
                            e = e10;
                            i10 = i11;
                            throw JsonMappingException.o(e, dArr, d10.b() + i10);
                        }
                    } else {
                        iVar.b(deserializationContext);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, dArr, d10.b() + i10);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public double[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new double[]{_parseDoublePrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public double[] _constructEmpty() {
            return new double[0];
        }

        protected DoubleDeser(DoubleDeser doubleDeser, i iVar, Boolean bool) {
            super(doubleDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public double[] _concat(double[] dArr, double[] dArr2) {
            int length = dArr.length;
            int length2 = dArr2.length;
            double[] copyOf = Arrays.copyOf(dArr, length + length2);
            System.arraycopy(dArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class FloatDeser extends PrimitiveArrayDeserializers<float[]> {
        private static final long serialVersionUID = 1;

        public FloatDeser() {
            super(float[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new FloatDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public float[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            i iVar;
            if (!jsonParser.o1()) {
                return (float[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.FloatBuilder e10 = deserializationContext.A().e();
            float[] fArr = (float[]) e10.d();
            int i10 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (float[]) e10.c(fArr, i10);
                    }
                    if (t12 != h.VALUE_NULL || (iVar = this.f9872f) == null) {
                        float _parseFloatPrimitive = _parseFloatPrimitive(jsonParser, deserializationContext);
                        if (i10 >= fArr.length) {
                            fArr = (float[]) e10.a(fArr, i10);
                            i10 = 0;
                        }
                        int i11 = i10 + 1;
                        try {
                            fArr[i10] = _parseFloatPrimitive;
                            i10 = i11;
                        } catch (Exception e11) {
                            e = e11;
                            i10 = i11;
                            throw JsonMappingException.o(e, fArr, e10.b() + i10);
                        }
                    } else {
                        iVar.b(deserializationContext);
                    }
                } catch (Exception e12) {
                    e = e12;
                    throw JsonMappingException.o(e, fArr, e10.b() + i10);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public float[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new float[]{_parseFloatPrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public float[] _constructEmpty() {
            return new float[0];
        }

        protected FloatDeser(FloatDeser floatDeser, i iVar, Boolean bool) {
            super(floatDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public float[] _concat(float[] fArr, float[] fArr2) {
            int length = fArr.length;
            int length2 = fArr2.length;
            float[] copyOf = Arrays.copyOf(fArr, length + length2);
            System.arraycopy(fArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class IntDeser extends PrimitiveArrayDeserializers<int[]> {

        /* renamed from: g  reason: collision with root package name */
        public static final IntDeser f9873g = new IntDeser();
        private static final long serialVersionUID = 1;

        public IntDeser() {
            super(int[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new IntDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public int[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int i10;
            if (!jsonParser.o1()) {
                return (int[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.IntBuilder f10 = deserializationContext.A().f();
            int[] iArr = (int[]) f10.d();
            int i11 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (int[]) f10.c(iArr, i11);
                    }
                    if (t12 == h.VALUE_NUMBER_INT) {
                        i10 = jsonParser.f0();
                    } else if (t12 == h.VALUE_NULL) {
                        i iVar = this.f9872f;
                        if (iVar != null) {
                            iVar.b(deserializationContext);
                        } else {
                            _verifyNullForPrimitive(deserializationContext);
                            i10 = 0;
                        }
                    } else {
                        i10 = _parseIntPrimitive(jsonParser, deserializationContext);
                    }
                    if (i11 >= iArr.length) {
                        iArr = (int[]) f10.a(iArr, i11);
                        i11 = 0;
                    }
                    int i12 = i11 + 1;
                    try {
                        iArr[i11] = i10;
                        i11 = i12;
                    } catch (Exception e10) {
                        e = e10;
                        i11 = i12;
                        throw JsonMappingException.o(e, iArr, f10.b() + i11);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, iArr, f10.b() + i11);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public int[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new int[]{_parseIntPrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public int[] _constructEmpty() {
            return new int[0];
        }

        protected IntDeser(IntDeser intDeser, i iVar, Boolean bool) {
            super(intDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public int[] _concat(int[] iArr, int[] iArr2) {
            int length = iArr.length;
            int length2 = iArr2.length;
            int[] copyOf = Arrays.copyOf(iArr, length + length2);
            System.arraycopy(iArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class LongDeser extends PrimitiveArrayDeserializers<long[]> {

        /* renamed from: g  reason: collision with root package name */
        public static final LongDeser f9874g = new LongDeser();
        private static final long serialVersionUID = 1;

        public LongDeser() {
            super(long[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new LongDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public long[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            long j10;
            if (!jsonParser.o1()) {
                return (long[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.LongBuilder g10 = deserializationContext.A().g();
            long[] jArr = (long[]) g10.d();
            int i10 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (long[]) g10.c(jArr, i10);
                    }
                    if (t12 == h.VALUE_NUMBER_INT) {
                        j10 = jsonParser.g0();
                    } else if (t12 == h.VALUE_NULL) {
                        i iVar = this.f9872f;
                        if (iVar != null) {
                            iVar.b(deserializationContext);
                        } else {
                            _verifyNullForPrimitive(deserializationContext);
                            j10 = 0;
                        }
                    } else {
                        j10 = _parseLongPrimitive(jsonParser, deserializationContext);
                    }
                    if (i10 >= jArr.length) {
                        jArr = (long[]) g10.a(jArr, i10);
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    try {
                        jArr[i10] = j10;
                        i10 = i11;
                    } catch (Exception e10) {
                        e = e10;
                        i10 = i11;
                        throw JsonMappingException.o(e, jArr, g10.b() + i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, jArr, g10.b() + i10);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public long[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new long[]{_parseLongPrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public long[] _constructEmpty() {
            return new long[0];
        }

        protected LongDeser(LongDeser longDeser, i iVar, Boolean bool) {
            super(longDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public long[] _concat(long[] jArr, long[] jArr2) {
            int length = jArr.length;
            int length2 = jArr2.length;
            long[] copyOf = Arrays.copyOf(jArr, length + length2);
            System.arraycopy(jArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    @a
    static final class ShortDeser extends PrimitiveArrayDeserializers<short[]> {
        private static final long serialVersionUID = 1;

        public ShortDeser() {
            super(short[].class);
        }

        /* access modifiers changed from: protected */
        public PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool) {
            return new ShortDeser(this, iVar, bool);
        }

        /* renamed from: H */
        public short[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            short s10;
            if (!jsonParser.o1()) {
                return (short[]) E(jsonParser, deserializationContext);
            }
            ArrayBuilders.ShortBuilder h10 = deserializationContext.A().h();
            short[] sArr = (short[]) h10.d();
            int i10 = 0;
            while (true) {
                try {
                    h t12 = jsonParser.t1();
                    if (t12 == h.END_ARRAY) {
                        return (short[]) h10.c(sArr, i10);
                    }
                    if (t12 == h.VALUE_NULL) {
                        i iVar = this.f9872f;
                        if (iVar != null) {
                            iVar.b(deserializationContext);
                        } else {
                            _verifyNullForPrimitive(deserializationContext);
                            s10 = 0;
                        }
                    } else {
                        s10 = _parseShortPrimitive(jsonParser, deserializationContext);
                    }
                    if (i10 >= sArr.length) {
                        sArr = (short[]) h10.a(sArr, i10);
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    try {
                        sArr[i10] = s10;
                        i10 = i11;
                    } catch (Exception e10) {
                        e = e10;
                        i10 = i11;
                        throw JsonMappingException.o(e, sArr, h10.b() + i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, sArr, h10.b() + i10);
                }
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: I */
        public short[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return new short[]{_parseShortPrimitive(jsonParser, deserializationContext)};
        }

        /* access modifiers changed from: protected */
        public short[] _constructEmpty() {
            return new short[0];
        }

        protected ShortDeser(ShortDeser shortDeser, i iVar, Boolean bool) {
            super(shortDeser, iVar, bool);
        }

        /* access modifiers changed from: protected */
        public short[] _concat(short[] sArr, short[] sArr2) {
            int length = sArr.length;
            int length2 = sArr2.length;
            short[] copyOf = Arrays.copyOf(sArr, length + length2);
            System.arraycopy(sArr2, 0, copyOf, length, length2);
            return copyOf;
        }
    }

    protected PrimitiveArrayDeserializers(Class<T> cls) {
        super((Class<?>) cls);
        this.f9870d = null;
        this.f9872f = null;
    }

    public static f<?> D(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return IntDeser.f9873g;
        }
        if (cls == Long.TYPE) {
            return LongDeser.f9874g;
        }
        if (cls == Byte.TYPE) {
            return new ByteDeser();
        }
        if (cls == Short.TYPE) {
            return new ShortDeser();
        }
        if (cls == Float.TYPE) {
            return new FloatDeser();
        }
        if (cls == Double.TYPE) {
            return new DoubleDeser();
        }
        if (cls == Boolean.TYPE) {
            return new BooleanDeser();
        }
        if (cls == Character.TYPE) {
            return new CharDeser();
        }
        throw new IllegalStateException();
    }

    /* access modifiers changed from: protected */
    public T E(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        if (jsonParser.l1(h.VALUE_STRING) && deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.X0().length() == 0) {
            return null;
        }
        Boolean bool = this.f9870d;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return F(jsonParser, deserializationContext);
        }
        return deserializationContext.P(this.f9880a, jsonParser);
    }

    /* access modifiers changed from: protected */
    public abstract T F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    /* access modifiers changed from: protected */
    public abstract PrimitiveArrayDeserializers<?> G(i iVar, Boolean bool);

    /* access modifiers changed from: protected */
    public abstract T _concat(T t10, T t11);

    /* access modifiers changed from: protected */
    public abstract T _constructEmpty();

    /* access modifiers changed from: protected */
    public void _failOnNull(DeserializationContext deserializationContext) throws IOException {
        throw s6.d.t(deserializationContext, (n) null, deserializationContext.o(this.f9880a));
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        i iVar;
        Boolean u10 = u(deserializationContext, cVar, this.f9880a, JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        c0 r10 = r(deserializationContext, cVar);
        if (r10 == c0.SKIP) {
            iVar = j.e();
        } else if (r10 != c0.FAIL) {
            iVar = null;
        } else if (cVar == null) {
            iVar = k.c(deserializationContext.o(this.f9880a));
        } else {
            iVar = k.a(cVar);
        }
        if (u10 == this.f9870d && iVar == this.f9872f) {
            return this;
        }
        return G(iVar, u10);
    }

    public T e(JsonParser jsonParser, DeserializationContext deserializationContext, T t10) throws IOException {
        T d10 = d(jsonParser, deserializationContext);
        if (t10 == null || Array.getLength(t10) == 0) {
            return d10;
        }
        return _concat(t10, d10);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        return cVar.d(jsonParser, deserializationContext);
    }

    public com.fasterxml.jackson.databind.util.a h() {
        return com.fasterxml.jackson.databind.util.a.CONSTANT;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        Object obj = this.f9871e;
        if (obj != null) {
            return obj;
        }
        Object _constructEmpty = _constructEmpty();
        this.f9871e = _constructEmpty;
        return _constructEmpty;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    protected PrimitiveArrayDeserializers(PrimitiveArrayDeserializers<?> primitiveArrayDeserializers, i iVar, Boolean bool) {
        super(primitiveArrayDeserializers.f9880a);
        this.f9870d = bool;
        this.f9872f = iVar;
    }
}
