package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public final class zzfnz extends zzfnn {
    private zzfry<Integer> zza;
    private zzfry<Integer> zzb;
    @Nullable
    private zzfny zzc;
    @Nullable
    private HttpURLConnection zzd;

    zzfnz() {
        this(zzfnw.zza, zzfnx.zza, (zzfny) null);
    }

    zzfnz(zzfry<Integer> zzfry, zzfry<Integer> zzfry2, @Nullable zzfny zzfny) {
        this.zza = zzfry;
        this.zzb = zzfry2;
        this.zzc = zzfny;
    }

    static /* synthetic */ Integer zzf() {
        return -1;
    }

    static /* synthetic */ Integer zzg() {
        return -1;
    }

    public static void zzs(@Nullable HttpURLConnection httpURLConnection) {
        zzfno.zza();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public void close() {
        zzs(this.zzd);
    }

    public HttpURLConnection zzm() throws IOException {
        zzfno.zzb(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfny zzfny = this.zzc;
        zzfny.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzfny.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public HttpURLConnection zzn(zzfny zzfny, int i10, int i11) throws IOException {
        this.zza = new zzfnp(i10);
        this.zzb = new zzfnq(i11);
        this.zzc = zzfny;
        return zzm();
    }

    @RequiresApi
    public HttpURLConnection zzo(@NonNull Network network, @NonNull URL url, int i10, int i11) throws IOException {
        this.zza = new zzfnr(i10);
        this.zzb = new zzfns(i11);
        this.zzc = new zzfnt(network, url);
        return zzm();
    }

    public URLConnection zzr(@NonNull URL url, int i10) throws IOException {
        this.zza = new zzfnu(i10);
        this.zzc = new zzfnv(url);
        return zzm();
    }
}
