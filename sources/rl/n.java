package rl;

import bn.i;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.l;
import kotlin.reflect.jvm.internal.impl.types.o0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.e;
import pl.e0;
import pl.h1;
import pl.m;
import pl.t;
import pl.u;
import pl.u0;
import pl.z0;
import pm.k;

public class n extends g {

    /* renamed from: i  reason: collision with root package name */
    private final f1 f46238i;

    /* renamed from: j  reason: collision with root package name */
    private final h f46239j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final i<Set<f>> f46240k;

    /* renamed from: l  reason: collision with root package name */
    private final g f46241l;

    private class a extends kotlin.reflect.jvm.internal.impl.resolve.scopes.i {

        /* renamed from: b  reason: collision with root package name */
        private final bn.g<f, Collection<? extends z0>> f46242b;

        /* renamed from: c  reason: collision with root package name */
        private final bn.g<f, Collection<? extends u0>> f46243c;

        /* renamed from: d  reason: collision with root package name */
        private final i<Collection<m>> f46244d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ n f46245e;

        /* renamed from: rl.n$a$a  reason: collision with other inner class name */
        class C0857a implements Function1<f, Collection<? extends z0>> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ n f46246a;

            C0857a(n nVar) {
                this.f46246a = nVar;
            }

            /* renamed from: a */
            public Collection<? extends z0> invoke(f fVar) {
                return a.this.m(fVar);
            }
        }

        class b implements Function1<f, Collection<? extends u0>> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ n f46248a;

            b(n nVar) {
                this.f46248a = nVar;
            }

