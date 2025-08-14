package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

class CollectorBase {

    /* renamed from: b  reason: collision with root package name */
    protected static final AnnotationMap[] f10018b = new AnnotationMap[0];

    /* renamed from: c  reason: collision with root package name */
    protected static final Annotation[] f10019c = new Annotation[0];

    /* renamed from: a  reason: collision with root package name */
    protected final AnnotationIntrospector f10020a;

    protected CollectorBase(AnnotationIntrospector annotationIntrospector) {
        this.f10020a = annotationIntrospector;
    }

    static AnnotationMap _emptyAnnotationMap() {
        return new AnnotationMap();
    }

    static AnnotationMap[] _emptyAnnotationMaps(int i10) {
        if (i10 == 0) {
            return f10018b;
        }
        AnnotationMap[] annotationMapArr = new AnnotationMap[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            annotationMapArr[i11] = _emptyAnnotationMap();
        }
        return annotationMapArr;
    }

    protected static final boolean _ignorableAnnotation(Annotation annotation) {
        return (annotation instanceof Target) || (annotation instanceof Retention);
    }

    /* access modifiers changed from: protected */
    public final i a(i iVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            iVar = iVar.a(annotation);
            if (this.f10020a.i0(annotation)) {
                iVar = e(iVar, annotation);
            }
        }
        return iVar;
    }

    /* access modifiers changed from: protected */
    public final i b(Annotation[] annotationArr) {
        i e10 = i.e();
        for (Annotation annotation : annotationArr) {
            e10 = e10.a(annotation);
            if (this.f10020a.i0(annotation)) {
                e10 = e(e10, annotation);
            }
        }
        return e10;
    }

    /* access modifiers changed from: protected */
    public final i c(i iVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!iVar.f(annotation)) {
                iVar = iVar.a(annotation);
                if (this.f10020a.i0(annotation)) {
                    iVar = d(iVar, annotation);
                }
            }
        }
        return iVar;
    }

    /* access modifiers changed from: protected */
    public final i d(i iVar, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.l(annotation.annotationType())) {
            if (!_ignorableAnnotation(annotation2) && !iVar.f(annotation2)) {
                iVar = iVar.a(annotation2);
                if (this.f10020a.i0(annotation2)) {
                    iVar = e(iVar, annotation2);
                }
            }
        }
        return iVar;
    }

    /* access modifiers changed from: protected */
    public final i e(i iVar, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.l(annotation.annotationType())) {
            if (!_ignorableAnnotation(annotation2)) {
                if (!this.f10020a.i0(annotation2)) {
                    iVar = iVar.a(annotation2);
                } else if (!iVar.f(annotation2)) {
                    iVar = e(iVar.a(annotation2), annotation2);
                }
            }
        }
        return iVar;
    }
}
