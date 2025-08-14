package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;

public final class zzes {
    private static final Object zza = new Object();
    private static final zzer zzb = zzer.zza;

    public static String zza(String str, @Nullable Throwable th2) {
        String str2;
        if (th2 != null) {
            synchronized (zza) {
                Throwable th3 = th2;
                while (true) {
                    if (th3 == null) {
                        str2 = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    } else if (th3 instanceof UnknownHostException) {
                        str2 = "UnknownHostException (no network)";
                        break;
                    } else {
                        th3 = th3.getCause();
                    }
                }
            }
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String replace = str2.replace("\n", "\n  ");
        return str + "\n  " + replace + "\n";
    }

    public static void zzb(String str, String str2) {
        synchronized (zza) {
            Log.d(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzc(String str, String str2) {
        synchronized (zza) {
            Log.e(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzd(String str, String str2, @Nullable Throwable th2) {
        synchronized (zza) {
            Log.e(str, zza(str2, th2));
        }
    }

    public static void zze(String str, String str2) {
        synchronized (zza) {
            Log.i(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzf(String str, String str2) {
        synchronized (zza) {
            Log.w(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzg(String str, String str2, @Nullable Throwable th2) {
        synchronized (zza) {
            Log.w(str, zza(str2, th2));
        }
    }
}
