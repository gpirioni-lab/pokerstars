package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.FragmentDelegate;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class g0 extends r {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f24050g0 = new a((DefaultConstructorMarker) null);
    private boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    private WeakReference<h9> f24051a0;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f24052f0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final h9 Z0() {
        WeakReference<h9> weakReference = this.f24051a0;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private final void a1() {
        if (!this.Z && MfRAMService.R1().B3()) {
            this.Z = true;
            h9 C0 = h9.C0();
            getChildFragmentManager().q().r(m1.fragment_content, C0, "ChallengesWebLobbyFra").i();
            this.f24051a0 = new WeakReference<>(C0);
        }
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return true;
    }

    /* access modifiers changed from: protected */
    public void U0() {
        K0(getView());
    }

    public final boolean Y0() {
        return this.f24052f0;
    }

    public List<View> getLeftButtons() {
        if (we.g0.F()) {
            return null;
        }
        return super.getLeftButtons();
    }

    public String getTitleText() {
        return y6.f("sn.ice");
    }

    @NotNull
    public String i0() {
        return "sn.ice";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(o1.fragment_challenges, viewGroup, false);
        K0(inflate);
        if (MfRAMService.R1().B3()) {
            a1();
        }
        return inflate;
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        this.f24052f0 = z10;
        h9 Z0 = Z0();
        if (Z0 != null) {
            Z0.onFragmentFocusChanged(z10);
        } else if (z10) {
            a1();
        }
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        K0(getView());
        this.Z = false;
        this.f24051a0 = null;
    }
}
