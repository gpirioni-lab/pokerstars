package kotlin.coroutines;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class c implements CoroutineContext, Serializable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoroutineContext f39106a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CoroutineContext.Element f39107b;

    private static final class a implements Serializable {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final C0680a f39108b = new C0680a((DefaultConstructorMarker) null);
        private static final long serialVersionUID = 0;
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final CoroutineContext[] f39109a;

        /* renamed from: kotlin.coroutines.c$a$a  reason: collision with other inner class name */
        public static final class C0680a {
            private C0680a() {
            }

            public /* synthetic */ C0680a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a(@NotNull CoroutineContext[] coroutineContextArr) {
            this.f39109a = coroutineContextArr;
        }

        private final Object readResolve() {
            CoroutineContext[] coroutineContextArr = this.f39109a;
            CoroutineContext coroutineContext = g.f39114a;
            for (CoroutineContext plus : coroutineContextArr) {
                coroutineContext = coroutineContext.plus(plus);
            }
            return coroutineContext;
        }
    }

    static final class b extends t implements Function2<String, CoroutineContext.Element, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f39110l = new b();

        b() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final String invoke(@NotNull String str, @NotNull CoroutineContext.Element element) {
            if (str.length() == 0) {
                return element.toString();
            }
            return str + ", " + element;
        }
    }

    /* renamed from: kotlin.coroutines.c$c  reason: collision with other inner class name */
    static final class C0681c extends t implements Function2<Unit, CoroutineContext.Element, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ CoroutineContext[] f39111l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ k0 f39112m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0681c(CoroutineContext[] coroutineContextArr, k0 k0Var) {
            super(2);
            this.f39111l = coroutineContextArr;
            this.f39112m = k0Var;
        }

        public final void a(@NotNull Unit unit, @NotNull CoroutineContext.Element element) {
            CoroutineContext[] coroutineContextArr = this.f39111l;
            k0 k0Var = this.f39112m;
            int i10 = k0Var.f39146a;
            k0Var.f39146a = i10 + 1;
            coroutineContextArr[i10] = element;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Unit) obj, (CoroutineContext.Element) obj2);
            return Unit.f39065a;
        }
    }

    public c(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext.Element element) {
        this.f39106a = coroutineContext;
        this.f39107b = element;
    }

    private final boolean c(CoroutineContext.Element element) {
        return Intrinsics.a(get(element.getKey()), element);
    }

    private final boolean d(c cVar) {
        while (c(cVar.f39107b)) {
            CoroutineContext coroutineContext = cVar.f39106a;
            if (!(coroutineContext instanceof c)) {
                return c((CoroutineContext.Element) coroutineContext);
            }
            cVar = (c) coroutineContext;
        }
        return false;
    }

    private final int e() {
        int i10 = 2;
        c cVar = this;
        while (true) {
            CoroutineContext coroutineContext = cVar.f39106a;
            cVar = coroutineContext instanceof c ? (c) coroutineContext : null;
            if (cVar == null) {
                return i10;
            }
            i10++;
        }
    }

    private final Object writeReplace() {
        boolean z10;
        int e10 = e();
        CoroutineContext[] coroutineContextArr = new CoroutineContext[e10];
        k0 k0Var = new k0();
        fold(Unit.f39065a, new C0681c(coroutineContextArr, k0Var));
        if (k0Var.f39146a == e10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return new a(coroutineContextArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.e() != e() || !cVar.d(this)) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return function2.invoke(this.f39106a.fold(r10, function2), this.f39107b);
    }

    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        c cVar = this;
        while (true) {
            E e10 = cVar.f39107b.get(bVar);
            if (e10 != null) {
                return e10;
            }
            CoroutineContext coroutineContext = cVar.f39106a;
            if (!(coroutineContext instanceof c)) {
                return coroutineContext.get(bVar);
            }
            cVar = (c) coroutineContext;
        }
    }

    public int hashCode() {
        return this.f39106a.hashCode() + this.f39107b.hashCode();
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        if (this.f39107b.get(bVar) != null) {
            return this.f39106a;
        }
        CoroutineContext minusKey = this.f39106a.minusKey(bVar);
        if (minusKey == this.f39106a) {
            return this;
        }
        if (minusKey == g.f39114a) {
            return this.f39107b;
        }
        return new c(minusKey, this.f39107b);
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return CoroutineContext.a.a(this, coroutineContext);
    }

    @NotNull
    public String toString() {
        return '[' + ((String) fold("", b.f39110l)) + ']';
    }
}
