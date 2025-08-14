package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorLimitInfo extends AbstractList<LimitInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorLimitInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(LimitInfo limitInfo) {
        mpsrvJNI.VectorLimitInfo_doAdd__SWIG_0(this.swigCPtr, this, LimitInfo.getCPtr(limitInfo), limitInfo);
    }

    private LimitInfo doGet(int i10) {
        return new LimitInfo(mpsrvJNI.VectorLimitInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private LimitInfo doRemove(int i10) {
        return new LimitInfo(mpsrvJNI.VectorLimitInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorLimitInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private LimitInfo doSet(int i10, LimitInfo limitInfo) {
        return new LimitInfo(mpsrvJNI.VectorLimitInfo_doSet(this.swigCPtr, this, i10, LimitInfo.getCPtr(limitInfo), limitInfo), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorLimitInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorLimitInfo vectorLimitInfo) {
        if (vectorLimitInfo == null) {
            return 0;
        }
        return vectorLimitInfo.swigCPtr;
    }

    protected static long swigRelease(VectorLimitInfo vectorLimitInfo) {
        if (vectorLimitInfo == null) {
            return 0;
        }
        if (vectorLimitInfo.swigCMemOwn) {
            long j10 = vectorLimitInfo.swigCPtr;
            vectorLimitInfo.swigCMemOwn = false;
            vectorLimitInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorLimitInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorLimitInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorLimitInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorLimitInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorLimitInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, LimitInfo limitInfo) {
        mpsrvJNI.VectorLimitInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, LimitInfo.getCPtr(limitInfo), limitInfo);
    }

    public LimitInfo get(int i10) {
        return doGet(i10);
    }

    public LimitInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public LimitInfo set(int i10, LimitInfo limitInfo) {
        return doSet(i10, limitInfo);
    }

    public boolean add(LimitInfo limitInfo) {
        this.modCount++;
        doAdd(limitInfo);
        return true;
    }

    public VectorLimitInfo(LimitInfo[] limitInfoArr) {
        this();
        reserve((long) limitInfoArr.length);
        for (LimitInfo add : limitInfoArr) {
            add(add);
        }
    }

    public void add(int i10, LimitInfo limitInfo) {
        this.modCount++;
        doAdd(i10, limitInfo);
    }

    public VectorLimitInfo(Iterable<LimitInfo> iterable) {
        this();
        for (LimitInfo add : iterable) {
            add(add);
        }
    }

    public VectorLimitInfo() {
        this(mpsrvJNI.new_VectorLimitInfo__SWIG_0(), true);
    }

    public VectorLimitInfo(VectorLimitInfo vectorLimitInfo) {
        this(mpsrvJNI.new_VectorLimitInfo__SWIG_1(getCPtr(vectorLimitInfo), vectorLimitInfo), true);
    }

    public VectorLimitInfo(int i10, LimitInfo limitInfo) {
        this(mpsrvJNI.new_VectorLimitInfo__SWIG_2(i10, LimitInfo.getCPtr(limitInfo), limitInfo), true);
    }
}
