package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorInt64 extends AbstractList<Long> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorInt64(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(long j10) {
        mppokerJNI.VectorInt64_doAdd__SWIG_0(this.swigCPtr, this, j10);
    }

    private long doGet(int i10) {
        return mppokerJNI.VectorInt64_doGet(this.swigCPtr, this, i10);
    }

    private long doRemove(int i10) {
        return mppokerJNI.VectorInt64_doRemove(this.swigCPtr, this, i10);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorInt64_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private long doSet(int i10, long j10) {
        return mppokerJNI.VectorInt64_doSet(this.swigCPtr, this, i10, j10);
    }

    private int doSize() {
        return mppokerJNI.VectorInt64_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorInt64 vectorInt64) {
        if (vectorInt64 == null) {
            return 0;
        }
        return vectorInt64.swigCPtr;
    }

    protected static long swigRelease(VectorInt64 vectorInt64) {
        if (vectorInt64 == null) {
            return 0;
        }
        if (vectorInt64.swigCMemOwn) {
            long j10 = vectorInt64.swigCPtr;
            vectorInt64.swigCMemOwn = false;
            vectorInt64.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorInt64_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorInt64_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorInt64(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorInt64_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorInt64_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, long j10) {
        mppokerJNI.VectorInt64_doAdd__SWIG_1(this.swigCPtr, this, i10, j10);
    }

    public Long get(int i10) {
        return Long.valueOf(doGet(i10));
    }

    public Long remove(int i10) {
        this.modCount++;
        return Long.valueOf(doRemove(i10));
    }

    public Long set(int i10, Long l10) {
        return Long.valueOf(doSet(i10, l10.longValue()));
    }

    public boolean add(Long l10) {
        this.modCount++;
        doAdd(l10.longValue());
        return true;
    }

    public VectorInt64(long[] jArr) {
        this();
        reserve((long) jArr.length);
        for (long valueOf : jArr) {
            add(Long.valueOf(valueOf));
        }
    }

    public void add(int i10, Long l10) {
        this.modCount++;
        doAdd(i10, l10.longValue());
    }

    public VectorInt64(Iterable<Long> iterable) {
        this();
        for (Long longValue : iterable) {
            add(Long.valueOf(longValue.longValue()));
        }
    }

    public VectorInt64() {
        this(mppokerJNI.new_VectorInt64__SWIG_0(), true);
    }

    public VectorInt64(VectorInt64 vectorInt64) {
        this(mppokerJNI.new_VectorInt64__SWIG_1(getCPtr(vectorInt64), vectorInt64), true);
    }

    public VectorInt64(int i10, long j10) {
        this(mppokerJNI.new_VectorInt64__SWIG_2(i10, j10), true);
    }
}
