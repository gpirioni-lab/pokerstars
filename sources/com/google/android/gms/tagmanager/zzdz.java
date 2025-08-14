package com.google.android.gms.tagmanager;

import android.net.Uri;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

@VisibleForTesting
@ShowFirstParty
final class zzdz {
    private static zzdz zza;
    private volatile String zzb = null;
    private volatile String zzc = null;
    private volatile String zzd = null;
    private volatile int zze = 1;

    zzdz() {
    }

    @ShowFirstParty
    static zzdz zza() {
        zzdz zzdz;
        synchronized (zzdz.class) {
            if (zza == null) {
                zza = new zzdz();
            }
            zzdz = zza;
        }
        return zzdz;
    }

    private static final String zzf(String str) {
        return str.split("&")[0].split("=")[1];
    }

    /* access modifiers changed from: package-private */
    public final String zzb() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final String zzc() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzd(Uri uri) {
        try {
            String decode = URLDecoder.decode(uri.toString(), WebComponentsConstants.UTF_8);
            if (decode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_auth=\\S+&gtm_preview=\\d+(&gtm_debug=x)?$")) {
                zzdg.zzb.zzd("Container preview url: ".concat(decode));
                if (decode.matches(".*?&gtm_debug=x$")) {
                    this.zze = 3;
                } else {
                    this.zze = 2;
                }
                this.zzd = uri.getQuery().replace("&gtm_debug=x", "");
                if (this.zze == 2 || this.zze == 3) {
                    this.zzc = "/r?".concat(String.valueOf(this.zzd));
                }
                this.zzb = zzf(this.zzd);
                return true;
            } else if (!decode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_preview=$")) {
                Log.w("GoogleTagManager", "Invalid preview uri: ".concat(decode));
                return false;
            } else if (!zzf(uri.getQuery()).equals(this.zzb)) {
                return false;
            } else {
                zzdg.zzb.zzd("Exit preview mode for container: ".concat(String.valueOf(this.zzb)));
                this.zze = 1;
                this.zzc = null;
                return true;
            }
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public final int zze() {
        return this.zze;
    }
}
