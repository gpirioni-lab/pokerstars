package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import pl.z0;

public interface h extends k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f42910a = a.f42911a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f42911a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final Function1<f, Boolean> f42912b = C0790a.f42913l;

        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.h$a$a  reason: collision with other inner class name */
        static final class C0790a extends t implements Function1<f, Boolean> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0790a f42913l = new C0790a();

            C0790a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final Boolean invoke(@NotNull f fVar) {
                return Boolean.TRUE;
            }
        }

        private a() {
        }

        @NotNull
        public final Function1<f, Boolean> a() {
            return f42912b;
        }
    }

    public static final class b extends i {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final b f42914b = new b();

        private b() {
        }

        @NotNull
        public Set<f> a() {
            return t0.e();
        }

        @NotNull
        public Set<f> d() {
            return t0.e();
        }

        @NotNull
        public Set<f> f() {
            return t0.e();
        }
    }

    @NotNull
    Set<f> a();

    @NotNull
    Collection<? extends z0> b(@NotNull f fVar, @NotNull wl.b bVar);

    @NotNull
    Collection<? extends u0> c(@NotNull f fVar, @NotNull wl.b bVar);

    @NotNull
    Set<f> d();

    Set<f> f();
}
