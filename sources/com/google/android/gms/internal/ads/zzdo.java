package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public final class zzdo {
    private final zzfud zza;
    private final List zzb = new ArrayList();
    private ByteBuffer[] zzc = new ByteBuffer[0];
    private zzdp zzd;
    private zzdp zze;
    private boolean zzf;

    public zzdo(zzfud zzfud) {
        this.zza = zzfud;
        zzdp zzdp = zzdp.zza;
        this.zzd = zzdp;
        this.zze = zzdp;
        this.zzf = false;
    }

    private final int zzi() {
        return this.zzc.length - 1;
    }

    private final void zzj(ByteBuffer byteBuffer) {
        boolean z10;
        ByteBuffer byteBuffer2;
        do {
            z10 = false;
            for (int i10 = 0; i10 <= zzi(); i10++) {
                if (!this.zzc[i10].hasRemaining()) {
                    zzdr zzdr = (zzdr) this.zzb.get(i10);
                    if (!zzdr.zzh()) {
                        if (i10 > 0) {
                            byteBuffer2 = this.zzc[i10 - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = zzdr.zza;
                        }
                        zzdr.zze(byteBuffer2);
                        this.zzc[i10] = zzdr.zzb();
                        boolean z11 = true;
                        if (((long) byteBuffer2.remaining()) - ((long) byteBuffer2.remaining()) <= 0 && !this.zzc[i10].hasRemaining()) {
                            z11 = false;
                        }
                        z10 |= z11;
                    } else if (!this.zzc[i10].hasRemaining() && i10 < zzi()) {
                        ((zzdr) this.zzb.get(i10 + 1)).zzd();
                    }
                }
            }
        } while (z10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdo)) {
            return false;
        }
        zzdo zzdo = (zzdo) obj;
        if (this.zza.size() != zzdo.zza.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.zza.size(); i10++) {
            if (this.zza.get(i10) != zzdo.zza.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final zzdp zza(zzdp zzdp) throws zzdq {
        if (!zzdp.equals(zzdp.zza)) {
            for (int i10 = 0; i10 < this.zza.size(); i10++) {
                zzdr zzdr = (zzdr) this.zza.get(i10);
                zzdp zza2 = zzdr.zza(zzdp);
                if (zzdr.zzg()) {
                    zzdy.zzf(!zza2.equals(zzdp.zza));
                    zzdp = zza2;
                }
            }
            this.zze = zzdp;
            return zzdp;
        }
        throw new zzdq("Unhandled input format:", zzdp);
    }

    public final ByteBuffer zzb() {
        if (!zzh()) {
            return zzdr.zza;
        }
        ByteBuffer byteBuffer = this.zzc[zzi()];
        if (!byteBuffer.hasRemaining()) {
            zzj(zzdr.zza);
        }
        return byteBuffer;
    }

    public final void zzc() {
        this.zzb.clear();
        this.zzd = this.zze;
        this.zzf = false;
        for (int i10 = 0; i10 < this.zza.size(); i10++) {
            zzdr zzdr = (zzdr) this.zza.get(i10);
            zzdr.zzc();
            if (zzdr.zzg()) {
                this.zzb.add(zzdr);
            }
        }
        this.zzc = new ByteBuffer[this.zzb.size()];
        for (int i11 = 0; i11 <= zzi(); i11++) {
            this.zzc[i11] = ((zzdr) this.zzb.get(i11)).zzb();
        }
    }

    public final void zzd() {
        if (zzh() && !this.zzf) {
            this.zzf = true;
            ((zzdr) this.zzb.get(0)).zzd();
        }
    }

    public final void zze(ByteBuffer byteBuffer) {
        if (zzh() && !this.zzf) {
            zzj(byteBuffer);
        }
    }

    public final void zzf() {
        for (int i10 = 0; i10 < this.zza.size(); i10++) {
            zzdr zzdr = (zzdr) this.zza.get(i10);
            zzdr.zzc();
            zzdr.zzf();
        }
        this.zzc = new ByteBuffer[0];
        zzdp zzdp = zzdp.zza;
        this.zzd = zzdp;
        this.zze = zzdp;
        this.zzf = false;
    }

    public final boolean zzg() {
        if (!this.zzf || !((zzdr) this.zzb.get(zzi())).zzh() || this.zzc[zzi()].hasRemaining()) {
            return false;
        }
        return true;
    }

    public final boolean zzh() {
        return !this.zzb.isEmpty();
    }
}
