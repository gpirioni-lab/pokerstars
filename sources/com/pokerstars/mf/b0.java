package com.pokerstars.mf;

import com.pokerstars.mpbba.api.utils.CashierServiceAdapter;
import com.pokerstars.mpbba.api.utils.CashierServiceObservable;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import org.jetbrains.annotations.NotNull;

public class b0 extends MfCashierServiceDelegate implements CashierServiceAdapter {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private CashierServiceObservable f30980a;

    public b0(@NotNull CashierServiceObservable cashierServiceObservable) {
        this.f30980a = cashierServiceObservable;
    }

    public void c(@NotNull BalanceInfoEx balanceInfoEx) {
        this.f30980a.onEventBalanceExUpdated(balanceInfoEx);
    }

    public void d(@NotNull BalanceInfo balanceInfo) {
        this.f30980a.onEventBalanceUpdated(balanceInfo);
    }

    public long requestPlayMoneyBalance() {
        return z.f31853c.o().getPlayMoneyBalance();
    }
}
