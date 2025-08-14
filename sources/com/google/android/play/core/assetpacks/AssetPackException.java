package com.google.android.play.core.assetpacks;

import com.google.android.play.core.assetpacks.model.AssetPackErrorCode;
import com.google.android.play.core.assetpacks.model.zza;
import com.google.android.play.core.tasks.zzj;

public class AssetPackException extends zzj {
    @AssetPackErrorCode
    private final int zza;

    AssetPackException(@AssetPackErrorCode int i10) {
        super(String.format("Asset Pack Download Error(%d): %s", new Object[]{Integer.valueOf(i10), zza.zza(i10)}));
        if (i10 != 0) {
            this.zza = i10;
            return;
        }
        throw new IllegalArgumentException("errorCode should not be 0.");
    }

    @AssetPackErrorCode
    public int getErrorCode() {
        return this.zza;
    }
}
