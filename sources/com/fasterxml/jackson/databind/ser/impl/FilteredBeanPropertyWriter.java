package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.m;

public abstract class FilteredBeanPropertyWriter {

    private static final class MultiView extends BeanPropertyWriter {
        private static final long serialVersionUID = 1;

        /* renamed from: v  reason: collision with root package name */
        protected final BeanPropertyWriter f10298v;

        /* renamed from: w  reason: collision with root package name */
        protected final Class<?>[] f10299w;

        protected MultiView(BeanPropertyWriter beanPropertyWriter, Class<?>[] clsArr) {
            super(beanPropertyWriter);
            this.f10298v = beanPropertyWriter;
            this.f10299w = clsArr;
        }

        private final boolean _inView(Class<?> cls) {
            if (cls == null) {
                return true;
            }
            for (Class<?> isAssignableFrom : this.f10299w) {
                if (isAssignableFrom.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        public void f(h<Object> hVar) {
            this.f10298v.f(hVar);
        }

        public void h(h<Object> hVar) {
            this.f10298v.h(hVar);
        }

        public void r(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
            if (_inView(serializerProvider.E())) {
                this.f10298v.r(obj, jsonGenerator, serializerProvider);
            } else {
                this.f10298v.u(obj, jsonGenerator, serializerProvider);
            }
        }

        public void s(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
            if (_inView(serializerProvider.E())) {
                this.f10298v.s(obj, jsonGenerator, serializerProvider);
            } else {
                this.f10298v.t(obj, jsonGenerator, serializerProvider);
            }
        }

        /* renamed from: z */
        public MultiView q(m mVar) {
            return new MultiView(this.f10298v.q(mVar), this.f10299w);
        }
    }

    private static final class a extends BeanPropertyWriter {
        private static final long serialVersionUID = 1;

        /* renamed from: v  reason: collision with root package name */
        protected final BeanPropertyWriter f10300v;

        /* renamed from: w  reason: collision with root package name */
        protected final Class<?> f10301w;

        protected a(BeanPropertyWriter beanPropertyWriter, Class<?> cls) {
            super(beanPropertyWriter);
            this.f10300v = beanPropertyWriter;
            this.f10301w = cls;
        }

        public void f(h<Object> hVar) {
            this.f10300v.f(hVar);
        }

        public void h(h<Object> hVar) {
            this.f10300v.h(hVar);
        }

        public void r(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
            Class<?> E = serializerProvider.E();
            if (E == null || this.f10301w.isAssignableFrom(E)) {
                this.f10300v.r(obj, jsonGenerator, serializerProvider);
            } else {
                this.f10300v.u(obj, jsonGenerator, serializerProvider);
            }
        }

        public void s(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
            Class<?> E = serializerProvider.E();
            if (E == null || this.f10301w.isAssignableFrom(E)) {
                this.f10300v.s(obj, jsonGenerator, serializerProvider);
            } else {
                this.f10300v.t(obj, jsonGenerator, serializerProvider);
            }
        }

        /* renamed from: z */
        public a q(m mVar) {
            return new a(this.f10300v.q(mVar), this.f10301w);
        }
    }

    public static BeanPropertyWriter a(BeanPropertyWriter beanPropertyWriter, Class<?>[] clsArr) {
        if (clsArr.length == 1) {
            return new a(beanPropertyWriter, clsArr[0]);
        }
        return new MultiView(beanPropertyWriter, clsArr);
    }
}
