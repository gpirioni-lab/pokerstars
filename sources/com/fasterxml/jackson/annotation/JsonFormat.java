package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonFormat {

    public static class Value implements Serializable {

        /* renamed from: h  reason: collision with root package name */
        private static final Value f8980h = new Value();
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        private final String f8981a;

        /* renamed from: b  reason: collision with root package name */
        private final c f8982b;

        /* renamed from: c  reason: collision with root package name */
        private final Locale f8983c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8984d;

        /* renamed from: e  reason: collision with root package name */
        private final Boolean f8985e;

        /* renamed from: f  reason: collision with root package name */
        private final b f8986f;

        /* renamed from: g  reason: collision with root package name */
        private transient TimeZone f8987g;

        public Value() {
            this("", c.ANY, "", "", b.c(), (Boolean) null);
        }

        private static <T> boolean _equal(T t10, T t11) {
            if (t10 == null) {
                return t11 == null;
            }
            if (t11 == null) {
                return false;
            }
            return t10.equals(t11);
        }

        public static final Value a() {
            return f8980h;
        }

        public static Value l(Value value, Value value2) {
            return value == null ? value2 : value.m(value2);
        }

        public Boolean b(a aVar) {
            return this.f8986f.d(aVar);
        }

        public Boolean c() {
            return this.f8985e;
        }

        public Locale d() {
            return this.f8983c;
        }

        public String e() {
            return this.f8981a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            Value value = (Value) obj;
            if (this.f8982b != value.f8982b || !this.f8986f.equals(value.f8986f) || !_equal(this.f8985e, value.f8985e) || !_equal(this.f8984d, value.f8984d) || !_equal(this.f8981a, value.f8981a) || !_equal(this.f8987g, value.f8987g) || !_equal(this.f8983c, value.f8983c)) {
                return false;
            }
            return true;
        }

        public c f() {
            return this.f8982b;
        }

        public TimeZone g() {
            TimeZone timeZone = this.f8987g;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this.f8984d;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            this.f8987g = timeZone2;
            return timeZone2;
        }

        public boolean h() {
            return this.f8983c != null;
        }

        public int hashCode() {
            int i10;
            String str = this.f8984d;
            if (str == null) {
                i10 = 1;
            } else {
                i10 = str.hashCode();
            }
            String str2 = this.f8981a;
            if (str2 != null) {
                i10 ^= str2.hashCode();
            }
            int hashCode = i10 + this.f8982b.hashCode();
            Boolean bool = this.f8985e;
            if (bool != null) {
                hashCode ^= bool.hashCode();
            }
            Locale locale = this.f8983c;
            if (locale != null) {
                hashCode += locale.hashCode();
            }
            return hashCode ^ this.f8986f.hashCode();
        }

        public boolean i() {
            String str = this.f8981a;
            return str != null && str.length() > 0;
        }

        public boolean j() {
            return this.f8982b != c.ANY;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r0 = r1.f8984d;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean k() {
            /*
                r1 = this;
                java.util.TimeZone r0 = r1.f8987g
                if (r0 != 0) goto L_0x0011
                java.lang.String r0 = r1.f8984d
                if (r0 == 0) goto L_0x000f
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L_0x000f
                goto L_0x0011
            L_0x000f:
                r0 = 0
                goto L_0x0012
            L_0x0011:
                r0 = 1
            L_0x0012:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.annotation.JsonFormat.Value.k():boolean");
        }

        public final Value m(Value value) {
            Value value2;
            b bVar;
            TimeZone timeZone;
            String str;
            if (value == null || value == (value2 = f8980h) || value == this) {
                return this;
            }
            if (this == value2) {
                return value;
            }
            String str2 = value.f8981a;
            if (str2 == null || str2.isEmpty()) {
                str2 = this.f8981a;
            }
            String str3 = str2;
            c cVar = value.f8982b;
            if (cVar == c.ANY) {
                cVar = this.f8982b;
            }
            c cVar2 = cVar;
            Locale locale = value.f8983c;
            if (locale == null) {
                locale = this.f8983c;
            }
            Locale locale2 = locale;
            b bVar2 = this.f8986f;
            if (bVar2 == null) {
                bVar = value.f8986f;
            } else {
                bVar = bVar2.e(value.f8986f);
            }
            b bVar3 = bVar;
            Boolean bool = value.f8985e;
            if (bool == null) {
                bool = this.f8985e;
            }
            Boolean bool2 = bool;
            String str4 = value.f8984d;
            if (str4 == null || str4.isEmpty()) {
                str = this.f8984d;
                timeZone = this.f8987g;
            } else {
                timeZone = value.f8987g;
                str = str4;
            }
            return new Value(str3, cVar2, locale2, str, timeZone, bVar3, bool2);
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s)", new Object[]{this.f8981a, this.f8982b, this.f8985e, this.f8983c, this.f8984d});
        }

        public Value(JsonFormat jsonFormat) {
            this(jsonFormat.pattern(), jsonFormat.shape(), jsonFormat.locale(), jsonFormat.timezone(), b.a(jsonFormat), jsonFormat.lenient().asBoolean());
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public Value(java.lang.String r14, com.fasterxml.jackson.annotation.JsonFormat.c r15, java.lang.String r16, java.lang.String r17, com.fasterxml.jackson.annotation.JsonFormat.b r18, java.lang.Boolean r19) {
            /*
                r13 = this;
                r0 = r16
                r1 = r17
                java.lang.String r2 = "##default"
                r3 = 0
                if (r0 == 0) goto L_0x001d
                int r4 = r16.length()
                if (r4 == 0) goto L_0x001d
                boolean r4 = r2.equals(r0)
                if (r4 == 0) goto L_0x0016
                goto L_0x001d
            L_0x0016:
                java.util.Locale r4 = new java.util.Locale
                r4.<init>(r0)
                r8 = r4
                goto L_0x001e
            L_0x001d:
                r8 = r3
            L_0x001e:
                if (r1 == 0) goto L_0x002f
                int r0 = r17.length()
                if (r0 == 0) goto L_0x002f
                boolean r0 = r2.equals(r1)
                if (r0 == 0) goto L_0x002d
                goto L_0x002f
            L_0x002d:
                r9 = r1
                goto L_0x0030
            L_0x002f:
                r9 = r3
            L_0x0030:
                r10 = 0
                r5 = r13
                r6 = r14
                r7 = r15
                r11 = r18
                r12 = r19
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.annotation.JsonFormat.Value.<init>(java.lang.String, com.fasterxml.jackson.annotation.JsonFormat$c, java.lang.String, java.lang.String, com.fasterxml.jackson.annotation.JsonFormat$b, java.lang.Boolean):void");
        }

        public Value(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f8981a = str;
            this.f8982b = cVar == null ? c.ANY : cVar;
            this.f8983c = locale;
            this.f8987g = timeZone;
            this.f8984d = str2;
            this.f8986f = bVar == null ? b.c() : bVar;
            this.f8985e = bool;
        }
    }

    public enum a {
        ACCEPT_SINGLE_VALUE_AS_ARRAY,
        ACCEPT_CASE_INSENSITIVE_PROPERTIES,
        WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS,
        WRITE_DATES_WITH_ZONE_ID,
        WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED,
        WRITE_SORTED_MAP_ENTRIES,
        ADJUST_DATES_TO_CONTEXT_TIME_ZONE
    }

    public static class b {

        /* renamed from: c  reason: collision with root package name */
        private static final b f8988c = new b(0, 0);

        /* renamed from: a  reason: collision with root package name */
        private final int f8989a;

        /* renamed from: b  reason: collision with root package name */
        private final int f8990b;

        private b(int i10, int i11) {
            this.f8989a = i10;
            this.f8990b = i11;
        }

        public static b a(JsonFormat jsonFormat) {
            return b(jsonFormat.with(), jsonFormat.without());
        }

        public static b b(a[] aVarArr, a[] aVarArr2) {
            int i10 = 0;
            for (a ordinal : aVarArr) {
                i10 |= 1 << ordinal.ordinal();
            }
            int i11 = 0;
            for (a ordinal2 : aVarArr2) {
                i11 |= 1 << ordinal2.ordinal();
            }
            return new b(i10, i11);
        }

        public static b c() {
            return f8988c;
        }

        public Boolean d(a aVar) {
            int ordinal = 1 << aVar.ordinal();
            if ((this.f8990b & ordinal) != 0) {
                return Boolean.FALSE;
            }
            if ((ordinal & this.f8989a) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        public b e(b bVar) {
            if (bVar == null) {
                return this;
            }
            int i10 = bVar.f8990b;
            int i11 = bVar.f8989a;
            if (i10 == 0 && i11 == 0) {
                return this;
            }
            int i12 = this.f8989a;
            if (i12 == 0 && this.f8990b == 0) {
                return bVar;
            }
            int i13 = ((~i10) & i12) | i11;
            int i14 = this.f8990b;
            int i15 = i10 | ((~i11) & i14);
            if (i13 == i12 && i15 == i14) {
                return this;
            }
            return new b(i13, i15);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar.f8989a == this.f8989a && bVar.f8990b == this.f8990b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f8990b + this.f8989a;
        }
    }

    public enum c {
        ANY,
        NATURAL,
        SCALAR,
        ARRAY,
        OBJECT,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        BOOLEAN;

        public boolean isNumeric() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }

        public boolean isStructured() {
            return this == OBJECT || this == ARRAY;
        }
    }

    i0 lenient() default i0.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.ANY;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
