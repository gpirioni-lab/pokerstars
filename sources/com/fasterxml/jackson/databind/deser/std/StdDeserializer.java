package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.c0;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.j;
import com.fasterxml.jackson.databind.deser.impl.k;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.a;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public abstract class StdDeserializer<T> extends f<T> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    protected static final int f9878b = (d.USE_BIG_INTEGER_FOR_INTS.getMask() | d.USE_LONG_FOR_INTS.getMask());

    /* renamed from: c  reason: collision with root package name */
    protected static final int f9879c = (d.UNWRAP_SINGLE_VALUE_ARRAYS.getMask() | d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT.getMask());
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Class<?> f9880a;

    protected StdDeserializer(Class<?> cls) {
        this.f9880a = cls;
    }

    protected static final double C(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_NORMAL;
        }
        return Double.parseDouble(str);
    }

    protected static final boolean _neitherNull(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    /* access modifiers changed from: protected */
    public boolean A(f<?> fVar) {
        return ClassUtil.K(fVar);
    }

    /* access modifiers changed from: protected */
    public boolean B(i iVar) {
        return ClassUtil.K(iVar);
    }

    /* access modifiers changed from: protected */
    public final boolean _byteOverflow(int i10) {
        return i10 < -128 || i10 > 255;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.fasterxml.jackson.databind.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.fasterxml.jackson.databind.j} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object _coerceEmptyString(com.fasterxml.jackson.databind.DeserializationContext r3, boolean r4) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r2 = this;
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS
            boolean r1 = r3.a0(r0)
            if (r1 != 0) goto L_0x000a
            r4 = 1
            goto L_0x0015
        L_0x000a:
            if (r4 == 0) goto L_0x001c
            com.fasterxml.jackson.databind.d r0 = com.fasterxml.jackson.databind.d.FAIL_ON_NULL_FOR_PRIMITIVES
            boolean r4 = r3.Z(r0)
            if (r4 == 0) goto L_0x001c
            r4 = 0
        L_0x0015:
            java.lang.String r1 = "empty String (\"\")"
            r2._reportFailedNullCoerce(r3, r4, r0, r1)
            r3 = 0
            return r3
        L_0x001c:
            java.lang.Object r3 = r2.b(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.StdDeserializer._coerceEmptyString(com.fasterxml.jackson.databind.DeserializationContext, boolean):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    public Object _coerceIntegral(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int F = deserializationContext.F();
        if (d.USE_BIG_INTEGER_FOR_INTS.enabledIn(F)) {
            return jsonParser.p();
        }
        if (d.USE_LONG_FOR_INTS.enabledIn(F)) {
            return Long.valueOf(jsonParser.g0());
        }
        return jsonParser.p();
    }

    /* access modifiers changed from: protected */
    public Object _coerceNullToken(DeserializationContext deserializationContext, boolean z10) throws JsonMappingException {
        if (z10) {
            _verifyNullForPrimitive(deserializationContext);
        }
        return b(deserializationContext);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.fasterxml.jackson.databind.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.fasterxml.jackson.databind.j} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object _coerceTextualNull(com.fasterxml.jackson.databind.DeserializationContext r3, boolean r4) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r2 = this;
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS
            boolean r1 = r3.a0(r0)
            if (r1 != 0) goto L_0x000a
            r4 = 1
            goto L_0x0015
        L_0x000a:
            if (r4 == 0) goto L_0x001c
            com.fasterxml.jackson.databind.d r0 = com.fasterxml.jackson.databind.d.FAIL_ON_NULL_FOR_PRIMITIVES
            boolean r4 = r3.Z(r0)
            if (r4 == 0) goto L_0x001c
            r4 = 0
        L_0x0015:
            java.lang.String r1 = "String \"null\""
            r2._reportFailedNullCoerce(r3, r4, r0, r1)
            r3 = 0
            return r3
        L_0x001c:
            java.lang.Object r3 = r2.b(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.StdDeserializer._coerceTextualNull(com.fasterxml.jackson.databind.DeserializationContext, boolean):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    public String _coercedTypeDesc() {
        String str;
        JavaType x10 = x();
        boolean z10 = false;
        if (x10 == null || x10.I()) {
            Class<?> m10 = m();
            if (m10.isArray() || Collection.class.isAssignableFrom(m10) || Map.class.isAssignableFrom(m10)) {
                z10 = true;
            }
            str = ClassUtil.Q(m10);
        } else {
            if (x10.C() || x10.b()) {
                z10 = true;
            }
            str = "'" + x10.toString() + "'";
        }
        if (z10) {
            return "as content of type " + str;
        }
        return "for type " + str;
    }

    /* access modifiers changed from: protected */
    public T _deserializeFromArray(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h hVar;
        if (deserializationContext.X(f9879c)) {
            hVar = jsonParser.t1();
            h hVar2 = h.END_ARRAY;
            if (hVar == hVar2 && deserializationContext.Z(d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)) {
                return b(deserializationContext);
            }
            if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                T d10 = d(jsonParser, deserializationContext);
                if (jsonParser.t1() != hVar2) {
                    y(jsonParser, deserializationContext);
                }
                return d10;
            }
        } else {
            hVar = jsonParser.W();
        }
        return deserializationContext.Q(this.f9880a, hVar, jsonParser, (String) null, new Object[0]);
    }

    /* access modifiers changed from: protected */
    public T _deserializeFromEmpty(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h W = jsonParser.W();
        if (W == h.START_ARRAY) {
            if (deserializationContext.Z(d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)) {
                if (jsonParser.t1() == h.END_ARRAY) {
                    return null;
                }
                return deserializationContext.P(m(), jsonParser);
            }
        } else if (W == h.VALUE_STRING && deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.X0().trim().isEmpty()) {
            return null;
        }
        return deserializationContext.P(m(), jsonParser);
    }

    /* access modifiers changed from: protected */
    public T _deserializeWrappedValue(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h hVar = h.START_ARRAY;
        if (!jsonParser.l1(hVar)) {
            return d(jsonParser, deserializationContext);
        }
        return deserializationContext.Q(this.f9880a, jsonParser.W(), jsonParser, String.format("Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s", new Object[]{ClassUtil.Q(this.f9880a), hVar, "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS"}), new Object[0]);
    }

    /* access modifiers changed from: protected */
    public void _failDoubleToIntCoercion(JsonParser jsonParser, DeserializationContext deserializationContext, String str) throws IOException {
        deserializationContext.l0(m(), "Cannot coerce a floating-point value ('%s') into %s (enable `DeserializationFeature.ACCEPT_FLOAT_AS_INT` to allow)", jsonParser.h1(), str);
    }

    /* access modifiers changed from: protected */
    public final com.fasterxml.jackson.databind.deser.i _findNullProvider(DeserializationContext deserializationContext, c cVar, c0 c0Var, f<?> fVar) throws JsonMappingException {
        if (c0Var == c0.FAIL) {
            if (cVar == null) {
                return k.c(deserializationContext.o(fVar.m()));
            }
            return k.a(cVar);
        } else if (c0Var == c0.AS_EMPTY) {
            if (fVar == null) {
                return null;
            }
            if ((fVar instanceof BeanDeserializerBase) && !((BeanDeserializerBase) fVar).R().h()) {
                JavaType type = cVar.getType();
                deserializationContext.i(type, String.format("Cannot create empty instance of %s, no default Creator", new Object[]{type}));
            }
            a h10 = fVar.h();
            if (h10 == a.ALWAYS_NULL) {
                return j.d();
            }
            if (h10 == a.CONSTANT) {
                return j.a(fVar.i(deserializationContext));
            }
            return new com.fasterxml.jackson.databind.deser.impl.i(fVar);
        } else if (c0Var == c0.SKIP) {
            return j.e();
        } else {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public boolean _hasTextualNull(String str) {
        return "null".equals(str);
    }

    /* access modifiers changed from: protected */
    public final boolean _intOverflow(long j10) {
        return j10 < -2147483648L || j10 > 2147483647L;
    }

    /* access modifiers changed from: protected */
    public boolean _isEmptyOrTextualNull(String str) {
        return str.isEmpty() || "null".equals(str);
    }

    /* access modifiers changed from: protected */
    public final boolean _isIntNumber(String str) {
        int i10;
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        char charAt = str.charAt(0);
        if (charAt == '-' || charAt == '+') {
            i10 = 1;
        } else {
            i10 = 0;
        }
        while (i10 < length) {
            char charAt2 = str.charAt(i10);
            if (charAt2 > '9' || charAt2 < '0') {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean _isNaN(String str) {
        return "NaN".equals(str);
    }

    /* access modifiers changed from: protected */
    public final boolean _isNegInf(String str) {
        return "-Infinity".equals(str) || "-INF".equals(str);
    }

    /* access modifiers changed from: protected */
    public final boolean _isPosInf(String str) {
        return "Infinity".equals(str) || "INF".equals(str);
    }

    /* access modifiers changed from: protected */
    public Number _nonNullNumber(Number number) {
        if (number == null) {
            return 0;
        }
        return number;
    }

    /* access modifiers changed from: protected */
    public boolean _parseBooleanFromInt(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        _verifyNumberForScalarCoercion(deserializationContext, jsonParser);
        return !SessionDescription.SUPPORTED_SDP_VERSION.equals(jsonParser.X0());
    }

    /* access modifiers changed from: protected */
    public final boolean _parseBooleanPrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h W = jsonParser.W();
        if (W == h.VALUE_TRUE) {
            return true;
        }
        if (W == h.VALUE_FALSE) {
            return false;
        }
        if (W == h.VALUE_NULL) {
            _verifyNullForPrimitive(deserializationContext);
            return false;
        } else if (W == h.VALUE_NUMBER_INT) {
            return _parseBooleanFromInt(jsonParser, deserializationContext);
        } else {
            if (W == h.VALUE_STRING) {
                String trim = jsonParser.X0().trim();
                if (mpsrvConstants.PYRC2LTrue.equals(trim) || "True".equals(trim)) {
                    return true;
                }
                if (mpsrvConstants.PYRC2LFalse.equals(trim) || "False".equals(trim)) {
                    return false;
                }
                if (_isEmptyOrTextualNull(trim)) {
                    _verifyNullForPrimitiveCoercion(deserializationContext, trim);
                    return false;
                }
                return Boolean.TRUE.equals((Boolean) deserializationContext.W(this.f9880a, trim, "only \"true\" or \"false\" recognized", new Object[0]));
            } else if (W != h.START_ARRAY || !deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                return ((Boolean) deserializationContext.P(this.f9880a, jsonParser)).booleanValue();
            } else {
                jsonParser.t1();
                boolean _parseBooleanPrimitive = _parseBooleanPrimitive(jsonParser, deserializationContext);
                _verifyEndArrayForSingle(jsonParser, deserializationContext);
                return _parseBooleanPrimitive;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final byte _parseBytePrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int _parseIntPrimitive = _parseIntPrimitive(jsonParser, deserializationContext);
        if (_byteOverflow(_parseIntPrimitive)) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, String.valueOf(_parseIntPrimitive), "overflow, value cannot be represented as 8-bit value", new Object[0])).byteValue();
        }
        return (byte) _parseIntPrimitive;
    }

    /* access modifiers changed from: protected */
    public Date _parseDate(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        long j10;
        int X = jsonParser.X();
        if (X == 3) {
            return _parseDateFromArray(jsonParser, deserializationContext);
        }
        if (X == 11) {
            return (Date) b(deserializationContext);
        }
        if (X == 6) {
            return _parseDate(jsonParser.X0().trim(), deserializationContext);
        }
        if (X != 7) {
            return (Date) deserializationContext.P(this.f9880a, jsonParser);
        }
        try {
            j10 = jsonParser.g0();
        } catch (e unused) {
            j10 = ((Number) deserializationContext.V(this.f9880a, jsonParser.q0(), "not a valid 64-bit long for creating `java.util.Date`", new Object[0])).longValue();
        }
        return new Date(j10);
    }

    /* access modifiers changed from: protected */
    public Date _parseDateFromArray(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h hVar;
        if (deserializationContext.X(f9879c)) {
            hVar = jsonParser.t1();
            if (hVar == h.END_ARRAY && deserializationContext.Z(d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)) {
                return (Date) b(deserializationContext);
            }
            if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                Date _parseDate = _parseDate(jsonParser, deserializationContext);
                _verifyEndArrayForSingle(jsonParser, deserializationContext);
                return _parseDate;
            }
        } else {
            hVar = jsonParser.W();
        }
        return (Date) deserializationContext.Q(this.f9880a, hVar, jsonParser, (String) null, new Object[0]);
    }

    /* access modifiers changed from: protected */
    public final double _parseDoublePrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.VALUE_NUMBER_FLOAT)) {
            return jsonParser.a0();
        }
        int X = jsonParser.X();
        if (X != 3) {
            if (X == 11) {
                _verifyNullForPrimitive(deserializationContext);
                return 0.0d;
            } else if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (!_isEmptyOrTextualNull(trim)) {
                    return _parseDoublePrimitive(deserializationContext, trim);
                }
                _verifyNullForPrimitiveCoercion(deserializationContext, trim);
                return 0.0d;
            } else if (X == 7) {
                return jsonParser.a0();
            }
        } else if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            jsonParser.t1();
            double _parseDoublePrimitive = _parseDoublePrimitive(jsonParser, deserializationContext);
            _verifyEndArrayForSingle(jsonParser, deserializationContext);
            return _parseDoublePrimitive;
        }
        return ((Number) deserializationContext.P(this.f9880a, jsonParser)).doubleValue();
    }

    /* access modifiers changed from: protected */
    public final float _parseFloatPrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.VALUE_NUMBER_FLOAT)) {
            return jsonParser.c0();
        }
        int X = jsonParser.X();
        if (X != 3) {
            if (X == 11) {
                _verifyNullForPrimitive(deserializationContext);
                return 0.0f;
            } else if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (!_isEmptyOrTextualNull(trim)) {
                    return _parseFloatPrimitive(deserializationContext, trim);
                }
                _verifyNullForPrimitiveCoercion(deserializationContext, trim);
                return 0.0f;
            } else if (X == 7) {
                return jsonParser.c0();
            }
        } else if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            jsonParser.t1();
            float _parseFloatPrimitive = _parseFloatPrimitive(jsonParser, deserializationContext);
            _verifyEndArrayForSingle(jsonParser, deserializationContext);
            return _parseFloatPrimitive;
        }
        return ((Number) deserializationContext.P(this.f9880a, jsonParser)).floatValue();
    }

    /* access modifiers changed from: protected */
    public final int _parseIntPrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
            return jsonParser.f0();
        }
        int X = jsonParser.X();
        if (X != 3) {
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (!_isEmptyOrTextualNull(trim)) {
                    return _parseIntPrimitive(deserializationContext, trim);
                }
                _verifyNullForPrimitiveCoercion(deserializationContext, trim);
                return 0;
            } else if (X == 8) {
                if (!deserializationContext.Z(d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "int");
                }
                return jsonParser.d1();
            } else if (X == 11) {
                _verifyNullForPrimitive(deserializationContext);
                return 0;
            }
        } else if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            jsonParser.t1();
            int _parseIntPrimitive = _parseIntPrimitive(jsonParser, deserializationContext);
            _verifyEndArrayForSingle(jsonParser, deserializationContext);
            return _parseIntPrimitive;
        }
        return ((Number) deserializationContext.P(this.f9880a, jsonParser)).intValue();
    }

    /* access modifiers changed from: protected */
    public final long _parseLongPrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.VALUE_NUMBER_INT)) {
            return jsonParser.g0();
        }
        int X = jsonParser.X();
        if (X != 3) {
            if (X == 6) {
                String trim = jsonParser.X0().trim();
                if (!_isEmptyOrTextualNull(trim)) {
                    return _parseLongPrimitive(deserializationContext, trim);
                }
                _verifyNullForPrimitiveCoercion(deserializationContext, trim);
                return 0;
            } else if (X == 8) {
                if (!deserializationContext.Z(d.ACCEPT_FLOAT_AS_INT)) {
                    _failDoubleToIntCoercion(jsonParser, deserializationContext, "long");
                }
                return jsonParser.f1();
            } else if (X == 11) {
                _verifyNullForPrimitive(deserializationContext);
                return 0;
            }
        } else if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            jsonParser.t1();
            long _parseLongPrimitive = _parseLongPrimitive(jsonParser, deserializationContext);
            _verifyEndArrayForSingle(jsonParser, deserializationContext);
            return _parseLongPrimitive;
        }
        return ((Number) deserializationContext.P(this.f9880a, jsonParser)).longValue();
    }

    /* access modifiers changed from: protected */
    public final short _parseShortPrimitive(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int _parseIntPrimitive = _parseIntPrimitive(jsonParser, deserializationContext);
        if (_shortOverflow(_parseIntPrimitive)) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, String.valueOf(_parseIntPrimitive), "overflow, value cannot be represented as 16-bit value", new Object[0])).shortValue();
        }
        return (short) _parseIntPrimitive;
    }

    /* access modifiers changed from: protected */
    public final String _parseString(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.W() == h.VALUE_STRING) {
            return jsonParser.X0();
        }
        String h12 = jsonParser.h1();
        if (h12 != null) {
            return h12;
        }
        return (String) deserializationContext.P(String.class, jsonParser);
    }

    /* access modifiers changed from: protected */
    public void _reportFailedNullCoerce(DeserializationContext deserializationContext, boolean z10, Enum<?> enumR, String str) throws JsonMappingException {
        String str2;
        if (z10) {
            str2 = "enable";
        } else {
            str2 = "disable";
        }
        deserializationContext.k0(this, "Cannot coerce %s to Null value %s (%s `%s.%s` to allow)", str, _coercedTypeDesc(), str2, enumR.getClass().getSimpleName(), enumR.name());
    }

    /* access modifiers changed from: protected */
    public final boolean _shortOverflow(int i10) {
        return i10 < -32768 || i10 > 32767;
    }

    /* access modifiers changed from: protected */
    public void _verifyEndArrayForSingle(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.t1() != h.END_ARRAY) {
            y(jsonParser, deserializationContext);
        }
    }

    /* access modifiers changed from: protected */
    public final void _verifyNullForPrimitive(DeserializationContext deserializationContext) throws JsonMappingException {
        if (deserializationContext.Z(d.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            deserializationContext.k0(this, "Cannot coerce `null` %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", _coercedTypeDesc());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.fasterxml.jackson.databind.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.fasterxml.jackson.databind.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.fasterxml.jackson.databind.j} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void _verifyNullForPrimitiveCoercion(com.fasterxml.jackson.databind.DeserializationContext r6, java.lang.String r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS
            boolean r1 = r6.a0(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x000c
            r1 = 1
            goto L_0x0015
        L_0x000c:
            com.fasterxml.jackson.databind.d r0 = com.fasterxml.jackson.databind.d.FAIL_ON_NULL_FOR_PRIMITIVES
            boolean r1 = r6.Z(r0)
            if (r1 == 0) goto L_0x002b
            r1 = 0
        L_0x0015:
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L_0x001e
            java.lang.String r7 = "empty String (\"\")"
            goto L_0x0028
        L_0x001e:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r7
            java.lang.String r7 = "String \"%s\""
            java.lang.String r7 = java.lang.String.format(r7, r3)
        L_0x0028:
            r5._reportFailedNullCoerce(r6, r1, r0, r7)
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.StdDeserializer._verifyNullForPrimitiveCoercion(com.fasterxml.jackson.databind.DeserializationContext, java.lang.String):void");
    }

    /* access modifiers changed from: protected */
    public final void _verifyNullForScalarCoercion(DeserializationContext deserializationContext, String str) throws JsonMappingException {
        String str2;
        com.fasterxml.jackson.databind.j jVar = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS;
        if (!deserializationContext.a0(jVar)) {
            if (str.isEmpty()) {
                str2 = "empty String (\"\")";
            } else {
                str2 = String.format("String \"%s\"", new Object[]{str});
            }
            _reportFailedNullCoerce(deserializationContext, true, jVar, str2);
        }
    }

    /* access modifiers changed from: protected */
    public void _verifyNumberForScalarCoercion(DeserializationContext deserializationContext, JsonParser jsonParser) throws IOException {
        com.fasterxml.jackson.databind.j jVar = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS;
        if (!deserializationContext.a0(jVar)) {
            deserializationContext.k0(this, "Cannot coerce Number (%s) %s (enable `%s.%s` to allow)", jsonParser.X0(), _coercedTypeDesc(), jVar.getClass().getSimpleName(), jVar.name());
        }
    }

    /* access modifiers changed from: protected */
    public void _verifyStringForScalarCoercion(DeserializationContext deserializationContext, String str) throws JsonMappingException {
        com.fasterxml.jackson.databind.j jVar = com.fasterxml.jackson.databind.j.ALLOW_COERCION_OF_SCALARS;
        if (!deserializationContext.a0(jVar)) {
            deserializationContext.k0(this, "Cannot coerce String \"%s\" %s (enable `%s.%s` to allow)", str, _coercedTypeDesc(), jVar.getClass().getSimpleName(), jVar.name());
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        return cVar.c(jsonParser, deserializationContext);
    }

    public Class<?> m() {
        return this.f9880a;
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.deser.i q(DeserializationContext deserializationContext, c cVar, f<?> fVar) throws JsonMappingException {
        c0 r10 = r(deserializationContext, cVar);
        if (r10 == c0.SKIP) {
            return j.e();
        }
        com.fasterxml.jackson.databind.deser.i _findNullProvider = _findNullProvider(deserializationContext, cVar, r10, fVar);
        if (_findNullProvider != null) {
            return _findNullProvider;
        }
        return fVar;
    }

    /* access modifiers changed from: protected */
    public c0 r(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        if (cVar != null) {
            return cVar.getMetadata().b();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> s(DeserializationContext deserializationContext, c cVar, f<?> fVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.introspect.d a10;
        Object h10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (!_neitherNull(z10, cVar) || (a10 = cVar.a()) == null || (h10 = z10.h(a10)) == null) {
            return fVar;
        }
        com.fasterxml.jackson.databind.util.h<Object, Object> c10 = deserializationContext.c(cVar.a(), h10);
        JavaType a11 = c10.a(deserializationContext.e());
        f<Object> fVar2 = fVar;
        if (fVar == null) {
            fVar2 = deserializationContext.s(a11, cVar);
        }
        return new StdDelegatingDeserializer(c10, a11, fVar2);
    }

    /* access modifiers changed from: protected */
    public f<Object> t(DeserializationContext deserializationContext, JavaType javaType, c cVar) throws JsonMappingException {
        return deserializationContext.s(javaType, cVar);
    }

    /* access modifiers changed from: protected */
    public Boolean u(DeserializationContext deserializationContext, c cVar, Class<?> cls, JsonFormat.a aVar) {
        JsonFormat.Value v10 = v(deserializationContext, cVar, cls);
        if (v10 != null) {
            return v10.b(aVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public JsonFormat.Value v(DeserializationContext deserializationContext, c cVar, Class<?> cls) {
        if (cVar != null) {
            return cVar.c(deserializationContext.d(), cls);
        }
        return deserializationContext.E(cls);
    }

    /* access modifiers changed from: protected */
    public final com.fasterxml.jackson.databind.deser.i w(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, m mVar) throws JsonMappingException {
        if (settableBeanProperty != null) {
            return _findNullProvider(deserializationContext, settableBeanProperty, mVar.d(), settableBeanProperty.r());
        }
        return null;
    }

    public JavaType x() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void y(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        deserializationContext.p0(this, h.END_ARRAY, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", m().getName());
    }

    /* access modifiers changed from: protected */
    public void z(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        if (obj == null) {
            obj = m();
        }
        if (!deserializationContext.R(jsonParser, this, obj, str)) {
            jsonParser.C1();
        }
    }

    protected StdDeserializer(JavaType javaType) {
        this.f9880a = javaType == null ? Object.class : javaType.p();
    }

    protected StdDeserializer(StdDeserializer<?> stdDeserializer) {
        this.f9880a = stdDeserializer.f9880a;
    }

    /* access modifiers changed from: protected */
    public Date _parseDate(String str, DeserializationContext deserializationContext) throws IOException {
        try {
            if (_isEmptyOrTextualNull(str)) {
                return (Date) b(deserializationContext);
            }
            return deserializationContext.e0(str);
        } catch (IllegalArgumentException e10) {
            return (Date) deserializationContext.W(this.f9880a, str, "not a valid representation (error: %s)", ClassUtil.k(e10));
        }
    }

    /* access modifiers changed from: protected */
    public final double _parseDoublePrimitive(DeserializationContext deserializationContext, String str) throws IOException {
        char charAt = str.charAt(0);
        if (charAt != '-') {
            if (charAt != 'I') {
                if (charAt == 'N' && _isNaN(str)) {
                    return Double.NaN;
                }
            } else if (_isPosInf(str)) {
                return Double.POSITIVE_INFINITY;
            }
        } else if (_isNegInf(str)) {
            return Double.NEGATIVE_INFINITY;
        }
        try {
            return C(str);
        } catch (IllegalArgumentException unused) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, str, "not a valid double value (as String to convert)", new Object[0])).doubleValue();
        }
    }

    /* access modifiers changed from: protected */
    public final float _parseFloatPrimitive(DeserializationContext deserializationContext, String str) throws IOException {
        char charAt = str.charAt(0);
        if (charAt != '-') {
            if (charAt != 'I') {
                if (charAt == 'N' && _isNaN(str)) {
                    return Float.NaN;
                }
            } else if (_isPosInf(str)) {
                return Float.POSITIVE_INFINITY;
            }
        } else if (_isNegInf(str)) {
            return Float.NEGATIVE_INFINITY;
        }
        try {
            return Float.parseFloat(str);
        } catch (IllegalArgumentException unused) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, str, "not a valid float value", new Object[0])).floatValue();
        }
    }

    /* access modifiers changed from: protected */
    public final int _parseIntPrimitive(DeserializationContext deserializationContext, String str) throws IOException {
        try {
            if (str.length() <= 9) {
                return NumberInput.i(str);
            }
            long parseLong = Long.parseLong(str);
            if (!_intOverflow(parseLong)) {
                return (int) parseLong;
            }
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE)).intValue();
        } catch (IllegalArgumentException unused) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, str, "not a valid int value", new Object[0])).intValue();
        }
    }

    /* access modifiers changed from: protected */
    public final long _parseLongPrimitive(DeserializationContext deserializationContext, String str) throws IOException {
        try {
            return NumberInput.k(str);
        } catch (IllegalArgumentException unused) {
            return _nonNullNumber((Number) deserializationContext.W(this.f9880a, str, "not a valid long value", new Object[0])).longValue();
        }
    }
}
