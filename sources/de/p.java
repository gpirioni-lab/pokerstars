package de;

import ae.i0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.g;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.mf.MfConfigServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.AvatarGalleryCategory;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorAvatarGalleryImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.k1;
import ld.m1;
import nd.f;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.k;
import we.o0;
import we.p1;
import we.z0;

public final class p extends r {
    @NotNull

    /* renamed from: p0  reason: collision with root package name */
    public static final a f25064p0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: q0  reason: collision with root package name */
    public static int f25065q0 = 5;
    /* access modifiers changed from: private */
    public x3 Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public boolean f25066a0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public final String f25067f0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public String f25068g0;

    /* renamed from: h0  reason: collision with root package name */
    private MfConfigServiceDelegate f25069h0;

    /* renamed from: i0  reason: collision with root package name */
    private t6 f25070i0;
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public Long f25071j0;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public long f25072k0;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public ArrayList<le.d> f25073l0;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public g f25074m0;
    /* access modifiers changed from: private */

    /* renamed from: n0  reason: collision with root package name */
    public i0 f25075n0;
    @NotNull

    /* renamed from: o0  reason: collision with root package name */
    private final g.b f25076o0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return p.f25065q0;
        }

        @NotNull
        public final p b() {
            return new p();
        }
    }

    public static final class b implements g.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f25077a;

        b(p pVar) {
            this.f25077a = pVar;
        }

        public void a() {
            le.c b10 = k.f28700a.b();
            if (b10 != null) {
                p pVar = this.f25077a;
                pVar.f25072k0 = b10.a();
                pVar.y1();
            }
        }

        public void b(@NotNull UUID uuid) {
            ArrayList Z0 = this.f25077a.f25073l0;
            ArrayList arrayList = null;
            if (Z0 == null) {
                Z0 = null;
            }
            ArrayList<le.d> arrayList2 = new ArrayList<>();
            for (Object next : Z0) {
                if (Intrinsics.a(((le.d) next).b(), uuid)) {
                    arrayList2.add(next);
                }
            }
            if (!arrayList2.get(0).c().isEmpty()) {
                arrayList2 = arrayList2.get(0).c();
            }
            p.q1(this.f25077a, arrayList2, uuid, (HashMap) null, 4, (Object) null);
            p pVar = this.f25077a;
            k kVar = new k();
            ArrayList Z02 = this.f25077a.f25073l0;
            if (Z02 != null) {
                arrayList = Z02;
            }
            pVar.f25068g0 = kVar.i(arrayList, uuid, this.f25077a.f25067f0);
        }
    }

    public static final class c extends MfConfigServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f25078a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f25079b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TabLayout f25080c;

        public static final class a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f25081a;

            a(Error error) {
                this.f25081a = error;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                z0.i(this.f25081a.getErrStr(), (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
            }
        }

        c(p pVar, View view, TabLayout tabLayout) {
            this.f25078a = pVar;
            this.f25079b = view;
            this.f25080c = tabLayout;
        }

        public void c(@NotNull Error error) {
            x3 f12 = this.f25078a.Z;
            if (f12 != null) {
                f12.E(false);
            }
            g3.f(this.f25078a, Navigator.AnimationType.NONE, new a(error));
        }

        public void d(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
            Long a12 = this.f25078a.f25071j0;
            if (a12 != null && a12.longValue() == j10) {
                x3 f12 = this.f25078a.Z;
                if (f12 != null) {
                    f12.E(false);
                }
                this.f25078a.f25073l0 = new k().m(vectorAvatarGalleryImage, avatarGalleryCategory);
                this.f25078a.t1();
                this.f25078a.r1(this.f25079b, this.f25080c);
            }
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f25082a;

        d(p pVar) {
            this.f25082a = pVar;
        }

        public void M(@NotNull Error error) {
            ProgressBar progressBar;
            ViewPager viewPager;
            androidx.viewpager.widget.a adapter;
            this.f25082a.f25066a0 = false;
            i0 c12 = this.f25082a.f25075n0;
            if (c12 != null) {
                progressBar = c12.f19641g;
            } else {
                progressBar = null;
            }
            if (progressBar != null) {
                progressBar.setVisibility(4);
            }
            k.a aVar = k.f28700a;
            aVar.e(aVar.a());
            if (g0.F()) {
                i0 c13 = this.f25082a.f25075n0;
                if (!(c13 == null || (viewPager = c13.f19638d) == null || (adapter = viewPager.getAdapter()) == null)) {
                    adapter.k();
                }
            } else {
                g g12 = this.f25082a.f25074m0;
                if (g12 != null) {
                    g12.H0();
                }
            }
            z0.i(error.getErrStr(), (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
        }

        public void N(long j10, long j11) {
            this.f25082a.f25066a0 = false;
            i0 c12 = this.f25082a.f25075n0;
            if (c12 != null) {
                p pVar = this.f25082a;
                c12.f19641g.setVisibility(4);
                if (pVar.f25072k0 != 0) {
                    String Q1 = MfRAMService.R1().Q1(pVar.f25072k0);
                    o0.h(Q1).x(new we.p()).l(c12.f19636b, o0.e(Q1));
                }
            }
            k.a aVar = k.f28700a;
            aVar.d(aVar.b());
            aVar.c(true);
        }
    }

    public p() {
        String r10 = z2.r("TXTCLI_Select_Avatar", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f25067f0 = r10;
        this.f25068g0 = r10;
    }

    private final void o1() {
        ProgressBar progressBar;
        i0 i0Var = this.f25075n0;
        if (i0Var != null) {
            progressBar = i0Var.f19641g;
        } else {
            progressBar = null;
        }
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        Authentication.setPlayerAvatarImage(this.f25072k0);
        this.f25066a0 = true;
    }

    private final g p1(ArrayList<le.d> arrayList, UUID uuid, HashMap<UUID, Boolean> hashMap) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("avatars_data", arrayList);
        if (uuid != null) {
            str = uuid.toString();
        } else {
            str = null;
        }
        bundle.putString("category", str);
        bundle.putSerializable("see_all_visibility", hashMap);
        g a10 = g.T.a(bundle);
        a10.I0(this.f25076o0);
        s0 q10 = getChildFragmentManager().q();
        q10.b(m1.avatarPanelFragmentHolder, a10);
        q10.i();
        if (uuid != null) {
            q10.h((String) null);
        }
        return a10;
    }

    static /* synthetic */ g q1(p pVar, ArrayList arrayList, UUID uuid, HashMap hashMap, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            uuid = null;
        }
        if ((i10 & 4) != 0) {
            hashMap = new HashMap();
        }
        return pVar.p1(arrayList, uuid, hashMap);
    }

    /* access modifiers changed from: private */
    public final void r1(View view, TabLayout tabLayout) {
        String str;
        TextView textView = (TextView) view.findViewById(m1.tvUsername);
        TextView textView2 = (TextView) view.findViewById(m1.tvBalance);
        MfRAMService R1 = MfRAMService.R1();
        UserInfo F2 = R1.F2();
        ArrayList<le.d> arrayList = null;
        if (F2 != null) {
            str = F2.getUserId();
        } else {
            str = null;
        }
        if (R1.B3() && str != null) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(str);
            }
        } else if (textView != null) {
            textView.setVisibility(4);
        }
        if (textView2 != null) {
            textView2.setText(p1.k(MfRAMService.R1().M1()));
        }
        if (g0.F()) {
            i0 i0Var = this.f25075n0;
            if (i0Var != null) {
                ViewPager viewPager = i0Var.f19638d;
                FragmentManager childFragmentManager = getChildFragmentManager();
                ArrayList<le.d> arrayList2 = this.f25073l0;
                if (arrayList2 != null) {
                    arrayList = arrayList2;
                }
                viewPager.setAdapter(new f(childFragmentManager, arrayList));
                ((f) i0Var.f19638d.getAdapter()).x(this.f25076o0);
                tabLayout.setupWithViewPager(i0Var.f19638d);
            }
            tabLayout.setVisibility(0);
            return;
        }
        tabLayout.setVisibility(8);
        k kVar = new k();
        ArrayList<le.d> arrayList3 = this.f25073l0;
        if (arrayList3 == null) {
            arrayList3 = null;
        }
        ArrayList<le.d> f10 = kVar.f(arrayList3, f25065q0);
        k kVar2 = new k();
        ArrayList<le.d> arrayList4 = this.f25073l0;
        if (arrayList4 != null) {
            arrayList = arrayList4;
        }
        this.f25074m0 = q1(this, f10, (UUID) null, kVar2.k(arrayList), 2, (Object) null);
        getChildFragmentManager().l(new o(this));
    }

    /* access modifiers changed from: private */
    public static final void s1(p pVar) {
        g gVar;
        if (pVar.getChildFragmentManager().u0() == 0 && (gVar = pVar.f25074m0) != null) {
            gVar.H0();
        }
    }

    /* access modifiers changed from: private */
    public final void t1() {
        T t10;
        ArrayList<le.d> arrayList = this.f25073l0;
        ArrayList<le.d> arrayList2 = null;
        if (arrayList == null) {
            arrayList = null;
        }
        Iterator<T> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((le.d) t10).f()) {
                break;
            }
        }
        le.d dVar = (le.d) t10;
        if (dVar != null) {
            ArrayList<le.d> arrayList3 = this.f25073l0;
            if (arrayList3 == null) {
                arrayList3 = null;
            }
            if (arrayList3.size() > 1) {
                ArrayList<le.d> arrayList4 = this.f25073l0;
                if (arrayList4 == null) {
                    arrayList4 = null;
                }
                arrayList4.remove(dVar);
                ArrayList<le.d> arrayList5 = this.f25073l0;
                if (arrayList5 != null) {
                    arrayList2 = arrayList5;
                }
                le.d dVar2 = arrayList2.get(0);
                if (dVar2.c().size() > 0) {
                    dVar2.c().get(0).a().addAll(0, dVar.a());
                } else {
                    dVar2.a().addAll(0, dVar.a());
                }
            }
        }
    }

    @NotNull
    public static final p u1() {
        return f25064p0.b();
    }

    private final void v1(View view, TabLayout tabLayout) {
        this.f25069h0 = new c(this, view, tabLayout);
    }

    private final void w1(ImageView imageView) {
        Long l10;
        ImageView imageView2 = imageView;
        k.a aVar = k.f28700a;
        le.c b10 = aVar.b();
        if (b10 == null || b10.a() == 0) {
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                l10 = Long.valueOf(F2.getImageId());
            } else {
                l10 = null;
            }
            if (l10 == null || l10.longValue() == 0) {
                imageView2.setImageDrawable(d0.a.b(f0.y0(), k1.profile_default_icon));
                return;
            }
            aVar.e(new le.c("", l10.longValue(), false, 4, (DefaultConstructorMarker) null));
            aVar.d(new le.c("", l10.longValue(), false, 4, (DefaultConstructorMarker) null));
            String Q1 = MfRAMService.R1().Q1(l10.longValue());
            o0.h(Q1).x(new we.p()).l(imageView2, o0.e(Q1));
            return;
        }
        String Q12 = MfRAMService.R1().Q1(b10.a());
        o0.h(Q12).x(new we.p()).l(imageView2, o0.e(Q12));
    }

    private final void x1() {
        this.f25070i0 = new d(this);
    }

    /* access modifiers changed from: private */
    public final void y1() {
        Long l10;
        if (!this.f25066a0) {
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                l10 = Long.valueOf(F2.getImageId());
            } else {
                l10 = null;
            }
            if (l10 != null) {
                if (l10.longValue() != this.f25072k0) {
                    o1();
                    return;
                }
                return;
            }
            o1();
        }
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public String getTitleText() {
        return this.f25068g0;
    }

    @NotNull
    public String i0() {
        return "sn.avatar-main-screen";
    }

    public boolean onBackPressed() {
        if (getChildFragmentManager().u0() > 0) {
            getChildFragmentManager().i1();
            this.f25068g0 = this.f25067f0;
            Fragment r10 = g3.r();
            if (r10 == null) {
                return true;
            }
            g3.Y(r10, (Navigator.OnCompletedListener) null, 2, (Object) null);
            return true;
        }
        super.onBackPressed();
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        i0 c10 = i0.c(layoutInflater, viewGroup, false);
        this.f25075n0 = c10;
        ConstraintLayout b10 = c10.b();
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.Z = x3Var;
        x3Var.x(b10, layoutInflater, bundle);
        x3 x3Var2 = this.Z;
        if (x3Var2 != null) {
            x3Var2.E(true);
        }
        return b10;
    }

    public void onDestroy() {
        MfConfigServiceDelegate mfConfigServiceDelegate = this.f25069h0;
        if (mfConfigServiceDelegate != null) {
            mfConfigServiceDelegate.b();
        }
        this.f25069h0 = null;
        t6 t6Var = this.f25070i0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f25070i0 = null;
        k.f28700a.e((le.c) null);
        super.onDestroy();
    }

    public void onDestroyView() {
        this.f25075n0 = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        ImageView imageView;
        super.onViewCreated(view, bundle);
        JsonObject L = w1.L(y7.e().h("avatar_main_screen"));
        com.pokerstars.casinog.views.d.K(view, L);
        f25065q0 = w1.r(L, "limit", 5);
        TabLayout tabLayout = (TabLayout) view.findViewById(m1.tabs);
        if (g0.F()) {
            if (tabLayout != null) {
                tabLayout.setVisibility(0);
            }
        } else if (tabLayout != null) {
            tabLayout.setVisibility(8);
        }
        i0 i0Var = this.f25075n0;
        if (!(i0Var == null || (imageView = i0Var.f19636b) == null)) {
            w1(imageView);
        }
        if (tabLayout != null) {
            v1(view, tabLayout);
        }
        x1();
        this.f25071j0 = Long.valueOf(Configuration.requestAvatarGallery());
    }

    public boolean shouldClose() {
        k.f28700a.c(false);
        return true;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
