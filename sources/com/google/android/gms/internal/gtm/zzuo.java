package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.io.OutputStream;

final class zzuo extends zzul {
    private final OutputStream zzg;

    zzuo(OutputStream outputStream, int i10) {
        super(i10);
        this.zzg = outputStream;
    }

    private final void zzH() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzI(int i10) throws IOException {
        if (this.zzb - this.zzc < i10) {
            zzH();
        }
    }

    public final void zzJ() throws IOException {
        if (this.zzc > 0) {
            zzH();
        }
    }

    public final void zzK(byte b10) throws IOException {
        if (this.zzc == this.zzb) {
            zzH();
        }
        zzc(b10);
    }

    public final void zzL(int i10, boolean z10) throws IOException {
        zzI(11);
        zzf(i10 << 3);
        zzc(z10 ? (byte) 1 : 0);
    }

    public final void zzM(int i10, zzud zzud) throws IOException {
        zzu((i10 << 3) | 2);
        zzu(zzud.zzd());
        zzud.zzh(this);
    }

    public final void zza(byte[] bArr, int i10, int i11) throws IOException {
        zzr(bArr, 0, i11);
    }

    public final void zzh(int i10, int i11) throws IOException {
        zzI(14);
        zzf((i10 << 3) | 5);
        zzd(i11);
    }

    public final void zzi(int i10) throws IOException {
        zzI(4);
        zzd(i10);
    }

    public final void zzj(int i10, long j10) throws IOException {
        zzI(18);
        zzf((i10 << 3) | 1);
        zze(j10);
    }

    public final void zzk(long j10) throws IOException {
        zzI(8);
        zze(j10);
    }

    public final void zzl(int i10, int i11) throws IOException {
        zzI(20);
        zzf(i10 << 3);
        if (i11 >= 0) {
            zzf(i11);
        } else {
            zzg((long) i11);
        }
    }

    public final void zzm(int i10) throws IOException {
        if (i10 >= 0) {
            zzu(i10);
        } else {
            zzw((long) i10);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzn(int i10, zzyu zzyu, zzzh zzzh) throws IOException {
        zzu((i10 << 3) | 2);
        zzu(((zztl) zzyu).zzQ(zzzh));
        zzzh.zzm(zzyu, this.zze);
    }

    public final void zzo(int i10, zzyu zzyu) throws IOException {
        zzu(11);
        zzt(2, i10);
        zzu(26);
        zzu(zzyu.zzX());
        zzyu.zzaw(this);
        zzu(12);
    }

    public final void zzp(int i10, zzud zzud) throws IOException {
        zzu(11);
        zzt(2, i10);
        zzM(3, zzud);
        zzu(12);
    }

    public final void zzq(int i10, String str) throws IOException {
        zzu((i10 << 3) | 2);
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.zzb;
        int i13 = this.zzc;
        int i14 = i12 - i13;
        if (i14 >= i11) {
            System.arraycopy(bArr, 0, this.zza, i13, i11);
            this.zzc += i11;
            this.zzd += i11;
            return;
        }
        System.arraycopy(bArr, 0, this.zza, i13, i14);
        this.zzc = this.zzb;
        this.zzd += i14;
        zzH();
        int i15 = i11 - i14;
        if (i15 <= this.zzb) {
            System.arraycopy(bArr, i14, this.zza, 0, i15);
            this.zzc = i15;
        } else {
            this.zzg.write(bArr, i14, i15);
        }
        this.zzd += i15;
    }

    public final void zzs(int i10, int i11) throws IOException {
        zzu((i10 << 3) | i11);
    }

    public final void zzt(int i10, int i11) throws IOException {
        zzI(20);
        zzf(i10 << 3);
        zzf(i11);
    }

    public final void zzu(int i10) throws IOException {
        zzI(5);
        zzf(i10);
    }

    public final void zzv(int i10, long j10) throws IOException {
        zzI(20);
        zzf(i10 << 3);
        zzg(j10);
    }

    public final void zzw(long j10) throws IOException {
        zzI(10);
        zzg(j10);
    }

    public final void zzx(String str) throws IOException {
        int i10;
        int i11;
        try {
            int length = str.length() * 3;
            int zzD = zzuq.zzD(length);
            int i12 = zzD + length;
            int i13 = this.zzb;
            if (i12 > i13) {
                byte[] bArr = new byte[length];
                int zzb = zzaan.zzb(str, bArr, 0, length);
                zzu(zzb);
                zzr(bArr, 0, zzb);
                return;
            }
            if (i12 > i13 - this.zzc) {
                zzH();
            }
            int zzD2 = zzuq.zzD(str.length());
            i10 = this.zzc;
            if (zzD2 == zzD) {
                int i14 = i10 + zzD2;
                this.zzc = i14;
                int zzb2 = zzaan.zzb(str, this.zza, i14, this.zzb - i14);
                this.zzc = i10;
                i11 = (zzb2 - i10) - zzD2;
                zzf(i11);
                this.zzc = zzb2;
            } else {
                i11 = zzaan.zzc(str);
                zzf(i11);
                this.zzc = zzaan.zzb(str, this.zza, this.zzc, i11);
            }
            this.zzd += i11;
        } catch (zzaam e10) {
            this.zzd -= this.zzc - i10;
            this.zzc = i10;
            throw e10;
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw new zzun(e11);
        } catch (zzaam e12) {
            zzF(str, e12);
        }
    }
}
