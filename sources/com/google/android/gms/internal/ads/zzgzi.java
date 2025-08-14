package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.e;
import java.lang.ref.WeakReference;

public final class zzgzi extends e {
    private final WeakReference zza;

    public zzgzi(zzbcs zzbcs) {
        this.zza = new WeakReference(zzbcs);
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, c cVar) {
        zzbcs zzbcs = (zzbcs) this.zza.get();
        if (zzbcs != null) {
            zzbcs.zzc(cVar);
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzbcs zzbcs = (zzbcs) this.zza.get();
        if (zzbcs != null) {
            zzbcs.zzd();
        }
    }
}
