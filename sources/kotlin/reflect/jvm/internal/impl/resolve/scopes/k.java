package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.m;
import wl.b;

public interface k {

    public static final class a {
        public static /* synthetic */ Collection a(k kVar, d dVar, Function1<f, Boolean> function1, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    dVar = d.f42885o;
                }
                if ((i10 & 2) != 0) {
                    function1 = h.f42910a.a();
                }
                return kVar.g(dVar, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
        }
    }

    h e(@NotNull f fVar, @NotNull b bVar);

    @NotNull
    Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1);
}
