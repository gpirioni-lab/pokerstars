package ag;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mf.t;
import com.pokerstars.mf.z2;
import java.lang.ref.WeakReference;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f29160a;

    public interface a {
        void a();

        Fragment getFragment();

        void onSuccess(@NotNull String str);
    }

    /* renamed from: ag.b$b  reason: collision with other inner class name */
    public static final class C0461b implements t.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f29161a;

        C0461b(b bVar) {
            this.f29161a = bVar;
        }

        public void a() {
            a aVar = this.f29161a.a().get();
            if (aVar != null) {
                aVar.a();
            }
        }

        public void b(@NotNull String str) {
            a aVar = this.f29161a.a().get();
            if (aVar != null) {
                aVar.onSuccess(str);
            }
        }

        public void c() {
            t.b.a.b(this);
        }

        public void d() {
            a aVar = this.f29161a.a().get();
            if (aVar != null) {
                aVar.a();
            }
        }

        public void e() {
            a aVar = this.f29161a.a().get();
            if (aVar != null) {
                aVar.a();
            }
        }

        public void f() {
            f0.N1(z2.r("TXTMOB_Too_many_biometric_attemptsX_P_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), 1);
            a aVar = this.f29161a.a().get();
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public b(@NotNull WeakReference<a> weakReference) {
        this.f29160a = weakReference;
    }

    @NotNull
    public final WeakReference<a> a() {
        return this.f29160a;
    }

    public final boolean b() {
        s sVar;
        Fragment fragment;
        a aVar = this.f29160a.get();
        if (aVar == null || (fragment = aVar.getFragment()) == null) {
            sVar = null;
        } else {
            sVar = fragment.getActivity();
        }
        if (sVar == null) {
            return false;
        }
        t.c cVar = t.f31659i;
        if (!cVar.f().A(sVar)) {
            return false;
        }
        cVar.f().K(sVar, new C0461b(this));
        return true;
    }
}
