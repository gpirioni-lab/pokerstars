package com.pokerstars.mpsrv;

public class AcceptanceStatus {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AcceptanceStatus(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(AcceptanceStatus acceptanceStatus) {
        if (acceptanceStatus == null) {
            return 0;
        }
        return acceptanceStatus.swigCPtr;
    }

    protected static long swigRelease(AcceptanceStatus acceptanceStatus) {
        if (acceptanceStatus == null) {
            return 0;
        }
        if (acceptanceStatus.swigCMemOwn) {
            long j10 = acceptanceStatus.swigCPtr;
            acceptanceStatus.swigCMemOwn = false;
            acceptanceStatus.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_AcceptanceStatus(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean getAccepted() {
        return mpsrvJNI.AcceptanceStatus_accepted_get(this.swigCPtr, this);
    }

    public VectorAcceptanceCriterion getCriteria() {
        long AcceptanceStatus_criteria_get = mpsrvJNI.AcceptanceStatus_criteria_get(this.swigCPtr, this);
        if (AcceptanceStatus_criteria_get == 0) {
            return null;
        }
        return new VectorAcceptanceCriterion(AcceptanceStatus_criteria_get, false);
    }

    public void setAccepted(boolean z10) {
        mpsrvJNI.AcceptanceStatus_accepted_set(this.swigCPtr, this, z10);
    }

    public void setCriteria(VectorAcceptanceCriterion vectorAcceptanceCriterion) {
        mpsrvJNI.AcceptanceStatus_criteria_set(this.swigCPtr, this, VectorAcceptanceCriterion.getCPtr(vectorAcceptanceCriterion), vectorAcceptanceCriterion);
    }

    public AcceptanceStatus(boolean z10) {
        this(mpsrvJNI.new_AcceptanceStatus__SWIG_0(z10), true);
    }

    public AcceptanceStatus() {
        this(mpsrvJNI.new_AcceptanceStatus__SWIG_1(), true);
    }
}
