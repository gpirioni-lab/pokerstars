package ml;

import bn.n;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.m0;
import ql.b;
import ql.c;
import sk.m;
import sk.q;

public interface a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0817a f43860a = C0817a.f43861a;

    /* renamed from: ml.a$a  reason: collision with other inner class name */
    public static final class C0817a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ C0817a f43861a = new C0817a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final m<a> f43862b = o.b(q.PUBLICATION, C0818a.f43863l);

        /* renamed from: ml.a$a$a  reason: collision with other inner class name */
        static final class C0818a extends t implements Function0<a> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0818a f43863l = new C0818a();

            C0818a() {
                super(0);
            }

            @NotNull
            /* renamed from: b */
            public final a invoke() {
                Class<a> cls = a.class;
                a aVar = (a) z.i0(ServiceLoader.load(cls, cls.getClassLoader()));
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        }

        private C0817a() {
        }

        @NotNull
        public final a a() {
            return f43862b.getValue();
        }
    }

    @NotNull
    m0 a(@NotNull n nVar, @NotNull h0 h0Var, @NotNull Iterable<? extends b> iterable, @NotNull c cVar, @NotNull ql.a aVar, boolean z10);
}
