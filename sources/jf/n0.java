package jf;

import ag.q;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.Navigator;
import hf.i;
import hf.u0;
import java.util.ArrayList;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class n0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<a> f38983c = new ArrayList<>();

    public n0() {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void M(a aVar) {
        l.A0(l.f38944o.a(), aVar, false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void N() {
        i.j().g((Fragment) null, u0.K("sn.privacy-banner", (String) null, y6.b.DIALOG));
    }

    public void finish() {
        for (a l0Var : this.f38983c) {
            f0.M.post(new l0(l0Var));
        }
        this.f38983c.clear();
        q qVar = q.f29191a;
        if (qVar.p()) {
            qVar.I(false);
            MfLobbyService.n1().Q2();
        }
        super.finish();
    }

    public void m() {
        g3.Q(new m0(), (Navigator.OnCompletedListener) null, 2, (Object) null);
    }

    public boolean o(boolean z10) {
        this.f38983c.add(new u(z10, l()));
        return true;
    }

    public boolean q() {
        return false;
    }

    public boolean u(a.C0674a aVar) {
        this.f38983c.add(new j0(aVar));
        return true;
    }

    public boolean v(a.C0674a aVar) {
        this.f38983c.add(new k0(aVar));
        return true;
    }
}
