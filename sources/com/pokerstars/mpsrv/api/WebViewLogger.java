package com.pokerstars.mpsrv.api;

import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;

public final class WebViewLogger {
    @NotNull
    private static final String ABOUT_BLACK = "about:blank";
    @NotNull
    private static final String EMPTY = "empty";
    @NotNull
    private static final String HTTPS = "https://";
    @NotNull
    public static final WebViewLogger INSTANCE = new WebViewLogger();
    private static final int MAX_SIZE_PER_ENTRY = 60;
    @NotNull
    private static final HashMap<WeakReference<SrvWebViewClient.SrvWebView>, String> allWebViews = new HashMap<>();

    private WebViewLogger() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0012 A[Catch:{ all -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0062 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String composeWebViewDescription(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L_0x000f
            int r2 = r9.length()     // Catch:{ all -> 0x000d }
            if (r2 != 0) goto L_0x000b
            goto L_0x000f
        L_0x000b:
            r2 = 0
            goto L_0x0010
        L_0x000d:
            r9 = move-exception
            goto L_0x005d
        L_0x000f:
            r2 = 1
        L_0x0010:
            if (r2 != 0) goto L_0x0060
            if (r10 == 0) goto L_0x0047
            java.lang.String r10 = "https://"
            r2 = 2
            boolean r10 = kotlin.text.r.R(r9, r10, r1, r2, r0)     // Catch:{ all -> 0x000d }
            if (r10 == 0) goto L_0x0030
            java.lang.String r2 = com.pokerstars.mpsrv.impl.WebViewUtils.safeToLogUrl(r9)     // Catch:{ all -> 0x000d }
            if (r2 == 0) goto L_0x002f
            java.lang.String r3 = "https://"
            java.lang.String r4 = ""
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r9 = kotlin.text.r.N(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x000d }
            goto L_0x0030
        L_0x002f:
            r9 = r0
        L_0x0030:
            if (r9 == 0) goto L_0x0045
            int r10 = r9.length()     // Catch:{ all -> 0x0041 }
            r0 = 60
            int r10 = hl.m.g(r10, r0)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = r9.substring(r1, r10)     // Catch:{ all -> 0x0041 }
            goto L_0x0060
        L_0x0041:
            r10 = move-exception
            r0 = r9
            r9 = r10
            goto L_0x005d
        L_0x0045:
            r0 = r9
            goto L_0x0060
        L_0x0047:
            int r9 = r9.length()     // Catch:{ all -> 0x000d }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x000d }
            r10.<init>()     // Catch:{ all -> 0x000d }
            java.lang.String r1 = "data - size "
            r10.append(r1)     // Catch:{ all -> 0x000d }
            r10.append(r9)     // Catch:{ all -> 0x000d }
            java.lang.String r0 = r10.toString()     // Catch:{ all -> 0x000d }
            goto L_0x0060
        L_0x005d:
            r8.reportException(r9)
        L_0x0060:
            if (r0 != 0) goto L_0x0064
            java.lang.String r0 = "empty"
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpsrv.api.WebViewLogger.composeWebViewDescription(java.lang.String, boolean):java.lang.String");
    }

    public static final void finalize(@NotNull SrvWebViewClient.SrvWebView srvWebView) {
        SrvApplicationImpl.getInstance().post(new b(srvWebView));
    }

    /* access modifiers changed from: private */
    public static final void finalize$lambda$0(SrvWebViewClient.SrvWebView srvWebView) {
        INSTANCE.removeWebView(srvWebView);
    }

    private final void logKey(StringBuilder sb2) {
        SrvApplicationImpl.getInstance().onLogCustomKey("WebViews", sb2.toString());
    }

    public static final void registerWebView(@NotNull SrvWebViewClient.SrvWebView srvWebView) {
        try {
            allWebViews.put(new WeakReference(srvWebView), EMPTY);
        } catch (Throwable th2) {
            INSTANCE.reportException(th2);
        }
    }

    private final void removeWebView(SrvWebViewClient.SrvWebView srvWebView) {
        WeakReference weakReference = null;
        try {
            for (WeakReference next : allWebViews.keySet()) {
                if (Intrinsics.a(next.get(), srvWebView)) {
                    weakReference = next;
                }
            }
            HashMap<WeakReference<SrvWebViewClient.SrvWebView>, String> hashMap = allWebViews;
            t0.d(hashMap).remove(weakReference);
            StringBuilder sb2 = new StringBuilder();
            for (String append : hashMap.values()) {
                sb2.append(append);
                sb2.append("\n");
            }
            logKey(sb2);
        } catch (Throwable th2) {
            reportException(th2);
        }
    }

    private final void reportException(Throwable th2) {
        SrvApplicationImpl.getInstance().onReportError("WebViewLogger error", th2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        if (kotlin.jvm.internal.Intrinsics.a("about:blank", r11) == false) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void updateData(@org.jetbrains.annotations.NotNull android.webkit.WebView r10, java.lang.String r11, boolean r12) {
        /*
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ all -> 0x0088 }
            r0.<init>()     // Catch:{ all -> 0x0088 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0088 }
            r1.<init>()     // Catch:{ all -> 0x0088 }
            java.util.HashMap<java.lang.ref.WeakReference<com.pokerstars.mpsrv.api.SrvWebViewClient$SrvWebView>, java.lang.String> r2 = allWebViews     // Catch:{ all -> 0x0088 }
            java.util.Set r2 = r2.keySet()     // Catch:{ all -> 0x0088 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0088 }
        L_0x0014:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0088 }
            if (r3 == 0) goto L_0x006c
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0088 }
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch:{ all -> 0x0088 }
            java.lang.Object r4 = r3.get()     // Catch:{ all -> 0x0088 }
            com.pokerstars.mpsrv.api.SrvWebViewClient$SrvWebView r4 = (com.pokerstars.mpsrv.api.SrvWebViewClient.SrvWebView) r4     // Catch:{ all -> 0x0088 }
            if (r4 != 0) goto L_0x002c
            r0.add(r3)     // Catch:{ all -> 0x0088 }
            goto L_0x0014
        L_0x002c:
            if (r4 != r10) goto L_0x005b
            java.util.HashMap<java.lang.ref.WeakReference<com.pokerstars.mpsrv.api.SrvWebViewClient$SrvWebView>, java.lang.String> r4 = allWebViews     // Catch:{ all -> 0x0088 }
            java.lang.Object r5 = r4.get(r3)     // Catch:{ all -> 0x0088 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0088 }
            if (r5 == 0) goto L_0x0052
            r5 = 1
            r6 = 0
            if (r11 == 0) goto L_0x0047
            java.lang.String r7 = "https://"
            r8 = 2
            r9 = 0
            boolean r7 = kotlin.text.r.R(r11, r7, r6, r8, r9)     // Catch:{ all -> 0x0088 }
            if (r7 != r5) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r5 = 0
        L_0x0048:
            if (r5 != 0) goto L_0x0052
            java.lang.String r5 = "about:blank"
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ all -> 0x0088 }
            if (r5 == 0) goto L_0x005b
        L_0x0052:
            com.pokerstars.mpsrv.api.WebViewLogger r5 = INSTANCE     // Catch:{ all -> 0x0088 }
            java.lang.String r5 = r5.composeWebViewDescription(r11, r12)     // Catch:{ all -> 0x0088 }
            r4.put(r3, r5)     // Catch:{ all -> 0x0088 }
        L_0x005b:
            java.util.HashMap<java.lang.ref.WeakReference<com.pokerstars.mpsrv.api.SrvWebViewClient$SrvWebView>, java.lang.String> r4 = allWebViews     // Catch:{ all -> 0x0088 }
            java.lang.Object r3 = r4.get(r3)     // Catch:{ all -> 0x0088 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0088 }
            r1.append(r3)     // Catch:{ all -> 0x0088 }
            java.lang.String r3 = "\n"
            r1.append(r3)     // Catch:{ all -> 0x0088 }
            goto L_0x0014
        L_0x006c:
            java.util.Iterator r10 = r0.iterator()     // Catch:{ all -> 0x0088 }
        L_0x0070:
            boolean r11 = r10.hasNext()     // Catch:{ all -> 0x0088 }
            if (r11 == 0) goto L_0x0082
            java.lang.Object r11 = r10.next()     // Catch:{ all -> 0x0088 }
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11     // Catch:{ all -> 0x0088 }
            java.util.HashMap<java.lang.ref.WeakReference<com.pokerstars.mpsrv.api.SrvWebViewClient$SrvWebView>, java.lang.String> r12 = allWebViews     // Catch:{ all -> 0x0088 }
            r12.remove(r11)     // Catch:{ all -> 0x0088 }
            goto L_0x0070
        L_0x0082:
            com.pokerstars.mpsrv.api.WebViewLogger r10 = INSTANCE     // Catch:{ all -> 0x0088 }
            r10.logKey(r1)     // Catch:{ all -> 0x0088 }
            goto L_0x008e
        L_0x0088:
            r10 = move-exception
            com.pokerstars.mpsrv.api.WebViewLogger r11 = INSTANCE
            r11.reportException(r10)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpsrv.api.WebViewLogger.updateData(android.webkit.WebView, java.lang.String, boolean):void");
    }
}
