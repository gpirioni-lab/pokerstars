package com.pokerstars.mpbba.impl.utils;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;

public class NavigatorBundleUtils {
    private static final String NAVIGATOR_ANCHOR_Y = "NAVIGATOR_ANCHOR_Y";
    private static final String NAVIGATOR_HEIGHT = "NAVIGATOR_HEIGHT";
    private static final String NAVIGATOR_IS_CASCADED_DISMISS = "NAVIGATOR_IS_CASCADED_DISMISS";
    private static final String NAVIGATOR_ORIENTATION = "NAVIGATOR_ORIENTATION";
    private static final String NAVIGATOR_PARENT_TAG = "NAVIGATOR_PARENT_TAG";
    private static final String NAVIGATOR_RESET_ACTIVITIES = "NAVIGATOR_RESET_ACTIVITIES";
    private static final String NAVIGATOR_SCREEN_TYPE = "NAVIGATOR_SCREEN_TYPE";
    private static final String NAVIGATOR_STYLE_NAME_KEY = "NAVIGATOR_STYLE_NAME_KEY";
    private static final String NAVIGATOR_UPDATE_SCREEN_ACTION = "NAVIGATOR_UPDATE_SCREEN_ACTION";
    private static final String NAVIGATOR_USE_FORM_PRESENTATION = "NAVIGATOR_USE_FORM_PRESENTATION";
    private static final String NAVIGATOR_WIDTH = "NAVIGATOR_WIDTH";

    @NonNull
    public static Bundle getBundle(Bundle bundle) {
        return bundle == null ? new Bundle() : bundle;
    }

    public static FragmentDelegate.ScreenOrientation getOrientation(Bundle bundle) {
        return (FragmentDelegate.ScreenOrientation) BundleCompat.getSerializable(bundle, NAVIGATOR_ORIENTATION, FragmentDelegate.ScreenOrientation.class, FragmentDelegate.ScreenOrientation.DEFAULT);
    }

    public static String getParentFragmentTag(Bundle bundle) {
        return bundle.getString(NAVIGATOR_PARENT_TAG);
    }

    @NonNull
    public static ScreenType getScreenType(Bundle bundle) {
        return (ScreenType) BundleCompat.getSerializable(bundle, NAVIGATOR_SCREEN_TYPE, ScreenType.class, ScreenType.INVALID);
    }

    @Nullable
    public static String getStyleName(@Nullable Bundle bundle) {
        if (bundle != null) {
            return bundle.getString(NAVIGATOR_STYLE_NAME_KEY);
        }
        return null;
    }

    @NonNull
    public static NavigatorImpl.UpdateScreenAction getUpdateScreenAction(Bundle bundle) {
        return (NavigatorImpl.UpdateScreenAction) BundleCompat.getSerializable(bundle, NAVIGATOR_UPDATE_SCREEN_ACTION, NavigatorImpl.UpdateScreenAction.class, NavigatorImpl.UpdateScreenAction.NONE);
    }

    public static boolean getUseFormPresentation(Bundle bundle) {
        return bundle != null && bundle.getBoolean(NAVIGATOR_USE_FORM_PRESENTATION);
    }

    public static boolean hasResetActivities(Bundle bundle) {
        return bundle.getBoolean(NAVIGATOR_RESET_ACTIVITIES);
    }

    public static boolean isCascadedDismiss(Bundle bundle) {
        return bundle != null && bundle.getBoolean(NAVIGATOR_IS_CASCADED_DISMISS);
    }

    public static Bundle setCascadedDismiss(@Nullable Bundle bundle, boolean z10) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putBoolean(NAVIGATOR_IS_CASCADED_DISMISS, z10);
        return bundle2;
    }

    public static Bundle setOrientation(@Nullable Bundle bundle, FragmentDelegate.ScreenOrientation screenOrientation) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putSerializable(NAVIGATOR_ORIENTATION, screenOrientation);
        return bundle2;
    }

    public static Bundle setParentFragmentTag(@Nullable Bundle bundle, @Nullable String str) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putString(NAVIGATOR_PARENT_TAG, str);
        return bundle2;
    }

    public static Bundle setResetActivities(@Nullable Bundle bundle, boolean z10) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putBoolean(NAVIGATOR_RESET_ACTIVITIES, z10);
        return bundle2;
    }

    public static Bundle setScreenDataInfo(@Nullable Bundle bundle, @NonNull NavigatorUtils.ScreenData screenData) {
        Bundle bundle2 = getBundle(bundle);
        Fragment fragment = screenData.getFragment();
        bundle2.putSerializable(NAVIGATOR_SCREEN_TYPE, screenData.getType());
        if (fragment instanceof FragmentDelegate) {
            bundle2.putString(NAVIGATOR_STYLE_NAME_KEY, ((FragmentDelegate) fragment).getStyleName());
        }
        return bundle2;
    }

    public static Bundle setUpdateScreenAction(@Nullable Bundle bundle, NavigatorImpl.UpdateScreenAction updateScreenAction) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putSerializable(NAVIGATOR_UPDATE_SCREEN_ACTION, updateScreenAction);
        return bundle2;
    }

    @NonNull
    public static Bundle setUseFormPresentation(@Nullable Bundle bundle, boolean z10) {
        Bundle bundle2 = getBundle(bundle);
        bundle2.putBoolean(NAVIGATOR_USE_FORM_PRESENTATION, z10);
        return bundle2;
    }
}
