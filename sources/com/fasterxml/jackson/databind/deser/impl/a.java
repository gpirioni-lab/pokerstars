package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.n;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    protected final AnnotationIntrospector f9727a;

    /* renamed from: b  reason: collision with root package name */
    protected final h f9728b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f9729c;

    /* renamed from: d  reason: collision with root package name */
    protected final C0131a[] f9730d;

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.a$a  reason: collision with other inner class name */
    public static final class C0131a {

        /* renamed from: a  reason: collision with root package name */
        public final g f9731a;

        /* renamed from: b  reason: collision with root package name */
        public final j f9732b;

        /* renamed from: c  reason: collision with root package name */
        public final JacksonInject.Value f9733c;

        public C0131a(g gVar, j jVar, JacksonInject.Value value) {
            this.f9731a = gVar;
            this.f9732b = jVar;
            this.f9733c = value;
        }
    }

    protected a(AnnotationIntrospector annotationIntrospector, h hVar, C0131a[] aVarArr, int i10) {
        this.f9727a = annotationIntrospector;
        this.f9728b = hVar;
        this.f9730d = aVarArr;
        this.f9729c = i10;
    }

    public static a a(AnnotationIntrospector annotationIntrospector, h hVar, j[] jVarArr) {
        j jVar;
        int v10 = hVar.v();
        C0131a[] aVarArr = new C0131a[v10];
        for (int i10 = 0; i10 < v10; i10++) {
            g t10 = hVar.t(i10);
            JacksonInject.Value o10 = annotationIntrospector.o(t10);
            if (jVarArr == null) {
                jVar = null;
            } else {
                jVar = jVarArr[i10];
            }
            aVarArr[i10] = new C0131a(t10, jVar, o10);
        }
        return new a(annotationIntrospector, hVar, aVarArr, v10);
    }

    public h b() {
        return this.f9728b;
    }

    public n c(int i10) {
        j jVar = this.f9730d[i10].f9732b;
        if (jVar == null || !jVar.J()) {
            return null;
        }
        return jVar.d();
    }

    public n d(int i10) {
        String n10 = this.f9727a.n(this.f9730d[i10].f9731a);
        if (n10 == null || n10.isEmpty()) {
            return null;
        }
        return n.a(n10);
    }

    public int e() {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f9729c; i11++) {
            if (this.f9730d[i11].f9733c == null) {
                if (i10 >= 0) {
                    return -1;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    public JacksonInject.Value f(int i10) {
        return this.f9730d[i10].f9733c;
    }

    public int g() {
        return this.f9729c;
    }

    public n h(int i10) {
        j jVar = this.f9730d[i10].f9732b;
        if (jVar != null) {
            return jVar.d();
        }
        return null;
    }

    public g i(int i10) {
        return this.f9730d[i10].f9731a;
    }

    public j j(int i10) {
        return this.f9730d[i10].f9732b;
    }

    public String toString() {
        return this.f9728b.toString();
    }
}
