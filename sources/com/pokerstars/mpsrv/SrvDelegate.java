package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class SrvDelegate {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected SrvDelegate(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(SrvDelegate srvDelegate) {
        if (srvDelegate == null) {
            return 0;
        }
        return srvDelegate.swigCPtr;
    }

    protected static long swigRelease(SrvDelegate srvDelegate) {
        if (srvDelegate == null) {
            return 0;
        }
        if (srvDelegate.swigCMemOwn) {
            long j10 = srvDelegate.swigCPtr;
            srvDelegate.swigCMemOwn = false;
            srvDelegate.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_SrvDelegate(j10);
            }
            this.swigCPtr = 0;
        }
    }

    public void emulateGeoComply(GeoComplyRequest geoComplyRequest) {
        if (getClass() == SrvDelegate.class) {
            mpsrvJNI.SrvDelegate_emulateGeoComply(this.swigCPtr, this, GeoComplyRequest.getCPtr(geoComplyRequest), geoComplyRequest);
            return;
        }
        mpsrvJNI.SrvDelegate_emulateGeoComplySwigExplicitSrvDelegate(this.swigCPtr, this, GeoComplyRequest.getCPtr(geoComplyRequest), geoComplyRequest);
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getAppCfgBool(@NonNull String str, boolean z10) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getAppCfgBool(this.swigCPtr, this, str, z10) : mpsrvJNI.SrvDelegate_getAppCfgBoolSwigExplicitSrvDelegate(this.swigCPtr, this, str, z10);
    }

    public long getAppCfgLong(@NonNull String str, long j10) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getAppCfgLong(this.swigCPtr, this, str, j10) : mpsrvJNI.SrvDelegate_getAppCfgLongSwigExplicitSrvDelegate(this.swigCPtr, this, str, j10);
    }

    public String getAppCfgString(@NonNull String str, @NonNull String str2) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getAppCfgString(this.swigCPtr, this, str, str2) : mpsrvJNI.SrvDelegate_getAppCfgStringSwigExplicitSrvDelegate(this.swigCPtr, this, str, str2);
    }

    public String getAppName() {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getAppName(this.swigCPtr, this) : mpsrvJNI.SrvDelegate_getAppNameSwigExplicitSrvDelegate(this.swigCPtr, this);
    }

    public String getConfigIni() {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getConfigIni(this.swigCPtr, this) : mpsrvJNI.SrvDelegate_getConfigIniSwigExplicitSrvDelegate(this.swigCPtr, this);
    }

    public PYRConnectionStatus getConnectionStatus() {
        return PYRConnectionStatus.swigToEnum(getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getConnectionStatus(this.swigCPtr, this) : mpsrvJNI.SrvDelegate_getConnectionStatusSwigExplicitSrvDelegate(this.swigCPtr, this));
    }

    public String getCustomHrefTagUrl(@NonNull String str) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_getCustomHrefTagUrl(this.swigCPtr, this, str) : mpsrvJNI.SrvDelegate_getCustomHrefTagUrlSwigExplicitSrvDelegate(this.swigCPtr, this, str);
    }

    public boolean isVegasTranslationBrandActive() {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_isVegasTranslationBrandActive(this.swigCPtr, this) : mpsrvJNI.SrvDelegate_isVegasTranslationBrandActiveSwigExplicitSrvDelegate(this.swigCPtr, this);
    }

    public String overrideUrl(@NonNull String str, @NonNull String str2) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_overrideUrl(this.swigCPtr, this, str, str2) : mpsrvJNI.SrvDelegate_overrideUrlSwigExplicitSrvDelegate(this.swigCPtr, this, str, str2);
    }

    public void reportErrorDetails(Error error) {
        if (getClass() == SrvDelegate.class) {
            mpsrvJNI.SrvDelegate_reportErrorDetails(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mpsrvJNI.SrvDelegate_reportErrorDetailsSwigExplicitSrvDelegate(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public GeoLocateResponse requestGeoLocate(GeoComplyRequest geoComplyRequest) {
        Class<?> cls = getClass();
        Class<SrvDelegate> cls2 = SrvDelegate.class;
        long j10 = this.swigCPtr;
        long cPtr = GeoComplyRequest.getCPtr(geoComplyRequest);
        GeoComplyRequest geoComplyRequest2 = geoComplyRequest;
        return new GeoLocateResponse(cls == cls2 ? mpsrvJNI.SrvDelegate_requestGeoLocate(j10, this, cPtr, geoComplyRequest2) : mpsrvJNI.SrvDelegate_requestGeoLocateSwigExplicitSrvDelegate(j10, this, cPtr, geoComplyRequest2), true);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mpsrvJNI.SrvDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mpsrvJNI.SrvDelegate_change_ownership(this, this.swigCPtr, true);
    }

    @NonNull
    public PYRBrand transformResolverBrand(@NonNull String str, @NonNull PYRBrand pYRBrand) {
        return PYRBrand.swigToEnum(getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_transformResolverBrand(this.swigCPtr, this, str, pYRBrand.swigValue()) : mpsrvJNI.SrvDelegate_transformResolverBrandSwigExplicitSrvDelegate(this.swigCPtr, this, str, pYRBrand.swigValue()));
    }

    public String transformTag(@NonNull String str) {
        return getClass() == SrvDelegate.class ? mpsrvJNI.SrvDelegate_transformTag(this.swigCPtr, this, str) : mpsrvJNI.SrvDelegate_transformTagSwigExplicitSrvDelegate(this.swigCPtr, this, str);
    }

    public SrvDelegate() {
        this(mpsrvJNI.new_SrvDelegate(), true);
        mpsrvJNI.SrvDelegate_director_connect(this, this.swigCPtr, true, true);
    }
}
