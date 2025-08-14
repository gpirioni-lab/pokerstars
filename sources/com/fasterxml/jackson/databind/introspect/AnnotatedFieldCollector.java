package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.introspect.q;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AnnotatedFieldCollector extends CollectorBase {

    /* renamed from: d  reason: collision with root package name */
    private final TypeFactory f9992d;

    /* renamed from: e  reason: collision with root package name */
    private final k.a f9993e;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final q f9994a;

        /* renamed from: b  reason: collision with root package name */
        public final Field f9995b;

        /* renamed from: c  reason: collision with root package name */
        public i f9996c = i.e();

        public a(q qVar, Field field) {
            this.f9994a = qVar;
            this.f9995b = field;
        }

        public c a() {
            return new c(this.f9994a, this.f9995b, this.f9996c.b());
        }
    }

    AnnotatedFieldCollector(AnnotationIntrospector annotationIntrospector, TypeFactory typeFactory, k.a aVar) {
        super(annotationIntrospector);
        this.f9992d = typeFactory;
        this.f9993e = annotationIntrospector == null ? null : aVar;
    }

    private void _addFieldMixIns(Class<?> cls, Class<?> cls2, Map<String, a> map) {
        a aVar;
        for (Class<?> x10 : ClassUtil.t(cls, cls2, true)) {
            for (Field field : ClassUtil.x(x10)) {
                if (_isIncludableField(field) && (aVar = map.get(field.getName())) != null) {
                    aVar.f9996c = a(aVar.f9996c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    private Map<String, a> _findFields(q qVar, JavaType javaType, Map<String, a> map) {
        Class<?> a10;
        JavaType r10 = javaType.r();
        if (r10 == null) {
            return map;
        }
        Class<?> p10 = javaType.p();
        Map<String, a> _findFields = _findFields(new q.a(this.f9992d, r10.j()), r10, map);
        for (Field field : ClassUtil.x(p10)) {
            if (_isIncludableField(field)) {
                if (_findFields == null) {
                    _findFields = new LinkedHashMap<>();
                }
                a aVar = new a(qVar, field);
                if (this.f10020a != null) {
                    aVar.f9996c = a(aVar.f9996c, field.getDeclaredAnnotations());
                }
                _findFields.put(field.getName(), aVar);
            }
        }
        k.a aVar2 = this.f9993e;
        if (!(aVar2 == null || (a10 = aVar2.a(p10)) == null)) {
            _addFieldMixIns(a10, p10, _findFields);
        }
        return _findFields;
    }

    private boolean _isIncludableField(Field field) {
        if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
            return true;
        }
        return false;
    }

    public static List<c> g(AnnotationIntrospector annotationIntrospector, q qVar, k.a aVar, TypeFactory typeFactory, JavaType javaType) {
        return new AnnotatedFieldCollector(annotationIntrospector, typeFactory, aVar).f(qVar, javaType);
    }

    /* access modifiers changed from: package-private */
    public List<c> f(q qVar, JavaType javaType) {
        Map<String, a> _findFields = _findFields(qVar, javaType, (Map<String, a>) null);
        if (_findFields == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(_findFields.size());
        for (a a10 : _findFields.values()) {
            arrayList.add(a10.a());
        }
        return arrayList;
    }
}
