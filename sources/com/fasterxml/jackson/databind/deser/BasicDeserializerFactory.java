package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.cfg.c;
import com.fasterxml.jackson.databind.deser.impl.CreatorCollector;
import com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers;
import com.fasterxml.jackson.databind.deser.std.CollectionDeserializer;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers;
import com.fasterxml.jackson.databind.deser.std.EnumDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer;
import com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers;
import com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers;
import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import com.fasterxml.jackson.databind.deser.std.m;
import com.fasterxml.jackson.databind.deser.std.o;
import com.fasterxml.jackson.databind.deser.std.r;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.BasicBeanDescription;
import com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicReference;

public abstract class BasicDeserializerFactory extends f implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f9573c = Object.class;

    /* renamed from: d  reason: collision with root package name */
    private static final Class<?> f9574d = String.class;

    /* renamed from: e  reason: collision with root package name */
    private static final Class<?> f9575e = CharSequence.class;

    /* renamed from: f  reason: collision with root package name */
    private static final Class<?> f9576f = Iterable.class;

    /* renamed from: g  reason: collision with root package name */
    private static final Class<?> f9577g = Map.Entry.class;

    /* renamed from: h  reason: collision with root package name */
    protected static final n f9578h = new n("@JsonUnwrapped");

    /* renamed from: i  reason: collision with root package name */
    static final HashMap<String, Class<? extends Map>> f9579i;

    /* renamed from: j  reason: collision with root package name */
    static final HashMap<String, Class<? extends Collection>> f9580j;

    /* renamed from: b  reason: collision with root package name */
    protected final c f9581b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9582a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.fasterxml.jackson.annotation.f$a[] r0 = com.fasterxml.jackson.annotation.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9582a = r0
                com.fasterxml.jackson.annotation.f$a r1 = com.fasterxml.jackson.annotation.f.a.DELEGATING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9582a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.f$a r1 = com.fasterxml.jackson.annotation.f.a.PROPERTIES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9582a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.f$a r1 = com.fasterxml.jackson.annotation.f.a.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.a.<clinit>():void");
        }
    }

    static {
        HashMap<String, Class<? extends Map>> hashMap = new HashMap<>();
        f9579i = hashMap;
        hashMap.put(Map.class.getName(), LinkedHashMap.class);
        hashMap.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
        hashMap.put(SortedMap.class.getName(), TreeMap.class);
        hashMap.put(NavigableMap.class.getName(), TreeMap.class);
        hashMap.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
        HashMap<String, Class<? extends Collection>> hashMap2 = new HashMap<>();
        f9580j = hashMap2;
        hashMap2.put(Collection.class.getName(), ArrayList.class);
        hashMap2.put(List.class.getName(), ArrayList.class);
        hashMap2.put(Set.class.getName(), HashSet.class);
        hashMap2.put(SortedSet.class.getName(), TreeSet.class);
        hashMap2.put(Queue.class.getName(), LinkedList.class);
        hashMap2.put("java.util.Deque", LinkedList.class);
        hashMap2.put("java.util.NavigableSet", TreeSet.class);
    }

    protected BasicDeserializerFactory(c cVar) {
        this.f9581b = cVar;
    }

    private boolean _checkIfCreatorPropertyBased(AnnotationIntrospector annotationIntrospector, h hVar, j jVar) {
        String name;
        if ((jVar != null && jVar.J()) || annotationIntrospector.o(hVar.t(0)) != null) {
            return true;
        }
        if (jVar == null || (name = jVar.getName()) == null || name.isEmpty() || !jVar.m()) {
            return false;
        }
        return true;
    }

    private void _checkImplicitlyNamedConstructors(DeserializationContext deserializationContext, b bVar, VisibilityChecker<?> visibilityChecker, AnnotationIntrospector annotationIntrospector, CreatorCollector creatorCollector, List<h> list) throws JsonMappingException {
        int i10;
        Iterator<h> it = list.iterator();
        h hVar = null;
        h hVar2 = null;
        SettableBeanProperty[] settableBeanPropertyArr = null;
        while (true) {
            if (!it.hasNext()) {
                hVar = hVar2;
                break;
            }
            h next = it.next();
            if (visibilityChecker.e(next)) {
                int v10 = next.v();
                SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[v10];
                int i11 = 0;
                while (true) {
                    if (i11 < v10) {
                        g t10 = next.t(i11);
                        n _findParamName = _findParamName(t10, annotationIntrospector);
                        if (_findParamName == null || _findParamName.h()) {
                            break;
                        }
                        settableBeanPropertyArr2[i11] = n(deserializationContext, bVar, _findParamName, t10.q(), t10, (JacksonInject.Value) null);
                        i11++;
                    } else if (hVar2 != null) {
                        break;
                    } else {
                        hVar2 = next;
                        settableBeanPropertyArr = settableBeanPropertyArr2;
                    }
                }
            }
        }
        if (hVar != null) {
            creatorCollector.f(hVar, false, settableBeanPropertyArr);
            BasicBeanDescription basicBeanDescription = (BasicBeanDescription) bVar;
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                n d10 = settableBeanProperty.d();
                if (!basicBeanDescription.I(d10)) {
                    basicBeanDescription.D(p.L(deserializationContext.d(), settableBeanProperty.a(), d10));
                }
            }
        }
    }

    private i _createEnumKeyDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        DeserializationConfig C = deserializationContext.d();
        Class<?> p10 = javaType.p();
        b Z = C.Z(javaType);
        i s10 = s(deserializationContext, Z.u());
        if (s10 != null) {
            return s10;
        }
        f<?> _findCustomEnumDeserializer = _findCustomEnumDeserializer(p10, C, Z);
        if (_findCustomEnumDeserializer != null) {
            return m.b(C, javaType, _findCustomEnumDeserializer);
        }
        f<Object> r10 = r(deserializationContext, Z.u());
        if (r10 != null) {
            return m.b(C, javaType, r10);
        }
        com.fasterxml.jackson.databind.util.i o10 = o(p10, C, Z.j());
        for (e next : Z.w()) {
            if (_hasCreatorAnnotation(deserializationContext, next)) {
                if (next.v() != 1 || !next.D().isAssignableFrom(p10)) {
                    throw new IllegalArgumentException("Unsuitable method (" + next + ") decorated with @JsonCreator (for Enum type " + p10.getName() + ")");
                } else if (next.x(0) == String.class) {
                    if (C.b()) {
                        ClassUtil.c(next.m(), deserializationContext.a0(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return m.d(o10, next);
                } else {
                    throw new IllegalArgumentException("Parameter #0 type for factory method (" + next + ") not suitable, must be java.lang.String");
                }
            }
        }
        return m.c(o10);
    }

    private n _findParamName(g gVar, AnnotationIntrospector annotationIntrospector) {
        if (gVar == null || annotationIntrospector == null) {
            return null;
        }
        n t10 = annotationIntrospector.t(gVar);
        if (t10 != null) {
            return t10;
        }
        String n10 = annotationIntrospector.n(gVar);
        if (n10 == null || n10.isEmpty()) {
            return null;
        }
        return n.a(n10);
    }

    private ValueInstantiator _findStdValueInstantiator(DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        Class<?> s10 = bVar.s();
        if (s10 == JsonLocation.class) {
            return new JsonLocationInstantiator();
        }
        if (Collection.class.isAssignableFrom(s10)) {
            Set set = Collections.EMPTY_SET;
            if (set.getClass() == s10) {
                return new com.fasterxml.jackson.databind.util.g(set);
            }
            List list = Collections.EMPTY_LIST;
            if (list.getClass() == s10) {
                return new com.fasterxml.jackson.databind.util.g(list);
            }
            return null;
        } else if (!Map.class.isAssignableFrom(s10) || Collections.EMPTY_MAP.getClass() != s10) {
            return null;
        } else {
            return new com.fasterxml.jackson.databind.util.g(Collections.EMPTY_MAP);
        }
    }

    private JavaType _mapAbstractType2(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        Class<?> p10 = javaType.p();
        if (!this.f9581b.d()) {
            return null;
        }
        for (com.fasterxml.jackson.databind.a a10 : this.f9581b.a()) {
            JavaType a11 = a10.a(deserializationConfig, javaType);
            if (a11 != null && !a11.x(p10)) {
                return a11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01bc A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void _addDeserializerConstructors(com.fasterxml.jackson.databind.DeserializationContext r27, com.fasterxml.jackson.databind.b r28, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?> r29, com.fasterxml.jackson.databind.AnnotationIntrospector r30, com.fasterxml.jackson.databind.deser.impl.CreatorCollector r31, java.util.Map<com.fasterxml.jackson.databind.introspect.h, com.fasterxml.jackson.databind.introspect.j[]> r32) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r26 = this;
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r0 = r32
            boolean r1 = r28.C()
            if (r1 == 0) goto L_0x0015
            return
        L_0x0015:
            com.fasterxml.jackson.databind.introspect.b r1 = r28.d()
            if (r1 == 0) goto L_0x002a
            boolean r2 = r31.i()
            if (r2 == 0) goto L_0x0027
            boolean r2 = r7._hasCreatorAnnotation(r8, r1)
            if (r2 == 0) goto L_0x002a
        L_0x0027:
            r12.l(r1)
        L_0x002a:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.List r2 = r28.v()
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L_0x0038:
            boolean r4 = r2.hasNext()
            r14 = 2
            r15 = 0
            r6 = 1
            if (r4 == 0) goto L_0x009c
            java.lang.Object r4 = r2.next()
            com.fasterxml.jackson.databind.introspect.b r4 = (com.fasterxml.jackson.databind.introspect.b) r4
            com.fasterxml.jackson.databind.DeserializationConfig r5 = r27.d()
            com.fasterxml.jackson.annotation.f$a r5 = r11.e(r5, r4)
            com.fasterxml.jackson.annotation.f$a r13 = com.fasterxml.jackson.annotation.f.a.DISABLED
            if (r13 != r5) goto L_0x0054
            goto L_0x0038
        L_0x0054:
            if (r5 != 0) goto L_0x006a
            boolean r5 = r10.e(r4)
            if (r5 == 0) goto L_0x0038
            java.lang.Object r5 = r0.get(r4)
            com.fasterxml.jackson.databind.introspect.j[] r5 = (com.fasterxml.jackson.databind.introspect.j[]) r5
            com.fasterxml.jackson.databind.deser.impl.a r4 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r4, r5)
            r1.add(r4)
            goto L_0x0038
        L_0x006a:
            int[] r13 = com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.a.f9582a
            int r5 = r5.ordinal()
            r5 = r13[r5]
            if (r5 == r6) goto L_0x0092
            if (r5 == r14) goto L_0x0084
            java.lang.Object r5 = r0.get(r4)
            com.fasterxml.jackson.databind.introspect.j[] r5 = (com.fasterxml.jackson.databind.introspect.j[]) r5
            com.fasterxml.jackson.databind.deser.impl.a r4 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r4, r5)
            r7._addExplicitAnyCreator(r8, r9, r12, r4)
            goto L_0x0099
        L_0x0084:
            java.lang.Object r5 = r0.get(r4)
            com.fasterxml.jackson.databind.introspect.j[] r5 = (com.fasterxml.jackson.databind.introspect.j[]) r5
            com.fasterxml.jackson.databind.deser.impl.a r4 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r4, r5)
            r7._addExplicitPropertyCreator(r8, r9, r12, r4)
            goto L_0x0099
        L_0x0092:
            com.fasterxml.jackson.databind.deser.impl.a r4 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r4, r15)
            r7._addExplicitDelegatingCreator(r8, r9, r12, r4)
        L_0x0099:
            int r3 = r3 + 1
            goto L_0x0038
        L_0x009c:
            if (r3 <= 0) goto L_0x009f
            return
        L_0x009f:
            java.util.Iterator r13 = r1.iterator()
            r17 = r15
        L_0x00a5:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x01fa
            java.lang.Object r0 = r13.next()
            r5 = r0
            com.fasterxml.jackson.databind.deser.impl.a r5 = (com.fasterxml.jackson.databind.deser.impl.a) r5
            int r4 = r5.g()
            com.fasterxml.jackson.databind.introspect.h r3 = r5.b()
            if (r4 != r6) goto L_0x010b
            r2 = 0
            com.fasterxml.jackson.databind.introspect.j r0 = r5.j(r2)
            boolean r1 = r7._checkIfCreatorPropertyBased(r11, r3, r0)
            if (r1 == 0) goto L_0x00f5
            com.fasterxml.jackson.databind.deser.SettableBeanProperty[] r4 = new com.fasterxml.jackson.databind.deser.SettableBeanProperty[r6]
            com.fasterxml.jackson.databind.n r16 = r5.h(r2)
            r18 = 0
            com.fasterxml.jackson.databind.introspect.g r19 = r5.i(r2)
            com.fasterxml.jackson.annotation.JacksonInject$Value r20 = r5.f(r2)
            r0 = r26
            r1 = r27
            r5 = 0
            r2 = r28
            r15 = r3
            r3 = r16
            r14 = r4
            r4 = r18
            r5 = r19
            r18 = 1
            r6 = r20
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r0 = r0.n(r1, r2, r3, r4, r5, r6)
            r1 = 0
            r14[r1] = r0
            r12.f(r15, r1, r14)
            goto L_0x0107
        L_0x00f5:
            r15 = r3
            r1 = 0
            r18 = 1
            boolean r2 = r10.e(r15)
            r7._handleSingleArgumentCreator(r12, r15, r1, r2)
            if (r0 == 0) goto L_0x0107
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder r0 = (com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) r0
            r0.c0()
        L_0x0107:
            r24 = r13
            goto L_0x01bc
        L_0x010b:
            r15 = r3
            r18 = 1
            r0 = -1
            com.fasterxml.jackson.databind.deser.SettableBeanProperty[] r14 = new com.fasterxml.jackson.databind.deser.SettableBeanProperty[r4]
            r3 = 0
            r6 = -1
            r19 = 0
            r20 = 0
        L_0x0117:
            if (r3 >= r4) goto L_0x0199
            com.fasterxml.jackson.databind.introspect.g r2 = r15.t(r3)
            com.fasterxml.jackson.databind.introspect.j r0 = r5.j(r3)
            com.fasterxml.jackson.annotation.JacksonInject$Value r21 = r11.o(r2)
            if (r0 != 0) goto L_0x012a
            r22 = 0
            goto L_0x0130
        L_0x012a:
            com.fasterxml.jackson.databind.n r1 = r0.d()
            r22 = r1
        L_0x0130:
            if (r0 == 0) goto L_0x015a
            boolean r0 = r0.J()
            if (r0 == 0) goto L_0x015a
            int r19 = r19 + 1
            r0 = r26
            r1 = r27
            r32 = r2
            r2 = r28
            r23 = r3
            r3 = r22
            r10 = r4
            r4 = r23
            r24 = r13
            r13 = r5
            r5 = r32
            r25 = r13
            r13 = r6
            r6 = r21
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r0 = r0.n(r1, r2, r3, r4, r5, r6)
            r14[r23] = r0
            goto L_0x017c
        L_0x015a:
            r32 = r2
            r23 = r3
            r10 = r4
            r25 = r5
            r24 = r13
            r13 = r6
            if (r21 == 0) goto L_0x017e
            int r20 = r20 + 1
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r22
            r4 = r23
            r5 = r32
            r6 = r21
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r0 = r0.n(r1, r2, r3, r4, r5, r6)
            r14[r23] = r0
        L_0x017c:
            r6 = r13
            goto L_0x018e
        L_0x017e:
            r0 = r32
            com.fasterxml.jackson.databind.util.m r1 = r11.W(r0)
            if (r1 == 0) goto L_0x018a
            r7._reportUnwrappedCreatorProperty(r8, r9, r0)
            goto L_0x017c
        L_0x018a:
            if (r13 >= 0) goto L_0x017c
            r6 = r23
        L_0x018e:
            int r3 = r23 + 1
            r4 = r10
            r13 = r24
            r5 = r25
            r10 = r29
            goto L_0x0117
        L_0x0199:
            r10 = r4
            r25 = r5
            r24 = r13
            r13 = r6
            int r0 = r19 + 0
            if (r19 > 0) goto L_0x01a9
            if (r20 <= 0) goto L_0x01a6
            goto L_0x01a9
        L_0x01a6:
            r0 = 2
            r3 = 0
            goto L_0x01e4
        L_0x01a9:
            int r0 = r0 + r20
            if (r0 != r10) goto L_0x01b2
            r0 = 0
            r12.f(r15, r0, r14)
            goto L_0x01bc
        L_0x01b2:
            r0 = 0
            if (r19 != 0) goto L_0x01c5
            int r1 = r20 + 1
            if (r1 != r10) goto L_0x01c5
            r12.b(r15, r0, r14, r0)
        L_0x01bc:
            r10 = r29
            r13 = r24
            r6 = 1
            r14 = 2
            r15 = 0
            goto L_0x00a5
        L_0x01c5:
            r0 = r25
            com.fasterxml.jackson.databind.n r0 = r0.d(r13)
            if (r0 == 0) goto L_0x01d3
            boolean r0 = r0.h()
            if (r0 == 0) goto L_0x01a6
        L_0x01d3:
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            r3 = 0
            r1[r3] = r2
            r1[r18] = r15
            java.lang.String r2 = "Argument #%d of constructor %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator"
            r8.h0(r9, r2, r1)
        L_0x01e4:
            boolean r1 = r31.i()
            if (r1 != 0) goto L_0x01bc
            if (r17 != 0) goto L_0x01f2
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            goto L_0x01f4
        L_0x01f2:
            r1 = r17
        L_0x01f4:
            r1.add(r15)
            r17 = r1
            goto L_0x01bc
        L_0x01fa:
            if (r17 == 0) goto L_0x0219
            boolean r0 = r31.j()
            if (r0 != 0) goto L_0x0219
            boolean r0 = r31.k()
            if (r0 != 0) goto L_0x0219
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r17
            r0._checkImplicitlyNamedConstructors(r1, r2, r3, r4, r5, r6)
        L_0x0219:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory._addDeserializerConstructors(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.introspect.VisibilityChecker, com.fasterxml.jackson.databind.AnnotationIntrospector, com.fasterxml.jackson.databind.deser.impl.CreatorCollector, java.util.Map):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.fasterxml.jackson.databind.introspect.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: com.fasterxml.jackson.databind.introspect.j[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.fasterxml.jackson.databind.introspect.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.fasterxml.jackson.databind.introspect.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v0, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v0, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: com.fasterxml.jackson.databind.n} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v1, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v2, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v3, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: com.fasterxml.jackson.databind.n} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v4, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v5, resolved type: com.fasterxml.jackson.databind.introspect.j} */
    /* JADX WARNING: type inference failed for: r22v2 */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void _addDeserializerFactoryMethods(com.fasterxml.jackson.databind.DeserializationContext r27, com.fasterxml.jackson.databind.b r28, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?> r29, com.fasterxml.jackson.databind.AnnotationIntrospector r30, com.fasterxml.jackson.databind.deser.impl.CreatorCollector r31, java.util.Map<com.fasterxml.jackson.databind.introspect.h, com.fasterxml.jackson.databind.introspect.j[]> r32) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r26 = this;
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.List r1 = r28.w()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L_0x001c:
            boolean r3 = r1.hasNext()
            r15 = 2
            r6 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0087
            java.lang.Object r3 = r1.next()
            com.fasterxml.jackson.databind.introspect.e r3 = (com.fasterxml.jackson.databind.introspect.e) r3
            com.fasterxml.jackson.databind.DeserializationConfig r4 = r27.d()
            com.fasterxml.jackson.annotation.f$a r4 = r11.e(r4, r3)
            int r14 = r3.v()
            if (r4 != 0) goto L_0x0049
            if (r14 != r5) goto L_0x001c
            boolean r4 = r10.e(r3)
            if (r4 == 0) goto L_0x001c
            com.fasterxml.jackson.databind.deser.impl.a r3 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r3, r6)
            r0.add(r3)
            goto L_0x001c
        L_0x0049:
            com.fasterxml.jackson.annotation.f$a r6 = com.fasterxml.jackson.annotation.f.a.DISABLED
            if (r4 != r6) goto L_0x004e
            goto L_0x001c
        L_0x004e:
            if (r14 != 0) goto L_0x0054
            r12.l(r3)
            goto L_0x001c
        L_0x0054:
            int[] r6 = com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.a.f9582a
            int r4 = r4.ordinal()
            r4 = r6[r4]
            if (r4 == r5) goto L_0x007c
            if (r4 == r15) goto L_0x006e
            java.lang.Object r4 = r13.get(r3)
            com.fasterxml.jackson.databind.introspect.j[] r4 = (com.fasterxml.jackson.databind.introspect.j[]) r4
            com.fasterxml.jackson.databind.deser.impl.a r3 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r3, r4)
            r7._addExplicitAnyCreator(r8, r9, r12, r3)
            goto L_0x0084
        L_0x006e:
            java.lang.Object r4 = r13.get(r3)
            com.fasterxml.jackson.databind.introspect.j[] r4 = (com.fasterxml.jackson.databind.introspect.j[]) r4
            com.fasterxml.jackson.databind.deser.impl.a r3 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r3, r4)
            r7._addExplicitPropertyCreator(r8, r9, r12, r3)
            goto L_0x0084
        L_0x007c:
            r6 = 0
            com.fasterxml.jackson.databind.deser.impl.a r3 = com.fasterxml.jackson.databind.deser.impl.a.a(r11, r3, r6)
            r7._addExplicitDelegatingCreator(r8, r9, r12, r3)
        L_0x0084:
            int r2 = r2 + 1
            goto L_0x001c
        L_0x0087:
            if (r2 <= 0) goto L_0x008a
            return
        L_0x008a:
            java.util.Iterator r14 = r0.iterator()
        L_0x008e:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L_0x019a
            java.lang.Object r0 = r14.next()
            com.fasterxml.jackson.databind.deser.impl.a r0 = (com.fasterxml.jackson.databind.deser.impl.a) r0
            int r4 = r0.g()
            com.fasterxml.jackson.databind.introspect.h r3 = r0.b()
            java.lang.Object r1 = r13.get(r3)
            r16 = r1
            com.fasterxml.jackson.databind.introspect.j[] r16 = (com.fasterxml.jackson.databind.introspect.j[]) r16
            if (r4 == r5) goto L_0x00ad
            goto L_0x008e
        L_0x00ad:
            r1 = 0
            com.fasterxml.jackson.databind.introspect.j r0 = r0.j(r1)
            boolean r2 = r7._checkIfCreatorPropertyBased(r11, r3, r0)
            if (r2 != 0) goto L_0x00c7
            boolean r2 = r10.e(r3)
            r7._handleSingleArgumentCreator(r12, r3, r1, r2)
            if (r0 == 0) goto L_0x008e
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder r0 = (com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) r0
            r0.c0()
            goto L_0x008e
        L_0x00c7:
            com.fasterxml.jackson.databind.deser.SettableBeanProperty[] r2 = new com.fasterxml.jackson.databind.deser.SettableBeanProperty[r4]
            r19 = r6
            r1 = 0
            r17 = 0
            r18 = 0
        L_0x00d0:
            if (r1 >= r4) goto L_0x0157
            com.fasterxml.jackson.databind.introspect.g r0 = r3.t(r1)
            if (r16 != 0) goto L_0x00db
            r20 = r6
            goto L_0x00dd
        L_0x00db:
            r20 = r16[r1]
        L_0x00dd:
            com.fasterxml.jackson.annotation.JacksonInject$Value r21 = r11.o(r0)
            if (r20 != 0) goto L_0x00e6
            r22 = r6
            goto L_0x00ea
        L_0x00e6:
            com.fasterxml.jackson.databind.n r22 = r20.d()
        L_0x00ea:
            if (r20 == 0) goto L_0x0114
            boolean r20 = r20.J()
            if (r20 == 0) goto L_0x0114
            int r17 = r17 + 1
            r20 = r0
            r0 = r26
            r23 = r1
            r1 = r27
            r15 = r2
            r2 = r28
            r10 = r3
            r3 = r22
            r13 = r4
            r4 = r23
            r24 = 1
            r5 = r20
            r25 = r6
            r6 = r21
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r0 = r0.n(r1, r2, r3, r4, r5, r6)
            r15[r23] = r0
            goto L_0x0148
        L_0x0114:
            r20 = r0
            r23 = r1
            r15 = r2
            r10 = r3
            r13 = r4
            r25 = r6
            r24 = 1
            if (r21 == 0) goto L_0x0138
            int r18 = r18 + 1
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r22
            r4 = r23
            r5 = r20
            r6 = r21
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r0 = r0.n(r1, r2, r3, r4, r5, r6)
            r15[r23] = r0
            goto L_0x0148
        L_0x0138:
            r0 = r20
            com.fasterxml.jackson.databind.util.m r1 = r11.W(r0)
            if (r1 == 0) goto L_0x0144
            r7._reportUnwrappedCreatorProperty(r8, r9, r0)
            goto L_0x0148
        L_0x0144:
            if (r19 != 0) goto L_0x0148
            r19 = r0
        L_0x0148:
            int r1 = r23 + 1
            r3 = r10
            r4 = r13
            r2 = r15
            r6 = r25
            r5 = 1
            r15 = 2
            r10 = r29
            r13 = r32
            goto L_0x00d0
        L_0x0157:
            r15 = r2
            r10 = r3
            r13 = r4
            r25 = r6
            r24 = 1
            int r0 = r17 + 0
            if (r17 > 0) goto L_0x0168
            if (r18 <= 0) goto L_0x0165
            goto L_0x0168
        L_0x0165:
            r0 = 0
        L_0x0166:
            r1 = 2
            goto L_0x0190
        L_0x0168:
            int r0 = r0 + r18
            if (r0 != r13) goto L_0x0171
            r0 = 0
            r12.f(r10, r0, r15)
            goto L_0x0166
        L_0x0171:
            r0 = 0
            if (r17 != 0) goto L_0x017c
            int r1 = r18 + 1
            if (r1 != r13) goto L_0x017c
            r12.b(r10, r0, r15, r0)
            goto L_0x0166
        L_0x017c:
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int r3 = r19.q()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2[r0] = r3
            r2[r24] = r10
            java.lang.String r3 = "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator"
            r8.h0(r9, r3, r2)
        L_0x0190:
            r10 = r29
            r13 = r32
            r6 = r25
            r5 = 1
            r15 = 2
            goto L_0x008e
        L_0x019a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory._addDeserializerFactoryMethods(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.introspect.VisibilityChecker, com.fasterxml.jackson.databind.AnnotationIntrospector, com.fasterxml.jackson.databind.deser.impl.CreatorCollector, java.util.Map):void");
    }

    /* access modifiers changed from: protected */
    public void _addExplicitAnyCreator(DeserializationContext deserializationContext, b bVar, CreatorCollector creatorCollector, com.fasterxml.jackson.databind.deser.impl.a aVar) throws JsonMappingException {
        boolean z10;
        if (1 != aVar.g()) {
            int e10 = aVar.e();
            if (e10 < 0 || aVar.h(e10) != null) {
                _addExplicitPropertyCreator(deserializationContext, bVar, creatorCollector, aVar);
            } else {
                _addExplicitDelegatingCreator(deserializationContext, bVar, creatorCollector, aVar);
            }
        } else {
            g i10 = aVar.i(0);
            JacksonInject.Value f10 = aVar.f(0);
            n c10 = aVar.c(0);
            j j10 = aVar.j(0);
            if (c10 == null && f10 == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 && j10 != null) {
                c10 = aVar.h(0);
                if (c10 == null || !j10.m()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            n nVar = c10;
            if (z10) {
                creatorCollector.f(aVar.b(), true, new SettableBeanProperty[]{n(deserializationContext, bVar, nVar, 0, i10, f10)});
                return;
            }
            _handleSingleArgumentCreator(creatorCollector, aVar.b(), true, true);
            if (j10 != null) {
                ((POJOPropertyBuilder) j10).c0();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addExplicitDelegatingCreator(DeserializationContext deserializationContext, b bVar, CreatorCollector creatorCollector, com.fasterxml.jackson.databind.deser.impl.a aVar) throws JsonMappingException {
        DeserializationContext deserializationContext2 = deserializationContext;
        b bVar2 = bVar;
        CreatorCollector creatorCollector2 = creatorCollector;
        com.fasterxml.jackson.databind.deser.impl.a aVar2 = aVar;
        int g10 = aVar.g();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[g10];
        int i10 = -1;
        for (int i11 = 0; i11 < g10; i11++) {
            g i12 = aVar2.i(i11);
            JacksonInject.Value f10 = aVar2.f(i11);
            if (f10 != null) {
                settableBeanPropertyArr[i11] = n(deserializationContext, bVar, (n) null, i11, i12, f10);
            } else if (i10 < 0) {
                i10 = i11;
            } else {
                deserializationContext2.h0(bVar2, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", Integer.valueOf(i10), Integer.valueOf(i11), aVar2);
            }
        }
        if (i10 < 0) {
            deserializationContext2.h0(bVar2, "No argument left as delegating for Creator %s: exactly one required", aVar2);
        }
        if (g10 == 1) {
            _handleSingleArgumentCreator(creatorCollector2, aVar.b(), true, true);
            j j10 = aVar2.j(0);
            if (j10 != null) {
                ((POJOPropertyBuilder) j10).c0();
                return;
            }
            return;
        }
        creatorCollector2.b(aVar.b(), true, settableBeanPropertyArr, i10);
    }

    /* access modifiers changed from: protected */
    public void _addExplicitPropertyCreator(DeserializationContext deserializationContext, b bVar, CreatorCollector creatorCollector, com.fasterxml.jackson.databind.deser.impl.a aVar) throws JsonMappingException {
        int g10 = aVar.g();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[g10];
        for (int i10 = 0; i10 < g10; i10++) {
            JacksonInject.Value f10 = aVar.f(i10);
            g i11 = aVar.i(i10);
            n h10 = aVar.h(i10);
            if (h10 == null) {
                if (deserializationContext.z().W(i11) != null) {
                    _reportUnwrappedCreatorProperty(deserializationContext, bVar, i11);
                }
                h10 = aVar.d(i10);
                if (h10 == null && f10 == null) {
                    deserializationContext.h0(bVar, "Argument #%d has no property name, is not Injectable: can not use as Creator %s", Integer.valueOf(i10), aVar);
                }
            }
            settableBeanPropertyArr[i10] = n(deserializationContext, bVar, h10, i10, i11, f10);
        }
        creatorCollector.f(aVar.b(), true, settableBeanPropertyArr);
    }

    /* access modifiers changed from: protected */
    public ValueInstantiator _constructDefaultValueInstantiator(DeserializationContext deserializationContext, b bVar) throws JsonMappingException {
        CreatorCollector creatorCollector = new CreatorCollector(bVar, deserializationContext.d());
        AnnotationIntrospector z10 = deserializationContext.z();
        VisibilityChecker<?> t10 = deserializationContext.d().t(bVar.s(), bVar.u());
        Map<h, j[]> _findCreatorsFromProperties = _findCreatorsFromProperties(deserializationContext, bVar);
        _addDeserializerFactoryMethods(deserializationContext, bVar, t10, z10, creatorCollector, _findCreatorsFromProperties);
        if (bVar.z().B()) {
            _addDeserializerConstructors(deserializationContext, bVar, t10, z10, creatorCollector, _findCreatorsFromProperties);
        }
        return creatorCollector.h(deserializationContext);
    }

    /* access modifiers changed from: protected */
    public Map<h, j[]> _findCreatorsFromProperties(DeserializationContext deserializationContext, b bVar) throws JsonMappingException {
        Map<h, j[]> emptyMap = Collections.emptyMap();
        for (j next : bVar.o()) {
            Iterator<g> u10 = next.u();
            while (u10.hasNext()) {
                g next2 = u10.next();
                h r10 = next2.r();
                j[] jVarArr = emptyMap.get(r10);
                int q10 = next2.q();
                if (jVarArr == null) {
                    if (emptyMap.isEmpty()) {
                        emptyMap = new LinkedHashMap<>();
                    }
                    jVarArr = new j[r10.v()];
                    emptyMap.put(r10, jVarArr);
                } else if (jVarArr[q10] != null) {
                    deserializationContext.h0(bVar, "Conflict: parameter #%d of %s bound to more than one property; %s vs %s", Integer.valueOf(q10), r10, jVarArr[q10], next);
                }
                jVarArr[q10] = next;
            }
        }
        return emptyMap;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomArrayDeserializer(ArrayType arrayType, DeserializationConfig deserializationConfig, b bVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g h10 : this.f9581b.c()) {
            f<?> h11 = h10.h(arrayType, deserializationConfig, bVar, cVar, fVar);
            if (h11 != null) {
                return h11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<Object> _findCustomBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        for (g d10 : this.f9581b.c()) {
            f<?> d11 = d10.d(javaType, deserializationConfig, bVar);
            if (d11 != null) {
                return d11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomCollectionDeserializer(CollectionType collectionType, DeserializationConfig deserializationConfig, b bVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g g10 : this.f9581b.c()) {
            f<?> g11 = g10.g(collectionType, deserializationConfig, bVar, cVar, fVar);
            if (g11 != null) {
                return g11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomCollectionLikeDeserializer(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, b bVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g f10 : this.f9581b.c()) {
            f<?> f11 = f10.f(collectionLikeType, deserializationConfig, bVar, cVar, fVar);
            if (f11 != null) {
                return f11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomEnumDeserializer(Class<?> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        for (g b10 : this.f9581b.c()) {
            f<?> b11 = b10.b(cls, deserializationConfig, bVar);
            if (b11 != null) {
                return b11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomMapDeserializer(MapType mapType, DeserializationConfig deserializationConfig, b bVar, i iVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g i10 : this.f9581b.c()) {
            f<?> i11 = i10.i(mapType, deserializationConfig, bVar, iVar, cVar, fVar);
            if (i11 != null) {
                return i11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomMapLikeDeserializer(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, b bVar, i iVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g c10 : this.f9581b.c()) {
            f<?> c11 = c10.c(mapLikeType, deserializationConfig, bVar, iVar, cVar, fVar);
            if (c11 != null) {
                return c11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomReferenceDeserializer(ReferenceType referenceType, DeserializationConfig deserializationConfig, b bVar, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) throws JsonMappingException {
        for (g a10 : this.f9581b.c()) {
            f<?> a11 = a10.a(referenceType, deserializationConfig, bVar, cVar, fVar);
            if (a11 != null) {
                return a11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public f<?> _findCustomTreeNodeDeserializer(Class<? extends JsonNode> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        for (g e10 : this.f9581b.c()) {
            f<?> e11 = e10.e(cls, deserializationConfig, bVar);
            if (e11 != null) {
                return e11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public e _findJsonValueFor(DeserializationConfig deserializationConfig, JavaType javaType) {
        if (javaType == null) {
            return null;
        }
        return deserializationConfig.Z(javaType).k();
    }

    /* access modifiers changed from: protected */
    public JavaType _findRemappedType(DeserializationConfig deserializationConfig, Class<?> cls) throws JsonMappingException {
        JavaType m10 = m(deserializationConfig, deserializationConfig.f(cls));
        if (m10 == null || m10.x(cls)) {
            return null;
        }
        return m10;
    }

    /* access modifiers changed from: protected */
    public boolean _handleSingleArgumentCreator(CreatorCollector creatorCollector, h hVar, boolean z10, boolean z11) {
        Class<?> x10 = hVar.x(0);
        if (x10 == String.class || x10 == f9575e) {
            if (z10 || z11) {
                creatorCollector.g(hVar, z10);
            }
            return true;
        } else if (x10 == Integer.TYPE || x10 == Integer.class) {
            if (z10 || z11) {
                creatorCollector.d(hVar, z10);
            }
            return true;
        } else if (x10 == Long.TYPE || x10 == Long.class) {
            if (z10 || z11) {
                creatorCollector.e(hVar, z10);
            }
            return true;
        } else if (x10 == Double.TYPE || x10 == Double.class) {
            if (z10 || z11) {
                creatorCollector.c(hVar, z10);
            }
            return true;
        } else if (x10 == Boolean.TYPE || x10 == Boolean.class) {
            if (z10 || z11) {
                creatorCollector.a(hVar, z10);
            }
            return true;
        } else if (!z10) {
            return false;
        } else {
            creatorCollector.b(hVar, z10, (SettableBeanProperty[]) null, 0);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public boolean _hasCreatorAnnotation(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.introspect.a aVar) {
        f.a e10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null || (e10 = z10.e(deserializationContext.d(), aVar)) == null || e10 == f.a.DISABLED) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public CollectionType _mapAbstractCollectionType(JavaType javaType, DeserializationConfig deserializationConfig) {
        Class cls = f9580j.get(javaType.p().getName());
        if (cls == null) {
            return null;
        }
        return (CollectionType) deserializationConfig.e(javaType, cls);
    }

    /* access modifiers changed from: protected */
    public void _reportUnwrappedCreatorProperty(DeserializationContext deserializationContext, b bVar, g gVar) throws JsonMappingException {
        deserializationContext.i(bVar.z(), String.format("Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", new Object[]{Integer.valueOf(gVar.q())}));
    }

    public ValueInstantiator _valueInstantiatorInstance(DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.introspect.a aVar, Object obj) throws JsonMappingException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof ValueInstantiator) {
            return (ValueInstantiator) obj;
        }
        if (obj instanceof Class) {
            Class cls = (Class) obj;
            if (ClassUtil.H(cls)) {
                return null;
            }
            if (ValueInstantiator.class.isAssignableFrom(cls)) {
                deserializationConfig.u();
                return (ValueInstantiator) ClassUtil.h(cls, deserializationConfig.b());
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<ValueInstantiator>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
    }

    public com.fasterxml.jackson.databind.f<?> a(DeserializationContext deserializationContext, ArrayType arrayType, b bVar) throws JsonMappingException {
        DeserializationConfig C = deserializationContext.d();
        JavaType k10 = arrayType.k();
        com.fasterxml.jackson.databind.f fVar = (com.fasterxml.jackson.databind.f) k10.t();
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) k10.s();
        if (cVar == null) {
            cVar = l(C, k10);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar2 = cVar;
        com.fasterxml.jackson.databind.f<?> _findCustomArrayDeserializer = _findCustomArrayDeserializer(arrayType, C, bVar, cVar2, fVar);
        if (_findCustomArrayDeserializer == null) {
            if (fVar == null) {
                Class<?> p10 = k10.p();
                if (k10.I()) {
                    return PrimitiveArrayDeserializers.D(p10);
                }
                if (p10 == String.class) {
                    return StringArrayDeserializer.f9912i;
                }
            }
            _findCustomArrayDeserializer = new com.fasterxml.jackson.databind.deser.std.j(arrayType, fVar, cVar2);
        }
        if (this.f9581b.e()) {
            for (a a10 : this.f9581b.b()) {
                _findCustomArrayDeserializer = a10.a(C, arrayType, bVar, _findCustomArrayDeserializer);
            }
        }
        return _findCustomArrayDeserializer;
    }

    public com.fasterxml.jackson.databind.f<?> d(DeserializationContext deserializationContext, CollectionType collectionType, b bVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.f<?> fVar;
        JavaType k10 = collectionType.k();
        com.fasterxml.jackson.databind.f fVar2 = (com.fasterxml.jackson.databind.f) k10.t();
        DeserializationConfig C = deserializationContext.d();
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) k10.s();
        if (cVar == null) {
            cVar = l(C, k10);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar2 = cVar;
        com.fasterxml.jackson.databind.f<?> _findCustomCollectionDeserializer = _findCustomCollectionDeserializer(collectionType, C, bVar, cVar2, fVar2);
        if (_findCustomCollectionDeserializer == null) {
            Class<?> p10 = collectionType.p();
            if (fVar2 == null && EnumSet.class.isAssignableFrom(p10)) {
                _findCustomCollectionDeserializer = new EnumSetDeserializer(k10, (com.fasterxml.jackson.databind.f<?>) null);
            }
        }
        if (_findCustomCollectionDeserializer == null) {
            if (collectionType.F() || collectionType.y()) {
                CollectionType _mapAbstractCollectionType = _mapAbstractCollectionType(collectionType, C);
                if (_mapAbstractCollectionType != null) {
                    bVar = C.b0(_mapAbstractCollectionType);
                    collectionType = _mapAbstractCollectionType;
                } else if (collectionType.s() != null) {
                    _findCustomCollectionDeserializer = AbstractDeserializer.q(bVar);
                } else {
                    throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Collection type " + collectionType);
                }
            }
            if (_findCustomCollectionDeserializer == null) {
                ValueInstantiator w10 = w(deserializationContext, bVar);
                if (!w10.h()) {
                    if (collectionType.x(ArrayBlockingQueue.class)) {
                        return new com.fasterxml.jackson.databind.deser.std.a(collectionType, fVar2, cVar2, w10);
                    }
                    com.fasterxml.jackson.databind.f<?> b10 = JavaUtilCollectionsDeserializers.b(deserializationContext, collectionType);
                    if (b10 != null) {
                        return b10;
                    }
                }
                if (k10.x(String.class)) {
                    fVar = new o(collectionType, fVar2, w10);
                } else {
                    fVar = new CollectionDeserializer(collectionType, fVar2, cVar2, w10);
                }
                _findCustomCollectionDeserializer = fVar;
            }
        }
        if (this.f9581b.e()) {
            for (a b11 : this.f9581b.b()) {
                _findCustomCollectionDeserializer = b11.b(C, collectionType, bVar, _findCustomCollectionDeserializer);
            }
        }
        return _findCustomCollectionDeserializer;
    }

    public com.fasterxml.jackson.databind.f<?> e(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, b bVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.jsontype.c cVar;
        JavaType k10 = collectionLikeType.k();
        com.fasterxml.jackson.databind.f fVar = (com.fasterxml.jackson.databind.f) k10.t();
        DeserializationConfig C = deserializationContext.d();
        com.fasterxml.jackson.databind.jsontype.c cVar2 = (com.fasterxml.jackson.databind.jsontype.c) k10.s();
        if (cVar2 == null) {
            cVar = l(C, k10);
        } else {
            cVar = cVar2;
        }
        com.fasterxml.jackson.databind.f<?> _findCustomCollectionLikeDeserializer = _findCustomCollectionLikeDeserializer(collectionLikeType, C, bVar, cVar, fVar);
        if (_findCustomCollectionLikeDeserializer != null && this.f9581b.e()) {
            for (a c10 : this.f9581b.b()) {
                _findCustomCollectionLikeDeserializer = c10.c(C, collectionLikeType, bVar, _findCustomCollectionLikeDeserializer);
            }
        }
        return _findCustomCollectionLikeDeserializer;
    }

    public com.fasterxml.jackson.databind.f<?> f(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        SettableBeanProperty[] settableBeanPropertyArr;
        DeserializationConfig C = deserializationContext.d();
        Class<?> p10 = javaType.p();
        com.fasterxml.jackson.databind.f<?> _findCustomEnumDeserializer = _findCustomEnumDeserializer(p10, C, bVar);
        if (_findCustomEnumDeserializer == null) {
            ValueInstantiator _constructDefaultValueInstantiator = _constructDefaultValueInstantiator(deserializationContext, bVar);
            if (_constructDefaultValueInstantiator == null) {
                settableBeanPropertyArr = null;
            } else {
                settableBeanPropertyArr = _constructDefaultValueInstantiator.z(deserializationContext.d());
            }
            Iterator<e> it = bVar.w().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e next = it.next();
                if (_hasCreatorAnnotation(deserializationContext, next)) {
                    if (next.v() == 0) {
                        _findCustomEnumDeserializer = EnumDeserializer.E(C, p10, next);
                        break;
                    } else if (next.D().isAssignableFrom(p10)) {
                        _findCustomEnumDeserializer = EnumDeserializer.D(C, p10, next, _constructDefaultValueInstantiator, settableBeanPropertyArr);
                        break;
                    }
                }
            }
            if (_findCustomEnumDeserializer == null) {
                _findCustomEnumDeserializer = new EnumDeserializer(o(p10, C, bVar.j()), Boolean.valueOf(C.C(com.fasterxml.jackson.databind.j.ACCEPT_CASE_INSENSITIVE_ENUMS)));
            }
        }
        if (this.f9581b.e()) {
            for (a e10 : this.f9581b.b()) {
                _findCustomEnumDeserializer = e10.e(C, javaType, bVar, _findCustomEnumDeserializer);
            }
        }
        return _findCustomEnumDeserializer;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001f A[LOOP:0: B:3:0x001f->B:6:0x002f, LOOP_START, PHI: r2 
      PHI: (r2v8 com.fasterxml.jackson.databind.i) = (r2v0 com.fasterxml.jackson.databind.i), (r2v11 com.fasterxml.jackson.databind.i) binds: [B:2:0x000d, B:6:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.i g(com.fasterxml.jackson.databind.DeserializationContext r6, com.fasterxml.jackson.databind.JavaType r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.DeserializationConfig r0 = r6.d()
            com.fasterxml.jackson.databind.cfg.c r1 = r5.f9581b
            boolean r1 = r1.f()
            r2 = 0
            if (r1 == 0) goto L_0x0031
            java.lang.Class r1 = r7.p()
            com.fasterxml.jackson.databind.b r1 = r0.A(r1)
            com.fasterxml.jackson.databind.cfg.c r3 = r5.f9581b
            java.lang.Iterable r3 = r3.h()
            java.util.Iterator r3 = r3.iterator()
        L_0x001f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0031
            java.lang.Object r2 = r3.next()
            com.fasterxml.jackson.databind.deser.h r2 = (com.fasterxml.jackson.databind.deser.h) r2
            com.fasterxml.jackson.databind.i r2 = r2.a(r7, r0, r1)
            if (r2 == 0) goto L_0x001f
        L_0x0031:
            if (r2 != 0) goto L_0x0042
            boolean r1 = r7.D()
            if (r1 == 0) goto L_0x003e
            com.fasterxml.jackson.databind.i r2 = r5._createEnumKeyDeserializer(r6, r7)
            goto L_0x0042
        L_0x003e:
            com.fasterxml.jackson.databind.i r2 = com.fasterxml.jackson.databind.deser.std.m.e(r0, r7)
        L_0x0042:
            if (r2 == 0) goto L_0x0067
            com.fasterxml.jackson.databind.cfg.c r6 = r5.f9581b
            boolean r6 = r6.e()
            if (r6 == 0) goto L_0x0067
            com.fasterxml.jackson.databind.cfg.c r6 = r5.f9581b
            java.lang.Iterable r6 = r6.b()
            java.util.Iterator r6 = r6.iterator()
        L_0x0056:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0067
            java.lang.Object r1 = r6.next()
            com.fasterxml.jackson.databind.deser.a r1 = (com.fasterxml.jackson.databind.deser.a) r1
            com.fasterxml.jackson.databind.i r2 = r1.f(r0, r7, r2)
            goto L_0x0056
        L_0x0067:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.g(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.JavaType):com.fasterxml.jackson.databind.i");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: com.fasterxml.jackson.databind.f<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: com.fasterxml.jackson.databind.f<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: com.fasterxml.jackson.databind.f<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: com.fasterxml.jackson.databind.deser.std.MapDeserializer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: com.fasterxml.jackson.databind.deser.std.MapDeserializer} */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.f<?> h(com.fasterxml.jackson.databind.DeserializationContext r20, com.fasterxml.jackson.databind.type.MapType r21, com.fasterxml.jackson.databind.b r22) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r19 = this;
            r7 = r19
            r8 = r20
            r9 = r21
            com.fasterxml.jackson.databind.DeserializationConfig r10 = r20.d()
            com.fasterxml.jackson.databind.JavaType r11 = r21.o()
            com.fasterxml.jackson.databind.JavaType r0 = r21.k()
            java.lang.Object r1 = r0.t()
            r16 = r1
            com.fasterxml.jackson.databind.f r16 = (com.fasterxml.jackson.databind.f) r16
            java.lang.Object r1 = r11.t()
            r15 = r1
            com.fasterxml.jackson.databind.i r15 = (com.fasterxml.jackson.databind.i) r15
            java.lang.Object r1 = r0.s()
            com.fasterxml.jackson.databind.jsontype.c r1 = (com.fasterxml.jackson.databind.jsontype.c) r1
            if (r1 != 0) goto L_0x0030
            com.fasterxml.jackson.databind.jsontype.c r0 = r7.l(r10, r0)
            r17 = r0
            goto L_0x0032
        L_0x0030:
            r17 = r1
        L_0x0032:
            r0 = r19
            r1 = r21
            r2 = r10
            r3 = r22
            r4 = r15
            r5 = r17
            r6 = r16
            com.fasterxml.jackson.databind.f r0 = r0._findCustomMapDeserializer(r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L_0x0105
            java.lang.Class r12 = r21.p()
            java.lang.Class<java.util.EnumMap> r1 = java.util.EnumMap.class
            boolean r1 = r1.isAssignableFrom(r12)
            r18 = 0
            if (r1 == 0) goto L_0x0085
            java.lang.Class<java.util.EnumMap> r0 = java.util.EnumMap.class
            if (r12 != r0) goto L_0x005b
            r13 = r22
            r2 = r18
            goto L_0x0062
        L_0x005b:
            r13 = r22
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r7.w(r8, r13)
            r2 = r0
        L_0x0062:
            java.lang.Class r0 = r11.p()
            if (r0 == 0) goto L_0x007d
            boolean r0 = r0.isEnum()
            if (r0 == 0) goto L_0x007d
            com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer r11 = new com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer
            r3 = 0
            r6 = 0
            r0 = r11
            r1 = r21
            r4 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L_0x0087
        L_0x007d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot construct EnumMap; generic (key) type not available"
            r0.<init>(r1)
            throw r0
        L_0x0085:
            r13 = r22
        L_0x0087:
            if (r0 != 0) goto L_0x0107
            boolean r1 = r21.F()
            if (r1 != 0) goto L_0x00a1
            boolean r1 = r21.y()
            if (r1 == 0) goto L_0x0096
            goto L_0x00a1
        L_0x0096:
            com.fasterxml.jackson.databind.f r0 = com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.c(r20, r21)
            if (r0 == 0) goto L_0x009d
            return r0
        L_0x009d:
            r2 = r0
            r1 = r9
        L_0x009f:
            r0 = r13
            goto L_0x00c8
        L_0x00a1:
            java.util.HashMap<java.lang.String, java.lang.Class<? extends java.util.Map>> r1 = f9579i
            java.lang.String r2 = r12.getName()
            java.lang.Object r1 = r1.get(r2)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L_0x00bb
            com.fasterxml.jackson.databind.JavaType r1 = r10.e(r9, r1)
            com.fasterxml.jackson.databind.type.MapType r1 = (com.fasterxml.jackson.databind.type.MapType) r1
            com.fasterxml.jackson.databind.b r2 = r10.b0(r1)
            r13 = r2
            goto L_0x00c6
        L_0x00bb:
            java.lang.Object r0 = r21.s()
            if (r0 == 0) goto L_0x00ee
            com.fasterxml.jackson.databind.deser.AbstractDeserializer r0 = com.fasterxml.jackson.databind.deser.AbstractDeserializer.q(r22)
            r1 = r9
        L_0x00c6:
            r2 = r0
            goto L_0x009f
        L_0x00c8:
            if (r2 != 0) goto L_0x00eb
            com.fasterxml.jackson.databind.deser.ValueInstantiator r14 = r7.w(r8, r0)
            com.fasterxml.jackson.databind.deser.std.MapDeserializer r2 = new com.fasterxml.jackson.databind.deser.std.MapDeserializer
            r12 = r2
            r13 = r1
            r12.<init>(r13, r14, r15, r16, r17)
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            com.fasterxml.jackson.databind.introspect.AnnotatedClass r4 = r0.u()
            com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value r3 = r10.M(r3, r4)
            if (r3 != 0) goto L_0x00e2
            goto L_0x00e6
        L_0x00e2:
            java.util.Set r18 = r3.c()
        L_0x00e6:
            r3 = r18
            r2.K(r3)
        L_0x00eb:
            r13 = r0
            r0 = r2
            goto L_0x0108
        L_0x00ee:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Cannot find a deserializer for non-concrete Map type "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0105:
            r13 = r22
        L_0x0107:
            r1 = r9
        L_0x0108:
            com.fasterxml.jackson.databind.cfg.c r2 = r7.f9581b
            boolean r2 = r2.e()
            if (r2 == 0) goto L_0x012b
            com.fasterxml.jackson.databind.cfg.c r2 = r7.f9581b
            java.lang.Iterable r2 = r2.b()
            java.util.Iterator r2 = r2.iterator()
        L_0x011a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x012b
            java.lang.Object r3 = r2.next()
            com.fasterxml.jackson.databind.deser.a r3 = (com.fasterxml.jackson.databind.deser.a) r3
            com.fasterxml.jackson.databind.f r0 = r3.g(r10, r1, r13, r0)
            goto L_0x011a
        L_0x012b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.h(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.type.MapType, com.fasterxml.jackson.databind.b):com.fasterxml.jackson.databind.f");
    }

    public com.fasterxml.jackson.databind.f<?> i(DeserializationContext deserializationContext, MapLikeType mapLikeType, b bVar) throws JsonMappingException {
        JavaType o10 = mapLikeType.o();
        JavaType k10 = mapLikeType.k();
        DeserializationConfig C = deserializationContext.d();
        com.fasterxml.jackson.databind.f fVar = (com.fasterxml.jackson.databind.f) k10.t();
        i iVar = (i) o10.t();
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) k10.s();
        if (cVar == null) {
            cVar = l(C, k10);
        }
        com.fasterxml.jackson.databind.f<?> _findCustomMapLikeDeserializer = _findCustomMapLikeDeserializer(mapLikeType, C, bVar, iVar, cVar, fVar);
        if (_findCustomMapLikeDeserializer != null && this.f9581b.e()) {
            for (a h10 : this.f9581b.b()) {
                _findCustomMapLikeDeserializer = h10.h(C, mapLikeType, bVar, _findCustomMapLikeDeserializer);
            }
        }
        return _findCustomMapLikeDeserializer;
    }

    public com.fasterxml.jackson.databind.f<?> j(DeserializationContext deserializationContext, ReferenceType referenceType, b bVar) throws JsonMappingException {
        ValueInstantiator valueInstantiator;
        JavaType k10 = referenceType.k();
        com.fasterxml.jackson.databind.f fVar = (com.fasterxml.jackson.databind.f) k10.t();
        DeserializationConfig C = deserializationContext.d();
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) k10.s();
        if (cVar == null) {
            cVar = l(C, k10);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar2 = cVar;
        com.fasterxml.jackson.databind.f<?> _findCustomReferenceDeserializer = _findCustomReferenceDeserializer(referenceType, C, bVar, cVar2, fVar);
        if (_findCustomReferenceDeserializer != null || !referenceType.K(AtomicReference.class)) {
            if (_findCustomReferenceDeserializer != null && this.f9581b.e()) {
                for (a i10 : this.f9581b.b()) {
                    _findCustomReferenceDeserializer = i10.i(C, referenceType, bVar, _findCustomReferenceDeserializer);
                }
            }
            return _findCustomReferenceDeserializer;
        }
        if (referenceType.p() == AtomicReference.class) {
            valueInstantiator = null;
        } else {
            valueInstantiator = w(deserializationContext, bVar);
        }
        return new com.fasterxml.jackson.databind.deser.std.c(referenceType, valueInstantiator, cVar2, fVar);
    }

    public com.fasterxml.jackson.databind.f<?> k(DeserializationConfig deserializationConfig, JavaType javaType, b bVar) throws JsonMappingException {
        Class<?> p10 = javaType.p();
        com.fasterxml.jackson.databind.f<?> _findCustomTreeNodeDeserializer = _findCustomTreeNodeDeserializer(p10, deserializationConfig, bVar);
        if (_findCustomTreeNodeDeserializer != null) {
            return _findCustomTreeNodeDeserializer;
        }
        return com.fasterxml.jackson.databind.deser.std.g.K(p10);
    }

    public com.fasterxml.jackson.databind.jsontype.c l(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        Collection<com.fasterxml.jackson.databind.jsontype.a> collection;
        JavaType m10;
        AnnotatedClass u10 = deserializationConfig.A(javaType.p()).u();
        com.fasterxml.jackson.databind.jsontype.e V = deserializationConfig.g().V(deserializationConfig, u10, javaType);
        if (V == null) {
            V = deserializationConfig.s(javaType);
            if (V == null) {
                return null;
            }
            collection = null;
        } else {
            collection = deserializationConfig.Q().c(deserializationConfig, u10);
        }
        if (V.h() == null && javaType.y() && (m10 = m(deserializationConfig, javaType)) != null && !m10.x(javaType.p())) {
            V = V.e(m10.p());
        }
        try {
            return V.b(deserializationConfig, javaType, collection);
        } catch (IllegalArgumentException e10) {
            s6.b t10 = s6.b.t((JsonParser) null, ClassUtil.k(e10), javaType);
            t10.initCause(e10);
            throw t10;
        }
    }

    public JavaType m(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        JavaType _mapAbstractType2;
        while (true) {
            _mapAbstractType2 = _mapAbstractType2(deserializationConfig, javaType);
            if (_mapAbstractType2 == null) {
                return javaType;
            }
            Class<?> p10 = javaType.p();
            Class<?> p11 = _mapAbstractType2.p();
            if (p10 == p11 || !p10.isAssignableFrom(p11)) {
            } else {
                javaType = _mapAbstractType2;
            }
        }
        throw new IllegalArgumentException("Invalid abstract type resolution from " + javaType + " to " + _mapAbstractType2 + ": latter is not a subtype of former");
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty n(DeserializationContext deserializationContext, b bVar, n nVar, int i10, g gVar, JacksonInject.Value value) throws JsonMappingException {
        com.fasterxml.jackson.databind.m mVar;
        Object obj;
        DeserializationContext deserializationContext2 = deserializationContext;
        g gVar2 = gVar;
        DeserializationConfig C = deserializationContext.d();
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null) {
            mVar = com.fasterxml.jackson.databind.m.f10173j;
        } else {
            mVar = com.fasterxml.jackson.databind.m.a(z10.h0(gVar2), z10.F(gVar2), z10.I(gVar2), z10.E(gVar2));
        }
        com.fasterxml.jackson.databind.m mVar2 = mVar;
        JavaType x10 = x(deserializationContext2, gVar2, gVar.f());
        c.b bVar2 = new c.b(nVar, x10, z10.Z(gVar2), gVar, mVar2);
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) x10.s();
        if (cVar == null) {
            cVar = l(C, x10);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar2 = cVar;
        if (value == null) {
            obj = null;
        } else {
            obj = value.d();
        }
        n nVar2 = nVar;
        JavaType javaType = x10;
        CreatorProperty creatorProperty = new CreatorProperty(nVar2, javaType, bVar2.b(), cVar2, bVar.t(), gVar, i10, obj, mVar2);
        com.fasterxml.jackson.databind.f<Object> r10 = r(deserializationContext2, gVar2);
        if (r10 == null) {
            r10 = (com.fasterxml.jackson.databind.f) x10.t();
        }
        if (r10 != null) {
            return creatorProperty.H(deserializationContext2.N(r10, creatorProperty, x10));
        }
        return creatorProperty;
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.util.i o(Class<?> cls, DeserializationConfig deserializationConfig, d dVar) {
        if (dVar == null) {
            return com.fasterxml.jackson.databind.util.i.c(cls, deserializationConfig.g());
        }
        if (deserializationConfig.b()) {
            ClassUtil.c(dVar.m(), deserializationConfig.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return com.fasterxml.jackson.databind.util.i.d(cls, dVar, deserializationConfig.g());
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.f<Object> p(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object c10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null || (c10 = z10.c(aVar)) == null) {
            return null;
        }
        return deserializationContext.p(aVar, c10);
    }

    public com.fasterxml.jackson.databind.f<?> q(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        JavaType javaType2;
        JavaType javaType3;
        JavaType javaType4;
        Class<?> p10 = javaType.p();
        if (p10 == f9573c) {
            DeserializationConfig C = deserializationContext.d();
            if (this.f9581b.d()) {
                javaType3 = _findRemappedType(C, List.class);
                javaType4 = _findRemappedType(C, Map.class);
            } else {
                javaType3 = null;
                javaType4 = null;
            }
            return new UntypedObjectDeserializer(javaType3, javaType4);
        } else if (p10 == f9574d || p10 == f9575e) {
            return com.fasterxml.jackson.databind.deser.std.p.f9952d;
        } else {
            Class<?> cls = f9576f;
            if (p10 == cls) {
                TypeFactory e10 = deserializationContext.e();
                JavaType[] n10 = e10.n(javaType, cls);
                if (n10 == null || n10.length != 1) {
                    javaType2 = TypeFactory.q();
                } else {
                    javaType2 = n10[0];
                }
                return d(deserializationContext, e10.c(Collection.class, javaType2), bVar);
            } else if (p10 == f9577g) {
                JavaType h10 = javaType.h(0);
                JavaType h11 = javaType.h(1);
                com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) h11.s();
                if (cVar == null) {
                    cVar = l(deserializationContext.d(), h11);
                }
                return new com.fasterxml.jackson.databind.deser.std.h(javaType, (i) h10.t(), (com.fasterxml.jackson.databind.f<Object>) (com.fasterxml.jackson.databind.f) h11.t(), cVar);
            } else {
                String name = p10.getName();
                if (p10.isPrimitive() || name.startsWith("java.")) {
                    com.fasterxml.jackson.databind.f<?> a10 = NumberDeserializers.a(p10, name);
                    if (a10 == null) {
                        a10 = DateDeserializers.a(p10, name);
                    }
                    if (a10 != null) {
                        return a10;
                    }
                }
                if (p10 == TokenBuffer.class) {
                    return new r();
                }
                com.fasterxml.jackson.databind.f<?> t10 = t(deserializationContext, javaType, bVar);
                if (t10 != null) {
                    return t10;
                }
                return com.fasterxml.jackson.databind.deser.std.f.a(p10, name);
            }
        }
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.f<Object> r(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object j10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null || (j10 = z10.j(aVar)) == null) {
            return null;
        }
        return deserializationContext.p(aVar, j10);
    }

    /* access modifiers changed from: protected */
    public i s(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.introspect.a aVar) throws JsonMappingException {
        Object q10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null || (q10 = z10.q(aVar)) == null) {
            return null;
        }
        return deserializationContext.b0(aVar, q10);
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.f<?> t(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        return com.fasterxml.jackson.databind.ext.e.f9964d.a(javaType, deserializationContext.d(), bVar);
    }

    public com.fasterxml.jackson.databind.jsontype.c u(DeserializationConfig deserializationConfig, JavaType javaType, d dVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.jsontype.e<?> D = deserializationConfig.g().D(deserializationConfig, dVar, javaType);
        JavaType k10 = javaType.k();
        if (D == null) {
            return l(deserializationConfig, k10);
        }
        return D.b(deserializationConfig, k10, deserializationConfig.Q().d(deserializationConfig, dVar, k10));
    }

    public com.fasterxml.jackson.databind.jsontype.c v(DeserializationConfig deserializationConfig, JavaType javaType, d dVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.jsontype.e<?> J = deserializationConfig.g().J(deserializationConfig, dVar, javaType);
        if (J == null) {
            return l(deserializationConfig, javaType);
        }
        return J.b(deserializationConfig, javaType, deserializationConfig.Q().d(deserializationConfig, dVar, javaType));
    }

    public ValueInstantiator w(DeserializationContext deserializationContext, b bVar) throws JsonMappingException {
        ValueInstantiator valueInstantiator;
        DeserializationConfig C = deserializationContext.d();
        AnnotatedClass u10 = bVar.u();
        Object X = deserializationContext.z().X(u10);
        if (X != null) {
            valueInstantiator = _valueInstantiatorInstance(C, u10, X);
        } else {
            valueInstantiator = null;
        }
        if (valueInstantiator == null && (valueInstantiator = _findStdValueInstantiator(C, bVar)) == null) {
            valueInstantiator = _constructDefaultValueInstantiator(deserializationContext, bVar);
        }
        if (this.f9581b.g()) {
            for (m next : this.f9581b.i()) {
                valueInstantiator = next.a(C, bVar, valueInstantiator);
                if (valueInstantiator == null) {
                    deserializationContext.h0(bVar, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", next.getClass().getName());
                }
            }
        }
        if (valueInstantiator.A() == null) {
            return valueInstantiator;
        }
        g A = valueInstantiator.A();
        h r10 = A.r();
        throw new IllegalArgumentException("Argument #" + A.q() + " of constructor " + r10 + " has no property name annotation; must have name when multiple-parameter constructor annotated as Creator");
    }

    /* access modifiers changed from: protected */
    public JavaType x(DeserializationContext deserializationContext, d dVar, JavaType javaType) throws JsonMappingException {
        i b02;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null) {
            return javaType;
        }
        if (!(!javaType.H() || javaType.o() == null || (b02 = deserializationContext.b0(dVar, z10.q(dVar))) == null)) {
            javaType = ((MapLikeType) javaType).a0(b02);
            javaType.o();
        }
        if (javaType.u()) {
            com.fasterxml.jackson.databind.f<Object> p10 = deserializationContext.p(dVar, z10.c(dVar));
            if (p10 != null) {
                javaType = javaType.Q(p10);
            }
            com.fasterxml.jackson.databind.jsontype.c u10 = u(deserializationContext.d(), javaType, dVar);
            if (u10 != null) {
                javaType = javaType.P(u10);
            }
        }
        com.fasterxml.jackson.databind.jsontype.c v10 = v(deserializationContext.d(), javaType, dVar);
        if (v10 != null) {
            javaType = javaType.T(v10);
        }
        return z10.m0(deserializationContext.d(), dVar, javaType);
    }
}
