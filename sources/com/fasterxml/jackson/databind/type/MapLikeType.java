package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.Map;

public class MapLikeType extends TypeBase {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected final JavaType f10471l;

    /* renamed from: m  reason: collision with root package name */
    protected final JavaType f10472m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected MapLikeType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3, Object obj, Object obj2, boolean z10) {
        super(cls, cVar, javaType, javaTypeArr, javaType2.hashCode() ^ javaType3.hashCode(), obj, obj2, z10);
        this.f10471l = javaType2;
        this.f10472m = javaType3;
    }

    public boolean C() {
        return true;
    }

    public boolean H() {
        return true;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new MapLikeType(cls, cVar, javaType, javaTypeArr, this.f10471l, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType O(JavaType javaType) {
        if (this.f10472m == javaType) {
            return this;
        }
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, javaType, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType R(JavaType javaType) {
        JavaType R;
        JavaType R2;
        JavaType R3 = super.R(javaType);
        JavaType o10 = javaType.o();
        if (!(!(R3 instanceof MapLikeType) || o10 == null || (R2 = this.f10471l.R(o10)) == this.f10471l)) {
            R3 = ((MapLikeType) R3).Z(R2);
        }
        JavaType k10 = javaType.k();
        if (k10 == null || (R = this.f10472m.R(k10)) == this.f10472m) {
            return R3;
        }
        return R3.O(R);
    }

    /* access modifiers changed from: protected */
    public String V() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9407a.getName());
        if (this.f10471l != null) {
            sb2.append('<');
            sb2.append(this.f10471l.c());
            sb2.append(',');
            sb2.append(this.f10472m.c());
            sb2.append('>');
        }
        return sb2.toString();
    }

    public boolean W() {
        return Map.class.isAssignableFrom(this.f9407a);
    }

    /* renamed from: X */
    public MapLikeType P(Object obj) {
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m.T(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: Y */
    public MapLikeType Q(Object obj) {
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m.U(obj), this.f9409c, this.f9410d, this.f9411e);
    }

    public MapLikeType Z(JavaType javaType) {
        if (javaType == this.f10471l) {
            return this;
        }
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, javaType, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return new MapLikeType(cls, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    public MapLikeType a0(Object obj) {
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l.U(obj), this.f10472m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: b0 */
    public MapLikeType S() {
        if (this.f9411e) {
            return this;
        }
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m.S(), this.f9409c, this.f9410d, true);
    }

    /* renamed from: c0 */
    public MapLikeType T(Object obj) {
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: d0 */
    public MapLikeType U(Object obj) {
        return new MapLikeType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10471l, this.f10472m, obj, this.f9410d, this.f9411e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        MapLikeType mapLikeType = (MapLikeType) obj;
        if (this.f9407a != mapLikeType.f9407a || !this.f10471l.equals(mapLikeType.f10471l) || !this.f10472m.equals(mapLikeType.f10472m)) {
            return false;
        }
        return true;
    }

    public JavaType k() {
        return this.f10472m;
    }

    public StringBuilder m(StringBuilder sb2) {
        TypeBase._classSignature(this.f9407a, sb2, false);
        sb2.append('<');
        this.f10471l.m(sb2);
        this.f10472m.m(sb2);
        sb2.append(">;");
        return sb2;
    }

    public JavaType o() {
        return this.f10471l;
    }

    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", new Object[]{this.f9407a.getName(), this.f10471l, this.f10472m});
    }

    public boolean w() {
        if (super.w() || this.f10472m.w() || this.f10471l.w()) {
            return true;
        }
        return false;
    }
}
