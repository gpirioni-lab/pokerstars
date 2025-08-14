package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournVariantType extends AbstractList<NGTournVariantTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournVariantType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTournVariantTypes nGTournVariantTypes) {
        mppokerJNI.VectorTournVariantType_doAdd__SWIG_0(this.swigCPtr, this, nGTournVariantTypes.swigValue());
    }

    private NGTournVariantTypes doGet(int i10) {
        return NGTournVariantTypes.swigToEnum(mppokerJNI.VectorTournVariantType_doGet(this.swigCPtr, this, i10));
    }

    private NGTournVariantTypes doRemove(int i10) {
        return NGTournVariantTypes.swigToEnum(mppokerJNI.VectorTournVariantType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournVariantType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTournVariantTypes doSet(int i10, NGTournVariantTypes nGTournVariantTypes) {
        return NGTournVariantTypes.swigToEnum(mppokerJNI.VectorTournVariantType_doSet(this.swigCPtr, this, i10, nGTournVariantTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTournVariantType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournVariantType vectorTournVariantType) {
        if (vectorTournVariantType == null) {
            return 0;
        }
        return vectorTournVariantType.swigCPtr;
    }

    protected static long swigRelease(VectorTournVariantType vectorTournVariantType) {
        if (vectorTournVariantType == null) {
            return 0;
        }
        if (vectorTournVariantType.swigCMemOwn) {
            long j10 = vectorTournVariantType.swigCPtr;
            vectorTournVariantType.swigCMemOwn = false;
            vectorTournVariantType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournVariantType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournVariantType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournVariantType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournVariantType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournVariantType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTournVariantTypes nGTournVariantTypes) {
        mppokerJNI.VectorTournVariantType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTournVariantTypes.swigValue());
    }

    public NGTournVariantTypes get(int i10) {
        return doGet(i10);
    }

    public NGTournVariantTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTournVariantTypes set(int i10, NGTournVariantTypes nGTournVariantTypes) {
        return doSet(i10, nGTournVariantTypes);
    }

    public boolean add(NGTournVariantTypes nGTournVariantTypes) {
        this.modCount++;
        doAdd(nGTournVariantTypes);
        return true;
    }

    public VectorTournVariantType(NGTournVariantTypes[] nGTournVariantTypesArr) {
        this();
        reserve((long) nGTournVariantTypesArr.length);
        for (NGTournVariantTypes add : nGTournVariantTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTournVariantTypes nGTournVariantTypes) {
        this.modCount++;
        doAdd(i10, nGTournVariantTypes);
    }

    public VectorTournVariantType(Iterable<NGTournVariantTypes> iterable) {
        this();
        for (NGTournVariantTypes add : iterable) {
            add(add);
        }
    }

    public VectorTournVariantType() {
        this(mppokerJNI.new_VectorTournVariantType__SWIG_0(), true);
    }

    public VectorTournVariantType(VectorTournVariantType vectorTournVariantType) {
        this(mppokerJNI.new_VectorTournVariantType__SWIG_1(getCPtr(vectorTournVariantType), vectorTournVariantType), true);
    }

    public VectorTournVariantType(int i10, NGTournVariantTypes nGTournVariantTypes) {
        this(mppokerJNI.new_VectorTournVariantType__SWIG_2(i10, nGTournVariantTypes.swigValue()), true);
    }
}
