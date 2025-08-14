package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.FirebasePerformance;
import java.util.HashMap;
import java.util.Map;

public final class zzpd extends zzjy {
    private static final zzsx zza = zzsx.zzj(FirebasePerformance.HttpMethod.GET, FirebasePerformance.HttpMethod.HEAD, FirebasePerformance.HttpMethod.POST, FirebasePerformance.HttpMethod.PUT);
    private final zzhc zzb;

    public zzpd(zzhc zzhc) {
        this.zzb = zzhc;
    }

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        HashMap hashMap;
        boolean z13;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrh);
        zzqz zzb2 = zzqzArr[0].zzb(ImagesContract.URL);
        Preconditions.checkArgument(zzb2 instanceof zzrk);
        String zzk = ((zzrk) zzb2).zzk();
        Object zzb3 = zzqzArr[0].zzb(FirebaseAnalytics.Param.METHOD);
        zzrd zzrd = zzrd.zze;
        if (zzb3 == zzrd) {
            zzb3 = new zzrk(FirebasePerformance.HttpMethod.GET);
        }
        Preconditions.checkArgument(zzb3 instanceof zzrk);
        String zzk2 = ((zzrk) zzb3).zzk();
        Preconditions.checkArgument(zza.contains(zzk2));
        zzqz zzb4 = zzqzArr[0].zzb("uniqueId");
        if (zzb4 == zzrd || zzb4 == zzrd.zzd || (zzb4 instanceof zzrk)) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        String str2 = null;
        if (zzb4 == zzrd || zzb4 == zzrd.zzd) {
            str = null;
        } else {
            str = ((zzrk) zzb4).zzk();
        }
        zzqz zzb5 = zzqzArr[0].zzb("headers");
        if (zzb5 == zzrd || (zzb5 instanceof zzrh)) {
            z12 = true;
        } else {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        HashMap hashMap2 = new HashMap();
        if (zzb5 == zzrd) {
            hashMap = null;
        } else {
            for (Map.Entry entry : ((zzrh) zzb5).zzi().entrySet()) {
                String str3 = (String) entry.getKey();
                zzqz zzqz = (zzqz) entry.getValue();
                if (!(zzqz instanceof zzrk)) {
                    zzho.zze(String.format("Ignore the non-string value of header key %s.", new Object[]{str3}));
                } else {
                    hashMap2.put(str3, ((zzrk) zzqz).zzk());
                }
            }
            hashMap = hashMap2;
        }
        zzqz zzb6 = zzqzArr[0].zzb("body");
        zzrd zzrd2 = zzrd.zze;
        if (zzb6 == zzrd2 || (zzb6 instanceof zzrk)) {
            z13 = true;
        } else {
            z13 = false;
        }
        Preconditions.checkArgument(z13);
        if (zzb6 != zzrd2) {
            str2 = ((zzrk) zzb6).zzk();
        }
        String str4 = str2;
        if ((zzk2.equals(FirebasePerformance.HttpMethod.GET) || zzk2.equals(FirebasePerformance.HttpMethod.HEAD)) && str4 != null) {
            zzho.zze(String.format("Body of %s hit will be ignored: %s.", new Object[]{zzk2, str4}));
        }
        this.zzb.zzb(zzk, zzk2, str, hashMap, str4);
        zzho.zzd(String.format("QueueRequest:\n  url = %s,\n  method = %s,\n  uniqueId = %s,\n  headers = %s,\n  body = %s", new Object[]{zzk, zzk2, str, hashMap, str4}));
        return zzrd2;
    }
}
