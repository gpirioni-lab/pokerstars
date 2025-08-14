package nd;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.pokerstars.casinog.fragments.PokerCategoryTabFragment;
import com.pokerstars.casinog.fragments.w5;
import com.pokerstars.mpsrv.Translation;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import le.a0;
import le.n;
import org.jetbrains.annotations.NotNull;
import vf.r0;

public final class c0 extends FragmentStateAdapter {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final a f27233t = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final FragmentManager f27234o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m f27235p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final List<a0> f27236q;

    /* renamed from: r  reason: collision with root package name */
    private final String f27237r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final String f27238s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c0(@NotNull FragmentManager fragmentManager, @NotNull m mVar, @NotNull List<? extends a0> list, String str, @NotNull String str2) {
        super(fragmentManager, mVar);
        this.f27234o = fragmentManager;
        this.f27235p = mVar;
        this.f27236q = list;
        this.f27237r = str;
        this.f27238s = str2;
    }

    public boolean F(long j10) {
        boolean z10;
        List<a0> list = this.f27236q;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (a0 hashCode : list) {
                if (((long) hashCode.hashCode()) == j10) {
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
        String str;
        n a10 = this.f27236q.get(i10).a();
        String str2 = null;
        if (a10 != null) {
            str = a10.c();
        } else {
            str = null;
        }
        n a11 = this.f27236q.get(i10).a();
        if (a11 != null) {
            str2 = a11.a();
        }
        if (Intrinsics.a(str, "sn.home-games-clubs")) {
            return PokerCategoryTabFragment.f23771h0.a(str2, str, this.f27237r, r0.f40477a.m2().toString());
        }
        if (Intrinsics.a(str, "PAGE_ID_EPT_PRAGUE_INFO")) {
            return w5.f24686z0.a("https://www.pokerstarslive.com/ept/prague/?ooac=1", Translation.translate("TXTCLI_Info"), "sn.all-games-poker-mtteptprague-info");
        }
        if (Intrinsics.a(str, "PAGE_ID_EPT_SOCHI_INFO")) {
            return w5.f24686z0.a("https://www.pokerstarslive.com/ept/sochi/?ooac=1", Translation.translate("TXTCLI_Info"), "sn.all-games-poker-mtteptsochi-info");
        }
        if (str2 != null) {
            return PokerCategoryTabFragment.f23771h0.a(str2, str, this.f27237r, r0.f40477a.m2().toString());
        }
        return PokerCategoryTabFragment.f23771h0.a(this.f27238s, str, this.f27237r, r0.f40477a.m2().toString());
    }

    @NotNull
    public final String Y(int i10) {
        String d10 = this.f27236q.get(i10).d();
        return d10 == null ? "" : d10;
    }

    public final Fragment Z(int i10) {
        Fragment fragment;
        if (this.f27236q.size() > i10) {
            fragment = this.f27234o.n0("f" + getItemId(i10));
        } else {
            fragment = null;
        }
        if (fragment != null) {
            return fragment;
        }
        return null;
    }

    public int getItemCount() {
        return this.f27236q.size();
    }

    public long getItemId(int i10) {
        return (long) this.f27236q.get(i10).hashCode();
    }
}
