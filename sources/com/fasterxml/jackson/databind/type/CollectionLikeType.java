package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.Collection;

public class CollectionLikeType extends TypeBase {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected final JavaType f10470l;

    protected CollectionLikeType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, javaType2.hashCode(), obj, obj2, z10);
        this.f10470l = javaType2;
    }

    public boolean A() {
        return true;
    }

    public boolean C() {
        return true;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new CollectionLikeType(cls, cVar, javaType, javaTypeArr, this.f10470l, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType O(JavaType javaType) {
        if (this.f10470l == javaType) {
            return this;
        }
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, javaType, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType R(JavaType javaType) {
        JavaType R;
        JavaType R2 = super.R(javaType);
        JavaType k10 = javaType.k();
        if (k10 == null || (R = this.f10470l.R(k10)) == this.f10470l) {
            return R2;
        }
        return R2.O(R);
    }

    /* access modifiers changed from: protected */
    public String V() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9407a.getName());
        if (this.f10470l != null) {
            sb2.append('<');
            sb2.append(this.f10470l.c());
            sb2.append('>');
        }
        return sb2.toString();
    }

    public boolean W() {
        return Collection.class.isAssignableFrom(this.f9407a);
    }

    /* renamed from: X */
    public CollectionLikeType P(Object obj) {
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.T(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: Y */
    public CollectionLikeType Q(Object obj) {
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.U(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: Z */
    public CollectionLikeType S() {
        if (this.f9411e) {
            return this;
        }
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.S(), this.f9409c, this.f9410d, true);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return new CollectionLikeType(cls, this.f10482h, this.f10480f, this.f10481g, this.f10470l, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: a0 */
    public CollectionLikeType T(Object obj) {
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: b0 */
    public CollectionLikeType U(Object obj) {
        return new CollectionLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l, obj, this.f9410d, this.f9411e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        CollectionLikeType collectionLikeType = (CollectionLikeType) obj;
        if (this.f9407a != collectionLikeType.f9407a || !this.f10470l.equals(collectionLikeType.f10470l)) {
            return false;
        }
        return true;
    }

    public JavaType k() {
        return this.f10470l;
    }

    public StringBuilder m(StringBuilder sb2) {
        TypeBase._classSignature(this.f9407a, sb2, false);
        sb2.append('<');
        this.f10470l.m(sb2);
        sb2.append(">;");
        return sb2;
    }

    public String toString() {
        return "[collection-like type; class " + this.f9407a.getName() + ", contains " + this.f10470l + "]";
    }

    public boolean w() {
        return super.w() || this.f10470l.w();
    }
}
