package ln;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public interface k0 extends CoroutineContext.Element {
    @NotNull

    /* renamed from: b0  reason: collision with root package name */
    public static final a f43805b0 = a.f43806a;

    public static final class a implements CoroutineContext.b<k0> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f43806a = new a();

        private a() {
        }
    }

    void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2);
}
