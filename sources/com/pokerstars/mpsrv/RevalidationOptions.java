package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class RevalidationOptions {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected RevalidationOptions(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(RevalidationOptions revalidationOptions) {
        if (revalidationOptions == null) {
            return 0;
        }
        return revalidationOptions.swigCPtr;
    }

    protected static long swigRelease(RevalidationOptions revalidationOptions) {
        if (revalidationOptions == null) {
            return 0;
        }
        if (revalidationOptions.swigCMemOwn) {
            long j10 = revalidationOptions.swigCPtr;
            revalidationOptions.swigCMemOwn = false;
            revalidationOptions.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_RevalidationOptions(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public VectorString getChallengeQuestions() {
        long RevalidationOptions_challengeQuestions_get = mpsrvJNI.RevalidationOptions_challengeQuestions_get(this.swigCPtr, this);
        if (RevalidationOptions_challengeQuestions_get == 0) {
            return null;
        }
        return new VectorString(RevalidationOptions_challengeQuestions_get, false);
    }

    @NonNull
    public String getPhoneMask() {
        return mpsrvJNI.RevalidationOptions_phoneMask_get(this.swigCPtr, this);
    }

    public VectorRevalidationMethod getRevalidationMethods() {
        long RevalidationOptions_revalidationMethods_get = mpsrvJNI.RevalidationOptions_revalidationMethods_get(this.swigCPtr, this);
        if (RevalidationOptions_revalidationMethods_get == 0) {
            return null;
        }
        return new VectorRevalidationMethod(RevalidationOptions_revalidationMethods_get, false);
    }

    public void setChallengeQuestions(VectorString vectorString) {
        mpsrvJNI.RevalidationOptions_challengeQuestions_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public void setPhoneMask(@NonNull String str) {
        mpsrvJNI.RevalidationOptions_phoneMask_set(this.swigCPtr, this, str);
    }

    public void setRevalidationMethods(VectorRevalidationMethod vectorRevalidationMethod) {
        mpsrvJNI.RevalidationOptions_revalidationMethods_set(this.swigCPtr, this, VectorRevalidationMethod.getCPtr(vectorRevalidationMethod), vectorRevalidationMethod);
    }

    public RevalidationOptions() {
        this(mpsrvJNI.new_RevalidationOptions(), true);
    }
}
