package com.pokerstars.mpbba.api.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.WebBonusesFragmentImpl;
import java.math.BigInteger;

public class WebBonusesFragment extends WebBonusesFragmentImpl {
    public WebBonusesFragment initWithMode(@NonNull WebComponentsEnums.WebBonusesMode webBonusesMode, @Nullable BigInteger bigInteger) {
        if (bigInteger == null) {
            bigInteger = BigInteger.ZERO;
        }
        initImpl(webBonusesMode, bigInteger);
        return this;
    }
}
