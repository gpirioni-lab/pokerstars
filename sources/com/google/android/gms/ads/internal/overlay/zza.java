package com.google.android.gms.ads.internal.overlay;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzcaa;

public final class zza {
    public static final boolean zza(Context context, Intent intent, zzz zzz, @Nullable zzx zzx, boolean z10) {
        if (z10) {
            return zzc(context, intent.getData(), zzz, zzx);
        }
        try {
            String uri = intent.toURI();
            zze.zza("Launching an intent: " + uri);
            zzt.zzp();
            zzs.zzQ(context, intent);
            if (zzz != null) {
                zzz.zzg();
            }
            if (zzx != null) {
                zzx.zza(true);
            }
            return true;
        } catch (ActivityNotFoundException e10) {
            zzcaa.zzj(e10.getMessage());
            if (zzx != null) {
                zzx.zza(false);
            }
            return false;
        }
    }

    public static final boolean zzb(Context context, @Nullable zzc zzc, zzz zzz, @Nullable zzx zzx) {
        int i10 = 0;
        if (zzc == null) {
            zzcaa.zzj("No intent data for launcher overlay.");
            return false;
        }
        zzbbr.zza(context);
        Intent intent = zzc.zzh;
        if (intent != null) {
            return zza(context, intent, zzz, zzx, zzc.zzj);
        }
        Intent intent2 = new Intent();
        if (TextUtils.isEmpty(zzc.zzb)) {
            zzcaa.zzj("Open GMSG did not contain a URL.");
            return false;
        }
        if (!TextUtils.isEmpty(zzc.zzc)) {
            intent2.setDataAndType(Uri.parse(zzc.zzb), zzc.zzc);
        } else {
            intent2.setData(Uri.parse(zzc.zzb));
        }
        intent2.setAction("android.intent.action.VIEW");
        if (!TextUtils.isEmpty(zzc.zzd)) {
            intent2.setPackage(zzc.zzd);
        }
        if (!TextUtils.isEmpty(zzc.zze)) {
            String[] split = zzc.zze.split("/", 2);
            if (split.length < 2) {
                zzcaa.zzj("Could not parse component name from open GMSG: ".concat(String.valueOf(zzc.zze)));
                return false;
            }
            intent2.setClassName(split[0], split[1]);
        }
        String str = zzc.zzf;
        if (!TextUtils.isEmpty(str)) {
            try {
                i10 = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                zzcaa.zzj("Could not parse intent flags.");
            }
            intent2.addFlags(i10);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeq)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzep)).booleanValue()) {
                zzt.zzp();
                zzs.zzm(context, intent2);
            }
        }
        return zza(context, intent2, zzz, zzx, zzc.zzj);
    }

    private static final boolean zzc(Context context, Uri uri, zzz zzz, zzx zzx) {
        int i10;
        try {
            i10 = zzt.zzp().zzk(context, uri);
            if (zzz != null) {
                zzz.zzg();
            }
        } catch (ActivityNotFoundException e10) {
            zzcaa.zzj(e10.getMessage());
            i10 = 6;
        }
        if (zzx != null) {
            zzx.zzb(i10);
        }
        if (i10 != 5) {
            return false;
        }
        return true;
    }
}
