package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonSetter {

    public static class Value implements Serializable {

        /* renamed from: c  reason: collision with root package name */
        protected static final Value f8997c;
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        private final c0 f8998a;

        /* renamed from: b  reason: collision with root package name */
        private final c0 f8999b;

        static {
            c0 c0Var = c0.DEFAULT;
            f8997c = new Value(c0Var, c0Var);
        }

        protected Value(c0 c0Var, c0 c0Var2) {
            this.f8998a = c0Var;
            this.f8999b = c0Var2;
        }

        private static boolean _empty(c0 c0Var, c0 c0Var2) {
            c0 c0Var3 = c0.DEFAULT;
            return c0Var == c0Var3 && c0Var2 == c0Var3;
        }

        public static Value a(c0 c0Var, c0 c0Var2) {
            if (c0Var == null) {
                c0Var = c0.DEFAULT;
            }
            if (c0Var2 == null) {
                c0Var2 = c0.DEFAULT;
            }
            if (_empty(c0Var, c0Var2)) {
                return f8997c;
            }
            return new Value(c0Var, c0Var2);
        }

        public static Value b() {
            return f8997c;
        }

        public static Value c(JsonSetter jsonSetter) {
            if (jsonSetter == null) {
                return f8997c;
            }
            return a(jsonSetter.nulls(), jsonSetter.contentNulls());
        }

        public c0 d() {
            c0 c0Var = this.f8999b;
            if (c0Var == c0.DEFAULT) {
                return null;
            }
            return c0Var;
        }

        public c0 e() {
            c0 c0Var = this.f8998a;
            if (c0Var == c0.DEFAULT) {
                return null;
            }
            return c0Var;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            if (value.f8998a == this.f8998a && value.f8999b == this.f8999b) {
                return true;
            }
            return false;
        }

        public Value f(Value value) {
            if (value == null || value == f8997c) {
                return this;
            }
            c0 c0Var = value.f8998a;
            c0 c0Var2 = value.f8999b;
            c0 c0Var3 = c0.DEFAULT;
            if (c0Var == c0Var3) {
                c0Var = this.f8998a;
            }
            if (c0Var2 == c0Var3) {
                c0Var2 = this.f8999b;
            }
            if (c0Var == this.f8998a && c0Var2 == this.f8999b) {
                return this;
            }
            return a(c0Var, c0Var2);
        }

        public int hashCode() {
            return this.f8998a.ordinal() + (this.f8999b.ordinal() << 2);
        }

        /* access modifiers changed from: protected */
        public Object readResolve() {
            if (_empty(this.f8998a, this.f8999b)) {
                return f8997c;
            }
            return this;
        }

        public String toString() {
            return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", new Object[]{this.f8998a, this.f8999b});
        }
    }

    c0 contentNulls() default c0.DEFAULT;

    c0 nulls() default c0.DEFAULT;

    String value() default "";
}
