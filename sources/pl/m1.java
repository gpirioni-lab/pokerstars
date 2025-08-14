package pl;

import com.google.android.gms.common.internal.ImagesContract;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class m1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m1 f45513a = new m1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<n1, Integer> f45514b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final h f45515c;

    public static final class a extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final a f45516c = new a();

        private a() {
            super("inherited", false);
        }
    }

    public static final class b extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final b f45517c = new b();

        private b() {
            super("internal", false);
        }
    }

    public static final class c extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final c f45518c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    public static final class d extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final d f45519c = new d();

        private d() {
            super(ImagesContract.LOCAL, false);
        }
    }

    public static final class e extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final e f45520c = new e();

        private e() {
            super("private", false);
        }
    }

    public static final class f extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final f f45521c = new f();

        private f() {
            super("private_to_this", false);
        }

        @NotNull
        public String b() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final g f45522c = new g();

        private g() {
            super("protected", true);
        }
    }

    public static final class h extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final h f45523c = new h();

        private h() {
            super("public", true);
        }
    }

    public static final class i extends n1 {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final i f45524c = new i();

        private i() {
            super(PlatformUtils.UNKNOWN, false);
        }
    }

    static {
        Map c10 = m0.c();
        c10.put(f.f45521c, 0);
        c10.put(e.f45520c, 0);
        c10.put(b.f45517c, 1);
        c10.put(g.f45522c, 1);
        h hVar = h.f45523c;
        c10.put(hVar, 2);
        f45514b = m0.b(c10);
        f45515c = hVar;
    }

    private m1() {
    }

    public final Integer a(@NotNull n1 n1Var, @NotNull n1 n1Var2) {
        if (n1Var == n1Var2) {
            return 0;
        }
        Map<n1, Integer> map = f45514b;
        Integer num = map.get(n1Var);
        Integer num2 = map.get(n1Var2);
        if (num == null || num2 == null || Intrinsics.a(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(@NotNull n1 n1Var) {
        return n1Var == e.f45520c || n1Var == f.f45521c;
    }
}
