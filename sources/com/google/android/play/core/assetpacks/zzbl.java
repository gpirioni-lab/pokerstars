package com.google.android.play.core.assetpacks;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzbl extends AssetLocation {
    private final String zza;
    private final long zzb;
    private final long zzc;

    zzbl(String str, long j10, long j11) {
        if (str != null) {
            this.zza = str;
            this.zzb = j10;
            this.zzc = j11;
            return;
        }
        throw new NullPointerException("Null path");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetLocation) {
            AssetLocation assetLocation = (AssetLocation) obj;
            if (this.zza.equals(assetLocation.path()) && this.zzb == assetLocation.offset() && this.zzc == assetLocation.size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode();
        long j10 = this.zzb;
        long j11 = this.zzc;
        return ((((hashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final long offset() {
        return this.zzb;
    }

    public final String path() {
        return this.zza;
    }

    public final long size() {
        return this.zzc;
    }

    public final String toString() {
        String str = this.zza;
        long j10 = this.zzb;
        long j11 = this.zzc;
        StringBuilder sb2 = new StringBuilder(str.length() + 76);
        sb2.append("AssetLocation{path=");
        sb2.append(str);
        sb2.append(", offset=");
        sb2.append(j10);
        sb2.append(", size=");
        sb2.append(j11);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }
}
