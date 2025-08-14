package cf;

import android.view.View;
import androidx.core.view.l2;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.UserInfo;
import ge.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.i1;
import we.p1;
import wf.e0;

public final class d5 extends i0 implements ge.a {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f29542m = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final ViewPager2 f29543l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d5 f29544a;

        b(d5 d5Var) {
            this.f29544a = d5Var;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            if (i10 == 0 && !this.f29544a.a0()) {
                this.f29544a.e();
            }
        }
    }

    public d5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29543l = (ViewPager2) view.findViewById(m1.viewPager);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.d();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final cf.i0 V() {
        /*
            r1 = this;
            le.l0 r0 = r1.w()
            if (r0 == 0) goto L_0x0011
            java.lang.Integer r0 = r0.d()
            if (r0 == 0) goto L_0x0011
            int r0 = r0.intValue()
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            cf.i0 r0 = r1.W(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d5.V():cf.i0");
    }

    private final i0 W(int i10) {
        return (i0) z.k0(Z(), i10);
    }

    private final int X() {
        return (!a0() || x() == e0.ChangeAddress) ? 0 : 1;
    }

    private final int Y() {
        return (!a0() || x() == e0.ChangeAddress) ? -1 : 0;
    }

    private final List<i0> Z() {
        int i10;
        View view;
        RecyclerView recyclerView;
        RecyclerView.h adapter;
        ViewPager2 viewPager2 = this.f29543l;
        if (viewPager2 == null || (adapter = viewPager2.getAdapter()) == null) {
            i10 = 0;
        } else {
            i10 = adapter.getItemCount();
        }
        IntRange r10 = m.r(0, i10);
        ArrayList arrayList = new ArrayList(s.u(r10, 10));
        Iterator it = r10.iterator();
        while (it.hasNext()) {
            int nextInt = ((h0) it).nextInt();
            ViewPager2 viewPager22 = this.f29543l;
            RecyclerView.f0 f0Var = null;
            if (viewPager22 != null) {
                view = l2.a(viewPager22, 0);
            } else {
                view = null;
            }
            if (view instanceof RecyclerView) {
                recyclerView = (RecyclerView) view;
            } else {
                recyclerView = null;
            }
            if (recyclerView != null) {
                f0Var = recyclerView.findViewHolderForAdapterPosition(nextInt);
            }
            arrayList.add(f0Var);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (next instanceof i0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public final boolean a0() {
        return j4.f31247a.G() && x() != e0.ChangeAddress;
    }

    private final void b0() {
        Integer num;
        UserInfo F2;
        l0 w10 = w();
        if (w10 != null) {
            num = w10.d();
        } else {
            num = null;
        }
        MfRAMService R1 = MfRAMService.R1();
        boolean z10 = false;
        if (!(R1 == null || (F2 = R1.F2()) == null || (!p1.u(F2.getStreet()) && !p1.u(F2.getCity()) && !p1.u(F2.getStateCode()) && !p1.u(F2.getZipCode())))) {
            z10 = true;
        }
        int Y = Y();
        if (num != null && num.intValue() == Y) {
            h();
            return;
        }
        int X = X();
        if (num != null && num.intValue() == X) {
            e();
        } else if (z10) {
            e();
        } else if (a0()) {
            h();
        } else {
            e();
        }
    }

    public boolean I() {
        i0 V = V();
        return V != null ? V.I() : super.I();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.O();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<wf.r0> O() {
        /*
            r1 = this;
            cf.i0 r0 = r1.V()
            if (r0 == 0) goto L_0x000c
            java.util.List r0 = r0.O()
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            java.util.List r0 = super.O()
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d5.O():java.util.List");
    }

    public boolean T() {
        i0 V = V();
        if (V != null) {
            return V.T();
        }
        l0 w10 = w();
        String a10 = w10 != null ? w10.a() : null;
        return !(a10 == null || r.E(a10));
    }

    public void d() {
        m z10 = z();
        if (z10 != null) {
            z10.d();
        }
    }

    public void e() {
        int Y = Y();
        int X = X();
        l0 w10 = w();
        if (w10 != null) {
            w10.l0(Integer.valueOf(X));
        }
        ViewPager2 viewPager2 = this.f29543l;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(X);
        }
        i0 W = W(Y);
        if (W != null) {
            W.s(false);
        }
        i0 W2 = W(X);
        if (W2 != null) {
            W2.s(true);
        }
        m z10 = z();
        if (z10 != null) {
            z10.j();
        }
    }

    public void h() {
        l0 w10 = w();
        if (w10 != null) {
            w10.l0(Integer.valueOf(Y()));
        }
        ViewPager2 viewPager2 = this.f29543l;
        if (viewPager2 != null) {
            viewPager2.j(Y(), false);
        }
        i0 W = W(Y());
        if (W != null) {
            W.s(true);
        }
        i0 W2 = W(X());
        if (W2 != null) {
            W2.s(false);
        }
        m z10 = z();
        if (z10 != null) {
            z10.j();
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        JsonArray n10 = w1.n(w1.L(jsonObject.get("data")), "widgets");
        if (!a0()) {
            e();
        }
        ViewPager2 viewPager2 = this.f29543l;
        if (viewPager2 != null) {
            JsonArray n11 = i1.f28685a.n(n10);
            viewPager2.setOffscreenPageLimit(n11.size());
            Fragment u10 = u();
            if (u10 != null) {
                nd.l0 l0Var = new nd.l0(u10, z(), w(), x(), A(), this);
                l0Var.H(n11);
                viewPager2.setAdapter(l0Var);
            }
            viewPager2.setUserInputEnabled(false);
            viewPager2.g(new b(this));
        }
        b0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.address";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            c.f28159a.C(q());
            b0();
            return;
        }
        List<i0> Z = Z();
        ArrayList arrayList = new ArrayList(s.u(Z, 10));
        for (i0 s10 : Z) {
            s10.s(z10);
            arrayList.add(Unit.f39065a);
        }
    }

    public void t() {
        super.t();
        List<i0> Z = Z();
        ArrayList arrayList = new ArrayList(s.u(Z, 10));
        for (i0 t10 : Z) {
            t10.t();
            arrayList.add(Unit.f39065a);
        }
    }
}
