package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;

public abstract class zzcdu implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcdu(zzccj zzccj) {
        Context context = zzccj.getContext();
        this.zza = context;
        this.zzb = zzt.zzp().zzc(context, zzccj.zzn().zza);
        this.zzc = new WeakReference(zzccj);
    }

    static /* bridge */ /* synthetic */ void zze(zzcdu zzcdu, String str, Map map) {
        zzccj zzccj = (zzccj) zzcdu.zzc.get();
        if (zzccj != null) {
            zzccj.zzd("onPrecacheEvent", map);
        }
    }

    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String str, @Nullable String str2, String str3, @Nullable String str4) {
        zzbzt.zza.post(new zzcdt(this, str, str2, str3, str4));
    }

    /* access modifiers changed from: protected */
    public final void zzh(String str, String str2, int i10) {
        zzbzt.zza.post(new zzcdr(this, str, str2, i10));
    }

    public final void zzj(String str, String str2, long j10) {
        zzbzt.zza.post(new zzcds(this, str, str2, j10));
    }

    public final void zzn(String str, String str2, int i10, int i11, long j10, long j11, boolean z10, int i12, int i13) {
        zzbzt.zza.post(new zzcdq(this, str, str2, i10, i11, j10, j11, z10, i12, i13));
    }

    public final void zzo(String str, String str2, long j10, long j11, boolean z10, long j12, long j13, long j14, int i10, int i11) {
        Handler handler = zzbzt.zza;
        zzcdp zzcdp = r0;
        zzcdp zzcdp2 = new zzcdp(this, str, str2, j10, j11, j12, j13, j14, z10, i10, i11);
        handler.post(zzcdp);
    }

    /* access modifiers changed from: protected */
    public void zzp(int i10) {
    }

    /* access modifiers changed from: protected */
    public void zzq(int i10) {
    }

    /* access modifiers changed from: protected */
    public void zzr(int i10) {
    }

    /* access modifiers changed from: protected */
    public void zzs(int i10) {
    }

    public abstract boolean zzt(String str);

    public boolean zzu(String str, String[] strArr) {
        return zzt(str);
    }

    public boolean zzw(String str, String[] strArr, zzcdm zzcdm) {
        return zzt(str);
    }
}
