package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorUInt32 extends AbstractList<Long> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorUInt32(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(long j10) {
        mppokerJNI.VectorUInt32_doAdd__SWIG_0(this.swigCPtr, this, j10);
    }

    private long doGet(int i10) {
        return mppokerJNI.VectorUInt32_doGet(this.swigCPtr, this, i10);
    }

    private long doRemove(int i10) {
        return mppokerJNI.VectorUInt32_doRemove(this.swigCPtr, this, i10);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorUInt32_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private long doSet(int i10, long j10) {
        return mppokerJNI.VectorUInt32_doSet(this.swigCPtr, this, i10, j10);
    }

    private int doSize() {
        return mppokerJNI.VectorUInt32_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorUInt32 vectorUInt32) {
        if (vectorUInt32 == null) {
            return 0;
        }
        return vectorUInt32.swigCPtr;
    }

    protected static long swigRelease(VectorUInt32 vectorUInt32) {
        if (vectorUInt32 == null) {
            return 0;
        }
        if (vectorUInt32.swigCMemOwn) {
            long j10 = vectorUInt32.swigCPtr;
            vectorUInt32.swigCMemOwn = false;
            vectorUInt32.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorUInt32_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorUInt32_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorUInt32(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorUInt32_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorUInt32_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, long j10) {
        mppokerJNI.VectorUInt32_doAdd__SWIG_1(this.swigCPtr, this, i10, j10);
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

    public VectorUInt32(long[] jArr) {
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

    public VectorUInt32(Iterable<Long> iterable) {
        this();
        for (Long longValue : iterable) {
            add(Long.valueOf(longValue.longValue()));
        }
    }

    public VectorUInt32() {
        this(mppokerJNI.new_VectorUInt32__SWIG_0(), true);
    }

    public VectorUInt32(VectorUInt32 vectorUInt32) {
        this(mppokerJNI.new_VectorUInt32__SWIG_1(getCPtr(vectorUInt32), vectorUInt32), true);
    }

    public VectorUInt32(int i10, long j10) {
        this(mppokerJNI.new_VectorUInt32__SWIG_2(i10, j10), true);
    }
}
