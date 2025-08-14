package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class RegionDescription extends CountryDescription {
    private transient long swigCPtr;

    protected RegionDescription(long j10, boolean z10) {
        super(mpsrvJNI.RegionDescription_SWIGUpcast(j10), z10);
        this.swigCPtr = j10;
    }

    protected static long getCPtr(RegionDescription regionDescription) {
        if (regionDescription == null) {
            return 0;
        }
        return regionDescription.swigCPtr;
    }

    protected static long swigRelease(RegionDescription regionDescription) {
        if (regionDescription == null) {
            return 0;
        }
        if (regionDescription.swigCMemOwn) {
            long j10 = regionDescription.swigCPtr;
            regionDescription.swigCMemOwn = false;
            regionDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_RegionDescription(j10);
            }
            this.swigCPtr = 0;
        }
        super.delete();
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getRegionCode() {
        return mpsrvJNI.RegionDescription_regionCode_get(this.swigCPtr, this);
    }

    public void setRegionCode(@NonNull String str) {
        mpsrvJNI.RegionDescription_regionCode_set(this.swigCPtr, this, str);
    }

    public RegionDescription(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        this(mpsrvJNI.new_RegionDescription(str, str2, str3), true);
    }
}
