package com.pokerstars.mpbba.impl.activities;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.utils.ViewUtils;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils;

public class DialogActivityImpl extends BaseActivityImpl {
    public static final float DEFAULT_HEIGHT = 0.6f;
    public static final float DEFAULT_WIDTH = 0.8f;
    public static final float FULL = 1.0f;
    public static final float HALF = 0.5f;
    public static final float MIN_CONTENT_HEIGHT_THRESHOLD = 0.4f;
    public static final float REDUCED_PADDING_COEFFICIENT = 0.6f;
    public static boolean isTopPaddingHandled = false;
    private Rect dialogBounds = null;
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new k(this);

    public static class DialogSize {
        public float anchor;
        public float height;
        public float width;
    }

    private int handleTopPaddingIfNecessary(int i10, int i11) {
        int identifier;
        if (!isStatusBarVisible()) {
            return 0;
        }
        if (!PlatformApplicationImpl.navigator().getEnableTopPaddingHandling() || !getLifecycle().b().isAtLeast(m.b.STARTED) || i10 != 0 || (identifier = getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
            return i11;
        }
        return getResources().getDimensionPixelSize(identifier);
    }

    private boolean isStatusBarVisible() {
        Rect rect = new Rect();
        Window window = getWindow();
        if (window == null) {
            return true;
        }
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        if (rect.top != 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void setDialogPadding() {
        float f10;
        float f11;
        float f12;
        Bundle extras = getIntent().getExtras();
        Point screenSize = DisplayUtils.getScreenSize(this);
        if (forceFullScreenPresentation()) {
            f12 = 1.0f;
            f11 = 0.0f;
            f10 = 1.0f;
        } else {
            DialogSize dialogSize = new DialogSize();
            String styleName = NavigatorBundleUtils.getStyleName(extras);
            if (styleName != null) {
                StyleManager.applyStyle((StyleManager.Style) null, StyleManager.buildPath(styleName, StyleConstants.StyleNames.DIALOG), dialogSize, this);
            }
            f12 = dialogSize.width / ((float) screenSize.x);
            f10 = dialogSize.height / ((float) screenSize.y);
            f11 = dialogSize.anchor;
        }
        int measuredWidth = this.baseView.getMeasuredWidth();
        int measuredHeight = this.baseView.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            measuredWidth = screenSize.x;
            measuredHeight = screenSize.y;
        }
        screenSize.x = measuredWidth;
        screenSize.y = measuredHeight;
        computeFragmentMinimumSizes(screenSize);
        float fragmentRequestedMinWidthPercent = getFragmentRequestedMinWidthPercent();
        if (fragmentRequestedMinWidthPercent > 0.0f) {
            f12 = fragmentRequestedMinWidthPercent;
        }
        float fragmentRequestedMinHeightPercent = getFragmentRequestedMinHeightPercent();
        if (fragmentRequestedMinHeightPercent > 0.0f) {
            f10 = fragmentRequestedMinHeightPercent;
        }
        int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i10 != 0) {
            if (f12 <= 0.0f) {
                f12 = getDefaultWidth();
            }
            if (f10 <= 0.0f) {
                f10 = getDefaultHeight();
            }
        }
        int[] locationInWindow = getLocationInWindow();
        int handleTopPaddingIfNecessary = handleTopPaddingIfNecessary(locationInWindow[1], 0);
        if (handleTopPaddingIfNecessary > 0 && f12 == 0.0f && f10 == 0.0f) {
            isTopPaddingHandled = true;
            f12 = 1.0f;
            f10 = 1.0f;
        }
        if (f12 > 0.0f && f10 > 0.0f) {
            float f13 = (1.0f - f12) * ((float) measuredWidth);
            float f14 = (float) measuredHeight;
            float f15 = (1.0f - f10) * f14;
            if (i10 <= 0) {
                if (f11 < 0.0f) {
                    f11 += 1.0f;
                } else {
                    f11 = 0.5f;
                }
            }
            if ((f14 - f15) / ((float) screenSize.y) < 0.4f) {
                f15 = f14 * 0.6f;
            }
            int round = Math.round(f13 * 0.5f);
            int round2 = Math.round(f15 * f11);
            int round3 = Math.round(f15 * (1.0f - f11));
            int max = Math.max(round2, handleTopPaddingIfNecessary);
            int i11 = locationInWindow[0];
            int i12 = locationInWindow[1];
            Rect rect = new Rect(i11 + round, i12 + max, (i11 + measuredWidth) - round, (i12 + measuredHeight) - round3);
            if (!rect.equals(this.dialogBounds)) {
                this.dialogBounds = rect;
                this.baseView.setPadding(round, max, round, round3);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void computeFragmentMinimumSizes(@NonNull Point point) {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof FragmentDelegate) {
            ((FragmentDelegate) currentFragment).computeMinimumSizes(point);
        }
    }

    /* access modifiers changed from: protected */
    public boolean forceFullScreenPresentation() {
        return false;
    }

    /* access modifiers changed from: protected */
    public int getContentViewLayoutResId() {
        return R.layout.dialog_activity_main_layout;
    }

    /* access modifiers changed from: protected */
    public float getDefaultHeight() {
        return 0.6f;
    }

    /* access modifiers changed from: protected */
    public float getDefaultWidth() {
        return 0.8f;
    }

    /* access modifiers changed from: protected */
    public float getFragmentRequestedMinHeightPercent() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof FragmentDelegate) {
            return ((FragmentDelegate) currentFragment).getRequestedMinimumHeightPercent();
        }
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    public float getFragmentRequestedMinWidthPercent() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof FragmentDelegate) {
            return ((FragmentDelegate) currentFragment).getRequestedMinimumWidthPercent();
        }
        return 0.0f;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (!isFinishing()) {
                setDialogPadding();
                ViewUtils.safeAddOnGlobalLayoutListener(this.baseView, this.onGlobalLayoutListener);
            }
        } catch (Throwable th2) {
            reportExceptionAndRestart("onCreate() failed", th2);
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        try {
            ViewUtils.safeRemoveOnGlobalLayoutListener(this.baseView, this.onGlobalLayoutListener);
        } catch (Throwable th2) {
            reportExceptionAndRestart("onCreate() failed", th2);
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        isTopPaddingHandled = false;
    }

    /* access modifiers changed from: protected */
    public void updateActivitySize() {
        super.updateActivitySize();
        setDialogPadding();
    }
}
