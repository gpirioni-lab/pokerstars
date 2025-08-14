package un;

import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public interface a {

    /* renamed from: un.a$a  reason: collision with other inner class name */
    public static final class C0866a {
        public static /* synthetic */ void a(a aVar, Object obj, int i10, Object obj2) {
            if (obj2 == null) {
                if ((i10 & 1) != 0) {
                    obj = null;
                }
                aVar.c(obj);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
        }
    }

    boolean a();

    Object b(Object obj, @NotNull d<? super Unit> dVar);

    void c(Object obj);
}
