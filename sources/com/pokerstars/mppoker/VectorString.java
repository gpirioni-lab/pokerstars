package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorString extends AbstractList<String> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorString(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(@NonNull String str) {
        mppokerJNI.VectorString_doAdd__SWIG_0(this.swigCPtr, this, str);
    }

    @NonNull
    private String doGet(int i10) {
        return mppokerJNI.VectorString_doGet(this.swigCPtr, this, i10);
    }

    private String doRemove(int i10) {
        return mppokerJNI.VectorString_doRemove(this.swigCPtr, this, i10);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorString_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private String doSet(int i10, @NonNull String str) {
        return mppokerJNI.VectorString_doSet(this.swigCPtr, this, i10, str);
    }

    private int doSize() {
        return mppokerJNI.VectorString_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorString vectorString) {
        if (vectorString == null) {
            return 0;
        }
        return vectorString.swigCPtr;
    }

    protected static long swigRelease(VectorString vectorString) {
        if (vectorString == null) {
            return 0;
        }
        if (vectorString.swigCMemOwn) {
            long j10 = vectorString.swigCPtr;
            vectorString.swigCMemOwn = false;
            vectorString.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorString_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorString_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorString(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorString_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorString_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, @NonNull String str) {
        mppokerJNI.VectorString_doAdd__SWIG_1(this.swigCPtr, this, i10, str);
    }

    public String get(int i10) {
        return doGet(i10);
    }

    public String remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public String set(int i10, String str) {
        return doSet(i10, str);
    }

    public boolean add(String str) {
        this.modCount++;
        doAdd(str);
        return true;
    }

    public VectorString(String[] strArr) {
        this();
        reserve((long) strArr.length);
        for (String add : strArr) {
            add(add);
        }
    }

    public void add(int i10, String str) {
        this.modCount++;
        doAdd(i10, str);
    }

    public VectorString(Iterable<String> iterable) {
        this();
        for (String add : iterable) {
            add(add);
        }
    }

    public VectorString() {
        this(mppokerJNI.new_VectorString__SWIG_0(), true);
    }

    public VectorString(VectorString vectorString) {
        this(mppokerJNI.new_VectorString__SWIG_1(getCPtr(vectorString), vectorString), true);
    }

    public VectorString(int i10, @NonNull String str) {
        this(mppokerJNI.new_VectorString__SWIG_2(i10, str), true);
    }
}
