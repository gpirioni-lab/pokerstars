package com.pokerstars.mpsrv;

public class RequestGameLimitsReply {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected RequestGameLimitsReply(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(RequestGameLimitsReply requestGameLimitsReply) {
        if (requestGameLimitsReply == null) {
            return 0;
        }
        return requestGameLimitsReply.swigCPtr;
    }

    protected static long swigRelease(RequestGameLimitsReply requestGameLimitsReply) {
        if (requestGameLimitsReply == null) {
            return 0;
        }
        if (requestGameLimitsReply.swigCMemOwn) {
            long j10 = requestGameLimitsReply.swigCPtr;
            requestGameLimitsReply.swigCMemOwn = false;
            requestGameLimitsReply.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_RequestGameLimitsReply(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Error getError() {
        long RequestGameLimitsReply_error_get = mpsrvJNI.RequestGameLimitsReply_error_get(this.swigCPtr, this);
        if (RequestGameLimitsReply_error_get == 0) {
            return null;
        }
        return new Error(RequestGameLimitsReply_error_get, false);
    }

    public VectorLimitInfo getLimits() {
        long RequestGameLimitsReply_limits_get = mpsrvJNI.RequestGameLimitsReply_limits_get(this.swigCPtr, this);
        if (RequestGameLimitsReply_limits_get == 0) {
            return null;
        }
        return new VectorLimitInfo(RequestGameLimitsReply_limits_get, false);
    }

    public void setError(Error error) {
        mpsrvJNI.RequestGameLimitsReply_error_set(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void setLimits(VectorLimitInfo vectorLimitInfo) {
        mpsrvJNI.RequestGameLimitsReply_limits_set(this.swigCPtr, this, VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
    }

    public RequestGameLimitsReply() {
        this(mpsrvJNI.new_RequestGameLimitsReply(), true);
    }
}
