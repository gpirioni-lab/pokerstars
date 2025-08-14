package tl;

import bl.a;
import gm.s;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import ml.i;
import ml.k;
import nm.b;
import nm.h;
import org.jetbrains.annotations.NotNull;
import rm.f;
import ul.d;
import um.e;

final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f46515a = new c();

    private c() {
    }

    private final f a(Class<?> cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            b a10 = d.a(cls);
            b m10 = ol.c.f44290a.m(a10.b());
            if (m10 != null) {
                a10 = m10;
            }
            return new f(a10, i10);
        } else if (Intrinsics.a(cls, Void.TYPE)) {
            return new f(b.m(k.a.f43935f.l()), i10);
        } else {
            i primitiveType = e.get(cls.getName()).getPrimitiveType();
            if (i10 > 0) {
                return new f(b.m(primitiveType.getArrayTypeFqName()), i10 - 1);
            }
            return new f(b.m(primitiveType.getTypeFqName()), i10);
        }
    }

    private final void c(Class<?> cls, s.d dVar) {
        int i10;
        Constructor[] constructorArr;
        boolean z10;
        Constructor[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i11 = 0;
        while (i11 < length) {
            Constructor constructor = declaredConstructors[i11];
            s.e a10 = dVar.a(h.f44072j, m.f46529a.a(constructor));
            if (a10 == null) {
                constructorArr = declaredConstructors;
                i10 = length;
            } else {
                for (Annotation f10 : constructor.getDeclaredAnnotations()) {
                    f(a10, f10);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                if (parameterAnnotations.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        Annotation[] annotationArr = parameterAnnotations[i12];
                        int length4 = annotationArr.length;
                        int i13 = 0;
                        while (i13 < length4) {
                            Annotation annotation = annotationArr[i13];
                            Class b10 = a.b(a.a(annotation));
                            Constructor[] constructorArr2 = declaredConstructors;
                            int i14 = length;
                            s.a b11 = a10.b(i12 + length2, d.a(b10), new b(annotation));
                            if (b11 != null) {
                                f46515a.h(b11, annotation, b10);
                            }
                            i13++;
                            declaredConstructors = constructorArr2;
                            length = i14;
                        }
                        Constructor[] constructorArr3 = declaredConstructors;
                        int i15 = length;
                    }
                }
                constructorArr = declaredConstructors;
                i10 = length;
                a10.a();
            }
            i11++;
            declaredConstructors = constructorArr;
            length = i10;
        }
    }

    private final void d(Class<?> cls, s.d dVar) {
        for (Field field : cls.getDeclaredFields()) {
            s.c b10 = dVar.b(nm.f.m(field.getName()), m.f46529a.b(field), (Object) null);
            if (b10 != null) {
                for (Annotation f10 : field.getDeclaredAnnotations()) {
                    f(b10, f10);
                }
                b10.a();
            }
        }
    }

    private final void e(Class<?> cls, s.d dVar) {
        for (Method method : cls.getDeclaredMethods()) {
            s.e a10 = dVar.a(nm.f.m(method.getName()), m.f46529a.c(method));
            if (a10 != null) {
                for (Annotation f10 : method.getDeclaredAnnotations()) {
                    f(a10, f10);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                int length = parameterAnnotations.length;
                for (int i10 = 0; i10 < length; i10++) {
                    for (Annotation annotation : parameterAnnotations[i10]) {
                        Class b10 = a.b(a.a(annotation));
                        s.a b11 = a10.b(i10, d.a(b10), new b(annotation));
                        if (b11 != null) {
                            f46515a.h(b11, annotation, b10);
                        }
                    }
                }
                a10.a();
            }
        }
    }

    private final void f(s.c cVar, Annotation annotation) {
        Class b10 = a.b(a.a(annotation));
        s.a c10 = cVar.c(d.a(b10), new b(annotation));
        if (c10 != null) {
            f46515a.h(c10, annotation, b10);
        }
    }

    private final void g(s.a aVar, nm.f fVar, Object obj) {
        Class<?> cls = obj.getClass();
        if (Intrinsics.a(cls, Class.class)) {
            aVar.b(fVar, a((Class) obj));
        } else if (i.f46522a.contains(cls)) {
            aVar.f(fVar, obj);
        } else if (d.g(cls)) {
            if (!cls.isEnum()) {
                cls = cls.getEnclosingClass();
            }
            aVar.c(fVar, d.a(cls), nm.f.m(((Enum) obj).name()));
        } else if (Annotation.class.isAssignableFrom(cls)) {
            Class cls2 = (Class) m.g0(cls.getInterfaces());
            s.a e10 = aVar.e(fVar, d.a(cls2));
            if (e10 != null) {
                h(e10, (Annotation) obj, cls2);
            }
        } else if (cls.isArray()) {
            s.b d10 = aVar.d(fVar);
            if (d10 != null) {
                Class<?> componentType = cls.getComponentType();
                int i10 = 0;
                if (componentType.isEnum()) {
                    b a10 = d.a(componentType);
                    Object[] objArr = (Object[]) obj;
                    int length = objArr.length;
                    while (i10 < length) {
                        d10.e(a10, nm.f.m(((Enum) objArr[i10]).name()));
                        i10++;
                    }
                } else if (Intrinsics.a(componentType, Class.class)) {
                    Object[] objArr2 = (Object[]) obj;
                    int length2 = objArr2.length;
                    while (i10 < length2) {
                        d10.c(a((Class) objArr2[i10]));
                        i10++;
                    }
                } else if (Annotation.class.isAssignableFrom(componentType)) {
                    Object[] objArr3 = (Object[]) obj;
                    int length3 = objArr3.length;
                    while (i10 < length3) {
                        Object obj2 = objArr3[i10];
                        s.a b10 = d10.b(d.a(componentType));
                        if (b10 != null) {
                            h(b10, (Annotation) obj2, componentType);
                        }
                        i10++;
                    }
                } else {
                    Object[] objArr4 = (Object[]) obj;
                    int length4 = objArr4.length;
                    while (i10 < length4) {
                        d10.d(objArr4[i10]);
                        i10++;
                    }
                }
                d10.a();
            }
        } else {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + cls + "): " + obj);
        }
    }

    private final void h(s.a aVar, Annotation annotation, Class<?> cls) {
        for (Method method : cls.getDeclaredMethods()) {
            try {
                g(aVar, nm.f.m(method.getName()), method.invoke(annotation, new Object[0]));
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }

    public final void b(@NotNull Class<?> cls, @NotNull s.c cVar) {
        for (Annotation f10 : cls.getDeclaredAnnotations()) {
            f(cVar, f10);
        }
        cVar.a();
    }

    public final void i(@NotNull Class<?> cls, @NotNull s.d dVar) {
        e(cls, dVar);
        c(cls, dVar);
        d(cls, dVar);
    }
}
