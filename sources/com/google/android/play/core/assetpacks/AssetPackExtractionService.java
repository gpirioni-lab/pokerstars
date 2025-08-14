package com.google.android.play.core.assetpacks;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class AssetPackExtractionService extends Service {
    zzb zza;

    public final IBinder onBind(Intent intent) {
        return this.zza;
    }

    public final void onCreate() {
        super.onCreate();
        zzd.zza(getApplicationContext()).zzb(this);
    }
}
