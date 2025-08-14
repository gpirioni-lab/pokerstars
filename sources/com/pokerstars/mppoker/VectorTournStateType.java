package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournStateType extends AbstractList<NGTournStateTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournStateType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTournStateTypes nGTournStateTypes) {
        mppokerJNI.VectorTournStateType_doAdd__SWIG_0(this.swigCPtr, this, nGTournStateTypes.swigValue());
    }

    private NGTournStateTypes doGet(int i10) {
        return NGTournStateTypes.swigToEnum(mppokerJNI.VectorTournStateType_doGet(this.swigCPtr, this, i10));
    }

    private NGTournStateTypes doRemove(int i10) {
        return NGTournStateTypes.swigToEnum(mppokerJNI.VectorTournStateType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournStateType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTournStateTypes doSet(int i10, NGTournStateTypes nGTournStateTypes) {
        return NGTournStateTypes.swigToEnum(mppokerJNI.VectorTournStateType_doSet(this.swigCPtr, this, i10, nGTournStateTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTournStateType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournStateType vectorTournStateType) {
        if (vectorTournStateType == null) {
            return 0;
        }
        return vectorTournStateType.swigCPtr;
    }

    protected static long swigRelease(VectorTournStateType vectorTournStateType) {
        if (vectorTournStateType == null) {
            return 0;
        }
        if (vectorTournStateType.swigCMemOwn) {
            long j10 = vectorTournStateType.swigCPtr;
            vectorTournStateType.swigCMemOwn = false;
            vectorTournStateType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournStateType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournStateType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournStateType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournStateType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournStateType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTournStateTypes nGTournStateTypes) {
        mppokerJNI.VectorTournStateType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTournStateTypes.swigValue());
    }

    public NGTournStateTypes get(int i10) {
        return doGet(i10);
    }

    public NGTournStateTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTournStateTypes set(int i10, NGTournStateTypes nGTournStateTypes) {
        return doSet(i10, nGTournStateTypes);
    }

    public boolean add(NGTournStateTypes nGTournStateTypes) {
        this.modCount++;
        doAdd(nGTournStateTypes);
        return true;
    }

    public VectorTournStateType(NGTournStateTypes[] nGTournStateTypesArr) {
        this();
        reserve((long) nGTournStateTypesArr.length);
        for (NGTournStateTypes add : nGTournStateTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTournStateTypes nGTournStateTypes) {
        this.modCount++;
        doAdd(i10, nGTournStateTypes);
    }

    public VectorTournStateType(Iterable<NGTournStateTypes> iterable) {
        this();
        for (NGTournStateTypes add : iterable) {
            add(add);
        }
    }

    public VectorTournStateType() {
        this(mppokerJNI.new_VectorTournStateType__SWIG_0(), true);
    }

    public VectorTournStateType(VectorTournStateType vectorTournStateType) {
        this(mppokerJNI.new_VectorTournStateType__SWIG_1(getCPtr(vectorTournStateType), vectorTournStateType), true);
    }

    public VectorTournStateType(int i10, NGTournStateTypes nGTournStateTypes) {
        this(mppokerJNI.new_VectorTournStateType__SWIG_2(i10, nGTournStateTypes.swigValue()), true);
    }
}
