package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class AvatarGalleryCategory {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AvatarGalleryCategory(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(AvatarGalleryCategory avatarGalleryCategory) {
        if (avatarGalleryCategory == null) {
            return 0;
        }
        return avatarGalleryCategory.swigCPtr;
    }

    protected static long swigRelease(AvatarGalleryCategory avatarGalleryCategory) {
        if (avatarGalleryCategory == null) {
            return 0;
        }
        if (avatarGalleryCategory.swigCMemOwn) {
            long j10 = avatarGalleryCategory.swigCPtr;
            avatarGalleryCategory.swigCMemOwn = false;
            avatarGalleryCategory.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_AvatarGalleryCategory(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public VectorUInt32 getImageIds() {
        long AvatarGalleryCategory_imageIds_get = mpsrvJNI.AvatarGalleryCategory_imageIds_get(this.swigCPtr, this);
        if (AvatarGalleryCategory_imageIds_get == 0) {
            return null;
        }
        return new VectorUInt32(AvatarGalleryCategory_imageIds_get, false);
    }

    @NonNull
    public String getName() {
        return mpsrvJNI.AvatarGalleryCategory_name_get(this.swigCPtr, this);
    }

    public VectorAvatarGalleryCategory getSubcategories() {
        long AvatarGalleryCategory_subcategories_get = mpsrvJNI.AvatarGalleryCategory_subcategories_get(this.swigCPtr, this);
        if (AvatarGalleryCategory_subcategories_get == 0) {
            return null;
        }
        return new VectorAvatarGalleryCategory(AvatarGalleryCategory_subcategories_get, false);
    }

    public PYRAvatarCategoryType getType() {
        return PYRAvatarCategoryType.swigToEnum(mpsrvJNI.AvatarGalleryCategory_type_get(this.swigCPtr, this));
    }

    public void setImageIds(VectorUInt32 vectorUInt32) {
        mpsrvJNI.AvatarGalleryCategory_imageIds_set(this.swigCPtr, this, VectorUInt32.getCPtr(vectorUInt32), vectorUInt32);
    }

    public void setName(@NonNull String str) {
        mpsrvJNI.AvatarGalleryCategory_name_set(this.swigCPtr, this, str);
    }

    public void setSubcategories(VectorAvatarGalleryCategory vectorAvatarGalleryCategory) {
        mpsrvJNI.AvatarGalleryCategory_subcategories_set(this.swigCPtr, this, VectorAvatarGalleryCategory.getCPtr(vectorAvatarGalleryCategory), vectorAvatarGalleryCategory);
    }

    public void setType(PYRAvatarCategoryType pYRAvatarCategoryType) {
        mpsrvJNI.AvatarGalleryCategory_type_set(this.swigCPtr, this, pYRAvatarCategoryType.swigValue());
    }

    public AvatarGalleryCategory() {
        this(mpsrvJNI.new_AvatarGalleryCategory(), true);
    }
}
