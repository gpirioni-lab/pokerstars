package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class GeoComplyRequest {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected GeoComplyRequest(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(GeoComplyRequest geoComplyRequest) {
        if (geoComplyRequest == null) {
            return 0;
        }
        return geoComplyRequest.swigCPtr;
    }

    protected static long swigRelease(GeoComplyRequest geoComplyRequest) {
        if (geoComplyRequest == null) {
            return 0;
        }
        if (geoComplyRequest.swigCMemOwn) {
            long j10 = geoComplyRequest.swigCPtr;
            geoComplyRequest.swigCMemOwn = false;
            geoComplyRequest.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_GeoComplyRequest(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getForceRequest() {
        return mpsrvJNI.GeoComplyRequest_forceRequest_get(this.swigCPtr, this);
    }

    @NonNull
    public String getGeolocationReason() {
        return mpsrvJNI.GeoComplyRequest_geolocationReason_get(this.swigCPtr, this);
    }

    @NonNull
    public String getLicense() {
        return mpsrvJNI.GeoComplyRequest_license_get(this.swigCPtr, this);
    }

    @NonNull
    public String getPhone() {
        return mpsrvJNI.GeoComplyRequest_phone_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSessionId() {
        return mpsrvJNI.GeoComplyRequest_sessionId_get(this.swigCPtr, this);
    }

    @NonNull
    public String getUserId() {
        return mpsrvJNI.GeoComplyRequest_userId_get(this.swigCPtr, this);
    }

    public void setForceRequest(boolean z10) {
        mpsrvJNI.GeoComplyRequest_forceRequest_set(this.swigCPtr, this, z10);
    }

    public void setGeolocationReason(@NonNull String str) {
        mpsrvJNI.GeoComplyRequest_geolocationReason_set(this.swigCPtr, this, str);
    }

    public void setLicense(@NonNull String str) {
        mpsrvJNI.GeoComplyRequest_license_set(this.swigCPtr, this, str);
    }

    public void setPhone(@NonNull String str) {
        mpsrvJNI.GeoComplyRequest_phone_set(this.swigCPtr, this, str);
    }

    public void setSessionId(@NonNull String str) {
        mpsrvJNI.GeoComplyRequest_sessionId_set(this.swigCPtr, this, str);
    }

    public void setUserId(@NonNull String str) {
        mpsrvJNI.GeoComplyRequest_userId_set(this.swigCPtr, this, str);
    }

    public GeoComplyRequest() {
        this(mpsrvJNI.new_GeoComplyRequest(), true);
    }
}
