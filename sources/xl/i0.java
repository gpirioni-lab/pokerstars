package xl;

import gm.z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.y;
import um.e;

public class i0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46827a = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<a.C0876a> f46828b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final List<String> f46829c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final List<String> f46830d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<a.C0876a, c> f46831e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final Map<String, c> f46832f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Set<f> f46833g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final Set<String> f46834h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a.C0876a f46835i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final Map<a.C0876a, f> f46836j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final Map<String, f> f46837k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final List<f> f46838l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final Map<f, f> f46839m;

    public static final class a {

        /* renamed from: xl.i0$a$a  reason: collision with other inner class name */
        public static final class C0876a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final f f46840a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final String f46841b;

            public C0876a(@NotNull f fVar, @NotNull String str) {
                this.f46840a = fVar;
                this.f46841b = str;
            }

            @NotNull
            public final f a() {
                return this.f46840a;
            }

            @NotNull
            public final String b() {
                return this.f46841b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0876a)) {
                    return false;
                }
                C0876a aVar = (C0876a) obj;
                return Intrinsics.a(this.f46840a, aVar.f46840a) && Intrinsics.a(this.f46841b, aVar.f46841b);
            }

            public int hashCode() {
                return (this.f46840a.hashCode() * 31) + this.f46841b.hashCode();
            }

            @NotNull
            public String toString() {
                return "NameAndSignature(name=" + this.f46840a + ", signature=" + this.f46841b + ')';
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final C0876a m(String str, String str2, String str3, String str4) {
            f m10 = f.m(str2);
            z zVar = z.f41716a;
            return new C0876a(m10, zVar.k(str, str2 + '(' + str3 + ')' + str4));
        }

        public final f b(@NotNull f fVar) {
            return f().get(fVar);
        }

        @NotNull
        public final List<String> c() {
            return i0.f46829c;
        }

        @NotNull
        public final Set<f> d() {
            return i0.f46833g;
        }

        @NotNull
        public final Set<String> e() {
            return i0.f46834h;
        }

        @NotNull
        public final Map<f, f> f() {
            return i0.f46839m;
        }

        @NotNull
        public final List<f> g() {
            return i0.f46838l;
        }

        @NotNull
        public final C0876a h() {
            return i0.f46835i;
        }

        @NotNull
        public final Map<String, c> i() {
            return i0.f46832f;
        }

        @NotNull
        public final Map<String, f> j() {
            return i0.f46837k;
        }

        public final boolean k(@NotNull f fVar) {
            return g().contains(fVar);
        }

        @NotNull
        public final b l(@NotNull String str) {
            if (c().contains(str)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            if (((c) n0.j(i(), str)) == c.NULL) {
                return b.OBJECT_PARAMETER_GENERIC;
            }
            return b.OBJECT_PARAMETER_NON_GENERIC;
        }
    }

    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC((String) null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);
        
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;

        private b(String str, boolean z10) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z10;
        }
    }

    public enum c {
        NULL((String) null),
        INDEX(-1),
        FALSE(Boolean.FALSE);
        
        private final Object defaultValue;

        static final class a extends c {
            a(String str, int i10) {
                super(str, i10, (Object) null, (DefaultConstructorMarker) null);
            }
        }

        private c(Object obj) {
            this.defaultValue = obj;
        }
    }

    static {
        Set<String> i10 = t0.i("containsAll", "removeAll", "retainAll");
        ArrayList<a.C0876a> arrayList = new ArrayList<>(s.u(i10, 10));
        for (String a10 : i10) {
            arrayList.add(f46827a.m("java/util/Collection", a10, "Ljava/util/Collection;", e.BOOLEAN.getDesc()));
        }
        f46828b = arrayList;
        ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
        for (a.C0876a b10 : arrayList) {
            arrayList2.add(b10.b());
        }
        f46829c = arrayList2;
        List<a.C0876a> list = f46828b;
        ArrayList arrayList3 = new ArrayList(s.u(list, 10));
        for (a.C0876a a11 : list) {
            arrayList3.add(a11.a().c());
        }
        f46830d = arrayList3;
        z zVar = z.f41716a;
        a aVar = f46827a;
        String i11 = zVar.i("Collection");
        e eVar = e.BOOLEAN;
        a.C0876a a12 = aVar.m(i11, "contains", "Ljava/lang/Object;", eVar.getDesc());
        c cVar = c.FALSE;
        a.C0876a a13 = aVar.m(zVar.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.NULL;
        String i12 = zVar.i("List");
        e eVar2 = e.INT;
        a.C0876a a14 = aVar.m(i12, "indexOf", "Ljava/lang/Object;", eVar2.getDesc());
        c cVar3 = c.INDEX;
        Map<a.C0876a, c> l10 = n0.l(y.a(a12, cVar), y.a(aVar.m(zVar.i("Collection"), "remove", "Ljava/lang/Object;", eVar.getDesc()), cVar), y.a(aVar.m(zVar.i("Map"), "containsKey", "Ljava/lang/Object;", eVar.getDesc()), cVar), y.a(aVar.m(zVar.i("Map"), "containsValue", "Ljava/lang/Object;", eVar.getDesc()), cVar), y.a(aVar.m(zVar.i("Map"), "remove", "Ljava/lang/Object;Ljava/lang/Object;", eVar.getDesc()), cVar), y.a(aVar.m(zVar.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT), y.a(a13, cVar2), y.a(aVar.m(zVar.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2), y.a(a14, cVar3), y.a(aVar.m(zVar.i("List"), "lastIndexOf", "Ljava/lang/Object;", eVar2.getDesc()), cVar3));
        f46831e = l10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(l10.size()));
        for (Map.Entry entry : l10.entrySet()) {
            linkedHashMap.put(((a.C0876a) entry.getKey()).b(), entry.getValue());
        }
        f46832f = linkedHashMap;
        Set<a.C0876a> l11 = u0.l(f46831e.keySet(), f46828b);
        ArrayList arrayList4 = new ArrayList(s.u(l11, 10));
        for (a.C0876a a15 : l11) {
            arrayList4.add(a15.a());
        }
        f46833g = z.X0(arrayList4);
        ArrayList arrayList5 = new ArrayList(s.u(l11, 10));
        for (a.C0876a b11 : l11) {
            arrayList5.add(b11.b());
        }
        f46834h = z.X0(arrayList5);
        a aVar2 = f46827a;
        e eVar3 = e.INT;
        a.C0876a a16 = aVar2.m("java/util/List", "removeAt", eVar3.getDesc(), "Ljava/lang/Object;");
        f46835i = a16;
        z zVar2 = z.f41716a;
        Map<a.C0876a, f> l12 = n0.l(y.a(aVar2.m(zVar2.h("Number"), "toByte", "", e.BYTE.getDesc()), f.m("byteValue")), y.a(aVar2.m(zVar2.h("Number"), "toShort", "", e.SHORT.getDesc()), f.m("shortValue")), y.a(aVar2.m(zVar2.h("Number"), "toInt", "", eVar3.getDesc()), f.m("intValue")), y.a(aVar2.m(zVar2.h("Number"), "toLong", "", e.LONG.getDesc()), f.m("longValue")), y.a(aVar2.m(zVar2.h("Number"), "toFloat", "", e.FLOAT.getDesc()), f.m("floatValue")), y.a(aVar2.m(zVar2.h("Number"), "toDouble", "", e.DOUBLE.getDesc()), f.m("doubleValue")), y.a(a16, f.m("remove")), y.a(aVar2.m(zVar2.h("CharSequence"), "get", eVar3.getDesc(), e.CHAR.getDesc()), f.m("charAt")));
        f46836j = l12;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(l12.size()));
        for (Map.Entry entry2 : l12.entrySet()) {
            linkedHashMap2.put(((a.C0876a) entry2.getKey()).b(), entry2.getValue());
        }
        f46837k = linkedHashMap2;
        Set<a.C0876a> keySet = f46836j.keySet();
        ArrayList arrayList6 = new ArrayList(s.u(keySet, 10));
        for (a.C0876a a17 : keySet) {
            arrayList6.add(a17.a());
        }
        f46838l = arrayList6;
        Set<Map.Entry<a.C0876a, f>> entrySet = f46836j.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList<>(s.u(entrySet, 10));
        for (Map.Entry entry3 : entrySet) {
            arrayList7.add(new Pair(((a.C0876a) entry3.getKey()).a(), entry3.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m.d(m0.e(s.u(arrayList7, 10)), 16));
        for (Pair pair : arrayList7) {
            linkedHashMap3.put((f) pair.d(), (f) pair.c());
        }
        f46839m = linkedHashMap3;
    }
}
