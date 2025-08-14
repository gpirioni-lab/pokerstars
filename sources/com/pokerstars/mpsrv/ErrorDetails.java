package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class ErrorDetails implements IErrorDetails {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ErrorDetails(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ErrorDetails errorDetails) {
        if (errorDetails == null) {
            return 0;
        }
        return errorDetails.swigCPtr;
    }

    protected static long swigRelease(ErrorDetails errorDetails) {
        if (errorDetails == null) {
            return 0;
        }
        if (errorDetails.swigCMemOwn) {
            long j10 = errorDetails.swigCPtr;
            errorDetails.swigCMemOwn = false;
            errorDetails.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_ErrorDetails(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public String getContext() {
        return mpsrvJNI.ErrorDetails_getContext(this.swigCPtr, this);
    }

    @NonNull
    public String getContextStr() {
        return mpsrvJNI.ErrorDetails_contextStr_get(this.swigCPtr, this);
    }

    public String getError() {
        return mpsrvJNI.ErrorDetails_getError(this.swigCPtr, this);
    }

    @NonNull
    public String getErrorStr() {
        return mpsrvJNI.ErrorDetails_errorStr_get(this.swigCPtr, this);
    }

    public String getReason() {
        return mpsrvJNI.ErrorDetails_getReason(this.swigCPtr, this);
    }

    @NonNull
    public String getReasonStr() {
        return mpsrvJNI.ErrorDetails_reasonStr_get(this.swigCPtr, this);
    }

    public void setContextStr(@NonNull String str) {
        mpsrvJNI.ErrorDetails_contextStr_set(this.swigCPtr, this, str);
    }

    public void setErrorStr(@NonNull String str) {
        mpsrvJNI.ErrorDetails_errorStr_set(this.swigCPtr, this, str);
    }

    public void setReasonStr(@NonNull String str) {
        mpsrvJNI.ErrorDetails_reasonStr_set(this.swigCPtr, this, str);
    }

    public ErrorDetails() {
        this(mpsrvJNI.new_ErrorDetails__SWIG_0(), true);
    }

    public ErrorDetails(String str, String str2, String str3) {
        this(mpsrvJNI.new_ErrorDetails__SWIG_1(str, str2, str3), true);
    }
}
