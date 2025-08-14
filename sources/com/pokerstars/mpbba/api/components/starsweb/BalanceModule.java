package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.api.utils.CashierServiceAdapter;
import com.pokerstars.mpbba.api.utils.CashierServiceObservable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class BalanceModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String playMoney = "playMoney";
    @NotNull
    private final CashierServiceAdapter adapter = PlatformApplication.getInstance().createCashierServiceAdapter(new CashierServiceObservableForMf());

    public class CashierServiceObservableForMf implements CashierServiceObservable {
        public CashierServiceObservableForMf() {
        }

        public void onEventBalanceExUpdated(@NotNull BalanceInfoEx balanceInfoEx) {
            BalanceModule.this.updatePlayMoney(balanceInfoEx);
        }

        public void onEventBalanceUpdated(@NotNull BalanceInfo balanceInfo) {
            BalanceModule.this.updatePlayMoney(balanceInfo);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final StarsWebProperties.LongProperty playMoneyProperty(long j10) {
        return new StarsWebProperties.LongProperty(j10 / ((long) 100));
    }

    /* access modifiers changed from: private */
    public final void updatePlayMoney(BalanceInfo balanceInfo) {
        updateProperty(playMoney, playMoneyProperty(balanceInfo.getPlayMoneyBalance()), WebComponentsConstants.StarsWebConstants.STARS_BALANCE);
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a(playMoney, playMoneyProperty(this.adapter.requestPlayMoneyBalance()))));
    }

    @NotNull
    public String objectName() {
        return ModelNames.balance;
    }
}
