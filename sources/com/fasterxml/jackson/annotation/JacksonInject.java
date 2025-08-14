package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JacksonInject {

    public static class Value implements Serializable {

        /* renamed from: c  reason: collision with root package name */
        protected static final Value f8967c = new Value((Object) null, (Boolean) null);
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final Object f8968a;

        /* renamed from: b  reason: collision with root package name */
        protected final Boolean f8969b;

        protected Value(Object obj, Boolean bool) {
            this.f8968a = obj;
            this.f8969b = bool;
        }

        private static boolean _empty(Object obj, Boolean bool) {
            return obj == null && bool == null;
        }

        public static Value a(Object obj, Boolean bool) {
            if ("".equals(obj)) {
                obj = null;
            }
            if (_empty(obj, bool)) {
                return f8967c;
            }
            return new Value(obj, bool);
        }

        public static Value b(Object obj) {
            return a(obj, (Boolean) null);
        }

        public static Value c(JacksonInject jacksonInject) {
            if (jacksonInject == null) {
                return f8967c;
            }
            return a(jacksonInject.value(), jacksonInject.useInput().asBoolean());
        }

        public Object d() {
            return this.f8968a;
        }

        public boolean e() {
            return this.f8968a != null;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                Value value = (Value) obj;
                if (i0.equals(this.f8969b, value.f8969b)) {
                    Object obj2 = this.f8968a;
                    if (obj2 != null) {
                        return obj2.equals(value.f8968a);
                    }
                    if (value.f8968a == null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }

        public Value f(Object obj) {
            if (obj == null) {
                if (this.f8968a == null) {
                    return this;
                }
            } else if (obj.equals(this.f8968a)) {
                return this;
            }
            return new Value(obj, this.f8969b);
        }

        public int hashCode() {
            Object obj = this.f8968a;
            int i10 = 1;
            if (obj != null) {
                i10 = 1 + obj.hashCode();
            }
            Boolean bool = this.f8969b;
            if (bool != null) {
                return i10 + bool.hashCode();
            }
            return i10;
        }

        public String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", new Object[]{this.f8968a, this.f8969b});
        }
    }

    i0 useInput() default i0.DEFAULT;

    String value() default "";
}
