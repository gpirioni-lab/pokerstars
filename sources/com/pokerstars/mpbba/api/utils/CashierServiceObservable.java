package com.pokerstars.mpbba.api.utils;

import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import org.jetbrains.annotations.NotNull;

public interface CashierServiceObservable {
    void onEventBalanceExUpdated(@NotNull BalanceInfoEx balanceInfoEx);

    void onEventBalanceUpdated(@NotNull BalanceInfo balanceInfo);
}
