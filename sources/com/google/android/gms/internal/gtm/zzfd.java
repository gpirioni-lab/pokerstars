package com.google.android.gms.internal.gtm;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

public final class zzfd extends zzbu {
    private static zzfd zza;

    public zzfd(zzbx zzbx) {
        super(zzbx);
    }

    public static zzfd zza() {
        return zza;
    }

    @VisibleForTesting
    protected static final String zzf(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf((long) ((Integer) obj).intValue());
        }
        String str = "-";
        if (obj instanceof Long) {
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l10.longValue()));
            StringBuilder sb2 = new StringBuilder();
            if (charAt != '-') {
                str = "";
            }
            sb2.append(str);
            sb2.append(Math.round(Math.pow(10.0d, (double) (valueOf.length() - 1))));
            sb2.append("...");
            sb2.append(str);
            sb2.append(Math.round(Math.pow(10.0d, (double) valueOf.length()) - 4.0d));
            return sb2.toString();
        } else if (obj instanceof Boolean) {
            return obj.toString();
        } else {
            if (obj instanceof Throwable) {
                return obj.getClass().getCanonicalName();
            }
            return str;
        }
    }

    public final void zzb(zzez zzez, String str) {
        String str2;
        if (zzez != null) {
            str2 = zzez.toString();
        } else {
            str2 = "no hit data";
        }
        zzR("Discarding hit. ".concat(str), str2);
    }

    public final void zzc(Map map, String str) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append((String) entry.getKey());
            sb2.append('=');
            sb2.append((String) entry.getValue());
        }
        zzR("Discarding hit. ".concat(str), sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        synchronized (zzfd.class) {
            zza = this;
        }
    }

    public final synchronized void zze(int i10, String str, Object obj, Object obj2, Object obj3) {
        char c10;
        Preconditions.checkNotNull(str);
        if (zzw().zzb()) {
            zzw();
            c10 = 'C';
        } else {
            zzw();
            c10 = 'c';
        }
        String str2 = "3" + "01VDIWEA?".charAt(i10) + c10 + zzbv.zza + ":" + zzbt.zzD(str, zzf(obj), zzf(obj2), zzf(obj3));
        if (str2.length() > 1024) {
            str2 = str2.substring(0, 1024);
        }
        zzfj zzp = zzt().zzp();
        if (zzp != null) {
            zzp.zze().zzc(str2);
        }
    }
}
