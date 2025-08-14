package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonAutoDetect {

    public static class Value implements Serializable {

        /* renamed from: f  reason: collision with root package name */
        private static final b f8970f;

        /* renamed from: g  reason: collision with root package name */
        protected static final Value f8971g;

        /* renamed from: h  reason: collision with root package name */
        protected static final Value f8972h;
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final b f8973a;

        /* renamed from: b  reason: collision with root package name */
        protected final b f8974b;

        /* renamed from: c  reason: collision with root package name */
        protected final b f8975c;

        /* renamed from: d  reason: collision with root package name */
        protected final b f8976d;

        /* renamed from: e  reason: collision with root package name */
        protected final b f8977e;

        static {
            b bVar = b.PUBLIC_ONLY;
            f8970f = bVar;
            f8971g = new Value(bVar, bVar, bVar, b.ANY, bVar);
            b bVar2 = b.DEFAULT;
            f8972h = new Value(bVar2, bVar2, bVar2, bVar2, bVar2);
        }

        private Value(b bVar, b bVar2, b bVar3, b bVar4, b bVar5) {
            this.f8973a = bVar;
            this.f8974b = bVar2;
            this.f8975c = bVar3;
            this.f8976d = bVar4;
            this.f8977e = bVar5;
        }

        private static boolean _equals(Value value, Value value2) {
            return value.f8973a == value2.f8973a && value.f8974b == value2.f8974b && value.f8975c == value2.f8975c && value.f8976d == value2.f8976d && value.f8977e == value2.f8977e;
        }

        private static Value _predefined(b bVar, b bVar2, b bVar3, b bVar4, b bVar5) {
            if (bVar == f8970f) {
                Value value = f8971g;
                if (bVar2 == value.f8974b && bVar3 == value.f8975c && bVar4 == value.f8976d && bVar5 == value.f8977e) {
                    return value;
                }
                return null;
            }
            b bVar6 = b.DEFAULT;
            if (bVar == bVar6 && bVar2 == bVar6 && bVar3 == bVar6 && bVar4 == bVar6 && bVar5 == bVar6) {
                return f8972h;
            }
            return null;
        }

        public b a() {
            return this.f8977e;
        }

        public b b() {
            return this.f8973a;
        }

        public b c() {
            return this.f8974b;
        }

        public b d() {
            return this.f8975c;
        }

        public b e() {
            return this.f8976d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && _equals(this, (Value) obj);
        }

        public int hashCode() {
            return ((this.f8973a.ordinal() + 1) ^ (((this.f8974b.ordinal() * 3) - (this.f8975c.ordinal() * 7)) + (this.f8976d.ordinal() * 11))) ^ (this.f8977e.ordinal() * 13);
        }

        /* access modifiers changed from: protected */
        public Object readResolve() {
            Value _predefined = _predefined(this.f8973a, this.f8974b, this.f8975c, this.f8976d, this.f8977e);
            return _predefined == null ? this : _predefined;
        }

        public String toString() {
            return String.format("JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)", new Object[]{this.f8973a, this.f8974b, this.f8975c, this.f8976d, this.f8977e});
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8978a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f8979b;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0065 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0079 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0083 */
        static {
            /*
                com.fasterxml.jackson.annotation.j0[] r0 = com.fasterxml.jackson.annotation.j0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f8979b = r0
                r1 = 1
                com.fasterxml.jackson.annotation.j0 r2 = com.fasterxml.jackson.annotation.j0.CREATOR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f8979b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.j0 r3 = com.fasterxml.jackson.annotation.j0.FIELD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f8979b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.j0 r4 = com.fasterxml.jackson.annotation.j0.GETTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f8979b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.j0 r5 = com.fasterxml.jackson.annotation.j0.IS_GETTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f8979b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.j0 r6 = com.fasterxml.jackson.annotation.j0.NONE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r5 = f8979b     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.j0 r6 = com.fasterxml.jackson.annotation.j0.SETTER     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r7 = 6
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r5 = f8979b     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.fasterxml.jackson.annotation.j0 r6 = com.fasterxml.jackson.annotation.j0.ALL     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7 = 7
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                com.fasterxml.jackson.annotation.JsonAutoDetect$b[] r5 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f8978a = r5
                com.fasterxml.jackson.annotation.JsonAutoDetect$b r6 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.ANY     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                int[] r1 = f8978a     // Catch:{ NoSuchFieldError -> 0x006f }
                com.fasterxml.jackson.annotation.JsonAutoDetect$b r5 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.NONE     // Catch:{ NoSuchFieldError -> 0x006f }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                int[] r0 = f8978a     // Catch:{ NoSuchFieldError -> 0x0079 }
                com.fasterxml.jackson.annotation.JsonAutoDetect$b r1 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.NON_PRIVATE     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                int[] r0 = f8978a     // Catch:{ NoSuchFieldError -> 0x0083 }
                com.fasterxml.jackson.annotation.JsonAutoDetect$b r1 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.PROTECTED_AND_PUBLIC     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = f8978a     // Catch:{ NoSuchFieldError -> 0x008d }
                com.fasterxml.jackson.annotation.JsonAutoDetect$b r1 = com.fasterxml.jackson.annotation.JsonAutoDetect.b.PUBLIC_ONLY     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.annotation.JsonAutoDetect.a.<clinit>():void");
        }
    }

    public enum b {
        ANY,
        NON_PRIVATE,
        PROTECTED_AND_PUBLIC,
        PUBLIC_ONLY,
        NONE,
        DEFAULT;

        public boolean isVisible(Member member) {
            int i10 = a.f8978a[ordinal()];
            if (i10 == 1) {
                return true;
            }
            if (i10 == 3) {
                return !Modifier.isPrivate(member.getModifiers());
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    return false;
                }
            } else if (Modifier.isProtected(member.getModifiers())) {
                return true;
            }
            return Modifier.isPublic(member.getModifiers());
        }
    }

    b creatorVisibility() default b.DEFAULT;

    b fieldVisibility() default b.DEFAULT;

    b getterVisibility() default b.DEFAULT;

    b isGetterVisibility() default b.DEFAULT;

    b setterVisibility() default b.DEFAULT;
}