            /* renamed from: a */
            public Collection<? extends u0> invoke(f fVar) {
                return a.this.n(fVar);
            }
        }

        class c implements Function0<Collection<m>> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ n f46250a;

            c(n nVar) {
                this.f46250a = nVar;
            }

            /* renamed from: a */
            public Collection<m> invoke() {
                return a.this.l();
            }
        }

        class d extends pm.i {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Set f46252a;

            d(Set set) {
                this.f46252a = set;
            }

            private static /* synthetic */ void f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            public void a(@NotNull pl.b bVar) {
                if (bVar == null) {
                    f(0);
                }
                k.K(bVar, (Function1<pl.b, Unit>) null);
                this.f46252a.add(bVar);
            }

            /* access modifiers changed from: protected */
            public void e(@NotNull pl.b bVar, @NotNull pl.b bVar2) {
                if (bVar == null) {
                    f(1);
                }
                if (bVar2 == null) {
                    f(2);
                }
            }
        }

        public a(@NotNull n nVar, bn.n nVar2) {
            if (nVar2 == null) {
                h(0);
            }
            this.f46245e = nVar;
            this.f46242b = nVar2.i(new C0857a(nVar));
            this.f46243c = nVar2.i(new b(nVar));
            this.f46244d = nVar2.c(new c(nVar));
        }

        private static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            Throwable th2;
            if (!(i10 == 3 || i10 == 7 || i10 == 9 || i10 == 12)) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            }
            str = "@NotNull method %s.%s must not return null";
            if (!(i10 == 3 || i10 == 7 || i10 == 9 || i10 == 12)) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            }
            i11 = 2;
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = TtmlNode.TAG_P;
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            if (!(i10 == 3 || i10 == 7 || i10 == 9 || i10 == 12)) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        th2 = new IllegalArgumentException(format);
                        break;
                }
            }
            th2 = new IllegalStateException(format);
            throw th2;
        }

        /* access modifiers changed from: private */
        @NotNull
        public Collection<m> l() {
            HashSet hashSet = new HashSet();
            for (f fVar : (Set) this.f46245e.f46240k.invoke()) {
                wl.d dVar = wl.d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(b(fVar, dVar));
                hashSet.addAll(c(fVar, dVar));
            }
            return hashSet;
        }

        /* access modifiers changed from: private */
        @NotNull
        public Collection<? extends z0> m(@NotNull f fVar) {
            if (fVar == null) {
                h(8);
            }
            return p(fVar, o().b(fVar, wl.d.FOR_NON_TRACKED_SCOPE));
        }

        /* access modifiers changed from: private */
        @NotNull
        public Collection<? extends u0> n(@NotNull f fVar) {
            if (fVar == null) {
                h(4);
            }
            return p(fVar, o().c(fVar, wl.d.FOR_NON_TRACKED_SCOPE));
        }

        @NotNull
        private h o() {
            h m10 = this.f46245e.i().i().iterator().next().m();
            if (m10 == null) {
                h(9);
            }
            return m10;
        }

        @NotNull
        private <D extends pl.b> Collection<? extends D> p(@NotNull f fVar, @NotNull Collection<? extends D> collection) {
            if (fVar == null) {
                h(10);
            }
            if (collection == null) {
                h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            k.f45579f.v(fVar, collection, Collections.emptySet(), this.f46245e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @NotNull
        public Set<f> a() {
            Set<f> set = (Set) this.f46245e.f46240k.invoke();
            if (set == null) {
                h(17);
            }
            return set;
        }

        @NotNull
        public Collection<? extends z0> b(@NotNull f fVar, @NotNull wl.b bVar) {
            if (fVar == null) {
                h(5);
            }
            if (bVar == null) {
                h(6);
            }
            Collection<? extends z0> invoke = this.f46242b.invoke(fVar);
            if (invoke == null) {
                h(7);
            }
            return invoke;
        }

        @NotNull
        public Collection<? extends u0> c(@NotNull f fVar, @NotNull wl.b bVar) {
            if (fVar == null) {
                h(1);
            }
            if (bVar == null) {
                h(2);
            }
            Collection<? extends u0> invoke = this.f46243c.invoke(fVar);
            if (invoke == null) {
                h(3);
            }
            return invoke;
        }

        @NotNull
        public Set<f> d() {
            Set<f> set = (Set) this.f46245e.f46240k.invoke();
            if (set == null) {
                h(19);
            }
            return set;
        }

        @NotNull
        public Set<f> f() {
            Set<f> emptySet = Collections.emptySet();
            if (emptySet == null) {
                h(18);
            }
            return emptySet;
        }

        @NotNull
        public Collection<m> g(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super f, Boolean> function1) {
            if (dVar == null) {
                h(13);
            }
            if (function1 == null) {
                h(14);
            }
            Collection<m> collection = (Collection) this.f46244d.invoke();
            if (collection == null) {
                h(15);
            }
            return collection;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private n(@NotNull bn.n nVar, @NotNull e eVar, @NotNull g0 g0Var, @NotNull f fVar, @NotNull i<Set<f>> iVar, @NotNull g gVar, @NotNull a1 a1Var) {
        super(nVar, eVar, fVar, a1Var, false);
        if (nVar == null) {
            D0(6);
        }
        if (eVar == null) {
            D0(7);
        }
        if (g0Var == null) {
            D0(8);
        }
        if (fVar == null) {
            D0(9);
        }
        if (iVar == null) {
            D0(10);
        }
        if (gVar == null) {
            D0(11);
        }
        if (a1Var == null) {
            D0(12);
        }
        this.f46241l = gVar;
        this.f46238i = new l(this, Collections.emptyList(), Collections.singleton(g0Var), nVar);
        this.f46239j = new a(this, nVar);
        this.f46240k = iVar;
    }

    private static /* synthetic */ void D0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    @NotNull
    public static n J0(@NotNull bn.n nVar, @NotNull e eVar, @NotNull f fVar, @NotNull i<Set<f>> iVar, @NotNull g gVar, @NotNull a1 a1Var) {
        if (nVar == null) {
            D0(0);
        }
        if (eVar == null) {
            D0(1);
        }
        if (fVar == null) {
            D0(2);
        }
        if (iVar == null) {
            D0(3);
        }
        if (gVar == null) {
            D0(4);
        }
        if (a1Var == null) {
            D0(5);
        }
        return new n(nVar, eVar, eVar.n(), fVar, iVar, gVar, a1Var);
    }

    public d C() {
        return null;
    }

    public boolean F0() {
        return false;
    }

    public h1<o0> S() {
        return null;
    }

    public boolean V() {
        return false;
    }

    public boolean Y() {
        return false;
    }

    public boolean c0() {
        return false;
    }

    @NotNull
    public g getAnnotations() {
        g gVar = this.f46241l;
        if (gVar == null) {
            D0(21);
        }
        return gVar;
    }

    @NotNull
    public pl.f getKind() {
        pl.f fVar = pl.f.ENUM_ENTRY;
        if (fVar == null) {
            D0(18);
        }
        return fVar;
    }

    @NotNull
    public u getVisibility() {
        u uVar = t.f45538e;
        if (uVar == null) {
            D0(20);
        }
        return uVar;
    }

    public boolean h0() {
        return false;
    }

    @NotNull
    public f1 i() {
        f1 f1Var = this.f46238i;
        if (f1Var == null) {
            D0(17);
        }
        return f1Var;
    }

    @NotNull
    public h i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            D0(13);
        }
        h hVar = this.f46239j;
        if (hVar == null) {
            D0(14);
        }
        return hVar;
    }

    public boolean isInline() {
        return false;
    }

    @NotNull
    public Collection<d> j() {
        List emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(16);
        }
        return emptyList;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public h l0() {
        h.b bVar = h.b.f42914b;
        if (bVar == null) {
            D0(15);
        }
        return bVar;
    }

    public e m0() {
        return null;
    }

    @NotNull
    public List<pl.f1> o() {
        List<pl.f1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(22);
        }
        return emptyList;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = e0.FINAL;
        if (e0Var == null) {
            D0(19);
        }
        return e0Var;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @NotNull
    public Collection<e> x() {
        List emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(23);
        }
        return emptyList;
    }

    public boolean y() {
        return false;
    }
}
