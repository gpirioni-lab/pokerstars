package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "it", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1})
public final class n extends t implements Function1<Throwable, Unit> {

    /* renamed from: l  reason: collision with root package name */
    final /* synthetic */ ListenableFuture<Object> f7725l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(ListenableFuture<Object> listenableFuture) {
        super(1);
        this.f7725l = listenableFuture;
    }

    public final void b(Throwable th2) {
        this.f7725l.cancel(false);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Throwable) obj);
        return Unit.f39065a;
    }
}
