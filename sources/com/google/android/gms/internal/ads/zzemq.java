package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.common.internal.Preconditions;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import java.util.ArrayList;

public final class zzemq implements zzesi {
    public final zzq zza;
    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;
    @Nullable
    public final String zzh;
    public final boolean zzi;

    public zzemq(zzq zzq, @Nullable String str, boolean z10, String str2, float f10, int i10, int i11, @Nullable String str3, boolean z11) {
        Preconditions.checkNotNull(zzq, "the adSize must not be null");
        this.zza = zzq;
        this.zzb = str;
        this.zzc = z10;
        this.zzd = str2;
        this.zze = f10;
        this.zzf = i10;
        this.zzg = i11;
        this.zzh = str3;
        this.zzi = z11;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        boolean z10;
        boolean z11;
        Bundle bundle = (Bundle) obj;
        if (this.zza.zze == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzfcm.zzf(bundle, "smart_w", OTBannerHeightRatio.FULL, z10);
        if (this.zza.zzb == -2) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzfcm.zzf(bundle, "smart_h", TtmlNode.TEXT_EMPHASIS_AUTO, z11);
        zzfcm.zzg(bundle, "ene", true, this.zza.zzj);
        zzfcm.zzf(bundle, "rafmt", "102", this.zza.zzm);
        zzfcm.zzf(bundle, "rafmt", "103", this.zza.zzn);
        zzfcm.zzf(bundle, "rafmt", "105", this.zza.zzo);
        zzfcm.zzg(bundle, "inline_adaptive_slot", true, this.zzi);
        zzfcm.zzg(bundle, "interscroller_slot", true, this.zza.zzo);
        zzfcm.zzc(bundle, "format", this.zzb);
        zzfcm.zzf(bundle, "fluid", "height", this.zzc);
        String str = this.zzd;
        zzfcm.zzf(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt("sh", this.zzg);
        String str2 = this.zzh;
        zzfcm.zzf(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        ArrayList arrayList = new ArrayList();
        zzq[] zzqArr = this.zza.zzg;
        if (zzqArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", this.zza.zzb);
            bundle2.putInt("width", this.zza.zze);
            bundle2.putBoolean("is_fluid_height", this.zza.zzi);
            arrayList.add(bundle2);
        } else {
            for (zzq zzq : zzqArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzq.zzi);
                bundle3.putInt("height", zzq.zzb);
                bundle3.putInt("width", zzq.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
