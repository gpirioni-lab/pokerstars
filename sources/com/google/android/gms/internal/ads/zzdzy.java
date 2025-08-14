package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

public final class zzdzy extends zzbuc {
    private final Context zza;
    private final zzetx zzb;
    private final zzetv zzc;
    private final zzeag zzd;
    private final zzfyo zze;
    private final zzead zzf;
    private final zzbuz zzg;

    zzdzy(Context context, zzetx zzetx, zzetv zzetv, zzead zzead, zzeag zzeag, zzfyo zzfyo, zzbuz zzbuz) {
        this.zza = context;
        this.zzb = zzetx;
        this.zzc = zzetv;
        this.zzf = zzead;
        this.zzd = zzeag;
        this.zze = zzfyo;
        this.zzg = zzbuz;
    }

    private final void zzc(ListenableFuture listenableFuture, zzbug zzbug) {
        zzfye.zzr(zzfye.zzn(zzfxv.zzu(listenableFuture), new zzdzq(this), zzcan.zza), new zzdzx(this, zzbug), zzcan.zzf);
    }

    public final ListenableFuture zzb(zzbtv zzbtv, int i10) {
        ListenableFuture listenableFuture;
        String str = zzbtv.zza;
        int i11 = zzbtv.zzb;
        Bundle bundle = zzbtv.zzc;
        HashMap hashMap = new HashMap();
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                String string = bundle.getString(next);
                if (string != null) {
                    hashMap.put(next, string);
                }
            }
        }
        zzeaa zzeaa = new zzeaa(str, i11, hashMap, zzbtv.zzd, "", zzbtv.zze);
        zzetv zzetv = this.zzc;
        zzetv.zza(new zzevc(zzbtv));
        zzetw zzb2 = zzetv.zzb();
        if (zzeaa.zzf) {
            String str2 = zzbtv.zza;
            String str3 = (String) zzbdq.zzb.zze();
            if (!TextUtils.isEmpty(str3)) {
                String host = Uri.parse(str2).getHost();
                if (!TextUtils.isEmpty(host)) {
                    Iterator it = zzfrv.zzc(zzfqt.zzc(';')).zzd(str3).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (host.endsWith((String) it.next())) {
                                listenableFuture = zzfye.zzm(zzb2.zza().zza(new JSONObject()), new zzdzw(zzeaa), this.zze);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        listenableFuture = zzfye.zzh(zzeaa);
        zzfge zzb3 = zzb2.zzb();
        return zzfye.zzn(zzb3.zzb(zzffy.HTTP, listenableFuture).zze(new zzeac(this.zza, "", this.zzg, i10)).zza(), zzdzs.zza, this.zze);
    }

    public final void zze(zzbtv zzbtv, zzbug zzbug) {
        zzc(zzb(zzbtv, Binder.getCallingUid()), zzbug);
    }

    public final void zzf(zzbtr zzbtr, zzbug zzbug) {
        int callingUid = Binder.getCallingUid();
        zzetx zzetx = this.zzb;
        zzetx.zza(new zzetm(zzbtr, callingUid));
        zzety zzb2 = zzetx.zzb();
        zzfge zzb3 = zzb2.zzb();
        zzffj zza2 = zzb3.zzb(zzffy.GMS_SIGNALS, zzfye.zzi()).zzf(new zzdzv(zzb2)).zze(zzdzu.zza).zzf(zzdzt.zza).zza();
        zzc(zza2, zzbug);
        if (((Boolean) zzbdk.zzd.zze()).booleanValue()) {
            zzeag zzeag = this.zzd;
            zzeag.getClass();
            zza2.addListener(new zzdzr(zzeag), this.zze);
        }
    }
}
