package kotlin.jvm.internal;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class v0 implements p {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f39159e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f39160a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<KTypeProjection> f39161b;

    /* renamed from: c  reason: collision with root package name */
    private final p f39162c;

    /* renamed from: d  reason: collision with root package name */
    private final int f39163d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39164a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.r[] r0 = kotlin.reflect.r.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.r r1 = kotlin.reflect.r.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.r r1 = kotlin.reflect.r.IN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.r r1 = kotlin.reflect.r.OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f39164a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.v0.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function1<KTypeProjection, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v0 f39165l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(v0 v0Var) {
            super(1);
            this.f39165l = v0Var;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull KTypeProjection kTypeProjection) {
            return this.f39165l.k(kTypeProjection);
        }
    }

    public v0(@NotNull e eVar, @NotNull List<KTypeProjection> list, p pVar, int i10) {
        this.f39160a = eVar;
        this.f39161b = list;
        this.f39162c = pVar;
        this.f39163d = i10;
    }

    /* access modifiers changed from: private */
    public final String k(KTypeProjection kTypeProjection) {
        v0 v0Var;
        String str;
        if (kTypeProjection.d() == null) {
            return StyleConstants.SpecialSymbols.WILD_CARD;
        }
        p c10 = kTypeProjection.c();
        if (c10 instanceof v0) {
            v0Var = (v0) c10;
        } else {
            v0Var = null;
        }
        if (v0Var == null || (str = v0Var.m(true)) == null) {
            str = String.valueOf(kTypeProjection.c());
        }
        int i10 = b.f39164a[kTypeProjection.d().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return "in " + str;
        } else if (i10 == 3) {
            return "out " + str;
        } else {
            throw new r();
        }
    }

    private final String m(boolean z10) {
        d dVar;
        String str;
        String str2;
        e c10 = c();
        Class cls = null;
        if (c10 instanceof d) {
            dVar = (d) c10;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            cls = bl.a.b(dVar);
        }
        if (cls == null) {
            str = c().toString();
        } else if ((this.f39163d & 4) != 0) {
            str = "kotlin.Nothing";
        } else if (cls.isArray()) {
            str = p(cls);
        } else if (!z10 || !cls.isPrimitive()) {
            str = cls.getName();
        } else {
            str = bl.a.c((d) c()).getName();
        }
        String str3 = "";
        if (e().isEmpty()) {
            str2 = str3;
        } else {
            str2 = z.r0(e(), ", ", "<", ">", 0, (CharSequence) null, new c(this), 24, (Object) null);
        }
        if (a()) {
            str3 = "?";
        }
        String str4 = str + str2 + str3;
        p pVar = this.f39162c;
        if (!(pVar instanceof v0)) {
            return str4;
        }
        String m10 = ((v0) pVar).m(true);
        if (Intrinsics.a(m10, str4)) {
            return str4;
        }
        if (Intrinsics.a(m10, str4 + '?')) {
            return str4 + '!';
        }
        return '(' + str4 + ".." + m10 + ')';
    }

    private final String p(Class<?> cls) {
        if (Intrinsics.a(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.a(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.a(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.a(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.a(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.a(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.a(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        if (Intrinsics.a(cls, double[].class)) {
            return "kotlin.DoubleArray";
        }
        return "kotlin.Array";
    }

    public boolean a() {
        return (this.f39163d & 1) != 0;
    }

    @NotNull
    public e c() {
        return this.f39160a;
    }

    @NotNull
    public List<KTypeProjection> e() {
        return this.f39161b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (!Intrinsics.a(c(), v0Var.c()) || !Intrinsics.a(e(), v0Var.e()) || !Intrinsics.a(this.f39162c, v0Var.f39162c) || this.f39163d != v0Var.f39163d) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((c().hashCode() * 31) + e().hashCode()) * 31) + this.f39163d;
    }

    public final int q() {
        return this.f39163d;
    }

    @NotNull
    public String toString() {
        return m(false) + " (Kotlin reflection is not available)";
    }

    public v0(@NotNull e eVar, @NotNull List<KTypeProjection> list, boolean z10) {
        this(eVar, list, (p) null, z10 ? 1 : 0);
    }
}
