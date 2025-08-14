package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ActionRequest {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ActionRequest(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ActionRequest actionRequest) {
        if (actionRequest == null) {
            return 0;
        }
        return actionRequest.swigCPtr;
    }

    protected static long swigRelease(ActionRequest actionRequest) {
        if (actionRequest == null) {
            return 0;
        }
        if (actionRequest.swigCMemOwn) {
            long j10 = actionRequest.swigCPtr;
            actionRequest.swigCMemOwn = false;
            actionRequest.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_ActionRequest(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public PYRActionRequestType getActionType() {
        return PYRActionRequestType.swigToEnum(mpsrvJNI.ActionRequest_actionType_get(this.swigCPtr, this));
    }

    @NonNull
    public String getMessage() {
        return mpsrvJNI.ActionRequest_message_get(this.swigCPtr, this);
    }

    public VectorString getPayload() {
        long ActionRequest_payload_get = mpsrvJNI.ActionRequest_payload_get(this.swigCPtr, this);
        if (ActionRequest_payload_get == 0) {
            return null;
        }
        return new VectorString(ActionRequest_payload_get, false);
    }

    @NonNull
    public String getTitle() {
        return mpsrvJNI.ActionRequest_title_get(this.swigCPtr, this);
    }

    public void setActionType(@NonNull PYRActionRequestType pYRActionRequestType) {
        mpsrvJNI.ActionRequest_actionType_set(this.swigCPtr, this, pYRActionRequestType.swigValue());
    }

    public void setMessage(@NonNull String str) {
        mpsrvJNI.ActionRequest_message_set(this.swigCPtr, this, str);
    }

    public void setPayload(VectorString vectorString) {
        mpsrvJNI.ActionRequest_payload_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public void setTitle(@NonNull String str) {
        mpsrvJNI.ActionRequest_title_set(this.swigCPtr, this, str);
    }

    public ActionRequest() {
        this(mpsrvJNI.new_ActionRequest__SWIG_0(), true);
    }

    public ActionRequest(@NonNull PYRActionRequestType pYRActionRequestType) {
        this(mpsrvJNI.new_ActionRequest__SWIG_1(pYRActionRequestType.swigValue()), true);
    }

    public ActionRequest(@NonNull PYRActionRequestType pYRActionRequestType, @Nullable String str, @Nullable String str2) {
        this(mpsrvJNI.new_ActionRequest__SWIG_2(pYRActionRequestType.swigValue(), str, str2), true);
    }

    public ActionRequest(@NonNull PYRActionRequestType pYRActionRequestType, @Nullable String str) {
        this(mpsrvJNI.new_ActionRequest__SWIG_3(pYRActionRequestType.swigValue(), str), true);
    }
}
