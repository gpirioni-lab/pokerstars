package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public final class MapType extends MapLikeType {
    private static final long serialVersionUID = 1;

    private MapType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, javaType2, javaType3, obj, obj2, z10);
    }

    public static MapType e0(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3) {
        return new MapType(cls, cVar, javaType, javaTypeArr, javaType2, javaType3, (Object) null, (Object) null, false);
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new MapType(cls, cVar, javaType, javaTypeArr, this.f10471l, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType O(JavaType javaType) {
        if (this.f10472m == javaType) {
            return this;
        }
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, javaType, this.f9409c, this.f9410d, this.f9411e);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return new MapType(cls, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: f0 */
    public MapType X(Object obj) {
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m.T(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: g0 */
    public MapType Y(Object obj) {
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m.U(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: h0 */
    public MapType Z(JavaType javaType) {
        if (javaType == this.f10471l) {
            return this;
        }
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, javaType, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: i0 */
    public MapType a0(Object obj) {
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l.U(obj), this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: j0 */
    public MapType b0() {
        if (this.f9411e) {
            return this;
        }
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l.S(), this.f10472m.S(), this.f9409c, this.f9410d, true);
    }

    /* renamed from: k0 */
    public MapType c0(Object obj) {
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: l0 */
    public MapType d0(Object obj) {
        return new MapType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, obj, this.f9410d, this.f9411e);
    }

    public String toString() {
        return "[map type; class " + this.f9407a.getName() + ", " + this.f10471l + " -> " + this.f10472m + "]";
    }
}
