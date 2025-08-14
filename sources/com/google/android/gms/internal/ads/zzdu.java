package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

public final class zzdu implements zzdr {
    private int zzb;
    private float zzc = 1.0f;
    private float zzd = 1.0f;
    private zzdp zze;
    private zzdp zzf;
    private zzdp zzg;
    private zzdp zzh;
    private boolean zzi;
    @Nullable
    private zzdt zzj;
    private ByteBuffer zzk;
    private ShortBuffer zzl;
    private ByteBuffer zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;

    public zzdu() {
        zzdp zzdp = zzdp.zza;
        this.zze = zzdp;
        this.zzf = zzdp;
        this.zzg = zzdp;
        this.zzh = zzdp;
        ByteBuffer byteBuffer = zzdr.zza;
        this.zzk = byteBuffer;
        this.zzl = byteBuffer.asShortBuffer();
        this.zzm = byteBuffer;
        this.zzb = -1;
    }

    public final zzdp zza(zzdp zzdp) throws zzdq {
        if (zzdp.zzd == 2) {
            int i10 = this.zzb;
            if (i10 == -1) {
                i10 = zzdp.zzb;
            }
            this.zze = zzdp;
            zzdp zzdp2 = new zzdp(i10, zzdp.zzc, 2);
            this.zzf = zzdp2;
            this.zzi = true;
            return zzdp2;
        }
        throw new zzdq("Unhandled input format:", zzdp);
    }

    public final ByteBuffer zzb() {
        int zza;
        zzdt zzdt = this.zzj;
        if (zzdt != null && (zza = zzdt.zza()) > 0) {
            if (this.zzk.capacity() < zza) {
                ByteBuffer order = ByteBuffer.allocateDirect(zza).order(ByteOrder.nativeOrder());
                this.zzk = order;
                this.zzl = order.asShortBuffer();
            } else {
                this.zzk.clear();
                this.zzl.clear();
            }
            zzdt.zzd(this.zzl);
            this.zzo += (long) zza;
            this.zzk.limit(zza);
            this.zzm = this.zzk;
        }
        ByteBuffer byteBuffer = this.zzm;
        this.zzm = zzdr.zza;
        return byteBuffer;
    }

    public final void zzc() {
        if (zzg()) {
            zzdp zzdp = this.zze;
            this.zzg = zzdp;
            zzdp zzdp2 = this.zzf;
            this.zzh = zzdp2;
            if (this.zzi) {
                this.zzj = new zzdt(zzdp.zzb, zzdp.zzc, this.zzc, this.zzd, zzdp2.zzb);
            } else {
                zzdt zzdt = this.zzj;
                if (zzdt != null) {
                    zzdt.zzc();
                }
            }
        }
        this.zzm = zzdr.zza;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = false;
    }

    public final void zzd() {
        zzdt zzdt = this.zzj;
        if (zzdt != null) {
            zzdt.zze();
        }
        this.zzp = true;
    }

    public final void zze(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            zzdt zzdt = this.zzj;
            zzdt.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.zzn += (long) remaining;
            zzdt.zzf(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    public final void zzf() {
        this.zzc = 1.0f;
        this.zzd = 1.0f;
        zzdp zzdp = zzdp.zza;
        this.zze = zzdp;
        this.zzf = zzdp;
        this.zzg = zzdp;
        this.zzh = zzdp;
        ByteBuffer byteBuffer = zzdr.zza;
        this.zzk = byteBuffer;
        this.zzl = byteBuffer.asShortBuffer();
        this.zzm = byteBuffer;
        this.zzb = -1;
        this.zzi = false;
        this.zzj = null;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = false;
    }

    public final boolean zzg() {
        if (this.zzf.zzb == -1) {
            return false;
        }
        if (Math.abs(this.zzc - 4.0f) >= 1.0E-4f || Math.abs(this.zzd - 4.0f) >= 1.0E-4f || this.zzf.zzb != this.zze.zzb) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r3.zzj;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzh() {
        /*
            r3 = this;
            boolean r0 = r3.zzp
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0012
            com.google.android.gms.internal.ads.zzdt r0 = r3.zzj
            if (r0 == 0) goto L_0x0013
            int r0 = r0.zza()
            if (r0 == 0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            return r1
        L_0x0012:
            r1 = 0
        L_0x0013:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdu.zzh():boolean");
    }

    public final long zzi(long j10) {
        long j11 = this.zzo;
        if (j11 < 1024) {
            return (long) (((double) this.zzc) * ((double) j10));
        }
        long j12 = this.zzn;
        zzdt zzdt = this.zzj;
        zzdt.getClass();
        long zzb2 = j12 - ((long) zzdt.zzb());
        int i10 = this.zzh.zzb;
        int i11 = this.zzg.zzb;
        if (i10 == i11) {
            return zzfk.zzq(j10, zzb2, j11);
        }
        return zzfk.zzq(j10, zzb2 * ((long) i10), j11 * ((long) i11));
    }

    public final void zzj(float f10) {
        if (this.zzd != f10) {
            this.zzd = f10;
            this.zzi = true;
        }
    }

    public final void zzk(float f10) {
        if (this.zzc != f10) {
            this.zzc = f10;
            this.zzi = true;
        }
    }
}
