package kotlin.reflect;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class KTypeProjection {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f39176c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final KTypeProjection f39177d = new KTypeProjection((r) null, (p) null);

    /* renamed from: a  reason: collision with root package name */
    private final r f39178a;

    /* renamed from: b  reason: collision with root package name */
    private final p f39179b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KTypeProjection a(@NotNull p pVar) {
            return new KTypeProjection(r.IN, pVar);
        }

        @NotNull
        public final KTypeProjection b(@NotNull p pVar) {
            return new KTypeProjection(r.OUT, pVar);
        }

        @NotNull
        public final KTypeProjection c() {
            return KTypeProjection.f39177d;
        }

        @NotNull
        public final KTypeProjection d(@NotNull p pVar) {
            return new KTypeProjection(r.INVARIANT, pVar);
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39180a;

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
                f39180a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.KTypeProjection.b.<clinit>():void");
        }
    }

    public KTypeProjection(r rVar, p pVar) {
        boolean z10;
        boolean z11;
        String str;
        this.f39178a = rVar;
        this.f39179b = pVar;
        boolean z12 = true;
        if (rVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (pVar == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z10 != z11 ? false : z12)) {
            if (rVar == null) {
                str = "Star projection must have no type specified.";
            } else {
                str = "The projection variance " + rVar + " requires type to be specified.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    public final r a() {
        return this.f39178a;
    }

    public final p b() {
        return this.f39179b;
    }

    public final p c() {
        return this.f39179b;
    }

    public final r d() {
        return this.f39178a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        return this.f39178a == kTypeProjection.f39178a && Intrinsics.a(this.f39179b, kTypeProjection.f39179b);
    }

    public int hashCode() {
        r rVar = this.f39178a;
        int i10 = 0;
        int hashCode = (rVar == null ? 0 : rVar.hashCode()) * 31;
        p pVar = this.f39179b;
        if (pVar != null) {
            i10 = pVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        int i10;
        r rVar = this.f39178a;
        if (rVar == null) {
            i10 = -1;
        } else {
            i10 = b.f39180a[rVar.ordinal()];
        }
        if (i10 == -1) {
            return StyleConstants.SpecialSymbols.WILD_CARD;
        }
        if (i10 == 1) {
            return String.valueOf(this.f39179b);
        }
        if (i10 == 2) {
            return "in " + this.f39179b;
        } else if (i10 == 3) {
            return "out " + this.f39179b;
        } else {
            throw new r();
        }
    }
}
