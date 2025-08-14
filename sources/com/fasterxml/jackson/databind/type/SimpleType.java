package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class SimpleType extends TypeBase {
    private static final long serialVersionUID = 1;

    protected SimpleType(Class<?> cls) {
        this(cls, c.h(), (JavaType) null, (JavaType[]) null);
    }

    public static SimpleType W(Class<?> cls) {
        return new SimpleType(cls, (c) null, (JavaType) null, (JavaType[]) null, (Object) null, (Object) null, false);
    }

    private static JavaType _buildSuperClass(Class<?> cls, c cVar) {
        if (cls == null) {
            return null;
        }
        if (cls == Object.class) {
            return TypeFactory.q();
        }
        return new SimpleType(cls, cVar, _buildSuperClass(cls.getSuperclass(), cVar), (JavaType[]) null, (Object) null, (Object) null, false);
    }

    public boolean C() {
        return false;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return null;
    }

    public JavaType O(JavaType javaType) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    public JavaType P(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    /* access modifiers changed from: protected */
    public String V() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9407a.getName());
        int n10 = this.f10482h.n();
        if (n10 > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < n10; i10++) {
                JavaType f10 = f(i10);
                if (i10 > 0) {
                    sb2.append(',');
                }
                sb2.append(f10.c());
            }
            sb2.append('>');
        }
        return sb2.toString();
    }

    /* renamed from: X */
    public SimpleType Q(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
    }

    /* renamed from: Y */
    public SimpleType S() {
        return this.f9411e ? this : new SimpleType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f9409c, this.f9410d, true);
    }

    /* renamed from: Z */
    public SimpleType T(Object obj) {
        if (this.f9410d == obj) {
            return this;
        }
        return new SimpleType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f9409c, obj, this.f9411e);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        Class<?> cls2 = this.f9407a;
        if (cls2 == cls) {
            return this;
        }
        if (!cls2.isAssignableFrom(cls)) {
            return new SimpleType(cls, this.f10482h, this, this.f10481g, this.f9409c, this.f9410d, this.f9411e);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        Class<?> cls3 = this.f9407a;
        if (superclass == cls3) {
            return new SimpleType(cls, this.f10482h, this, this.f10481g, this.f9409c, this.f9410d, this.f9411e);
        } else if (superclass == null || !cls3.isAssignableFrom(superclass)) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            int i10 = 0;
            while (i10 < length) {
                Class<?> cls4 = interfaces[i10];
                Class<?> cls5 = this.f9407a;
                if (cls4 == cls5) {
                    return new SimpleType(cls, this.f10482h, (JavaType) null, new JavaType[]{this}, this.f9409c, this.f9410d, this.f9411e);
                } else if (cls5.isAssignableFrom(cls4)) {
                    JavaType _narrow = _narrow(cls4);
                    return new SimpleType(cls, this.f10482h, (JavaType) null, new JavaType[]{_narrow}, this.f9409c, this.f9410d, this.f9411e);
                } else {
                    i10++;
                }
            }
            throw new IllegalArgumentException("Internal error: Cannot resolve sub-type for Class " + cls.getName() + " to " + this.f9407a.getName());
        } else {
            return new SimpleType(cls, this.f10482h, _narrow(superclass), (JavaType[]) null, this.f9409c, this.f9410d, this.f9411e);
        }
    }

    /* renamed from: a0 */
    public SimpleType U(Object obj) {
        if (obj == this.f9409c) {
            return this;
        }
        return new SimpleType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, obj, this.f9410d, this.f9411e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        SimpleType simpleType = (SimpleType) obj;
        if (simpleType.f9407a != this.f9407a) {
            return false;
        }
        return this.f10482h.equals(simpleType.f10482h);
    }

    public StringBuilder m(StringBuilder sb2) {
        TypeBase._classSignature(this.f9407a, sb2, false);
        int n10 = this.f10482h.n();
        if (n10 > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < n10; i10++) {
                sb2 = f(i10).m(sb2);
            }
            sb2.append('>');
        }
        sb2.append(';');
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[simple type, class ");
        sb2.append(V());
        sb2.append(']');
        return sb2.toString();
    }

    public boolean u() {
        return false;
    }

    protected SimpleType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        this(cls, cVar, javaType, javaTypeArr, (Object) null, (Object) null, false);
    }

    protected SimpleType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, 0, obj, obj2, z10);
    }

    protected SimpleType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, int i10, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, i10, obj, obj2, z10);
    }
}
