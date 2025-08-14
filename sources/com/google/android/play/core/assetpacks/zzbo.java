package com.google.android.play.core.assetpacks;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Map;

final class zzbo extends AssetPackStates {
    private final long zza;
    private final Map zzb;

    zzbo(long j10, Map map) {
        this.zza = j10;
        this.zzb = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackStates) {
            AssetPackStates assetPackStates = (AssetPackStates) obj;
            if (this.zza != assetPackStates.totalBytes() || !this.zzb.equals(assetPackStates.packStates())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.zza;
        return this.zzb.hashCode() ^ ((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003);
    }

    public final Map<String, AssetPackState> packStates() {
        return this.zzb;
    }

    public final String toString() {
        long j10 = this.zza;
        String obj = this.zzb.toString();
        StringBuilder sb2 = new StringBuilder(obj.length() + 61);
        sb2.append("AssetPackStates{totalBytes=");
        sb2.append(j10);
        sb2.append(", packStates=");
        sb2.append(obj);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public final long totalBytes() {
        return this.zza;
    }
}
