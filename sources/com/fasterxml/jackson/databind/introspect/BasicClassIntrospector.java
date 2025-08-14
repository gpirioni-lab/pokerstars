package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.util.k;
import com.urbanairship.channel.AttributeMutation;
import java.io.Serializable;
import r6.e;

public class BasicClassIntrospector extends k implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    protected static final BasicBeanDescription f10013b;

    /* renamed from: c  reason: collision with root package name */
    protected static final BasicBeanDescription f10014c;

    /* renamed from: d  reason: collision with root package name */
    protected static final BasicBeanDescription f10015d;

    /* renamed from: e  reason: collision with root package name */
    protected static final BasicBeanDescription f10016e;
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final k<JavaType, BasicBeanDescription> f10017a = new k<>(16, 64);

    static {
        Class<String> cls = String.class;
        f10013b = BasicBeanDescription.G((e<?>) null, SimpleType.W(cls), AnnotatedClassResolver.b(cls));
        Class cls2 = Boolean.TYPE;
        f10014c = BasicBeanDescription.G((e<?>) null, SimpleType.W(cls2), AnnotatedClassResolver.b(cls2));
        Class cls3 = Integer.TYPE;
        f10015d = BasicBeanDescription.G((e<?>) null, SimpleType.W(cls3), AnnotatedClassResolver.b(cls3));
        Class cls4 = Long.TYPE;
        f10016e = BasicBeanDescription.G((e<?>) null, SimpleType.W(cls4), AnnotatedClassResolver.b(cls4));
    }

    /* access modifiers changed from: protected */
    public BasicBeanDescription _findStdJdkCollectionDesc(e<?> eVar, JavaType javaType) {
        if (_isStdJDKCollection(javaType)) {
            return BasicBeanDescription.G(eVar, javaType, _resolveAnnotatedClass(eVar, javaType, eVar));
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public BasicBeanDescription _findStdTypeDesc(JavaType javaType) {
        Class<?> p10 = javaType.p();
        if (p10.isPrimitive()) {
            if (p10 == Boolean.TYPE) {
                return f10014c;
            }
            if (p10 == Integer.TYPE) {
                return f10015d;
            }
            if (p10 == Long.TYPE) {
                return f10016e;
            }
            return null;
        } else if (p10 == String.class) {
            return f10013b;
        } else {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r4 = r4.p();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean _isStdJDKCollection(com.fasterxml.jackson.databind.JavaType r4) {
        /*
            r3 = this;
            boolean r0 = r4.C()
            r1 = 0
            if (r0 == 0) goto L_0x003a
            boolean r0 = r4.z()
            if (r0 == 0) goto L_0x000e
            goto L_0x003a
        L_0x000e:
            java.lang.Class r4 = r4.p()
            java.lang.String r0 = com.fasterxml.jackson.databind.util.ClassUtil.D(r4)
            if (r0 == 0) goto L_0x003a
            java.lang.String r2 = "java.lang"
            boolean r2 = r0.startsWith(r2)
            if (r2 != 0) goto L_0x0028
            java.lang.String r2 = "java.util"
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L_0x003a
        L_0x0028:
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            boolean r0 = r0.isAssignableFrom(r4)
            if (r0 != 0) goto L_0x0038
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r4 = r0.isAssignableFrom(r4)
            if (r4 == 0) goto L_0x003a
        L_0x0038:
            r4 = 1
            return r4
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.BasicClassIntrospector._isStdJDKCollection(com.fasterxml.jackson.databind.JavaType):boolean");
    }

    /* access modifiers changed from: protected */
    public AnnotatedClass _resolveAnnotatedClass(e<?> eVar, JavaType javaType, k.a aVar) {
        return AnnotatedClassResolver.c(eVar, javaType, aVar);
    }

    /* access modifiers changed from: protected */
    public AnnotatedClass _resolveAnnotatedWithoutSuperTypes(e<?> eVar, JavaType javaType, k.a aVar) {
        return AnnotatedClassResolver.g(eVar, javaType, aVar);
    }

    /* access modifiers changed from: protected */
    public POJOPropertiesCollector f(e<?> eVar, JavaType javaType, k.a aVar, boolean z10, String str) {
        return h(eVar, _resolveAnnotatedClass(eVar, javaType, aVar), javaType, z10, str);
    }

    /* access modifiers changed from: protected */
    public POJOPropertiesCollector g(e<?> eVar, JavaType javaType, k.a aVar, boolean z10) {
        AnnotationIntrospector annotationIntrospector;
        String str;
        AnnotatedClass _resolveAnnotatedClass = _resolveAnnotatedClass(eVar, javaType, aVar);
        e.a aVar2 = null;
        if (eVar.B()) {
            annotationIntrospector = eVar.g();
        } else {
            annotationIntrospector = null;
        }
        if (annotationIntrospector != null) {
            aVar2 = annotationIntrospector.A(_resolveAnnotatedClass);
        }
        if (aVar2 == null) {
            str = "with";
        } else {
            str = aVar2.f14278b;
        }
        return h(eVar, _resolveAnnotatedClass, javaType, z10, str);
    }

    /* access modifiers changed from: protected */
    public POJOPropertiesCollector h(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, JavaType javaType, boolean z10, String str) {
        return new POJOPropertiesCollector(eVar, z10, javaType, annotatedClass, str);
    }

    /* renamed from: i */
    public BasicBeanDescription a(com.fasterxml.jackson.databind.cfg.e<?> eVar, JavaType javaType, k.a aVar) {
        BasicBeanDescription _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc != null) {
            return _findStdTypeDesc;
        }
        BasicBeanDescription b10 = this.f10017a.b(javaType);
        if (b10 != null) {
            return b10;
        }
        BasicBeanDescription G = BasicBeanDescription.G(eVar, javaType, _resolveAnnotatedClass(eVar, javaType, aVar));
        this.f10017a.c(javaType, G);
        return G;
    }

    /* renamed from: j */
    public BasicBeanDescription b(DeserializationConfig deserializationConfig, JavaType javaType, k.a aVar) {
        BasicBeanDescription _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc != null) {
            return _findStdTypeDesc;
        }
        BasicBeanDescription _findStdJdkCollectionDesc = _findStdJdkCollectionDesc(deserializationConfig, javaType);
        if (_findStdJdkCollectionDesc == null) {
            return BasicBeanDescription.F(f(deserializationConfig, javaType, aVar, false, AttributeMutation.ATTRIBUTE_ACTION_SET));
        }
        return _findStdJdkCollectionDesc;
    }

    /* renamed from: k */
    public BasicBeanDescription c(DeserializationConfig deserializationConfig, JavaType javaType, k.a aVar) {
        BasicBeanDescription _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc == null) {
            _findStdTypeDesc = _findStdJdkCollectionDesc(deserializationConfig, javaType);
            if (_findStdTypeDesc == null) {
                _findStdTypeDesc = BasicBeanDescription.F(f(deserializationConfig, javaType, aVar, false, AttributeMutation.ATTRIBUTE_ACTION_SET));
            }
            this.f10017a.d(javaType, _findStdTypeDesc);
        }
        return _findStdTypeDesc;
    }

    /* renamed from: l */
    public BasicBeanDescription d(DeserializationConfig deserializationConfig, JavaType javaType, k.a aVar) {
        BasicBeanDescription F = BasicBeanDescription.F(g(deserializationConfig, javaType, aVar, false));
        this.f10017a.d(javaType, F);
        return F;
    }

    /* renamed from: m */
    public BasicBeanDescription e(SerializationConfig serializationConfig, JavaType javaType, k.a aVar) {
        BasicBeanDescription _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc == null) {
            _findStdTypeDesc = _findStdJdkCollectionDesc(serializationConfig, javaType);
            if (_findStdTypeDesc == null) {
                _findStdTypeDesc = BasicBeanDescription.H(f(serializationConfig, javaType, aVar, true, AttributeMutation.ATTRIBUTE_ACTION_SET));
            }
            this.f10017a.d(javaType, _findStdTypeDesc);
        }
        return _findStdTypeDesc;
    }
}
