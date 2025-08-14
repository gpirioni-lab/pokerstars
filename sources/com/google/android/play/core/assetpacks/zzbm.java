package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import com.google.android.play.core.assetpacks.model.AssetPackStorageMethod;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzbm extends AssetPackLocation {
    private final int zza;
    private final String zzb;
    private final String zzc;

    zzbm(int i10, @Nullable String str, @Nullable String str2) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
    }

    @Nullable
    public final String assetsPath() {
        return this.zzc;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackLocation) {
            AssetPackLocation assetPackLocation = (AssetPackLocation) obj;
            if (this.zza != assetPackLocation.packStorageMethod() || ((str = this.zzb) != null ? !str.equals(assetPackLocation.path()) : assetPackLocation.path() != null) || ((str2 = this.zzc) != null ? !str2.equals(assetPackLocation.assetsPath()) : assetPackLocation.assetsPath() != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = (this.zza ^ 1000003) * 1000003;
        String str = this.zzb;
        int i12 = 0;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i13 = (i11 ^ i10) * 1000003;
        String str2 = this.zzc;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 ^ i12;
    }

    @AssetPackStorageMethod
    public final int packStorageMethod() {
        return this.zza;
    }

    @Nullable
    public final String path() {
        return this.zzb;
    }

    public final String toString() {
        int i10 = this.zza;
        String str = this.zzb;
        String str2 = this.zzc;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str2).length());
        sb2.append("AssetPackLocation{packStorageMethod=");
        sb2.append(i10);
        sb2.append(", path=");
        sb2.append(str);
        sb2.append(", assetsPath=");
        sb2.append(str2);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }
}
