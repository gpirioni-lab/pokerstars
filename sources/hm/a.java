package hm;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mm.e;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final C0757a f41799a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f41800b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f41801c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f41802d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f41803e;

    /* renamed from: f  reason: collision with root package name */
    private final String f41804f;

    /* renamed from: g  reason: collision with root package name */
    private final int f41805g;

    /* renamed from: h  reason: collision with root package name */
    private final String f41806h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f41807i;

    /* renamed from: hm.a$a  reason: collision with other inner class name */
    public enum C0757a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);
        
        @NotNull
        public static final C0758a Companion = null;
        /* access modifiers changed from: private */
        @NotNull
        public static final Map<Integer, C0757a> entryById = null;

        /* renamed from: id  reason: collision with root package name */
        private final int f41808id;

        /* renamed from: hm.a$a$a  reason: collision with other inner class name */
        public static final class C0758a {
            private C0758a() {
            }

            public /* synthetic */ C0758a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final C0757a a(int i10) {
                C0757a aVar = (C0757a) C0757a.entryById.get(Integer.valueOf(i10));
                return aVar == null ? C0757a.UNKNOWN : aVar;
            }
        }

        static {
            int i10;
            Companion = new C0758a((DefaultConstructorMarker) null);
            C0757a[] values = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(values.length), 16));
            for (C0757a aVar : values) {
                linkedHashMap.put(Integer.valueOf(aVar.f41808id), aVar);
            }
            entryById = linkedHashMap;
        }

        private C0757a(int i10) {
            this.f41808id = i10;
        }

        @NotNull
        public static final C0757a getById(int i10) {
            return Companion.a(i10);
        }
    }

    public a(@NotNull C0757a aVar, @NotNull e eVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        this.f41799a = aVar;
        this.f41800b = eVar;
        this.f41801c = strArr;
        this.f41802d = strArr2;
        this.f41803e = strArr3;
        this.f41804f = str;
        this.f41805g = i10;
        this.f41806h = str2;
        this.f41807i = bArr;
    }

    private final boolean h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final String[] a() {
        return this.f41801c;
    }

    public final String[] b() {
        return this.f41802d;
    }

    @NotNull
    public final C0757a c() {
        return this.f41799a;
    }

    @NotNull
    public final e d() {
        return this.f41800b;
    }

    public final String e() {
        String str = this.f41804f;
        if (this.f41799a == C0757a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    @NotNull
    public final List<String> f() {
        String[] strArr = this.f41801c;
        List<String> list = null;
        if (!(this.f41799a == C0757a.MULTIFILE_CLASS)) {
            strArr = null;
        }
        if (strArr != null) {
            list = l.d(strArr);
        }
        return list == null ? r.j() : list;
    }

    public final String[] g() {
        return this.f41803e;
    }

    public final boolean i() {
        return h(this.f41805g, 2);
    }

    public final boolean j() {
        return h(this.f41805g, 64) && !h(this.f41805g, 32);
    }

    public final boolean k() {
        return h(this.f41805g, 16) && !h(this.f41805g, 32);
    }

    @NotNull
    public String toString() {
        return this.f41799a + " version=" + this.f41800b;
    }
}
