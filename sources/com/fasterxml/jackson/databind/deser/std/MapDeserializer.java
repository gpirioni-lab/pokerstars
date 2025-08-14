package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.deser.j;
import com.fasterxml.jackson.databind.deser.k;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@r6.a
public class MapDeserializer extends e<Map<Object, Object>> implements com.fasterxml.jackson.databind.deser.b, j {
    private static final long serialVersionUID = 1;

    /* renamed from: h  reason: collision with root package name */
    protected final i f9831h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f9832i;

    /* renamed from: j  reason: collision with root package name */
    protected final f<Object> f9833j;

    /* renamed from: k  reason: collision with root package name */
    protected final c f9834k;

    /* renamed from: l  reason: collision with root package name */
    protected final ValueInstantiator f9835l;

    /* renamed from: m  reason: collision with root package name */
    protected f<Object> f9836m;

    /* renamed from: n  reason: collision with root package name */
    protected o f9837n;

    /* renamed from: o  reason: collision with root package name */
    protected final boolean f9838o;

    /* renamed from: p  reason: collision with root package name */
    protected Set<String> f9839p;

    static class a extends r.a {

        /* renamed from: c  reason: collision with root package name */
        private final b f9840c;

        /* renamed from: d  reason: collision with root package name */
        public final Map<Object, Object> f9841d = new LinkedHashMap();

        /* renamed from: e  reason: collision with root package name */
        public final Object f9842e;

        a(b bVar, k kVar, Class<?> cls, Object obj) {
            super(kVar, cls);
            this.f9840c = bVar;
            this.f9842e = obj;
        }

        public void c(Object obj, Object obj2) throws IOException {
            this.f9840c.c(obj, obj2);
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f9843a;

        /* renamed from: b  reason: collision with root package name */
        private Map<Object, Object> f9844b;

        /* renamed from: c  reason: collision with root package name */
        private List<a> f9845c = new ArrayList();

        public b(Class<?> cls, Map<Object, Object> map) {
            this.f9843a = cls;
            this.f9844b = map;
        }

        public r.a a(k kVar, Object obj) {
            a aVar = new a(this, kVar, this.f9843a, obj);
            this.f9845c.add(aVar);
            return aVar;
        }

        public void b(Object obj, Object obj2) {
            if (this.f9845c.isEmpty()) {
                this.f9844b.put(obj, obj2);
                return;
            }
            List<a> list = this.f9845c;
            list.get(list.size() - 1).f9841d.put(obj, obj2);
        }

        public void c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f9845c.iterator();
            Map<Object, Object> map = this.f9844b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.d(obj)) {
                    it.remove();
                    map.put(next.f9842e, obj2);
                    map.putAll(next.f9841d);
                    return;
                }
                map = next.f9841d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public MapDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, i iVar, f<Object> fVar, c cVar) {
        super(javaType, (com.fasterxml.jackson.databind.deser.i) null, (Boolean) null);
        this.f9831h = iVar;
        this.f9833j = fVar;
        this.f9834k = cVar;
        this.f9835l = valueInstantiator;
        this.f9838o = valueInstantiator.h();
        this.f9836m = null;
        this.f9837n = null;
        this.f9832i = _isStdKeyDeser(javaType, iVar);
    }

    private void J(DeserializationContext deserializationContext, b bVar, Object obj, k kVar) throws JsonMappingException {
        if (bVar == null) {
            deserializationContext.k0(this, "Unresolved forward reference but no identity info: " + kVar, new Object[0]);
        }
        kVar.r().a(bVar.a(kVar, obj));
    }

    public f<Object> D() {
        return this.f9833j;
    }

    public ValueInstantiator E() {
        return this.f9835l;
    }

