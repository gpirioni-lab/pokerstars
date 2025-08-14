package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class WebWidgetProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected WebWidgetProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(WebWidgetProvider webWidgetProvider) {
        if (webWidgetProvider == null) {
            return 0;
        }
        return webWidgetProvider.swigCPtr;
    }

    protected static long swigRelease(WebWidgetProvider webWidgetProvider) {
        if (webWidgetProvider == null) {
            return 0;
        }
        if (webWidgetProvider.swigCMemOwn) {
            long j10 = webWidgetProvider.swigCPtr;
            webWidgetProvider.swigCMemOwn = false;
            webWidgetProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_WebWidgetProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    public void executeJS(@NonNull String str) {
        if (getClass() == WebWidgetProvider.class) {
            mppokerJNI.WebWidgetProvider_executeJS(this.swigCPtr, this, str);
        } else {
            mppokerJNI.WebWidgetProvider_executeJSSwigExplicitWebWidgetProvider(this.swigCPtr, this, str);
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public String getInitialJS() {
        return mppokerJNI.WebWidgetProvider_getInitialJS(this.swigCPtr, this);
    }

    public String getInitialURL() {
        return mppokerJNI.WebWidgetProvider_getInitialURL(this.swigCPtr, this);
    }

    public VectorString getSupportedBridges() {
        return new VectorString(mppokerJNI.WebWidgetProvider_getSupportedBridges(this.swigCPtr, this), true);
    }

    public void loadURL(@NonNull String str) {
        if (getClass() == WebWidgetProvider.class) {
            mppokerJNI.WebWidgetProvider_loadURL(this.swigCPtr, this, str);
        } else {
            mppokerJNI.WebWidgetProvider_loadURLSwigExplicitWebWidgetProvider(this.swigCPtr, this, str);
        }
    }

    public void postMessage(@NonNull String str, @NonNull String str2) {
        mppokerJNI.WebWidgetProvider_postMessage(this.swigCPtr, this, str, str2);
    }

    public boolean processURL(@NonNull String str) {
        return mppokerJNI.WebWidgetProvider_processURL(this.swigCPtr, this, str);
    }

    public void requestURL() {
        mppokerJNI.WebWidgetProvider_requestURL(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.WebWidgetProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.WebWidgetProvider_change_ownership(this, this.swigCPtr, true);
    }

    public WebWidgetProvider(PKRHubWidgetType pKRHubWidgetType) {
        this(mppokerJNI.new_WebWidgetProvider__SWIG_0(pKRHubWidgetType.swigValue()), true);
        mppokerJNI.WebWidgetProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public WebWidgetProvider(@NonNull String str) {
        this(mppokerJNI.new_WebWidgetProvider__SWIG_1(str), true);
        mppokerJNI.WebWidgetProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
