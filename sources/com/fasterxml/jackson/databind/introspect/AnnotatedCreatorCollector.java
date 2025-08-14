package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class AnnotatedCreatorCollector extends CollectorBase {

    /* renamed from: d  reason: collision with root package name */
    private final q f9990d;

    /* renamed from: e  reason: collision with root package name */
    private b f9991e;

    AnnotatedCreatorCollector(AnnotationIntrospector annotationIntrospector, q qVar) {
        super(annotationIntrospector);
        this.f9990d = qVar;
    }

    private List<b> _findPotentialConstructors(JavaType javaType, Class<?> cls) {
        ArrayList arrayList;
        ClassUtil.a aVar;
        List<b> list;
        int i10;
        if (!javaType.D()) {
            aVar = null;
            arrayList = null;
            for (ClassUtil.a aVar2 : ClassUtil.w(javaType.p())) {
                if (n(aVar2.a())) {
                    if (aVar2.c() == 0) {
                        aVar = aVar2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        } else {
            aVar = null;
            arrayList = null;
        }
        if (arrayList == null) {
            list = Collections.emptyList();
            if (aVar == null) {
                return list;
            }
            i10 = 0;
        } else {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add((Object) null);
            }
            ArrayList arrayList3 = arrayList2;
            i10 = size;
            list = arrayList3;
        }
        if (cls != null) {
            m[] mVarArr = null;
            for (ClassUtil.a aVar3 : ClassUtil.w(cls)) {
                if (aVar3.c() == 0) {
                    if (aVar != null) {
                        this.f9991e = k(aVar, aVar3);
                        aVar = null;
                    }
                } else if (arrayList != null) {
                    if (mVarArr == null) {
                        mVarArr = new m[i10];
                        for (int i12 = 0; i12 < i10; i12++) {
                            mVarArr[i12] = new m(((ClassUtil.a) arrayList.get(i12)).a());
                        }
                    }
                    m mVar = new m(aVar3.a());
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i10) {
                            break;
                        } else if (mVar.equals(mVarArr[i13])) {
                            list.set(i13, m((ClassUtil.a) arrayList.get(i13), aVar3));
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
        }
        if (aVar != null) {
            this.f9991e = k(aVar, (ClassUtil.a) null);
        }
        for (int i14 = 0; i14 < i10; i14++) {
            if (list.get(i14) == null) {
                list.set(i14, m((ClassUtil.a) arrayList.get(i14), (ClassUtil.a) null));
            }
        }
        return list;
    }

    private List<e> _findPotentialFactories(JavaType javaType, Class<?> cls) {
        ArrayList arrayList = null;
        for (Method method : ClassUtil.v(javaType.p())) {
            if (Modifier.isStatic(method.getModifiers())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(method);
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add((Object) null);
        }
        if (cls != null) {
            m[] mVarArr = null;
            for (Method method2 : ClassUtil.y(cls)) {
                if (Modifier.isStatic(method2.getModifiers())) {
                    if (mVarArr == null) {
                        mVarArr = new m[size];
                        for (int i11 = 0; i11 < size; i11++) {
                            mVarArr[i11] = new m((Method) arrayList.get(i11));
                        }
                    }
                    m mVar = new m(method2);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            break;
                        } else if (mVar.equals(mVarArr[i12])) {
                            arrayList2.set(i12, l((Method) arrayList.get(i12), method2));
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            if (((e) arrayList2.get(i13)) == null) {
                arrayList2.set(i13, l((Method) arrayList.get(i13), (Method) null));
            }
        }
        return arrayList2;
    }

    private AnnotationMap g(ClassUtil.a aVar, ClassUtil.a aVar2) {
        i b10 = b(aVar.a().getDeclaredAnnotations());
        if (aVar2 != null) {
            b10 = a(b10, aVar2.a().getDeclaredAnnotations());
        }
        return b10.b();
    }

    private final AnnotationMap h(AnnotatedElement annotatedElement, AnnotatedElement annotatedElement2) {
        i b10 = b(annotatedElement.getDeclaredAnnotations());
        if (annotatedElement2 != null) {
            b10 = a(b10, annotatedElement2.getDeclaredAnnotations());
        }
        return b10.b();
    }

    private AnnotationMap[] i(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        int length = annotationArr.length;
        AnnotationMap[] annotationMapArr = new AnnotationMap[length];
        for (int i10 = 0; i10 < length; i10++) {
            i a10 = a(i.e(), annotationArr[i10]);
            if (annotationArr2 != null) {
                a10 = a(a10, annotationArr2[i10]);
            }
            annotationMapArr[i10] = a10.b();
        }
        return annotationMapArr;
    }

    public static AnnotatedClass.a j(AnnotationIntrospector annotationIntrospector, q qVar, JavaType javaType, Class<?> cls) {
        return new AnnotatedCreatorCollector(annotationIntrospector, qVar).f(javaType, cls);
    }

    private static boolean n(Constructor<?> constructor) {
        return !constructor.isSynthetic();
    }

    /* access modifiers changed from: package-private */
    public AnnotatedClass.a f(JavaType javaType, Class<?> cls) {
        List<b> _findPotentialConstructors = _findPotentialConstructors(javaType, cls);
        List<e> _findPotentialFactories = _findPotentialFactories(javaType, cls);
        AnnotationIntrospector annotationIntrospector = this.f10020a;
        if (annotationIntrospector != null) {
            b bVar = this.f9991e;
            if (bVar != null && annotationIntrospector.g0(bVar)) {
                this.f9991e = null;
            }
            int size = _findPotentialConstructors.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else if (this.f10020a.g0(_findPotentialConstructors.get(size))) {
                    _findPotentialConstructors.remove(size);
                }
            }
            int size2 = _findPotentialFactories.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                } else if (this.f10020a.g0(_findPotentialFactories.get(size2))) {
                    _findPotentialFactories.remove(size2);
                }
            }
        }
        return new AnnotatedClass.a(this.f9991e, _findPotentialConstructors, _findPotentialFactories);
    }

    /* access modifiers changed from: protected */
    public b k(ClassUtil.a aVar, ClassUtil.a aVar2) {
        Annotation[][] annotationArr;
        if (this.f10020a == null) {
            return new b(this.f9990d, aVar.a(), CollectorBase._emptyAnnotationMap(), CollectorBase.f10018b);
        }
        q qVar = this.f9990d;
        Constructor<?> a10 = aVar.a();
        AnnotationMap g10 = g(aVar, aVar2);
        Annotation[][] parameterAnnotations = aVar.a().getParameterAnnotations();
        if (aVar2 == null) {
            annotationArr = null;
            Annotation[][] annotationArr2 = null;
        } else {
            annotationArr = aVar2.a().getParameterAnnotations();
        }
        return new b(qVar, a10, g10, i(parameterAnnotations, annotationArr));
    }

    /* access modifiers changed from: protected */
    public e l(Method method, Method method2) {
        Annotation[][] annotationArr;
        int length = method.getParameterTypes().length;
        if (this.f10020a == null) {
            return new e(this.f9990d, method, CollectorBase._emptyAnnotationMap(), CollectorBase._emptyAnnotationMaps(length));
        }
        if (length == 0) {
            return new e(this.f9990d, method, h(method, method2), CollectorBase.f10018b);
        }
        q qVar = this.f9990d;
        AnnotationMap h10 = h(method, method2);
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        if (method2 == null) {
            annotationArr = null;
            Annotation[][] annotationArr2 = null;
        } else {
            annotationArr = method2.getParameterAnnotations();
        }
        return new e(qVar, method, h10, i(parameterAnnotations, annotationArr));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.lang.annotation.Annotation[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.fasterxml.jackson.databind.introspect.AnnotationMap[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.annotation.Annotation[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: com.fasterxml.jackson.databind.introspect.AnnotationMap[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: com.fasterxml.jackson.databind.introspect.AnnotationMap[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.lang.annotation.Annotation[][]} */
    /* JADX WARNING: type inference failed for: r3v12 */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.introspect.b m(com.fasterxml.jackson.databind.util.ClassUtil.a r9, com.fasterxml.jackson.databind.util.ClassUtil.a r10) {
        /*
            r8 = this;
            int r0 = r9.c()
            com.fasterxml.jackson.databind.AnnotationIntrospector r1 = r8.f10020a
            if (r1 != 0) goto L_0x001c
            com.fasterxml.jackson.databind.introspect.b r10 = new com.fasterxml.jackson.databind.introspect.b
            com.fasterxml.jackson.databind.introspect.q r1 = r8.f9990d
            java.lang.reflect.Constructor r9 = r9.a()
            com.fasterxml.jackson.databind.introspect.AnnotationMap r2 = com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMap()
            com.fasterxml.jackson.databind.introspect.AnnotationMap[] r0 = com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMaps(r0)
            r10.<init>(r1, r9, r2, r0)
            return r10
        L_0x001c:
            if (r0 != 0) goto L_0x0030
            com.fasterxml.jackson.databind.introspect.b r0 = new com.fasterxml.jackson.databind.introspect.b
            com.fasterxml.jackson.databind.introspect.q r1 = r8.f9990d
            java.lang.reflect.Constructor r2 = r9.a()
            com.fasterxml.jackson.databind.introspect.AnnotationMap r9 = r8.g(r9, r10)
            com.fasterxml.jackson.databind.introspect.AnnotationMap[] r10 = com.fasterxml.jackson.databind.introspect.CollectorBase.f10018b
            r0.<init>(r1, r2, r9, r10)
            return r0
        L_0x0030:
            java.lang.annotation.Annotation[][] r1 = r9.d()
            int r2 = r1.length
            r3 = 0
            if (r0 == r2) goto L_0x00a1
            java.lang.Class r2 = r9.b()
            boolean r4 = r2.isEnum()
            r5 = 0
            r6 = 1
            r7 = 2
            if (r4 == 0) goto L_0x005a
            int r4 = r1.length
            int r4 = r4 + r7
            if (r0 != r4) goto L_0x005a
            int r2 = r1.length
            int r2 = r2 + r7
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r4 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r7, r4)
            r1 = r3
            java.lang.annotation.Annotation[][] r1 = (java.lang.annotation.Annotation[][]) r1
            com.fasterxml.jackson.databind.introspect.AnnotationMap[] r3 = r8.i(r2, r3)
        L_0x0058:
            r1 = r2
            goto L_0x0078
        L_0x005a:
            boolean r2 = r2.isMemberClass()
            if (r2 == 0) goto L_0x0078
            int r2 = r1.length
            int r2 = r2 + r6
            if (r0 != r2) goto L_0x0078
            int r2 = r1.length
            int r2 = r2 + r6
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r4 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r6, r4)
            java.lang.annotation.Annotation[] r1 = com.fasterxml.jackson.databind.introspect.CollectorBase.f10019c
            r2[r5] = r1
            r1 = r3
            java.lang.annotation.Annotation[][] r1 = (java.lang.annotation.Annotation[][]) r1
            com.fasterxml.jackson.databind.introspect.AnnotationMap[] r3 = r8.i(r2, r3)
            goto L_0x0058
        L_0x0078:
            if (r3 == 0) goto L_0x007b
            goto L_0x00af
        L_0x007b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Class r9 = r9.b()
            java.lang.String r9 = r9.getName()
            r2[r5] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r2[r6] = r9
            int r9 = r1.length
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r2[r7] = r9
            java.lang.String r9 = "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations"
            java.lang.String r9 = java.lang.String.format(r9, r2)
            r10.<init>(r9)
            throw r10
        L_0x00a1:
            if (r10 != 0) goto L_0x00a7
            r0 = r3
            java.lang.annotation.Annotation[][] r0 = (java.lang.annotation.Annotation[][]) r0
            goto L_0x00ab
        L_0x00a7:
            java.lang.annotation.Annotation[][] r3 = r10.d()
        L_0x00ab:
            com.fasterxml.jackson.databind.introspect.AnnotationMap[] r3 = r8.i(r1, r3)
        L_0x00af:
            com.fasterxml.jackson.databind.introspect.b r0 = new com.fasterxml.jackson.databind.introspect.b
            com.fasterxml.jackson.databind.introspect.q r1 = r8.f9990d
            java.lang.reflect.Constructor r2 = r9.a()
            com.fasterxml.jackson.databind.introspect.AnnotationMap r9 = r8.g(r9, r10)
            r0.<init>(r1, r2, r9, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector.m(com.fasterxml.jackson.databind.util.ClassUtil$a, com.fasterxml.jackson.databind.util.ClassUtil$a):com.fasterxml.jackson.databind.introspect.b");
    }
}
