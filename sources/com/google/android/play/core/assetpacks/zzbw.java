package com.google.android.play.core.assetpacks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.bouncycastle.asn1.cmc.BodyPartID;

final class zzbw extends FilterInputStream {
    private final zzds zza = new zzds();
    private byte[] zzb = new byte[4096];
    private long zzc;
    private boolean zzd = false;
    private boolean zze = false;

    zzbw(InputStream inputStream) {
        super(inputStream);
    }

    private final int zze(byte[] bArr, int i10, int i11) throws IOException {
        return Math.max(0, super.read(bArr, i10, i11));
    }

    private final boolean zzf(int i10) throws IOException {
        int zze2 = zze(this.zzb, 0, i10);
        if (zze2 != i10) {
            int i11 = i10 - zze2;
            if (zze(this.zzb, zze2, i11) != i11) {
                this.zza.zzb(this.zzb, 0, zze2);
                return false;
            }
        }
        this.zza.zzb(this.zzb, 0, i10);
        return true;
    }

    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    /* access modifiers changed from: package-private */
    public final long zza() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final zzet zzb() throws IOException {
        byte[] bArr;
        if (this.zzc > 0) {
            do {
                bArr = this.zzb;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.zzd || this.zze) {
            return new zzbq((String) null, -1, -1, false, false, (byte[]) null);
        }
        if (!zzf(30)) {
            this.zzd = true;
            return this.zza.zzc();
        }
        zzet zzc2 = this.zza.zzc();
        if (zzc2.zzd()) {
            this.zze = true;
            return zzc2;
        } else if (zzc2.zzb() != BodyPartID.bodyIdMax) {
            int zza2 = this.zza.zza() - 30;
            long j10 = (long) zza2;
            int length = this.zzb.length;
            if (j10 > ((long) length)) {
                do {
                    length += length;
                } while (((long) length) < j10);
                this.zzb = Arrays.copyOf(this.zzb, length);
            }
            if (!zzf(zza2)) {
                this.zzd = true;
                return this.zza.zzc();
            }
            zzet zzc3 = this.zza.zzc();
            this.zzc = zzc3.zzb();
            return zzc3;
        } else {
            throw new zzck("Files bigger than 4GiB are not supported.");
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zzc() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzd() {
        return this.zzd;
    }

    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.zzc;
        if (j10 <= 0 || this.zzd) {
            return -1;
        }
        int zze2 = zze(bArr, i10, (int) Math.min(j10, (long) i11));
        this.zzc -= (long) zze2;
        if (zze2 != 0) {
            return zze2;
        }
        this.zzd = true;
        return 0;
    }
}
