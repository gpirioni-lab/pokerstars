package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.deser.k;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

@r6.a
public class CollectionDeserializer extends e<Collection<Object>> implements com.fasterxml.jackson.databind.deser.b {
    private static final long serialVersionUID = -1;

    /* renamed from: h  reason: collision with root package name */
    protected final f<Object> f9793h;

    /* renamed from: i  reason: collision with root package name */
    protected final c f9794i;

    /* renamed from: j  reason: collision with root package name */
    protected final ValueInstantiator f9795j;

    /* renamed from: k  reason: collision with root package name */
    protected final f<Object> f9796k;

    private static final class a extends r.a {

        /* renamed from: c  reason: collision with root package name */
        private final b f9797c;

        /* renamed from: d  reason: collision with root package name */
        public final List<Object> f9798d = new ArrayList();

        a(b bVar, k kVar, Class<?> cls) {
            super(kVar, cls);
            this.f9797c = bVar;
        }

        public void c(Object obj, Object obj2) throws IOException {
            this.f9797c.c(obj, obj2);
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f9799a;

        /* renamed from: b  reason: collision with root package name */
        private final Collection<Object> f9800b;

        /* renamed from: c  reason: collision with root package name */
        private List<a> f9801c = new ArrayList();

        public b(Class<?> cls, Collection<Object> collection) {
            this.f9799a = cls;
            this.f9800b = collection;
        }

        public void a(Object obj) {
            if (this.f9801c.isEmpty()) {
                this.f9800b.add(obj);
                return;
            }
            List<a> list = this.f9801c;
            list.get(list.size() - 1).f9798d.add(obj);
        }

        public r.a b(k kVar) {
            a aVar = new a(this, kVar, this.f9799a);
            this.f9801c.add(aVar);
            return aVar;
        }

        public void c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f9801c.iterator();
            Collection collection = this.f9800b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.d(obj)) {
                    it.remove();
                    collection.add(obj2);
                    collection.addAll(next.f9798d);
                    return;
                }
                collection = next.f9798d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public CollectionDeserializer(JavaType javaType, f<Object> fVar, c cVar, ValueInstantiator valueInstantiator) {
        this(javaType, fVar, cVar, valueInstantiator, (f<Object>) null, (i) null, (Boolean) null);
    }

    public f<Object> D() {
        return this.f9793h;
    }

