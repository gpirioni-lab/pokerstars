package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorAcceptanceCriterion extends AbstractList<AcceptanceCriterion> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorAcceptanceCriterion(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(AcceptanceCriterion acceptanceCriterion) {
        mpsrvJNI.VectorAcceptanceCriterion_doAdd__SWIG_0(this.swigCPtr, this, AcceptanceCriterion.getCPtr(acceptanceCriterion), acceptanceCriterion);
    }

    private AcceptanceCriterion doGet(int i10) {
        return new AcceptanceCriterion(mpsrvJNI.VectorAcceptanceCriterion_doGet(this.swigCPtr, this, i10), false);
    }

    private AcceptanceCriterion doRemove(int i10) {
        return new AcceptanceCriterion(mpsrvJNI.VectorAcceptanceCriterion_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorAcceptanceCriterion_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private AcceptanceCriterion doSet(int i10, AcceptanceCriterion acceptanceCriterion) {
        return new AcceptanceCriterion(mpsrvJNI.VectorAcceptanceCriterion_doSet(this.swigCPtr, this, i10, AcceptanceCriterion.getCPtr(acceptanceCriterion), acceptanceCriterion), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorAcceptanceCriterion_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorAcceptanceCriterion vectorAcceptanceCriterion) {
        if (vectorAcceptanceCriterion == null) {
            return 0;
        }
        return vectorAcceptanceCriterion.swigCPtr;
    }

    protected static long swigRelease(VectorAcceptanceCriterion vectorAcceptanceCriterion) {
        if (vectorAcceptanceCriterion == null) {
            return 0;
        }
        if (vectorAcceptanceCriterion.swigCMemOwn) {
            long j10 = vectorAcceptanceCriterion.swigCPtr;
            vectorAcceptanceCriterion.swigCMemOwn = false;
            vectorAcceptanceCriterion.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorAcceptanceCriterion_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorAcceptanceCriterion_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorAcceptanceCriterion(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorAcceptanceCriterion_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorAcceptanceCriterion_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, AcceptanceCriterion acceptanceCriterion) {
        mpsrvJNI.VectorAcceptanceCriterion_doAdd__SWIG_1(this.swigCPtr, this, i10, AcceptanceCriterion.getCPtr(acceptanceCriterion), acceptanceCriterion);
    }

    public AcceptanceCriterion get(int i10) {
        return doGet(i10);
    }

    public AcceptanceCriterion remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public AcceptanceCriterion set(int i10, AcceptanceCriterion acceptanceCriterion) {
        return doSet(i10, acceptanceCriterion);
    }

    public boolean add(AcceptanceCriterion acceptanceCriterion) {
        this.modCount++;
        doAdd(acceptanceCriterion);
        return true;
    }

    public VectorAcceptanceCriterion(AcceptanceCriterion[] acceptanceCriterionArr) {
        this();
        reserve((long) acceptanceCriterionArr.length);
        for (AcceptanceCriterion add : acceptanceCriterionArr) {
            add(add);
        }
    }

    public void add(int i10, AcceptanceCriterion acceptanceCriterion) {
        this.modCount++;
        doAdd(i10, acceptanceCriterion);
    }

    public VectorAcceptanceCriterion(Iterable<AcceptanceCriterion> iterable) {
        this();
        for (AcceptanceCriterion add : iterable) {
            add(add);
        }
    }

    public VectorAcceptanceCriterion() {
        this(mpsrvJNI.new_VectorAcceptanceCriterion__SWIG_0(), true);
    }

    public VectorAcceptanceCriterion(VectorAcceptanceCriterion vectorAcceptanceCriterion) {
        this(mpsrvJNI.new_VectorAcceptanceCriterion__SWIG_1(getCPtr(vectorAcceptanceCriterion), vectorAcceptanceCriterion), true);
    }

    public VectorAcceptanceCriterion(int i10, AcceptanceCriterion acceptanceCriterion) {
        this(mpsrvJNI.new_VectorAcceptanceCriterion__SWIG_2(i10, AcceptanceCriterion.getCPtr(acceptanceCriterion), acceptanceCriterion), true);
    }
}
