package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import java.io.IOException;
import java.util.Collection;
import r6.a;

@a
public final class o extends e<Collection<String>> implements b {
    private static final long serialVersionUID = 1;

    /* renamed from: h  reason: collision with root package name */
    protected final f<String> f9949h;

    /* renamed from: i  reason: collision with root package name */
    protected final ValueInstantiator f9950i;

    /* renamed from: j  reason: collision with root package name */
    protected final f<Object> f9951j;

    public o(JavaType javaType, f<?> fVar, ValueInstantiator valueInstantiator) {
        this(javaType, valueInstantiator, (f<?>) null, fVar, fVar, (Boolean) null);
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [com.fasterxml.jackson.databind.f<java.lang.String>, com.fasterxml.jackson.databind.f] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Collection<java.lang.String> I(com.fasterxml.jackson.core.JsonParser r3, com.fasterxml.jackson.databind.DeserializationContext r4, java.util.Collection<java.lang.String> r5, com.fasterxml.jackson.databind.f<java.lang.String> r6) throws java.io.IOException {
        /*
            r2 = this;
        L_0x0000:
            java.lang.String r0 = r3.s1()
            if (r0 != 0) goto L_0x0028
            com.fasterxml.jackson.core.h r0 = r3.W()
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_ARRAY
            if (r0 != r1) goto L_0x000f
            return r5
        L_0x000f:
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL
            if (r0 != r1) goto L_0x0021
            boolean r0 = r2.f9931g
            if (r0 == 0) goto L_0x0018
            goto L_0x0000
        L_0x0018:
            com.fasterxml.jackson.databind.deser.i r0 = r2.f9929e
            java.lang.Object r0 = r0.b(r4)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x002e
        L_0x0021:
            java.lang.Object r0 = r6.d(r3, r4)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x002e
        L_0x0028:
            java.lang.Object r0 = r6.d(r3, r4)
            java.lang.String r0 = (java.lang.String) r0
        L_0x002e:
            r5.add(r0)
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.o.I(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.util.Collection, com.fasterxml.jackson.databind.f):java.util.Collection");
    }

    private final Collection<String> J(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<String> collection) throws IOException {
        boolean z10;
        String str;
        Boolean bool = this.f9930f;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.Z(d.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return (Collection) deserializationContext.P(this.f9928d.p(), jsonParser);
        }
        f<String> fVar = this.f9949h;
        if (jsonParser.W() == h.VALUE_NULL) {
            if (this.f9931g) {
                return collection;
            }
            str = (String) this.f9929e.b(deserializationContext);
        } else if (fVar == null) {
            str = _parseString(jsonParser, deserializationContext);
        } else {
            str = fVar.d(jsonParser, deserializationContext);
        }
        collection.add(str);
        return collection;
    }

    public f<Object> D() {
        return this.f9949h;
    }

    public ValueInstantiator E() {
        return this.f9950i;
    }

    /* renamed from: G */
    public Collection<String> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        f<Object> fVar = this.f9951j;
        if (fVar != null) {
            return (Collection) this.f9950i.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        return e(jsonParser, deserializationContext, (Collection) this.f9950i.s(deserializationContext));
    }

    /* renamed from: H */
    public Collection<String> e(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<String> collection) throws IOException {
        String str;
        if (!jsonParser.o1()) {
            return J(jsonParser, deserializationContext, collection);
        }
        f<String> fVar = this.f9949h;
        if (fVar != null) {
            return I(jsonParser, deserializationContext, collection, fVar);
        }
        while (true) {
            try {
                String s12 = jsonParser.s1();
                if (s12 != null) {
                    collection.add(s12);
                } else {
                    h W = jsonParser.W();
                    if (W == h.END_ARRAY) {
                        return collection;
                    }
                    if (W != h.VALUE_NULL) {
                        str = _parseString(jsonParser, deserializationContext);
                    } else if (!this.f9931g) {
                        str = (String) this.f9929e.b(deserializationContext);
                    }
                    collection.add(str);
                }
            } catch (Exception e10) {
                throw JsonMappingException.o(e10, collection, collection.size());
            }
        }
    }

    /* access modifiers changed from: protected */
    public o K(f<?> fVar, f<?> fVar2, i iVar, Boolean bool) {
        if (this.f9930f == bool && this.f9929e == iVar && this.f9949h == fVar2 && this.f9951j == fVar) {
            return this;
        }
        return new o(this.f9928d, this.f9950i, fVar, fVar2, iVar, bool);
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        f<Object> fVar;
        f fVar2;
        ValueInstantiator valueInstantiator = this.f9950i;
        f fVar3 = null;
        if (valueInstantiator == null || valueInstantiator.x() == null) {
            fVar = null;
        } else {
            fVar = t(deserializationContext, this.f9950i.y(deserializationContext.d()), cVar);
        }
        f fVar4 = this.f9949h;
        JavaType k10 = this.f9928d.k();
        if (fVar4 == null) {
            fVar2 = s(deserializationContext, cVar, fVar4);
            if (fVar2 == null) {
                fVar2 = deserializationContext.s(k10, cVar);
            }
        } else {
            fVar2 = deserializationContext.O(fVar4, cVar, k10);
        }
        Boolean u10 = u(deserializationContext, cVar, Collection.class, JsonFormat.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        i q10 = q(deserializationContext, cVar, fVar2);
        if (!A(fVar2)) {
            fVar3 = fVar2;
        }
        return K(fVar, fVar3, q10, u10);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        return cVar.d(jsonParser, deserializationContext);
    }

    public boolean n() {
        return this.f9949h == null && this.f9951j == null;
    }

    protected o(JavaType javaType, ValueInstantiator valueInstantiator, f<?> fVar, f<?> fVar2, i iVar, Boolean bool) {
        super(javaType, iVar, bool);
        this.f9949h = fVar2;
        this.f9950i = valueInstantiator;
        this.f9951j = fVar;
    }
}
