package com.pokerstars.mppoker;

import com.pokerstars.mppoker.TournamentProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorMultidayTourn extends AbstractList<TournamentProvider.MultidayTourn> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorMultidayTourn(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournamentProvider.MultidayTourn multidayTourn) {
        mppokerJNI.VectorMultidayTourn_doAdd__SWIG_0(this.swigCPtr, this, TournamentProvider.MultidayTourn.getCPtr(multidayTourn), multidayTourn);
    }

    private TournamentProvider.MultidayTourn doGet(int i10) {
        return new TournamentProvider.MultidayTourn(mppokerJNI.VectorMultidayTourn_doGet(this.swigCPtr, this, i10), false);
    }

    private TournamentProvider.MultidayTourn doRemove(int i10) {
        return new TournamentProvider.MultidayTourn(mppokerJNI.VectorMultidayTourn_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorMultidayTourn_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournamentProvider.MultidayTourn doSet(int i10, TournamentProvider.MultidayTourn multidayTourn) {
        return new TournamentProvider.MultidayTourn(mppokerJNI.VectorMultidayTourn_doSet(this.swigCPtr, this, i10, TournamentProvider.MultidayTourn.getCPtr(multidayTourn), multidayTourn), true);
    }

    private int doSize() {
        return mppokerJNI.VectorMultidayTourn_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorMultidayTourn vectorMultidayTourn) {
        if (vectorMultidayTourn == null) {
            return 0;
        }
        return vectorMultidayTourn.swigCPtr;
    }

    protected static long swigRelease(VectorMultidayTourn vectorMultidayTourn) {
        if (vectorMultidayTourn == null) {
            return 0;
        }
        if (vectorMultidayTourn.swigCMemOwn) {
            long j10 = vectorMultidayTourn.swigCPtr;
            vectorMultidayTourn.swigCMemOwn = false;
            vectorMultidayTourn.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorMultidayTourn_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorMultidayTourn_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorMultidayTourn(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorMultidayTourn_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorMultidayTourn_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournamentProvider.MultidayTourn multidayTourn) {
        mppokerJNI.VectorMultidayTourn_doAdd__SWIG_1(this.swigCPtr, this, i10, TournamentProvider.MultidayTourn.getCPtr(multidayTourn), multidayTourn);
    }

    public TournamentProvider.MultidayTourn get(int i10) {
        return doGet(i10);
    }

    public TournamentProvider.MultidayTourn remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournamentProvider.MultidayTourn set(int i10, TournamentProvider.MultidayTourn multidayTourn) {
        return doSet(i10, multidayTourn);
    }

    public boolean add(TournamentProvider.MultidayTourn multidayTourn) {
        this.modCount++;
        doAdd(multidayTourn);
        return true;
    }

    public VectorMultidayTourn(TournamentProvider.MultidayTourn[] multidayTournArr) {
        this();
        reserve((long) multidayTournArr.length);
        for (TournamentProvider.MultidayTourn add : multidayTournArr) {
            add(add);
        }
    }

    public void add(int i10, TournamentProvider.MultidayTourn multidayTourn) {
        this.modCount++;
        doAdd(i10, multidayTourn);
    }

    public VectorMultidayTourn(Iterable<TournamentProvider.MultidayTourn> iterable) {
        this();
        for (TournamentProvider.MultidayTourn add : iterable) {
            add(add);
        }
    }

    public VectorMultidayTourn() {
        this(mppokerJNI.new_VectorMultidayTourn__SWIG_0(), true);
    }

    public VectorMultidayTourn(VectorMultidayTourn vectorMultidayTourn) {
        this(mppokerJNI.new_VectorMultidayTourn__SWIG_1(getCPtr(vectorMultidayTourn), vectorMultidayTourn), true);
    }

    public VectorMultidayTourn(int i10, TournamentProvider.MultidayTourn multidayTourn) {
        this(mppokerJNI.new_VectorMultidayTourn__SWIG_2(i10, TournamentProvider.MultidayTourn.getCPtr(multidayTourn), multidayTourn), true);
    }
}
