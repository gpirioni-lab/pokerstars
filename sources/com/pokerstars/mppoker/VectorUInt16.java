package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorUInt16 extends AbstractList<Integer> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorUInt16(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(int i10) {
        mppokerJNI.VectorUInt16_doAdd__SWIG_0(this.swigCPtr, this, i10);
    }

    private int doGet(int i10) {
        return mppokerJNI.VectorUInt16_doGet(this.swigCPtr, this, i10);
    }

    private int doRemove(int i10) {
        return mppokerJNI.VectorUInt16_doRemove(this.swigCPtr, this, i10);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorUInt16_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private int doSet(int i10, int i11) {
        return mppokerJNI.VectorUInt16_doSet(this.swigCPtr, this, i10, i11);
    }

    private int doSize() {
        return mppokerJNI.VectorUInt16_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorUInt16 vectorUInt16) {
        if (vectorUInt16 == null) {
            return 0;
        }
        return vectorUInt16.swigCPtr;
    }

    protected static long swigRelease(VectorUInt16 vectorUInt16) {
        if (vectorUInt16 == null) {
            return 0;
        }
        if (vectorUInt16.swigCMemOwn) {
            long j10 = vectorUInt16.swigCPtr;
            vectorUInt16.swigCMemOwn = false;
            vectorUInt16.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorUInt16_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorUInt16_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorUInt16(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorUInt16_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorUInt16_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, int i11) {
        mppokerJNI.VectorUInt16_doAdd__SWIG_1(this.swigCPtr, this, i10, i11);
    }

    public Integer get(int i10) {
        return Integer.valueOf(doGet(i10));
    }

    public Integer remove(int i10) {
        this.modCount++;
        return Integer.valueOf(doRemove(i10));
    }

    public Integer set(int i10, Integer num) {
        return Integer.valueOf(doSet(i10, num.intValue()));
    }

    public boolean add(Integer num) {
        this.modCount++;
        doAdd(num.intValue());
        return true;
    }

    public VectorUInt16(int[] iArr) {
        this();
        reserve((long) iArr.length);
        for (int valueOf : iArr) {
            add(Integer.valueOf(valueOf));
        }
    }

    public void add(int i10, Integer num) {
        this.modCount++;
        doAdd(i10, num.intValue());
    }

    public VectorUInt16(Iterable<Integer> iterable) {
        this();
        for (Integer intValue : iterable) {
            add(Integer.valueOf(intValue.intValue()));
        }
    }

    public VectorUInt16() {
        this(mppokerJNI.new_VectorUInt16__SWIG_0(), true);
    }

    public VectorUInt16(VectorUInt16 vectorUInt16) {
        this(mppokerJNI.new_VectorUInt16__SWIG_1(getCPtr(vectorUInt16), vectorUInt16), true);
    }

    public VectorUInt16(int i10, int i11) {
        this(mppokerJNI.new_VectorUInt16__SWIG_2(i10, i11), true);
    }
}
