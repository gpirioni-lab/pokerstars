package okhttp3;

import dl.a;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import sk.y;
import xk.c;

public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, a {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final String[] namesAndValues;

    public static final class Builder {
        @NotNull
        private final List<String> namesAndValues = new ArrayList(20);

        @NotNull
        public final Builder add(@NotNull String str) {
            int k02 = s.k0(str, ':', 0, false, 6, (Object) null);
            if (k02 != -1) {
                add(s.n1(str.substring(0, k02)).toString(), str.substring(k02 + 1));
                return this;
            }
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }

        @NotNull
        public final Builder addAll(@NotNull Headers headers) {
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                addLenient$okhttp(headers.name(i10), headers.value(i10));
            }
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String str) {
            int k02 = s.k0(str, ':', 1, false, 4, (Object) null);
            if (k02 != -1) {
                addLenient$okhttp(str.substring(0, k02), str.substring(k02 + 1));
            } else if (str.charAt(0) == ':') {
                addLenient$okhttp("", str.substring(1));
            } else {
                addLenient$okhttp("", str);
            }
            return this;
        }

        @NotNull
        public final Builder addUnsafeNonAscii(@NotNull String str, @NotNull String str2) {
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Headers build() {
            return new Headers((String[]) this.namesAndValues.toArray(new String[0]), (DefaultConstructorMarker) null);
        }

        public final String get(@NotNull String str) {
            int size = this.namesAndValues.size() - 2;
            int c10 = c.c(size, 0, -2);
            if (c10 > size) {
                return null;
            }
            while (!r.B(str, this.namesAndValues.get(size), true)) {
                if (size == c10) {
                    return null;
                }
                size -= 2;
            }
            return this.namesAndValues.get(size + 1);
        }

        @NotNull
        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        @NotNull
        public final Builder removeAll(@NotNull String str) {
            int i10 = 0;
            while (i10 < this.namesAndValues.size()) {
                if (r.B(str, this.namesAndValues.get(i10), true)) {
                    this.namesAndValues.remove(i10);
                    this.namesAndValues.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String str, @NotNull Date date) {
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @NotNull
        @IgnoreJRERequirement
        public final Builder set(@NotNull String str, @NotNull Instant instant) {
            return set(str, new Date(instant.toEpochMilli()));
        }

        @NotNull
        public final Builder set(@NotNull String str, @NotNull String str2) {
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull String str2) {
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String str, @NotNull String str2) {
            this.namesAndValues.add(str);
            this.namesAndValues.add(s.n1(str2).toString());
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull Date date) {
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @NotNull
        @IgnoreJRERequirement
        public final Builder add(@NotNull String str, @NotNull Instant instant) {
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void checkName(String str) {
            boolean z10;
            boolean z11;
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int length = str.length();
                int i10 = 0;
                while (i10 < length) {
                    char charAt = str.charAt(i10);
                    if ('!' > charAt || charAt >= 127) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        i10++;
                    } else {
                        throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x006f A[LOOP:0: B:1:0x0006->B:20:0x006f, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0024 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void checkValue(java.lang.String r7, java.lang.String r8) {
            /*
                r6 = this;
                int r0 = r7.length()
                r1 = 0
                r2 = 0
            L_0x0006:
                if (r2 >= r0) goto L_0x0072
                char r3 = r7.charAt(r2)
                r4 = 9
                r5 = 1
                if (r3 == r4) goto L_0x0021
                r4 = 32
                if (r4 > r3) goto L_0x001b
                r4 = 127(0x7f, float:1.78E-43)
                if (r3 >= r4) goto L_0x001b
                r4 = 1
                goto L_0x001c
            L_0x001b:
                r4 = 0
            L_0x001c:
                if (r4 == 0) goto L_0x001f
                goto L_0x0021
            L_0x001f:
                r4 = 0
                goto L_0x0022
            L_0x0021:
                r4 = 1
            L_0x0022:
                if (r4 != 0) goto L_0x006f
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r4 = 3
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r4[r1] = r3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r4[r5] = r1
                r1 = 2
                r4[r1] = r8
                java.lang.String r1 = "Unexpected char %#04x at %d in %s value"
                java.lang.String r1 = okhttp3.internal.Util.format(r1, r4)
                r0.append(r1)
                boolean r8 = okhttp3.internal.Util.isSensitiveHeader(r8)
                if (r8 == 0) goto L_0x004d
                java.lang.String r7 = ""
                goto L_0x005e
            L_0x004d:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r1 = ": "
                r8.append(r1)
                r8.append(r7)
                java.lang.String r7 = r8.toString()
            L_0x005e:
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r7 = r7.toString()
                r8.<init>(r7)
                throw r8
            L_0x006f:
                int r2 = r2 + 1
                goto L_0x0006
            L_0x0072:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.Headers.Companion.checkValue(java.lang.String, java.lang.String):void");
        }

        /* access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int c10 = c.c(length, 0, -2);
            if (c10 > length) {
                return null;
            }
            while (!r.B(str, strArr[length], true)) {
                if (length == c10) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        @NotNull
        /* renamed from: -deprecated_of  reason: not valid java name */
        public final Headers m131deprecated_of(@NotNull String... strArr) {
            return of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @NotNull
        public final Headers of(@NotNull String... strArr) {
            int i10 = 0;
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                int length = strArr2.length;
                int i11 = 0;
                while (i11 < length) {
                    String str = strArr2[i11];
                    if (str != null) {
                        strArr2[i11] = s.n1(str).toString();
                        i11++;
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                }
                int c10 = c.c(0, strArr2.length - 1, 2);
                if (c10 >= 0) {
                    while (true) {
                        String str2 = strArr2[i10];
                        String str3 = strArr2[i10 + 1];
                        checkName(str2);
                        checkValue(str3, str2);
                        if (i10 == c10) {
                            break;
                        }
                        i10 += 2;
                    }
                }
                return new Headers(strArr2, (DefaultConstructorMarker) null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }

        @NotNull
        /* renamed from: -deprecated_of  reason: not valid java name */
        public final Headers m130deprecated_of(@NotNull Map<String, String> map) {
            return of(map);
        }

        @NotNull
        public final Headers of(@NotNull Map<String, String> map) {
            String[] strArr = new String[(map.size() * 2)];
            int i10 = 0;
            for (Map.Entry next : map.entrySet()) {
                String obj = s.n1((String) next.getKey()).toString();
                String obj2 = s.n1((String) next.getValue()).toString();
                checkName(obj);
                checkValue(obj2, obj);
                strArr[i10] = obj;
                strArr[i10 + 1] = obj2;
                i10 += 2;
            }
            return new Headers(strArr, (DefaultConstructorMarker) null);
        }
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    public /* synthetic */ Headers(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    @NotNull
    public static final Headers of(@NotNull Map<String, String> map) {
        return Companion.of(map);
    }

    @NotNull
    public static final Headers of(@NotNull String... strArr) {
        return Companion.of(strArr);
    }

    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m129deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = (long) (strArr.length * 2);
        int length2 = strArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            length += (long) this.namesAndValues[i10].length();
        }
        return length;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    public final String get(@NotNull String str) {
        return Companion.get(this.namesAndValues, str);
    }

    public final Date getDate(@NotNull String str) {
        String str2 = get(str);
        if (str2 != null) {
            return DatesKt.toHttpDateOrNull(str2);
        }
        return null;
    }

    @IgnoreJRERequirement
    public final Instant getInstant(@NotNull String str) {
        Date date = getDate(str);
        if (date != null) {
            return date.toInstant();
        }
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @NotNull
    public Iterator<Pair<String, String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = y.a(name(i10), value(i10));
        }
        return kotlin.jvm.internal.c.a(pairArr);
    }

    @NotNull
    public final String name(int i10) {
        return this.namesAndValues[i10 * 2];
    }

    @NotNull
    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(r.D(s0.f39155a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(name(i10));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        boolean unused = w.A(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @NotNull
    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(r.D(s0.f39155a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String lowerCase = name(i10).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(value(i10));
        }
        return treeMap;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String name = name(i10);
            String value = value(i10);
            sb2.append(name);
            sb2.append(": ");
            if (Util.isSensitiveHeader(name)) {
                value = "██";
            }
            sb2.append(value);
            sb2.append("\n");
        }
        return sb2.toString();
    }

    @NotNull
    public final String value(int i10) {
        return this.namesAndValues[(i10 * 2) + 1];
    }

    @NotNull
    public final List<String> values(@NotNull String str) {
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (r.B(str, name(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i10));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return r.j();
    }
}
