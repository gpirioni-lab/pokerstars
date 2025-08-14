package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.h;
import pl.l0;
import pl.m;
import pm.e;

public interface b {

    public static final class a implements b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f42790a = new a();

        private a() {
        }

        @NotNull
        public String a(@NotNull h hVar, @NotNull c cVar) {
            if (hVar instanceof f1) {
                return cVar.v(((f1) hVar).getName(), false);
            }
            return cVar.u(e.m(hVar));
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.b$b  reason: collision with other inner class name */
    public static final class C0785b implements b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0785b f42791a = new C0785b();

        private C0785b() {
        }

        @NotNull
        public String a(@NotNull h hVar, @NotNull c cVar) {
            boolean z10;
            if (hVar instanceof f1) {
                return cVar.v(((f1) hVar).getName(), false);
            }
            ArrayList arrayList = new ArrayList();
            m mVar = hVar;
            do {
                arrayList.add(mVar.getName());
                m b10 = mVar.b();
                z10 = b10 instanceof pl.e;
                mVar = b10;
            } while (z10);
            return n.c(x.N(arrayList));
        }
    }

    public static final class c implements b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final c f42792a = new c();

        private c() {
        }

        private final String b(h hVar) {
            String c10;
            String b10 = n.b(hVar.getName());
            if ((hVar instanceof f1) || (c10 = c(hVar.b())) == null || Intrinsics.a(c10, "")) {
                return b10;
            }
            return c10 + '.' + b10;
        }

        private final String c(m mVar) {
            if (mVar instanceof pl.e) {
                return b((h) mVar);
            }
            if (mVar instanceof l0) {
                return n.a(((l0) mVar).f().j());
            }
            return null;
        }

        @NotNull
        public String a(@NotNull h hVar, @NotNull c cVar) {
            return b(hVar);
        }
    }

    @NotNull
    String a(@NotNull h hVar, @NotNull c cVar);
}
