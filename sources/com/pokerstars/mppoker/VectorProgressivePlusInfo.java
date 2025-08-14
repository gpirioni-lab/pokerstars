package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorProgressivePlusInfo extends AbstractList<ProgressivePlusInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorProgressivePlusInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ProgressivePlusInfo progressivePlusInfo) {
        mppokerJNI.VectorProgressivePlusInfo_doAdd__SWIG_0(this.swigCPtr, this, ProgressivePlusInfo.getCPtr(progressivePlusInfo), progressivePlusInfo);
    }

    private ProgressivePlusInfo doGet(int i10) {
        return new ProgressivePlusInfo(mppokerJNI.VectorProgressivePlusInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private ProgressivePlusInfo doRemove(int i10) {
        return new ProgressivePlusInfo(mppokerJNI.VectorProgressivePlusInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorProgressivePlusInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ProgressivePlusInfo doSet(int i10, ProgressivePlusInfo progressivePlusInfo) {
        return new ProgressivePlusInfo(mppokerJNI.VectorProgressivePlusInfo_doSet(this.swigCPtr, this, i10, ProgressivePlusInfo.getCPtr(progressivePlusInfo), progressivePlusInfo), true);
    }

    private int doSize() {
        return mppokerJNI.VectorProgressivePlusInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorProgressivePlusInfo vectorProgressivePlusInfo) {
        if (vectorProgressivePlusInfo == null) {
            return 0;
        }
        return vectorProgressivePlusInfo.swigCPtr;
    }

    protected static long swigRelease(VectorProgressivePlusInfo vectorProgressivePlusInfo) {
        if (vectorProgressivePlusInfo == null) {
            return 0;
        }
        if (vectorProgressivePlusInfo.swigCMemOwn) {
            long j10 = vectorProgressivePlusInfo.swigCPtr;
            vectorProgressivePlusInfo.swigCMemOwn = false;
            vectorProgressivePlusInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorProgressivePlusInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorProgressivePlusInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorProgressivePlusInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorProgressivePlusInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorProgressivePlusInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ProgressivePlusInfo progressivePlusInfo) {
        mppokerJNI.VectorProgressivePlusInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, ProgressivePlusInfo.getCPtr(progressivePlusInfo), progressivePlusInfo);
    }

    public ProgressivePlusInfo get(int i10) {
        return doGet(i10);
    }

    public ProgressivePlusInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ProgressivePlusInfo set(int i10, ProgressivePlusInfo progressivePlusInfo) {
        return doSet(i10, progressivePlusInfo);
    }

    public boolean add(ProgressivePlusInfo progressivePlusInfo) {
        this.modCount++;
        doAdd(progressivePlusInfo);
        return true;
    }

    public VectorProgressivePlusInfo(ProgressivePlusInfo[] progressivePlusInfoArr) {
        this();
        reserve((long) progressivePlusInfoArr.length);
        for (ProgressivePlusInfo add : progressivePlusInfoArr) {
            add(add);
        }
    }

    public void add(int i10, ProgressivePlusInfo progressivePlusInfo) {
        this.modCount++;
        doAdd(i10, progressivePlusInfo);
    }

    public VectorProgressivePlusInfo(Iterable<ProgressivePlusInfo> iterable) {
        this();
        for (ProgressivePlusInfo add : iterable) {
            add(add);
        }
    }

    public VectorProgressivePlusInfo() {
        this(mppokerJNI.new_VectorProgressivePlusInfo__SWIG_0(), true);
    }

    public VectorProgressivePlusInfo(VectorProgressivePlusInfo vectorProgressivePlusInfo) {
        this(mppokerJNI.new_VectorProgressivePlusInfo__SWIG_1(getCPtr(vectorProgressivePlusInfo), vectorProgressivePlusInfo), true);
    }

    public VectorProgressivePlusInfo(int i10, ProgressivePlusInfo progressivePlusInfo) {
        this(mppokerJNI.new_VectorProgressivePlusInfo__SWIG_2(i10, ProgressivePlusInfo.getCPtr(progressivePlusInfo), progressivePlusInfo), true);
    }
}
