package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class AvatarGalleryImage {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected AvatarGalleryImage(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(AvatarGalleryImage avatarGalleryImage) {
        if (avatarGalleryImage == null) {
            return 0;
        }
        return avatarGalleryImage.swigCPtr;
    }

    protected static long swigRelease(AvatarGalleryImage avatarGalleryImage) {
        if (avatarGalleryImage == null) {
            return 0;
        }
        if (avatarGalleryImage.swigCMemOwn) {
            long j10 = avatarGalleryImage.swigCPtr;
            avatarGalleryImage.swigCMemOwn = false;
            avatarGalleryImage.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_AvatarGalleryImage(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getDescription() {
        return mpsrvJNI.AvatarGalleryImage_description_get(this.swigCPtr, this);
    }

    public long getImageId() {
        return mpsrvJNI.AvatarGalleryImage_imageId_get(this.swigCPtr, this);
    }

    public void setDescription(@NonNull String str) {
        mpsrvJNI.AvatarGalleryImage_description_set(this.swigCPtr, this, str);
    }

    public void setImageId(long j10) {
        mpsrvJNI.AvatarGalleryImage_imageId_set(this.swigCPtr, this, j10);
    }

    public AvatarGalleryImage() {
        this(mpsrvJNI.new_AvatarGalleryImage(), true);
    }
}
