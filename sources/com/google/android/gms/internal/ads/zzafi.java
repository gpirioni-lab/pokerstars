package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

public final class zzafi implements zzby {
    public static final Parcelable.Creator<zzafi> CREATOR = new zzafg();
    public final float zza;
    public final int zzb;

    public zzafi(float f10, int i10) {
        this.zza = f10;
        this.zzb = i10;
    }

    /* synthetic */ zzafi(Parcel parcel, zzafh zzafh) {
        this.zza = parcel.readFloat();
        this.zzb = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzafi.class == obj.getClass()) {
            zzafi zzafi = (zzafi) obj;
            return this.zza == zzafi.zza && this.zzb == zzafi.zzb;
        }
    }

    public final int hashCode() {
        return ((Float.valueOf(this.zza).hashCode() + 527) * 31) + this.zzb;
    }

    public final String toString() {
        float f10 = this.zza;
        int i10 = this.zzb;
        return "smta: captureFrameRate=" + f10 + ", svcTemporalLayerCount=" + i10;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.zza);
        parcel.writeInt(this.zzb);
    }

    public final /* synthetic */ void zza(zzbt zzbt) {
    }
}
