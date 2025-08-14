package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public final class zzbbk {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();

    public final List zza() {
        ArrayList arrayList = new ArrayList();
        for (zzbbj zzb2 : this.zzb) {
            String str = (String) zzba.zzc().zzb(zzb2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(zzbbv.zza());
        return arrayList;
    }

    public final List zzb() {
        List zza2 = zza();
        for (zzbbj zzb2 : this.zzc) {
            String str = (String) zzba.zzc().zzb(zzb2);
            if (!TextUtils.isEmpty(str)) {
                zza2.add(str);
            }
        }
        zza2.addAll(zzbbv.zzb());
        return zza2;
    }

    public final void zzc(zzbbj zzbbj) {
        this.zzb.add(zzbbj);
    }

    public final void zzd(zzbbj zzbbj) {
        this.zza.add(zzbbj);
    }

    public final void zze(SharedPreferences.Editor editor, int i10, JSONObject jSONObject) {
        for (zzbbj zzbbj : this.zza) {
            if (zzbbj.zze() == 1) {
                zzbbj.zzd(editor, zzbbj.zza(jSONObject));
            }
        }
        if (jSONObject != null) {
            editor.putString("flag_configuration", jSONObject.toString());
        } else {
            zzcaa.zzg("Flag Json is null.");
        }
    }
}
