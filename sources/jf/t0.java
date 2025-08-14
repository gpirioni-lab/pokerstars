package jf;

import com.pokerstars.casinog.fragments.od;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import java.util.ArrayList;
import jf.a;
import org.jetbrains.annotations.NotNull;

public final class t0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f38994c;

    public t0(@NotNull ArrayList<String> arrayList, a.C0674a aVar) {
        super(aVar);
        this.f38994c = arrayList;
    }

    public boolean F(@NotNull String str, @NotNull String str2, String str3, @NotNull ArrayList<String> arrayList) {
        return true;
    }

    public void m() {
        g3.z(od.R.a(this.f38994c), g3.r(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }
}
