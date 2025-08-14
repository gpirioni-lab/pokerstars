package com.pokerstars.casinog.views.viewholders;

import android.content.Context;
import android.util.AttributeSet;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mpbba.api.components.WebStarsRewardsWidgetView;
import org.jetbrains.annotations.NotNull;

public final class MfWebStarsRewardsWidgetView extends WebStarsRewardsWidgetView {
    public MfWebStarsRewardsWidgetView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void onUpdateMinHeight(float f10) {
        int R;
        if (f10 > 0.0f && (R = MfLobbyService.n1().R((int) f10)) > 0) {
            f10 = (float) R;
        }
        super.onUpdateMinHeight(f10);
    }
}
