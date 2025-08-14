package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface n {

    public enum a {
        ALWAYS,
        NON_NULL,
        NON_ABSENT,
        NON_EMPTY,
        NON_DEFAULT,
        CUSTOM,
        USE_DEFAULTS
    }

    public static class b implements Serializable {

        /* renamed from: e  reason: collision with root package name */
        protected static final b f9006e;
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final a f9007a;

        /* renamed from: b  reason: collision with root package name */
        protected final a f9008b;

        /* renamed from: c  reason: collision with root package name */
        protected final Class<?> f9009c;

        /* renamed from: d  reason: collision with root package name */
        protected final Class<?> f9010d;

        static {
            a aVar = a.USE_DEFAULTS;
            f9006e = new b(aVar, aVar, (Class<?>) null, (Class<?>) null);
        }

        protected b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            this.f9007a = aVar == null ? a.USE_DEFAULTS : aVar;
            this.f9008b = aVar2 == null ? a.USE_DEFAULTS : aVar2;
            this.f9009c = cls == Void.class ? null : cls;
            this.f9010d = cls2 == Void.class ? null : cls2;
        }

        public static b a(a aVar, a aVar2) {
            a aVar3 = a.USE_DEFAULTS;
            if ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null)) {
                return f9006e;
            }
            return new b(aVar, aVar2, (Class<?>) null, (Class<?>) null);
        }

        public static b b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            if (cls == Void.class) {
                cls = null;
            }
            if (cls2 == Void.class) {
                cls2 = null;
            }
            a aVar3 = a.USE_DEFAULTS;
            if ((aVar == aVar3 || aVar == null) && ((aVar2 == aVar3 || aVar2 == null) && cls == null && cls2 == null)) {
                return f9006e;
            }
            return new b(aVar, aVar2, cls, cls2);
        }

        public static b c() {
            return f9006e;
        }

        public static b d(n nVar) {
            if (nVar == null) {
                return f9006e;
            }
            a value = nVar.value();
            a content = nVar.content();
            a aVar = a.USE_DEFAULTS;
            if (value == aVar && content == aVar) {
                return f9006e;
            }
            Class<?> valueFilter = nVar.valueFilter();
            Class<?> cls = null;
            if (valueFilter == Void.class) {
                valueFilter = null;
            }
            Class<?> contentFilter = nVar.contentFilter();
            if (contentFilter != Void.class) {
                cls = contentFilter;
            }
            return new b(value, content, valueFilter, cls);
        }

        public static b i(b bVar, b bVar2) {
            return bVar == null ? bVar2 : bVar.m(bVar2);
        }

        public static b j(b... bVarArr) {
            b bVar = null;
            for (b bVar2 : bVarArr) {
                if (bVar2 != null) {
                    if (bVar != null) {
                        bVar2 = bVar.m(bVar2);
                    }
                    bVar = bVar2;
                }
            }
            return bVar;
        }

        public Class<?> e() {
            return this.f9010d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar.f9007a == this.f9007a && bVar.f9008b == this.f9008b && bVar.f9009c == this.f9009c && bVar.f9010d == this.f9010d) {
                return true;
            }
            return false;
        }

        public a f() {
            return this.f9008b;
        }

        public Class<?> g() {
            return this.f9009c;
        }

        public a h() {
            return this.f9007a;
        }

        public int hashCode() {
            return (this.f9007a.hashCode() << 2) + this.f9008b.hashCode();
        }

        public b k(Class<?> cls) {
            a aVar;
            if (cls == null || cls == Void.class) {
                aVar = a.USE_DEFAULTS;
                cls = null;
            } else {
                aVar = a.CUSTOM;
            }
            return b(this.f9007a, aVar, this.f9009c, cls);
        }

        public b l(a aVar) {
            return aVar == this.f9008b ? this : new b(this.f9007a, aVar, this.f9009c, this.f9010d);
        }

        public b m(b bVar) {
            boolean z10;
            boolean z11;
            if (!(bVar == null || bVar == f9006e)) {
                a aVar = bVar.f9007a;
                a aVar2 = bVar.f9008b;
                Class<?> cls = bVar.f9009c;
                Class<?> cls2 = bVar.f9010d;
                a aVar3 = this.f9007a;
                boolean z12 = true;
                if (aVar == aVar3 || aVar == a.USE_DEFAULTS) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                a aVar4 = this.f9008b;
                if (aVar2 == aVar4 || aVar2 == a.USE_DEFAULTS) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                Class<?> cls3 = this.f9009c;
                if (cls == cls3 && cls2 == cls3) {
                    z12 = false;
                }
                if (z10) {
                    if (z11) {
                        return new b(aVar, aVar2, cls, cls2);
                    }
                    return new b(aVar, aVar4, cls, cls2);
                } else if (z11) {
                    return new b(aVar3, aVar2, cls, cls2);
                } else {
                    if (z12) {
                        return new b(aVar3, aVar4, cls, cls2);
                    }
                }
            }
            return this;
        }

        public b n(a aVar) {
            return aVar == this.f9007a ? this : new b(aVar, this.f9008b, this.f9009c, this.f9010d);
        }

        /* access modifiers changed from: protected */
        public Object readResolve() {
            a aVar = this.f9007a;
            a aVar2 = a.USE_DEFAULTS;
            if (aVar == aVar2 && this.f9008b == aVar2 && this.f9009c == null && this.f9010d == null) {
                return f9006e;
            }
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("JsonInclude.Value(value=");
            sb2.append(this.f9007a);
            sb2.append(",content=");
            sb2.append(this.f9008b);
            if (this.f9009c != null) {
                sb2.append(",valueFilter=");
                sb2.append(this.f9009c.getName());
                sb2.append(".class");
            }
            if (this.f9010d != null) {
                sb2.append(",contentFilter=");
                sb2.append(this.f9010d.getName());
                sb2.append(".class");
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    a content() default a.ALWAYS;

    Class<?> contentFilter() default Void.class;

    a value() default a.ALWAYS;

    Class<?> valueFilter() default Void.class;
}
