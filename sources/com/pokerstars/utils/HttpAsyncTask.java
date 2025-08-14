package com.pokerstars.utils;

import android.os.AsyncTask;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class HttpAsyncTask extends AsyncTask<Void, Void, Response> {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final String GET = "GET";
    private static final int KEEP_ALIVE_SECONDS = 30;
    private static final int MAXIMUM_POOL_SIZE;
    private static final String POST = "POST";
    private static final int READ_BUFFER = 1024;
    private static final BlockingQueue<Runnable> sPoolWorkQueue;
    private static final Set<HttpAsyncTask> tasks = new HashSet();
    private static final ThreadPoolExecutor threadPoolExecutor;
    private Header[] headers;
    private long httpRequestId;
    private final String method;
    private String payload;
    private URL url;

    public static class Header {
        public String key;
        public String value;

        public Header(String str, String str2) {
            this.key = str;
            this.value = str2;
        }
    }

    public static class Response {
        public int code;
        public byte[] data;
        public String message;
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = availableProcessors;
        int max = Math.max(2, Math.min(availableProcessors - 1, 4));
        CORE_POOL_SIZE = max;
        int i10 = (availableProcessors * 2) + 1;
        MAXIMUM_POOL_SIZE = i10;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        sPoolWorkQueue = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(max, i10, 30, TimeUnit.SECONDS, linkedBlockingQueue);
        threadPoolExecutor = threadPoolExecutor2;
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
    }

    private HttpAsyncTask(String str, Header[] headerArr, long j10) {
        this.method = "GET";
        this.httpRequestId = j10;
        this.headers = headerArr;
        try {
            this.url = new URL(str);
        } catch (MalformedURLException unused) {
        }
    }

    public static void _createAndExecuteGet(String str, Header[] headerArr, long j10) {
        try {
            new HttpAsyncTask(str, headerArr, j10).executeOnExecutor(threadPoolExecutor, new Void[0]);
        } catch (Exception unused) {
        }
    }

    public static void _createAndExecutePost(String str, String str2, Header[] headerArr, long j10) {
        try {
            new HttpAsyncTask(str, str2, headerArr, j10).executeOnExecutor(threadPoolExecutor, new Void[0]);
        } catch (Exception unused) {
        }
    }

    private native boolean isInternalBuild();

    private native void response(String str, int i10, String str2, byte[] bArr, long j10);

    /* access modifiers changed from: protected */
    public void onCancelled() {
        tasks.remove(this);
    }

    /* access modifiers changed from: protected */
    public void onPreExecute() {
        tasks.add(this);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x017b  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:32:0x0063=Splitter:B:32:0x0063, B:58:0x010e=Splitter:B:58:0x010e} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.pokerstars.utils.HttpAsyncTask.Response doInBackground(java.lang.Void... r11) {
        /*
            r10 = this;
            com.pokerstars.utils.HttpAsyncTask$Response r11 = new com.pokerstars.utils.HttpAsyncTask$Response
            r11.<init>()
            java.net.URL r0 = r10.url
            if (r0 != 0) goto L_0x000e
            java.lang.String r0 = "MalformedURLException"
            r11.message = r0
            return r11
        L_0x000e:
            r0 = 0
            java.lang.String r1 = r10.method     // Catch:{ Exception -> 0x016c }
            r2 = -1
            int r3 = r1.hashCode()     // Catch:{ Exception -> 0x016c }
            r4 = 70454(0x11336, float:9.8727E-41)
            java.lang.String r5 = "POST"
            java.lang.String r6 = "GET"
            r7 = 1
            r8 = 0
            if (r3 == r4) goto L_0x002f
            r4 = 2461856(0x2590a0, float:3.449795E-39)
            if (r3 == r4) goto L_0x0027
            goto L_0x0036
        L_0x0027:
            boolean r1 = r1.equals(r5)     // Catch:{ Exception -> 0x016c }
            if (r1 == 0) goto L_0x0036
            r2 = 1
            goto L_0x0036
        L_0x002f:
            boolean r1 = r1.equals(r6)     // Catch:{ Exception -> 0x016c }
            if (r1 == 0) goto L_0x0036
            r2 = 0
        L_0x0036:
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.String r3 = "NonSecureHttpException"
            r4 = 60000(0xea60, float:8.4078E-41)
            r9 = 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L_0x00ee
            if (r2 != r7) goto L_0x00d5
            java.net.URL r2 = r10.url     // Catch:{ Exception -> 0x016c }
            java.net.URLConnection r2 = r2.openConnection()     // Catch:{ Exception -> 0x016c }
            java.lang.Object r2 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r2)     // Catch:{ Exception -> 0x016c }
            java.net.URLConnection r2 = (java.net.URLConnection) r2     // Catch:{ Exception -> 0x016c }
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ Exception -> 0x016c }
            boolean r0 = r10.isInternalBuild()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r0 != 0) goto L_0x0063
            boolean r0 = r2 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r0 != 0) goto L_0x0063
            r11.message = r3     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r2 == 0) goto L_0x0062
            r2.disconnect()
        L_0x0062:
            return r11
        L_0x0063:
            r2.setConnectTimeout(r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r2.setDoOutput(r7)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            com.pokerstars.utils.HttpAsyncTask$Header[] r0 = r10.headers     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r3 = r0.length     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r4 = 0
        L_0x006d:
            if (r4 >= r3) goto L_0x007b
            r6 = r0[r4]     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r7 = r6.key     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r6 = r6.value     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r2.setRequestProperty(r7, r6)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r4 = r4 + 1
            goto L_0x006d
        L_0x007b:
            r2.setRequestMethod(r5)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.io.DataOutputStream r0 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.io.OutputStream r3 = r2.getOutputStream()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r3 = r10.payload     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r4 = "UTF-8"
            byte[] r3 = r3.getBytes(r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r4 = r3.length     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r0.write(r3, r8, r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r2.connect()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r3 = r2.getResponseCode()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r3 != r1) goto L_0x00c5
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r4 = r2.getContentLength()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r4 = java.lang.Math.max(r4, r9)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r1.<init>(r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.io.InputStream r4 = r2.getInputStream()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            byte[] r5 = new byte[r9]     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
        L_0x00af:
            int r6 = r4.read(r5)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r6 <= 0) goto L_0x00b9
            r1.write(r5, r8, r6)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            goto L_0x00af
        L_0x00b9:
            byte[] r4 = r1.toByteArray()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.data = r4     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.code = r3     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r1.close()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            goto L_0x00cd
        L_0x00c5:
            r11.code = r3     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r1 = r2.getResponseMessage()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.message = r1     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
        L_0x00cd:
            r0.flush()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r0.close()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            goto L_0x0160
        L_0x00d5:
            java.lang.Exception r1 = new java.lang.Exception     // Catch:{ Exception -> 0x016c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016c }
            r2.<init>()     // Catch:{ Exception -> 0x016c }
            java.lang.String r3 = "No method handler for "
            r2.append(r3)     // Catch:{ Exception -> 0x016c }
            java.lang.String r3 = r10.method     // Catch:{ Exception -> 0x016c }
            r2.append(r3)     // Catch:{ Exception -> 0x016c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x016c }
            r1.<init>(r2)     // Catch:{ Exception -> 0x016c }
            throw r1     // Catch:{ Exception -> 0x016c }
        L_0x00ee:
            java.net.URL r2 = r10.url     // Catch:{ Exception -> 0x016c }
            java.net.URLConnection r2 = r2.openConnection()     // Catch:{ Exception -> 0x016c }
            java.lang.Object r2 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r2)     // Catch:{ Exception -> 0x016c }
            java.net.URLConnection r2 = (java.net.URLConnection) r2     // Catch:{ Exception -> 0x016c }
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ Exception -> 0x016c }
            boolean r0 = r10.isInternalBuild()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r0 != 0) goto L_0x010e
            boolean r0 = r2 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r0 != 0) goto L_0x010e
            r11.message = r3     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r2 == 0) goto L_0x010d
            r2.disconnect()
        L_0x010d:
            return r11
        L_0x010e:
            r2.setConnectTimeout(r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r2.setRequestMethod(r6)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            com.pokerstars.utils.HttpAsyncTask$Header[] r0 = r10.headers     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r3 = r0.length     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r4 = 0
        L_0x0118:
            if (r4 >= r3) goto L_0x0126
            r5 = r0[r4]     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r6 = r5.key     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r5 = r5.value     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r2.setRequestProperty(r6, r5)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r4 = r4 + 1
            goto L_0x0118
        L_0x0126:
            r2.connect()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r0 = r2.getResponseCode()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r0 != r1) goto L_0x0158
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r3 = r2.getContentLength()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            int r3 = java.lang.Math.max(r3, r9)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.io.InputStream r3 = r2.getInputStream()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            byte[] r4 = new byte[r9]     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
        L_0x0142:
            int r5 = r3.read(r4)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            if (r5 <= 0) goto L_0x014c
            r1.write(r4, r8, r5)     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            goto L_0x0142
        L_0x014c:
            byte[] r3 = r1.toByteArray()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.data = r3     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.code = r0     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r1.close()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            goto L_0x0160
        L_0x0158:
            r11.code = r0     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            java.lang.String r0 = r2.getResponseMessage()     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
            r11.message = r0     // Catch:{ Exception -> 0x0167, all -> 0x0164 }
        L_0x0160:
            r2.disconnect()
            goto L_0x0178
        L_0x0164:
            r11 = move-exception
            r0 = r2
            goto L_0x0179
        L_0x0167:
            r1 = move-exception
            r0 = r2
            goto L_0x016d
        L_0x016a:
            r11 = move-exception
            goto L_0x0179
        L_0x016c:
            r1 = move-exception
        L_0x016d:
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x016a }
            r11.message = r1     // Catch:{ all -> 0x016a }
            if (r0 == 0) goto L_0x0178
            r0.disconnect()
        L_0x0178:
            return r11
        L_0x0179:
            if (r0 == 0) goto L_0x017e
            r0.disconnect()
        L_0x017e:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.utils.HttpAsyncTask.doInBackground(java.lang.Void[]):com.pokerstars.utils.HttpAsyncTask$Response");
    }

    /* access modifiers changed from: protected */
    public void onPostExecute(Response response) {
        String str = this.method;
        str.hashCode();
        if (str.equals("GET") || str.equals("POST")) {
            URL url2 = this.url;
            response(url2 != null ? url2.getHost() : "", response.code, response.message, response.data, this.httpRequestId);
        }
        tasks.remove(this);
    }

    private HttpAsyncTask(String str, String str2, Header[] headerArr, long j10) {
        this.method = "POST";
        this.payload = str2;
        this.headers = headerArr;
        this.httpRequestId = j10;
        try {
            this.url = new URL(str);
        } catch (MalformedURLException unused) {
        }
    }
}
