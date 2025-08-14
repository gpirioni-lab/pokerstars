package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public final class zzbkn implements zzali {
    /* access modifiers changed from: private */
    public volatile zzbka zza;
    private final Context zzb;

    public zzbkn(Context context) {
        this.zzb = context;
    }

    static /* bridge */ /* synthetic */ void zzc(zzbkn zzbkn) {
        if (zzbkn.zza != null) {
            zzbkn.zza.disconnect();
            Binder.flushPendingCommands();
        }
    }

    @Nullable
    public final zzall zza(zzalp zzalp) throws zzaly {
        Parcelable.Creator<zzbkb> creator = zzbkb.CREATOR;
        Map zzl = zzalp.zzl();
        int size = zzl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i10 = 0;
        int i11 = 0;
        for (Map.Entry entry : zzl.entrySet()) {
            strArr[i11] = (String) entry.getKey();
            strArr2[i11] = (String) entry.getValue();
            i11++;
        }
        zzbkb zzbkb = new zzbkb(zzalp.zzk(), strArr, strArr2);
        long elapsedRealtime = zzt.zzB().elapsedRealtime();
        try {
            zzcas zzcas = new zzcas();
            this.zza = new zzbka(this.zzb, zzt.zzt().zzb(), new zzbkl(this, zzcas), new zzbkm(this, zzcas));
            this.zza.checkAvailabilityAndConnect();
            zzbkj zzbkj = new zzbkj(this, zzbkb);
            zzfyo zzfyo = zzcan.zza;
            ListenableFuture zzo = zzfye.zzo(zzfye.zzn(zzcas, zzbkj, zzfyo), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzeo)).intValue(), TimeUnit.MILLISECONDS, zzcan.zzd);
            zzo.addListener(new zzbkk(this), zzfyo);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzo.get();
            long elapsedRealtime2 = zzt.zzB().elapsedRealtime() - elapsedRealtime;
            zze.zza("Http assets remote cache took " + elapsedRealtime2 + "ms");
            zzbkd zzbkd = (zzbkd) new zzbul(parcelFileDescriptor).zza(zzbkd.CREATOR);
            if (zzbkd == null) {
                return null;
            }
            if (zzbkd.zza) {
                throw new zzaly(zzbkd.zzb);
            } else if (zzbkd.zze.length != zzbkd.zzf.length) {
                return null;
            } else {
                HashMap hashMap = new HashMap();
                while (true) {
                    String[] strArr3 = zzbkd.zze;
                    if (i10 >= strArr3.length) {
                        return new zzall(zzbkd.zzc, zzbkd.zzd, (Map) hashMap, zzbkd.zzg, zzbkd.zzh);
                    }
                    hashMap.put(strArr3[i10], zzbkd.zzf[i10]);
                    i10++;
                }
            }
        } catch (InterruptedException | ExecutionException unused) {
            zze.zza("Http assets remote cache took " + (zzt.zzB().elapsedRealtime() - elapsedRealtime) + "ms");
            return null;
        } catch (Throwable th2) {
            zze.zza("Http assets remote cache took " + (zzt.zzB().elapsedRealtime() - elapsedRealtime) + "ms");
            throw th2;
        }
    }
}
