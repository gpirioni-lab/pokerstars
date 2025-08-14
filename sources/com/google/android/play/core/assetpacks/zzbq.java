package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Arrays;

final class zzbq extends zzet {
    private final String zza;
    private final long zzb;
    private final int zzc;
    private final boolean zzd;
    private final boolean zze;
    private final byte[] zzf;

    zzbq(@Nullable String str, long j10, int i10, boolean z10, boolean z11, @Nullable byte[] bArr) {
        this.zza = str;
        this.zzb = j10;
        this.zzc = i10;
        this.zzd = z10;
        this.zze = z11;
        this.zzf = bArr;
    }

    public final boolean equals(Object obj) {
        byte[] bArr;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzet) {
            zzet zzet = (zzet) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzet.zzc()) : zzet.zzc() == null) {
                if (this.zzb == zzet.zzb() && this.zzc == zzet.zza() && this.zzd == zzet.zze() && this.zze == zzet.zzd()) {
                    byte[] bArr2 = this.zzf;
                    if (zzet instanceof zzbq) {
                        bArr = ((zzbq) zzet).zzf;
                    } else {
                        bArr = zzet.zzf();
                    }
                    if (Arrays.equals(bArr2, bArr)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        String str = this.zza;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        long j10 = this.zzb;
        int i12 = (((((i10 ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.zzc) * 1000003;
        int i13 = 1237;
        if (true != this.zzd) {
            i11 = 1237;
        } else {
            i11 = 1231;
        }
        int i14 = (i12 ^ i11) * 1000003;
        if (true == this.zze) {
            i13 = 1231;
        }
        return ((i14 ^ i13) * 1000003) ^ Arrays.hashCode(this.zzf);
    }

    public final String toString() {
        String str = this.zza;
        long j10 = this.zzb;
        int i10 = this.zzc;
        boolean z10 = this.zzd;
        boolean z11 = this.zze;
        String arrays = Arrays.toString(this.zzf);
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 126 + String.valueOf(arrays).length());
        sb2.append("ZipEntry{name=");
        sb2.append(str);
        sb2.append(", size=");
        sb2.append(j10);
        sb2.append(", compressionMethod=");
        sb2.append(i10);
        sb2.append(", isPartial=");
        sb2.append(z10);
        sb2.append(", isEndOfArchive=");
        sb2.append(z11);
        sb2.append(", headerBytes=");
        sb2.append(arrays);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public final int zza() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final long zzb() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final String zzc() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzd() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final boolean zze() {
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final byte[] zzf() {
        return this.zzf;
    }
}
