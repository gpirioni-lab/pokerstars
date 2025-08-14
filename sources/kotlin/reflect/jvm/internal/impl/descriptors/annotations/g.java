package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nm.c;
import org.jetbrains.annotations.NotNull;

public interface g extends Iterable<c>, dl.a {
    @NotNull
    public static final a W = a.f42648a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f42648a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final g f42649b = new C0780a();

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.g$a$a  reason: collision with other inner class name */
        public static final class C0780a implements g {
            C0780a() {
            }

            public /* bridge */ /* synthetic */ c a(c cVar) {
                return (c) b(cVar);
            }

            public Void b(@NotNull c cVar) {
                return null;
            }

            public boolean isEmpty() {
                return true;
            }

            @NotNull
            public Iterator<c> iterator() {
                return r.j().iterator();
            }

            public boolean p(@NotNull c cVar) {
                return b.b(this, cVar);
            }

            @NotNull
            public String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        @NotNull
        public final g a(@NotNull List<? extends c> list) {
            return list.isEmpty() ? f42649b : new h(list);
        }

        @NotNull
        public final g b() {
            return f42649b;
        }
    }

    public static final class b {
        public static c a(@NotNull g gVar, @NotNull c cVar) {
            Object obj;
            Iterator it = gVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.a(((c) obj).f(), cVar)) {
                    break;
                }
            }
            return (c) obj;
        }

        public static boolean b(@NotNull g gVar, @NotNull c cVar) {
            return gVar.a(cVar) != null;
        }
    }

    c a(@NotNull c cVar);

    boolean isEmpty();

    boolean p(@NotNull c cVar);
}
