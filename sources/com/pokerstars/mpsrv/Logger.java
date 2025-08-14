package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Logger {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Logger(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Logger logger) {
        if (logger == null) {
            return 0;
        }
        return logger.swigCPtr;
    }

    public static void log(boolean z10, @NonNull String str) {
        mpsrvJNI.Logger_log(z10, str);
    }

    public static void logEvent(@NonNull String str, @NonNull String str2) {
        mpsrvJNI.Logger_logEvent(str, str2);
    }

    public static void logTechSpecsInfo() {
        mpsrvJNI.Logger_logTechSpecsInfo();
    }

    public static void reportError(@NonNull String str) {
        mpsrvJNI.Logger_reportError(str);
    }

    public static long sendLogs(@NonNull String str, boolean z10) {
        return mpsrvJNI.Logger_sendLogs__SWIG_0(str, z10);
    }

    protected static long swigRelease(Logger logger) {
        if (logger == null) {
            return 0;
        }
        if (logger.swigCMemOwn) {
            long j10 = logger.swigCPtr;
            logger.swigCMemOwn = false;
            logger.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Logger(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static long sendLogs(@NonNull String str) {
        return mpsrvJNI.Logger_sendLogs__SWIG_1(str);
    }

    public static class Listener {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Listener(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Listener listener) {
            if (listener == null) {
                return 0;
            }
            return listener.swigCPtr;
        }

        protected static long swigRelease(Listener listener) {
            if (listener == null) {
                return 0;
            }
            if (listener.swigCMemOwn) {
                long j10 = listener.swigCPtr;
                listener.swigCMemOwn = false;
                listener.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mpsrvJNI.delete_Logger_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onLogsSent(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Logger_Listener_onLogsSent(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Logger_Listener_onLogsSentSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onLogsSentError(@NonNull Error error, @NonNull SendLogsInfo sendLogsInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Logger_Listener_onLogsSentError(this.swigCPtr, this, Error.getCPtr(error), error, SendLogsInfo.getCPtr(sendLogsInfo), sendLogsInfo);
                return;
            }
            mpsrvJNI.Logger_Listener_onLogsSentErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, SendLogsInfo.getCPtr(sendLogsInfo), sendLogsInfo);
        }

        public void onLogsSentEx(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Logger_Listener_onLogsSentEx(this.swigCPtr, this, j10, str);
            } else {
                mpsrvJNI.Logger_Listener_onLogsSentExSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Logger_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Logger_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Logger_Listener(), true);
            mpsrvJNI.Logger_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public static long sendLogs() {
        return mpsrvJNI.Logger_sendLogs__SWIG_2();
    }

    public Logger() {
        this(mpsrvJNI.new_Logger(), true);
    }
}
