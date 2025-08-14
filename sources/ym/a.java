package ym;

import bn.h;
import bn.n;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.l0;
import pl.p0;

public abstract class a implements p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final n f46942a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final t f46943b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h0 f46944c;

    /* renamed from: d  reason: collision with root package name */
    protected k f46945d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h<c, l0> f46946e;

    /* renamed from: ym.a$a  reason: collision with other inner class name */
    static final class C0879a extends t implements Function1<c, l0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a f46947l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0879a(a aVar) {
            super(1);
            this.f46947l = aVar;
        }

        /* renamed from: a */
        public final l0 invoke(@NotNull c cVar) {
            o d10 = this.f46947l.d(cVar);
            if (d10 == null) {
                return null;
            }
            d10.J0(this.f46947l.e());
            return d10;
        }
    }

    public a(@NotNull n nVar, @NotNull t tVar, @NotNull h0 h0Var) {
        this.f46942a = nVar;
        this.f46943b = tVar;
        this.f46944c = h0Var;
        this.f46946e = nVar.g(new C0879a(this));
    }

    public void a(@NotNull c cVar, @NotNull Collection<l0> collection) {
        jn.a.a(collection, this.f46946e.invoke(cVar));
    }

    @NotNull
    public List<l0> b(@NotNull c cVar) {
        return r.n(this.f46946e.invoke(cVar));
    }

    public boolean c(@NotNull c cVar) {
        Object obj;
        if (this.f46946e.u(cVar)) {
            obj = this.f46946e.invoke(cVar);
        } else {
            obj = d(cVar);
        }
        if (obj == null) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract o d(@NotNull c cVar);

    /* access modifiers changed from: protected */
    @NotNull
    public final k e() {
        k kVar = this.f46945d;
        if (kVar != null) {
            return kVar;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final t f() {
        return this.f46943b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final h0 g() {
        return this.f46944c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final n h() {
        return this.f46942a;
    }

    /* access modifiers changed from: protected */
    public final void i(@NotNull k kVar) {
        this.f46945d = kVar;
    }

    @NotNull
    public Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1) {
        return t0.e();
    }
}
