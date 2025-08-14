package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zzcf;
import com.google.android.gms.ads.internal.client.zzfl;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.client.zzw;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzfby {
    /* access modifiers changed from: private */
    public zzl zza;
    /* access modifiers changed from: private */
    public zzq zzb;
    /* access modifiers changed from: private */
    public String zzc;
    /* access modifiers changed from: private */
    public zzfl zzd;
    /* access modifiers changed from: private */
    public boolean zze;
    /* access modifiers changed from: private */
    public ArrayList zzf;
    /* access modifiers changed from: private */
    public ArrayList zzg;
    /* access modifiers changed from: private */
    public zzbek zzh;
    /* access modifiers changed from: private */
    public zzw zzi;
    /* access modifiers changed from: private */
    public AdManagerAdViewOptions zzj;
    /* access modifiers changed from: private */
    public PublisherAdViewOptions zzk;
    /* access modifiers changed from: private */
    @Nullable
    public zzcb zzl;
    /* access modifiers changed from: private */
    public int zzm = 1;
    /* access modifiers changed from: private */
    public zzbla zzn;
    /* access modifiers changed from: private */
    public final zzfbl zzo = new zzfbl();
    /* access modifiers changed from: private */
    public boolean zzp = false;
    /* access modifiers changed from: private */
    @Nullable
    public zzekx zzq;
    /* access modifiers changed from: private */
    public boolean zzr = false;
    /* access modifiers changed from: private */
    public zzcf zzs;

    public final zzfby zzA(zzbek zzbek) {
        this.zzh = zzbek;
        return this;
    }

    public final zzfby zzB(ArrayList arrayList) {
        this.zzf = arrayList;
        return this;
    }

    public final zzfby zzC(ArrayList arrayList) {
        this.zzg = arrayList;
        return this;
    }

    public final zzfby zzD(PublisherAdViewOptions publisherAdViewOptions) {
        this.zzk = publisherAdViewOptions;
        if (publisherAdViewOptions != null) {
            this.zze = publisherAdViewOptions.zzc();
            this.zzl = publisherAdViewOptions.zza();
        }
        return this;
    }

    public final zzfby zzE(zzl zzl2) {
        this.zza = zzl2;
        return this;
    }

    public final zzfby zzF(zzfl zzfl) {
        this.zzd = zzfl;
        return this;
    }

    public final zzfca zzG() {
        Preconditions.checkNotNull(this.zzc, "ad unit must not be null");
        Preconditions.checkNotNull(this.zzb, "ad size must not be null");
        Preconditions.checkNotNull(this.zza, "ad request must not be null");
        return new zzfca(this, (zzfbz) null);
    }

    public final String zzI() {
        return this.zzc;
    }

    public final boolean zzO() {
        return this.zzp;
    }

    public final zzfby zzQ(zzcf zzcf) {
        this.zzs = zzcf;
        return this;
    }

    public final zzl zze() {
        return this.zza;
    }

    public final zzq zzg() {
        return this.zzb;
    }

    public final zzfbl zzo() {
        return this.zzo;
    }

    public final zzfby zzp(zzfca zzfca) {
        this.zzo.zza(zzfca.zzo.zza);
        this.zza = zzfca.zzd;
        this.zzb = zzfca.zze;
        this.zzs = zzfca.zzr;
        this.zzc = zzfca.zzf;
        this.zzd = zzfca.zza;
        this.zzf = zzfca.zzg;
        this.zzg = zzfca.zzh;
        this.zzh = zzfca.zzi;
        this.zzi = zzfca.zzj;
        zzq(zzfca.zzl);
        zzD(zzfca.zzm);
        this.zzp = zzfca.zzp;
        this.zzq = zzfca.zzc;
        this.zzr = zzfca.zzq;
        return this;
    }

    public final zzfby zzq(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.zzj = adManagerAdViewOptions;
        if (adManagerAdViewOptions != null) {
            this.zze = adManagerAdViewOptions.getManualImpressionsEnabled();
        }
        return this;
    }

    public final zzfby zzr(zzq zzq2) {
        this.zzb = zzq2;
        return this;
    }

    public final zzfby zzs(String str) {
        this.zzc = str;
        return this;
    }

    public final zzfby zzt(zzw zzw) {
        this.zzi = zzw;
        return this;
    }

    public final zzfby zzu(zzekx zzekx) {
        this.zzq = zzekx;
        return this;
    }

    public final zzfby zzv(zzbla zzbla) {
        this.zzn = zzbla;
        this.zzd = new zzfl(false, true, false);
        return this;
    }

    public final zzfby zzw(boolean z10) {
        this.zzp = z10;
        return this;
    }

    public final zzfby zzx(boolean z10) {
        this.zzr = true;
        return this;
    }

    public final zzfby zzy(boolean z10) {
        this.zze = z10;
        return this;
    }

    public final zzfby zzz(int i10) {
        this.zzm = i10;
        return this;
    }
}
