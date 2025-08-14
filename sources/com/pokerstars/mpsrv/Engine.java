package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Engine {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Engine(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static void connect() {
        mpsrvJNI.Engine_connect();
    }

    protected static long getCPtr(Engine engine) {
        if (engine == null) {
            return 0;
        }
        return engine.swigCPtr;
    }

    public static boolean isStarted() {
        return mpsrvJNI.Engine_isStarted();
    }

    public static boolean start(@NonNull Settings settings) {
        return mpsrvJNI.Engine_start(Settings.getCPtr(settings), settings);
    }

    public static void stop() {
        mpsrvJNI.Engine_stop();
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
                mpsrvJNI.delete_Engine(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Engine() {
        this(mpsrvJNI.new_Engine(), true);
    }
}
