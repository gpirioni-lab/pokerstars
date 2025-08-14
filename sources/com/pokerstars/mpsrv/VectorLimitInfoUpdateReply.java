package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorLimitInfoUpdateReply extends AbstractList<LimitInfoUpdateReply> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorLimitInfoUpdateReply(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(LimitInfoUpdateReply limitInfoUpdateReply) {
        mpsrvJNI.VectorLimitInfoUpdateReply_doAdd__SWIG_0(this.swigCPtr, this, LimitInfoUpdateReply.getCPtr(limitInfoUpdateReply), limitInfoUpdateReply);
    }

    private LimitInfoUpdateReply doGet(int i10) {
        return new LimitInfoUpdateReply(mpsrvJNI.VectorLimitInfoUpdateReply_doGet(this.swigCPtr, this, i10), false);
    }

    private LimitInfoUpdateReply doRemove(int i10) {
        return new LimitInfoUpdateReply(mpsrvJNI.VectorLimitInfoUpdateReply_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorLimitInfoUpdateReply_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private LimitInfoUpdateReply doSet(int i10, LimitInfoUpdateReply limitInfoUpdateReply) {
        return new LimitInfoUpdateReply(mpsrvJNI.VectorLimitInfoUpdateReply_doSet(this.swigCPtr, this, i10, LimitInfoUpdateReply.getCPtr(limitInfoUpdateReply), limitInfoUpdateReply), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorLimitInfoUpdateReply_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
        if (vectorLimitInfoUpdateReply == null) {
            return 0;
        }
        return vectorLimitInfoUpdateReply.swigCPtr;
    }

    protected static long swigRelease(VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
        if (vectorLimitInfoUpdateReply == null) {
            return 0;
        }
        if (vectorLimitInfoUpdateReply.swigCMemOwn) {
            long j10 = vectorLimitInfoUpdateReply.swigCPtr;
            vectorLimitInfoUpdateReply.swigCMemOwn = false;
            vectorLimitInfoUpdateReply.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorLimitInfoUpdateReply_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorLimitInfoUpdateReply_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorLimitInfoUpdateReply(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorLimitInfoUpdateReply_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorLimitInfoUpdateReply_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, LimitInfoUpdateReply limitInfoUpdateReply) {
        mpsrvJNI.VectorLimitInfoUpdateReply_doAdd__SWIG_1(this.swigCPtr, this, i10, LimitInfoUpdateReply.getCPtr(limitInfoUpdateReply), limitInfoUpdateReply);
    }

    public LimitInfoUpdateReply get(int i10) {
        return doGet(i10);
    }

    public LimitInfoUpdateReply remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public LimitInfoUpdateReply set(int i10, LimitInfoUpdateReply limitInfoUpdateReply) {
        return doSet(i10, limitInfoUpdateReply);
    }

    public boolean add(LimitInfoUpdateReply limitInfoUpdateReply) {
        this.modCount++;
        doAdd(limitInfoUpdateReply);
        return true;
    }

    public VectorLimitInfoUpdateReply(LimitInfoUpdateReply[] limitInfoUpdateReplyArr) {
        this();
        reserve((long) limitInfoUpdateReplyArr.length);
        for (LimitInfoUpdateReply add : limitInfoUpdateReplyArr) {
            add(add);
        }
    }

    public void add(int i10, LimitInfoUpdateReply limitInfoUpdateReply) {
        this.modCount++;
        doAdd(i10, limitInfoUpdateReply);
    }

    public VectorLimitInfoUpdateReply(Iterable<LimitInfoUpdateReply> iterable) {
        this();
        for (LimitInfoUpdateReply add : iterable) {
            add(add);
        }
    }

    public VectorLimitInfoUpdateReply() {
        this(mpsrvJNI.new_VectorLimitInfoUpdateReply__SWIG_0(), true);
    }

    public VectorLimitInfoUpdateReply(VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
        this(mpsrvJNI.new_VectorLimitInfoUpdateReply__SWIG_1(getCPtr(vectorLimitInfoUpdateReply), vectorLimitInfoUpdateReply), true);
    }

    public VectorLimitInfoUpdateReply(int i10, LimitInfoUpdateReply limitInfoUpdateReply) {
        this(mpsrvJNI.new_VectorLimitInfoUpdateReply__SWIG_2(i10, LimitInfoUpdateReply.getCPtr(limitInfoUpdateReply), limitInfoUpdateReply), true);
    }
}
