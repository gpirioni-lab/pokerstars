package ol;

import bn.i;
import bn.m;
import bn.n;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class f extends h {

    /* renamed from: k  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f44322k = {n0.j(new e0(n0.b(f.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f44323h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Function0<b> f44324i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final i f44325j;

    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final h0 f44326a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f44327b;

        public b(@NotNull h0 h0Var, boolean z10) {
            this.f44326a = h0Var;
            this.f44327b = z10;
        }

        @NotNull
        public final h0 a() {
            return this.f44326a;
        }

        public final boolean b() {
            return this.f44327b;
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44328a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                ol.f$a[] r0 = ol.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ol.f$a r1 = ol.f.a.FROM_DEPENDENCIES     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ol.f$a r1 = ol.f.a.FROM_CLASS_LOADER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ol.f$a r1 = ol.f.a.FALLBACK     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f44328a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ol.f.c.<clinit>():void");
        }
    }

    static final class d extends t implements Function0<i> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f44329l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f44330m;

        static final class a extends t implements Function0<b> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ f f44331l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(0);
                this.f44331l = fVar;
            }

            @NotNull
            /* renamed from: b */
            public final b invoke() {
                Function0 F0 = this.f44331l.f44324i;
                if (F0 != null) {
                    b bVar = (b) F0.invoke();
                    this.f44331l.f44324i = null;
                    return bVar;
                }
                throw new AssertionError("JvmBuiltins instance has not been initialized properly");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(f fVar, n nVar) {
            super(0);
            this.f44329l = fVar;
            this.f44330m = nVar;
        }

        @NotNull
        /* renamed from: b */
        public final i invoke() {
            return new i(this.f44329l.r(), this.f44330m, new a(this.f44329l));
        }
    }

    static final class e extends t implements Function0<b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h0 f44332l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f44333m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(h0 h0Var, boolean z10) {
            super(0);
            this.f44332l = h0Var;
            this.f44333m = z10;
        }

        @NotNull
        /* renamed from: b */
        public final b invoke() {
            return new b(this.f44332l, this.f44333m);
        }
    }

    public f(@NotNull n nVar, @NotNull a aVar) {
        super(nVar);
        this.f44323h = aVar;
        this.f44325j = nVar.c(new d(this, nVar));
        int i10 = c.f44328a[aVar.ordinal()];
        if (i10 == 2) {
            f(false);
        } else if (i10 == 3) {
            f(true);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H0 */
    public List<ql.b> v() {
        return z.B0(super.v(), new e(U(), r(), (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    @NotNull
    public final i I0() {
        return (i) m.a(this.f44325j, this, f44322k[0]);
    }

    public final void J0(@NotNull h0 h0Var, boolean z10) {
        K0(new e(h0Var, z10));
    }

    public final void K0(@NotNull Function0<b> function0) {
        this.f44324i = function0;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ql.c M() {
        return I0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ql.a g() {
        return I0();
    }
}
