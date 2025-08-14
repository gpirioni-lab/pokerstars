package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class ChallengeQuestion {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ChallengeQuestion(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ChallengeQuestion challengeQuestion) {
        if (challengeQuestion == null) {
            return 0;
        }
        return challengeQuestion.swigCPtr;
    }

    protected static long swigRelease(ChallengeQuestion challengeQuestion) {
        if (challengeQuestion == null) {
            return 0;
        }
        if (challengeQuestion.swigCMemOwn) {
            long j10 = challengeQuestion.swigCPtr;
            challengeQuestion.swigCMemOwn = false;
            challengeQuestion.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_ChallengeQuestion(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getId() {
        return mpsrvJNI.ChallengeQuestion_id_get(this.swigCPtr, this);
    }

    @NonNull
    public String getQuestion() {
        return mpsrvJNI.ChallengeQuestion_question_get(this.swigCPtr, this);
    }

    public void setId(long j10) {
        mpsrvJNI.ChallengeQuestion_id_set(this.swigCPtr, this, j10);
    }

    public void setQuestion(@NonNull String str) {
        mpsrvJNI.ChallengeQuestion_question_set(this.swigCPtr, this, str);
    }

    public ChallengeQuestion() {
        this(mpsrvJNI.new_ChallengeQuestion(), true);
    }
}
