package com.pokerstars.mppoker;

import com.pokerstars.mppoker.ProgressivePlusProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorProgressivePlusEntry extends AbstractList<ProgressivePlusProvider.ProgressivePlusEntry> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorProgressivePlusEntry(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        mppokerJNI.VectorProgressivePlusEntry_doAdd__SWIG_0(this.swigCPtr, this, ProgressivePlusProvider.ProgressivePlusEntry.getCPtr(progressivePlusEntry), progressivePlusEntry);
    }

    private ProgressivePlusProvider.ProgressivePlusEntry doGet(int i10) {
        return new ProgressivePlusProvider.ProgressivePlusEntry(mppokerJNI.VectorProgressivePlusEntry_doGet(this.swigCPtr, this, i10), false);
    }

    private ProgressivePlusProvider.ProgressivePlusEntry doRemove(int i10) {
        return new ProgressivePlusProvider.ProgressivePlusEntry(mppokerJNI.VectorProgressivePlusEntry_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorProgressivePlusEntry_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ProgressivePlusProvider.ProgressivePlusEntry doSet(int i10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        return new ProgressivePlusProvider.ProgressivePlusEntry(mppokerJNI.VectorProgressivePlusEntry_doSet(this.swigCPtr, this, i10, ProgressivePlusProvider.ProgressivePlusEntry.getCPtr(progressivePlusEntry), progressivePlusEntry), true);
    }

    private int doSize() {
        return mppokerJNI.VectorProgressivePlusEntry_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorProgressivePlusEntry vectorProgressivePlusEntry) {
        if (vectorProgressivePlusEntry == null) {
            return 0;
        }
        return vectorProgressivePlusEntry.swigCPtr;
    }

    protected static long swigRelease(VectorProgressivePlusEntry vectorProgressivePlusEntry) {
        if (vectorProgressivePlusEntry == null) {
            return 0;
        }
        if (vectorProgressivePlusEntry.swigCMemOwn) {
            long j10 = vectorProgressivePlusEntry.swigCPtr;
            vectorProgressivePlusEntry.swigCMemOwn = false;
            vectorProgressivePlusEntry.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorProgressivePlusEntry_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorProgressivePlusEntry_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorProgressivePlusEntry(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorProgressivePlusEntry_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorProgressivePlusEntry_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        mppokerJNI.VectorProgressivePlusEntry_doAdd__SWIG_1(this.swigCPtr, this, i10, ProgressivePlusProvider.ProgressivePlusEntry.getCPtr(progressivePlusEntry), progressivePlusEntry);
    }

    public ProgressivePlusProvider.ProgressivePlusEntry get(int i10) {
        return doGet(i10);
    }

    public ProgressivePlusProvider.ProgressivePlusEntry remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ProgressivePlusProvider.ProgressivePlusEntry set(int i10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        return doSet(i10, progressivePlusEntry);
    }

    public boolean add(ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        this.modCount++;
        doAdd(progressivePlusEntry);
        return true;
    }

    public VectorProgressivePlusEntry(ProgressivePlusProvider.ProgressivePlusEntry[] progressivePlusEntryArr) {
        this();
        reserve((long) progressivePlusEntryArr.length);
        for (ProgressivePlusProvider.ProgressivePlusEntry add : progressivePlusEntryArr) {
            add(add);
        }
    }

    public void add(int i10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        this.modCount++;
        doAdd(i10, progressivePlusEntry);
    }

    public VectorProgressivePlusEntry(Iterable<ProgressivePlusProvider.ProgressivePlusEntry> iterable) {
        this();
        for (ProgressivePlusProvider.ProgressivePlusEntry add : iterable) {
            add(add);
        }
    }

    public VectorProgressivePlusEntry() {
        this(mppokerJNI.new_VectorProgressivePlusEntry__SWIG_0(), true);
    }

    public VectorProgressivePlusEntry(VectorProgressivePlusEntry vectorProgressivePlusEntry) {
        this(mppokerJNI.new_VectorProgressivePlusEntry__SWIG_1(getCPtr(vectorProgressivePlusEntry), vectorProgressivePlusEntry), true);
    }

    public VectorProgressivePlusEntry(int i10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        this(mppokerJNI.new_VectorProgressivePlusEntry__SWIG_2(i10, ProgressivePlusProvider.ProgressivePlusEntry.getCPtr(progressivePlusEntry), progressivePlusEntry), true);
    }
}
