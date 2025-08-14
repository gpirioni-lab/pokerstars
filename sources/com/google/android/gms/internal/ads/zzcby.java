package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

public final class zzcby {
    private final Context zza;
    private final zzccj zzb;
    private final ViewGroup zzc;
    private zzcbx zzd;

    public zzcby(Context context, ViewGroup viewGroup, zzcfi zzcfi) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = viewGroup;
        this.zzb = zzcfi;
        this.zzd = null;
    }

    public final zzcbx zza() {
        return this.zzd;
    }

    @Nullable
    public final Integer zzb() {
        zzcbx zzcbx = this.zzd;
        if (zzcbx != null) {
            return zzcbx.zzl();
        }
        return null;
    }

    public final void zzc(int i10, int i11, int i12, int i13) {
        Preconditions.checkMainThread("The underlay may only be modified from the UI thread.");
        zzcbx zzcbx = this.zzd;
        if (zzcbx != null) {
            zzcbx.zzF(i10, i11, i12, i13);
        }
    }

    public final void zzd(int i10, int i11, int i12, int i13, int i14, boolean z10, zzcci zzcci) {
        if (this.zzd == null) {
            zzbcb.zza(this.zzb.zzm().zza(), this.zzb.zzk(), "vpr2");
            Context context = this.zza;
            zzccj zzccj = this.zzb;
            zzcbx zzcbx = new zzcbx(context, zzccj, i14, z10, zzccj.zzm().zza(), zzcci);
            this.zzd = zzcbx;
            this.zzc.addView(zzcbx, 0, new ViewGroup.LayoutParams(-1, -1));
            int i15 = i10;
            int i16 = i11;
            int i17 = i12;
            int i18 = i13;
            this.zzd.zzF(i10, i11, i12, i13);
            this.zzb.zzz(false);
        }
    }

    public final void zze() {
        Preconditions.checkMainThread("onDestroy must be called from the UI thread.");
        zzcbx zzcbx = this.zzd;
        if (zzcbx != null) {
            zzcbx.zzo();
            this.zzc.removeView(this.zzd);
            this.zzd = null;
        }
    }

    public final void zzf() {
        Preconditions.checkMainThread("onPause must be called from the UI thread.");
        zzcbx zzcbx = this.zzd;
        if (zzcbx != null) {
            zzcbx.zzu();
        }
    }

    public final void zzg(int i10) {
        zzcbx zzcbx = this.zzd;
        if (zzcbx != null) {
            zzcbx.zzC(i10);
        }
    }
}
