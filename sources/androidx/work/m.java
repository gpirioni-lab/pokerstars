package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import ln.o;
import sk.t;
import sk.u;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "R", "run"}, k = 3, mv = {1, 7, 1}, xi = 176)
public final class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ o<Object> f7723a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ ListenableFuture<Object> f7724b;

    public m(o<Object> oVar, ListenableFuture<Object> listenableFuture) {
        this.f7723a = oVar;
        this.f7724b = listenableFuture;
    }

    public final void run() {
        try {
            o<Object> oVar = this.f7723a;
            t.a aVar = t.f39789b;
            oVar.resumeWith(t.b(this.f7724b.get()));
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                cause = th2;
            }
            if (th2 instanceof CancellationException) {
                this.f7723a.i(cause);
                return;
            }
            o<Object> oVar2 = this.f7723a;
            t.a aVar2 = t.f39789b;
            oVar2.resumeWith(t.b(u.a(cause)));
        }
    }
}
