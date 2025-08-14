package com.pokerstars.mpsrv;

public class Display {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Display(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Display display) {
        if (display == null) {
            return 0;
        }
        return display.swigCPtr;
    }

    protected static long swigRelease(Display display) {
        if (display == null) {
            return 0;
        }
        if (display.swigCMemOwn) {
            long j10 = display.swigCPtr;
            display.swigCMemOwn = false;
            display.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Display(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public int getColorDepth() {
        return mpsrvJNI.Display_colorDepth_get(this.swigCPtr, this);
    }

    public long getHeight() {
        return mpsrvJNI.Display_height_get(this.swigCPtr, this);
    }

    public long getWidth() {
        return mpsrvJNI.Display_width_get(this.swigCPtr, this);
    }

    public void setColorDepth(int i10) {
        mpsrvJNI.Display_colorDepth_set(this.swigCPtr, this, i10);
    }

    public void setHeight(long j10) {
        mpsrvJNI.Display_height_set(this.swigCPtr, this, j10);
    }

    public void setWidth(long j10) {
        mpsrvJNI.Display_width_set(this.swigCPtr, this, j10);
    }

    public Display() {
        this(mpsrvJNI.new_Display(), true);
    }
}
