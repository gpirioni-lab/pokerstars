package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SafeParcelable.Class(creator = "PatternItemCreator")
@SafeParcelable.Reserved({1})
public class PatternItem extends AbstractSafeParcelable {
    @NonNull
    public static final Parcelable.Creator<PatternItem> CREATOR = new zzj();
    private static final String zza = PatternItem.class.getSimpleName();
    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int zzb;
    @SafeParcelable.Field(getter = "getLength", id = 3)
    @Nullable
    private final Float zzc;

    @SafeParcelable.Constructor
    public PatternItem(@SafeParcelable.Param(id = 2) int i10, @SafeParcelable.Param(id = 3) @Nullable Float f10) {
        boolean z10 = false;
        if (i10 == 1 || (f10 != null && f10.floatValue() >= 0.0f)) {
            z10 = true;
        }
        Preconditions.checkArgument(z10, "Invalid PatternItem: type=" + i10 + " length=" + f10);
        this.zzb = i10;
        this.zzc = f10;
    }

    @Nullable
    static List zza(@Nullable List list) {
        PatternItem patternItem;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PatternItem patternItem2 = (PatternItem) it.next();
            if (patternItem2 == null) {
                patternItem2 = null;
            } else {
                int i10 = patternItem2.zzb;
                boolean z10 = false;
                if (i10 == 0) {
                    if (patternItem2.zzc != null) {
                        z10 = true;
                    }
                    Preconditions.checkState(z10, "length must not be null.");
                    patternItem = new Dash(patternItem2.zzc.floatValue());
                } else if (i10 == 1) {
                    patternItem2 = new Dot();
                } else if (i10 != 2) {
                    Log.w(zza, "Unknown PatternItem type: " + i10);
                } else {
                    if (patternItem2.zzc != null) {
                        z10 = true;
                    }
                    Preconditions.checkState(z10, "length must not be null.");
                    patternItem = new Gap(patternItem2.zzc.floatValue());
                }
                patternItem2 = patternItem;
            }
            arrayList.add(patternItem2);
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        if (this.zzb != patternItem.zzb || !Objects.equal(this.zzc, patternItem.zzc)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zzb), this.zzc);
    }

    @NonNull
    public String toString() {
        int i10 = this.zzb;
        Float f10 = this.zzc;
        return "[PatternItem: type=" + i10 + " length=" + f10 + "]";
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeFloatObject(parcel, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
