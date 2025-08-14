package y5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class j implements h {

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<i>> f16278c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Map<String, String> f16279d;

    public static final class a {

        /* renamed from: d  reason: collision with root package name */
        private static final String f16280d;

        /* renamed from: e  reason: collision with root package name */
        private static final Map<String, List<i>> f16281e;

        /* renamed from: a  reason: collision with root package name */
        private boolean f16282a = true;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, List<i>> f16283b = f16281e;

        /* renamed from: c  reason: collision with root package name */
        private boolean f16284c = true;

        static {
            String b10 = b();
            f16280d = b10;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(b10)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(b10)));
            }
            f16281e = Collections.unmodifiableMap(hashMap);
        }

        @VisibleForTesting
        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = property.charAt(i10);
                if ((charAt > 31 || charAt == 9) && charAt < 127) {
                    sb2.append(charAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public j a() {
            this.f16282a = true;
            return new j(this.f16283b);
        }
    }

    static final class b implements i {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final String f16285a;

        b(@NonNull String str) {
            this.f16285a = str;
        }

        public String a() {
            return this.f16285a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f16285a.equals(((b) obj).f16285a);
            }
            return false;
        }

        public int hashCode() {
            return this.f16285a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f16285a + '\'' + '}';
        }
    }

    j(Map<String, List<i>> map) {
        this.f16278c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String a(@NonNull List<i> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String a10 = list.get(i10).a();
            if (!TextUtils.isEmpty(a10)) {
                sb2.append(a10);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f16278c.entrySet()) {
            String a10 = a((List) next.getValue());
            if (!TextUtils.isEmpty(a10)) {
                hashMap.put(next.getKey(), a10);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f16278c.equals(((j) obj).f16278c);
        }
        return false;
    }

    public Map<String, String> getHeaders() {
        if (this.f16279d == null) {
            synchronized (this) {
                if (this.f16279d == null) {
                    this.f16279d = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f16279d;
    }

    public int hashCode() {
        return this.f16278c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f16278c + '}';
    }
}
