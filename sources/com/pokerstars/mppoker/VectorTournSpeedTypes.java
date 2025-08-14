package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournSpeedTypes extends AbstractList<NGTournSpeedTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournSpeedTypes(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTournSpeedTypes nGTournSpeedTypes) {
        mppokerJNI.VectorTournSpeedTypes_doAdd__SWIG_0(this.swigCPtr, this, nGTournSpeedTypes.swigValue());
    }

    private NGTournSpeedTypes doGet(int i10) {
        return NGTournSpeedTypes.swigToEnum(mppokerJNI.VectorTournSpeedTypes_doGet(this.swigCPtr, this, i10));
    }

    private NGTournSpeedTypes doRemove(int i10) {
        return NGTournSpeedTypes.swigToEnum(mppokerJNI.VectorTournSpeedTypes_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournSpeedTypes_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTournSpeedTypes doSet(int i10, NGTournSpeedTypes nGTournSpeedTypes) {
        return NGTournSpeedTypes.swigToEnum(mppokerJNI.VectorTournSpeedTypes_doSet(this.swigCPtr, this, i10, nGTournSpeedTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTournSpeedTypes_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournSpeedTypes vectorTournSpeedTypes) {
        if (vectorTournSpeedTypes == null) {
            return 0;
        }
        return vectorTournSpeedTypes.swigCPtr;
    }

    protected static long swigRelease(VectorTournSpeedTypes vectorTournSpeedTypes) {
        if (vectorTournSpeedTypes == null) {
            return 0;
        }
        if (vectorTournSpeedTypes.swigCMemOwn) {
            long j10 = vectorTournSpeedTypes.swigCPtr;
            vectorTournSpeedTypes.swigCMemOwn = false;
            vectorTournSpeedTypes.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournSpeedTypes_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournSpeedTypes_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournSpeedTypes(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournSpeedTypes_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournSpeedTypes_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTournSpeedTypes nGTournSpeedTypes) {
        mppokerJNI.VectorTournSpeedTypes_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTournSpeedTypes.swigValue());
    }

    public NGTournSpeedTypes get(int i10) {
        return doGet(i10);
    }

    public NGTournSpeedTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTournSpeedTypes set(int i10, NGTournSpeedTypes nGTournSpeedTypes) {
        return doSet(i10, nGTournSpeedTypes);
    }

    public boolean add(NGTournSpeedTypes nGTournSpeedTypes) {
        this.modCount++;
        doAdd(nGTournSpeedTypes);
        return true;
    }

    public VectorTournSpeedTypes(NGTournSpeedTypes[] nGTournSpeedTypesArr) {
        this();
        reserve((long) nGTournSpeedTypesArr.length);
        for (NGTournSpeedTypes add : nGTournSpeedTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTournSpeedTypes nGTournSpeedTypes) {
        this.modCount++;
        doAdd(i10, nGTournSpeedTypes);
    }

    public VectorTournSpeedTypes(Iterable<NGTournSpeedTypes> iterable) {
        this();
        for (NGTournSpeedTypes add : iterable) {
            add(add);
        }
    }

    public VectorTournSpeedTypes() {
        this(mppokerJNI.new_VectorTournSpeedTypes__SWIG_0(), true);
    }

    public VectorTournSpeedTypes(VectorTournSpeedTypes vectorTournSpeedTypes) {
        this(mppokerJNI.new_VectorTournSpeedTypes__SWIG_1(getCPtr(vectorTournSpeedTypes), vectorTournSpeedTypes), true);
    }

    public VectorTournSpeedTypes(int i10, NGTournSpeedTypes nGTournSpeedTypes) {
        this(mppokerJNI.new_VectorTournSpeedTypes__SWIG_2(i10, nGTournSpeedTypes.swigValue()), true);
    }
}
