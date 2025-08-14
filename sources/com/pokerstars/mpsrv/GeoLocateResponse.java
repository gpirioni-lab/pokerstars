package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class GeoLocateResponse {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected GeoLocateResponse(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(GeoLocateResponse geoLocateResponse) {
        if (geoLocateResponse == null) {
            return 0;
        }
        return geoLocateResponse.swigCPtr;
    }

    protected static long swigRelease(GeoLocateResponse geoLocateResponse) {
        if (geoLocateResponse == null) {
            return 0;
        }
        if (geoLocateResponse.swigCMemOwn) {
            long j10 = geoLocateResponse.swigCPtr;
            geoLocateResponse.swigCMemOwn = false;
            geoLocateResponse.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_GeoLocateResponse(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getIsRequestPending() {
        return mpsrvJNI.GeoLocateResponse_isRequestPending_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRLocationPermissionMissing getLocationPermissionMissing() {
        return PYRLocationPermissionMissing.swigToEnum(mpsrvJNI.GeoLocateResponse_locationPermissionMissing_get(this.swigCPtr, this));
    }

    public int getRetCode() {
        return mpsrvJNI.GeoLocateResponse_retCode_get(this.swigCPtr, this);
    }

    public void setIsRequestPending(boolean z10) {
        mpsrvJNI.GeoLocateResponse_isRequestPending_set(this.swigCPtr, this, z10);
    }

    public void setLocationPermissionMissing(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
        mpsrvJNI.GeoLocateResponse_locationPermissionMissing_set(this.swigCPtr, this, pYRLocationPermissionMissing.swigValue());
    }

    public void setRetCode(int i10) {
        mpsrvJNI.GeoLocateResponse_retCode_set(this.swigCPtr, this, i10);
    }

    public GeoLocateResponse() {
        this(mpsrvJNI.new_GeoLocateResponse(), true);
    }
}
