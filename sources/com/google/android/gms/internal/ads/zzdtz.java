package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public final class zzdtz {
    private final zzdtj zza;
    private final zzdoz zzb;
    private final Object zzc = new Object();
    private final List zzd;
    private boolean zze;

    zzdtz(zzdtj zzdtj, zzdoz zzdoz) {
        this.zza = zzdtj;
        this.zzb = zzdoz;
        this.zzd = new ArrayList();
    }

    /* access modifiers changed from: private */
    public final void zzd(List list) {
        String str;
        boolean z10;
        synchronized (this.zzc) {
            if (!this.zze) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbko zzbko = (zzbko) it.next();
                    if (((Boolean) zzba.zzc().zzb(zzbbr.zziV)).booleanValue()) {
                        zzdoy zza2 = this.zzb.zza(zzbko.zza);
                        if (zza2 != null) {
                            zzbqq zzbqq = zza2.zzc;
                            if (zzbqq != null) {
                                str = zzbqq.toString();
                            }
                        }
                        str = "";
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    if (((Boolean) zzba.zzc().zzb(zzbbr.zziW)).booleanValue()) {
                        zzdoy zza3 = this.zzb.zza(zzbko.zza);
                        if (zza3 != null) {
                            if (zza3.zzd) {
                                z10 = true;
                                List list2 = this.zzd;
                                String str3 = zzbko.zza;
                                String zzc2 = this.zzb.zzc(str3);
                                boolean z11 = zzbko.zzb;
                                list2.add(new zzdty(str3, str2, zzc2, z11 ? 1 : 0, zzbko.zzd, zzbko.zzc, z10));
                            }
                        }
                    }
                    z10 = false;
                    List list22 = this.zzd;
                    String str32 = zzbko.zza;
                    String zzc22 = this.zzb.zzc(str32);
                    boolean z112 = zzbko.zzb;
                    list22.add(new zzdty(str32, str2, zzc22, z112 ? 1 : 0, zzbko.zzd, zzbko.zzc, z10));
                }
                this.zze = true;
            }
        }
    }

    public final JSONArray zza() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            if (!this.zze) {
                if (this.zza.zzt()) {
                    zzd(this.zza.zzg());
                } else {
                    zzc();
                    return jSONArray;
                }
            }
            for (zzdty zza2 : this.zzd) {
                jSONArray.put(zza2.zza());
            }
            return jSONArray;
        }
    }

    public final void zzc() {
        this.zza.zzs(new zzdtx(this));
    }
}
