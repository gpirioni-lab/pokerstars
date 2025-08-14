package kotlin.reflect.jvm.internal.impl.builtins.functions;

import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.k;
import nl.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.d1;
import pl.e;
import pl.e0;
import pl.f1;
import pl.h0;
import pl.h1;
import pl.l0;
import pl.t;
import pl.u;
import pl.x;
import rl.k0;
import sk.r;

public final class FunctionClassDescriptor extends rl.a {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f42626m = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final nm.b f42627n = new nm.b(k.f43920v, f.m("Function"));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final nm.b f42628o = new nm.b(k.f43917s, f.m("KFunction"));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final n f42629f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final l0 f42630g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final nl.b f42631h;

    /* renamed from: i  reason: collision with root package name */
    private final int f42632i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f42633j = new b();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final c f42634k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final List<f1> f42635l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final class b extends kotlin.reflect.jvm.internal.impl.types.b {

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f42637a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    nl.b[] r0 = nl.b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    nl.b r1 = nl.b.Function     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    nl.b r1 = nl.b.KFunction     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    nl.b r1 = nl.b.SuspendFunction     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    nl.b r1 = nl.b.KSuspendFunction     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f42637a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor.b.a.<clinit>():void");
            }
        }

        public b() {
            super(FunctionClassDescriptor.this.f42629f);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Collection<g0> g() {
            List<nm.b> list;
            int i10 = a.f42637a[FunctionClassDescriptor.this.R0().ordinal()];
            if (i10 == 1) {
                list = q.e(FunctionClassDescriptor.f42627n);
            } else if (i10 == 2) {
                list = r.m(FunctionClassDescriptor.f42628o, new nm.b(k.f43920v, nl.b.Function.numberedClassName(FunctionClassDescriptor.this.N0())));
            } else if (i10 == 3) {
                list = q.e(FunctionClassDescriptor.f42627n);
            } else if (i10 == 4) {
                list = r.m(FunctionClassDescriptor.f42628o, new nm.b(k.f43912n, nl.b.SuspendFunction.numberedClassName(FunctionClassDescriptor.this.N0())));
            } else {
                throw new r();
            }
            h0 b10 = FunctionClassDescriptor.this.f42630g.b();
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            for (nm.b bVar : list) {
                e a10 = x.a(b10, bVar);
                if (a10 != null) {
                    List<f1> N0 = z.N0(getParameters(), a10.i().getParameters().size());
                    ArrayList arrayList2 = new ArrayList(s.u(N0, 10));
                    for (f1 n10 : N0) {
                        arrayList2.add(new l1(n10.n()));
                    }
                    arrayList.add(kotlin.reflect.jvm.internal.impl.types.h0.g(b1.f42936b.h(), a10, arrayList2));
                } else {
                    throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
                }
            }
            return z.T0(arrayList);
        }

        @NotNull
        public List<f1> getParameters() {
            return FunctionClassDescriptor.this.f42635l;
        }

        public boolean o() {
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public d1 p() {
            return d1.a.f45494a;
        }

        @NotNull
        public String toString() {
            return v().toString();
        }

        @NotNull
        /* renamed from: w */
        public FunctionClassDescriptor v() {
            return FunctionClassDescriptor.this;
        }
    }

    public FunctionClassDescriptor(@NotNull n nVar, @NotNull l0 l0Var, @NotNull nl.b bVar, int i10) {
        super(nVar, bVar.numberedClassName(i10));
        this.f42629f = nVar;
        this.f42630g = l0Var;
        this.f42631h = bVar;
        this.f42632i = i10;
        this.f42634k = new c(nVar, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i10);
        ArrayList arrayList2 = new ArrayList(s.u(intRange, 10));
        Iterator it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((kotlin.collections.h0) it).nextInt();
            v1 v1Var = v1.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(nextInt);
            _init_$typeParameter(arrayList, this, v1Var, sb2.toString());
            arrayList2.add(Unit.f39065a);
        }
        _init_$typeParameter(arrayList, this, v1.OUT_VARIANCE, "R");
        this.f42635l = z.T0(arrayList);
    }

    private static final void _init_$typeParameter(ArrayList<f1> arrayList, FunctionClassDescriptor functionClassDescriptor, v1 v1Var, String str) {
        arrayList.add(k0.P0(functionClassDescriptor, g.W.b(), false, v1Var, f.m(str), arrayList.size(), functionClassDescriptor.f42629f));
    }

    public /* bridge */ /* synthetic */ d C() {
        return (d) V0();
    }

    public boolean F0() {
        return false;
    }

    public final int N0() {
        return this.f42632i;
    }

    public Void O0() {
        return null;
    }

    @NotNull
    /* renamed from: P0 */
    public List<d> j() {
        return r.j();
    }

    @NotNull
    /* renamed from: Q0 */
    public l0 b() {
        return this.f42630g;
    }

    @NotNull
    public final nl.b R0() {
        return this.f42631h;
    }

    public h1<o0> S() {
        return null;
    }

    @NotNull
    /* renamed from: S0 */
    public List<e> x() {
        return r.j();
    }

    @NotNull
    /* renamed from: T0 */
    public h.b l0() {
        return h.b.f42914b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U0 */
    public c i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return this.f42634k;
    }

    public boolean V() {
        return false;
    }

    public Void V0() {
        return null;
    }

    public boolean Y() {
        return false;
    }

    public boolean c0() {
        return false;
    }

    @NotNull
    public g getAnnotations() {
        return g.W.b();
    }

    @NotNull
    public pl.f getKind() {
        return pl.f.INTERFACE;
    }

    @NotNull
    public a1 getSource() {
        return a1.f45488a;
    }

    @NotNull
    public u getVisibility() {
        return t.f45538e;
    }

    public boolean h0() {
        return false;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.f1 i() {
        return this.f42633j;
    }

    public boolean isExternal() {
        return false;
    }

    public boolean isInline() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    public /* bridge */ /* synthetic */ e m0() {
        return (e) O0();
    }

    @NotNull
    public List<f1> o() {
        return this.f42635l;
    }

    @NotNull
    public e0 q() {
        return e0.ABSTRACT;
    }

    @NotNull
    public String toString() {
        return getName().c();
    }

    public boolean y() {
        return false;
    }
}
