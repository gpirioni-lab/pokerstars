package com.pokerstars.mpbba.api.components;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.WebCashier2FragmentImpl;

public class WebCashier2Fragment extends WebCashier2FragmentImpl {
    public WebCashier2Fragment initBalances() {
        initImpl(WebComponentsEnums.WebCashierMode.BALANCES);
        return this;
    }

    public WebCashier2Fragment initBankIdValidation() {
        initImpl(WebComponentsEnums.WebCashierMode.BANK_ID_VALIDATION);
        return this;
    }

    public WebCashier2Fragment initCashout() {
        initImpl(WebComponentsEnums.WebCashierMode.CASHOUT);
        return this;
    }

    public WebCashier2Fragment initDeposit() {
        initImpl(WebComponentsEnums.WebCashierMode.DEPOSIT);
        return this;
    }

    public WebCashier2Fragment initHistory() {
        initImpl(WebComponentsEnums.WebCashierMode.HISTORY);
        return this;
    }

    public WebCashier2Fragment initHome(String str) {
        initImpl(WebComponentsEnums.WebCashierMode.HOME, str);
        return this;
    }

    public WebCashier2Fragment initManageCurrencies() {
        initImpl(WebComponentsEnums.WebCashierMode.MANAGE_CURRENCIES);
        return this;
    }

    public WebCashier2Fragment initPlayMoney() {
        initImpl(WebComponentsEnums.WebCashierMode.PLAYMONEY);
        return this;
    }

    public WebCashier2Fragment initUrl(@Nullable String str) {
        initImpl(WebComponentsEnums.WebCashierMode.HOME, (String) null, str);
        return this;
    }

    public WebCashier2Fragment initHome() {
        return initHome((String) null);
    }
}
