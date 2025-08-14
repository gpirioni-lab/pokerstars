package ln;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public abstract class o1 extends j0 implements Closeable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f43813b = new a((DefaultConstructorMarker) null);

    public static final class a extends b<j0, o1> {

        /* renamed from: ln.o1$a$a  reason: collision with other inner class name */
        static final class C0816a extends t implements Function1<CoroutineContext.Element, o1> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0816a f43814l = new C0816a();

            C0816a() {
                super(1);
            }

            /* renamed from: a */
            public final o1 invoke(@NotNull CoroutineContext.Element element) {
                if (element instanceof o1) {
                    return (o1) element;
                }
                return null;
            }
        }

        private a() {
            super(j0.f43793a, C0816a.f43814l);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public abstract void close();
}
