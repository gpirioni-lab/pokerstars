package pm;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.json.matchers.ExactValueMatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.d0;
import pl.e0;
import pl.j1;
import pl.m;
import pl.q;
import pl.t;
import pl.t0;
import pl.u;
import pl.u0;
import pl.x0;
import pl.y;
import pm.f;
import rl.b0;
import rl.c0;
import rl.p;

public class k {

    /* renamed from: e  reason: collision with root package name */
    private static final List<f> f45578e;

    /* renamed from: f  reason: collision with root package name */
    public static final k f45579f;

    /* renamed from: g  reason: collision with root package name */
    private static final e.a f45580g;

    /* renamed from: a  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.types.checker.g f45581a;

    /* renamed from: b  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.types.checker.f f45582b;

    /* renamed from: c  reason: collision with root package name */
    private final e.a f45583c;

    /* renamed from: d  reason: collision with root package name */
    private final Function2<g0, g0, Boolean> f45584d;

    static class a implements e.a {
        a() {
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY;
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = ExactValueMatcher.EQUALS_VALUE_KEY;
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean a(@NotNull f1 f1Var, @NotNull f1 f1Var2) {
            if (f1Var == null) {
                b(0);
            }
            if (f1Var2 == null) {
                b(1);
            }
            return f1Var.equals(f1Var2);
        }
    }

    static class b implements Function2<D, D, Pair<pl.a, pl.a>> {
        b() {
        }

        /* renamed from: a */
        public Pair<pl.a, pl.a> invoke(D d10, D d11) {
            return new Pair<>(d10, d11);
        }
    }

    static class c implements Function1<pl.b, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f45585a;

        c(m mVar) {
            this.f45585a = mVar;
        }

        /* renamed from: a */
        public Boolean invoke(pl.b bVar) {
            return Boolean.valueOf(bVar.b() == this.f45585a);
        }
    }

    static class d implements Function1<pl.b, pl.a> {
        d() {
        }

        /* renamed from: a */
        public pl.b invoke(pl.b bVar) {
            return bVar;
        }
    }

    static class e implements Function1<pl.b, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ pl.e f45586a;

        e(pl.e eVar) {
            this.f45586a = eVar;
        }

