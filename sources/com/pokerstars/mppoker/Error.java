package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.IError;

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

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_Error(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getActionRequired() {
        return mppokerJNI.Error_getActionRequired(this.swigCPtr, this);
    }

    public short getCode() {
        return mppokerJNI.Error_code_get(this.swigCPtr, this);
    }

    public short getErrCode() {
        return mppokerJNI.Error_getErrCode(this.swigCPtr, this);
    }

    public String getErrStr() {
        return mppokerJNI.Error_getErrStr(this.swigCPtr, this);
    }

    public String getErrTitle() {
        return mppokerJNI.Error_getErrTitle(this.swigCPtr, this);
    }

    @NonNull
    public String getMessage() {
        return mppokerJNI.Error_message_get(this.swigCPtr, this);
    }

    public long getRequest() {
        return mppokerJNI.Error_request_get(this.swigCPtr, this);
    }

    public long getRequestId() {
        return mppokerJNI.Error_getRequestId(this.swigCPtr, this);
    }

    @NonNull
    public String getTitle() {
        return mppokerJNI.Error_title_get(this.swigCPtr, this);
    }

    public void setCode(short s10) {
        mppokerJNI.Error_code_set(this.swigCPtr, this, s10);
    }

    public void setMessage(@NonNull String str) {
        mppokerJNI.Error_message_set(this.swigCPtr, this, str);
    }

    public void setRequest(long j10) {
        mppokerJNI.Error_request_set(this.swigCPtr, this, j10);
    }

    public void setTitle(@NonNull String str) {
        mppokerJNI.Error_title_set(this.swigCPtr, this, str);
    }

    public Error() {
        this(mppokerJNI.new_Error__SWIG_0(), true);
    }

    public Error(short s10, @Nullable String str) {
        this(mppokerJNI.new_Error__SWIG_1(s10, str), true);
    }

    public Error(short s10, @Nullable String str, long j10) {
        this(mppokerJNI.new_Error__SWIG_2(s10, str, j10), true);
    }
}
