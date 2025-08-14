package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.io.IOException;
import java.lang.reflect.Array;
import r6.a;

@a
public class j extends e<Object[]> implements b {

    /* renamed from: l  reason: collision with root package name */
    protected static final Object[] f9940l = new Object[0];
    private static final long serialVersionUID = 1;

    /* renamed from: h  reason: collision with root package name */
    protected final boolean f9941h;

    /* renamed from: i  reason: collision with root package name */
    protected final Class<?> f9942i;

    /* renamed from: j  reason: collision with root package name */
    protected f<Object> f9943j;

    /* renamed from: k  reason: collision with root package name */
    protected final c f9944k;

    public j(JavaType javaType, f<Object> fVar, c cVar) {
        super(javaType, (i) null, (Boolean) null);
        Class<?> p10 = javaType.k().p();
        this.f9942i = p10;
        this.f9941h = p10 == Object.class;
        this.f9943j = fVar;
        this.f9944k = cVar;
    }

    public f<Object> D() {
        return this.f9943j;
    }

    /* renamed from: G */
    public Object[] d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object[] objArr;
        Object obj;
        if (!jsonParser.o1()) {
            return K(jsonParser, deserializationContext);
        }
        ObjectBuffer c02 = deserializationContext.c0();
        Object[] g10 = c02.g();
        c cVar = this.f9944k;
        int i10 = 0;
        while (true) {
            try {
                h t12 = jsonParser.t1();
                if (t12 == h.END_ARRAY) {
                    break;
                }
                if (t12 == h.VALUE_NULL) {
                    if (!this.f9931g) {
                        obj = this.f9929e.b(deserializationContext);
                    }
                } else if (cVar == null) {
                    obj = this.f9943j.d(jsonParser, deserializationContext);
                } else {
                    obj = this.f9943j.f(jsonParser, deserializationContext, cVar);
                }
                if (i10 >= g10.length) {
                    g10 = c02.a(g10);
                    i10 = 0;
                }
                int i11 = i10 + 1;
                try {
                    g10[i10] = obj;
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
        if (this.f9941h) {
            objArr = c02.d(g10, i10);
        } else {
            objArr = c02.e(g10, i10, this.f9942i);
        }
        deserializationContext.r0(c02);
        return objArr;
    }

    /* renamed from: H */
    public Object[] e(JsonParser jsonParser, DeserializationContext deserializationContext, Object[] objArr) throws IOException {
        Object[] objArr2;
        Object obj;
        if (!jsonParser.o1()) {
            Object[] K = K(jsonParser, deserializationContext);
            if (K == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr3 = new Object[(K.length + length)];
            System.arraycopy(objArr, 0, objArr3, 0, length);
            System.arraycopy(K, 0, objArr3, length, K.length);
            return objArr3;
        }
        ObjectBuffer c02 = deserializationContext.c0();
        int length2 = objArr.length;
        Object[] h10 = c02.h(objArr, length2);
        c cVar = this.f9944k;
        while (true) {
            try {
                h t12 = jsonParser.t1();
                if (t12 == h.END_ARRAY) {
                    break;
                }
                if (t12 == h.VALUE_NULL) {
                    if (!this.f9931g) {
                        obj = this.f9929e.b(deserializationContext);
                    }
                } else if (cVar == null) {
                    obj = this.f9943j.d(jsonParser, deserializationContext);
                } else {
                    obj = this.f9943j.f(jsonParser, deserializationContext, cVar);
                }
                if (length2 >= h10.length) {
                    h10 = c02.a(h10);
                    length2 = 0;
                }
                int i10 = length2 + 1;
                try {
                    h10[length2] = obj;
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
        if (this.f9941h) {
            objArr2 = c02.d(h10, length2);
        } else {
            objArr2 = c02.e(h10, length2, this.f9942i);
        }
        deserializationContext.r0(c02);
        return objArr2;
    }

    /* access modifiers changed from: protected */
    public Byte[] I(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        byte[] A = jsonParser.A(deserializationContext.B());
        Byte[] bArr = new Byte[A.length];
        int length = A.length;
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = Byte.valueOf(A[i10]);
        }
        return bArr;
    }

    /* renamed from: J */
    public Object[] f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return (Object[]) cVar.d(jsonParser, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public Object[] K(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        Object obj;
        Object[] objArr;
        h hVar = h.VALUE_STRING;
        if (jsonParser.l1(hVar) && deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.X0().length() == 0) {
            return null;
        }
        Boolean bool = this.f9930f;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (jsonParser.W() != h.VALUE_NULL) {
                c cVar = this.f9944k;
                if (cVar == null) {
                    obj = this.f9943j.d(jsonParser, deserializationContext);
                } else {
                    obj = this.f9943j.f(jsonParser, deserializationContext, cVar);
                }
            } else if (this.f9931g) {
                return f9940l;
            } else {
                obj = this.f9929e.b(deserializationContext);
            }
            if (this.f9941h) {
                objArr = new Object[1];
            } else {
                objArr = (Object[]) Array.newInstance(this.f9942i, 1);
            }
            objArr[0] = obj;
            return objArr;
        } else if (jsonParser.W() == hVar && this.f9942i == Byte.class) {
            return I(jsonParser, deserializationContext);
        } else {
            return (Object[]) deserializationContext.P(this.f9928d.p(), jsonParser);
        }
    }

    public j L(c cVar, f<?> fVar, i iVar, Boolean bool) {
        if (bool == this.f9930f && iVar == this.f9929e && fVar == this.f9943j && cVar == this.f9944k) {
            return this;
        }
        return new j(this, fVar, cVar, iVar, bool);
    }

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        f fVar;
        f fVar2 = this.f9943j;
        Boolean u10 = u(deserializationContext, cVar, this.f9928d.p(), JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        f s10 = s(deserializationContext, cVar, fVar2);
        JavaType k10 = this.f9928d.k();
        if (s10 == null) {
            fVar = deserializationContext.s(k10, cVar);
        } else {
            fVar = deserializationContext.O(s10, cVar, k10);
        }
        c cVar2 = this.f9944k;
        if (cVar2 != null) {
            cVar2 = cVar2.g(cVar);
        }
        return L(cVar2, fVar, q(deserializationContext, cVar, fVar), u10);
    }

    public com.fasterxml.jackson.databind.util.a h() {
        return com.fasterxml.jackson.databind.util.a.CONSTANT;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return f9940l;
    }

    public boolean n() {
        return this.f9943j == null && this.f9944k == null;
    }

    protected j(j jVar, f<Object> fVar, c cVar, i iVar, Boolean bool) {
        super((e<?>) jVar, iVar, bool);
        this.f9942i = jVar.f9942i;
        this.f9941h = jVar.f9941h;
        this.f9943j = fVar;
        this.f9944k = cVar;
    }
}
