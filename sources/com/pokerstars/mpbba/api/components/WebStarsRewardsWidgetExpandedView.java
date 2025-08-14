package com.pokerstars.mpbba.api.components;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.WebStarsRewardsWidgetViewImpl;

public class WebStarsRewardsWidgetExpandedView extends WebStarsRewardsWidgetViewImpl {
    public WebStarsRewardsWidgetExpandedView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public WebComponentsEnums.StarsRewardsWidgetMode getMode() {
        return WebComponentsEnums.StarsRewardsWidgetMode.DETAILS;
    }

    public WebStarsRewardsWidgetExpandedView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WebStarsRewardsWidgetExpandedView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
