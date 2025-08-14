package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ExternalTypeHandler {

    /* renamed from: a  reason: collision with root package name */
    private final JavaType f9697a;

    /* renamed from: b  reason: collision with root package name */
    private final a[] f9698b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Object> f9699c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f9700d;

    /* renamed from: e  reason: collision with root package name */
    private final TokenBuffer[] f9701e;

    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final JavaType f9702a;

        /* renamed from: b  reason: collision with root package name */
        private final List<a> f9703b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final Map<String, Object> f9704c = new HashMap();

        protected Builder(JavaType javaType) {
            this.f9702a = javaType;
        }

        private void _addPropertyIndex(String str, Integer num) {
            Object obj = this.f9704c.get(str);
            if (obj == null) {
                this.f9704c.put(str, num);
            } else if (obj instanceof List) {
                ((List) obj).add(num);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(obj);
                linkedList.add(num);
                this.f9704c.put(str, linkedList);
            }
        }

        public void a(SettableBeanProperty settableBeanProperty, c cVar) {
            Integer valueOf = Integer.valueOf(this.f9703b.size());
            this.f9703b.add(new a(settableBeanProperty, cVar));
            _addPropertyIndex(settableBeanProperty.getName(), valueOf);
            _addPropertyIndex(cVar.i(), valueOf);
        }

        public ExternalTypeHandler b(BeanPropertyMap beanPropertyMap) {
            int size = this.f9703b.size();
            a[] aVarArr = new a[size];
            for (int i10 = 0; i10 < size; i10++) {
                a aVar = this.f9703b.get(i10);
                SettableBeanProperty d10 = beanPropertyMap.d(aVar.d());
                if (d10 != null) {
                    aVar.g(d10);
                }
                aVarArr[i10] = aVar;
            }
            return new ExternalTypeHandler(this.f9702a, aVarArr, this.f9704c, (String[]) null, (TokenBuffer[]) null);
        }
    }

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final SettableBeanProperty f9705a;

        /* renamed from: b  reason: collision with root package name */
        private final c f9706b;

        /* renamed from: c  reason: collision with root package name */
        private final String f9707c;

        /* renamed from: d  reason: collision with root package name */
        private SettableBeanProperty f9708d;

        public a(SettableBeanProperty settableBeanProperty, c cVar) {
            this.f9705a = settableBeanProperty;
            this.f9706b = cVar;
            this.f9707c = cVar.i();
        }

        public String a() {
            Class<?> h10 = this.f9706b.h();
            if (h10 == null) {
                return null;
            }
            return this.f9706b.j().e((Object) null, h10);
        }

        public SettableBeanProperty b() {
            return this.f9705a;
        }

        public SettableBeanProperty c() {
            return this.f9708d;
        }

        public String d() {
            return this.f9707c;
        }

        public boolean e() {
            return this.f9706b.h() != null;
        }

        public boolean f(String str) {
            return str.equals(this.f9707c);
        }

        public void g(SettableBeanProperty settableBeanProperty) {
            this.f9708d = settableBeanProperty;
        }
    }

    protected ExternalTypeHandler(JavaType javaType, a[] aVarArr, Map<String, Object> map, String[] strArr, TokenBuffer[] tokenBufferArr) {
        this.f9697a = javaType;
        this.f9698b = aVarArr;
        this.f9699c = map;
        this.f9700d = strArr;
        this.f9701e = tokenBufferArr;
    }

    private final boolean _handleTypePropertyValue(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj, String str2, int i10) throws IOException {
        boolean z10 = false;
        if (!this.f9698b[i10].f(str)) {
            return false;
        }
        if (!(obj == null || this.f9701e[i10] == null)) {
            z10 = true;
        }
        if (z10) {
            _deserializeAndSet(jsonParser, deserializationContext, obj, i10, str2);
            this.f9701e[i10] = null;
        } else {
            this.f9700d[i10] = str2;
        }
        return true;
    }

    public static Builder a(JavaType javaType) {
        return new Builder(javaType);
    }

    /* access modifiers changed from: protected */
    public final Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, int i10, String str) throws IOException {
        JsonParser K1 = this.f9701e[i10].K1(jsonParser);
        if (K1.t1() == h.VALUE_NULL) {
            return null;
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.w1();
        tokenBuffer.B1(str);
        tokenBuffer.O1(K1);
        tokenBuffer.Z0();
        JsonParser K12 = tokenBuffer.K1(jsonParser);
        K12.t1();
        return this.f9698b[i10].b().h(K12, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public final void _deserializeAndSet(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, int i10, String str) throws IOException {
        JsonParser K1 = this.f9701e[i10].K1(jsonParser);
        if (K1.t1() == h.VALUE_NULL) {
            this.f9698b[i10].b().y(obj, (Object) null);
            return;
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.w1();
        tokenBuffer.B1(str);
        tokenBuffer.O1(K1);
        tokenBuffer.Z0();
        JsonParser K12 = tokenBuffer.K1(jsonParser);
        K12.t1();
        this.f9698b[i10].b().i(K12, deserializationContext, obj);
    }

    public Object b(JsonParser jsonParser, DeserializationContext deserializationContext, PropertyValueBuffer propertyValueBuffer, o oVar) throws IOException {
        String str;
        int length = this.f9698b.length;
        Object[] objArr = new Object[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = this.f9700d[i10];
            a aVar = this.f9698b[i10];
            if (str2 != null) {
                str = str2;
                if (this.f9701e[i10] == null) {
                    SettableBeanProperty b10 = aVar.b();
                    deserializationContext.j0(this.f9697a, "Missing property '%s' for external type id '%s'", b10.getName(), this.f9698b[i10].d());
                    str = str2;
                }
            } else if (this.f9701e[i10] == null) {
            } else if (!aVar.e()) {
                deserializationContext.j0(this.f9697a, "Missing external type id property '%s'", aVar.d());
                str = str2;
            } else {
                str = aVar.a();
            }
            objArr[i10] = _deserialize(jsonParser, deserializationContext, i10, str);
            SettableBeanProperty b11 = aVar.b();
            if (b11.m() >= 0) {
                propertyValueBuffer.a(b11, objArr[i10]);
                SettableBeanProperty c10 = aVar.c();
                if (c10 != null && c10.m() >= 0) {
                    Object obj = str;
                    if (!c10.getType().x(String.class)) {
                        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
                        tokenBuffer.B1(str);
                        Object d10 = c10.r().d(tokenBuffer.M1(), deserializationContext);
                        tokenBuffer.close();
                        obj = d10;
                    }
                    propertyValueBuffer.a(c10, obj);
                }
            }
        }
        Object a10 = oVar.a(deserializationContext, propertyValueBuffer);
        for (int i11 = 0; i11 < length; i11++) {
            SettableBeanProperty b12 = this.f9698b[i11].b();
            if (b12.m() < 0) {
                b12.y(a10, objArr[i11]);
            }
        }
        return a10;
    }

    public Object c(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        int length = this.f9698b.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = this.f9700d[i10];
            if (str == null) {
                TokenBuffer tokenBuffer = this.f9701e[i10];
                if (tokenBuffer != null) {
                    if (tokenBuffer.Q1().isScalarValue()) {
                        JsonParser K1 = tokenBuffer.K1(jsonParser);
                        K1.t1();
                        SettableBeanProperty b10 = this.f9698b[i10].b();
                        Object a10 = c.a(K1, deserializationContext, b10.getType());
                        if (a10 != null) {
                            b10.y(obj, a10);
                        } else if (!this.f9698b[i10].e()) {
                            deserializationContext.l0(obj.getClass(), "Missing external type id property '%s'", this.f9698b[i10].d());
                        } else {
                            str = this.f9698b[i10].a();
                        }
                    }
                }
            } else if (this.f9701e[i10] == null) {
                SettableBeanProperty b11 = this.f9698b[i10].b();
                if (b11.e() || deserializationContext.Z(d.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                    deserializationContext.l0(obj.getClass(), "Missing property '%s' for external type id '%s'", b11.getName(), this.f9698b[i10].d());
                }
                return obj;
            }
            _deserializeAndSet(jsonParser, deserializationContext, obj, i10, str);
        }
        return obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0094, code lost:
        if (r10.f9701e[r0] != null) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00aa, code lost:
        if (r10.f9700d[r0] != null) goto L_0x0096;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(com.fasterxml.jackson.core.JsonParser r11, com.fasterxml.jackson.databind.DeserializationContext r12, java.lang.String r13, java.lang.Object r14) throws java.io.IOException {
        /*
            r10 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r10.f9699c
            java.lang.Object r0 = r0.get(r13)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            boolean r2 = r0 instanceof java.util.List
            r3 = 1
            if (r2 == 0) goto L_0x0073
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r14 = r0.iterator()
            java.lang.Object r0 = r14.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$a[] r1 = r10.f9698b
            int r2 = r0.intValue()
            r1 = r1[r2]
            boolean r13 = r1.f(r13)
            if (r13 == 0) goto L_0x004d
            java.lang.String r12 = r11.X0()
            r11.C1()
            java.lang.String[] r11 = r10.f9700d
            int r13 = r0.intValue()
            r11[r13] = r12
        L_0x0038:
            boolean r11 = r14.hasNext()
            if (r11 == 0) goto L_0x0072
            java.lang.String[] r11 = r10.f9700d
            java.lang.Object r13 = r14.next()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r11[r13] = r12
            goto L_0x0038
        L_0x004d:
            com.fasterxml.jackson.databind.util.TokenBuffer r13 = new com.fasterxml.jackson.databind.util.TokenBuffer
            r13.<init>((com.fasterxml.jackson.core.JsonParser) r11, (com.fasterxml.jackson.databind.DeserializationContext) r12)
            r13.O1(r11)
            com.fasterxml.jackson.databind.util.TokenBuffer[] r11 = r10.f9701e
            int r12 = r0.intValue()
            r11[r12] = r13
        L_0x005d:
            boolean r11 = r14.hasNext()
            if (r11 == 0) goto L_0x0072
            com.fasterxml.jackson.databind.util.TokenBuffer[] r11 = r10.f9701e
            java.lang.Object r12 = r14.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11[r12] = r13
            goto L_0x005d
        L_0x0072:
            return r3
        L_0x0073:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$a[] r2 = r10.f9698b
            r2 = r2[r0]
            boolean r13 = r2.f(r13)
            if (r13 == 0) goto L_0x0098
            java.lang.String[] r13 = r10.f9700d
            java.lang.String r2 = r11.X0()
            r13[r0] = r2
            r11.C1()
            if (r14 == 0) goto L_0x00ad
            com.fasterxml.jackson.databind.util.TokenBuffer[] r13 = r10.f9701e
            r13 = r13[r0]
            if (r13 == 0) goto L_0x00ad
        L_0x0096:
            r1 = 1
            goto L_0x00ad
        L_0x0098:
            com.fasterxml.jackson.databind.util.TokenBuffer r13 = new com.fasterxml.jackson.databind.util.TokenBuffer
            r13.<init>((com.fasterxml.jackson.core.JsonParser) r11, (com.fasterxml.jackson.databind.DeserializationContext) r12)
            r13.O1(r11)
            com.fasterxml.jackson.databind.util.TokenBuffer[] r2 = r10.f9701e
            r2[r0] = r13
            if (r14 == 0) goto L_0x00ad
            java.lang.String[] r13 = r10.f9700d
            r13 = r13[r0]
            if (r13 == 0) goto L_0x00ad
            goto L_0x0096
        L_0x00ad:
            if (r1 == 0) goto L_0x00c2
            java.lang.String[] r13 = r10.f9700d
            r9 = r13[r0]
            r1 = 0
            r13[r0] = r1
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r14
            r8 = r0
            r4._deserializeAndSet(r5, r6, r7, r8, r9)
            com.fasterxml.jackson.databind.util.TokenBuffer[] r11 = r10.f9701e
            r11[r0] = r1
        L_0x00c2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler.d(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.lang.String, java.lang.Object):boolean");
    }

    public boolean e(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) throws IOException {
        Object obj2 = this.f9699c.get(str);
        boolean z10 = false;
        if (obj2 == null) {
            return false;
        }
        String X0 = jsonParser.X0();
        if (obj2 instanceof List) {
            for (Integer intValue : (List) obj2) {
                if (_handleTypePropertyValue(jsonParser, deserializationContext, str, obj, X0, intValue.intValue())) {
                    z10 = true;
                }
            }
            return z10;
        }
        return _handleTypePropertyValue(jsonParser, deserializationContext, str, obj, X0, ((Integer) obj2).intValue());
    }

    public ExternalTypeHandler f() {
        return new ExternalTypeHandler(this);
    }

    protected ExternalTypeHandler(ExternalTypeHandler externalTypeHandler) {
        this.f9697a = externalTypeHandler.f9697a;
        a[] aVarArr = externalTypeHandler.f9698b;
        this.f9698b = aVarArr;
        this.f9699c = externalTypeHandler.f9699c;
        int length = aVarArr.length;
        this.f9700d = new String[length];
        this.f9701e = new TokenBuffer[length];
    }
}
