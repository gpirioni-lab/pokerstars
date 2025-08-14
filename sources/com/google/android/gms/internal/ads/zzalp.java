package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Collections;
import java.util.Map;

public abstract class zzalp implements Comparable {
    /* access modifiers changed from: private */
    public final zzama zza;
    private final int zzb;
    private final String zzc;
    private final int zzd;
    private final Object zze;
    @Nullable
    private final zzalt zzf;
    private Integer zzg;
    private zzals zzh;
    private boolean zzi;
    @Nullable
    private zzaky zzj;
    private zzalo zzk;
    private final zzald zzl;

    public zzalp(int i10, String str, @Nullable zzalt zzalt) {
        zzama zzama;
        Uri parse;
        String host;
        if (zzama.zza) {
            zzama = new zzama();
        } else {
            zzama = null;
        }
        this.zza = zzama;
        this.zze = new Object();
        int i11 = 0;
        this.zzi = false;
        this.zzj = null;
        this.zzb = i10;
        this.zzc = str;
        this.zzf = zzalt;
        this.zzl = new zzald();
        if (!(TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || (host = parse.getHost()) == null)) {
            i11 = host.hashCode();
        }
        this.zzd = i11;
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.zzg.intValue() - ((zzalp) obj).zzg.intValue();
    }

    public final String toString() {
        String valueOf = String.valueOf(Integer.toHexString(this.zzd));
        zzw();
        String str = this.zzc;
        Integer num = this.zzg;
        return "[ ] " + str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + "0x".concat(valueOf) + " NORMAL " + num;
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzl.zzb();
    }

    public final int zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzaky zzd() {
        return this.zzj;
    }

    public final zzalp zze(zzaky zzaky) {
        this.zzj = zzaky;
        return this;
    }

    public final zzalp zzf(zzals zzals) {
        this.zzh = zzals;
        return this;
    }

    public final zzalp zzg(int i10) {
        this.zzg = Integer.valueOf(i10);
        return this;
    }

    /* access modifiers changed from: protected */
    public abstract zzalv zzh(zzall zzall);

    public final String zzj() {
        String str = this.zzc;
        if (this.zzb == 0) {
            return str;
        }
        String num = Integer.toString(1);
        return num + "-" + str;
    }

    public final String zzk() {
        return this.zzc;
    }

    public Map zzl() throws zzakx {
        return Collections.emptyMap();
    }

    public final void zzm(String str) {
        if (zzama.zza) {
            this.zza.zza(str, Thread.currentThread().getId());
        }
    }

    public final void zzn(zzaly zzaly) {
        zzalt zzalt;
        synchronized (this.zze) {
            zzalt = this.zzf;
        }
        zzalt.zza(zzaly);
    }

    /* access modifiers changed from: protected */
    public abstract void zzo(Object obj);

    /* access modifiers changed from: package-private */
    public final void zzp(String str) {
        zzals zzals = this.zzh;
        if (zzals != null) {
            zzals.zzb(this);
        }
        if (zzama.zza) {
            long id2 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new zzaln(this, str, id2));
                return;
            }
            this.zza.zza(str, id2);
            this.zza.zzb(toString());
        }
    }

    public final void zzq() {
        synchronized (this.zze) {
            this.zzi = true;
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzr() {
        zzalo zzalo;
        synchronized (this.zze) {
            zzalo = this.zzk;
        }
        if (zzalo != null) {
            zzalo.zza(this);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzs(zzalv zzalv) {
        zzalo zzalo;
        synchronized (this.zze) {
            zzalo = this.zzk;
        }
        if (zzalo != null) {
            zzalo.zzb(this, zzalv);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzt(int i10) {
        zzals zzals = this.zzh;
        if (zzals != null) {
            zzals.zzc(this, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzu(zzalo zzalo) {
        synchronized (this.zze) {
            this.zzk = zzalo;
        }
    }

    public final boolean zzv() {
        boolean z10;
        synchronized (this.zze) {
            z10 = this.zzi;
        }
        return z10;
    }

    public final boolean zzw() {
        synchronized (this.zze) {
        }
        return false;
    }

    public byte[] zzx() throws zzakx {
        return null;
    }

    public final zzald zzy() {
        return this.zzl;
    }
}