        /* renamed from: a */
        public Boolean invoke(pl.b bVar) {
            boolean z10 = false;
            if (!t.g(bVar.getVisibility()) && t.h(bVar, this.f45586a, false)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    static class f implements Function1<pl.b, pl.a> {
        f() {
        }

        /* renamed from: a */
        public pl.a invoke(pl.b bVar) {
            return bVar;
        }
    }

    static class g implements Function1<pl.b, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f45587a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ pl.b f45588b;

        g(j jVar, pl.b bVar) {
            this.f45587a = jVar;
            this.f45588b = bVar;
        }

        /* renamed from: a */
        public Unit invoke(pl.b bVar) {
            this.f45587a.b(this.f45588b, bVar);
            return Unit.f39065a;
        }
    }

    static /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45589a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f45590b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f45591c;

        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0069 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0073 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007d */
        static {
            /*
                pl.e0[] r0 = pl.e0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f45591c = r0
                r1 = 1
                pl.e0 r2 = pl.e0.FINAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f45591c     // Catch:{ NoSuchFieldError -> 0x001d }
                pl.e0 r3 = pl.e0.SEALED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f45591c     // Catch:{ NoSuchFieldError -> 0x0028 }
                pl.e0 r4 = pl.e0.OPEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f45591c     // Catch:{ NoSuchFieldError -> 0x0033 }
                pl.e0 r5 = pl.e0.ABSTRACT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                pm.k$i$a[] r4 = pm.k.i.a.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f45590b = r4
                pm.k$i$a r5 = pm.k.i.a.OVERRIDABLE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = f45590b     // Catch:{ NoSuchFieldError -> 0x004e }
                pm.k$i$a r5 = pm.k.i.a.CONFLICT     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r4 = f45590b     // Catch:{ NoSuchFieldError -> 0x0058 }
                pm.k$i$a r5 = pm.k.i.a.INCOMPATIBLE     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                pm.f$b[] r4 = pm.f.b.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f45589a = r4
                pm.f$b r5 = pm.f.b.OVERRIDABLE     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                int[] r1 = f45589a     // Catch:{ NoSuchFieldError -> 0x0073 }
                pm.f$b r4 = pm.f.b.CONFLICT     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                int[] r0 = f45589a     // Catch:{ NoSuchFieldError -> 0x007d }
                pm.f$b r1 = pm.f.b.INCOMPATIBLE     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r0 = f45589a     // Catch:{ NoSuchFieldError -> 0x0087 }
                pm.f$b r1 = pm.f.b.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: pm.k.h.<clinit>():void");
        }
    }

    public static class i {

        /* renamed from: c  reason: collision with root package name */
        private static final i f45592c = new i(a.OVERRIDABLE, "SUCCESS");

        /* renamed from: a  reason: collision with root package name */
        private final a f45593a;

        /* renamed from: b  reason: collision with root package name */
        private final String f45594b;

        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(@NotNull a aVar, @NotNull String str) {
            if (aVar == null) {
                a(3);
            }
            if (str == null) {
                a(4);
            }
            this.f45593a = aVar;
            this.f45594b = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x0038  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x003b  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x005a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static /* synthetic */ void a(int r10) {
            /*
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                if (r10 == r3) goto L_0x000f
                if (r10 == r2) goto L_0x000f
                if (r10 == r1) goto L_0x000f
                if (r10 == r0) goto L_0x000f
                java.lang.String r4 = "@NotNull method %s.%s must not return null"
                goto L_0x0011
            L_0x000f:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            L_0x0011:
                if (r10 == r3) goto L_0x001b
                if (r10 == r2) goto L_0x001b
                if (r10 == r1) goto L_0x001b
                if (r10 == r0) goto L_0x001b
                r5 = 2
                goto L_0x001c
            L_0x001b:
                r5 = 3
            L_0x001c:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "success"
                java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo"
                r8 = 0
                if (r10 == r3) goto L_0x0031
                if (r10 == r2) goto L_0x0031
                if (r10 == r1) goto L_0x002e
                if (r10 == r0) goto L_0x0031
                r5[r8] = r7
                goto L_0x0035
            L_0x002e:
                r5[r8] = r6
                goto L_0x0035
            L_0x0031:
                java.lang.String r9 = "debugMessage"
                r5[r8] = r9
            L_0x0035:
                switch(r10) {
                    case 1: goto L_0x0045;
                    case 2: goto L_0x0045;
                    case 3: goto L_0x0045;
                    case 4: goto L_0x0045;
                    case 5: goto L_0x0040;
                    case 6: goto L_0x003b;
                    default: goto L_0x0038;
                }
            L_0x0038:
                r5[r3] = r6
                goto L_0x0047
            L_0x003b:
                java.lang.String r6 = "getDebugMessage"
                r5[r3] = r6
                goto L_0x0047
            L_0x0040:
                java.lang.String r6 = "getResult"
                r5[r3] = r6
                goto L_0x0047
            L_0x0045:
                r5[r3] = r7
            L_0x0047:
                if (r10 == r3) goto L_0x005a
                if (r10 == r2) goto L_0x0055
                if (r10 == r1) goto L_0x0050
                if (r10 == r0) goto L_0x0050
                goto L_0x005e
            L_0x0050:
                java.lang.String r6 = "<init>"
                r5[r2] = r6
                goto L_0x005e
            L_0x0055:
                java.lang.String r6 = "conflict"
                r5[r2] = r6
                goto L_0x005e
            L_0x005a:
                java.lang.String r6 = "incompatible"
                r5[r2] = r6
            L_0x005e:
                java.lang.String r4 = java.lang.String.format(r4, r5)
                if (r10 == r3) goto L_0x0070
                if (r10 == r2) goto L_0x0070
                if (r10 == r1) goto L_0x0070
                if (r10 == r0) goto L_0x0070
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                r10.<init>(r4)
                goto L_0x0075
            L_0x0070:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                r10.<init>(r4)
            L_0x0075:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: pm.k.i.a(int):void");
        }

        @NotNull
        public static i b(@NotNull String str) {
            if (str == null) {
                a(2);
            }
            return new i(a.CONFLICT, str);
        }

        @NotNull
        public static i d(@NotNull String str) {
            if (str == null) {
                a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        @NotNull
        public static i e() {
            i iVar = f45592c;
            if (iVar == null) {
                a(0);
            }
            return iVar;
        }

        @NotNull
        public a c() {
            a aVar = this.f45593a;
            if (aVar == null) {
                a(5);
            }
            return aVar;
        }
    }

    static {
        Class<f> cls = f.class;
        f45578e = z.T0(ServiceLoader.load(cls, cls.getClassLoader()));
        a aVar = new a();
        f45580g = aVar;
        f45579f = new k(aVar, g.a.f42954a, f.a.f42953a, (Function2<g0, g0, Boolean>) null);
    }

    private k(@NotNull e.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar, Function2<g0, g0, Boolean> function2) {
        if (aVar == null) {
            a(5);
        }
        if (gVar == null) {
            a(6);
        }
        if (fVar == null) {
            a(7);
        }
        this.f45583c = aVar;
        this.f45581a = gVar;
        this.f45582b = fVar;
        this.f45584d = function2;
    }

    private static boolean A(t0 t0Var, t0 t0Var2) {
        if (t0Var == null || t0Var2 == null) {
            return true;
        }
        return H(t0Var, t0Var2);
    }

    public static boolean B(@NotNull pl.a aVar, @NotNull pl.a aVar2) {
        if (aVar == null) {
            a(67);
        }
        if (aVar2 == null) {
            a(68);
        }
        g0 returnType = aVar.getReturnType();
        g0 returnType2 = aVar2.getReturnType();
        if (!H(aVar, aVar2)) {
            return false;
        }
        e1 l10 = f45579f.l(aVar.getTypeParameters(), aVar2.getTypeParameters());
        if (aVar instanceof y) {
            return G(aVar, returnType, aVar2, returnType2, l10);
        }
        if (aVar instanceof u0) {
            u0 u0Var = (u0) aVar;
            u0 u0Var2 = (u0) aVar2;
            if (!A(u0Var.g(), u0Var2.g())) {
                return false;
            }
            if (u0Var.K() && u0Var2.K()) {
                return kotlin.reflect.jvm.internal.impl.types.f.f43027a.k(l10, returnType.N0(), returnType2.N0());
            }
            if ((u0Var.K() || !u0Var2.K()) && G(aVar, returnType, aVar2, returnType2, l10)) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("Unexpected callable: " + aVar.getClass());
    }

    private static boolean C(@NotNull pl.a aVar, @NotNull Collection<pl.a> collection) {
        if (aVar == null) {
            a(71);
        }
        if (collection == null) {
            a(72);
        }
        for (pl.a B : collection) {
            if (!B(aVar, B)) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(@NotNull pl.a aVar, @NotNull g0 g0Var, @NotNull pl.a aVar2, @NotNull g0 g0Var2, @NotNull e1 e1Var) {
        if (aVar == null) {
            a(73);
        }
        if (g0Var == null) {
            a(74);
        }
        if (aVar2 == null) {
            a(75);
        }
        if (g0Var2 == null) {
            a(76);
        }
        if (e1Var == null) {
            a(77);
        }
        return kotlin.reflect.jvm.internal.impl.types.f.f43027a.r(e1Var, g0Var.N0(), g0Var2.N0());
    }

    private static boolean H(@NotNull q qVar, @NotNull q qVar2) {
        if (qVar == null) {
            a(69);
        }
        if (qVar2 == null) {
            a(70);
        }
        Integer d10 = t.d(qVar.getVisibility(), qVar2.getVisibility());
        if (d10 == null || d10.intValue() >= 0) {
            return true;
        }
        return false;
    }

    public static boolean I(@NotNull d0 d0Var, @NotNull d0 d0Var2, boolean z10) {
        if (d0Var == null) {
            a(57);
        }
        if (d0Var2 == null) {
            a(58);
        }
        if (t.g(d0Var2.getVisibility()) || !t.h(d0Var2, d0Var, z10)) {
            return false;
        }
        return true;
    }

    public static <D extends pl.a> boolean J(@NotNull D d10, @NotNull D d11, boolean z10, boolean z11) {
        if (d10 == null) {
            a(13);
        }
        if (d11 == null) {
            a(14);
        }
        if (!d10.equals(d11) && c.f45569a.f(d10.a(), d11.a(), z10, z11)) {
            return true;
        }
        pl.a a10 = d11.a();
        for (pl.a f10 : e.d(d10)) {
            if (c.f45569a.f(a10, f10, z10, z11)) {
                return true;
            }
        }
        return false;
    }

    public static void K(@NotNull pl.b bVar, Function1<pl.b, Unit> function1) {
        u uVar;
        Function1<pl.b, Unit> function12;
        if (bVar == null) {
            a(107);
        }
        for (pl.b bVar2 : bVar.e()) {
            if (bVar2.getVisibility() == t.f45540g) {
                K(bVar2, function1);
            }
        }
        if (bVar.getVisibility() == t.f45540g) {
            u h10 = h(bVar);
            if (h10 == null) {
                if (function1 != null) {
                    function1.invoke(bVar);
                }
                uVar = t.f45538e;
            } else {
                uVar = h10;
            }
            if (bVar instanceof c0) {
                ((c0) bVar).a1(uVar);
                for (t0 next : ((u0) bVar).t()) {
                    if (h10 == null) {
                        function12 = null;
                    } else {
                        function12 = function1;
                    }
                    K(next, function12);
                }
            } else if (bVar instanceof p) {
                ((p) bVar).h1(uVar);
            } else {
                b0 b0Var = (b0) bVar;
                b0Var.M0(uVar);
                if (uVar != b0Var.T().getVisibility()) {
                    b0Var.K0(false);
                }
            }
        }
    }

    @NotNull
    public static <H> H L(@NotNull Collection<H> collection, @NotNull Function1<H, pl.a> function1) {
        if (collection == null) {
            a(78);
        }
        if (function1 == null) {
            a(79);
        }
        if (collection.size() == 1) {
            H g02 = z.g0(collection);
            if (g02 == null) {
                a(80);
            }
            return g02;
        }
        ArrayList arrayList = new ArrayList(2);
        List w02 = z.w0(collection, function1);
        H g03 = z.g0(collection);
        pl.a invoke = function1.invoke(g03);
        for (H next : collection) {
            pl.a invoke2 = function1.invoke(next);
            if (C(invoke2, w02)) {
                arrayList.add(next);
            }
            if (B(invoke2, invoke) && !B(invoke, invoke2)) {
                g03 = next;
            }
        }
        if (arrayList.isEmpty()) {
            if (g03 == null) {
                a(81);
            }
            return g03;
        } else if (arrayList.size() == 1) {
            H g04 = z.g0(arrayList);
            if (g04 == null) {
                a(82);
            }
            return g04;
        } else {
            H h10 = null;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                H next2 = it.next();
                if (!kotlin.reflect.jvm.internal.impl.types.d0.b(function1.invoke(next2).getReturnType())) {
                    h10 = next2;
                    break;
                }
            }
            if (h10 != null) {
                return h10;
            }
            H g05 = z.g0(arrayList);
            if (g05 == null) {
                a(84);
            }
            return g05;
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        int i12 = i10;
        if (!(i12 == 11 || i12 == 12 || i12 == 16 || i12 == 21 || i12 == 95 || i12 == 98 || i12 == 103 || i12 == 44 || i12 == 45)) {
            switch (i12) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i12) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i12) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i12) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                            }
                    }
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i12 == 11 || i12 == 12 || i12 == 16 || i12 == 21 || i12 == 95 || i12 == 98 || i12 == 103 || i12 == 44 || i12 == 45)) {
            switch (i12) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i12) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i12) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i12) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                            }
                    }
            }
        }
        i11 = 2;
        Object[] objArr = new Object[i11];
        switch (i12) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 30:
            case 40:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 31:
            case 41:
                objArr[0] = "subDescriptor";
                break;
            case 42:
                objArr[0] = "firstParameters";
                break;
            case 43:
                objArr[0] = "secondParameters";
                break;
            case 46:
                objArr[0] = "typeInSuper";
                break;
            case 47:
                objArr[0] = "typeInSub";
                break;
            case 48:
            case 51:
            case 77:
                objArr[0] = "typeCheckerState";
                break;
            case 49:
                objArr[0] = "superTypeParameter";
                break;
            case 50:
                objArr[0] = "subTypeParameter";
                break;
            case 52:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 53:
                objArr[0] = "membersFromSupertypes";
                break;
            case 54:
                objArr[0] = "membersFromCurrent";
                break;
            case 55:
            case 61:
            case 64:
            case 86:
            case 89:
            case 96:
                objArr[0] = "current";
                break;
            case 56:
            case 62:
            case 66:
            case 87:
            case 106:
                objArr[0] = "strategy";
                break;
            case 57:
                objArr[0] = "overriding";
                break;
            case 58:
                objArr[0] = "fromSuper";
                break;
            case 59:
                objArr[0] = "fromCurrent";
                break;
            case 60:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 63:
            case 65:
                objArr[0] = "notOverridden";
                break;
            case 67:
            case 69:
            case 73:
                objArr[0] = CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY;
                break;
            case 68:
            case 70:
            case 75:
                objArr[0] = "b";
                break;
            case 71:
                objArr[0] = "candidate";
                break;
            case 72:
            case 88:
            case 93:
            case 109:
                objArr[0] = "descriptors";
                break;
            case 74:
                objArr[0] = "aReturnType";
                break;
            case 76:
                objArr[0] = "bReturnType";
                break;
            case 78:
            case 85:
                objArr[0] = "overridables";
                break;
            case 79:
            case 101:
                objArr[0] = "descriptorByHandle";
                break;
            case 94:
                objArr[0] = "classModality";
                break;
            case 97:
                objArr[0] = "toFilter";
                break;
            case 99:
            case 104:
                objArr[0] = "overrider";
                break;
            case 100:
            case 105:
                objArr[0] = "extractFrom";
                break;
            case 102:
                objArr[0] = "onConflict";
                break;
            case 107:
            case 108:
                objArr[0] = "memberDescriptor";
                break;
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
        }
        if (i12 == 11 || i12 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i12 != 16) {
            if (i12 != 21) {
                if (i12 == 95) {
                    objArr[1] = "getMinimalModality";
                } else if (i12 == 98) {
                    objArr[1] = "filterVisibleFakeOverrides";
                } else if (i12 != 103) {
                    if (i12 != 44 && i12 != 45) {
                        switch (i12) {
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                                break;
                            default:
                                switch (i12) {
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                        objArr[1] = "isOverridableByWithoutExternalConditions";
                                        break;
                                    default:
                                        switch (i12) {
                                            case 80:
                                            case 81:
                                            case 82:
                                            case 83:
                                            case 84:
                                                objArr[1] = "selectMostSpecificMember";
                                                break;
                                            default:
                                                switch (i12) {
                                                    case 90:
                                                    case 91:
                                                    case 92:
                                                        objArr[1] = "determineModalityForFakeOverride";
                                                        break;
                                                    default:
                                                        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                                        break;
                                                }
                                        }
                                }
                        }
                    } else {
                        objArr[1] = "createTypeCheckerState";
                    }
                } else {
                    objArr[1] = "extractMembersOverridableInBothWays";
                }
            }
            objArr[1] = "isOverridableBy";
        } else {
            objArr[1] = "getOverriddenDeclarations";
        }
        switch (i12) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 30:
            case 31:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 40:
            case 41:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 42:
            case 43:
                objArr[2] = "createTypeCheckerState";
                break;
            case 46:
            case 47:
            case 48:
                objArr[2] = "areTypesEquivalent";
                break;
            case 49:
            case 50:
            case 51:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 57:
            case 58:
                objArr[2] = "isVisibleForOverride";
                break;
            case 59:
            case 60:
            case 61:
            case 62:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 63:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 64:
            case 65:
            case 66:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 67:
            case 68:
                objArr[2] = "isMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 71:
            case 72:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 78:
            case 79:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 85:
            case 86:
            case 87:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 88:
            case 89:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 93:
            case 94:
                objArr[2] = "getMinimalModality";
                break;
            case 96:
            case 97:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 99:
            case 100:
            case 101:
            case 102:
            case 104:
            case 105:
            case 106:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 107:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 108:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 109:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i12 == 11 || i12 == 12 || i12 == 16 || i12 == 21 || i12 == 95 || i12 == 98 || i12 == 103 || i12 == 44 || i12 == 45)) {
            switch (i12) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i12) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i12) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i12) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            th2 = new IllegalArgumentException(format);
                                            break;
                                    }
                            }
                    }
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    private static boolean b(@NotNull Collection<pl.b> collection) {
        if (collection == null) {
            a(63);
        }
        if (collection.size() < 2) {
            return true;
        }
        return z.T(collection, new c(collection.iterator().next().b()));
    }

    private static boolean c(@NotNull pl.f1 f1Var, @NotNull pl.f1 f1Var2, @NotNull e1 e1Var) {
        if (f1Var == null) {
            a(49);
        }
        if (f1Var2 == null) {
            a(50);
        }
        if (e1Var == null) {
            a(51);
        }
        List<g0> upperBounds = f1Var.getUpperBounds();
        ArrayList arrayList = new ArrayList(f1Var2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (g0 next : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (d(next, (g0) listIterator.next(), e1Var)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    private static boolean d(@NotNull g0 g0Var, @NotNull g0 g0Var2, @NotNull e1 e1Var) {
        boolean z10;
        if (g0Var == null) {
            a(46);
        }
        if (g0Var2 == null) {
            a(47);
        }
        if (e1Var == null) {
            a(48);
        }
        if (!i0.a(g0Var) || !i0.a(g0Var2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return kotlin.reflect.jvm.internal.impl.types.f.f43027a.k(e1Var, g0Var.N0(), g0Var2.N0());
    }

    private static i e(pl.a aVar, pl.a aVar2) {
        boolean z10;
        boolean z11 = true;
        if (aVar.L() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (aVar2.L() != null) {
            z11 = false;
        }
        if (z10 != z11) {
            return i.d("Receiver presence mismatch");
        }
        if (aVar.h().size() != aVar2.h().size()) {
            return i.d("Value parameter number mismatch");
        }
        return null;
    }

    private static void f(@NotNull pl.b bVar, @NotNull Set<pl.b> set) {
        if (bVar == null) {
            a(17);
        }
        if (set == null) {
            a(18);
        }
        if (bVar.getKind().isReal()) {
            set.add(bVar);
        } else if (!bVar.e().isEmpty()) {
            for (pl.b f10 : bVar.e()) {
                f(f10, set);
            }
        } else {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + bVar);
        }
    }

    private static List<g0> g(pl.a aVar) {
        x0 L = aVar.L();
        ArrayList arrayList = new ArrayList();
        if (L != null) {
            arrayList.add(L.getType());
        }
        for (j1 type : aVar.h()) {
            arrayList.add(type.getType());
        }
        return arrayList;
    }

    private static u h(@NotNull pl.b bVar) {
        if (bVar == null) {
            a(108);
        }
        Collection<? extends pl.b> e10 = bVar.e();
        u u10 = u(e10);
        if (u10 == null) {
            return null;
        }
        if (bVar.getKind() != b.a.FAKE_OVERRIDE) {
            return u10.f();
        }
        for (pl.b bVar2 : e10) {
            if (bVar2.q() != e0.ABSTRACT && !bVar2.getVisibility().equals(u10)) {
                return null;
            }
        }
        return u10;
    }

    @NotNull
    public static k i(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar, @NotNull e.a aVar) {
        if (gVar == null) {
            a(3);
        }
        if (aVar == null) {
            a(4);
        }
        return new k(aVar, gVar, f.a.f42953a, (Function2<g0, g0, Boolean>) null);
    }

    private static void j(@NotNull Collection<pl.b> collection, @NotNull pl.e eVar, @NotNull j jVar) {
        u uVar;
        if (collection == null) {
            a(85);
        }
        if (eVar == null) {
            a(86);
        }
        if (jVar == null) {
            a(87);
        }
        Collection<pl.b> t10 = t(eVar, collection);
        boolean isEmpty = t10.isEmpty();
        if (!isEmpty) {
            collection = t10;
        }
        e0 n10 = n(collection, eVar);
        if (isEmpty) {
            uVar = t.f45541h;
        } else {
            uVar = t.f45540g;
        }
        pl.e eVar2 = eVar;
        pl.b w10 = ((pl.b) L(collection, new d())).w(eVar2, n10, uVar, b.a.FAKE_OVERRIDE, false);
        jVar.d(w10, collection);
        jVar.a(w10);
    }

    private static void k(@NotNull pl.e eVar, @NotNull Collection<pl.b> collection, @NotNull j jVar) {
        if (eVar == null) {
            a(64);
        }
        if (collection == null) {
            a(65);
        }
        if (jVar == null) {
            a(66);
        }
        if (b(collection)) {
            for (pl.b singleton : collection) {
                j(Collections.singleton(singleton), eVar, jVar);
            }
            return;
        }
        LinkedList linkedList = new LinkedList(collection);
        while (!linkedList.isEmpty()) {
            j(q(q.a(linkedList), linkedList, jVar), eVar, jVar);
        }
    }

    @NotNull
    private e1 l(@NotNull List<pl.f1> list, @NotNull List<pl.f1> list2) {
        if (list == null) {
            a(42);
        }
        if (list2 == null) {
            a(43);
        }
        if (list.isEmpty()) {
            e1 I0 = new l((Map<f1, ? extends f1>) null, this.f45583c, this.f45581a, this.f45582b, this.f45584d).I0(true, true);
            if (I0 == null) {
                a(44);
            }
            return I0;
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashMap.put(list.get(i10).i(), list2.get(i10).i());
        }
        e1 I02 = new l(hashMap, this.f45583c, this.f45581a, this.f45582b, this.f45584d).I0(true, true);
        if (I02 == null) {
            a(45);
        }
        return I02;
    }

    @NotNull
    public static k m(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            a(0);
        }
        return new k(f45580g, gVar, f.a.f42953a, (Function2<g0, g0, Boolean>) null);
    }

    @NotNull
    private static e0 n(@NotNull Collection<pl.b> collection, @NotNull pl.e eVar) {
        e0 e0Var;
        if (collection == null) {
            a(88);
        }
        if (eVar == null) {
            a(89);
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (pl.b next : collection) {
            int i10 = h.f45591c[next.q().ordinal()];
            if (i10 == 1) {
                e0 e0Var2 = e0.FINAL;
                if (e0Var2 == null) {
                    a(90);
                }
                return e0Var2;
            } else if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + next);
            } else if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        if (!(!eVar.k0() || eVar.q() == e0.ABSTRACT || eVar.q() == e0.SEALED)) {
            z10 = true;
        }
        if (z11 && !z12) {
            e0 e0Var3 = e0.OPEN;
            if (e0Var3 == null) {
                a(91);
            }
            return e0Var3;
        } else if (z11 || !z12) {
            HashSet hashSet = new HashSet();
            for (pl.b z13 : collection) {
                hashSet.addAll(z(z13));
            }
            return y(r(hashSet), z10, eVar.q());
        } else {
            if (z10) {
                e0Var = eVar.q();
            } else {
                e0Var = e0.ABSTRACT;
            }
            if (e0Var == null) {
                a(92);
            }
            return e0Var;
        }
    }

    private Collection<pl.b> o(@NotNull pl.b bVar, @NotNull Collection<? extends pl.b> collection, @NotNull pl.e eVar, @NotNull j jVar) {
        if (bVar == null) {
            a(59);
        }
        if (collection == null) {
            a(60);
        }
        if (eVar == null) {
            a(61);
        }
        if (jVar == null) {
            a(62);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        jn.g b10 = jn.g.b();
        for (pl.b bVar2 : collection) {
            i.a c10 = D(bVar2, bVar, eVar).c();
            boolean I = I(bVar, bVar2, false);
            int i10 = h.f45590b[c10.ordinal()];
            if (i10 == 1) {
                if (I) {
                    b10.add(bVar2);
                }
                arrayList.add(bVar2);
            } else if (i10 == 2) {
                if (I) {
                    jVar.c(bVar2, bVar);
                }
                arrayList.add(bVar2);
            }
        }
        jVar.d(bVar, b10);
        return arrayList;
    }

    @NotNull
    public static <H> Collection<H> p(@NotNull H h10, @NotNull Collection<H> collection, @NotNull Function1<H, pl.a> function1, @NotNull Function1<H, Unit> function12) {
        if (h10 == null) {
            a(99);
        }
        if (collection == null) {
            a(100);
        }
        if (function1 == null) {
            a(101);
        }
        if (function12 == null) {
            a(102);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h10);
        pl.a invoke = function1.invoke(h10);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            pl.a invoke2 = function1.invoke(next);
            if (h10 == next) {
                it.remove();
            } else {
                i.a x10 = x(invoke, invoke2);
                if (x10 == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (x10 == i.a.CONFLICT) {
                    function12.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    @NotNull
    private static Collection<pl.b> q(@NotNull pl.b bVar, @NotNull Queue<pl.b> queue, @NotNull j jVar) {
        if (bVar == null) {
            a(104);
        }
        if (queue == null) {
            a(105);
        }
        if (jVar == null) {
            a(106);
        }
        return p(bVar, queue, new f(), new g(jVar, bVar));
    }

    @NotNull
    public static <D extends pl.a> Set<D> r(@NotNull Set<D> set) {
        boolean z10;
        if (set == null) {
            a(8);
        }
        if (set.isEmpty() || !tm.c.u(tm.c.p((m) set.iterator().next()))) {
            z10 = false;
        } else {
            z10 = true;
        }
        return s(set, z10, (Function0<?>) null, new b());
    }

    @NotNull
    public static <D> Set<D> s(@NotNull Set<D> set, boolean z10, Function0<?> function0, @NotNull Function2<? super D, ? super D, Pair<pl.a, pl.a>> function2) {
        if (set == null) {
            a(9);
        }
        if (function2 == null) {
            a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (D next : set) {
            if (function0 != null) {
                function0.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(next);
                    break;
                }
                Pair invoke = function2.invoke(next, it.next());
                pl.a aVar = (pl.a) invoke.a();
                pl.a aVar2 = (pl.a) invoke.b();
                if (J(aVar, aVar2, z10, true)) {
                    it.remove();
                } else if (J(aVar2, aVar, z10, true)) {
                    break;
                }
            }
        }
        return linkedHashSet;
    }

    @NotNull
    private static Collection<pl.b> t(@NotNull pl.e eVar, @NotNull Collection<pl.b> collection) {
        if (eVar == null) {
            a(96);
        }
        if (collection == null) {
            a(97);
        }
        List d02 = z.d0(collection, new e(eVar));
        if (d02 == null) {
            a(98);
        }
        return d02;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static pl.u u(@org.jetbrains.annotations.NotNull java.util.Collection<? extends pl.b> r5) {
        /*
            if (r5 != 0) goto L_0x0007
            r0 = 109(0x6d, float:1.53E-43)
            a(r0)
        L_0x0007:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0010
            pl.u r5 = pl.t.f45545l
            return r5
        L_0x0010:
            java.util.Iterator r0 = r5.iterator()
            r1 = 0
        L_0x0015:
            r2 = r1
        L_0x0016:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0038
            java.lang.Object r3 = r0.next()
            pl.b r3 = (pl.b) r3
            pl.u r3 = r3.getVisibility()
            if (r2 != 0) goto L_0x002a
        L_0x0028:
            r2 = r3
            goto L_0x0016
        L_0x002a:
            java.lang.Integer r4 = pl.t.d(r3, r2)
            if (r4 != 0) goto L_0x0031
            goto L_0x0015
        L_0x0031:
            int r4 = r4.intValue()
            if (r4 <= 0) goto L_0x0016
            goto L_0x0028
        L_0x0038:
            if (r2 != 0) goto L_0x003b
            return r1
        L_0x003b:
            java.util.Iterator r5 = r5.iterator()
        L_0x003f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x005c
            java.lang.Object r0 = r5.next()
            pl.b r0 = (pl.b) r0
            pl.u r0 = r0.getVisibility()
            java.lang.Integer r0 = pl.t.d(r2, r0)
            if (r0 == 0) goto L_0x005b
            int r0 = r0.intValue()
            if (r0 >= 0) goto L_0x003f
        L_0x005b:
            return r1
        L_0x005c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pm.k.u(java.util.Collection):pl.u");
    }

    public static i w(@NotNull pl.a aVar, @NotNull pl.a aVar2) {
        boolean z10;
        if (aVar == null) {
            a(40);
        }
        if (aVar2 == null) {
            a(41);
        }
        boolean z11 = aVar instanceof y;
        if ((z11 && !(aVar2 instanceof y)) || (((z10 = aVar instanceof u0)) && !(aVar2 instanceof u0))) {
            return i.d("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + aVar);
        } else if (!aVar.getName().equals(aVar2.getName())) {
            return i.d("Name mismatch");
        } else {
            i e10 = e(aVar, aVar2);
            if (e10 != null) {
                return e10;
            }
            return null;
        }
    }

    public static i.a x(pl.a aVar, pl.a aVar2) {
        k kVar = f45579f;
        i.a c10 = kVar.D(aVar2, aVar, (pl.e) null).c();
        i.a c11 = kVar.D(aVar, aVar2, (pl.e) null).c();
        i.a aVar3 = i.a.OVERRIDABLE;
        if (c10 == aVar3 && c11 == aVar3) {
            return aVar3;
        }
        i.a aVar4 = i.a.CONFLICT;
        if (c10 == aVar4 || c11 == aVar4) {
            return aVar4;
        }
        return i.a.INCOMPATIBLE;
    }

    @NotNull
    private static e0 y(@NotNull Collection<pl.b> collection, boolean z10, @NotNull e0 e0Var) {
        e0 e0Var2;
        if (collection == null) {
            a(93);
        }
        if (e0Var == null) {
            a(94);
        }
        e0 e0Var3 = e0.ABSTRACT;
        for (pl.b next : collection) {
            if (!z10 || next.q() != e0.ABSTRACT) {
                e0Var2 = next.q();
            } else {
                e0Var2 = e0Var;
            }
            if (e0Var2.compareTo(e0Var3) < 0) {
                e0Var3 = e0Var2;
            }
        }
        if (e0Var3 == null) {
            a(95);
        }
        return e0Var3;
    }

    @NotNull
    public static Set<pl.b> z(@NotNull pl.b bVar) {
        if (bVar == null) {
            a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f(bVar, linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    public i D(@NotNull pl.a aVar, @NotNull pl.a aVar2, pl.e eVar) {
        if (aVar == null) {
            a(19);
        }
        if (aVar2 == null) {
            a(20);
        }
        i E = E(aVar, aVar2, eVar, false);
        if (E == null) {
            a(21);
        }
        return E;
    }

    @NotNull
    public i E(@NotNull pl.a aVar, @NotNull pl.a aVar2, pl.e eVar, boolean z10) {
        boolean z11;
        if (aVar == null) {
            a(22);
        }
        if (aVar2 == null) {
            a(23);
        }
        i F = F(aVar, aVar2, z10);
        if (F.c() == i.a.OVERRIDABLE) {
            z11 = true;
        } else {
            z11 = false;
        }
        for (f next : f45578e) {
            if (next.a() != f.a.CONFLICTS_ONLY && (!z11 || next.a() != f.a.SUCCESS_ONLY)) {
                int i10 = h.f45589a[next.b(aVar, aVar2, eVar).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    i b10 = i.b("External condition failed");
                    if (b10 == null) {
                        a(24);
                    }
                    return b10;
                } else if (i10 == 3) {
                    i d10 = i.d("External condition");
                    if (d10 == null) {
                        a(25);
                    }
                    return d10;
                }
            }
        }
        if (!z11) {
            return F;
        }
        for (f next2 : f45578e) {
            if (next2.a() == f.a.CONFLICTS_ONLY) {
                int i11 = h.f45589a[next2.b(aVar, aVar2, eVar).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + next2.getClass().getName() + " condition. It's not supposed to end with success");
                } else if (i11 == 2) {
                    i b11 = i.b("External condition failed");
                    if (b11 == null) {
                        a(27);
                    }
                    return b11;
                } else if (i11 == 3) {
                    i d11 = i.d("External condition");
                    if (d11 == null) {
                        a(28);
                    }
                    return d11;
                }
            }
        }
        i e10 = i.e();
        if (e10 == null) {
            a(29);
        }
        return e10;
    }

    @NotNull
    public i F(@NotNull pl.a aVar, @NotNull pl.a aVar2, boolean z10) {
        if (aVar == null) {
            a(30);
        }
        if (aVar2 == null) {
            a(31);
        }
        i w10 = w(aVar, aVar2);
        if (w10 != null) {
            return w10;
        }
        List<g0> g10 = g(aVar);
        List<g0> g11 = g(aVar2);
        List<pl.f1> typeParameters = aVar.getTypeParameters();
        List<pl.f1> typeParameters2 = aVar2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < g10.size()) {
                if (!kotlin.reflect.jvm.internal.impl.types.checker.e.f42952a.b(g10.get(i10), g11.get(i10))) {
                    i d10 = i.d("Type parameter number mismatch");
                    if (d10 == null) {
                        a(33);
                    }
                    return d10;
                }
                i10++;
            }
            i b10 = i.b("Type parameter number mismatch");
            if (b10 == null) {
                a(34);
            }
            return b10;
        }
        e1 l10 = l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!c(typeParameters.get(i11), typeParameters2.get(i11), l10)) {
                i d11 = i.d("Type parameter bounds mismatch");
                if (d11 == null) {
                    a(35);
                }
                return d11;
            }
        }
        for (int i12 = 0; i12 < g10.size(); i12++) {
            if (!d(g10.get(i12), g11.get(i12), l10)) {
                i d12 = i.d("Value parameter type mismatch");
                if (d12 == null) {
                    a(36);
                }
                return d12;
            }
        }
        if (!(aVar instanceof y) || !(aVar2 instanceof y) || ((y) aVar).isSuspend() == ((y) aVar2).isSuspend()) {
            if (z10) {
                g0 returnType = aVar.getReturnType();
                g0 returnType2 = aVar2.getReturnType();
                if (!(returnType == null || returnType2 == null)) {
                    if (i0.a(returnType2) && i0.a(returnType)) {
                        i10 = 1;
                    }
                    if (i10 == 0 && !kotlin.reflect.jvm.internal.impl.types.f.f43027a.r(l10, returnType2.N0(), returnType.N0())) {
                        i b11 = i.b("Return type mismatch");
                        if (b11 == null) {
                            a(38);
                        }
                        return b11;
                    }
                }
            }
            i e10 = i.e();
            if (e10 == null) {
                a(39);
            }
            return e10;
        }
        i b12 = i.b("Incompatible suspendability");
        if (b12 == null) {
            a(37);
        }
        return b12;
    }

    public void v(@NotNull nm.f fVar, @NotNull Collection<? extends pl.b> collection, @NotNull Collection<? extends pl.b> collection2, @NotNull pl.e eVar, @NotNull j jVar) {
        if (fVar == null) {
            a(52);
        }
        if (collection == null) {
            a(53);
        }
        if (collection2 == null) {
            a(54);
        }
        if (eVar == null) {
            a(55);
        }
        if (jVar == null) {
            a(56);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        for (pl.b o10 : collection2) {
            linkedHashSet.removeAll(o(o10, collection, eVar, jVar));
        }
        k(eVar, linkedHashSet, jVar);
    }
}
