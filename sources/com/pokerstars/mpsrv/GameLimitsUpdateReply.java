package com.pokerstars.mpsrv;

public class GameLimitsUpdateReply {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected GameLimitsUpdateReply(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(GameLimitsUpdateReply gameLimitsUpdateReply) {
        if (gameLimitsUpdateReply == null) {
            return 0;
        }
        return gameLimitsUpdateReply.swigCPtr;
    }

    protected static long swigRelease(GameLimitsUpdateReply gameLimitsUpdateReply) {
        if (gameLimitsUpdateReply == null) {
            return 0;
        }
        if (gameLimitsUpdateReply.swigCMemOwn) {
            long j10 = gameLimitsUpdateReply.swigCPtr;
            gameLimitsUpdateReply.swigCMemOwn = false;
            gameLimitsUpdateReply.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_GameLimitsUpdateReply(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Error getError() {
        long GameLimitsUpdateReply_error_get = mpsrvJNI.GameLimitsUpdateReply_error_get(this.swigCPtr, this);
        if (GameLimitsUpdateReply_error_get == 0) {
            return null;
        }
        return new Error(GameLimitsUpdateReply_error_get, false);
    }

    public VectorLimitInfoUpdateReply getLimits() {
        long GameLimitsUpdateReply_limits_get = mpsrvJNI.GameLimitsUpdateReply_limits_get(this.swigCPtr, this);
        if (GameLimitsUpdateReply_limits_get == 0) {
            return null;
        }
        return new VectorLimitInfoUpdateReply(GameLimitsUpdateReply_limits_get, false);
    }

    public void setError(Error error) {
        mpsrvJNI.GameLimitsUpdateReply_error_set(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void setLimits(VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
        mpsrvJNI.GameLimitsUpdateReply_limits_set(this.swigCPtr, this, VectorLimitInfoUpdateReply.getCPtr(vectorLimitInfoUpdateReply), vectorLimitInfoUpdateReply);
    }

    public GameLimitsUpdateReply() {
        this(mpsrvJNI.new_GameLimitsUpdateReply(), true);
    }
}