    /* renamed from: G */
    public Map<Object, Object> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9837n != null) {
            return _deserializeUsingCreator(jsonParser, deserializationContext);
        }
        f<Object> fVar = this.f9836m;
        if (fVar != null) {
            return (Map) this.f9835l.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        if (!this.f9838o) {
            return (Map) deserializationContext.L(I(), E(), jsonParser, "no default constructor found", new Object[0]);
        }
        h W = jsonParser.W();
        if (W == h.START_OBJECT || W == h.FIELD_NAME || W == h.END_OBJECT) {
            Map<Object, Object> map = (Map) this.f9835l.s(deserializationContext);
            if (this.f9832i) {
                _readAndBindStringKeyMap(jsonParser, deserializationContext, map);
                return map;
            }
            _readAndBind(jsonParser, deserializationContext, map);
            return map;
        } else if (W == h.VALUE_STRING) {
            return (Map) this.f9835l.q(deserializationContext, jsonParser.X0());
        } else {
            return (Map) _deserializeFromEmpty(jsonParser, deserializationContext);
        }
    }

    /* renamed from: H */
    public Map<Object, Object> e(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        jsonParser.z1(map);
        h W = jsonParser.W();
        if (W != h.START_OBJECT && W != h.FIELD_NAME) {
            return (Map) deserializationContext.P(I(), jsonParser);
        }
        if (this.f9832i) {
            _readAndUpdateStringKeyMap(jsonParser, deserializationContext, map);
            return map;
        }
        _readAndUpdate(jsonParser, deserializationContext, map);
        return map;
    }

    public final Class<?> I() {
        return this.f9928d.p();
    }

    public void K(Set<String> set) {
        if (set == null || set.size() == 0) {
            set = null;
        }
        this.f9839p = set;
    }

    /* access modifiers changed from: protected */
    public MapDeserializer L(i iVar, c cVar, f<?> fVar, com.fasterxml.jackson.databind.deser.i iVar2, Set<String> set) {
        if (this.f9831h == iVar && this.f9833j == fVar && this.f9834k == cVar && this.f9929e == iVar2 && this.f9839p == set) {
            return this;
        }
        return new MapDeserializer(this, iVar, fVar, cVar, iVar2, set);
    }

    public Map<Object, Object> _deserializeUsingCreator(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        Object obj;
        o oVar = this.f9837n;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, (l) null);
        f<Object> fVar = this.f9833j;
        c cVar = this.f9834k;
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else if (jsonParser.l1(h.FIELD_NAME)) {
            str = jsonParser.V();
        } else {
            str = null;
        }
        while (str != null) {
            h t12 = jsonParser.t1();
            Set<String> set = this.f9839p;
            if (set == null || !set.contains(str)) {
                SettableBeanProperty d10 = oVar.d(str);
                if (d10 == null) {
                    Object a10 = this.f9831h.a(str, deserializationContext);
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
                        e10.c(a10, obj);
                    } catch (Exception e11) {
                        F(e11, this.f9928d.p(), str);
                        return null;
                    }
                } else if (e10.a(d10, d10.h(jsonParser, deserializationContext))) {
                    jsonParser.t1();
                    try {
                        Map<Object, Object> map = (Map) oVar.a(deserializationContext, e10);
                        _readAndBind(jsonParser, deserializationContext, map);
                        return map;
                    } catch (Exception e12) {
                        return (Map) F(e12, this.f9928d.p(), str);
                    }
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
        try {
            return (Map) oVar.a(deserializationContext, e10);
        } catch (Exception e13) {
            F(e13, this.f9928d.p(), str);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public final boolean _isStdKeyDeser(JavaType javaType, i iVar) {
        JavaType o10;
        if (iVar == null || (o10 = javaType.o()) == null) {
            return true;
        }
        Class<?> p10 = o10.p();
        if ((p10 == String.class || p10 == Object.class) && B(iVar)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final void _readAndBind(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        boolean z10;
        b bVar;
        String str;
        Object obj;
        i iVar = this.f9831h;
        f<Object> fVar = this.f9833j;
        c cVar = this.f9834k;
        if (fVar.l() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar = new b(this.f9928d.k().p(), map);
        } else {
            bVar = null;
        }
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else {
            h W = jsonParser.W();
            h hVar = h.FIELD_NAME;
            if (W != hVar) {
                if (W != h.END_OBJECT) {
                    deserializationContext.p0(this, hVar, (String) null, new Object[0]);
                } else {
                    return;
                }
            }
            str = jsonParser.V();
        }
        while (str != null) {
            Object a10 = iVar.a(str, deserializationContext);
            h t12 = jsonParser.t1();
            Set<String> set = this.f9839p;
            if (set == null || !set.contains(str)) {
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
                    if (z10) {
                        bVar.b(a10, obj);
                    } else {
                        map.put(a10, obj);
                    }
                } catch (k e10) {
                    J(deserializationContext, bVar, a10, e10);
                } catch (Exception e11) {
                    F(e11, map, str);
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
    }

    /* access modifiers changed from: protected */
    public final void _readAndBindStringKeyMap(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        boolean z10;
        b bVar;
        String str;
        Object obj;
        f<Object> fVar = this.f9833j;
        c cVar = this.f9834k;
        if (fVar.l() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar = new b(this.f9928d.k().p(), map);
        } else {
            bVar = null;
        }
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else {
            h W = jsonParser.W();
            if (W != h.END_OBJECT) {
                h hVar = h.FIELD_NAME;
                if (W != hVar) {
                    deserializationContext.p0(this, hVar, (String) null, new Object[0]);
                }
                str = jsonParser.V();
            } else {
                return;
            }
        }
        while (str != null) {
            h t12 = jsonParser.t1();
            Set<String> set = this.f9839p;
            if (set == null || !set.contains(str)) {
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
                    if (z10) {
                        bVar.b(str, obj);
                    } else {
                        map.put(str, obj);
                    }
                } catch (k e10) {
                    J(deserializationContext, bVar, str, e10);
                } catch (Exception e11) {
                    F(e11, map, str);
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
    }

    /* access modifiers changed from: protected */
    public final void _readAndUpdate(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        i iVar = this.f9831h;
        f<Object> fVar = this.f9833j;
        c cVar = this.f9834k;
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else {
            h W = jsonParser.W();
            if (W != h.END_OBJECT) {
                h hVar = h.FIELD_NAME;
                if (W != hVar) {
                    deserializationContext.p0(this, hVar, (String) null, new Object[0]);
                }
                str = jsonParser.V();
            } else {
                return;
            }
        }
        while (str != null) {
            Object a10 = iVar.a(str, deserializationContext);
            h t12 = jsonParser.t1();
            Set<String> set = this.f9839p;
            if (set == null || !set.contains(str)) {
                try {
                    if (t12 != h.VALUE_NULL) {
                        Object obj2 = map.get(a10);
                        if (obj2 != null) {
                            obj = fVar.e(jsonParser, deserializationContext, obj2);
                        } else if (cVar == null) {
                            obj = fVar.d(jsonParser, deserializationContext);
                        } else {
                            obj = fVar.f(jsonParser, deserializationContext, cVar);
                        }
                        if (obj != obj2) {
                            map.put(a10, obj);
                        }
                    } else if (!this.f9931g) {
                        map.put(a10, this.f9929e.b(deserializationContext));
                    }
                } catch (Exception e10) {
                    F(e10, map, str);
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
    }

    /* access modifiers changed from: protected */
    public final void _readAndUpdateStringKeyMap(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        f<Object> fVar = this.f9833j;
        c cVar = this.f9834k;
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else {
            h W = jsonParser.W();
            if (W != h.END_OBJECT) {
                h hVar = h.FIELD_NAME;
                if (W != hVar) {
                    deserializationContext.p0(this, hVar, (String) null, new Object[0]);
                }
                str = jsonParser.V();
            } else {
                return;
            }
        }
        while (str != null) {
            h t12 = jsonParser.t1();
            Set<String> set = this.f9839p;
            if (set == null || !set.contains(str)) {
                try {
                    if (t12 != h.VALUE_NULL) {
                        Object obj2 = map.get(str);
                        if (obj2 != null) {
                            obj = fVar.e(jsonParser, deserializationContext, obj2);
                        } else if (cVar == null) {
                            obj = fVar.d(jsonParser, deserializationContext);
                        } else {
                            obj = fVar.f(jsonParser, deserializationContext, cVar);
                        }
                        if (obj != obj2) {
                            map.put(str, obj);
                        }
                    } else if (!this.f9931g) {
                        map.put(str, this.f9929e.b(deserializationContext));
                    }
                } catch (Exception e10) {
                    F(e10, map, str);
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
    }

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        f fVar;
        d a10;
        JsonIgnoreProperties.Value G;
        i iVar = this.f9831h;
        if (iVar == null) {
            iVar = deserializationContext.u(this.f9928d.o(), cVar);
        } else if (iVar instanceof com.fasterxml.jackson.databind.deser.c) {
            iVar = ((com.fasterxml.jackson.databind.deser.c) iVar).a(deserializationContext, cVar);
        }
        i iVar2 = iVar;
        f fVar2 = this.f9833j;
        if (cVar != null) {
            fVar2 = s(deserializationContext, cVar, fVar2);
        }
        JavaType k10 = this.f9928d.k();
        if (fVar2 == null) {
            fVar = deserializationContext.s(k10, cVar);
        } else {
            fVar = deserializationContext.O(fVar2, cVar, k10);
        }
        f fVar3 = fVar;
        c cVar2 = this.f9834k;
        if (cVar2 != null) {
            cVar2 = cVar2.g(cVar);
        }
        c cVar3 = cVar2;
        Set<String> set = this.f9839p;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (!(!StdDeserializer._neitherNull(z10, cVar) || (a10 = cVar.a()) == null || (G = z10.G(a10)) == null)) {
            Set<String> c10 = G.c();
            if (!c10.isEmpty()) {
                if (set == null) {
                    set = new HashSet<>();
                } else {
                    set = new HashSet<>(set);
                }
                for (String add : c10) {
                    set.add(add);
                }
            }
        }
        return L(iVar2, cVar3, fVar3, q(deserializationContext, cVar, fVar3), set);
    }

    public void c(DeserializationContext deserializationContext) throws JsonMappingException {
        if (this.f9835l.i()) {
            JavaType y10 = this.f9835l.y(deserializationContext.d());
            if (y10 == null) {
                JavaType javaType = this.f9928d;
                deserializationContext.i(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", new Object[]{javaType, this.f9835l.getClass().getName()}));
            }
            this.f9836m = t(deserializationContext, y10, (com.fasterxml.jackson.databind.c) null);
        } else if (this.f9835l.g()) {
            JavaType v10 = this.f9835l.v(deserializationContext.d());
            if (v10 == null) {
                JavaType javaType2 = this.f9928d;
                deserializationContext.i(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", new Object[]{javaType2, this.f9835l.getClass().getName()}));
            }
            this.f9836m = t(deserializationContext, v10, (com.fasterxml.jackson.databind.c) null);
        }
        if (this.f9835l.e()) {
            this.f9837n = o.c(deserializationContext, this.f9835l, this.f9835l.z(deserializationContext.d()), deserializationContext.a0(com.fasterxml.jackson.databind.j.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this.f9832i = _isStdKeyDeser(this.f9928d, this.f9831h);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.e(jsonParser, deserializationContext);
    }

    public boolean n() {
        return this.f9833j == null && this.f9831h == null && this.f9834k == null && this.f9839p == null;
    }

    public JavaType x() {
        return this.f9928d;
    }

    protected MapDeserializer(MapDeserializer mapDeserializer, i iVar, f<Object> fVar, c cVar, com.fasterxml.jackson.databind.deser.i iVar2, Set<String> set) {
        super((e<?>) mapDeserializer, iVar2, mapDeserializer.f9930f);
        this.f9831h = iVar;
        this.f9833j = fVar;
        this.f9834k = cVar;
        this.f9835l = mapDeserializer.f9835l;
        this.f9837n = mapDeserializer.f9837n;
        this.f9836m = mapDeserializer.f9836m;
        this.f9838o = mapDeserializer.f9838o;
        this.f9839p = set;
        this.f9832i = _isStdKeyDeser(this.f9928d, iVar);
    }
}
