package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.j;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.io.IOException;
import r6.a;

@a
public final class StringArrayDeserializer extends StdDeserializer<String[]> implements b {

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f9911h = new String[0];

    /* renamed from: i  reason: collision with root package name */
    public static final StringArrayDeserializer f9912i = new StringArrayDeserializer();
    private static final long serialVersionUID = 2;

    /* renamed from: d  reason: collision with root package name */
    protected f<String> f9913d;

    /* renamed from: e  reason: collision with root package name */
    protected final i f9914e;

    /* renamed from: f  reason: collision with root package name */
    protected final Boolean f9915f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f9916g;

    public StringArrayDeserializer() {
        this((f<?>) null, (i) null, (Boolean) null);
    }

    private final String[] F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        String str;
        Boolean bool = this.f9915f;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (jsonParser.l1(h.VALUE_NULL)) {
                str = (String) this.f9914e.b(deserializationContext);
            } else {
                str = _parseString(jsonParser, deserializationContext);
            }
            return new String[]{str};
        } else if (!jsonParser.l1(h.VALUE_STRING) || !deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) || jsonParser.X0().length() != 0) {
            return (String[]) deserializationContext.P(this.f9880a, jsonParser);
        } else {
            return null;
        }
    }

    /* renamed from: D */
    public String[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.o1()) {
            return F(jsonParser, deserializationContext);
        }
        if (this.f9913d != null) {
            return _deserializeCustom(jsonParser, deserializationContext, (String[]) null);
        }
        ObjectBuffer c02 = deserializationContext.c0();
        Object[] g10 = c02.g();
        int i10 = 0;
        while (true) {
            try {
                String s12 = jsonParser.s1();
                if (s12 == null) {
                    h W = jsonParser.W();
                    if (W == h.END_ARRAY) {
                        String[] strArr = (String[]) c02.e(g10, i10, String.class);
                        deserializationContext.r0(c02);
                        return strArr;
                    } else if (W != h.VALUE_NULL) {
                        s12 = _parseString(jsonParser, deserializationContext);
                    } else if (!this.f9916g) {
                        s12 = (String) this.f9914e.b(deserializationContext);
                    }
                }
                if (i10 >= g10.length) {
                    g10 = c02.a(g10);
                    i10 = 0;
                }
                int i11 = i10 + 1;
                try {
                    g10[i10] = s12;
                    i10 = i11;
                } catch (Exception e10) {
                    e = e10;
                    i10 = i11;
                    throw JsonMappingException.o(e, g10, c02.b() + i10);
                }
            } catch (Exception e11) {
                e = e11;
                throw JsonMappingException.o(e, g10, c02.b() + i10);
            }
        }
    }

    /* renamed from: E */
    public String[] e(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws IOException {
        if (!jsonParser.o1()) {
            String[] F = F(jsonParser, deserializationContext);
            if (F == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[(F.length + length)];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(F, 0, strArr2, length, F.length);
            return strArr2;
        } else if (this.f9913d != null) {
            return _deserializeCustom(jsonParser, deserializationContext, strArr);
        } else {
            ObjectBuffer c02 = deserializationContext.c0();
            int length2 = strArr.length;
            Object[] h10 = c02.h(strArr, length2);
            while (true) {
                try {
                    String s12 = jsonParser.s1();
                    if (s12 == null) {
                        h W = jsonParser.W();
                        if (W == h.END_ARRAY) {
                            String[] strArr3 = (String[]) c02.e(h10, length2, String.class);
                            deserializationContext.r0(c02);
                            return strArr3;
                        } else if (W != h.VALUE_NULL) {
                            s12 = _parseString(jsonParser, deserializationContext);
                        } else if (this.f9916g) {
                            return f9911h;
                        } else {
                            s12 = (String) this.f9914e.b(deserializationContext);
                        }
                    }
                    if (length2 >= h10.length) {
                        h10 = c02.a(h10);
                        length2 = 0;
                    }
                    int i10 = length2 + 1;
                    try {
                        h10[length2] = s12;
                        length2 = i10;
                    } catch (Exception e10) {
                        e = e10;
                        length2 = i10;
                        throw JsonMappingException.o(e, h10, c02.b() + length2);
                    }
                } catch (Exception e11) {
                    e = e11;
                    throw JsonMappingException.o(e, h10, c02.b() + length2);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public final String[] _deserializeCustom(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws IOException {
        Object[] objArr;
        int i10;
        String str;
        Class<String> cls = String.class;
        ObjectBuffer c02 = deserializationContext.c0();
        if (strArr == null) {
            objArr = c02.g();
            i10 = 0;
        } else {
            i10 = strArr.length;
            objArr = c02.h(strArr, i10);
        }
        f<String> fVar = this.f9913d;
        while (true) {
            try {
                if (jsonParser.s1() == null) {
                    h W = jsonParser.W();
                    if (W == h.END_ARRAY) {
                        String[] strArr2 = (String[]) c02.e(objArr, i10, cls);
                        deserializationContext.r0(c02);
                        return strArr2;
                    } else if (W != h.VALUE_NULL) {
                        str = fVar.d(jsonParser, deserializationContext);
                    } else if (!this.f9916g) {
                        str = (String) this.f9914e.b(deserializationContext);
                    }
                } else {
                    str = fVar.d(jsonParser, deserializationContext);
                }
                if (i10 >= objArr.length) {
                    objArr = c02.a(objArr);
                    i10 = 0;
                }
                int i11 = i10 + 1;
                try {
                    objArr[i10] = str;
                    i10 = i11;
                } catch (Exception e10) {
                    e = e10;
                    i10 = i11;
                    throw JsonMappingException.o(e, cls, i10);
                }
            } catch (Exception e11) {
                e = e11;
                throw JsonMappingException.o(e, cls, i10);
            }
        }
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        f fVar;
        f s10 = s(deserializationContext, cVar, this.f9913d);
        JavaType o10 = deserializationContext.o(String.class);
        if (s10 == null) {
            fVar = deserializationContext.s(o10, cVar);
        } else {
            fVar = deserializationContext.O(s10, cVar, o10);
        }
        Boolean u10 = u(deserializationContext, cVar, String[].class, JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        i q10 = q(deserializationContext, cVar, fVar);
        if (fVar != null && A(fVar)) {
            fVar = null;
        }
        if (this.f9913d == fVar && this.f9915f == u10 && this.f9914e == q10) {
            return this;
        }
        return new StringArrayDeserializer(fVar, q10, u10);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        return cVar.d(jsonParser, deserializationContext);
    }

    public com.fasterxml.jackson.databind.util.a h() {
        return com.fasterxml.jackson.databind.util.a.CONSTANT;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return f9911h;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    protected StringArrayDeserializer(f<?> fVar, i iVar, Boolean bool) {
        super((Class<?>) String[].class);
        this.f9913d = fVar;
        this.f9914e = iVar;
        this.f9915f = bool;
        this.f9916g = j.c(iVar);
    }
}
