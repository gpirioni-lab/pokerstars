package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class CountryDescription {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected CountryDescription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(CountryDescription countryDescription) {
        if (countryDescription == null) {
            return 0;
        }
        return countryDescription.swigCPtr;
    }

    protected static long swigRelease(CountryDescription countryDescription) {
        if (countryDescription == null) {
            return 0;
        }
        if (countryDescription.swigCMemOwn) {
            long j10 = countryDescription.swigCPtr;
            countryDescription.swigCMemOwn = false;
            countryDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_CountryDescription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getCountryCode() {
        return mpsrvJNI.CountryDescription_countryCode_get(this.swigCPtr, this);
    }

    @NonNull
    public String getName() {
        return mpsrvJNI.CountryDescription_name_get(this.swigCPtr, this);
    }

    public void setCountryCode(@NonNull String str) {
        mpsrvJNI.CountryDescription_countryCode_set(this.swigCPtr, this, str);
    }

    public void setName(@NonNull String str) {
        mpsrvJNI.CountryDescription_name_set(this.swigCPtr, this, str);
    }

    public CountryDescription(@NonNull String str, @NonNull String str2) {
        this(mpsrvJNI.new_CountryDescription(str, str2), true);
    }
}
