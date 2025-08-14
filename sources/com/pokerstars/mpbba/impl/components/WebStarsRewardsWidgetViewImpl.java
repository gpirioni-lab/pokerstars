package com.pokerstars.mpbba.impl.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpbba.impl.views.BaseWebViewHolderView;

public abstract class WebStarsRewardsWidgetViewImpl extends BaseWebViewHolderView {
    public WebStarsRewardsWidgetViewImpl(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private void setWidgetHeight(float f10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = (int) DisplayUtils.webPointsToDp(getContext(), f10);
        setLayoutParams(layoutParams);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract WebComponentsEnums.StarsRewardsWidgetMode getMode();

    @Nullable
    public Context getVisualInterfaceContext() {
        return getContext();
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return StarsRewardsWebViewContainer.getStarsRewardsWebViewContainer(getMode());
    }

    public void onLogout() {
        super.onLogout();
        setWidgetHeight(0.0f);
    }

    public void onUpdateMinHeight(float f10) {
        setWidgetHeight(f10);
    }

    public WebStarsRewardsWidgetViewImpl(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WebStarsRewardsWidgetViewImpl(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setMinimumWidth(context.getResources().getDimensionPixelSize(R.dimen.min_stars_rewards_view_width));
    }
}
