package m5;

import c5.h;
import c5.j;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lm5/e;", "", "Lc5/h;", "request", "Lm5/f;", "chain", "Lc5/j;", "a", "(Lc5/h;Lm5/f;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "dispose", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public interface e {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        public static void a(@NotNull e eVar) {
        }
    }

    Object a(@NotNull h hVar, @NotNull f fVar, @NotNull d<? super j> dVar);

    void dispose();
}
