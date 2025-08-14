package f5;

import f5.f;
import g5.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\n\u0018\u0000 G2\u00020\u0001:\u0001\u0007B/\b\u0007\u0012\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020(\u0012\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\bE\u0010FJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\u0000H\u0016J\b\u0010\u0010\u001a\u00020\u0000H\u0016J\b\u0010\u0011\u001a\u00020\u0000H\u0016J\b\u0010\u0012\u001a\u00020\u0000H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\u0016\u0010%\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016R%\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020(8\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00102R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R,\u0010:\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010(048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010;048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006H"}, d2 = {"Lf5/h;", "Lf5/f;", "", "any", "Lf5/f$a;", "b", "", "a", "", "needle", "", "haystack", "", "u", "A", "d", "m", "g", "p", "", "hasNext", "peek", "nextName", "nextString", "nextBoolean", "", "C0", "", "nextDouble", "nextInt", "", "nextLong", "Lf5/e;", "M0", "skipValue", "close", "names", "N0", "D", "getPath", "", "Ljava/util/Map;", "getRoot", "()Ljava/util/Map;", "root", "Ljava/util/List;", "pathRoot", "c", "Lf5/f$a;", "peekedToken", "Ljava/lang/Object;", "peekedData", "", "e", "[Ljava/lang/Object;", "path", "f", "[Ljava/util/Map;", "containerStack", "", "[Ljava/util/Iterator;", "iteratorStack", "", "h", "[I", "nameIndexStack", "i", "I", "stackSize", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "j", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class h implements f {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f11286j = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f11287a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Object> f11288b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private f.a f11289c;

    /* renamed from: d  reason: collision with root package name */
    private Object f11290d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Object[] f11291e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private Map<String, Object>[] f11292f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Iterator<?>[] f11293g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final int[] f11294h;

    /* renamed from: i  reason: collision with root package name */
    private int f11295i;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0002¨\u0006\u0007"}, d2 = {"Lf5/h$a;", "", "Lf5/f;", "Lf5/h;", "a", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(@NotNull f fVar) {
            boolean z10;
            if (fVar instanceof h) {
                return (h) fVar;
            }
            f.a peek = fVar.peek();
            if (peek == f.a.BEGIN_OBJECT) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new h((Map) a.d(fVar), fVar.getPath());
            }
            throw new IllegalStateException(("Failed to buffer json reader, expected `BEGIN_OBJECT` but found `" + peek + "` json token").toString());
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11296a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                f5.f$a[] r0 = f5.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5.f$a r1 = f5.f.a.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                f5.f$a r1 = f5.f.a.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f5.f$a r1 = f5.f.a.STRING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f5.f$a r1 = f5.f.a.NUMBER     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f5.f$a r1 = f5.f.a.LONG     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f11296a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f5.h.b.<clinit>():void");
        }
    }

    public h(@NotNull Map<String, ? extends Object> map, @NotNull List<? extends Object> list) {
        this.f11287a = map;
        this.f11288b = list;
        this.f11291e = new Object[256];
        this.f11292f = new Map[256];
        this.f11293g = new Iterator[256];
        this.f11294h = new int[256];
        this.f11289c = f.a.BEGIN_OBJECT;
        this.f11290d = map;
    }

    private final String A() {
        return z.r0(getPath(), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final void a() {
        f.a aVar;
        f.a aVar2;
        int i10 = this.f11295i;
        if (i10 == 0) {
            this.f11289c = f.a.END_DOCUMENT;
            return;
        }
        Iterator<?> it = this.f11293g[i10 - 1];
        Object[] objArr = this.f11291e;
        int i11 = this.f11295i;
        if (objArr[i11 - 1] instanceof Integer) {
            objArr[i11 - 1] = Integer.valueOf(((Integer) objArr[i11 - 1]).intValue() + 1);
        }
        if (it.hasNext()) {
            Object next = it.next();
            this.f11290d = next;
            if (next instanceof Map.Entry) {
                aVar2 = f.a.NAME;
            } else {
                aVar2 = b(next);
            }
            this.f11289c = aVar2;
            return;
        }
        if (this.f11291e[this.f11295i - 1] instanceof Integer) {
            aVar = f.a.END_ARRAY;
        } else {
            aVar = f.a.END_OBJECT;
        }
        this.f11289c = aVar;
    }

    private final f.a b(Object obj) {
        if (obj == null) {
            return f.a.NULL;
        }
        if (obj instanceof List) {
            return f.a.BEGIN_ARRAY;
        }
        if (obj instanceof Map) {
            return f.a.BEGIN_OBJECT;
        }
        if (obj instanceof Integer) {
            return f.a.NUMBER;
        }
        if (obj instanceof Long) {
            return f.a.LONG;
        }
        if (obj instanceof Double) {
            return f.a.NUMBER;
        }
        if (obj instanceof e) {
            return f.a.NUMBER;
        }
        if (obj instanceof String) {
            return f.a.STRING;
        }
        if (obj instanceof Boolean) {
            return f.a.BOOLEAN;
        }
        return f.a.ANY;
    }

    private final int u(String str, List<String> list) {
        int i10 = this.f11294h[this.f11295i - 1];
        if (i10 >= list.size() || !Intrinsics.a(list.get(i10), str)) {
            int indexOf = list.indexOf(str);
            if (indexOf != -1) {
                this.f11294h[this.f11295i - 1] = indexOf + 1;
            }
            return indexOf;
        }
        int[] iArr = this.f11294h;
        int i11 = this.f11295i;
        iArr[i11 - 1] = iArr[i11 - 1] + 1;
        return i10;
    }

    public Void C0() {
        if (peek() == f.a.NULL) {
            a();
            return null;
        }
        throw new h5.f("Expected NULL but was " + peek() + " at path " + A());
    }

    public void D() {
        Map<String, Object>[] mapArr = this.f11292f;
        int i10 = this.f11295i;
        Map<String, Object> map = mapArr[i10 - 1];
        this.f11291e[i10 - 1] = null;
        this.f11293g[i10 - 1] = map.entrySet().iterator();
        this.f11294h[this.f11295i - 1] = 0;
        a();
    }

    @NotNull
    public e M0() {
        boolean z10;
        e eVar;
        int i10 = b.f11296a[peek().ordinal()];
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            Object obj = this.f11290d;
            boolean z11 = true;
            if (obj instanceof Integer) {
                z10 = true;
            } else {
                z10 = obj instanceof Long;
            }
            if (!z10) {
                z11 = obj instanceof Double;
            }
            if (z11) {
                eVar = new e(obj.toString());
            } else if (obj instanceof String) {
                eVar = new e((String) obj);
            } else if (obj instanceof e) {
                eVar = (e) obj;
            } else {
                throw new IllegalStateException(("Expected JsonNumber but got " + obj + " instead").toString());
            }
            a();
            return eVar;
        }
        throw new h5.f("Expected a Number but was " + peek() + " at path " + A());
    }

    public int N0(@NotNull List<String> list) {
        while (hasNext()) {
            int u10 = u(nextName(), list);
            if (u10 != -1) {
                return u10;
            }
            skipValue();
        }
        return -1;
    }

    public void close() {
    }

    @NotNull
    /* renamed from: d */
    public h i() {
        boolean z10;
        if (peek() == f.a.BEGIN_ARRAY) {
            List list = (List) this.f11290d;
            int i10 = this.f11295i;
            if (i10 < 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i11 = i10 + 1;
                this.f11295i = i11;
                this.f11291e[i11 - 1] = -1;
                this.f11293g[this.f11295i - 1] = list.iterator();
                a();
                return this;
            }
            throw new IllegalStateException("Nesting too deep".toString());
        }
        throw new h5.f("Expected BEGIN_ARRAY but was " + peek() + " at path " + A());
    }

    @NotNull
    /* renamed from: g */
    public h f() {
        boolean z10;
        if (peek() == f.a.BEGIN_OBJECT) {
            int i10 = this.f11295i;
            if (i10 < 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i11 = i10 + 1;
                this.f11295i = i11;
                this.f11292f[i11 - 1] = (Map) this.f11290d;
                D();
                return this;
            }
            throw new IllegalStateException("Nesting too deep".toString());
        }
        throw new h5.f("Expected BEGIN_OBJECT but was " + peek() + " at path " + A());
    }

    @NotNull
    public List<Object> getPath() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f11288b);
        int i10 = this.f11295i;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f11291e[i11];
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public boolean hasNext() {
        int i10 = b.f11296a[peek().ordinal()];
        return (i10 == 1 || i10 == 2) ? false : true;
    }

    @NotNull
    /* renamed from: m */
    public h h() {
        if (peek() == f.a.END_ARRAY) {
            int i10 = this.f11295i - 1;
            this.f11295i = i10;
            this.f11293g[i10] = null;
            this.f11291e[i10] = null;
            a();
            return this;
        }
        throw new h5.f("Expected END_ARRAY but was " + peek() + " at path " + A());
    }

    public boolean nextBoolean() {
        if (peek() == f.a.BOOLEAN) {
            Boolean bool = (Boolean) this.f11290d;
            bool.booleanValue();
            a();
            return bool.booleanValue();
        }
        throw new h5.f("Expected BOOLEAN but was " + peek() + " at path " + A());
    }

    public double nextDouble() {
        double d10;
        int i10 = b.f11296a[peek().ordinal()];
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            Object obj = this.f11290d;
            if (obj instanceof Integer) {
                d10 = (double) ((Number) obj).intValue();
            } else if (obj instanceof Long) {
                d10 = c.c(((Number) obj).longValue());
            } else if (obj instanceof Double) {
                d10 = ((Number) obj).doubleValue();
            } else if (obj instanceof String) {
                d10 = Double.parseDouble((String) obj);
            } else if (obj instanceof e) {
                d10 = Double.parseDouble(((e) obj).a());
            } else {
                throw new IllegalStateException(("Expected a Double but got " + obj + " instead").toString());
            }
            a();
            return d10;
        }
        throw new h5.f("Expected a Double but was " + peek() + " at path " + A());
    }

    public int nextInt() {
        int i10;
        int i11 = b.f11296a[peek().ordinal()];
        if (i11 == 3 || i11 == 4 || i11 == 5) {
            Object obj = this.f11290d;
            if (obj instanceof Integer) {
                i10 = ((Number) obj).intValue();
            } else if (obj instanceof Long) {
                i10 = c.d(((Number) obj).longValue());
            } else if (obj instanceof Double) {
                i10 = c.a(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                i10 = Integer.parseInt((String) obj);
            } else if (obj instanceof e) {
                i10 = Integer.parseInt(((e) obj).a());
            } else {
                throw new IllegalStateException(("Expected an Int but got " + obj + " instead").toString());
            }
            a();
            return i10;
        }
        throw new h5.f("Expected an Int but was " + peek() + " at path " + A());
    }

    public long nextLong() {
        long j10;
        int i10 = b.f11296a[peek().ordinal()];
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            Object obj = this.f11290d;
            if (obj instanceof Integer) {
                j10 = (long) ((Number) obj).intValue();
            } else if (obj instanceof Long) {
                j10 = ((Number) obj).longValue();
            } else if (obj instanceof Double) {
                j10 = c.b(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                j10 = Long.parseLong((String) obj);
            } else if (obj instanceof e) {
                j10 = Long.parseLong(((e) obj).a());
            } else {
                throw new IllegalStateException(("Expected Int but got " + obj + " instead").toString());
            }
            a();
            return j10;
        }
        throw new h5.f("Expected a Long but was " + peek() + " at path " + A());
    }

    @NotNull
    public String nextName() {
        if (peek() == f.a.NAME) {
            Map.Entry entry = (Map.Entry) this.f11290d;
            this.f11291e[this.f11295i - 1] = entry.getKey();
            this.f11290d = entry.getValue();
            this.f11289c = b(entry.getValue());
            return (String) entry.getKey();
        }
        throw new h5.f("Expected NAME but was " + peek() + " at path " + A());
    }

    public String nextString() {
        int i10 = b.f11296a[peek().ordinal()];
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            String obj = this.f11290d.toString();
            a();
            return obj;
        }
        throw new h5.f("Expected a String but was " + peek() + " at path " + A());
    }

    @NotNull
    /* renamed from: p */
    public h j() {
        int i10 = this.f11295i - 1;
        this.f11295i = i10;
        this.f11293g[i10] = null;
        this.f11291e[i10] = null;
        this.f11292f[i10] = null;
        a();
        return this;
    }

    @NotNull
    public f.a peek() {
        return this.f11289c;
    }

    public void skipValue() {
        a();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Map map, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i10 & 2) != 0 ? r.j() : list);
    }
}
