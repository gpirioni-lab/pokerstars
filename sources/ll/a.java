package ll;

import gm.s;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i0;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import xl.a0;
import xl.b0;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f43626a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<b> f43627b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final b f43628c = b.m(b0.f46766j);

    /* renamed from: ll.a$a  reason: collision with other inner class name */
    public static final class C0805a implements s.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i0 f43629a;

        C0805a(i0 i0Var) {
            this.f43629a = i0Var;
        }

        public void a() {
        }

        public s.a c(@NotNull b bVar, @NotNull a1 a1Var) {
            if (!Intrinsics.a(bVar, a0.f46752a.a())) {
                return null;
            }
            this.f43629a.f39142a = true;
            return null;
        }
    }

    static {
        List<c> m10 = r.m(b0.f46757a, b0.f46767k, b0.f46768l, b0.f46760d, b0.f46762f, b0.f46765i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c m11 : m10) {
            linkedHashSet.add(b.m(m11));
        }
        f43627b = linkedHashSet;
    }

    private a() {
    }

    @NotNull
    public final b a() {
        return f43628c;
    }

    @NotNull
    public final Set<b> b() {
        return f43627b;
    }

    public final boolean c(@NotNull s sVar) {
        i0 i0Var = new i0();
        sVar.b(new C0805a(i0Var), (byte[]) null);
        return i0Var.f39142a;
    }
}
