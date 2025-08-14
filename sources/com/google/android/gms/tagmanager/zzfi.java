package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Locale;

final class zzfi implements zzbj {
    private final String zza;
    private final Context zzb;
    private final zzfh zzc;
    private final zzfg zzd = new zzfg();

    @VisibleForTesting
    zzfi(Context context, zzfh zzfh) {
        this.zzb = context.getApplicationContext();
        this.zzc = zzfh;
        String str = Build.VERSION.RELEASE;
        Locale locale = Locale.getDefault();
        String str2 = null;
        if (!(locale == null || locale.getLanguage() == null || locale.getLanguage().length() == 0)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(locale.getLanguage().toLowerCase());
            if (!(locale.getCountry() == null || locale.getCountry().length() == 0)) {
                sb2.append("-");
                sb2.append(locale.getCountry().toLowerCase());
            }
            str2 = sb2.toString();
        }
        this.zza = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", new Object[]{"GoogleTagManager", "4.00", str, str2, Build.MODEL, Build.ID});
    }

    @VisibleForTesting
    static final URL zzc(zzbz zzbz) {
        try {
            return new URL(zzbz.zzc());
        } catch (MalformedURLException unused) {
            Log.e("GoogleTagManager", "Error trying to parse the GTM url.");
            return null;
        }
    }

    public final void zza(List list) {
        boolean z10;
        IOException e10;
        int min = Math.min(list.size(), 40);
        boolean z11 = true;
        for (int i10 = 0; i10 < min; i10++) {
            zzbz zzbz = (zzbz) list.get(i10);
            URL zzc2 = zzc(zzbz);
            if (zzc2 == null) {
                Log.w("GoogleTagManager", "No destination: discarding hit.");
                ((zzdt) this.zzc).zza.zzl(zzbz.zzb());
                long zzb2 = zzbz.zzb();
                zzdg.zzb.zzd("Permanent failure dispatching hitId: " + zzb2);
            } else {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) zzc2.openConnection();
                    InputStream inputStream = null;
                    if (z11) {
                        try {
                            Context context = this.zzb;
                            Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
                            intent.addCategory(context.getPackageName());
                            intent.putExtra(zzdj.zza, true);
                            context.sendBroadcast(intent);
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = true;
                        }
                    }
                    try {
                        httpURLConnection.setRequestProperty("User-Agent", this.zza);
                        int responseCode = httpURLConnection.getResponseCode();
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        if (responseCode != 200) {
                            Log.w("GoogleTagManager", "Bad response: " + responseCode);
                            this.zzc.zza(zzbz);
                        } else {
                            ((zzdt) this.zzc).zza.zzl(zzbz.zzb());
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e11) {
                                e10 = e11;
                                z10 = false;
                                Log.w("GoogleTagManager", "Exception sending hit: ".concat(e10.getClass().getSimpleName()));
                                Log.w("GoogleTagManager", e10.getMessage());
                                this.zzc.zza(zzbz);
                                z11 = z10;
                            }
                        }
                        httpURLConnection.disconnect();
                        z11 = false;
                    } catch (Throwable th3) {
                        th = th3;
                        z10 = false;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e12) {
                                e10 = e12;
                                Log.w("GoogleTagManager", "Exception sending hit: ".concat(e10.getClass().getSimpleName()));
                                Log.w("GoogleTagManager", e10.getMessage());
                                this.zzc.zza(zzbz);
                                z11 = z10;
                            }
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (IOException e13) {
                    z10 = z11;
                    e10 = e13;
                    Log.w("GoogleTagManager", "Exception sending hit: ".concat(e10.getClass().getSimpleName()));
                    Log.w("GoogleTagManager", e10.getMessage());
                    this.zzc.zza(zzbz);
                    z11 = z10;
                }
            }
        }
    }

    public final boolean zzb() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzb.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzdg.zzb.zzd("...no network connectivity");
        return false;
    }
}
