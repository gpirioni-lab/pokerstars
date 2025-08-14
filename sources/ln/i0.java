package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class i0 {

    static final class a extends t implements Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f43785l = new a();

        a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext.Element element) {
            if (element instanceof h0) {
                return coroutineContext.plus(((h0) element).X());
            }
            return coroutineContext.plus(element);
        }
    }

    static final class b extends t implements Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m0<CoroutineContext> f43786l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f43787m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m0<CoroutineContext> m0Var, boolean z10) {
            super(2);
            this.f43786l = m0Var;
            this.f43787m = z10;
        }

        @NotNull
        /* renamed from: a */
        public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext.Element element) {
            if (!(element instanceof h0)) {
                return coroutineContext.plus(element);
            }
            CoroutineContext.Element element2 = ((CoroutineContext) this.f43786l.f39149a).get(element.getKey());
            if (element2 == null) {
                h0 h0Var = (h0) element;
                if (this.f43787m) {
                    h0Var = h0Var.X();
                }
                return coroutineContext.plus(h0Var);
            }
            m0<CoroutineContext> m0Var = this.f43786l;
            m0Var.f39149a = ((CoroutineContext) m0Var.f39149a).minusKey(element.getKey());
            return coroutineContext.plus(((h0) element).u(element2));
        }
    }

    static final class c extends t implements Function2<Boolean, CoroutineContext.Element, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f43788l = new c();

        c() {
            super(2);
        }

        @NotNull
        public final Boolean a(boolean z10, @NotNull CoroutineContext.Element element) {
            return Boolean.valueOf(z10 || (element instanceof h0));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2);
        }
    }

    private static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z10) {
        boolean c10 = c(coroutineContext);
        boolean c11 = c(coroutineContext2);
        if (!c10 && !c11) {
            return coroutineContext.plus(coroutineContext2);
        }
        m0 m0Var = new m0();
        m0Var.f39149a = coroutineContext2;
        g gVar = g.f39114a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(gVar, new b(m0Var, z10));
        if (c11) {
            m0Var.f39149a = ((CoroutineContext) m0Var.f39149a).fold(gVar, a.f43785l);
        }
        return coroutineContext3.plus((CoroutineContext) m0Var.f39149a);
    }

    public static final String b(@NotNull CoroutineContext coroutineContext) {
        return null;
    }

    private static final boolean c(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, c.f43788l)).booleanValue();
    }

    @NotNull
    public static final CoroutineContext d(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
        if (!c(coroutineContext2)) {
            return coroutineContext.plus(coroutineContext2);
        }
        return a(coroutineContext, coroutineContext2, false);
    }

    @NotNull
    public static final CoroutineContext e(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext a10 = a(m0Var.W(), coroutineContext, true);
        if (a10 == c1.a() || a10.get(e.V) != null) {
            return a10;
        }
        return a10.plus(c1.a());
    }

    public static final e3<?> f(@NotNull kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof y0) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof e3) {
                return (e3) eVar;
            }
        }
        return null;
    }

    public static final e3<?> g(@NotNull d<?> dVar, @NotNull CoroutineContext coroutineContext, Object obj) {
        boolean z10;
        if (!(dVar instanceof kotlin.coroutines.jvm.internal.e)) {
            return null;
        }
        if (coroutineContext.get(f3.f43752a) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        e3<?> f10 = f((kotlin.coroutines.jvm.internal.e) dVar);
        if (f10 != null) {
            f10.W0(coroutineContext, obj);
        }
        return f10;
    }
}
