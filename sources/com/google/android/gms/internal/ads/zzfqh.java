package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

final class zzfqh implements ServiceConnection {
    final /* synthetic */ zzfqi zza;

    /* synthetic */ zzfqh(zzfqi zzfqi, zzfqg zzfqg) {
        this.zza = zzfqi;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.zza.zzc.zzc("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zzfqi zzfqi = this.zza;
        zzfqi.zzc().post(new zzfqe(this, iBinder));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        this.zza.zzc.zzc("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zzfqi zzfqi = this.zza;
        zzfqi.zzc().post(new zzfqf(this));
    }
}
