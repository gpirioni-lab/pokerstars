package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzbp extends zzem {
    private final int zza;
    private final String zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    zzbp(int i10, @Nullable String str, long j10, long j11, int i11) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = i11;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzem) {
            zzem zzem = (zzem) obj;
            if (this.zza == zzem.zza() && ((str = this.zzb) != null ? str.equals(zzem.zze()) : zzem.zze() == null) && this.zzc == zzem.zzc() && this.zzd == zzem.zzd() && this.zze == zzem.zzb()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (this.zza ^ 1000003) * 1000003;
        String str = this.zzb;
        int hashCode = str == null ? 0 : str.hashCode();
        long j10 = this.zzc;
        long j11 = this.zzd;
        return ((((((i10 ^ hashCode) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.zze;
    }

    public final String toString() {
        int i10 = this.zza;
        String str = this.zzb;
        long j10 = this.zzc;
        long j11 = this.zzd;
        int i11 = this.zze;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 157);
        sb2.append("SliceCheckpoint{fileExtractionStatus=");
        sb2.append(i10);
        sb2.append(", filePath=");
        sb2.append(str);
        sb2.append(", fileOffset=");
        sb2.append(j10);
        sb2.append(", remainingBytes=");
        sb2.append(j11);
        sb2.append(", previousChunk=");
        sb2.append(i11);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public final int zza() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final int zzb() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final long zzc() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final long zzd() {
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final String zze() {
        return this.zzb;
    }
}
