package k4;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ln.o;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0013\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lk4/j;", "Lokhttp3/Callback;", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/CompletionHandler;", "Lokhttp3/Call;", "call", "Lokhttp3/Response;", "response", "onResponse", "Ljava/io/IOException;", "e", "onFailure", "cause", "a", "Lokhttp3/Call;", "Lln/o;", "b", "Lln/o;", "continuation", "<init>", "(Lokhttp3/Call;Lln/o;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class j implements Callback, Function1<Throwable, Unit> {

    /* renamed from: a  reason: collision with root package name */
    private final Call f11856a;

    /* renamed from: b  reason: collision with root package name */
    private final o<Response> f11857b;

    public j(@NotNull Call call, @NotNull o<? super Response> oVar) {
        this.f11856a = call;
        this.f11857b = oVar;
    }

    public void a(Throwable th2) {
        try {
            this.f11856a.cancel();
        } catch (Throwable unused) {
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.f39065a;
    }

    public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
        if (!call.isCanceled()) {
            o<Response> oVar = this.f11857b;
            t.a aVar = t.f39789b;
            oVar.resumeWith(t.b(u.a(iOException)));
        }
    }

    public void onResponse(@NotNull Call call, @NotNull Response response) {
        this.f11857b.resumeWith(t.b(response));
    }
}
