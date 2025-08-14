package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.b;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.e;
import androidx.browser.customtabs.f;
import java.util.List;

public final class zzbcs {
    @Nullable
    private f zza;
    @Nullable
    private c zzb;
    @Nullable
    private e zzc;
    @Nullable
    private zzbcq zzd;

    public static boolean zzg(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (!(queryIntentActivities == null || resolveActivity == null)) {
            for (int i10 = 0; i10 < queryIntentActivities.size(); i10++) {
                if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i10).activityInfo.name)) {
                    return resolveActivity.activityInfo.packageName.equals(zzgzh.zza(context));
                }
            }
        }
        return false;
    }

    @Nullable
    public final f zza() {
        c cVar = this.zzb;
        if (cVar == null) {
            this.zza = null;
        } else if (this.zza == null) {
            this.zza = cVar.c((b) null);
        }
        return this.zza;
    }

    public final void zzb(Activity activity) {
        String zza2;
        if (this.zzb == null && (zza2 = zzgzh.zza(activity)) != null) {
            zzgzi zzgzi = new zzgzi(this);
            this.zzc = zzgzi;
            c.a(activity, zza2, zzgzi);
        }
    }

    public final void zzc(c cVar) {
        this.zzb = cVar;
        cVar.e(0);
        zzbcq zzbcq = this.zzd;
        if (zzbcq != null) {
            zzbcq.zza();
        }
    }

    public final void zzd() {
        this.zzb = null;
        this.zza = null;
    }

    public final void zze(zzbcq zzbcq) {
        this.zzd = zzbcq;
    }

    public final void zzf(Activity activity) {
        e eVar = this.zzc;
        if (eVar != null) {
            activity.unbindService(eVar);
            this.zzb = null;
            this.zza = null;
            this.zzc = null;
        }
    }
}
