package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

final class zzvc {
    private final zzfb zza = new zzfb(32);
    private zzvb zzb;
    private zzvb zzc;
    private zzvb zzd;
    private long zze;
    private final zzxu zzf;

    public zzvc(zzxu zzxu) {
        this.zzf = zzxu;
        zzvb zzvb = new zzvb(0, 65536);
        this.zzb = zzvb;
        this.zzc = zzvb;
        this.zzd = zzvb;
    }

    private final int zzi(int i10) {
        zzvb zzvb = this.zzd;
        if (zzvb.zzc == null) {
            zzxn zzb2 = this.zzf.zzb();
            zzvb zzvb2 = new zzvb(this.zzd.zzb, 65536);
            zzvb.zzc = zzb2;
            zzvb.zzd = zzvb2;
        }
        return Math.min(i10, (int) (this.zzd.zzb - this.zze));
    }

    private static zzvb zzj(zzvb zzvb, long j10) {
        while (j10 >= zzvb.zzb) {
            zzvb = zzvb.zzd;
        }
        return zzvb;
    }

    private static zzvb zzk(zzvb zzvb, long j10, ByteBuffer byteBuffer, int i10) {
        zzvb zzj = zzj(zzvb, j10);
        while (i10 > 0) {
            int min = Math.min(i10, (int) (zzj.zzb - j10));
            byteBuffer.put(zzj.zzc.zza, zzj.zza(j10), min);
            i10 -= min;
            j10 += (long) min;
            if (j10 == zzj.zzb) {
                zzj = zzj.zzd;
            }
        }
        return zzj;
    }

    private static zzvb zzl(zzvb zzvb, long j10, byte[] bArr, int i10) {
        zzvb zzj = zzj(zzvb, j10);
        int i11 = i10;
        while (i11 > 0) {
            int min = Math.min(i11, (int) (zzj.zzb - j10));
            System.arraycopy(zzj.zzc.zza, zzj.zza(j10), bArr, i10 - i11, min);
            i11 -= min;
            j10 += (long) min;
            if (j10 == zzj.zzb) {
                zzj = zzj.zzd;
            }
        }
        return zzj;
    }

    private static zzvb zzm(zzvb zzvb, zzht zzht, zzve zzve, zzfb zzfb) {
        zzvb zzvb2;
        boolean z10;
        int i10;
        zzht zzht2 = zzht;
        zzve zzve2 = zzve;
        zzfb zzfb2 = zzfb;
        if (zzht.zzl()) {
            long j10 = zzve2.zzb;
            zzfb2.zzD(1);
            zzvb zzl = zzl(zzvb, j10, zzfb.zzI(), 1);
            long j11 = j10 + 1;
            byte b10 = zzfb.zzI()[0];
            byte b11 = b10 & 128;
            byte b12 = b10 & Ascii.DEL;
            zzhq zzhq = zzht2.zza;
            byte[] bArr = zzhq.zza;
            if (bArr == null) {
                zzhq.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            if (b11 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzvb2 = zzl(zzl, j11, zzhq.zza, b12);
            long j12 = j11 + ((long) b12);
            if (z10) {
                zzfb2.zzD(2);
                zzvb2 = zzl(zzvb2, j12, zzfb.zzI(), 2);
                j12 += 2;
                i10 = zzfb.zzp();
            } else {
                i10 = 1;
            }
            int[] iArr = zzhq.zzd;
            if (iArr == null || iArr.length < i10) {
                iArr = new int[i10];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzhq.zze;
            if (iArr3 == null || iArr3.length < i10) {
                iArr3 = new int[i10];
            }
            int[] iArr4 = iArr3;
            if (z10) {
                int i11 = i10 * 6;
                zzfb2.zzD(i11);
                zzvb2 = zzl(zzvb2, j12, zzfb.zzI(), i11);
                j12 += (long) i11;
                zzfb2.zzG(0);
                for (int i12 = 0; i12 < i10; i12++) {
                    iArr2[i12] = zzfb.zzp();
                    iArr4[i12] = zzfb.zzo();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzve2.zza - ((int) (j12 - zzve2.zzb));
            }
            zzacd zzacd = zzve2.zzc;
            int i13 = zzfk.zza;
            zzhq.zzc(i10, iArr2, iArr4, zzacd.zzb, zzhq.zza, zzacd.zza, zzacd.zzc, zzacd.zzd);
            long j13 = zzve2.zzb;
            int i14 = (int) (j12 - j13);
            zzve2.zzb = j13 + ((long) i14);
            zzve2.zza -= i14;
        } else {
            zzvb2 = zzvb;
        }
        if (zzht.zze()) {
            zzfb2.zzD(4);
            zzvb zzl2 = zzl(zzvb2, zzve2.zzb, zzfb.zzI(), 4);
            int zzo = zzfb.zzo();
            zzve2.zzb += 4;
            zzve2.zza -= 4;
            zzht2.zzj(zzo);
            zzvb zzk = zzk(zzl2, zzve2.zzb, zzht2.zzb, zzo);
            zzve2.zzb += (long) zzo;
            int i15 = zzve2.zza - zzo;
            zzve2.zza = i15;
            ByteBuffer byteBuffer = zzht2.zze;
            if (byteBuffer == null || byteBuffer.capacity() < i15) {
                zzht2.zze = ByteBuffer.allocate(i15);
            } else {
                zzht2.zze.clear();
            }
            return zzk(zzk, zzve2.zzb, zzht2.zze, zzve2.zza);
        }
        zzht2.zzj(zzve2.zza);
        return zzk(zzvb2, zzve2.zzb, zzht2.zzb, zzve2.zza);
    }

    private final void zzn(int i10) {
        long j10 = this.zze + ((long) i10);
        this.zze = j10;
        zzvb zzvb = this.zzd;
        if (j10 == zzvb.zzb) {
            this.zzd = zzvb.zzd;
        }
    }

    public final int zza(zzt zzt, int i10, boolean z10) throws IOException {
        int zzi = zzi(i10);
        zzvb zzvb = this.zzd;
        int zza2 = zzt.zza(zzvb.zzc.zza, zzvb.zza(this.zze), zzi);
        if (zza2 != -1) {
            zzn(zza2);
            return zza2;
        } else if (z10) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long j10) {
        zzvb zzvb;
        if (j10 != -1) {
            while (true) {
                zzvb = this.zzb;
                if (j10 < zzvb.zzb) {
                    break;
                }
                this.zzf.zzc(zzvb.zzc);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzvb.zza) {
                this.zzc = zzvb;
            }
        }
    }

    public final void zzd(zzht zzht, zzve zzve) {
        zzm(this.zzc, zzht, zzve, this.zza);
    }

    public final void zze(zzht zzht, zzve zzve) {
        this.zzc = zzm(this.zzc, zzht, zzve, this.zza);
    }

    public final void zzf() {
        zzvb zzvb = this.zzb;
        if (zzvb.zzc != null) {
            this.zzf.zzd(zzvb);
            zzvb.zzb();
        }
        this.zzb.zze(0, 65536);
        zzvb zzvb2 = this.zzb;
        this.zzc = zzvb2;
        this.zzd = zzvb2;
        this.zze = 0;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzfb zzfb, int i10) {
        while (i10 > 0) {
            int zzi = zzi(i10);
            zzvb zzvb = this.zzd;
            zzfb.zzC(zzvb.zzc.zza, zzvb.zza(this.zze), zzi);
            i10 -= zzi;
            zzn(zzi);
        }
    }
}
