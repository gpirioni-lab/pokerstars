package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorCurrencyBalance extends AbstractList<CurrencyBalance> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorCurrencyBalance(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(CurrencyBalance currencyBalance) {
        mppokerJNI.VectorCurrencyBalance_doAdd__SWIG_0(this.swigCPtr, this, CurrencyBalance.getCPtr(currencyBalance), currencyBalance);
    }

    private CurrencyBalance doGet(int i10) {
        return new CurrencyBalance(mppokerJNI.VectorCurrencyBalance_doGet(this.swigCPtr, this, i10), false);
    }

    private CurrencyBalance doRemove(int i10) {
        return new CurrencyBalance(mppokerJNI.VectorCurrencyBalance_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorCurrencyBalance_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private CurrencyBalance doSet(int i10, CurrencyBalance currencyBalance) {
        return new CurrencyBalance(mppokerJNI.VectorCurrencyBalance_doSet(this.swigCPtr, this, i10, CurrencyBalance.getCPtr(currencyBalance), currencyBalance), true);
    }

    private int doSize() {
        return mppokerJNI.VectorCurrencyBalance_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorCurrencyBalance vectorCurrencyBalance) {
        if (vectorCurrencyBalance == null) {
            return 0;
        }
        return vectorCurrencyBalance.swigCPtr;
    }

    protected static long swigRelease(VectorCurrencyBalance vectorCurrencyBalance) {
        if (vectorCurrencyBalance == null) {
            return 0;
        }
        if (vectorCurrencyBalance.swigCMemOwn) {
            long j10 = vectorCurrencyBalance.swigCPtr;
            vectorCurrencyBalance.swigCMemOwn = false;
            vectorCurrencyBalance.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorCurrencyBalance_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorCurrencyBalance_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorCurrencyBalance(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorCurrencyBalance_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorCurrencyBalance_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, CurrencyBalance currencyBalance) {
        mppokerJNI.VectorCurrencyBalance_doAdd__SWIG_1(this.swigCPtr, this, i10, CurrencyBalance.getCPtr(currencyBalance), currencyBalance);
    }

    public CurrencyBalance get(int i10) {
        return doGet(i10);
    }

    public CurrencyBalance remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public CurrencyBalance set(int i10, CurrencyBalance currencyBalance) {
        return doSet(i10, currencyBalance);
    }

    public boolean add(CurrencyBalance currencyBalance) {
        this.modCount++;
        doAdd(currencyBalance);
        return true;
    }

    public VectorCurrencyBalance(CurrencyBalance[] currencyBalanceArr) {
        this();
        reserve((long) currencyBalanceArr.length);
        for (CurrencyBalance add : currencyBalanceArr) {
            add(add);
        }
    }

    public void add(int i10, CurrencyBalance currencyBalance) {
        this.modCount++;
        doAdd(i10, currencyBalance);
    }

    public VectorCurrencyBalance(Iterable<CurrencyBalance> iterable) {
        this();
        for (CurrencyBalance add : iterable) {
            add(add);
        }
    }

    public VectorCurrencyBalance() {
        this(mppokerJNI.new_VectorCurrencyBalance__SWIG_0(), true);
    }

    public VectorCurrencyBalance(VectorCurrencyBalance vectorCurrencyBalance) {
        this(mppokerJNI.new_VectorCurrencyBalance__SWIG_1(getCPtr(vectorCurrencyBalance), vectorCurrencyBalance), true);
    }

    public VectorCurrencyBalance(int i10, CurrencyBalance currencyBalance) {
        this(mppokerJNI.new_VectorCurrencyBalance__SWIG_2(i10, CurrencyBalance.getCPtr(currencyBalance), currencyBalance), true);
    }
}
