package com.geocomply.internal;

import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.getCode;

public final class Resources$9165$4 extends ConnectivityManager.NetworkCallback {
    private /* synthetic */ CollectOtherDataWorker valueOf$4ed93f8f;

    public Resources$9165$4(CollectOtherDataWorker collectOtherDataWorker) {
        this.valueOf$4ed93f8f = collectOtherDataWorker;
    }

    public final void onAvailable(@NonNull Network network) {
        super.onAvailable(network);
        new CollectNetStatsWorker$1595$BuildConfig(this.valueOf$4ed93f8f).values((Params[]) new Network[]{network});
    }

    public final void onUnavailable() {
        Throwable cause;
        super.onUnavailable();
        try {
            ((Class) getCode.CancelReason((KeyEvent.getMaxKeyCode() >> 16) + 37, KeyEvent.normalizeMetaState(0) + 10948, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 29030))).getDeclaredMethod("getCode", (Class[]) null).invoke(this.valueOf$4ed93f8f, (Object[]) null);
            try {
                ((Class) getCode.CancelReason(38 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 10948, (char) (View.MeasureSpec.getMode(0) + 29030))).getMethod("fromCode", (Class[]) null).invoke(this.valueOf$4ed93f8f, (Object[]) null);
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
