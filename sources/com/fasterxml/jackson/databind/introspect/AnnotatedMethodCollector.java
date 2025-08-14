package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.introspect.q;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AnnotatedMethodCollector extends CollectorBase {

    /* renamed from: d  reason: collision with root package name */
    private final k.a f9997d;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public q f9998a;

        /* renamed from: b  reason: collision with root package name */
        public Method f9999b;

        /* renamed from: c  reason: collision with root package name */
        public i f10000c;

        public a(q qVar, Method method, i iVar) {
            this.f9998a = qVar;
            this.f9999b = method;
            this.f10000c = iVar;
        }

        public e a() {
            Method method = this.f9999b;
            if (method == null) {
                return null;
            }
            return new e(this.f9998a, method, this.f10000c.b(), (AnnotationMap[]) null);
        }
    }

    AnnotatedMethodCollector(AnnotationIntrospector annotationIntrospector, k.a aVar) {
        super(annotationIntrospector);
        this.f9997d = annotationIntrospector == null ? null : aVar;
    }

    private void _addMemberMethods(q qVar, Class<?> cls, Map<m, a> map, Class<?> cls2) {
        i iVar;
        if (cls2 != null) {
            _addMethodMixIns(qVar, cls, map, cls2);
        }
        if (cls != null) {
            for (Method method : ClassUtil.v(cls)) {
                if (_isIncludableMemberMethod(method)) {
                    m mVar = new m(method);
                    a aVar = map.get(mVar);
                    if (aVar == null) {
                        if (this.f10020a == null) {
                            iVar = i.e();
                        } else {
                            iVar = b(method.getDeclaredAnnotations());
                        }
                        map.put(mVar, new a(qVar, method, iVar));
                    } else {
                        if (this.f10020a != null) {
                            aVar.f10000c = c(aVar.f10000c, method.getDeclaredAnnotations());
                        }
                        Method method2 = aVar.f9999b;
                        if (method2 == null) {
                            aVar.f9999b = method;
                        } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                            aVar.f9999b = method;
                            aVar.f9998a = qVar;
                        }
                    }
                }
            }
        }
    }

    private boolean _isIncludableMemberMethod(Method method) {
        if (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterTypes().length > 2) {
            return false;
        }
        return true;
    }

    public static f g(AnnotationIntrospector annotationIntrospector, q qVar, k.a aVar, TypeFactory typeFactory, JavaType javaType, List<JavaType> list, Class<?> cls) {
        return new AnnotatedMethodCollector(annotationIntrospector, aVar).f(typeFactory, qVar, javaType, list, cls);
    }

    /* access modifiers changed from: protected */
    public void _addMethodMixIns(q qVar, Class<?> cls, Map<m, a> map, Class<?> cls2) {
        if (this.f10020a != null) {
            for (Class<?> y10 : ClassUtil.s(cls2, cls, true)) {
                for (Method method : ClassUtil.y(y10)) {
                    if (_isIncludableMemberMethod(method)) {
                        m mVar = new m(method);
                        a aVar = map.get(mVar);
                        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                        if (aVar == null) {
                            map.put(mVar, new a(qVar, (Method) null, b(declaredAnnotations)));
                        } else {
                            aVar.f10000c = c(aVar.f10000c, declaredAnnotations);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public f f(TypeFactory typeFactory, q qVar, JavaType javaType, List<JavaType> list, Class<?> cls) {
        boolean z10;
        Class<?> a10;
        Class<?> cls2;
        Class<Object> cls3 = Object.class;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        _addMemberMethods(qVar, javaType.p(), linkedHashMap, cls);
        for (JavaType next : list) {
            k.a aVar = this.f9997d;
            if (aVar == null) {
                cls2 = null;
            } else {
                cls2 = aVar.a(next.p());
            }
            _addMemberMethods(new q.a(typeFactory, next.j()), next.p(), linkedHashMap, cls2);
        }
        k.a aVar2 = this.f9997d;
        if (aVar2 == null || (a10 = aVar2.a(cls3)) == null) {
            z10 = false;
        } else {
            _addMethodMixIns(qVar, javaType.p(), linkedHashMap, a10);
            z10 = true;
        }
        if (z10 && this.f10020a != null && !linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                m mVar = (m) entry.getKey();
                if ("hashCode".equals(mVar.b()) && mVar.a() == 0) {
                    try {
                        Method declaredMethod = cls3.getDeclaredMethod(mVar.b(), new Class[0]);
                        if (declaredMethod != null) {
                            a aVar3 = (a) entry.getValue();
                            aVar3.f10000c = c(aVar3.f10000c, declaredMethod.getDeclaredAnnotations());
                            aVar3.f9999b = declaredMethod;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return new f();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            e a11 = ((a) entry2.getValue()).a();
            if (a11 != null) {
                linkedHashMap2.put(entry2.getKey(), a11);
            }
        }
        return new f(linkedHashMap2);
    }
}
