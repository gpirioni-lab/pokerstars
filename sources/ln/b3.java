package ln;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.d0;

final class b3<U, T extends U> extends d0<T> implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public final long f43724e;

    public b3(long j10, @NotNull d<? super U> dVar) {
        super(dVar.getContext(), dVar);
        this.f43724e = j10;
    }

    public void run() {
        H(c3.a(this.f43724e, w0.b(getContext()), this));
    }

    @NotNull
    public String v0() {
        return super.v0() + "(timeMillis=" + this.f43724e + ')';
    }
}
