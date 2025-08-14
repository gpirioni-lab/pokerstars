package bn;

import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public interface k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f41437a = a.f41438a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f41438a = new a();

        private a() {
        }

        @NotNull
        public final d a(Runnable runnable, Function1<? super InterruptedException, Unit> function1) {
            if (runnable == null || function1 == null) {
                return new d((Lock) null, 1, (DefaultConstructorMarker) null);
            }
            return new c(runnable, function1);
        }
    }

    void lock();

    void unlock();
}
