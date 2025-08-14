package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public final class zzbmw implements zzbln, zzbmv {
    private final zzbmv zza;
    private final HashSet zzb = new HashSet();

    public zzbmw(zzbmv zzbmv) {
        this.zza = zzbmv;
    }

    public final void zza(String str) {
        this.zza.zza(str);
    }

    public final /* synthetic */ void zzb(String str, String str2) {
        zzblm.zzc(this, str, str2);
    }

    public final void zzc() {
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            AbstractMap.SimpleEntry simpleEntry = (AbstractMap.SimpleEntry) it.next();
            zze.zza("Unregistering eventhandler: ".concat(String.valueOf(((zzbir) simpleEntry.getValue()).toString())));
            this.zza.zzr((String) simpleEntry.getKey(), (zzbir) simpleEntry.getValue());
        }
        this.zzb.clear();
    }

    public final /* synthetic */ void zzd(String str, Map map) {
        zzblm.zza(this, str, map);
    }

    public final /* synthetic */ void zze(String str, JSONObject jSONObject) {
        zzblm.zzb(this, str, jSONObject);
    }

    public final /* synthetic */ void zzl(String str, JSONObject jSONObject) {
        zzblm.zzd(this, str, jSONObject);
    }

    public final void zzq(String str, zzbir zzbir) {
        this.zza.zzq(str, zzbir);
        this.zzb.add(new AbstractMap.SimpleEntry(str, zzbir));
    }

    public final void zzr(String str, zzbir zzbir) {
        this.zza.zzr(str, zzbir);
        this.zzb.remove(new AbstractMap.SimpleEntry(str, zzbir));
    }
}
