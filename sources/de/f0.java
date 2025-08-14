package de;

import ae.p0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.a;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nd.i;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class f0 extends r {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f24979h0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public p0 Z;

    /* renamed from: a0  reason: collision with root package name */
    private t6 f24980a0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public String f24981f0 = "sn.casinoraces.lobby";
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private c f24982g0 = new c(this);

    public static final class a {

        /* renamed from: de.f0$a$a  reason: collision with other inner class name */
        public static final class C0354a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private WeakReference<f0> f24983a;

            C0354a() {
            }

            public final void a(@NotNull f0 f0Var) {
                this.f24983a = new WeakReference<>(f0Var);
            }

            public void run() {
                f0 f0Var;
                p0 Z0;
                ViewPager2 viewPager2;
                WeakReference<f0> weakReference = this.f24983a;
                if (weakReference != null && (f0Var = weakReference.get()) != null && f0Var.isAdded() && (Z0 = f0Var.Z) != null && (viewPager2 = Z0.f20004d) != null) {
                    viewPager2.setCurrentItem(0);
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Runnable b(f0 f0Var) {
            C0354a aVar = new C0354a();
            aVar.a(f0Var);
            return aVar;
        }

        @NotNull
        public final f0 c(boolean z10) {
            f0 f0Var = new f0();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", z10);
            f0Var.setArguments(bundle);
            return f0Var;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p0 f24984a;

        b(p0 p0Var) {
            this.f24984a = p0Var;
        }

        public void J() {
            this.f24984a.f20004d.setCurrentItem(0);
        }
    }

    public static final class c extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f24985a;

        public static final class a implements a.C0674a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p0 f24986a;

            a(p0 p0Var) {
                this.f24986a = p0Var;
            }

            public void a() {
                a.C0674a.C0675a.a(this);
            }

            public void onCompleted() {
                this.f24986a.f20004d.setCurrentItem(1);
            }
        }

        public static final class b implements a.C0674a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ p0 f24987a;

            b(p0 p0Var) {
                this.f24987a = p0Var;
            }

            public void a() {
                a.C0674a.C0675a.a(this);
            }

            public void onCompleted() {
                this.f24987a.f20004d.setCurrentItem(2);
            }
        }

        c(f0 f0Var) {
            this.f24985a = f0Var;
        }

        public void onPageSelected(int i10) {
            p0 Z0 = this.f24985a.Z;
            if (Z0 != null) {
                f0 f0Var = this.f24985a;
                int currentItem = Z0.f20004d.getCurrentItem();
                if (currentItem == 0) {
                    f0Var.f24981f0 = "sn.casinoraces.next";
                    sd.a.h(f0Var.f24981f0);
                } else if (currentItem != 1) {
                    if (MfRAMService.R1().B3()) {
                        f0Var.f24981f0 = "sn.casinoraces.completed";
                        sd.a.h(f0Var.f24981f0);
                        return;
                    }
                    l.f38944o.a().Q(false, new b(Z0));
                    if (Z0.f20004d.getCurrentItem() != 0) {
                        f0Var.f1();
                    }
                } else if (MfRAMService.R1().B3()) {
                    f0Var.f24981f0 = "sn.casinoraces.myraces";
                    sd.a.h(f0Var.f24981f0);
                } else {
                    l.f38944o.a().Q(false, new a(Z0));
                    if (Z0.f20004d.getCurrentItem() != 0) {
                        f0Var.f1();
                    }
                }
            }
        }
    }

    @NotNull
    public static final f0 d1(boolean z10) {
        return f24979h0.c(z10);
    }

    /* access modifiers changed from: private */
    public static final void e1(p0 p0Var, TabLayout.Tab tab, int i10) {
        tab.setText(((i) p0Var.f20004d.getAdapter()).Y(i10));
    }

    /* access modifiers changed from: private */
    public final void f1() {
        ld.f0.M.postDelayed(f24979h0.b(this), 500);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return isTabBarVisible();
    }

    public Fragment getDrawerFragment(@NotNull FragmentDelegate.DrawerType drawerType) {
        if (isTabBarVisible()) {
            return super.getDrawerFragment(drawerType);
        }
        return null;
    }

    public List<View> getLeftButtons() {
        if (L0()) {
            return null;
        }
        return super.getLeftButtons();
    }

    @NotNull
    public String getTitleText() {
        String str;
        if (p1.u(i0())) {
            str = i0();
        } else {
            str = "sn.casinoraces.lobby";
        }
        return y6.f(str);
    }

    @NotNull
    public String i0() {
        return this.f24981f0;
    }

    public boolean isTabBarVisible() {
        return !L0();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        p0 c10 = p0.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroyView() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        p0 p0Var = this.Z;
        if (!(p0Var == null || (viewPager22 = p0Var.f20004d) == null)) {
            viewPager22.n(this.f24982g0);
        }
        p0 p0Var2 = this.Z;
        if (p0Var2 != null) {
            viewPager2 = p0Var2.f20004d;
        } else {
            viewPager2 = null;
        }
        if (viewPager2 != null) {
            viewPager2.setAdapter((RecyclerView.h) null);
        }
        this.Z = null;
        super.onDestroyView();
        t6 t6Var = this.f24980a0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f24980a0 = null;
    }

    public void onResume() {
        super.onResume();
        MfCasinoRacesProvider.w0(MfCasinoRacesProvider.f31049a, false, false, 3, (Object) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        p0 p0Var = this.Z;
        if (p0Var != null) {
            p0Var.f20004d.setAdapter(new i(getChildFragmentManager(), getViewLifecycleOwner().getLifecycle()));
            new TabLayoutMediator(p0Var.f20003c, p0Var.f20004d, new e0(p0Var)).attach();
            this.f24980a0 = new b(p0Var);
            p0Var.f20004d.g(this.f24982g0);
            d.K(view, w1.L(y7.e().h("races-main-fragment")));
        }
    }
}
