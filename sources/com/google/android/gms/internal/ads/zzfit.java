package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

public final class zzfit extends zzfip {
    private static final Pattern zza = Pattern.compile("^[a-zA-Z0-9 ]+$");
    private final zzfir zzb;
    private final zzfiq zzc;
    private final List zzd = new ArrayList();
    private zzfkv zze;
    private zzfju zzf;
    private boolean zzg = false;
    private boolean zzh = false;
    private final String zzi;

    zzfit(zzfiq zzfiq, zzfir zzfir) {
        this.zzc = zzfiq;
        this.zzb = zzfir;
        this.zzi = UUID.randomUUID().toString();
        zzk((View) null);
        if (zzfir.zzd() == zzfis.HTML || zzfir.zzd() == zzfis.JAVASCRIPT) {
            this.zzf = new zzfjv(zzfir.zza());
        } else {
            this.zzf = new zzfjx(zzfir.zzi(), (String) null);
        }
        this.zzf.zzk();
        zzfjh.zza().zzd(this);
        zzfjn.zza().zzd(this.zzf.zza(), zzfiq.zzb());
    }

    private final void zzk(View view) {
        this.zze = new zzfkv(view);
    }

    public final void zzb(View view, zzfiw zzfiw, @Nullable String str) {
        zzfjk zzfjk;
        if (this.zzh) {
            return;
        }
        if (zza.matcher("Ad overlay").matches()) {
            Iterator it = this.zzd.iterator();
            while (true) {
                if (!it.hasNext()) {
                    zzfjk = null;
                    break;
                }
                zzfjk = (zzfjk) it.next();
                if (zzfjk.zzb().get() == view) {
                    break;
                }
            }
            if (zzfjk == null) {
                this.zzd.add(new zzfjk(view, zzfiw, "Ad overlay"));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    }

    public final void zzc() {
        if (!this.zzh) {
            this.zze.clear();
            if (!this.zzh) {
                this.zzd.clear();
            }
            this.zzh = true;
            zzfjn.zza().zzc(this.zzf.zza());
            zzfjh.zza().zze(this);
            this.zzf.zzc();
            this.zzf = null;
        }
    }

    public final void zzd(View view) {
        if (!this.zzh && zzf() != view) {
            zzk(view);
            this.zzf.zzb();
            Collection<zzfit> zzc2 = zzfjh.zza().zzc();
            if (zzc2 != null && !zzc2.isEmpty()) {
                for (zzfit zzfit : zzc2) {
                    if (zzfit != this && zzfit.zzf() == view) {
                        zzfit.zze.clear();
                    }
                }
            }
        }
    }

    public final void zze() {
        if (!this.zzg) {
            this.zzg = true;
            zzfjh.zza().zzf(this);
            this.zzf.zzi(zzfjo.zzb().zza());
            this.zzf.zze(zzfjf.zza().zzb());
            this.zzf.zzg(this, this.zzb);
        }
    }

    public final View zzf() {
        return (View) this.zze.get();
    }

    public final zzfju zzg() {
        return this.zzf;
    }

    public final String zzh() {
        return this.zzi;
    }

    public final List zzi() {
        return this.zzd;
    }

    public final boolean zzj() {
        return this.zzg && !this.zzh;
    }
}
