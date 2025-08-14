package nf;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.u7;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.i3;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.Navigator;
import java.util.ArrayDeque;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.a0;
import nf.b;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.g0;

public abstract class a<T extends b> extends i3<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f39367c = o.a(b.f39370l);

    /* renamed from: nf.a$a  reason: collision with other inner class name */
    public static final class C0688a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f39368a;

        /* renamed from: b  reason: collision with root package name */
        private final String f39369b;

        public C0688a(@NotNull String str, String str2) {
            this.f39368a = str;
            this.f39369b = str2;
        }

        public final String a() {
            return this.f39369b;
        }

        @NotNull
        public final String b() {
            return this.f39368a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0688a)) {
                return false;
            }
            C0688a aVar = (C0688a) obj;
            return Intrinsics.a(this.f39368a, aVar.f39368a) && Intrinsics.a(this.f39369b, aVar.f39369b);
        }

        public int hashCode() {
            int hashCode = this.f39368a.hashCode() * 31;
            String str = this.f39369b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            String str = this.f39368a;
            String str2 = this.f39369b;
            return "DeepLink{urlFragment='" + str + "', query='" + str2 + "'}";
        }
    }

    static final class b extends t implements Function0<ArrayDeque<C0688a>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f39370l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final ArrayDeque<C0688a> invoke() {
            return new ArrayDeque<>();
        }
    }

    public static final class c implements Navigator.OnCompletedListener {
        c() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            Fragment r10 = g3.r();
            if ((r10 instanceof com.pokerstars.casinog.fragments.g3) && g0.F()) {
                g3.h(r10, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
            }
        }
    }

    public static final class d extends i3<T>.a {
        d(a<T> aVar) {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull T t10) {
            t10.a();
        }
    }

    private final ArrayDeque<C0688a> f() {
        return (ArrayDeque) this.f39367c.getValue();
    }

    @NotNull
    public abstract String d(@NotNull String str);

    @NotNull
    public abstract String e();

    public final C0688a g() {
        if (!f().isEmpty()) {
            return f().pop();
        }
        return null;
    }

    public abstract void h(@NotNull Exception exc, @NotNull Uri uri);

    public final boolean i(@NotNull Uri uri) {
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        String str = host + uri.getPath();
        boolean z10 = false;
        try {
            if (r.R(str.toLowerCase(Locale.ROOT), e(), false, 2, (Object) null)) {
                z10 = true;
                j(d(str), uri.getQuery());
                Fragment r10 = g3.r();
                if (r10 != null) {
                    g3.k(r10, Navigator.AnimationType.SYMMETRIC, new c());
                }
            }
        } catch (Exception e10) {
            h(e10, uri);
        }
        return z10;
    }

    public final void j(@NotNull String str, String str2) {
        f().addLast(new C0688a(str, str2));
        if (k1.DYNAMIC_TAB_BAR.on()) {
            x7.b bVar = x7.A0;
            if (bVar.c() instanceof u7) {
                u7 u7Var = (u7) bVar.c();
                u7.s2(u7Var, 8, (a0) null, false, 6, (Object) null);
                u7Var.u2(this instanceof rf.a);
                b(new d(this));
            }
        }
        x7.A0.c().Q1("sn.sports");
        b(new d(this));
    }
}
