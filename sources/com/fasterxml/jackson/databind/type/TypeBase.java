package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import q6.b;

public abstract class TypeBase extends JavaType implements g {

    /* renamed from: j  reason: collision with root package name */
    private static final c f10478j = c.h();

    /* renamed from: k  reason: collision with root package name */
    private static final JavaType[] f10479k = new JavaType[0];
    private static final long serialVersionUID = 1;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f10480f;

    /* renamed from: g  reason: collision with root package name */
    protected final JavaType[] f10481g;

    /* renamed from: h  reason: collision with root package name */
    protected final c f10482h;

    /* renamed from: i  reason: collision with root package name */
    volatile transient String f10483i;

    protected TypeBase(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, int i10, Object obj, Object obj2, boolean z10) {
        super(cls, i10, obj, obj2, z10);
        this.f10482h = cVar == null ? f10478j : cVar;
        this.f10480f = javaType;
        this.f10481g = javaTypeArr;
    }

    protected static JavaType _bogusSuperClass(Class<?> cls) {
        if (cls.getSuperclass() == null) {
            return null;
        }
        return TypeFactory.q();
    }

    protected static StringBuilder _classSignature(Class<?> cls, StringBuilder sb2, boolean z10) {
        if (!cls.isPrimitive()) {
            sb2.append(Matrix.MATRIX_TYPE_RANDOM_LT);
            String name = cls.getName();
            int length = name.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = name.charAt(i10);
                if (charAt == '.') {
                    charAt = '/';
                }
                sb2.append(charAt);
            }
            if (z10) {
                sb2.append(';');
            }
        } else if (cls == Boolean.TYPE) {
            sb2.append(Matrix.MATRIX_TYPE_ZERO);
        } else if (cls == Byte.TYPE) {
            sb2.append('B');
        } else if (cls == Short.TYPE) {
            sb2.append('S');
        } else if (cls == Character.TYPE) {
            sb2.append('C');
        } else if (cls == Integer.TYPE) {
            sb2.append('I');
        } else if (cls == Long.TYPE) {
            sb2.append('J');
        } else if (cls == Float.TYPE) {
            sb2.append('F');
        } else if (cls == Double.TYPE) {
            sb2.append('D');
        } else if (cls == Void.TYPE) {
            sb2.append('V');
        } else {
            throw new IllegalStateException("Unrecognized primitive type: " + cls.getName());
        }
        return sb2;
    }

    /* access modifiers changed from: protected */
    public String V() {
        return this.f9407a.getName();
    }

    public String c() {
        String str = this.f10483i;
        if (str == null) {
            return V();
        }
        return str;
    }

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b bVar = new b(this, h.VALUE_STRING);
        typeSerializer.g(jsonGenerator, bVar);
        e(jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, bVar);
    }

    public void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        jsonGenerator.B1(c());
    }

    public JavaType f(int i10) {
        return this.f10482h.j(i10);
    }

    public int g() {
        return this.f10482h.n();
    }

    public final JavaType i(Class<?> cls) {
        JavaType i10;
        JavaType[] javaTypeArr;
        if (cls == this.f9407a) {
            return this;
        }
        if (cls.isInterface() && (javaTypeArr = this.f10481g) != null) {
            int length = javaTypeArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                JavaType i12 = this.f10481g[i11].i(cls);
                if (i12 != null) {
                    return i12;
                }
            }
        }
        JavaType javaType = this.f10480f;
        if (javaType == null || (i10 = javaType.i(cls)) == null) {
            return null;
        }
        return i10;
    }

    public c j() {
        return this.f10482h;
    }

    public List<JavaType> n() {
        JavaType[] javaTypeArr = this.f10481g;
        if (javaTypeArr == null) {
            return Collections.emptyList();
        }
        int length = javaTypeArr.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        if (length != 1) {
            return Arrays.asList(javaTypeArr);
        }
        return Collections.singletonList(javaTypeArr[0]);
    }

    public JavaType r() {
        return this.f10480f;
    }
}
