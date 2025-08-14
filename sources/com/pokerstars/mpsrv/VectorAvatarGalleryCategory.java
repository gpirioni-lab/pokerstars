package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorAvatarGalleryCategory extends AbstractList<AvatarGalleryCategory> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorAvatarGalleryCategory(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(AvatarGalleryCategory avatarGalleryCategory) {
        mpsrvJNI.VectorAvatarGalleryCategory_doAdd__SWIG_0(this.swigCPtr, this, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory);
    }

    private AvatarGalleryCategory doGet(int i10) {
        return new AvatarGalleryCategory(mpsrvJNI.VectorAvatarGalleryCategory_doGet(this.swigCPtr, this, i10), false);
    }

    private AvatarGalleryCategory doRemove(int i10) {
        return new AvatarGalleryCategory(mpsrvJNI.VectorAvatarGalleryCategory_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorAvatarGalleryCategory_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private AvatarGalleryCategory doSet(int i10, AvatarGalleryCategory avatarGalleryCategory) {
        return new AvatarGalleryCategory(mpsrvJNI.VectorAvatarGalleryCategory_doSet(this.swigCPtr, this, i10, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorAvatarGalleryCategory_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorAvatarGalleryCategory vectorAvatarGalleryCategory) {
        if (vectorAvatarGalleryCategory == null) {
            return 0;
        }
        return vectorAvatarGalleryCategory.swigCPtr;
    }

    protected static long swigRelease(VectorAvatarGalleryCategory vectorAvatarGalleryCategory) {
        if (vectorAvatarGalleryCategory == null) {
            return 0;
        }
        if (vectorAvatarGalleryCategory.swigCMemOwn) {
            long j10 = vectorAvatarGalleryCategory.swigCPtr;
            vectorAvatarGalleryCategory.swigCMemOwn = false;
            vectorAvatarGalleryCategory.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorAvatarGalleryCategory_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorAvatarGalleryCategory_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorAvatarGalleryCategory(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorAvatarGalleryCategory_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorAvatarGalleryCategory_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, AvatarGalleryCategory avatarGalleryCategory) {
        mpsrvJNI.VectorAvatarGalleryCategory_doAdd__SWIG_1(this.swigCPtr, this, i10, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory);
    }

    public AvatarGalleryCategory get(int i10) {
        return doGet(i10);
    }

    public AvatarGalleryCategory remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public AvatarGalleryCategory set(int i10, AvatarGalleryCategory avatarGalleryCategory) {
        return doSet(i10, avatarGalleryCategory);
    }

    public boolean add(AvatarGalleryCategory avatarGalleryCategory) {
        this.modCount++;
        doAdd(avatarGalleryCategory);
        return true;
    }

    public VectorAvatarGalleryCategory(AvatarGalleryCategory[] avatarGalleryCategoryArr) {
        this();
        reserve((long) avatarGalleryCategoryArr.length);
        for (AvatarGalleryCategory add : avatarGalleryCategoryArr) {
            add(add);
        }
    }

    public void add(int i10, AvatarGalleryCategory avatarGalleryCategory) {
        this.modCount++;
        doAdd(i10, avatarGalleryCategory);
    }

    public VectorAvatarGalleryCategory(Iterable<AvatarGalleryCategory> iterable) {
        this();
        for (AvatarGalleryCategory add : iterable) {
            add(add);
        }
    }

    public VectorAvatarGalleryCategory() {
        this(mpsrvJNI.new_VectorAvatarGalleryCategory__SWIG_0(), true);
    }

    public VectorAvatarGalleryCategory(VectorAvatarGalleryCategory vectorAvatarGalleryCategory) {
        this(mpsrvJNI.new_VectorAvatarGalleryCategory__SWIG_1(getCPtr(vectorAvatarGalleryCategory), vectorAvatarGalleryCategory), true);
    }

    public VectorAvatarGalleryCategory(int i10, AvatarGalleryCategory avatarGalleryCategory) {
        this(mpsrvJNI.new_VectorAvatarGalleryCategory__SWIG_2(i10, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory), true);
    }
}
