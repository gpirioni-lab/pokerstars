package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class TileItem {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected TileItem(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(TileItem tileItem) {
        if (tileItem == null) {
            return 0;
        }
        return tileItem.swigCPtr;
    }

    protected static long swigRelease(TileItem tileItem) {
        if (tileItem == null) {
            return 0;
        }
        if (tileItem.swigCMemOwn) {
            long j10 = tileItem.swigCPtr;
            tileItem.swigCMemOwn = false;
            tileItem.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_TileItem(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getBackground() {
        return mppokerJNI.TileItem_background_get(this.swigCPtr, this);
    }

    public VectorTileElement getBottomLeftItems() {
        long TileItem_bottomLeftItems_get = mppokerJNI.TileItem_bottomLeftItems_get(this.swigCPtr, this);
        if (TileItem_bottomLeftItems_get == 0) {
            return null;
        }
        return new VectorTileElement(TileItem_bottomLeftItems_get, false);
    }

    public VectorTileElement getBottomRightItems() {
        long TileItem_bottomRightItems_get = mppokerJNI.TileItem_bottomRightItems_get(this.swigCPtr, this);
        if (TileItem_bottomRightItems_get == 0) {
            return null;
        }
        return new VectorTileElement(TileItem_bottomRightItems_get, false);
    }

    @NonNull
    public String getImage() {
        return mppokerJNI.TileItem_image_get(this.swigCPtr, this);
    }

    public VectorVectorTileElement getItems() {
        long TileItem_items_get = mppokerJNI.TileItem_items_get(this.swigCPtr, this);
        if (TileItem_items_get == 0) {
            return null;
        }
        return new VectorVectorTileElement(TileItem_items_get, false);
    }

    @NonNull
    public String getTitle() {
        return mppokerJNI.TileItem_title_get(this.swigCPtr, this);
    }

    public VectorTileElement getTopLeftItems() {
        long TileItem_topLeftItems_get = mppokerJNI.TileItem_topLeftItems_get(this.swigCPtr, this);
        if (TileItem_topLeftItems_get == 0) {
            return null;
        }
        return new VectorTileElement(TileItem_topLeftItems_get, false);
    }

    public VectorTileElement getTopRightItems() {
        long TileItem_topRightItems_get = mppokerJNI.TileItem_topRightItems_get(this.swigCPtr, this);
        if (TileItem_topRightItems_get == 0) {
            return null;
        }
        return new VectorTileElement(TileItem_topRightItems_get, false);
    }

    @NonNull
    public PKRTileType getType() {
        return PKRTileType.swigToEnum(mppokerJNI.TileItem_type_get(this.swigCPtr, this));
    }

    public long getUpdateInterval() {
        return mppokerJNI.TileItem_updateInterval_get(this.swigCPtr, this);
    }

    public void setBackground(@NonNull String str) {
        mppokerJNI.TileItem_background_set(this.swigCPtr, this, str);
    }

    public void setBottomLeftItems(VectorTileElement vectorTileElement) {
        mppokerJNI.TileItem_bottomLeftItems_set(this.swigCPtr, this, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    public void setBottomRightItems(VectorTileElement vectorTileElement) {
        mppokerJNI.TileItem_bottomRightItems_set(this.swigCPtr, this, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    public void setImage(@NonNull String str) {
        mppokerJNI.TileItem_image_set(this.swigCPtr, this, str);
    }

    public void setItems(VectorVectorTileElement vectorVectorTileElement) {
        mppokerJNI.TileItem_items_set(this.swigCPtr, this, VectorVectorTileElement.getCPtr(vectorVectorTileElement), vectorVectorTileElement);
    }

    public void setTitle(@NonNull String str) {
        mppokerJNI.TileItem_title_set(this.swigCPtr, this, str);
    }

    public void setTopLeftItems(VectorTileElement vectorTileElement) {
        mppokerJNI.TileItem_topLeftItems_set(this.swigCPtr, this, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    public void setTopRightItems(VectorTileElement vectorTileElement) {
        mppokerJNI.TileItem_topRightItems_set(this.swigCPtr, this, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    public void setType(@NonNull PKRTileType pKRTileType) {
        mppokerJNI.TileItem_type_set(this.swigCPtr, this, pKRTileType.swigValue());
    }

    public void setUpdateInterval(long j10) {
        mppokerJNI.TileItem_updateInterval_set(this.swigCPtr, this, j10);
    }

    public TileItem() {
        this(mppokerJNI.new_TileItem(), true);
    }
}
