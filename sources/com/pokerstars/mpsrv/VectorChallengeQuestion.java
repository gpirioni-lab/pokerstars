package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorChallengeQuestion extends AbstractList<ChallengeQuestion> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorChallengeQuestion(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ChallengeQuestion challengeQuestion) {
        mpsrvJNI.VectorChallengeQuestion_doAdd__SWIG_0(this.swigCPtr, this, ChallengeQuestion.getCPtr(challengeQuestion), challengeQuestion);
    }

    private ChallengeQuestion doGet(int i10) {
        return new ChallengeQuestion(mpsrvJNI.VectorChallengeQuestion_doGet(this.swigCPtr, this, i10), false);
    }

    private ChallengeQuestion doRemove(int i10) {
        return new ChallengeQuestion(mpsrvJNI.VectorChallengeQuestion_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorChallengeQuestion_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ChallengeQuestion doSet(int i10, ChallengeQuestion challengeQuestion) {
        return new ChallengeQuestion(mpsrvJNI.VectorChallengeQuestion_doSet(this.swigCPtr, this, i10, ChallengeQuestion.getCPtr(challengeQuestion), challengeQuestion), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorChallengeQuestion_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorChallengeQuestion vectorChallengeQuestion) {
        if (vectorChallengeQuestion == null) {
            return 0;
        }
        return vectorChallengeQuestion.swigCPtr;
    }

    protected static long swigRelease(VectorChallengeQuestion vectorChallengeQuestion) {
        if (vectorChallengeQuestion == null) {
            return 0;
        }
        if (vectorChallengeQuestion.swigCMemOwn) {
            long j10 = vectorChallengeQuestion.swigCPtr;
            vectorChallengeQuestion.swigCMemOwn = false;
            vectorChallengeQuestion.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorChallengeQuestion_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorChallengeQuestion_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorChallengeQuestion(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorChallengeQuestion_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorChallengeQuestion_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ChallengeQuestion challengeQuestion) {
        mpsrvJNI.VectorChallengeQuestion_doAdd__SWIG_1(this.swigCPtr, this, i10, ChallengeQuestion.getCPtr(challengeQuestion), challengeQuestion);
    }

    public ChallengeQuestion get(int i10) {
        return doGet(i10);
    }

    public ChallengeQuestion remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ChallengeQuestion set(int i10, ChallengeQuestion challengeQuestion) {
        return doSet(i10, challengeQuestion);
    }

    public boolean add(ChallengeQuestion challengeQuestion) {
        this.modCount++;
        doAdd(challengeQuestion);
        return true;
    }

    public VectorChallengeQuestion(ChallengeQuestion[] challengeQuestionArr) {
        this();
        reserve((long) challengeQuestionArr.length);
        for (ChallengeQuestion add : challengeQuestionArr) {
            add(add);
        }
    }

    public void add(int i10, ChallengeQuestion challengeQuestion) {
        this.modCount++;
        doAdd(i10, challengeQuestion);
    }

    public VectorChallengeQuestion(Iterable<ChallengeQuestion> iterable) {
        this();
        for (ChallengeQuestion add : iterable) {
            add(add);
        }
    }

    public VectorChallengeQuestion() {
        this(mpsrvJNI.new_VectorChallengeQuestion__SWIG_0(), true);
    }

    public VectorChallengeQuestion(VectorChallengeQuestion vectorChallengeQuestion) {
        this(mpsrvJNI.new_VectorChallengeQuestion__SWIG_1(getCPtr(vectorChallengeQuestion), vectorChallengeQuestion), true);
    }

    public VectorChallengeQuestion(int i10, ChallengeQuestion challengeQuestion) {
        this(mpsrvJNI.new_VectorChallengeQuestion__SWIG_2(i10, ChallengeQuestion.getCPtr(challengeQuestion), challengeQuestion), true);
    }
}
