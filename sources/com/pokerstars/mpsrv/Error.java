package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class Error implements IError {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Error(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Error error) {
        if (error == null) {
            return 0;
        }
        return error.swigCPtr;
    }

    protected static long swigRelease(Error error) {
        if (error == null) {
            return 0;
        }
        if (error.swigCMemOwn) {
            long j10 = error.swigCPtr;
            error.swigCMemOwn = false;
            error.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public void addDefaultErrorDetails(@NonNull String str, boolean z10) {
        mpsrvJNI.Error_addDefaultErrorDetails(this.swigCPtr, this, str, z10);
    }

    public void addErrorDetails(ErrorDetails errorDetails) {
        mpsrvJNI.Error_addErrorDetails__SWIG_0(this.swigCPtr, this, ErrorDetails.getCPtr(errorDetails), errorDetails);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Error(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getAction() {
        return mpsrvJNI.Error_action_get(this.swigCPtr, this);
    }

    public boolean getActionRequired() {
        return mpsrvJNI.Error_getActionRequired(this.swigCPtr, this);
    }

    public short getCode() {
        return mpsrvJNI.Error_code_get(this.swigCPtr, this);
    }

    public ErrorDetails getDetails() {
        long Error_details_get = mpsrvJNI.Error_details_get(this.swigCPtr, this);
        if (Error_details_get == 0) {
            return null;
        }
        return new ErrorDetails(Error_details_get, false);
    }

    public short getErrCode() {
        return mpsrvJNI.Error_getErrCode(this.swigCPtr, this);
    }

    public String getErrStr() {
        return mpsrvJNI.Error_getErrStr(this.swigCPtr, this);
    }

    public String getErrTitle() {
        return mpsrvJNI.Error_getErrTitle(this.swigCPtr, this);
    }

    public ErrorDetails getErrorDetails() {
        return new ErrorDetails(mpsrvJNI.Error_getErrorDetails(this.swigCPtr, this), false);
    }

    public MapStringString getInfo() {
        long Error_info_get = mpsrvJNI.Error_info_get(this.swigCPtr, this);
        if (Error_info_get == 0) {
            return null;
        }
        return new MapStringString(Error_info_get, false);
    }

    @NonNull
    public String getMessage() {
        return mpsrvJNI.Error_message_get(this.swigCPtr, this);
    }

    public long getRequest() {
        return mpsrvJNI.Error_request_get(this.swigCPtr, this);
    }

    public long getRequestId() {
        return mpsrvJNI.Error_getRequestId(this.swigCPtr, this);
    }

    @NonNull
    public String getTitle() {
        return mpsrvJNI.Error_title_get(this.swigCPtr, this);
    }

    public void setAction(boolean z10) {
        mpsrvJNI.Error_action_set(this.swigCPtr, this, z10);
    }

    public void setCode(short s10) {
        mpsrvJNI.Error_code_set(this.swigCPtr, this, s10);
    }

    public void setDetails(ErrorDetails errorDetails) {
        mpsrvJNI.Error_details_set(this.swigCPtr, this, ErrorDetails.getCPtr(errorDetails), errorDetails);
    }

    public void setInfo(MapStringString mapStringString) {
        mpsrvJNI.Error_info_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setMessage(@NonNull String str) {
        mpsrvJNI.Error_message_set(this.swigCPtr, this, str);
    }

    public void setRequest(long j10) {
        mpsrvJNI.Error_request_set(this.swigCPtr, this, j10);
    }

    public void setTitle(@NonNull String str) {
        mpsrvJNI.Error_title_set(this.swigCPtr, this, str);
    }

    public void addErrorDetails(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
        mpsrvJNI.Error_addErrorDetails__SWIG_1(this.swigCPtr, this, str, str2, str3, z10);
    }

    public Error() {
        this(mpsrvJNI.new_Error__SWIG_0(), true);
    }

    public Error(short s10, @Nullable String str) {
        this(mpsrvJNI.new_Error__SWIG_1(s10, str), true);
    }

    public Error(short s10, @Nullable String str, long j10) {
        this(mpsrvJNI.new_Error__SWIG_2(s10, str, j10), true);
    }
}
