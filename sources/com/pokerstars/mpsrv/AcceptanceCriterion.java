package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class AcceptanceCriterion {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AcceptanceCriterion(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(AcceptanceCriterion acceptanceCriterion) {
        if (acceptanceCriterion == null) {
            return 0;
        }
        return acceptanceCriterion.swigCPtr;
    }

    protected static long swigRelease(AcceptanceCriterion acceptanceCriterion) {
        if (acceptanceCriterion == null) {
            return 0;
        }
        if (acceptanceCriterion.swigCMemOwn) {
            long j10 = acceptanceCriterion.swigCPtr;
            acceptanceCriterion.swigCMemOwn = false;
            acceptanceCriterion.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_AcceptanceCriterion(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Error getError() {
        long AcceptanceCriterion_error_get = mpsrvJNI.AcceptanceCriterion_error_get(this.swigCPtr, this);
        if (AcceptanceCriterion_error_get == 0) {
            return null;
        }
        return new Error(AcceptanceCriterion_error_get, false);
    }

    @NonNull
    public String getLabel() {
        return mpsrvJNI.AcceptanceCriterion_label_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRAcceptanceCriterionType getType() {
        return PYRAcceptanceCriterionType.swigToEnum(mpsrvJNI.AcceptanceCriterion_type_get(this.swigCPtr, this));
    }

    public void setError(Error error) {
        mpsrvJNI.AcceptanceCriterion_error_set(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void setLabel(@NonNull String str) {
        mpsrvJNI.AcceptanceCriterion_label_set(this.swigCPtr, this, str);
    }

    public void setType(@NonNull PYRAcceptanceCriterionType pYRAcceptanceCriterionType) {
        mpsrvJNI.AcceptanceCriterion_type_set(this.swigCPtr, this, pYRAcceptanceCriterionType.swigValue());
    }

    public AcceptanceCriterion() {
        this(mpsrvJNI.new_AcceptanceCriterion(), true);
    }
}
