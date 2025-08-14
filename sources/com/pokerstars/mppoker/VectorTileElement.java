package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTileElement extends AbstractList<TileElement> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTileElement(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TileElement tileElement) {
        mppokerJNI.VectorTileElement_doAdd__SWIG_0(this.swigCPtr, this, TileElement.getCPtr(tileElement), tileElement);
    }

    private TileElement doGet(int i10) {
        return new TileElement(mppokerJNI.VectorTileElement_doGet(this.swigCPtr, this, i10), false);
    }

    private TileElement doRemove(int i10) {
        return new TileElement(mppokerJNI.VectorTileElement_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTileElement_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TileElement doSet(int i10, TileElement tileElement) {
        return new TileElement(mppokerJNI.VectorTileElement_doSet(this.swigCPtr, this, i10, TileElement.getCPtr(tileElement), tileElement), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTileElement_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTileElement vectorTileElement) {
        if (vectorTileElement == null) {
            return 0;
        }
        return vectorTileElement.swigCPtr;
    }

    protected static long swigRelease(VectorTileElement vectorTileElement) {
        if (vectorTileElement == null) {
            return 0;
        }
        if (vectorTileElement.swigCMemOwn) {
            long j10 = vectorTileElement.swigCPtr;
            vectorTileElement.swigCMemOwn = false;
            vectorTileElement.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTileElement_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTileElement_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTileElement(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTileElement_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTileElement_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TileElement tileElement) {
        mppokerJNI.VectorTileElement_doAdd__SWIG_1(this.swigCPtr, this, i10, TileElement.getCPtr(tileElement), tileElement);
    }

    public TileElement get(int i10) {
        return doGet(i10);
    }

    public TileElement remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TileElement set(int i10, TileElement tileElement) {
        return doSet(i10, tileElement);
    }

    public boolean add(TileElement tileElement) {
        this.modCount++;
        doAdd(tileElement);
        return true;
    }

    public VectorTileElement(TileElement[] tileElementArr) {
        this();
        reserve((long) tileElementArr.length);
        for (TileElement add : tileElementArr) {
            add(add);
        }
    }

    public void add(int i10, TileElement tileElement) {
        this.modCount++;
        doAdd(i10, tileElement);
    }

    public VectorTileElement(Iterable<TileElement> iterable) {
        this();
        for (TileElement add : iterable) {
            add(add);
        }
    }

    public VectorTileElement() {
        this(mppokerJNI.new_VectorTileElement__SWIG_0(), true);
    }

    public VectorTileElement(VectorTileElement vectorTileElement) {
        this(mppokerJNI.new_VectorTileElement__SWIG_1(getCPtr(vectorTileElement), vectorTileElement), true);
    }

    public VectorTileElement(int i10, TileElement tileElement) {
        this(mppokerJNI.new_VectorTileElement__SWIG_2(i10, TileElement.getCPtr(tileElement), tileElement), true);
    }
}
