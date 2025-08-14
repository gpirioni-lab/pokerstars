package com.fasterxml.jackson.databind.introspect;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class i {

    /* renamed from: b  reason: collision with root package name */
    protected static final com.fasterxml.jackson.databind.util.b f10101b = new c();

    /* renamed from: a  reason: collision with root package name */
    protected final Object f10102a;

    static class a extends i {

        /* renamed from: c  reason: collision with root package name */
        public static final a f10103c = new a((Object) null);

        a(Object obj) {
            super(obj);
        }

        public i a(Annotation annotation) {
            return new e(this.f10102a, annotation.annotationType(), annotation);
        }

        public AnnotationMap b() {
            return new AnnotationMap();
        }

        public com.fasterxml.jackson.databind.util.b c() {
            return i.f10101b;
        }

        public boolean f(Annotation annotation) {
            return false;
        }
    }

    static class b extends i {

        /* renamed from: c  reason: collision with root package name */
        protected final HashMap<Class<?>, Annotation> f10104c;

        public b(Object obj, Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            super(obj);
            HashMap<Class<?>, Annotation> hashMap = new HashMap<>();
            this.f10104c = hashMap;
            hashMap.put(cls, annotation);
            hashMap.put(cls2, annotation2);
        }

        public i a(Annotation annotation) {
            this.f10104c.put(annotation.annotationType(), annotation);
            return this;
        }

        public AnnotationMap b() {
            AnnotationMap annotationMap = new AnnotationMap();
            for (Annotation c10 : this.f10104c.values()) {
                annotationMap.c(c10);
            }
            return annotationMap;
        }

        public com.fasterxml.jackson.databind.util.b c() {
            if (this.f10104c.size() != 2) {
                return new AnnotationMap(this.f10104c);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = this.f10104c.entrySet().iterator();
            Map.Entry next = it.next();
            Map.Entry next2 = it.next();
            return new f((Class) next.getKey(), (Annotation) next.getValue(), (Class) next2.getKey(), (Annotation) next2.getValue());
        }

        public boolean f(Annotation annotation) {
            return this.f10104c.containsKey(annotation.annotationType());
        }
    }

    public static class c implements com.fasterxml.jackson.databind.util.b, Serializable {
        private static final long serialVersionUID = 1;

        c() {
        }

        public boolean a(Class<?> cls) {
            return false;
        }

        public boolean b(Class<? extends Annotation>[] clsArr) {
            return false;
        }

        public <A extends Annotation> A get(Class<A> cls) {
            return null;
        }

        public int size() {
            return 0;
        }
    }

    public static class d implements com.fasterxml.jackson.databind.util.b, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f10105a;

        /* renamed from: b  reason: collision with root package name */
        private final Annotation f10106b;

        public d(Class<?> cls, Annotation annotation) {
            this.f10105a = cls;
            this.f10106b = annotation;
        }

        public boolean a(Class<?> cls) {
            return this.f10105a == cls;
        }

        public boolean b(Class<? extends Annotation>[] clsArr) {
            for (Class<?> cls : clsArr) {
                if (cls == this.f10105a) {
                    return true;
                }
            }
            return false;
        }

        public <A extends Annotation> A get(Class<A> cls) {
            if (this.f10105a == cls) {
                return this.f10106b;
            }
            return null;
        }

        public int size() {
            return 1;
        }
    }

    static class e extends i {

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f10107c;

        /* renamed from: d  reason: collision with root package name */
        private Annotation f10108d;

        public e(Object obj, Class<?> cls, Annotation annotation) {
            super(obj);
            this.f10107c = cls;
            this.f10108d = annotation;
        }

        public i a(Annotation annotation) {
            Class<? extends Annotation> annotationType = annotation.annotationType();
            Class<?> cls = this.f10107c;
            if (cls != annotationType) {
                return new b(this.f10102a, cls, this.f10108d, annotationType, annotation);
            }
            this.f10108d = annotation;
            return this;
        }

        public AnnotationMap b() {
            return AnnotationMap.e(this.f10107c, this.f10108d);
        }

        public com.fasterxml.jackson.databind.util.b c() {
            return new d(this.f10107c, this.f10108d);
        }

        public boolean f(Annotation annotation) {
            return annotation.annotationType() == this.f10107c;
        }
    }

    public static class f implements com.fasterxml.jackson.databind.util.b, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f10109a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<?> f10110b;

        /* renamed from: c  reason: collision with root package name */
        private final Annotation f10111c;

        /* renamed from: d  reason: collision with root package name */
        private final Annotation f10112d;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f10109a = cls;
            this.f10111c = annotation;
            this.f10110b = cls2;
            this.f10112d = annotation2;
        }

        public boolean a(Class<?> cls) {
            return this.f10109a == cls || this.f10110b == cls;
        }

        public boolean b(Class<? extends Annotation>[] clsArr) {
            for (Class<?> cls : clsArr) {
                if (cls == this.f10109a || cls == this.f10110b) {
                    return true;
                }
            }
            return false;
        }

        public <A extends Annotation> A get(Class<A> cls) {
            if (this.f10109a == cls) {
                return this.f10111c;
            }
            if (this.f10110b == cls) {
                return this.f10112d;
            }
            return null;
        }

        public int size() {
            return 2;
        }
    }

    protected i(Object obj) {
        this.f10102a = obj;
    }

    public static com.fasterxml.jackson.databind.util.b d() {
        return f10101b;
    }

    public static i e() {
        return a.f10103c;
    }

    public abstract i a(Annotation annotation);

    public abstract AnnotationMap b();

    public abstract com.fasterxml.jackson.databind.util.b c();

    public abstract boolean f(Annotation annotation);
}
