package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class ReferenceType extends SimpleType {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected final JavaType f10475l;

    /* renamed from: m  reason: collision with root package name */
    protected final JavaType f10476m;

    /* JADX WARNING: type inference failed for: r16v0, types: [com.fasterxml.jackson.databind.JavaType] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected ReferenceType(java.lang.Class<?> r11, com.fasterxml.jackson.databind.type.c r12, com.fasterxml.jackson.databind.JavaType r13, com.fasterxml.jackson.databind.JavaType[] r14, com.fasterxml.jackson.databind.JavaType r15, com.fasterxml.jackson.databind.JavaType r16, java.lang.Object r17, java.lang.Object r18, boolean r19) {
        /*
            r10 = this;
            r9 = r10
            int r5 = r15.hashCode()
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r17
            r7 = r18
            r8 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = r15
            r9.f10475l = r0
            if (r16 != 0) goto L_0x001a
            r0 = r9
            goto L_0x001c
        L_0x001a:
            r0 = r16
        L_0x001c:
            r9.f10476m = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.type.ReferenceType.<init>(java.lang.Class, com.fasterxml.jackson.databind.type.c, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.JavaType[], com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.JavaType, java.lang.Object, java.lang.Object, boolean):void");
    }

    public static ReferenceType b0(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2) {
        return new ReferenceType(cls, cVar, javaType, javaTypeArr, javaType2, (JavaType) null, (Object) null, (Object) null, false);
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new ReferenceType(cls, this.f10482h, javaType, javaTypeArr, this.f10475l, this.f10476m, this.f9409c, this.f9410d, this.f9411e);
    }

    public JavaType O(JavaType javaType) {
        if (this.f10475l == javaType) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, javaType, this.f10476m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* access modifiers changed from: protected */
    public String V() {
        return this.f9407a.getName() + '<' + this.f10475l.c() + '>';
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return new ReferenceType(cls, this.f10482h, this.f10480f, this.f10481g, this.f10475l, this.f10476m, this.f9409c, this.f9410d, this.f9411e);
    }

    public boolean b() {
        return true;
    }

    /* renamed from: c0 */
    public ReferenceType P(Object obj) {
        if (obj == this.f10475l.s()) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10475l.T(obj), this.f10476m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: d0 */
    public ReferenceType X(Object obj) {
        if (obj == this.f10475l.t()) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10475l.U(obj), this.f10476m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: e0 */
    public ReferenceType Y() {
        if (this.f9411e) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10475l.S(), this.f10476m, this.f9409c, this.f9410d, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        ReferenceType referenceType = (ReferenceType) obj;
        if (referenceType.f9407a != this.f9407a) {
            return false;
        }
        return this.f10475l.equals(referenceType.f10475l);
    }

    /* renamed from: f0 */
    public ReferenceType Z(Object obj) {
        if (obj == this.f9410d) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10475l, this.f10476m, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: g0 */
    public ReferenceType a0(Object obj) {
        if (obj == this.f9409c) {
            return this;
        }
        return new ReferenceType(this.f9407a, this.f10482h, this.f10480f, this.f10481g, this.f10475l, this.f10476m, obj, this.f9410d, this.f9411e);
    }

    public JavaType k() {
        return this.f10475l;
    }

    public StringBuilder m(StringBuilder sb2) {
        TypeBase._classSignature(this.f9407a, sb2, false);
        sb2.append('<');
        StringBuilder m10 = this.f10475l.m(sb2);
        m10.append(">;");
        return m10;
    }

    /* renamed from: q */
    public JavaType a() {
        return this.f10475l;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[reference type, class ");
        sb2.append(V());
        sb2.append('<');
        sb2.append(this.f10475l);
        sb2.append('>');
        sb2.append(']');
        return sb2.toString();
    }

    public boolean u() {
        return true;
    }
}
