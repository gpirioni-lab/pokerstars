package nd;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.pokerstars.casinog.fragments.d8;
import com.pokerstars.casinog.fragments.e7;
import com.pokerstars.casinog.fragments.r5;
import com.pokerstars.casinog.fragments.z5;
import com.pokerstars.mppoker.GameManager;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import vf.b;
import vf.k0;
import vf.r0;

public final class s extends FragmentStateAdapter {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final FragmentManager f27398o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m f27399p;

    /* renamed from: q  reason: collision with root package name */
    private final String f27400q;

    public s(@NotNull FragmentManager fragmentManager, @NotNull m mVar, String str) {
        super(fragmentManager, mVar);
        this.f27398o = fragmentManager;
        this.f27399p = mVar;
        this.f27400q = str;
    }

    public boolean F(long j10) {
        boolean z10;
        ArrayList<b> A = k0.A();
        if (!(A instanceof Collection) || !A.isEmpty()) {
            for (b l10 : A) {
                if (l10.l() == j10) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public Fragment G(int i10) {
        b bVar = k0.A().get(i10);
        String B = k0.B(bVar);
        if (bVar.t()) {
            return new z5().D0(bVar.e(), B);
        }
        if (bVar.s()) {
            return r5.f24401f0.e(bVar.h(), bVar.g(), B, this.f27400q);
        }
        return d8.Y.a(Long.parseLong(bVar.f()), B);
    }

    public final void Y(int i10) {
        e7 Z = Z(i10);
        if (Z != null) {
            Z.R(false);
        }
    }

    public final e7 Z(int i10) {
        Fragment fragment;
        if (k0.A().size() > i10) {
            fragment = this.f27398o.n0("f" + getItemId(i10));
        } else {
            fragment = null;
        }
        if (fragment instanceof e7) {
            return (e7) fragment;
        }
        return null;
    }

    public final boolean a0(int i10) {
        return k0.A().size() > i10 && k0.A().get(i10).s();
    }

    public final void b0() {
        int itemCount = getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            e7 Z = Z(i10);
            if (Z != null) {
                Z.I();
            }
        }
    }

    public final void c0(int i10) {
        r5 r5Var;
        b bVar = k0.A().get(i10);
        if (bVar.s()) {
            e7 Z = Z(i10);
            if (Z instanceof r5) {
                r5Var = (r5) Z;
            } else {
                r5Var = null;
            }
            if (r5Var != null) {
                r5Var.g1(bVar.h());
                r5Var.c1();
            }
        }
    }

    public final void d0(int i10, boolean z10) {
        e7 Z = Z(i10);
        if (Z != null) {
            Z.r0(z10);
        }
    }

    public final void e0(int i10) {
        e7 Z = Z(i10);
        if (Z != null) {
            b bVar = k0.A().get(i10);
            if (bVar.y() && (Z instanceof d8)) {
                String gameTournamentDesc = GameManager.getGameTournamentDesc(Long.parseLong(bVar.f()));
                r0.t3(gameTournamentDesc);
                ((d8) Z).J0(gameTournamentDesc);
            }
        }
    }

    public int getItemCount() {
        return k0.A().size();
    }

    public long getItemId(int i10) {
        return k0.A().get(i10).l();
    }
}
