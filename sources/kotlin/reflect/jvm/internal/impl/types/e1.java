package kotlin.reflect.jvm.internal.impl.types;

import dn.d;
import dn.i;
import dn.k;
import dn.p;
import java.util.ArrayDeque;
import java.util.Set;
import jn.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class e1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f42986a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f42987b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f42988c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f42989d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h f42990e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final i f42991f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f42992g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f42993h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayDeque<k> f42994i;

    /* renamed from: j  reason: collision with root package name */
    private Set<k> f42995j;

    public interface a {

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.e1$a$a  reason: collision with other inner class name */
        public static final class C0793a implements a {

            /* renamed from: a  reason: collision with root package name */
            private boolean f42996a;

            public void a(@NotNull Function0<Boolean> function0) {
                if (!this.f42996a) {
                    this.f42996a = function0.invoke().booleanValue();
                }
            }

            public final boolean b() {
                return this.f42996a;
            }
        }

        void a(@NotNull Function0<Boolean> function0);
    }

    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER
    }

    public static abstract class c {

        public static abstract class a extends c {
            public a() {
                super((DefaultConstructorMarker) null);
            }
        }

        public static final class b extends c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final b f42997a = new b();

            private b() {
                super((DefaultConstructorMarker) null);
            }

            @NotNull
            public k a(@NotNull e1 e1Var, @NotNull i iVar) {
                return e1Var.j().T(iVar);
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.e1$c$c  reason: collision with other inner class name */
        public static final class C0794c extends c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0794c f42998a = new C0794c();

            private C0794c() {
                super((DefaultConstructorMarker) null);
            }

            public /* bridge */ /* synthetic */ k a(e1 e1Var, i iVar) {
                return (k) b(e1Var, iVar);
            }

            @NotNull
            public Void b(@NotNull e1 e1Var, @NotNull i iVar) {
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        public static final class d extends c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final d f42999a = new d();

            private d() {
                super((DefaultConstructorMarker) null);
            }

            @NotNull
            public k a(@NotNull e1 e1Var, @NotNull i iVar) {
                return e1Var.j().i0(iVar);
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract k a(@NotNull e1 e1Var, @NotNull i iVar);
    }

    public e1(boolean z10, boolean z11, boolean z12, @NotNull p pVar, @NotNull h hVar, @NotNull i iVar) {
        this.f42986a = z10;
        this.f42987b = z11;
        this.f42988c = z12;
        this.f42989d = pVar;
        this.f42990e = hVar;
        this.f42991f = iVar;
    }

    public static /* synthetic */ Boolean d(e1 e1Var, i iVar, i iVar2, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return e1Var.c(iVar, iVar2, z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
    }

    public Boolean c(@NotNull i iVar, @NotNull i iVar2, boolean z10) {
        return null;
    }

    public final void e() {
        this.f42994i.clear();
        this.f42995j.clear();
        this.f42993h = false;
    }

    public boolean f(@NotNull i iVar, @NotNull i iVar2) {
        return true;
    }

    @NotNull
    public b g(@NotNull k kVar, @NotNull d dVar) {
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque<k> h() {
        return this.f42994i;
    }

    public final Set<k> i() {
        return this.f42995j;
    }

    @NotNull
    public final p j() {
        return this.f42989d;
    }

    public final void k() {
        this.f42993h = true;
        if (this.f42994i == null) {
            this.f42994i = new ArrayDeque<>(4);
        }
        if (this.f42995j == null) {
            this.f42995j = g.f42420c.a();
        }
    }

    public final boolean l(@NotNull i iVar) {
        return this.f42988c && this.f42989d.j0(iVar);
    }

    public final boolean m() {
        return this.f42986a;
    }

    public final boolean n() {
        return this.f42987b;
    }

    @NotNull
    public final i o(@NotNull i iVar) {
        return this.f42990e.a(iVar);
    }

    @NotNull
    public final i p(@NotNull i iVar) {
        return this.f42991f.a(iVar);
    }

    public boolean q(@NotNull Function1<? super a, Unit> function1) {
        a.C0793a aVar = new a.C0793a();
        function1.invoke(aVar);
        return aVar.b();
    }
}
