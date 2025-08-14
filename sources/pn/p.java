package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import on.f;
import org.jetbrains.annotations.NotNull;

public interface p<T> extends f<T> {

    public static final class a {
        public static /* synthetic */ f a(p pVar, CoroutineContext coroutineContext, int i10, nn.a aVar, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 1) != 0) {
                    coroutineContext = g.f39114a;
                }
                if ((i11 & 2) != 0) {
                    i10 = -3;
                }
                if ((i11 & 4) != 0) {
                    aVar = nn.a.SUSPEND;
                }
                return pVar.d(coroutineContext, i10, aVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
        }
    }

    @NotNull
    f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar);
}
