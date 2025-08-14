package com.pokerstars.casinog.fragments;

import ae.s1;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.pokerstars.casinog.views.MfBottomBarContainer;
import de.h0;
import nd.y;
import org.jetbrains.annotations.NotNull;

public final class m3 extends x7 {
    /* access modifiers changed from: private */
    @NotNull
    public final String[] E0 = {"sn.one.lobby"};

    public static final class a extends y {

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ m3 f24255q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m3 m3Var) {
            super(m3Var);
            this.f24255q = m3Var;
        }

        public boolean F(long j10) {
            boolean z10;
            for (String hashCode : this.f24255q.E0) {
                if (((long) hashCode.hashCode()) == j10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public Fragment G(int i10) {
            return h0.f25008a.a(this.f24255q.E0[i10]);
        }

        public int getItemCount() {
            return this.f24255q.E0.length;
        }

        public long getItemId(int i10) {
            return (long) this.f24255q.E0[i10].hashCode();
        }
    }

    public void H1() {
        ViewPager2 viewPager2;
        int i10;
        s1 m12 = m1();
        if (m12 != null && (viewPager2 = m12.f20170i) != null) {
            viewPager2.setUserInputEnabled(false);
            viewPager2.setAdapter(new a(this));
            viewPager2.g(z1());
            if (v1() > 0) {
                i10 = v1();
            } else {
                i10 = -1;
            }
            viewPager2.setOffscreenPageLimit(i10);
        }
    }

    public void Q1(@NotNull String str) {
    }

    public void Z1(boolean z10) {
    }

    public void a2(int i10) {
    }

    public void d2() {
    }

    @NotNull
    public String i0() {
        return "sn.one.lobby";
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
    }

    public boolean onNavigationItemSelected(@NotNull MenuItem menuItem) {
        return false;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        BottomNavigationView bottomNavigationView;
        super.onViewCreated(view, bundle);
        s1 m12 = m1();
        MfBottomBarContainer mfBottomBarContainer = null;
        if (m12 != null) {
            bottomNavigationView = m12.f20163b;
        } else {
            bottomNavigationView = null;
        }
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(8);
        }
        s1 m13 = m1();
        if (m13 != null) {
            mfBottomBarContainer = m13.f20164c;
        }
        if (mfBottomBarContainer != null) {
            mfBottomBarContainer.setVisibility(8);
        }
    }
}
