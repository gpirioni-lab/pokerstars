package kotlin.reflect.jvm.internal;

import an.f;
import an.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.u0;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.l;
import kotlin.reflect.p;
import kotlin.reflect.q;
import kotlin.reflect.r;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.m;

public final class v implements q, m {

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f43287d = {n0.j(new e0(n0.b(v.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f1 f43288a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final z.a f43289b = z.d(new b(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final w f43290c;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f43291a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.types.v1[] r0 = kotlin.reflect.jvm.internal.impl.types.v1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.OUT_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f43291a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.v.a.<clinit>():void");
        }
    }

    static final class b extends t implements Function0<List<? extends u>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f43292l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(v vVar) {
            super(0);
            this.f43292l = vVar;
        }

        public final List<u> invoke() {
            List<g0> upperBounds = this.f43292l.getDescriptor().getUpperBounds();
            ArrayList arrayList = new ArrayList(s.u(upperBounds, 10));
            for (g0 uVar : upperBounds) {
                arrayList.add(new u(uVar, (Function0) null, 2, (DefaultConstructorMarker) null));
            }
            return arrayList;
        }
    }

    public v(w wVar, @NotNull f1 f1Var) {
        Object obj;
        l<?> lVar;
        g gVar;
        this.f43288a = f1Var;
        if (wVar == null) {
            m b10 = getDescriptor().b();
            if (b10 instanceof e) {
                obj = c((e) b10);
            } else if (b10 instanceof pl.b) {
                m b11 = ((pl.b) b10).b();
                if (b11 instanceof e) {
                    lVar = c((e) b11);
                } else {
                    if (b10 instanceof g) {
                        gVar = (g) b10;
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        lVar = (l) bl.a.e(a(gVar));
                    } else {
                        throw new x("Non-class callable descriptor must be deserialized: " + b10);
                    }
                }
                obj = b10.M(new g(lVar), Unit.f39065a);
            } else {
                throw new x("Unknown type parameter container: " + b10);
            }
            wVar = (w) obj;
        }
        this.f43290c = wVar;
    }

    private final Class<?> a(g gVar) {
        gm.m mVar;
        Object obj;
        Class<?> d10;
        f H = gVar.H();
        tl.f fVar = null;
        if (H instanceof gm.m) {
            mVar = (gm.m) H;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            obj = mVar.g();
        } else {
            obj = null;
        }
        if (obj instanceof tl.f) {
            fVar = (tl.f) obj;
        }
        if (fVar != null && (d10 = fVar.d()) != null) {
            return d10;
        }
        throw new x("Container of deserialized member is not resolved: " + gVar);
    }

    private final l<?> c(e eVar) {
        d<?> dVar;
        Class<?> p10 = g0.p(eVar);
        if (p10 != null) {
            dVar = bl.a.e(p10);
        } else {
            dVar = null;
        }
        l<?> lVar = (l) dVar;
        if (lVar != null) {
            return lVar;
        }
        throw new x("Type parameter container is not resolved: " + eVar.b());
    }

    @NotNull
    /* renamed from: b */
    public f1 getDescriptor() {
        return this.f43288a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            return Intrinsics.a(this.f43290c, vVar.f43290c) && Intrinsics.a(getName(), vVar.getName());
        }
    }

    @NotNull
    public String getName() {
        return getDescriptor().getName().c();
    }

    @NotNull
    public List<p> getUpperBounds() {
        return (List) this.f43289b.b(this, f43287d[0]);
    }

    public int hashCode() {
        return (this.f43290c.hashCode() * 31) + getName().hashCode();
    }

    @NotNull
    public r k() {
        int i10 = a.f43291a[getDescriptor().k().ordinal()];
        if (i10 == 1) {
            return r.INVARIANT;
        }
        if (i10 == 2) {
            return r.IN;
        }
        if (i10 == 3) {
            return r.OUT;
        }
        throw new sk.r();
    }

    @NotNull
    public String toString() {
        return u0.f39157a.a(this);
    }
}
