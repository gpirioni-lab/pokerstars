package kotlin.reflect.jvm.internal.impl.types;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import dn.h;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.m;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class f0 implements f1, h {

    /* renamed from: a  reason: collision with root package name */
    private g0 f43039a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashSet<g0> f43040b;

    /* renamed from: c  reason: collision with root package name */
    private final int f43041c;

    static final class a extends t implements Function1<g, o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f0 f43042l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f0 f0Var) {
            super(1);
            this.f43042l = f0Var;
        }

        /* renamed from: a */
        public final o0 invoke(@NotNull g gVar) {
            return this.f43042l.m(gVar).c();
        }
    }

    public static final class b<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1 f43043a;

        public b(Function1 function1) {
            this.f43043a = function1;
        }

        public final int compare(T t10, T t11) {
            return b.a(this.f43043a.invoke((g0) t10).toString(), this.f43043a.invoke((g0) t11).toString());
        }
    }

    static final class c extends t implements Function1<g0, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f43044l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final String invoke(@NotNull g0 g0Var) {
            return g0Var.toString();
        }
    }

    static final class d extends t implements Function1<g0, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function1<g0, Object> f43045l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Function1<? super g0, ? extends Object> function1) {
            super(1);
            this.f43045l = function1;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(g0 g0Var) {
            return this.f43045l.invoke(g0Var).toString();
        }
    }

    public f0(@NotNull Collection<? extends g0> collection) {
        collection.isEmpty();
        LinkedHashSet<g0> linkedHashSet = new LinkedHashSet<>(collection);
        this.f43040b = linkedHashSet;
        this.f43041c = linkedHashSet.hashCode();
    }

    public static /* synthetic */ String f(f0 f0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = c.f43044l;
        }
        return f0Var.e(function1);
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.resolve.scopes.h b() {
        return m.f42921d.a("member scope for intersection type", this.f43040b);
    }

    @NotNull
    public final o0 c() {
        return h0.l(b1.f42936b.h(), this, r.j(), false, b(), new a(this));
    }

    public final g0 d() {
        return this.f43039a;
    }

    @NotNull
    public final String e(@NotNull Function1<? super g0, ? extends Object> function1) {
        return z.r0(z.L0(this.f43040b, new b(function1)), " & ", StyleConstants.SpecialSymbols.PLACEHOLDER_START, StyleConstants.SpecialSymbols.PLACEHOLDER_END, 0, (CharSequence) null, new d(function1), 24, (Object) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        return Intrinsics.a(this.f43040b, ((f0) obj).f43040b);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: kotlin.reflect.jvm.internal.impl.types.f0} */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v5, types: [kotlin.reflect.jvm.internal.impl.types.g0] */
    /* JADX WARNING: type inference failed for: r0v8 */
    /* JADX WARNING: type inference failed for: r0v9 */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* renamed from: g */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public kotlin.reflect.jvm.internal.impl.types.f0 m(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.checker.g r5) {
        /*
            r4 = this;
            java.util.Collection r0 = r4.i()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L_0x0014:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x002a
            java.lang.Object r2 = r0.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = (kotlin.reflect.jvm.internal.impl.types.g0) r2
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r2.M0(r5)
            r3 = 1
            r1.add(r2)
            r2 = 1
            goto L_0x0014
        L_0x002a:
            r0 = 0
            if (r2 != 0) goto L_0x002e
            goto L_0x0041
        L_0x002e:
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r4.d()
            if (r2 == 0) goto L_0x0038
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r2.M0(r5)
        L_0x0038:
            kotlin.reflect.jvm.internal.impl.types.f0 r5 = new kotlin.reflect.jvm.internal.impl.types.f0
            r5.<init>(r1)
            kotlin.reflect.jvm.internal.impl.types.f0 r0 = r5.h(r0)
        L_0x0041:
            if (r0 != 0) goto L_0x0044
            r0 = r4
        L_0x0044:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.f0.m(kotlin.reflect.jvm.internal.impl.types.checker.g):kotlin.reflect.jvm.internal.impl.types.f0");
    }

    @NotNull
    public List<f1> getParameters() {
        return r.j();
    }

    @NotNull
    public final f0 h(g0 g0Var) {
        return new f0(this.f43040b, g0Var);
    }

    public int hashCode() {
        return this.f43041c;
    }

    @NotNull
    public Collection<g0> i() {
        return this.f43040b;
    }

    @NotNull
    public ml.h l() {
        return this.f43040b.iterator().next().K0().l();
    }

    public pl.h n() {
        return null;
    }

    public boolean o() {
        return false;
    }

    @NotNull
    public String toString() {
        return f(this, (Function1) null, 1, (Object) null);
    }

    private f0(Collection<? extends g0> collection, g0 g0Var) {
        this(collection);
        this.f43039a = g0Var;
    }
}
