package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class TileElement {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected TileElement(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(TileElement tileElement) {
        if (tileElement == null) {
            return 0;
        }
        return tileElement.swigCPtr;
    }

    protected static long swigRelease(TileElement tileElement) {
        if (tileElement == null) {
            return 0;
        }
        if (tileElement.swigCMemOwn) {
            long j10 = tileElement.swigCPtr;
            tileElement.swigCMemOwn = false;
            tileElement.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_TileElement(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public PKRTileElementType getType() {
        return PKRTileElementType.swigToEnum(mppokerJNI.TileElement_type_get(this.swigCPtr, this));
    }

    @NonNull
    public String getValue() {
        return mppokerJNI.TileElement_value_get(this.swigCPtr, this);
    }

    public void setType(@NonNull PKRTileElementType pKRTileElementType) {
        mppokerJNI.TileElement_type_set(this.swigCPtr, this, pKRTileElementType.swigValue());
    }

    public void setValue(@NonNull String str) {
        mppokerJNI.TileElement_value_set(this.swigCPtr, this, str);
    }

    public TileElement() {
        this(mppokerJNI.new_TileElement__SWIG_0(), true);
    }

    public TileElement(@NonNull PKRTileElementType pKRTileElementType, @NonNull String str) {
        this(mppokerJNI.new_TileElement__SWIG_1(pKRTileElementType.swigValue(), str), true);
    }
}
