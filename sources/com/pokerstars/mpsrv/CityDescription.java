package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class CityDescription {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected CityDescription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(CityDescription cityDescription) {
        if (cityDescription == null) {
            return 0;
        }
        return cityDescription.swigCPtr;
    }

    protected static long swigRelease(CityDescription cityDescription) {
        if (cityDescription == null) {
            return 0;
        }
        if (cityDescription.swigCMemOwn) {
            long j10 = cityDescription.swigCPtr;
            cityDescription.swigCMemOwn = false;
            cityDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_CityDescription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getName() {
        return mpsrvJNI.CityDescription_name_get(this.swigCPtr, this);
    }

    public void setName(@NonNull String str) {
        mpsrvJNI.CityDescription_name_set(this.swigCPtr, this, str);
    }

    public CityDescription(@NonNull String str) {
        this(mpsrvJNI.new_CityDescription(str), true);
    }
}
