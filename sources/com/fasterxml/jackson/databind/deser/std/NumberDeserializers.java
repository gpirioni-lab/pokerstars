package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;

public class NumberDeserializers {

    /* renamed from: a  reason: collision with root package name */
    private static final HashSet<String> f9846a = new HashSet<>();

    @r6.a
    public static final class BooleanDeserializer extends f<Boolean> {

        /* renamed from: g  reason: collision with root package name */
        static final BooleanDeserializer f9847g = new BooleanDeserializer(Boolean.TYPE, Boolean.FALSE);

        /* renamed from: h  reason: collision with root package name */
        static final BooleanDeserializer f9848h = new BooleanDeserializer(Boolean.class, (Boolean) null);
        private static final long serialVersionUID = 1;

        public BooleanDeserializer(Class<Boolean> cls, Boolean bool) {
            super(cls, bool, Boolean.FALSE);
        }

        /* renamed from: D */
        public Boolean d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (W == h.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            return _parseBoolean(jsonParser, deserializationContext);
        }

        /* renamed from: E */
        public Boolean f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (W == h.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            return _parseBoolean(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public final Boolean _parseBoolean(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_NULL) {
                return (Boolean) _coerceNullToken(deserializationContext, this.f9869f);
            }
            if (W == h.START_ARRAY) {
                return (Boolean) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (W == h.VALUE_NUMBER_INT) {
                return Boolean.valueOf(_parseBooleanFromInt(jsonParser, deserializationContext));
            }
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (mpsrvConstants.PYRC2LTrue.equals(trim) || "True".equals(trim)) {
                    _verifyStringForScalarCoercion(deserializationContext, trim);
                    return Boolean.TRUE;
                } else if (mpsrvConstants.PYRC2LFalse.equals(trim) || "False".equals(trim)) {
                    _verifyStringForScalarCoercion(deserializationContext, trim);
                    return Boolean.FALSE;
                } else if (trim.length() == 0) {
                    return (Boolean) _coerceEmptyString(deserializationContext, this.f9869f);
                } else {
                    if (_hasTextualNull(trim)) {
                        return (Boolean) _coerceTextualNull(deserializationContext, this.f9869f);
                    }
                    return (Boolean) deserializationContext.W(this.f9880a, trim, "only \"true\" or \"false\" recognized", new Object[0]);
                }
            } else if (W == h.VALUE_TRUE) {
                return Boolean.TRUE;
            } else {
                if (W == h.VALUE_FALSE) {
                    return Boolean.FALSE;
                }
                return (Boolean) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    @r6.a
    public static class ByteDeserializer extends f<Byte> {

        /* renamed from: g  reason: collision with root package name */
        static final ByteDeserializer f9849g = new ByteDeserializer(Byte.TYPE, (byte) 0);

        /* renamed from: h  reason: collision with root package name */
        static final ByteDeserializer f9850h = new ByteDeserializer(Byte.class, (Byte) null);
        private static final long serialVersionUID = 1;

        public ByteDeserializer(Class<Byte> cls, Byte b10) {
            super(cls, b10, (byte) 0);
        }

        /* renamed from: D */
        public Byte d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
                return Byte.valueOf(jsonParser.D());
            }
            return _parseByte(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public Byte _parseByte(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (_hasTextualNull(trim)) {
                    return (Byte) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                if (trim.length() == 0) {
                    return (Byte) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    int i10 = NumberInput.i(trim);
                    if (_byteOverflow(i10)) {
                        return (Byte) deserializationContext.W(this.f9880a, trim, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                    }
                    return Byte.valueOf((byte) i10);
                } catch (IllegalArgumentException unused) {
                    return (Byte) deserializationContext.W(this.f9880a, trim, "not a valid Byte value", new Object[0]);
                }
            } else if (W == h.VALUE_NUMBER_FLOAT) {
                if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "Byte");
                }
                return Byte.valueOf(jsonParser.D());
            } else if (W == h.VALUE_NULL) {
                return (Byte) _coerceNullToken(deserializationContext, this.f9869f);
            } else {
                if (W == h.START_ARRAY) {
                    return (Byte) _deserializeFromArray(jsonParser, deserializationContext);
                }
                if (W == h.VALUE_NUMBER_INT) {
                    return Byte.valueOf(jsonParser.D());
                }
                return (Byte) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    @r6.a
    public static class DoubleDeserializer extends f<Double> {

        /* renamed from: g  reason: collision with root package name */
        static final DoubleDeserializer f9851g = new DoubleDeserializer(Double.TYPE, Double.valueOf(0.0d));

        /* renamed from: h  reason: collision with root package name */
        static final DoubleDeserializer f9852h = new DoubleDeserializer(Double.class, (Double) null);
        private static final long serialVersionUID = 1;

        public DoubleDeserializer(Class<Double> cls, Double d10) {
            super(cls, d10, Double.valueOf(0.0d));
        }

        /* renamed from: D */
        public Double d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return _parseDouble(jsonParser, deserializationContext);
        }

        /* renamed from: E */
        public Double f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
            return _parseDouble(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public final Double _parseDouble(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_NUMBER_INT || W == h.VALUE_NUMBER_FLOAT) {
                return Double.valueOf(jsonParser.a0());
            }
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (trim.length() == 0) {
                    return (Double) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                if (_hasTextualNull(trim)) {
                    return (Double) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                char charAt = trim.charAt(0);
                if (charAt != '-') {
                    if (charAt != 'I') {
                        if (charAt == 'N' && _isNaN(trim)) {
                            return Double.valueOf(Double.NaN);
                        }
                    } else if (_isPosInf(trim)) {
                        return Double.valueOf(Double.POSITIVE_INFINITY);
                    }
                } else if (_isNegInf(trim)) {
                    return Double.valueOf(Double.NEGATIVE_INFINITY);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    return Double.valueOf(StdDeserializer.C(trim));
                } catch (IllegalArgumentException unused) {
                    return (Double) deserializationContext.W(this.f9880a, trim, "not a valid Double value", new Object[0]);
                }
            } else if (W == h.VALUE_NULL) {
                return (Double) _coerceNullToken(deserializationContext, this.f9869f);
            } else {
                if (W == h.START_ARRAY) {
                    return (Double) _deserializeFromArray(jsonParser, deserializationContext);
                }
                return (Double) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    @r6.a
    public static class FloatDeserializer extends f<Float> {

        /* renamed from: g  reason: collision with root package name */
        static final FloatDeserializer f9853g = new FloatDeserializer(Float.TYPE, Float.valueOf(0.0f));

        /* renamed from: h  reason: collision with root package name */
        static final FloatDeserializer f9854h = new FloatDeserializer(Float.class, (Float) null);
        private static final long serialVersionUID = 1;

        public FloatDeserializer(Class<Float> cls, Float f10) {
            super(cls, f10, Float.valueOf(0.0f));
        }

        /* renamed from: D */
        public Float d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return _parseFloat(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public final Float _parseFloat(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_NUMBER_FLOAT || W == h.VALUE_NUMBER_INT) {
                return Float.valueOf(jsonParser.c0());
            }
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (trim.length() == 0) {
                    return (Float) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                if (_hasTextualNull(trim)) {
                    return (Float) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                char charAt = trim.charAt(0);
                if (charAt != '-') {
                    if (charAt != 'I') {
                        if (charAt == 'N' && _isNaN(trim)) {
                            return Float.valueOf(Float.NaN);
                        }
                    } else if (_isPosInf(trim)) {
                        return Float.valueOf(Float.POSITIVE_INFINITY);
                    }
                } else if (_isNegInf(trim)) {
                    return Float.valueOf(Float.NEGATIVE_INFINITY);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    return Float.valueOf(Float.parseFloat(trim));
                } catch (IllegalArgumentException unused) {
                    return (Float) deserializationContext.W(this.f9880a, trim, "not a valid Float value", new Object[0]);
                }
            } else if (W == h.VALUE_NULL) {
                return (Float) _coerceNullToken(deserializationContext, this.f9869f);
            } else {
                if (W == h.START_ARRAY) {
                    return (Float) _deserializeFromArray(jsonParser, deserializationContext);
                }
                return (Float) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    @r6.a
    public static final class IntegerDeserializer extends f<Integer> {

        /* renamed from: g  reason: collision with root package name */
        static final IntegerDeserializer f9855g = new IntegerDeserializer(Integer.TYPE, 0);

        /* renamed from: h  reason: collision with root package name */
        static final IntegerDeserializer f9856h = new IntegerDeserializer(Integer.class, (Integer) null);
        private static final long serialVersionUID = 1;

        public IntegerDeserializer(Class<Integer> cls, Integer num) {
            super(cls, num, 0);
        }

        /* renamed from: D */
        public Integer d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
                return Integer.valueOf(jsonParser.f0());
            }
            return _parseInteger(jsonParser, deserializationContext);
        }

        /* renamed from: E */
        public Integer f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
            if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
                return Integer.valueOf(jsonParser.f0());
            }
            return _parseInteger(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public final Integer _parseInteger(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return (Integer) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X == 11) {
                return (Integer) _coerceNullToken(deserializationContext, this.f9869f);
            }
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                int length = trim.length();
                if (length == 0) {
                    return (Integer) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                if (_hasTextualNull(trim)) {
                    return (Integer) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                if (length <= 9) {
                    return Integer.valueOf(NumberInput.i(trim));
                }
                try {
                    long parseLong = Long.parseLong(trim);
                    if (!_intOverflow(parseLong)) {
                        return Integer.valueOf((int) parseLong);
                    }
                    return (Integer) deserializationContext.W(this.f9880a, trim, String.format("Overflow: numeric value (%s) out of range of Integer (%d - %d)", new Object[]{trim, Integer.MIN_VALUE, Integer.MAX_VALUE}), new Object[0]);
                } catch (IllegalArgumentException unused) {
                    return (Integer) deserializationContext.W(this.f9880a, trim, "not a valid Integer value", new Object[0]);
                }
            } else if (X == 7) {
                return Integer.valueOf(jsonParser.f0());
            } else {
                if (X != 8) {
                    return (Integer) deserializationContext.P(this.f9880a, jsonParser);
                }
                if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "Integer");
                }
                return Integer.valueOf(jsonParser.d1());
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }

        public boolean n() {
            return true;
        }
    }

    @r6.a
    public static final class LongDeserializer extends f<Long> {

        /* renamed from: g  reason: collision with root package name */
        static final LongDeserializer f9857g = new LongDeserializer(Long.TYPE, 0L);

        /* renamed from: h  reason: collision with root package name */
        static final LongDeserializer f9858h = new LongDeserializer(Long.class, (Long) null);
        private static final long serialVersionUID = 1;

        public LongDeserializer(Class<Long> cls, Long l10) {
            super(cls, l10, 0L);
        }

        /* renamed from: D */
        public Long d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
                return Long.valueOf(jsonParser.g0());
            }
            return _parseLong(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public final Long _parseLong(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return (Long) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X == 11) {
                return (Long) _coerceNullToken(deserializationContext, this.f9869f);
            }
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (trim.length() == 0) {
                    return (Long) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                if (_hasTextualNull(trim)) {
                    return (Long) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    return Long.valueOf(NumberInput.k(trim));
                } catch (IllegalArgumentException unused) {
                    return (Long) deserializationContext.W(this.f9880a, trim, "not a valid Long value", new Object[0]);
                }
            } else if (X == 7) {
                return Long.valueOf(jsonParser.g0());
            } else {
                if (X != 8) {
                    return (Long) deserializationContext.P(this.f9880a, jsonParser);
                }
                if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "Long");
                }
                return Long.valueOf(jsonParser.f1());
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }

        public boolean n() {
            return true;
        }
    }

    @r6.a
    public static class ShortDeserializer extends f<Short> {

        /* renamed from: g  reason: collision with root package name */
        static final ShortDeserializer f9859g = new ShortDeserializer(Short.TYPE, 0);

        /* renamed from: h  reason: collision with root package name */
        static final ShortDeserializer f9860h = new ShortDeserializer(Short.class, (Short) null);
        private static final long serialVersionUID = 1;

        public ShortDeserializer(Class<Short> cls, Short sh2) {
            super(cls, sh2, (short) 0);
        }

        /* renamed from: D */
        public Short d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return _parseShort(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        public Short _parseShort(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            h W = jsonParser.W();
            if (W == h.VALUE_NUMBER_INT) {
                return Short.valueOf(jsonParser.T0());
            }
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (trim.length() == 0) {
                    return (Short) _coerceEmptyString(deserializationContext, this.f9869f);
                }
                if (_hasTextualNull(trim)) {
                    return (Short) _coerceTextualNull(deserializationContext, this.f9869f);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    int i10 = NumberInput.i(trim);
                    if (_shortOverflow(i10)) {
                        return (Short) deserializationContext.W(this.f9880a, trim, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                    }
                    return Short.valueOf((short) i10);
                } catch (IllegalArgumentException unused) {
                    return (Short) deserializationContext.W(this.f9880a, trim, "not a valid Short value", new Object[0]);
                }
            } else if (W == h.VALUE_NUMBER_FLOAT) {
                if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "Short");
                }
                return Short.valueOf(jsonParser.T0());
            } else if (W == h.VALUE_NULL) {
                return (Short) _coerceNullToken(deserializationContext, this.f9869f);
            } else {
                if (W == h.START_ARRAY) {
                    return (Short) _deserializeFromArray(jsonParser, deserializationContext);
                }
                return (Short) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9861a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.fasterxml.jackson.core.JsonParser$b[] r0 = com.fasterxml.jackson.core.JsonParser.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9861a = r0
                com.fasterxml.jackson.core.JsonParser$b r1 = com.fasterxml.jackson.core.JsonParser.b.INT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9861a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.core.JsonParser$b r1 = com.fasterxml.jackson.core.JsonParser.b.LONG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9861a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.core.JsonParser$b r1 = com.fasterxml.jackson.core.JsonParser.b.BIG_INTEGER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.NumberDeserializers.a.<clinit>():void");
        }
    }

    @r6.a
    public static class b extends n<BigDecimal> {

        /* renamed from: d  reason: collision with root package name */
        public static final b f9862d = new b();

        public b() {
            super((Class<?>) BigDecimal.class);
        }

        /* renamed from: D */
        public BigDecimal d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return (BigDecimal) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (_isEmptyOrTextualNull(trim)) {
                    _verifyNullForScalarCoercion(deserializationContext, trim);
                    return (BigDecimal) b(deserializationContext);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    return new BigDecimal(trim);
                } catch (IllegalArgumentException unused) {
                    return (BigDecimal) deserializationContext.W(this.f9880a, trim, "not a valid representation", new Object[0]);
                }
            } else if (X == 7 || X == 8) {
                return jsonParser.Y();
            } else {
                return (BigDecimal) deserializationContext.P(this.f9880a, jsonParser);
            }
        }

        public Object i(DeserializationContext deserializationContext) {
            return BigDecimal.ZERO;
        }
    }

    @r6.a
    public static class c extends n<BigInteger> {

        /* renamed from: d  reason: collision with root package name */
        public static final c f9863d = new c();

        public c() {
            super((Class<?>) BigInteger.class);
        }

        /* renamed from: D */
        public BigInteger d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return (BigInteger) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X != 6) {
                if (X == 7) {
                    int i10 = a.f9861a[jsonParser.h0().ordinal()];
                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                        return jsonParser.p();
                    }
                } else if (X == 8) {
                    if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.ACCEPT_FLOAT_AS_INT)) {
                        _failDoubleToIntCoercion(jsonParser, deserializationContext, "java.math.BigInteger");
                    }
                    return jsonParser.Y().toBigInteger();
                }
                return (BigInteger) deserializationContext.P(this.f9880a, jsonParser);
            }
            String trim = jsonParser.X0().trim();
            if (_isEmptyOrTextualNull(trim)) {
                _verifyNullForScalarCoercion(deserializationContext, trim);
                return (BigInteger) b(deserializationContext);
            }
            _verifyStringForScalarCoercion(deserializationContext, trim);
            try {
                return new BigInteger(trim);
            } catch (IllegalArgumentException unused) {
                return (BigInteger) deserializationContext.W(this.f9880a, trim, "not a valid representation", new Object[0]);
            }
        }

        public Object i(DeserializationContext deserializationContext) {
            return BigInteger.ZERO;
        }
    }

