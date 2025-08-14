package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorAvatarGalleryImage extends AbstractList<AvatarGalleryImage> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorAvatarGalleryImage(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(AvatarGalleryImage avatarGalleryImage) {
        mpsrvJNI.VectorAvatarGalleryImage_doAdd__SWIG_0(this.swigCPtr, this, AvatarGalleryImage.getCPtr(avatarGalleryImage), avatarGalleryImage);
    }

    private AvatarGalleryImage doGet(int i10) {
        return new AvatarGalleryImage(mpsrvJNI.VectorAvatarGalleryImage_doGet(this.swigCPtr, this, i10), false);
    }

    private AvatarGalleryImage doRemove(int i10) {
        return new AvatarGalleryImage(mpsrvJNI.VectorAvatarGalleryImage_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorAvatarGalleryImage_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private AvatarGalleryImage doSet(int i10, AvatarGalleryImage avatarGalleryImage) {
        return new AvatarGalleryImage(mpsrvJNI.VectorAvatarGalleryImage_doSet(this.swigCPtr, this, i10, AvatarGalleryImage.getCPtr(avatarGalleryImage), avatarGalleryImage), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorAvatarGalleryImage_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorAvatarGalleryImage vectorAvatarGalleryImage) {
        if (vectorAvatarGalleryImage == null) {
            return 0;
        }
        return vectorAvatarGalleryImage.swigCPtr;
    }

    protected static long swigRelease(VectorAvatarGalleryImage vectorAvatarGalleryImage) {
        if (vectorAvatarGalleryImage == null) {
            return 0;
        }
        if (vectorAvatarGalleryImage.swigCMemOwn) {
            long j10 = vectorAvatarGalleryImage.swigCPtr;
            vectorAvatarGalleryImage.swigCMemOwn = false;
            vectorAvatarGalleryImage.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorAvatarGalleryImage_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorAvatarGalleryImage_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorAvatarGalleryImage(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorAvatarGalleryImage_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorAvatarGalleryImage_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, AvatarGalleryImage avatarGalleryImage) {
        mpsrvJNI.VectorAvatarGalleryImage_doAdd__SWIG_1(this.swigCPtr, this, i10, AvatarGalleryImage.getCPtr(avatarGalleryImage), avatarGalleryImage);
    }

    public AvatarGalleryImage get(int i10) {
        return doGet(i10);
    }

    public AvatarGalleryImage remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public AvatarGalleryImage set(int i10, AvatarGalleryImage avatarGalleryImage) {
        return doSet(i10, avatarGalleryImage);
    }

    public boolean add(AvatarGalleryImage avatarGalleryImage) {
        this.modCount++;
        doAdd(avatarGalleryImage);
        return true;
    }

    public VectorAvatarGalleryImage(AvatarGalleryImage[] avatarGalleryImageArr) {
        this();
        reserve((long) avatarGalleryImageArr.length);
        for (AvatarGalleryImage add : avatarGalleryImageArr) {
            add(add);
        }
    }

    public void add(int i10, AvatarGalleryImage avatarGalleryImage) {
        this.modCount++;
        doAdd(i10, avatarGalleryImage);
    }

    public VectorAvatarGalleryImage(Iterable<AvatarGalleryImage> iterable) {
        this();
        for (AvatarGalleryImage add : iterable) {
            add(add);
        }
    }

    public VectorAvatarGalleryImage() {
        this(mpsrvJNI.new_VectorAvatarGalleryImage__SWIG_0(), true);
    }

    public VectorAvatarGalleryImage(VectorAvatarGalleryImage vectorAvatarGalleryImage) {
        this(mpsrvJNI.new_VectorAvatarGalleryImage__SWIG_1(getCPtr(vectorAvatarGalleryImage), vectorAvatarGalleryImage), true);
    }

    public VectorAvatarGalleryImage(int i10, AvatarGalleryImage avatarGalleryImage) {
        this(mpsrvJNI.new_VectorAvatarGalleryImage__SWIG_2(i10, AvatarGalleryImage.getCPtr(avatarGalleryImage), avatarGalleryImage), true);
    }
}
