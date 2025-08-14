package androidx.lifecycle;

import androidx.camera.view.h;
import ln.c1;
import ln.v2;
import ln.y1;
import org.jetbrains.annotations.NotNull;

public final class t {
    @NotNull
    public static final p a(@NotNull m mVar) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) mVar.c().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(mVar, v2.b((y1) null, 1, (Object) null).plus(c1.c().b1()));
        } while (!h.a(mVar.c(), (Object) null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.e();
        return lifecycleCoroutineScopeImpl;
    }
}
