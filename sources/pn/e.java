package pn;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.q0;
import nn.p;
import nn.r;
import nn.t;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.u;

public abstract class e<T> implements p<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineContext f45609a;

    /* renamed from: b  reason: collision with root package name */
    public final int f45610b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final nn.a f45611c;

    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {123}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45612q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f45613r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ g<T> f45614s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ e<T> f45615t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g<? super T> gVar, e<T> eVar, d<? super a> dVar) {
            super(2, dVar);
            this.f45614s = gVar;
            this.f45615t = eVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f45614s, this.f45615t, dVar);
            aVar.f45613r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45612q;
            if (i10 == 0) {
                u.b(obj);
                g<T> gVar = this.f45614s;
                t<T> n10 = this.f45615t.n((m0) this.f45613r);
                this.f45612q = 1;
                if (h.t(gVar, n10, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {60}, m = "invokeSuspend")
    static final class b extends l implements Function2<r<? super T>, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f45616q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f45617r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ e<T> f45618s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e<T> eVar, d<? super b> dVar) {
            super(2, dVar);
            this.f45618s = eVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            b bVar = new b(this.f45618s, dVar);
            bVar.f45617r = obj;
            return bVar;
        }

        public final Object invoke(@NotNull r<? super T> rVar, d<? super Unit> dVar) {
            return ((b) create(rVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f45616q;
            if (i10 == 0) {
                u.b(obj);
                e<T> eVar = this.f45618s;
                this.f45616q = 1;
                if (eVar.g((r) this.f45617r, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public e(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        this.f45609a = coroutineContext;
        this.f45610b = i10;
        this.f45611c = aVar;
    }

    static /* synthetic */ <T> Object f(e<T> eVar, g<? super T> gVar, d<? super Unit> dVar) {
        Object f10 = n0.f(new a(gVar, eVar, (d<? super a>) null), dVar);
        return f10 == d.f() ? f10 : Unit.f39065a;
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull d<? super Unit> dVar) {
        return f(this, gVar, dVar);
    }

    @NotNull
    public on.f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        CoroutineContext plus = coroutineContext.plus(this.f45609a);
        if (aVar == nn.a.SUSPEND) {
            int i11 = this.f45610b;
            if (i11 != -3) {
                if (i10 != -3) {
                    if (i11 != -2) {
                        if (i10 != -2 && (i11 = i11 + i10) < 0) {
                            i10 = Integer.MAX_VALUE;
                        }
                    }
                }
                i10 = i11;
            }
            aVar = this.f45611c;
        }
        if (Intrinsics.a(plus, this.f45609a) && i10 == this.f45610b && aVar == this.f45611c) {
            return this;
        }
        return h(plus, i10, aVar);
    }

    /* access modifiers changed from: protected */
    public String e() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract Object g(@NotNull r<? super T> rVar, @NotNull d<? super Unit> dVar);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract e<T> h(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar);

    public on.f<T> i() {
        return null;
    }

    @NotNull
    public final Function2<r<? super T>, d<? super Unit>, Object> l() {
        return new b(this, (d<? super b>) null);
    }

    public final int m() {
        int i10 = this.f45610b;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    @NotNull
    public t<T> n(@NotNull m0 m0Var) {
        return p.e(m0Var, this.f45609a, m(), this.f45611c, o0.ATOMIC, (Function1) null, l(), 16, (Object) null);
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String e10 = e();
        if (e10 != null) {
            arrayList.add(e10);
        }
        if (this.f45609a != kotlin.coroutines.g.f39114a) {
            arrayList.add("context=" + this.f45609a);
        }
        if (this.f45610b != -3) {
            arrayList.add("capacity=" + this.f45610b);
        }
        if (this.f45611c != nn.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f45611c);
        }
        return q0.a(this) + '[' + z.r0(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ']';
    }
}