    public ValueInstantiator E() {
        return this.f9795j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2  */
    /* renamed from: G */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.deser.std.CollectionDeserializer a(com.fasterxml.jackson.databind.DeserializationContext r8, com.fasterxml.jackson.databind.c r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r7.f9795j
            if (r0 == 0) goto L_0x006d
            boolean r0 = r0.i()
            r1 = 1
            r2 = 0
            r3 = 2
            if (r0 == 0) goto L_0x0039
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r7.f9795j
            com.fasterxml.jackson.databind.DeserializationConfig r4 = r8.d()
            com.fasterxml.jackson.databind.JavaType r0 = r0.y(r4)
            if (r0 != 0) goto L_0x0034
            com.fasterxml.jackson.databind.JavaType r4 = r7.f9928d
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r4
            com.fasterxml.jackson.databind.deser.ValueInstantiator r2 = r7.f9795j
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r3[r1] = r2
            java.lang.String r1 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            r8.i(r4, r1)
        L_0x0034:
            com.fasterxml.jackson.databind.f r0 = r7.t(r8, r0, r9)
            goto L_0x006e
        L_0x0039:
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r7.f9795j
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x006d
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r7.f9795j
            com.fasterxml.jackson.databind.DeserializationConfig r4 = r8.d()
            com.fasterxml.jackson.databind.JavaType r0 = r0.v(r4)
            if (r0 != 0) goto L_0x0068
            com.fasterxml.jackson.databind.JavaType r4 = r7.f9928d
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r4
            com.fasterxml.jackson.databind.deser.ValueInstantiator r2 = r7.f9795j
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r3[r1] = r2
            java.lang.String r1 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            r8.i(r4, r1)
        L_0x0068:
            com.fasterxml.jackson.databind.f r0 = r7.t(r8, r0, r9)
            goto L_0x006e
        L_0x006d:
            r0 = 0
        L_0x006e:
            r2 = r0
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            com.fasterxml.jackson.annotation.JsonFormat$a r1 = com.fasterxml.jackson.annotation.JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r6 = r7.u(r8, r9, r0, r1)
            com.fasterxml.jackson.databind.f<java.lang.Object> r0 = r7.f9793h
            com.fasterxml.jackson.databind.f r0 = r7.s(r8, r9, r0)
            com.fasterxml.jackson.databind.JavaType r1 = r7.f9928d
            com.fasterxml.jackson.databind.JavaType r1 = r1.k()
            if (r0 != 0) goto L_0x008a
            com.fasterxml.jackson.databind.f r0 = r8.s(r1, r9)
            goto L_0x008e
        L_0x008a:
            com.fasterxml.jackson.databind.f r0 = r8.O(r0, r9, r1)
        L_0x008e:
            r3 = r0
            com.fasterxml.jackson.databind.jsontype.c r0 = r7.f9794i
            if (r0 == 0) goto L_0x0097
            com.fasterxml.jackson.databind.jsontype.c r0 = r0.g(r9)
        L_0x0097:
            r4 = r0
            com.fasterxml.jackson.databind.deser.i r5 = r7.q(r8, r9, r3)
            java.lang.Boolean r8 = r7.f9930f
            if (r6 != r8) goto L_0x00b2
            com.fasterxml.jackson.databind.deser.i r8 = r7.f9929e
            if (r5 != r8) goto L_0x00b2
            com.fasterxml.jackson.databind.f<java.lang.Object> r8 = r7.f9796k
            if (r2 != r8) goto L_0x00b2
            com.fasterxml.jackson.databind.f<java.lang.Object> r8 = r7.f9793h
            if (r3 != r8) goto L_0x00b2
            com.fasterxml.jackson.databind.jsontype.c r8 = r7.f9794i
            if (r4 == r8) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            return r7
        L_0x00b2:
            r1 = r7
            com.fasterxml.jackson.databind.deser.std.CollectionDeserializer r8 = r1.L(r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.CollectionDeserializer.a(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.deser.std.CollectionDeserializer");
    }

    /* access modifiers changed from: protected */
    public Collection<Object> H(DeserializationContext deserializationContext) throws IOException {
        return (Collection) this.f9795j.s(deserializationContext);
    }

    /* renamed from: I */
    public Collection<Object> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        f<Object> fVar = this.f9796k;
        if (fVar != null) {
            return (Collection) this.f9795j.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        if (jsonParser.l1(h.VALUE_STRING)) {
            String X0 = jsonParser.X0();
            if (X0.length() == 0) {
                return (Collection) this.f9795j.q(deserializationContext, X0);
            }
        }
        return e(jsonParser, deserializationContext, H(deserializationContext));
    }

    /* renamed from: J */
    public Collection<Object> e(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        boolean z10;
        Object obj;
        if (!jsonParser.o1()) {
            return K(jsonParser, deserializationContext, collection);
        }
        jsonParser.z1(collection);
        f<Object> fVar = this.f9793h;
        if (fVar.l() != null) {
            return _deserializeWithObjectId(jsonParser, deserializationContext, collection);
        }
        c cVar = this.f9794i;
        while (true) {
            h t12 = jsonParser.t1();
            if (t12 == h.END_ARRAY) {
                return collection;
            }
            try {
                if (t12 == h.VALUE_NULL) {
                    if (!this.f9931g) {
                        obj = this.f9929e.b(deserializationContext);
                    }
                } else if (cVar == null) {
                    obj = fVar.d(jsonParser, deserializationContext);
                } else {
                    obj = fVar.f(jsonParser, deserializationContext, cVar);
                }
                collection.add(obj);
            } catch (Exception e10) {
                if (deserializationContext == null || deserializationContext.Z(d.WRAP_EXCEPTIONS)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    ClassUtil.c0(e10);
                }
                throw JsonMappingException.o(e10, collection, collection.size());
            }
        }
    }

    /* access modifiers changed from: protected */
    public final Collection<Object> K(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        boolean z10;
        Object obj;
        Boolean bool = this.f9930f;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return (Collection) deserializationContext.P(this.f9928d.p(), jsonParser);
        }
        f<Object> fVar = this.f9793h;
        c cVar = this.f9794i;
        try {
            if (jsonParser.W() == h.VALUE_NULL) {
                if (this.f9931g) {
                    return collection;
                }
                obj = this.f9929e.b(deserializationContext);
            } else if (cVar == null) {
                obj = fVar.d(jsonParser, deserializationContext);
            } else {
                obj = fVar.f(jsonParser, deserializationContext, cVar);
            }
            collection.add(obj);
            return collection;
        } catch (Exception e10) {
            throw JsonMappingException.o(e10, Object.class, collection.size());
        }
    }

    /* access modifiers changed from: protected */
    public CollectionDeserializer L(f<?> fVar, f<?> fVar2, c cVar, i iVar, Boolean bool) {
        return new CollectionDeserializer(this.f9928d, fVar2, cVar, this.f9795j, fVar, iVar, bool);
    }

    /* access modifiers changed from: protected */
    public Collection<Object> _deserializeWithObjectId(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        boolean z10;
        Object obj;
        if (!jsonParser.o1()) {
            return K(jsonParser, deserializationContext, collection);
        }
        jsonParser.z1(collection);
        f<Object> fVar = this.f9793h;
        c cVar = this.f9794i;
        b bVar = new b(this.f9928d.k().p(), collection);
        while (true) {
            h t12 = jsonParser.t1();
            if (t12 == h.END_ARRAY) {
                return collection;
            }
            try {
                if (t12 == h.VALUE_NULL) {
                    if (!this.f9931g) {
                        obj = this.f9929e.b(deserializationContext);
                    }
                } else if (cVar == null) {
                    obj = fVar.d(jsonParser, deserializationContext);
                } else {
                    obj = fVar.f(jsonParser, deserializationContext, cVar);
                }
                bVar.a(obj);
            } catch (k e10) {
                e10.r().a(bVar.b(e10));
            } catch (Exception e11) {
                if (deserializationContext == null || deserializationContext.Z(d.WRAP_EXCEPTIONS)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    ClassUtil.c0(e11);
                }
                throw JsonMappingException.o(e11, collection, collection.size());
            }
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.d(jsonParser, deserializationContext);
    }

    public boolean n() {
        return this.f9793h == null && this.f9794i == null && this.f9796k == null;
    }

    protected CollectionDeserializer(JavaType javaType, f<Object> fVar, c cVar, ValueInstantiator valueInstantiator, f<Object> fVar2, i iVar, Boolean bool) {
        super(javaType, iVar, bool);
        this.f9793h = fVar;
        this.f9794i = cVar;
        this.f9795j = valueInstantiator;
        this.f9796k = fVar2;
    }
}
