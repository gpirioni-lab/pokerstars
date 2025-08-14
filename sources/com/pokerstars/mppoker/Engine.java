package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class Engine {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Engine(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Engine engine) {
        if (engine == null) {
            return 0;
        }
        return engine.swigCPtr;
    }

    public static boolean handlePokerURL(@NonNull String str) {
        return mppokerJNI.Engine_handlePokerURL(str);
    }

    public static boolean start(@NonNull String str) {
        return mppokerJNI.Engine_start__SWIG_0(str);
    }

    public static void stop() {
        mppokerJNI.Engine_stop();
    }

    protected static long swigRelease(Engine engine) {
        if (engine == null) {
            return 0;
        }
        if (engine.swigCMemOwn) {
            long j10 = engine.swigCPtr;
            engine.swigCMemOwn = false;
            engine.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_Engine(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static boolean start() {
        return mppokerJNI.Engine_start__SWIG_1();
    }

    public Engine() {
        this(mppokerJNI.new_Engine(), true);
    }
}
