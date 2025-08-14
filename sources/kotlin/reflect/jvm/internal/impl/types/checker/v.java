package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.f0;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.p;
import kotlin.reflect.jvm.internal.impl.types.s0;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v0;
import org.jetbrains.annotations.NotNull;
import rm.n;

public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v f42974a = new v();

    private enum a {
        ;

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.v$a$a  reason: collision with other inner class name */
        static final class C0792a extends a {
            C0792a(String str, int i10) {
                super(str, i10, (DefaultConstructorMarker) null);
            }

            @NotNull
            public a combine(@NotNull u1 u1Var) {
                return getResultNullability(u1Var);
            }
        }

        static final class b extends a {
            b(String str, int i10) {
                super(str, i10, (DefaultConstructorMarker) null);
            }

            @NotNull
            /* renamed from: a */
            public b combine(@NotNull u1 u1Var) {
                return this;
            }
        }

        static final class c extends a {
            c(String str, int i10) {
                super(str, i10, (DefaultConstructorMarker) null);
            }

            @NotNull
            public a combine(@NotNull u1 u1Var) {
                return getResultNullability(u1Var);
            }
        }

        static final class d extends a {
            d(String str, int i10) {
                super(str, i10, (DefaultConstructorMarker) null);
            }

            @NotNull
            public a combine(@NotNull u1 u1Var) {
                a resultNullability = getResultNullability(u1Var);
                if (resultNullability == a.ACCEPT_NULL) {
                    return this;
                }
                return resultNullability;
            }
        }

        @NotNull
        public abstract a combine(@NotNull u1 u1Var);

        /* access modifiers changed from: protected */
        @NotNull
        public final a getResultNullability(@NotNull u1 u1Var) {
            if (u1Var.L0()) {
                return ACCEPT_NULL;
            }
            if ((u1Var instanceof p) && (((p) u1Var).W0() instanceof v0)) {
                return NOT_NULL;
            }
            if (u1Var instanceof v0) {
                return UNKNOWN;
            }
            if (n.f42968a.a(u1Var)) {
                return NOT_NULL;
            }
            return UNKNOWN;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Set<o0> f42975l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Set<? extends o0> set) {
            super(0);
            this.f42975l = set;
        }

        @NotNull
        public final String invoke() {
            return "This collections cannot be empty! input types: " + z.r0(this.f42975l, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        }
    }

    /* synthetic */ class c extends o implements Function2<g0, g0, Boolean> {
        c(Object obj) {
            super(2, obj);
        }

        @NotNull
        public final String getName() {
            return "isStrictSupertype";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(v.class);
        }

        @NotNull
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
            return Boolean.valueOf(((v) this.receiver).e(g0Var, g0Var2));
        }
    }

    /* synthetic */ class d extends o implements Function2<g0, g0, Boolean> {
        d(Object obj) {
            super(2, obj);
        }

        @NotNull
        public final String getName() {
            return "equalTypes";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(l.class);
        }

        @NotNull
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
            return Boolean.valueOf(((l) this.receiver).b(g0Var, g0Var2));
        }
    }

    private v() {
    }

    private final Collection<o0> b(Collection<? extends o0> collection, Function2<? super o0, ? super o0, Boolean> function2) {
        boolean z10;
        ArrayList arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            boolean z11 = true;
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    o0 o0Var2 = (o0) it2.next();
                    if (o0Var2 == o0Var || !function2.invoke(o0Var2, o0Var).booleanValue()) {
                        z10 = false;
                        continue;
                    } else {
                        z10 = true;
                        continue;
                    }
                    if (z10) {
                        break;
                    }
                }
            }
            z11 = false;
            if (z11) {
                it.remove();
            }
        }
        return arrayList;
    }

    private final o0 d(Set<? extends o0> set) {
        if (set.size() == 1) {
            return (o0) z.G0(set);
        }
        new b(set);
        Collection<o0> b10 = b(set, new c(this));
        b10.isEmpty();
        o0 b11 = n.f46363f.b(b10);
        if (b11 != null) {
            return b11;
        }
        Collection<o0> b12 = b(b10, new d(k.f42962b.a()));
        b12.isEmpty();
        if (b12.size() < 2) {
            return (o0) z.G0(b12);
        }
        return new f0(set).c();
    }

    /* access modifiers changed from: private */
    public final boolean e(g0 g0Var, g0 g0Var2) {
        l a10 = k.f42962b.a();
        if (!a10.d(g0Var, g0Var2) || a10.d(g0Var2, g0Var)) {
            return false;
        }
        return true;
    }

    @NotNull
    public final o0 c(@NotNull List<? extends o0> list) {
        list.size();
        ArrayList<u1> arrayList = new ArrayList<>();
        for (o0 o0Var : list) {
            if (o0Var.K0() instanceof f0) {
                Collection<g0> i10 = o0Var.K0().i();
                ArrayList arrayList2 = new ArrayList(s.u(i10, 10));
                for (g0 d10 : i10) {
                    o0 d11 = d0.d(d10);
                    if (o0Var.L0()) {
                        d11 = d11.R0(true);
                    }
                    arrayList2.add(d11);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(o0Var);
            }
        }
        a aVar = a.START;
        for (u1 combine : arrayList) {
            aVar = aVar.combine(combine);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o0 o0Var2 = (o0) it.next();
            if (aVar == a.NOT_NULL) {
                if (o0Var2 instanceof i) {
                    o0Var2 = s0.k((i) o0Var2);
                }
                o0Var2 = s0.i(o0Var2, false, 1, (Object) null);
            }
            linkedHashSet.add(o0Var2);
        }
        ArrayList arrayList3 = new ArrayList(s.u(list, 10));
        for (o0 J0 : list) {
            arrayList3.add(J0.J0());
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = ((b1) next).h((b1) it2.next());
            }
            return d(linkedHashSet).S0((b1) next);
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }
}
