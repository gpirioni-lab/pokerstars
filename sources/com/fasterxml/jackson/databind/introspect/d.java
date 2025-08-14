package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.ClassUtil;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;

public abstract class d extends a implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final transient q f10088a;

    /* renamed from: b  reason: collision with root package name */
    protected final transient AnnotationMap f10089b;

    protected d(q qVar, AnnotationMap annotationMap) {
        this.f10088a = qVar;
        this.f10089b = annotationMap;
    }

    public final <A extends Annotation> A c(Class<A> cls) {
        AnnotationMap annotationMap = this.f10089b;
        if (annotationMap == null) {
            return null;
        }
        return annotationMap.get(cls);
    }

    public final boolean g(Class<?> cls) {
        AnnotationMap annotationMap = this.f10089b;
        if (annotationMap == null) {
            return false;
        }
        return annotationMap.a(cls);
    }

    public boolean h(Class<? extends Annotation>[] clsArr) {
        AnnotationMap annotationMap = this.f10089b;
        if (annotationMap == null) {
            return false;
        }
        return annotationMap.b(clsArr);
    }

    public final void i(boolean z10) {
        Member m10 = m();
        if (m10 != null) {
            ClassUtil.c(m10, z10);
        }
    }

    public AnnotationMap j() {
        return this.f10089b;
    }

    public abstract Class<?> k();

    public String l() {
        return k().getName() + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + d();
    }

    public abstract Member m();

    public abstract Object n(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract void o(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract a p(AnnotationMap annotationMap);

    protected d(d dVar) {
        this.f10088a = dVar.f10088a;
        this.f10089b = dVar.f10089b;
    }
}
