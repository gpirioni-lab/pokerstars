package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class UrlResolver {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected UrlResolver(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(UrlResolver urlResolver) {
        if (urlResolver == null) {
            return 0;
        }
        return urlResolver.swigCPtr;
    }

    public static long resolveIdScanURL() {
        return mpsrvJNI.UrlResolver_resolveIdScanURL();
    }

    public static long resolveMitIdURL() {
        return mpsrvJNI.UrlResolver_resolveMitIdURL();
    }

    public static long resolveUrl(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return mpsrvJNI.UrlResolver_resolveUrl__SWIG_0(str, str2, str3);
    }

    public static long resolveUrlWithToken(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str2, @NonNull String str3) {
        return mpsrvJNI.UrlResolver_resolveUrlWithToken__SWIG_0(str, pYRWebTokenType.swigValue(), str2, str3);
    }

    protected static long swigRelease(UrlResolver urlResolver) {
        if (urlResolver == null) {
            return 0;
        }
        if (urlResolver.swigCMemOwn) {
            long j10 = urlResolver.swigCPtr;
            urlResolver.swigCMemOwn = false;
            urlResolver.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_UrlResolver(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static long resolveUrl(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.UrlResolver_resolveUrl__SWIG_1(str, str2);
    }

    public static long resolveUrlWithToken(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str2) {
        return mpsrvJNI.UrlResolver_resolveUrlWithToken__SWIG_1(str, pYRWebTokenType.swigValue(), str2);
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
                    mpsrvJNI.delete_UrlResolver_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onUrlResolved(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.UrlResolver_Listener_onUrlResolved(this.swigCPtr, this, j10, str);
            } else {
                mpsrvJNI.UrlResolver_Listener_onUrlResolvedSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        public void onUrlResolvedError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.UrlResolver_Listener_onUrlResolvedError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.UrlResolver_Listener_onUrlResolvedErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.UrlResolver_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.UrlResolver_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_UrlResolver_Listener(), true);
            mpsrvJNI.UrlResolver_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public static long resolveUrl(@NonNull String str) {
        return mpsrvJNI.UrlResolver_resolveUrl__SWIG_2(str);
    }

    public static long resolveUrlWithToken(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType) {
        return mpsrvJNI.UrlResolver_resolveUrlWithToken__SWIG_2(str, pYRWebTokenType.swigValue());
    }

    public UrlResolver() {
        this(mpsrvJNI.new_UrlResolver(), true);
    }

    public static long resolveUrl(PYRSwissURLType pYRSwissURLType) {
        return mpsrvJNI.UrlResolver_resolveUrl__SWIG_3(pYRSwissURLType.swigValue());
    }
}
