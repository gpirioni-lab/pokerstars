package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

public abstract class zzfkq extends AsyncTask {
    private zzfkr zza;
    protected final zzfki zzd;

    public zzfkq(zzfki zzfki) {
        this.zzd = zzfki;
    }

    /* access modifiers changed from: protected */
    /* renamed from: zza */
    public void onPostExecute(String str) {
        zzfkr zzfkr = this.zza;
        if (zzfkr != null) {
            zzfkr.zza(this);
        }
    }

    public final void zzb(zzfkr zzfkr) {
        this.zza = zzfkr;
    }
}
