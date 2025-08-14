package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;

public abstract class h extends d {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final AnnotationMap[] f10100c;

    protected h(q qVar, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(qVar, annotationMap);
        this.f10100c = annotationMapArr;
    }

    public abstract Object q() throws Exception;

    public abstract Object r(Object[] objArr) throws Exception;

    public abstract Object s(Object obj) throws Exception;

    public final g t(int i10) {
        return new g(this, w(i10), this.f10088a, u(i10), i10);
    }

    public final AnnotationMap u(int i10) {
        AnnotationMap[] annotationMapArr = this.f10100c;
        if (annotationMapArr == null || i10 < 0 || i10 >= annotationMapArr.length) {
            return null;
        }
        return annotationMapArr[i10];
    }

    public abstract int v();

    public abstract JavaType w(int i10);

    public abstract Class<?> x(int i10);

    /* access modifiers changed from: protected */
    public g y(int i10, AnnotationMap annotationMap) {
        this.f10100c[i10] = annotationMap;
        return t(i10);
    }

    protected h(h hVar, AnnotationMap[] annotationMapArr) {
        super(hVar);
        this.f10100c = annotationMapArr;
    }
}
