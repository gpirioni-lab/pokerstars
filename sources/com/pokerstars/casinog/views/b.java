package com.pokerstars.casinog.views;

import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mpsrv.RefillPlayMoneyInfo;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import org.jetbrains.annotations.NotNull;

public final class b extends MfCashierServiceDelegate {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ MfBottomBarContainer f30687a;

    b(MfBottomBarContainer mfBottomBarContainer) {
        this.f30687a = mfBottomBarContainer;
    }

    public void r(@NotNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
        this.f30687a.k();
    }

    public void s(@NotNull RefillPlayMoneyResult refillPlayMoneyResult) {
        this.f30687a.k();
    }
}
