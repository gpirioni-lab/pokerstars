package mn;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.c2;
import ln.e1;
import ln.n2;
import ln.o;
import org.jetbrains.annotations.NotNull;

public final class d extends e {
    private volatile d _immediate;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Handler f44015b;

    /* renamed from: c  reason: collision with root package name */
    private final String f44016c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f44017d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d f44018e;

    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f44019a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f44020b;

        public a(o oVar, d dVar) {
            this.f44019a = oVar;
            this.f44020b = dVar;
        }

        public final void run() {
            this.f44019a.o(this.f44020b, Unit.f39065a);
        }
    }

    static final class b extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f44021l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Runnable f44022m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d dVar, Runnable runnable) {
            super(1);
            this.f44021l = dVar;
            this.f44022m = runnable;
        }

        public final void b(Throwable th2) {
            this.f44021l.f44015b.removeCallbacks(this.f44022m);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private d(Handler handler, String str, boolean z10) {
        super((DefaultConstructorMarker) null);
        d dVar = null;
        this.f44015b = handler;
        this.f44016c = str;
        this.f44017d = z10;
        this._immediate = z10 ? this : dVar;
        d dVar2 = this._immediate;
        if (dVar2 == null) {
            dVar2 = new d(handler, str, true);
            this._immediate = dVar2;
        }
        this.f44018e = dVar2;
    }

    private final void f1(CoroutineContext coroutineContext, Runnable runnable) {
        c2.c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        c1.b().X0(coroutineContext, runnable);
    }

    /* access modifiers changed from: private */
    public static final void h1(d dVar, Runnable runnable) {
        dVar.f44015b.removeCallbacks(runnable);
    }

    public void J0(long j10, @NotNull o<? super Unit> oVar) {
        a aVar = new a(oVar, this);
        if (this.f44015b.postDelayed(aVar, m.h(j10, 4611686018427387903L))) {
            oVar.e(new b(this, aVar));
        } else {
            f1(oVar.getContext(), aVar);
        }
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        if (this.f44015b.postDelayed(runnable, m.h(j10, 4611686018427387903L))) {
            return new c(this, runnable);
        }
        f1(coroutineContext, runnable);
        return n2.f43811a;
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        if (!this.f44015b.post(runnable)) {
            f1(coroutineContext, runnable);
        }
    }

    public boolean Z0(@NotNull CoroutineContext coroutineContext) {
        return !this.f44017d || !Intrinsics.a(Looper.myLooper(), this.f44015b.getLooper());
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f44015b == this.f44015b;
    }

    @NotNull
    /* renamed from: g1 */
    public d b1() {
        return this.f44018e;
    }

    public int hashCode() {
        return System.identityHashCode(this.f44015b);
    }

    @NotNull
    public String toString() {
        String c12 = c1();
        if (c12 != null) {
            return c12;
        }
        String str = this.f44016c;
        if (str == null) {
            str = this.f44015b.toString();
        }
        if (!this.f44017d) {
            return str;
        }
        return str + ".immediate";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(@NotNull Handler handler, String str) {
        this(handler, str, false);
    }
}
