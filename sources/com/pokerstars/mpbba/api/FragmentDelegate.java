package com.pokerstars.mpbba.api;

import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public interface FragmentDelegate extends StateFinishOnDismiss {

    public enum DrawerType {
        LEFT,
        RIGHT
    }

    public enum ScreenOrientation {
        DEFAULT,
        SENSOR,
        PORTRAIT,
        LANDSCAPE
    }

    void computeMinimumSizes(@NonNull Point point);

    boolean forceDialogPresentationOfChildren();

    @Nullable
    Fragment getDrawerFragment(DrawerType drawerType);

    @Nullable
    NavigationBarDelegate getNavigationBarDelegate();

    float getRequestedMinimumHeightPercent();

    float getRequestedMinimumWidthPercent();

    @NonNull
    String getScreenName();

    ScreenOrientation getScreenOrientation();

    @Nullable
    String getStyleName();

    boolean isTabBarVisible();

    boolean onBackPressed();

    void onFragmentFocusChanged(boolean z10);

    void onNavigationElementsUpdated();

    boolean shouldClose();

    boolean showBackButtonInsteadOfLeftDrawerIcon();

    boolean showLeftBackButton();

    boolean useParentForDeepLink();
}
