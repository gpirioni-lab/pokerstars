package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jn.f;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.k1;
import pl.m;
import pl.o;
import pl.t;
import pl.u;
import pl.x0;
import pl.y;
import pm.d;
import rl.l0;

public abstract class p extends k implements y {
    private final y A;
    private final b.a B;
    private y C;
    protected Map<a.C0841a<?>, Object> D;

    /* renamed from: e  reason: collision with root package name */
    private List<f1> f46258e;

    /* renamed from: f  reason: collision with root package name */
    private List<j1> f46259f;

    /* renamed from: g  reason: collision with root package name */
    private g0 f46260g;

    /* renamed from: h  reason: collision with root package name */
    private List<x0> f46261h;

    /* renamed from: i  reason: collision with root package name */
    private x0 f46262i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public x0 f46263j;

    /* renamed from: k  reason: collision with root package name */
    private e0 f46264k;

    /* renamed from: l  reason: collision with root package name */
    private u f46265l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f46266m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f46267n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f46268o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f46269p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f46270q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f46271r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f46272s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f46273t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f46274u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f46275v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f46276w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f46277x;

    /* renamed from: y  reason: collision with root package name */
    private Collection<? extends y> f46278y;

    /* renamed from: z  reason: collision with root package name */
    private volatile Function0<Collection<y>> f46279z;

    class a implements Function0<Collection<y>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o1 f46280a;

        a(o1 o1Var) {
            this.f46280a = o1Var;
        }

