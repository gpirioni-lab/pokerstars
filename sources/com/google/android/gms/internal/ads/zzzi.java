package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.firebase.messaging.Constants;

@RequiresApi
final class zzzi implements DisplayManager.DisplayListener, zzzg {
    private final DisplayManager zza;
    @Nullable
    private zzze zzb;

    private zzzi(DisplayManager displayManager) {
        this.zza = displayManager;
    }

    @Nullable
    public static zzzg zzc(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        if (displayManager != null) {
            return new zzzi(displayManager);
        }
        return null;
    }

    private final Display zzd() {
        return this.zza.getDisplay(0);
    }

    public final void onDisplayAdded(int i10) {
    }

    public final void onDisplayChanged(int i10) {
        zzze zzze = this.zzb;
        if (zzze != null && i10 == 0) {
            zzzk.zzb(zzze.zza, zzd());
        }
    }

    public final void onDisplayRemoved(int i10) {
    }

    public final void zza() {
        this.zza.unregisterDisplayListener(this);
        this.zzb = null;
    }

    public final void zzb(zzze zzze) {
        this.zzb = zzze;
        this.zza.registerDisplayListener(this, zzfk.zzu((Handler.Callback) null));
        zzzk.zzb(zzze.zza, zzd());
    }
}
