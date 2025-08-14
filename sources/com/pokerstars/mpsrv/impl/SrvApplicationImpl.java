package com.pokerstars.mpsrv.impl;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Engine;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.Settings;
import com.pokerstars.mpsrv.SrvAppDelegate;
import com.pokerstars.utils.SharedProfile;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class SrvApplicationImpl {
    private static SrvApplicationImpl instance;
    protected SrvAppDelegate appDelegate;
    public ApplicationDelegate applicationDelegate;
    private Handler handler;

    private void disableSSLCertificateChecking() {
        TrustManager[] trustManagerArr = {new X509TrustManager() {
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            public X509Certificate[] getAcceptedIssuers() {
                return null;
            }
        }};
        try {
            SSLContext instance2 = SSLContext.getInstance("TLS");
            instance2.init((KeyManager[]) null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(instance2.getSocketFactory());
        } catch (Exception unused) {
        }
    }

    public static void executeAsync(@NonNull Runnable runnable, @Nullable Runnable runnable2) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        newSingleThreadExecutor.execute(new h(runnable, runnable2));
        newSingleThreadExecutor.shutdown();
    }

    public static SrvApplicationImpl getInstance() {
        return instance;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$executeAsync$0(Runnable runnable, Runnable runnable2) {
        runnable.run();
        if (runnable2 != null) {
            getInstance().post(runnable2);
        }
    }

    public void connect() {
        if (Engine.isStarted()) {
            Engine.connect();
        }
    }

    /* access modifiers changed from: protected */
    public SrvAppDelegate createAppDelegate() {
        return new SrvAppDelegateImpl(this);
    }

    public String getAppName() {
        SrvAppDelegate srvAppDelegate = this.appDelegate;
        if (srvAppDelegate != null) {
            return srvAppDelegate.getAppName();
        }
        return "";
    }

    @Nullable
    public Context getApplicationContext() {
        return this.applicationDelegate.getApplicationContext();
    }

    @Nullable
    public Application getApplicationInstance() {
        return this.applicationDelegate.getApplicationInstance();
    }

    public boolean isApplicationResumed() {
        SrvAppDelegate srvAppDelegate = this.appDelegate;
        return (srvAppDelegate instanceof SrvAppDelegateImpl) && ((SrvAppDelegateImpl) srvAppDelegate).isApplicationResumed();
    }

    /* access modifiers changed from: protected */
    public void logAppEvent(@NonNull String str) {
        SrvAppDelegate srvAppDelegate = this.appDelegate;
        if (srvAppDelegate != null) {
            srvAppDelegate.logEvent("APP", str);
        }
    }

    public void onCreate() {
        this.appDelegate = createAppDelegate();
        instance = this;
        this.handler = new Handler(Looper.getMainLooper());
        SharedProfile.createInstance(getApplicationContext());
    }

    public void onHttpError(@NonNull int i10, @NonNull Uri uri) {
    }

    public void onLogCustomKey(@NonNull String str, @NonNull String str2) {
    }

    public void onLowMemory() {
        logAppEvent("onLowMemory()");
    }

    public void onReportError(@NonNull String str, @Nullable Throwable th2) {
    }

    public void onTrimMemory(int i10) {
        logAppEvent("onTrimMemory() " + i10);
    }

    public void post(@NonNull Runnable runnable) {
        this.handler.post(runnable);
    }

    public void postDelayed(Runnable runnable, long j10) {
        this.handler.postDelayed(runnable, j10);
    }

    public void reportNonFatalError(@NonNull String str) {
        onReportError(str, new Exception(str));
    }

    public boolean startEngine(Settings settings) {
        boolean start = Engine.start(settings);
        if (start && Configuration.isInternalBuild() && Configuration.getEnvironment() != PYREnvironment.PYRE_PR) {
            disableSSLCertificateChecking();
        }
        return start;
    }

    public void stopEngine() {
        Engine.stop();
    }
}
