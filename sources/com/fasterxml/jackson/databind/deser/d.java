package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class d extends DeserializationContext {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected transient LinkedHashMap<d0.a, r> f9668l;

    /* renamed from: m  reason: collision with root package name */
    private List<h0> f9669m;

    public static final class a extends d {
        private static final long serialVersionUID = 1;

        public a(f fVar) {
            super(fVar, (DeserializerCache) null);
        }

        public d y0(DeserializationConfig deserializationConfig, JsonParser jsonParser, e eVar) {
            return new a(this, deserializationConfig, jsonParser, eVar);
        }

        protected a(a aVar, DeserializationConfig deserializationConfig, JsonParser jsonParser, e eVar) {
            super(aVar, deserializationConfig, jsonParser, eVar);
        }
    }

    protected d(f fVar, DeserializerCache deserializerCache) {
        super(fVar, deserializerCache);
    }

    /* access modifiers changed from: protected */
    public boolean A0(r rVar) {
        return rVar.h(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Class<com.fasterxml.jackson.databind.i$a>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: com.fasterxml.jackson.databind.i} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.databind.i b0(com.fasterxml.jackson.databind.introspect.a r3, java.lang.Object r4) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r2 = this;
            r3 = 0
            if (r4 != 0) goto L_0x0004
            return r3
        L_0x0004:
            boolean r0 = r4 instanceof com.fasterxml.jackson.databind.i
            if (r0 == 0) goto L_0x000b
            com.fasterxml.jackson.databind.i r4 = (com.fasterxml.jackson.databind.i) r4
            goto L_0x0036
        L_0x000b:
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L_0x0062
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Class<com.fasterxml.jackson.databind.i$a> r0 = com.fasterxml.jackson.databind.i.a.class
            if (r4 == r0) goto L_0x0061
            boolean r0 = com.fasterxml.jackson.databind.util.ClassUtil.H(r4)
            if (r0 == 0) goto L_0x001c
            goto L_0x0061
        L_0x001c:
            java.lang.Class<com.fasterxml.jackson.databind.i> r3 = com.fasterxml.jackson.databind.i.class
            boolean r3 = r3.isAssignableFrom(r4)
            if (r3 == 0) goto L_0x0041
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r2.f9398c
            r3.u()
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r2.f9398c
            boolean r3 = r3.b()
            java.lang.Object r3 = com.fasterxml.jackson.databind.util.ClassUtil.h(r4, r3)
            r4 = r3
            com.fasterxml.jackson.databind.i r4 = (com.fasterxml.jackson.databind.i) r4
        L_0x0036:
            boolean r3 = r4 instanceof com.fasterxml.jackson.databind.deser.j
            if (r3 == 0) goto L_0x0040
            r3 = r4
            com.fasterxml.jackson.databind.deser.j r3 = (com.fasterxml.jackson.databind.deser.j) r3
            r3.c(r2)
        L_0x0040:
            return r4
        L_0x0041:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "AnnotationIntrospector returned Class "
            r0.append(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = "; expected Class<KeyDeserializer>"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L_0x0061:
            return r3
        L_0x0062:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "AnnotationIntrospector returned key deserializer definition of type "
            r0.append(r1)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = "; expected type KeyDeserializer or Class<KeyDeserializer> instead"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.d.b0(com.fasterxml.jackson.databind.introspect.a, java.lang.Object):com.fasterxml.jackson.databind.i");
    }

    public void m() throws k {
        if (this.f9668l != null && Z(com.fasterxml.jackson.databind.d.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            k kVar = null;
            for (Map.Entry<d0.a, r> value : this.f9668l.entrySet()) {
                r rVar = (r) value.getValue();
                if (rVar.d() && !A0(rVar)) {
                    if (kVar == null) {
                        kVar = new k(I(), "Unresolved forward references for: ");
                    }
                    Object obj = rVar.c().f9002c;
                    Iterator<r.a> e10 = rVar.e();
                    while (e10.hasNext()) {
                        r.a next = e10.next();
                        kVar.q(obj, next.a(), next.b());
                    }
                }
            }
            if (kVar != null) {
                throw kVar;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Class<com.fasterxml.jackson.databind.f$a>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: com.fasterxml.jackson.databind.f<java.lang.Object>} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.f<java.lang.Object> p(com.fasterxml.jackson.databind.introspect.a r3, java.lang.Object r4) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r2 = this;
            r3 = 0
            if (r4 != 0) goto L_0x0004
            return r3
        L_0x0004:
            boolean r0 = r4 instanceof com.fasterxml.jackson.databind.f
            if (r0 == 0) goto L_0x000b
            com.fasterxml.jackson.databind.f r4 = (com.fasterxml.jackson.databind.f) r4
            goto L_0x0036
        L_0x000b:
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L_0x0062
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Class<com.fasterxml.jackson.databind.f$a> r0 = com.fasterxml.jackson.databind.f.a.class
            if (r4 == r0) goto L_0x0061
            boolean r0 = com.fasterxml.jackson.databind.util.ClassUtil.H(r4)
            if (r0 == 0) goto L_0x001c
            goto L_0x0061
        L_0x001c:
            java.lang.Class<com.fasterxml.jackson.databind.f> r3 = com.fasterxml.jackson.databind.f.class
            boolean r3 = r3.isAssignableFrom(r4)
            if (r3 == 0) goto L_0x0041
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r2.f9398c
            r3.u()
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r2.f9398c
            boolean r3 = r3.b()
            java.lang.Object r3 = com.fasterxml.jackson.databind.util.ClassUtil.h(r4, r3)
            r4 = r3
            com.fasterxml.jackson.databind.f r4 = (com.fasterxml.jackson.databind.f) r4
        L_0x0036:
            boolean r3 = r4 instanceof com.fasterxml.jackson.databind.deser.j
            if (r3 == 0) goto L_0x0040
            r3 = r4
            com.fasterxml.jackson.databind.deser.j r3 = (com.fasterxml.jackson.databind.deser.j) r3
            r3.c(r2)
        L_0x0040:
            return r4
        L_0x0041:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "AnnotationIntrospector returned Class "
            r0.append(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = "; expected Class<JsonDeserializer>"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L_0x0061:
            return r3
        L_0x0062:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "AnnotationIntrospector returned deserializer definition of type "
            r0.append(r1)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = "; expected type JsonDeserializer or Class<JsonDeserializer> instead"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.d.p(com.fasterxml.jackson.databind.introspect.a, java.lang.Object):com.fasterxml.jackson.databind.f");
    }

    public r w(Object obj, d0<?> d0Var, h0 h0Var) {
        h0 h0Var2 = null;
        if (obj == null) {
            return null;
        }
        d0.a f10 = d0Var.f(obj);
        LinkedHashMap<d0.a, r> linkedHashMap = this.f9668l;
        if (linkedHashMap == null) {
            this.f9668l = new LinkedHashMap<>();
        } else {
            r rVar = linkedHashMap.get(f10);
            if (rVar != null) {
                return rVar;
            }
        }
        List<h0> list = this.f9669m;
        if (list != null) {
            Iterator<h0> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h0 next = it.next();
                if (next.b(h0Var)) {
                    h0Var2 = next;
                    break;
                }
            }
        } else {
            this.f9669m = new ArrayList(8);
        }
        if (h0Var2 == null) {
            h0Var2 = h0Var.d(this);
            this.f9669m.add(h0Var2);
        }
        r z02 = z0(f10);
        z02.g(h0Var2);
        this.f9668l.put(f10, z02);
        return z02;
    }

    public abstract d y0(DeserializationConfig deserializationConfig, JsonParser jsonParser, e eVar);

    /* access modifiers changed from: protected */
    public r z0(d0.a aVar) {
        return new r(aVar);
    }

    protected d(d dVar, DeserializationConfig deserializationConfig, JsonParser jsonParser, e eVar) {
        super(dVar, deserializationConfig, jsonParser, eVar);
    }
}
