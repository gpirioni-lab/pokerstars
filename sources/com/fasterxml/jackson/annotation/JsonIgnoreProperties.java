package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonIgnoreProperties {

    public static class Value implements Serializable {

        /* renamed from: f  reason: collision with root package name */
        protected static final Value f8991f = new Value(Collections.emptySet(), false, false, false, true);
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final Set<String> f8992a;

        /* renamed from: b  reason: collision with root package name */
        protected final boolean f8993b;

        /* renamed from: c  reason: collision with root package name */
        protected final boolean f8994c;

        /* renamed from: d  reason: collision with root package name */
        protected final boolean f8995d;

        /* renamed from: e  reason: collision with root package name */
        protected final boolean f8996e;

        protected Value(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            if (set == null) {
                this.f8992a = Collections.emptySet();
            } else {
                this.f8992a = set;
            }
            this.f8993b = z10;
            this.f8994c = z11;
            this.f8995d = z12;
            this.f8996e = z13;
        }

        private static Set<String> _asSet(String[] strArr) {
            if (strArr == null || strArr.length == 0) {
                return Collections.emptySet();
            }
            HashSet hashSet = new HashSet(strArr.length);
            for (String add : strArr) {
                hashSet.add(add);
            }
            return hashSet;
        }

        private static boolean _empty(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            Value value = f8991f;
            if (z10 != value.f8993b || z11 != value.f8994c || z12 != value.f8995d || z13 != value.f8996e) {
                return false;
            }
            if (set == null || set.size() == 0) {
                return true;
            }
            return false;
        }

        private static boolean _equals(Value value, Value value2) {
            return value.f8993b == value2.f8993b && value.f8996e == value2.f8996e && value.f8994c == value2.f8994c && value.f8995d == value2.f8995d && value.f8992a.equals(value2.f8992a);
        }

        private static Set<String> _merge(Set<String> set, Set<String> set2) {
            if (set.isEmpty()) {
                return set2;
            }
            if (set2.isEmpty()) {
                return set;
            }
            HashSet hashSet = new HashSet(set.size() + set2.size());
            hashSet.addAll(set);
            hashSet.addAll(set2);
            return hashSet;
        }

        public static Value a(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            if (_empty(set, z10, z11, z12, z13)) {
                return f8991f;
            }
            return new Value(set, z10, z11, z12, z13);
        }

        public static Value b() {
            return f8991f;
        }

        public static Value e(JsonIgnoreProperties jsonIgnoreProperties) {
            if (jsonIgnoreProperties == null) {
                return f8991f;
            }
            return a(_asSet(jsonIgnoreProperties.value()), jsonIgnoreProperties.ignoreUnknown(), jsonIgnoreProperties.allowGetters(), jsonIgnoreProperties.allowSetters(), false);
        }

        public static Value g(Value value, Value value2) {
            return value == null ? value2 : value.h(value2);
        }

        public Set<String> c() {
            if (this.f8995d) {
                return Collections.emptySet();
            }
            return this.f8992a;
        }

        public Set<String> d() {
            if (this.f8994c) {
                return Collections.emptySet();
            }
            return this.f8992a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && _equals(this, (Value) obj);
        }

        public boolean f() {
            return this.f8993b;
        }

        public Value h(Value value) {
            boolean z10;
            boolean z11;
            if (value == null || value == f8991f) {
                return this;
            }
            if (!value.f8996e) {
                return value;
            }
            if (_equals(this, value)) {
                return this;
            }
            Set<String> _merge = _merge(this.f8992a, value.f8992a);
            boolean z12 = false;
            if (this.f8993b || value.f8993b) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.f8994c || value.f8994c) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f8995d || value.f8995d) {
                z12 = true;
            }
            return a(_merge, z10, z11, z12, true);
        }

        public int hashCode() {
            return this.f8992a.size() + (this.f8993b ? 1 : -3) + (this.f8994c ? 3 : -7) + (this.f8995d ? 7 : -11) + (this.f8996e ? 11 : -13);
        }

        /* access modifiers changed from: protected */
        public Object readResolve() {
            if (_empty(this.f8992a, this.f8993b, this.f8994c, this.f8995d, this.f8996e)) {
                return f8991f;
            }
            return this;
        }

        public String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", new Object[]{this.f8992a, Boolean.valueOf(this.f8993b), Boolean.valueOf(this.f8994c), Boolean.valueOf(this.f8995d), Boolean.valueOf(this.f8996e)});
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
