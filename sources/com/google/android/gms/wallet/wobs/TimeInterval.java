package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "TimeIntervalCreator")
@SafeParcelable.Reserved({1})
public final class TimeInterval extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TimeInterval> CREATOR = new zzk();
    @SafeParcelable.Field(id = 2)
    private long zzfi;
    @SafeParcelable.Field(id = 3)
    private long zzfj;

    @SafeParcelable.Constructor
    public TimeInterval(@SafeParcelable.Param(id = 2) long j10, @SafeParcelable.Param(id = 3) long j11) {
        this.zzfi = j10;
        this.zzfj = j11;
    }

    public final long getEndTimestamp() {
        return this.zzfj;
    }

    public final long getStartTimestamp() {
        return this.zzfi;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 2, this.zzfi);
        SafeParcelWriter.writeLong(parcel, 3, this.zzfj);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    TimeInterval() {
    }
}
