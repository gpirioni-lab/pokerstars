package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;

public final class zzbi {
    public static final zzn zza = zzbg.zza;
    private static final String zzk = Integer.toString(0, 36);
    private static final String zzl = Integer.toString(1, 36);
    private static final String zzm = Integer.toString(2, 36);
    private static final String zzn = Integer.toString(3, 36);
    private static final String zzo = Integer.toString(4, 36);
    private static final String zzp = Integer.toString(5, 36);
    private static final String zzq = Integer.toString(6, 36);
    public final Uri zzb;
    @Nullable
    public final String zzc = null;
    @Nullable
    public final zzbb zzd = null;
    @Nullable
    public final zzaq zze = null;
    public final List zzf;
    @Nullable
    public final String zzg;
    public final zzfud zzh;
    @Deprecated
    public final List zzi;
    @Nullable
    public final Object zzj;

    /* synthetic */ zzbi(Uri uri, String str, zzbb zzbb, zzaq zzaq, List list, String str2, zzfud zzfud, Object obj, zzbh zzbh) {
        this.zzb = uri;
        this.zzf = list;
        this.zzg = null;
        this.zzh = zzfud;
        zzfua zzfua = new zzfua();
        if (zzfud.size() <= 0) {
            this.zzi = zzfua.zzi();
            this.zzj = null;
            return;
        }
        zzbn zzbn = (zzbn) zzfud.get(0);
        throw null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbi)) {
            return false;
        }
        zzbi zzbi = (zzbi) obj;
        if (!this.zzb.equals(zzbi.zzb) || !zzfk.zzD((Object) null, (Object) null) || !zzfk.zzD((Object) null, (Object) null) || !zzfk.zzD((Object) null, (Object) null) || !this.zzf.equals(zzbi.zzf) || !zzfk.zzD((Object) null, (Object) null) || !this.zzh.equals(zzbi.zzh) || !zzfk.zzD((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.zzb.hashCode() * 923521) + this.zzf.hashCode()) * 961) + this.zzh.hashCode()) * 31;
    }
}
