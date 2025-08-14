package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournAward extends AbstractList<TournAward> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournAward(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournAward tournAward) {
        mppokerJNI.VectorTournAward_doAdd__SWIG_0(this.swigCPtr, this, TournAward.getCPtr(tournAward), tournAward);
    }

    private TournAward doGet(int i10) {
        return new TournAward(mppokerJNI.VectorTournAward_doGet(this.swigCPtr, this, i10), false);
    }

    private TournAward doRemove(int i10) {
        return new TournAward(mppokerJNI.VectorTournAward_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournAward_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournAward doSet(int i10, TournAward tournAward) {
        return new TournAward(mppokerJNI.VectorTournAward_doSet(this.swigCPtr, this, i10, TournAward.getCPtr(tournAward), tournAward), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournAward_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournAward vectorTournAward) {
        if (vectorTournAward == null) {
            return 0;
        }
        return vectorTournAward.swigCPtr;
    }

    protected static long swigRelease(VectorTournAward vectorTournAward) {
        if (vectorTournAward == null) {
            return 0;
        }
        if (vectorTournAward.swigCMemOwn) {
            long j10 = vectorTournAward.swigCPtr;
            vectorTournAward.swigCMemOwn = false;
            vectorTournAward.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournAward_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournAward_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournAward(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournAward_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournAward_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournAward tournAward) {
        mppokerJNI.VectorTournAward_doAdd__SWIG_1(this.swigCPtr, this, i10, TournAward.getCPtr(tournAward), tournAward);
    }

    public TournAward get(int i10) {
        return doGet(i10);
    }

    public TournAward remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournAward set(int i10, TournAward tournAward) {
        return doSet(i10, tournAward);
    }

    public boolean add(TournAward tournAward) {
        this.modCount++;
        doAdd(tournAward);
        return true;
    }

    public VectorTournAward(TournAward[] tournAwardArr) {
        this();
        reserve((long) tournAwardArr.length);
        for (TournAward add : tournAwardArr) {
            add(add);
        }
    }

    public void add(int i10, TournAward tournAward) {
        this.modCount++;
        doAdd(i10, tournAward);
    }

    public VectorTournAward(Iterable<TournAward> iterable) {
        this();
        for (TournAward add : iterable) {
            add(add);
        }
    }

    public VectorTournAward() {
        this(mppokerJNI.new_VectorTournAward__SWIG_0(), true);
    }

    public VectorTournAward(VectorTournAward vectorTournAward) {
        this(mppokerJNI.new_VectorTournAward__SWIG_1(getCPtr(vectorTournAward), vectorTournAward), true);
    }

    public VectorTournAward(int i10, TournAward tournAward) {
        this(mppokerJNI.new_VectorTournAward__SWIG_2(i10, TournAward.getCPtr(tournAward), tournAward), true);
    }
}
