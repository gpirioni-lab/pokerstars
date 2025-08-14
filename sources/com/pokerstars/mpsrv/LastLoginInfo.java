package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class LastLoginInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected LastLoginInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(LastLoginInfo lastLoginInfo) {
        if (lastLoginInfo == null) {
            return 0;
        }
        return lastLoginInfo.swigCPtr;
    }

    protected static long swigRelease(LastLoginInfo lastLoginInfo) {
        if (lastLoginInfo == null) {
            return 0;
        }
        if (lastLoginInfo.swigCMemOwn) {
            long j10 = lastLoginInfo.swigCPtr;
            lastLoginInfo.swigCMemOwn = false;
            lastLoginInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_LastLoginInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getEpochTime() {
        return mpsrvJNI.LastLoginInfo_epochTime_get(this.swigCPtr, this);
    }

    @NonNull
    public String getIp() {
        return mpsrvJNI.LastLoginInfo_ip_get(this.swigCPtr, this);
    }

    @NonNull
    public String getMessage() {
        return mpsrvJNI.LastLoginInfo_message_get(this.swigCPtr, this);
    }

    public void setEpochTime(long j10) {
        mpsrvJNI.LastLoginInfo_epochTime_set(this.swigCPtr, this, j10);
    }

    public void setIp(@NonNull String str) {
        mpsrvJNI.LastLoginInfo_ip_set(this.swigCPtr, this, str);
    }

    public void setMessage(@NonNull String str) {
        mpsrvJNI.LastLoginInfo_message_set(this.swigCPtr, this, str);
    }

    public LastLoginInfo() {
        this(mpsrvJNI.new_LastLoginInfo(), true);
    }
}
