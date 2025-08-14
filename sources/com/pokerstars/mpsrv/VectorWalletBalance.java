package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorWalletBalance extends AbstractList<WalletBalance> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorWalletBalance(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(WalletBalance walletBalance) {
        mpsrvJNI.VectorWalletBalance_doAdd__SWIG_0(this.swigCPtr, this, WalletBalance.getCPtr(walletBalance), walletBalance);
    }

    private WalletBalance doGet(int i10) {
        return new WalletBalance(mpsrvJNI.VectorWalletBalance_doGet(this.swigCPtr, this, i10), false);
    }

    private WalletBalance doRemove(int i10) {
        return new WalletBalance(mpsrvJNI.VectorWalletBalance_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorWalletBalance_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private WalletBalance doSet(int i10, WalletBalance walletBalance) {
        return new WalletBalance(mpsrvJNI.VectorWalletBalance_doSet(this.swigCPtr, this, i10, WalletBalance.getCPtr(walletBalance), walletBalance), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorWalletBalance_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorWalletBalance vectorWalletBalance) {
        if (vectorWalletBalance == null) {
            return 0;
        }
        return vectorWalletBalance.swigCPtr;
    }

    protected static long swigRelease(VectorWalletBalance vectorWalletBalance) {
        if (vectorWalletBalance == null) {
            return 0;
        }
        if (vectorWalletBalance.swigCMemOwn) {
            long j10 = vectorWalletBalance.swigCPtr;
            vectorWalletBalance.swigCMemOwn = false;
            vectorWalletBalance.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorWalletBalance_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorWalletBalance_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorWalletBalance(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorWalletBalance_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorWalletBalance_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, WalletBalance walletBalance) {
        mpsrvJNI.VectorWalletBalance_doAdd__SWIG_1(this.swigCPtr, this, i10, WalletBalance.getCPtr(walletBalance), walletBalance);
    }

    public WalletBalance get(int i10) {
        return doGet(i10);
    }

    public WalletBalance remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public WalletBalance set(int i10, WalletBalance walletBalance) {
        return doSet(i10, walletBalance);
    }

    public boolean add(WalletBalance walletBalance) {
        this.modCount++;
        doAdd(walletBalance);
        return true;
    }

    public VectorWalletBalance(WalletBalance[] walletBalanceArr) {
        this();
        reserve((long) walletBalanceArr.length);
        for (WalletBalance add : walletBalanceArr) {
            add(add);
        }
    }

    public void add(int i10, WalletBalance walletBalance) {
        this.modCount++;
        doAdd(i10, walletBalance);
    }

    public VectorWalletBalance(Iterable<WalletBalance> iterable) {
        this();
        for (WalletBalance add : iterable) {
            add(add);
        }
    }

    public VectorWalletBalance() {
        this(mpsrvJNI.new_VectorWalletBalance__SWIG_0(), true);
    }

    public VectorWalletBalance(VectorWalletBalance vectorWalletBalance) {
        this(mpsrvJNI.new_VectorWalletBalance__SWIG_1(getCPtr(vectorWalletBalance), vectorWalletBalance), true);
    }

    public VectorWalletBalance(int i10, WalletBalance walletBalance) {
        this(mpsrvJNI.new_VectorWalletBalance__SWIG_2(i10, WalletBalance.getCPtr(walletBalance), walletBalance), true);
    }
}
