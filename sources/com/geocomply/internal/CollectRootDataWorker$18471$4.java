package com.geocomply.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.geocomply.client.getCode;

public final class CollectRootDataWorker$18471$4 extends ConnectivityManager.NetworkCallback {
    private /* synthetic */ CollectOtherDataWorker CancelReason$50ca43da;

    public CollectRootDataWorker$18471$4(CollectOtherDataWorker collectOtherDataWorker) {
        this.CancelReason$50ca43da = collectOtherDataWorker;
    }

    public final void onAvailable(@NonNull Network network) {
        Throwable cause;
        super.onAvailable(network);
        try {
            if (((Class) getCode.CancelReason(AndroidCharacter.getMirror('0') + 2, Gravity.getAbsoluteGravity(0, 0) + 10898, (char) Color.green(0))).getDeclaredMethod("BuildConfig", new Class[]{(Class) getCode.CancelReason(51 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), 10898 - TextUtils.indexOf("", "", 0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))}).invoke((Object) null, new Object[]{this.CancelReason$50ca43da}) != null) {
                try {
                    if (((Class) getCode.CancelReason((KeyEvent.getMaxKeyCode() >> 16) + 50, (ViewConfiguration.getTapTimeout() >> 16) + 10898, (char) (ViewConfiguration.getLongPressTimeout() >> 16))).getDeclaredMethod("CancelReason", new Class[]{(Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 50, 10897 - ImageFormat.getBitsPerPixel(0), (char) (-1 - Process.getGidForName("")))}).invoke((Object) null, new Object[]{this.CancelReason$50ca43da}) != null) {
                        try {
                            try {
                                ((Handler) ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 50, 10898 - TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8))).getMethod("BuildConfig", new Class[]{(Class) getCode.CancelReason((ViewConfiguration.getTapTimeout() >> 16) + 50, TextUtils.getOffsetAfter("", 0) + 10898, (char) (TextUtils.indexOf("", '0', 0, 0) + 1))}).invoke((Object) null, new Object[]{this.CancelReason$50ca43da})).removeCallbacks((Runnable) ((Class) getCode.CancelReason(50 - Color.argb(0, 0, 0, 0), 10898 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16))).getMethod("CancelReason", new Class[]{(Class) getCode.CancelReason(TextUtils.indexOf("", "", 0) + 50, TextUtils.lastIndexOf("", '0', 0, 0) + 10899, (char) Color.argb(0, 0, 0, 0))}).invoke((Object) null, new Object[]{this.CancelReason$50ca43da}));
                            } catch (Throwable th2) {
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } finally {
                            cause = th2.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                        }
                    }
                } finally {
                    Throwable cause2 = th.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                }
            }
            new CollectNetStatsWorker$1595$BuildConfig(this.CancelReason$50ca43da).values((Params[]) new Network[]{network});
        } finally {
            Throwable cause3 = th.getCause();
            if (cause3 != null) {
                throw cause3;
            }
        }
    }

    public final void onUnavailable() {
        Throwable cause;
        super.onUnavailable();
        try {
            ((Class) getCode.CancelReason(Gravity.getAbsoluteGravity(0, 0) + 50, 10898 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1))).getMethod("getCode", (Class[]) null).invoke(this.CancelReason$50ca43da, (Object[]) null);
            try {
                ((Class) getCode.CancelReason(50 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 10897, (char) TextUtils.getOffsetBefore("", 0))).getMethod("fromCode", (Class[]) null).invoke(this.CancelReason$50ca43da, (Object[]) null);
            } catch (Throwable th2) {
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }
}
