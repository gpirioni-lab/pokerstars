package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public final class CollectionType extends CollectionLikeType {
    private static final long serialVersionUID = 1;

    private CollectionType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, javaType2, obj, obj2, z10);
    }

    public static CollectionType c0(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2) {
        return new CollectionType(cls, cVar, javaType, javaTypeArr, javaType2, (Object) null, (Object) null, false);
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new CollectionType(cls, cVar, javaType, javaTypeArr, this.f10470l, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType O(JavaType javaType) {
        if (this.f10470l == javaType) {
            return this;
        }
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, javaType, this.f9409c, this.f9410d, this.f9411e);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return new CollectionType(cls, this.f10482h, this.f10480f, this.f10481g, this.f10470l, (Object) null, (Object) null, this.f9411e);
    }

    /* renamed from: d0 */
    public CollectionType X(Object obj) {
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.T(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: e0 */
    public CollectionType Y(Object obj) {
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.U(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: f0 */
    public CollectionType Z() {
        if (this.f9411e) {
            return this;
        }
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l.S(), this.f9409c, this.f9410d, true);
    }

    /* renamed from: g0 */
    public CollectionType a0(Object obj) {
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: h0 */
    public CollectionType b0(Object obj) {
        return new CollectionType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10470l, obj, this.f9410d, this.f9411e);
    }

    public String toString() {
        return "[collection type; class " + this.f9407a.getName() + ", contains " + this.f10470l + "]";
    }
}
