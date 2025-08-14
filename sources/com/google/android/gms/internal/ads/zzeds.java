package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzu;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

public final class zzeds {
    private final List zza = Collections.synchronizedList(new ArrayList());
    private final Map zzb = Collections.synchronizedMap(new HashMap());
    private final String zzc;
    private zzfbi zzd = null;
    private zzfbe zze = null;
    private zzu zzf = null;

    public zzeds(String str) {
        this.zzc = str;
    }

    private final synchronized void zzi(zzfbe zzfbe, int i10) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            str = zzfbe.zzaq;
        } else {
            str = zzfbe.zzx;
        }
        if (!this.zzb.containsKey(str)) {
            Bundle bundle = new Bundle();
            Iterator<String> keys = zzfbe.zzw.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    bundle.putString(next, zzfbe.zzw.getString(next));
                } catch (JSONException unused) {
                }
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgG)).booleanValue()) {
                str5 = zzfbe.zzG;
                str4 = zzfbe.zzH;
                str3 = zzfbe.zzI;
                str2 = zzfbe.zzJ;
            } else {
                str5 = "";
                str4 = "";
                str3 = "";
                str2 = "";
            }
            zzu zzu = new zzu(zzfbe.zzF, 0, (zze) null, bundle, str5, str4, str3, str2);
            try {
                this.zza.add(i10, zzu);
            } catch (IndexOutOfBoundsException e10) {
                zzt.zzo().zzu(e10, "AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation");
            }
            this.zzb.put(str, zzu);
        }
    }

    private final void zzj(zzfbe zzfbe, long j10, @Nullable zze zze2, boolean z10) {
        String str;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            str = zzfbe.zzaq;
        } else {
            str = zzfbe.zzx;
        }
        if (this.zzb.containsKey(str)) {
            if (this.zze == null) {
                this.zze = zzfbe;
            }
            zzu zzu = (zzu) this.zzb.get(str);
            zzu.zzb = j10;
            zzu.zzc = zze2;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgH)).booleanValue() && z10) {
                this.zzf = zzu;
            }
        }
    }

    @Nullable
    public final zzu zza() {
        return this.zzf;
    }

    public final zzcwb zzb() {
        return new zzcwb(this.zze, "", this, this.zzd, this.zzc);
    }

    public final List zzc() {
        return this.zza;
    }

    public final void zzd(zzfbe zzfbe) {
        zzi(zzfbe, this.zza.size());
    }

    public final void zze(zzfbe zzfbe, long j10, @Nullable zze zze2) {
        zzj(zzfbe, j10, zze2, false);
    }

    public final void zzf(zzfbe zzfbe, long j10, @Nullable zze zze2) {
        zzj(zzfbe, j10, (zze) null, true);
    }

    public final synchronized void zzg(String str, List list) {
        if (this.zzb.containsKey(str)) {
            int indexOf = this.zza.indexOf((zzu) this.zzb.get(str));
            try {
                this.zza.remove(indexOf);
            } catch (IndexOutOfBoundsException e10) {
                zzt.zzo().zzu(e10, "AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry");
            }
            this.zzb.remove(str);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzi((zzfbe) it.next(), indexOf);
                indexOf++;
            }
        }
    }

    public final void zzh(zzfbi zzfbi) {
        this.zzd = zzfbi;
    }
}