    @r6.a
    public static class d extends f<Character> {

        /* renamed from: g  reason: collision with root package name */
        static final d f9864g = new d(Character.TYPE, 0);

        /* renamed from: h  reason: collision with root package name */
        static final d f9865h = new d(Character.class, (Character) null);
        private static final long serialVersionUID = 1;

        public d(Class<Character> cls, Character ch2) {
            super(cls, ch2, 0);
        }

        /* renamed from: D */
        public Character d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return (Character) _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X == 11) {
                return (Character) _coerceNullToken(deserializationContext, this.f9869f);
            }
            if (X == 6) {
                String X0 = jsonParser.X0();
                if (X0.length() == 1) {
                    return Character.valueOf(X0.charAt(0));
                }
                if (X0.length() == 0) {
                    return (Character) _coerceEmptyString(deserializationContext, this.f9869f);
                }
            } else if (X == 7) {
                _verifyNumberForScalarCoercion(deserializationContext, jsonParser);
                int f02 = jsonParser.f0();
                if (f02 >= 0 && f02 <= 65535) {
                    return Character.valueOf((char) f02);
                }
            }
            return (Character) deserializationContext.P(this.f9880a, jsonParser);
        }

        public /* bridge */ /* synthetic */ Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return super.i(deserializationContext);
        }
    }

    @r6.a
    public static class e extends n<Object> {

        /* renamed from: d  reason: collision with root package name */
        public static final e f9866d = new e();

        public e() {
            super((Class<?>) Number.class);
        }

        public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            int X = jsonParser.X();
            if (X == 3) {
                return _deserializeFromArray(jsonParser, deserializationContext);
            }
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (trim.length() == 0) {
                    return b(deserializationContext);
                }
                if (_hasTextualNull(trim)) {
                    return b(deserializationContext);
                }
                if (_isPosInf(trim)) {
                    return Double.valueOf(Double.POSITIVE_INFINITY);
                }
                if (_isNegInf(trim)) {
                    return Double.valueOf(Double.NEGATIVE_INFINITY);
                }
                if (_isNaN(trim)) {
                    return Double.valueOf(Double.NaN);
                }
                _verifyStringForScalarCoercion(deserializationContext, trim);
                try {
                    if (!_isIntNumber(trim)) {
                        if (deserializationContext.Z(com.fasterxml.jackson.databind.d.USE_BIG_DECIMAL_FOR_FLOATS)) {
                            return new BigDecimal(trim);
                        }
                        return Double.valueOf(trim);
                    } else if (deserializationContext.Z(com.fasterxml.jackson.databind.d.USE_BIG_INTEGER_FOR_INTS)) {
                        return new BigInteger(trim);
                    } else {
                        long parseLong = Long.parseLong(trim);
                        if (deserializationContext.Z(com.fasterxml.jackson.databind.d.USE_LONG_FOR_INTS) || parseLong > 2147483647L || parseLong < -2147483648L) {
                            return Long.valueOf(parseLong);
                        }
                        return Integer.valueOf((int) parseLong);
                    }
                } catch (IllegalArgumentException unused) {
                    return deserializationContext.W(this.f9880a, trim, "not a valid number", new Object[0]);
                }
            } else if (X != 7) {
                if (X != 8) {
                    return deserializationContext.P(this.f9880a, jsonParser);
                }
                if (!deserializationContext.Z(com.fasterxml.jackson.databind.d.USE_BIG_DECIMAL_FOR_FLOATS) || jsonParser.q1()) {
                    return jsonParser.q0();
                }
                return jsonParser.Y();
            } else if (deserializationContext.X(StdDeserializer.f9878b)) {
                return _coerceIntegral(jsonParser, deserializationContext);
            } else {
                return jsonParser.q0();
            }
        }

        public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
            int X = jsonParser.X();
            if (X == 6 || X == 7 || X == 8) {
                return d(jsonParser, deserializationContext);
            }
            return cVar.f(jsonParser, deserializationContext);
        }
    }

    protected static abstract class f<T> extends n<T> {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        protected final T f9867d;

        /* renamed from: e  reason: collision with root package name */
        protected final T f9868e;

        /* renamed from: f  reason: collision with root package name */
        protected final boolean f9869f;

        protected f(Class<T> cls, T t10, T t11) {
            super((Class<?>) cls);
            this.f9867d = t10;
            this.f9868e = t11;
            this.f9869f = cls.isPrimitive();
        }

        public final T b(DeserializationContext deserializationContext) throws JsonMappingException {
            if (this.f9869f && deserializationContext.Z(com.fasterxml.jackson.databind.d.FAIL_ON_NULL_FOR_PRIMITIVES)) {
                deserializationContext.k0(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", m().toString());
            }
            return this.f9867d;
        }

        public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
            return this.f9868e;
        }
    }

    static {
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        for (int i10 = 0; i10 < 11; i10++) {
            f9846a.add(clsArr[i10].getName());
        }
    }

    public static com.fasterxml.jackson.databind.f<?> a(Class<?> cls, String str) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return IntegerDeserializer.f9855g;
            }
            if (cls == Boolean.TYPE) {
                return BooleanDeserializer.f9847g;
            }
            if (cls == Long.TYPE) {
                return LongDeserializer.f9857g;
            }
            if (cls == Double.TYPE) {
                return DoubleDeserializer.f9851g;
            }
            if (cls == Character.TYPE) {
                return d.f9864g;
            }
            if (cls == Byte.TYPE) {
                return ByteDeserializer.f9849g;
            }
            if (cls == Short.TYPE) {
                return ShortDeserializer.f9859g;
            }
            if (cls == Float.TYPE) {
                return FloatDeserializer.f9853g;
            }
        } else if (!f9846a.contains(str)) {
            return null;
        } else {
            if (cls == Integer.class) {
                return IntegerDeserializer.f9856h;
            }
            if (cls == Boolean.class) {
                return BooleanDeserializer.f9848h;
            }
            if (cls == Long.class) {
                return LongDeserializer.f9858h;
            }
            if (cls == Double.class) {
                return DoubleDeserializer.f9852h;
            }
            if (cls == Character.class) {
                return d.f9865h;
            }
            if (cls == Byte.class) {
                return ByteDeserializer.f9850h;
            }
            if (cls == Short.class) {
                return ShortDeserializer.f9860h;
            }
            if (cls == Float.class) {
                return FloatDeserializer.f9854h;
            }
            if (cls == Number.class) {
                return e.f9866d;
            }
            if (cls == BigDecimal.class) {
                return b.f9862d;
            }
            if (cls == BigInteger.class) {
                return c.f9863d;
            }
        }
        throw new IllegalArgumentException("Internal error: can't find deserializer for " + cls.getName());
    }
}
