package com.google.android.gms.maps.model;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzal;

final class zzab extends zzal {
    final /* synthetic */ TileProvider zza;

    zzab(TileOverlayOptions tileOverlayOptions, TileProvider tileProvider) {
        this.zza = tileProvider;
    }

    @Nullable
    public final Tile zzb(int i10, int i11, int i12) {
        return this.zza.getTile(i10, i11, i12);
    }
}