        /* renamed from: a */
        public Collection<y> invoke() {
            f fVar = new f();
            for (y c10 : p.this.e()) {
                fVar.add(c10.c(this.f46280a));
            }
            return fVar;
        }
    }

    static class b implements Function0<List<k1>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f46282a;

        b(List list) {
            this.f46282a = list;
        }

        /* renamed from: a */
        public List<k1> invoke() {
            return this.f46282a;
        }
    }

    public class c implements y.a<y> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        protected m1 f46283a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        protected m f46284b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        protected e0 f46285c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        protected u f46286d;

        /* renamed from: e  reason: collision with root package name */
        protected y f46287e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        protected b.a f46288f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        protected List<j1> f46289g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        protected List<x0> f46290h;

        /* renamed from: i  reason: collision with root package name */
        protected x0 f46291i;

        /* renamed from: j  reason: collision with root package name */
        protected x0 f46292j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        protected g0 f46293k;

        /* renamed from: l  reason: collision with root package name */
        protected nm.f f46294l;

        /* renamed from: m  reason: collision with root package name */
        protected boolean f46295m;

        /* renamed from: n  reason: collision with root package name */
        protected boolean f46296n;

        /* renamed from: o  reason: collision with root package name */
        protected boolean f46297o;

        /* renamed from: p  reason: collision with root package name */
        protected boolean f46298p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public boolean f46299q;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public List<f1> f46300r;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public g f46301s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public boolean f46302t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public Map<a.C0841a<?>, Object> f46303u;
        /* access modifiers changed from: private */

        /* renamed from: v  reason: collision with root package name */
        public Boolean f46304v;

        /* renamed from: w  reason: collision with root package name */
        protected boolean f46305w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ p f46306x;

        public c(@NotNull p pVar, @NotNull m1 m1Var, @NotNull m mVar, @NotNull e0 e0Var, @NotNull u uVar, @NotNull b.a aVar, @NotNull List<j1> list, List<x0> list2, @NotNull x0 x0Var, g0 g0Var, nm.f fVar) {
            if (m1Var == null) {
                u(0);
            }
            if (mVar == null) {
                u(1);
            }
            if (e0Var == null) {
                u(2);
            }
            if (uVar == null) {
                u(3);
            }
            if (aVar == null) {
                u(4);
            }
            if (list == null) {
                u(5);
            }
            if (list2 == null) {
                u(6);
            }
            if (g0Var == null) {
                u(7);
            }
            this.f46306x = pVar;
            this.f46287e = null;
            this.f46292j = pVar.f46263j;
            this.f46295m = true;
            this.f46296n = false;
            this.f46297o = false;
            this.f46298p = false;
            this.f46299q = pVar.A0();
            this.f46300r = null;
            this.f46301s = null;
            this.f46302t = pVar.E0();
            this.f46303u = new LinkedHashMap();
            this.f46304v = null;
            this.f46305w = false;
            this.f46283a = m1Var;
            this.f46284b = mVar;
            this.f46285c = e0Var;
            this.f46286d = uVar;
            this.f46288f = aVar;
            this.f46289g = list;
            this.f46290h = list2;
            this.f46291i = x0Var;
            this.f46293k = g0Var;
            this.f46294l = fVar;
        }

        private static /* synthetic */ void u(int i10) {
            String str;
            int i11;
            Throwable th2;
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = SessionDescription.ATTR_TYPE;
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
                default:
                    objArr[0] = "substitution";
                    break;
            }
            switch (i10) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
            }
            switch (i10) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    th2 = new IllegalStateException(format);
                    break;
                default:
                    th2 = new IllegalArgumentException(format);
                    break;
            }
            throw th2;
        }

        @NotNull
        /* renamed from: B */
        public c s(@NotNull g gVar) {
            if (gVar == null) {
                u(35);
            }
            this.f46301s = gVar;
            return this;
        }

        @NotNull
        /* renamed from: C */
        public c q(boolean z10) {
            this.f46295m = z10;
            return this;
        }

        @NotNull
        /* renamed from: D */
        public c n(x0 x0Var) {
            this.f46292j = x0Var;
            return this;
        }

        @NotNull
        /* renamed from: E */
        public c a() {
            this.f46298p = true;
            return this;
        }

        @NotNull
        /* renamed from: F */
        public c g(x0 x0Var) {
            this.f46291i = x0Var;
            return this;
        }

        public c G(boolean z10) {
            this.f46304v = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        /* renamed from: H */
        public c e() {
            this.f46302t = true;
            return this;
        }

        @NotNull
        /* renamed from: I */
        public c j() {
            this.f46299q = true;
            return this;
        }

        @NotNull
        public c J(boolean z10) {
            this.f46305w = z10;
            return this;
        }

        @NotNull
        /* renamed from: K */
        public c k(@NotNull b.a aVar) {
            if (aVar == null) {
                u(14);
            }
            this.f46288f = aVar;
            return this;
        }

        @NotNull
        /* renamed from: L */
        public c h(@NotNull e0 e0Var) {
            if (e0Var == null) {
                u(10);
            }
            this.f46285c = e0Var;
            return this;
        }

        @NotNull
        /* renamed from: M */
        public c l(@NotNull nm.f fVar) {
            if (fVar == null) {
                u(17);
            }
            this.f46294l = fVar;
            return this;
        }

        @NotNull
        /* renamed from: N */
        public c c(pl.b bVar) {
            this.f46287e = (y) bVar;
            return this;
        }

        @NotNull
        /* renamed from: O */
        public c p(@NotNull m mVar) {
            if (mVar == null) {
                u(8);
            }
            this.f46284b = mVar;
            return this;
        }

        @NotNull
        /* renamed from: P */
        public c m() {
            this.f46297o = true;
            return this;
        }

        @NotNull
        /* renamed from: Q */
        public c o(@NotNull g0 g0Var) {
            if (g0Var == null) {
                u(23);
            }
            this.f46293k = g0Var;
            return this;
        }

        @NotNull
        /* renamed from: R */
        public c t() {
            this.f46296n = true;
            return this;
        }

        @NotNull
        /* renamed from: S */
        public c i(@NotNull m1 m1Var) {
            if (m1Var == null) {
                u(37);
            }
            this.f46283a = m1Var;
            return this;
        }

        @NotNull
        /* renamed from: T */
        public c r(@NotNull List<f1> list) {
            if (list == null) {
                u(21);
            }
            this.f46300r = list;
            return this;
        }

        @NotNull
        /* renamed from: U */
        public c b(@NotNull List<j1> list) {
            if (list == null) {
                u(19);
            }
            this.f46289g = list;
            return this;
        }

        @NotNull
        /* renamed from: V */
        public c d(@NotNull u uVar) {
            if (uVar == null) {
                u(12);
            }
            this.f46286d = uVar;
            return this;
        }

        public y build() {
            return this.f46306x.K0(this);
        }

        @NotNull
        public <V> y.a<y> f(@NotNull a.C0841a<V> aVar, V v10) {
            if (aVar == null) {
                u(39);
            }
            this.f46303u.put(aVar, v10);
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected p(@NotNull m mVar, y yVar, @NotNull g gVar, @NotNull nm.f fVar, @NotNull b.a aVar, @NotNull a1 a1Var) {
        super(mVar, gVar, fVar, a1Var);
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (fVar == null) {
            f0(2);
        }
        if (aVar == null) {
            f0(3);
        }
        if (a1Var == null) {
            f0(4);
        }
        this.f46265l = t.f45542i;
        this.f46266m = false;
        this.f46267n = false;
        this.f46268o = false;
        this.f46269p = false;
        this.f46270q = false;
        this.f46271r = false;
        this.f46272s = false;
        this.f46273t = false;
        this.f46274u = false;
        this.f46275v = false;
        this.f46276w = true;
        this.f46277x = false;
        this.f46278y = null;
        this.f46279z = null;
        this.C = null;
        this.D = null;
        this.A = yVar == null ? this : yVar;
        this.B = aVar;
    }

    @NotNull
    private a1 L0(boolean z10, y yVar) {
        a1 a1Var;
        if (z10) {
            if (yVar == null) {
                yVar = a();
            }
            a1Var = yVar.getSource();
        } else {
            a1Var = a1.f45488a;
        }
        if (a1Var == null) {
            f0(27);
        }
        return a1Var;
    }

    public static List<j1> M0(y yVar, @NotNull List<j1> list, @NotNull o1 o1Var) {
        if (list == null) {
            f0(28);
        }
        if (o1Var == null) {
            f0(29);
        }
        return N0(yVar, list, o1Var, false, false, (boolean[]) null);
    }

    public static List<j1> N0(y yVar, @NotNull List<j1> list, @NotNull o1 o1Var, boolean z10, boolean z11, boolean[] zArr) {
        g0 g0Var;
        b bVar;
        j1 j1Var;
        a1 a1Var;
        o1 o1Var2 = o1Var;
        if (list == null) {
            f0(30);
        }
        if (o1Var2 == null) {
            f0(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (j1 next : list) {
            g0 type = next.getType();
            v1 v1Var = v1.IN_VARIANCE;
            g0 p10 = o1Var2.p(type, v1Var);
            g0 t02 = next.t0();
            if (t02 == null) {
                g0Var = null;
            } else {
                g0Var = o1Var2.p(t02, v1Var);
            }
            if (p10 == null) {
                return null;
            }
            if (!((p10 == next.getType() && t02 == g0Var) || zArr == null)) {
                zArr[0] = true;
            }
            if (next instanceof l0.b) {
                bVar = new b(((l0.b) next).L0());
            } else {
                bVar = null;
            }
            if (z10) {
                j1Var = null;
            } else {
                j1Var = next;
            }
            int index = next.getIndex();
            g annotations = next.getAnnotations();
            nm.f name = next.getName();
            boolean y02 = next.y0();
            boolean q02 = next.q0();
            boolean o02 = next.o0();
            if (z11) {
                a1Var = next.getSource();
            } else {
                a1Var = a1.f45488a;
            }
            arrayList.add(l0.I0(yVar, j1Var, index, annotations, name, p10, y02, q02, o02, g0Var, a1Var, bVar));
        }
        return arrayList;
    }

    private void R0() {
        Function0<Collection<y>> function0 = this.f46279z;
        if (function0 != null) {
            this.f46278y = function0.invoke();
            this.f46279z = null;
        }
    }

    private void Y0(boolean z10) {
        this.f46274u = z10;
    }

    private void Z0(boolean z10) {
        this.f46273t = z10;
    }

    private void b1(y yVar) {
        this.C = yVar;
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public boolean A0() {
        return this.f46273t;
    }

    public boolean B() {
        return this.f46270q;
    }

    public void B0(@NotNull Collection<? extends pl.b> collection) {
        if (collection == null) {
            f0(17);
        }
        this.f46278y = collection;
        Iterator<? extends pl.b> it = collection.iterator();
        while (it.hasNext()) {
            if (((y) it.next()).E0()) {
                this.f46274u = true;
                return;
            }
        }
    }

    public boolean E0() {
        return this.f46274u;
    }

    public x0 I() {
        return this.f46263j;
    }

    @NotNull
    /* renamed from: I0 */
    public y w(m mVar, e0 e0Var, u uVar, b.a aVar, boolean z10) {
        y build = s().p(mVar).h(e0Var).d(uVar).k(aVar).q(z10).build();
        if (build == null) {
            f0(26);
        }
        return build;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract p J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, nm.f fVar, @NotNull g gVar, @NotNull a1 a1Var);

    /* access modifiers changed from: protected */
    public y K0(@NotNull c cVar) {
        g gVar;
        List<f1> list;
        f0 f0Var;
        x0 x0Var;
        g0 p10;
        boolean z10;
        boolean z11;
        y yVar;
        boolean z12;
        boolean z13;
        boolean z14;
        c cVar2 = cVar;
        if (cVar2 == null) {
            f0(25);
        }
        boolean[] zArr = new boolean[1];
        if (cVar.f46301s != null) {
            gVar = i.a(getAnnotations(), cVar.f46301s);
        } else {
            gVar = getAnnotations();
        }
        m mVar = cVar2.f46284b;
        y yVar2 = cVar2.f46287e;
        p J0 = J0(mVar, yVar2, cVar2.f46288f, cVar2.f46294l, gVar, L0(cVar2.f46297o, yVar2));
        if (cVar.f46300r == null) {
            list = getTypeParameters();
        } else {
            list = cVar.f46300r;
        }
        zArr[0] = zArr[0] | (!list.isEmpty());
        ArrayList arrayList = new ArrayList(list.size());
        o1 c10 = kotlin.reflect.jvm.internal.impl.types.t.c(list, cVar2.f46283a, J0, arrayList, zArr);
        if (c10 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar2.f46290h.isEmpty()) {
            int i10 = 0;
            for (x0 next : cVar2.f46290h) {
                g0 p11 = c10.p(next.getType(), v1.IN_VARIANCE);
                if (p11 == null) {
                    return null;
                }
                int i11 = i10 + 1;
                arrayList2.add(d.b(J0, p11, ((wm.f) next.getValue()).a(), next.getAnnotations(), i10));
                boolean z15 = zArr[0];
                if (p11 != next.getType()) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zArr[0] = z15 | z14;
                i10 = i11;
            }
        }
        x0 x0Var2 = cVar2.f46291i;
        if (x0Var2 != null) {
            g0 p12 = c10.p(x0Var2.getType(), v1.IN_VARIANCE);
            if (p12 == null) {
                return null;
            }
            f0 f0Var2 = new f0(J0, new wm.d(J0, p12, cVar2.f46291i.getValue()), cVar2.f46291i.getAnnotations());
            boolean z16 = zArr[0];
            if (p12 != cVar2.f46291i.getType()) {
                z13 = true;
            } else {
                z13 = false;
            }
            zArr[0] = z13 | z16;
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        x0 x0Var3 = cVar2.f46292j;
        if (x0Var3 != null) {
            x0 c11 = x0Var3.c(c10);
            if (c11 == null) {
                return null;
            }
            boolean z17 = zArr[0];
            if (c11 != cVar2.f46292j) {
                z12 = true;
            } else {
                z12 = false;
            }
            zArr[0] = z17 | z12;
            x0Var = c11;
        } else {
            x0Var = null;
        }
        List<j1> N0 = N0(J0, cVar2.f46289g, c10, cVar2.f46298p, cVar2.f46297o, zArr);
        if (N0 == null || (p10 = c10.p(cVar2.f46293k, v1.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z18 = zArr[0];
        if (p10 != cVar2.f46293k) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z19 = z18 | z10;
        zArr[0] = z19;
        if (!z19 && cVar2.f46305w) {
            return this;
        }
        o1 o1Var = c10;
        J0.P0(f0Var, x0Var, arrayList2, arrayList, N0, p10, cVar2.f46285c, cVar2.f46286d);
        J0.d1(this.f46266m);
        J0.a1(this.f46267n);
        J0.V0(this.f46268o);
        J0.c1(this.f46269p);
        J0.g1(this.f46270q);
        J0.f1(this.f46275v);
        J0.U0(this.f46271r);
        J0.T0(this.f46272s);
        J0.W0(this.f46276w);
        J0.Z0(cVar.f46299q);
        J0.Y0(cVar.f46302t);
        if (cVar.f46304v != null) {
            z11 = cVar.f46304v.booleanValue();
        } else {
            z11 = this.f46277x;
        }
        J0.X0(z11);
        if (!cVar.f46303u.isEmpty() || this.D != null) {
            Map<a.C0841a<?>, Object> A2 = cVar.f46303u;
            Map<a.C0841a<?>, Object> map = this.D;
            if (map != null) {
                for (Map.Entry next2 : map.entrySet()) {
                    if (!A2.containsKey(next2.getKey())) {
                        A2.put(next2.getKey(), next2.getValue());
                    }
                }
            }
            if (A2.size() == 1) {
                J0.D = Collections.singletonMap(A2.keySet().iterator().next(), A2.values().iterator().next());
            } else {
                J0.D = A2;
            }
        }
        if (cVar2.f46296n || r0() != null) {
            if (r0() != null) {
                yVar = r0();
            } else {
                yVar = this;
            }
            J0.b1(yVar.c(o1Var));
        }
        if (cVar2.f46295m && !a().e().isEmpty()) {
            if (cVar2.f46283a.f()) {
                Function0<Collection<y>> function0 = this.f46279z;
                if (function0 != null) {
                    J0.f46279z = function0;
                } else {
                    J0.B0(e());
                }
            } else {
                J0.f46279z = new a(o1Var);
            }
        }
        return J0;
    }

    public x0 L() {
        return this.f46262i;
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.a(this, d10);
    }

    public boolean O0() {
        return this.f46276w;
    }

    @NotNull
    public p P0(x0 x0Var, x0 x0Var2, @NotNull List<x0> list, @NotNull List<? extends f1> list2, @NotNull List<j1> list3, g0 g0Var, e0 e0Var, @NotNull u uVar) {
        if (list == null) {
            f0(5);
        }
        if (list2 == null) {
            f0(6);
        }
        if (list3 == null) {
            f0(7);
        }
        if (uVar == null) {
            f0(8);
        }
        this.f46258e = z.T0(list2);
        this.f46259f = z.T0(list3);
        this.f46260g = g0Var;
        this.f46264k = e0Var;
        this.f46265l = uVar;
        this.f46262i = x0Var;
        this.f46263j = x0Var2;
        this.f46261h = list;
        int i10 = 0;
        int i11 = 0;
        while (i11 < list2.size()) {
            f1 f1Var = (f1) list2.get(i11);
            if (f1Var.getIndex() == i11) {
                i11++;
            } else {
                throw new IllegalStateException(f1Var + " index is " + f1Var.getIndex() + " but position is " + i11);
            }
        }
        while (i10 < list3.size()) {
            j1 j1Var = list3.get(i10);
            if (j1Var.getIndex() == i10 + 0) {
                i10++;
            } else {
                throw new IllegalStateException(j1Var + "index is " + j1Var.getIndex() + " but position is " + i10);
            }
        }
        return this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public c Q0(@NotNull o1 o1Var) {
        if (o1Var == null) {
            f0(24);
        }
        return new c(this, o1Var.j(), b(), q(), getVisibility(), getKind(), h(), v0(), L(), getReturnType(), (nm.f) null);
    }

    public <V> void S0(a.C0841a<V> aVar, Object obj) {
        if (this.D == null) {
            this.D = new LinkedHashMap();
        }
        this.D.put(aVar, obj);
    }

    public void T0(boolean z10) {
        this.f46272s = z10;
    }

    public void U0(boolean z10) {
        this.f46271r = z10;
    }

    public boolean V() {
        return this.f46272s;
    }

    public void V0(boolean z10) {
        this.f46268o = z10;
    }

    public void W0(boolean z10) {
        this.f46276w = z10;
    }

    public void X0(boolean z10) {
        this.f46277x = z10;
    }

    public void a1(boolean z10) {
        this.f46267n = z10;
    }

    public void c1(boolean z10) {
        this.f46269p = z10;
    }

    public void d1(boolean z10) {
        this.f46266m = z10;
    }

    @NotNull
    public Collection<? extends y> e() {
        R0();
        Collection<? extends y> collection = this.f46278y;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection == null) {
            f0(14);
        }
        return collection;
    }

    public boolean e0() {
        return this.f46277x;
    }

    public void e1(@NotNull g0 g0Var) {
        if (g0Var == null) {
            f0(11);
        }
        this.f46260g = g0Var;
    }

    public void f1(boolean z10) {
        this.f46275v = z10;
    }

    public void g1(boolean z10) {
        this.f46270q = z10;
    }

    @NotNull
    public b.a getKind() {
        b.a aVar = this.B;
        if (aVar == null) {
            f0(21);
        }
        return aVar;
    }

    public g0 getReturnType() {
        return this.f46260g;
    }

    @NotNull
    public List<f1> getTypeParameters() {
        List<f1> list = this.f46258e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @NotNull
    public u getVisibility() {
        u uVar = this.f46265l;
        if (uVar == null) {
            f0(16);
        }
        return uVar;
    }

    @NotNull
    public List<j1> h() {
        List<j1> list = this.f46259f;
        if (list == null) {
            f0(19);
        }
        return list;
    }

    public void h1(@NotNull u uVar) {
        if (uVar == null) {
            f0(10);
        }
        this.f46265l = uVar;
    }

    public boolean isExternal() {
        return this.f46268o;
    }

    public boolean isInfix() {
        if (this.f46267n) {
            return true;
        }
        for (y isInfix : a().e()) {
            if (isInfix.isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f46269p;
    }

    public boolean isOperator() {
        if (this.f46266m) {
            return true;
        }
        for (y isOperator : a().e()) {
            if (isOperator.isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f46275v;
    }

    public <V> V j0(a.C0841a<V> aVar) {
        Map map = this.D;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }

    public boolean k0() {
        return this.f46271r;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = this.f46264k;
        if (e0Var == null) {
            f0(15);
        }
        return e0Var;
    }

    public y r0() {
        return this.C;
    }

    @NotNull
    public y.a<? extends y> s() {
        c Q0 = Q0(o1.f43110b);
        if (Q0 == null) {
            f0(23);
        }
        return Q0;
    }

    @NotNull
    public List<x0> v0() {
        List<x0> list = this.f46261h;
        if (list == null) {
            f0(13);
        }
        return list;
    }

    public y c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            f0(22);
        }
        if (o1Var.k()) {
            return this;
        }
        return Q0(o1Var).c(a()).m().J(true).build();
    }

    @NotNull
    public y a() {
        y yVar = this.A;
        y a10 = yVar == this ? this : yVar.a();
        if (a10 == null) {
            f0(20);
        }
        return a10;
    }
}
