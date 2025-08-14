package mm;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import km.c;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lm.a;
import org.jetbrains.annotations.NotNull;

public class g implements c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f44003d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f44004e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final List<String> f44005f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Map<String, Integer> f44006g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String[] f44007a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<Integer> f44008b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<a.e.c> f44009c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44010a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                lm.a$e$c$c[] r0 = lm.a.e.c.C0813c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                lm.a$e$c$c r1 = lm.a.e.c.C0813c.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                lm.a$e$c$c r1 = lm.a.e.c.C0813c.INTERNAL_TO_CLASS_ID     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                lm.a$e$c$c r1 = lm.a.e.c.C0813c.DESC_TO_CLASS_ID     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f44010a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: mm.g.b.<clinit>():void");
        }
    }

    static {
        String r02 = z.r0(r.m('k', 'o', 't', 'l', 'i', 'n'), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        f44004e = r02;
        List<String> m10 = r.m(r02 + "/Any", r02 + "/Nothing", r02 + "/Unit", r02 + "/Throwable", r02 + "/Number", r02 + "/Byte", r02 + "/Double", r02 + "/Float", r02 + "/Int", r02 + "/Long", r02 + "/Short", r02 + "/Boolean", r02 + "/Char", r02 + "/CharSequence", r02 + "/String", r02 + "/Comparable", r02 + "/Enum", r02 + "/Array", r02 + "/ByteArray", r02 + "/DoubleArray", r02 + "/FloatArray", r02 + "/IntArray", r02 + "/LongArray", r02 + "/ShortArray", r02 + "/BooleanArray", r02 + "/CharArray", r02 + "/Cloneable", r02 + "/Annotation", r02 + "/collections/Iterable", r02 + "/collections/MutableIterable", r02 + "/collections/Collection", r02 + "/collections/MutableCollection", r02 + "/collections/List", r02 + "/collections/MutableList", r02 + "/collections/Set", r02 + "/collections/MutableSet", r02 + "/collections/Map", r02 + "/collections/MutableMap", r02 + "/collections/Map.Entry", r02 + "/collections/MutableMap.MutableEntry", r02 + "/collections/Iterator", r02 + "/collections/MutableIterator", r02 + "/collections/ListIterator", r02 + "/collections/MutableListIterator");
        f44005f = m10;
        Iterable<IndexedValue> Z0 = z.Z0(m10);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(Z0, 10)), 16));
        for (IndexedValue indexedValue : Z0) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        f44006g = linkedHashMap;
    }

    public g(@NotNull String[] strArr, @NotNull Set<Integer> set, @NotNull List<a.e.c> list) {
        this.f44007a = strArr;
        this.f44008b = set;
        this.f44009c = list;
    }

    public boolean a(int i10) {
        return this.f44008b.contains(Integer.valueOf(i10));
    }

    @NotNull
    public String b(int i10) {
        return getString(i10);
    }

    @NotNull
    public String getString(int i10) {
        String str;
        boolean z10;
        a.e.c cVar = this.f44009c.get(i10);
        if (cVar.K()) {
            str = cVar.D();
        } else {
            if (cVar.I()) {
                List<String> list = f44005f;
                int size = list.size();
                int z11 = cVar.z();
                if (z11 < 0 || z11 >= size) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    str = list.get(cVar.z());
                }
            }
            str = this.f44007a[i10];
        }
        if (cVar.F() >= 2) {
            List<Integer> G = cVar.G();
            Integer num = G.get(0);
            Integer num2 = G.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= str.length()) {
                str = str.substring(num.intValue(), num2.intValue());
            }
        }
        String str2 = str;
        if (cVar.B() >= 2) {
            List<Integer> C = cVar.C();
            str2 = r.K(str2, (char) C.get(0).intValue(), (char) C.get(1).intValue(), false, 4, (Object) null);
        }
        String str3 = str2;
        a.e.c.C0813c y10 = cVar.y();
        if (y10 == null) {
            y10 = a.e.c.C0813c.NONE;
        }
        int i11 = b.f44010a[y10.ordinal()];
        if (i11 == 2) {
            return r.K(str3, '$', '.', false, 4, (Object) null);
        }
        if (i11 != 3) {
            return str3;
        }
        if (str3.length() >= 2) {
            str3 = str3.substring(1, str3.length() - 1);
        }
        return r.K(str3, '$', '.', false, 4, (Object) null);
    }
}
