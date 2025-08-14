package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.ser.i;

public class h extends i {

    /* renamed from: j  reason: collision with root package name */
    private static final c f10448j = new c.a();
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final TypeSerializer f10449d;

    /* renamed from: e  reason: collision with root package name */
    protected final c f10450e;

    /* renamed from: f  reason: collision with root package name */
    protected Object f10451f;

    /* renamed from: g  reason: collision with root package name */
    protected Object f10452g;

    /* renamed from: h  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.h<Object> f10453h;

    /* renamed from: i  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.h<Object> f10454i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(com.fasterxml.jackson.databind.jsontype.TypeSerializer r2, com.fasterxml.jackson.databind.c r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            com.fasterxml.jackson.databind.m r0 = com.fasterxml.jackson.databind.m.f10173j
            goto L_0x0009
        L_0x0005:
            com.fasterxml.jackson.databind.m r0 = r3.getMetadata()
        L_0x0009:
            r1.<init>((com.fasterxml.jackson.databind.m) r0)
            r1.f10449d = r2
            if (r3 != 0) goto L_0x0012
            com.fasterxml.jackson.databind.c r3 = f10448j
        L_0x0012:
            r1.f10450e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.h.<init>(com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.c):void");
    }

    public d a() {
        return this.f10450e.a();
    }

    public n d() {
        return new n(getName());
    }

    public void f(Object obj, Object obj2, com.fasterxml.jackson.databind.h<Object> hVar, com.fasterxml.jackson.databind.h<Object> hVar2) {
        this.f10451f = obj;
        this.f10452g = obj2;
        this.f10453h = hVar;
        this.f10454i = hVar2;
    }

    public String getName() {
        Object obj = this.f10451f;
        if (obj instanceof String) {
            return (String) obj;
        }
        return String.valueOf(obj);
    }

    public JavaType getType() {
        return this.f10450e.getType();
    }
}
