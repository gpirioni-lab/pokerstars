package j5;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import nn.d;
import nn.f;
import nn.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0001J\u001f\u0010\u000b\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00060\bH\u0001J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0003J\u0013\u0010\u000e\u001a\u00028\u0000HAø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010HAø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u0000HAø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0001ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0012\u001a\u00028\u0000H\u0001ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00060\bJ\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR&\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR$\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u001a8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b#\u0010\"R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100%8\u0016X\u0005ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b&\u0010'\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Lj5/b;", "E", "Lnn/d;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "a", "Lkotlin/Function1;", "", "handler", "j", "Lnn/f;", "iterator", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lnn/h;", "q", "element", "t", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "n", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "b", "", "s", "Lnn/d;", "wrapped", "Lkotlin/jvm/functions/Function1;", "<set-?>", "Z", "isClosed", "()Z", "v", "isClosedForSend", "Ltn/f;", "l", "()Ltn/f;", "onReceiveCatching", "<init>", "(Lnn/d;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class b<E> implements d<E> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<E> f11757a;

    /* renamed from: b  reason: collision with root package name */
    private Function1<? super Throwable, Unit> f11758b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11759c;

    public b(@NotNull d<E> dVar) {
        this.f11757a = dVar;
    }

    public void a(CancellationException cancellationException) {
        this.f11757a.a(cancellationException);
    }

    public final void b(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f11758b = function1;
    }

    public Object c(@NotNull kotlin.coroutines.d<? super E> dVar) {
        return this.f11757a.c(dVar);
    }

    @NotNull
    public f<E> iterator() {
        return this.f11757a.iterator();
    }

    public void j(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f11757a.j(function1);
    }

    @NotNull
    public Object k(E e10) {
        return this.f11757a.k(e10);
    }

    @NotNull
    public tn.f<h<E>> l() {
        return this.f11757a.l();
    }

    @NotNull
    public Object n() {
        return this.f11757a.n();
    }

    public Object q(@NotNull kotlin.coroutines.d<? super h<? extends E>> dVar) {
        Object q10 = this.f11757a.q(dVar);
        Object unused = d.f();
        return q10;
    }

    public boolean s(Throwable th2) {
        Function1<? super Throwable, Unit> function1;
        this.f11759c = true;
        boolean s10 = this.f11757a.s(th2);
        if (s10 && (function1 = this.f11758b) != null) {
            function1.invoke(th2);
        }
        this.f11758b = null;
        return s10;
    }

    public Object t(E e10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return this.f11757a.t(e10, dVar);
    }

    public boolean v() {
        return this.f11757a.v();
    }
}
