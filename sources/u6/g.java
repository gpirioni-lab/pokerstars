package u6;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class g {

    /* renamed from: b  reason: collision with root package name */
    public static final g f15613b = new g(new a[0]);

    /* renamed from: a  reason: collision with root package name */
    private final a[] f15614a;

    static class a {

        /* renamed from: c  reason: collision with root package name */
        private static final Pattern f15615c = Pattern.compile("~0");

        /* renamed from: d  reason: collision with root package name */
        private static final Pattern f15616d = Pattern.compile("~1");

        /* renamed from: e  reason: collision with root package name */
        private static final Pattern f15617e = Pattern.compile("~");

        /* renamed from: f  reason: collision with root package name */
        private static final Pattern f15618f = Pattern.compile("/");

        /* renamed from: g  reason: collision with root package name */
        private static final Pattern f15619g = Pattern.compile("-|0|(?:[1-9][0-9]*)");

        /* renamed from: a  reason: collision with root package name */
        private String f15620a;

        /* renamed from: b  reason: collision with root package name */
        private transient Integer f15621b = null;

        public a(String str) {
            if (str != null) {
                this.f15620a = str;
                return;
            }
            throw new IllegalArgumentException("Token can't be null");
        }

        private static String a(Object obj) {
            return f15615c.matcher(f15616d.matcher(obj.toString()).replaceAll("/")).replaceAll("~");
        }

        private static String b(Object obj) {
            return f15618f.matcher(f15617e.matcher(obj.toString()).replaceAll("~0")).replaceAll("~1");
        }

        public static a f(String str) {
            if (str != null) {
                return new a(a(str));
            }
            throw new IllegalArgumentException("Token can't be null");
        }

        public String c() {
            return this.f15620a;
        }

        public int d() {
            if (e()) {
                return this.f15621b.intValue();
            }
            throw new IllegalStateException("Object operation on array target");
        }

        public boolean e() {
            int i10;
            if (this.f15621b != null) {
                return true;
            }
            Matcher matcher = f15619g.matcher(this.f15620a);
            if (!matcher.matches()) {
                return false;
            }
            if (matcher.group().equals("-")) {
                i10 = Integer.MIN_VALUE;
            } else {
                i10 = Integer.parseInt(matcher.group());
            }
            this.f15621b = Integer.valueOf(i10);
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f15620a.equals(((a) obj).f15620a);
        }

        public int hashCode() {
            return this.f15620a.hashCode();
        }

        public String toString() {
            return b(this.f15620a);
        }
    }

    private g(a[] aVarArr) {
        this.f15614a = aVarArr;
    }

    private void a(int i10, String str, JsonNode jsonNode) throws h {
        throw new h(str, new g((a[]) Arrays.copyOf(this.f15614a, i10)), jsonNode);
    }

    public static g f(String str) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = null;
        int i10 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (i10 == 0) {
                if (charAt == '/') {
                    sb2 = new StringBuilder();
                } else {
                    throw new IllegalArgumentException("Missing leading slash");
                }
            } else if (charAt == '/') {
                arrayList.add(new a(sb2.toString()));
                sb2.setLength(0);
            } else if (charAt != '~') {
                sb2.append(charAt);
            } else {
                i10++;
                char charAt2 = str.charAt(i10);
                if (charAt2 == '0') {
                    sb2.append('~');
                } else if (charAt2 == '1') {
                    sb2.append('/');
                } else {
                    throw new IllegalArgumentException("Invalid escape sequence ~" + str.charAt(i10) + " at index " + i10);
                }
            }
            i10++;
        }
        if (sb2 == null) {
            return f15613b;
        }
        arrayList.add(a.f(sb2.toString()));
        return new g((List<a>) arrayList);
    }

    public JsonNode b(JsonNode jsonNode) throws h {
        int i10 = 0;
        JsonNode jsonNode2 = jsonNode;
        while (true) {
            a[] aVarArr = this.f15614a;
            if (i10 >= aVarArr.length) {
                return jsonNode2;
            }
            a aVar = aVarArr[i10];
            if (jsonNode2.v()) {
                if (!aVar.e()) {
                    a(i10, "Can't reference field \"" + aVar.c() + "\" on array", jsonNode);
                }
                if (aVar.d() == Integer.MIN_VALUE || aVar.d() >= jsonNode2.size()) {
                    a(i10, "Array index " + aVar.toString() + " is out of bounds", jsonNode);
                }
                jsonNode2 = jsonNode2.q(aVar.d());
            } else if (jsonNode2.B()) {
                if (!jsonNode2.t(aVar.c())) {
                    a(i10, "Missing field \"" + aVar.c() + "\"", jsonNode);
                }
                jsonNode2 = jsonNode2.r(aVar.c());
            } else {
                a(i10, "Can't reference past scalar value", jsonNode);
            }
            i10++;
        }
    }

    public g c() {
        if (d()) {
            return this;
        }
        a[] aVarArr = this.f15614a;
        return new g((a[]) Arrays.copyOf(aVarArr, aVarArr.length - 1));
    }

    public boolean d() {
        return this.f15614a.length == 0;
    }

    public a e() {
        if (!d()) {
            a[] aVarArr = this.f15614a;
            return aVarArr[aVarArr.length - 1];
        }
        throw new IllegalStateException("Root pointers contain no reference tokens");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f15614a, ((g) obj).f15614a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f15614a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (a append : this.f15614a) {
            sb2.append('/');
            sb2.append(append);
        }
        return sb2.toString();
    }

    public g(List<a> list) {
        this.f15614a = (a[]) list.toArray(new a[0]);
    }
}
