package com.urbanairship.http;

import com.urbanairship.json.JsonValue;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002H\u0002JX\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/http/DefaultHttpClient;", "Lcom/urbanairship/http/HttpClient;", "", "", "", "headers", "a", "T", "Landroid/net/Uri;", "url", "method", "Lcom/urbanairship/http/RequestBody;", "body", "", "followRedirects", "Lcom/urbanairship/http/ResponseParser;", "parser", "Lcom/urbanairship/http/Response;", "execute", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class DefaultHttpClient implements HttpClient {
    private final Map<String, String> a(Map<String, ? extends List<String>> map) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                str = "";
            } else if (list.size() > 1) {
                str = JsonValue.wrapOpt(list).toString();
            } else {
                str = (String) z.h0(list);
            }
            linkedHashMap.put(key, str);
        }
        return linkedHashMap;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:28|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        al.c.a(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0088, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r4 = com.urbanairship.http.DefaultHttpClientKt.access$readFully(r0.getErrorStream());
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x0092 */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> com.urbanairship.http.Response<T> execute(@org.jetbrains.annotations.NotNull android.net.Uri r4, @org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r6, com.urbanairship.http.RequestBody r7, boolean r8, @org.jetbrains.annotations.NotNull com.urbanairship.http.ResponseParser<T> r9) {
        /*
            r3 = this;
            java.net.URL r0 = new java.net.URL     // Catch:{ MalformedURLException -> 0x00c2 }
            java.lang.String r4 = r4.toString()     // Catch:{ MalformedURLException -> 0x00c2 }
            r0.<init>(r4)     // Catch:{ MalformedURLException -> 0x00c2 }
            r4 = 0
            android.content.Context r1 = com.urbanairship.UAirship.getApplicationContext()     // Catch:{ all -> 0x00b9 }
            java.net.URLConnection r0 = com.urbanairship.util.ConnectionUtils.openSecureConnection(r1, r0)     // Catch:{ all -> 0x00b9 }
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch:{ all -> 0x00b9 }
            r0.setRequestMethod(r5)     // Catch:{ all -> 0x00b7 }
            r5 = 1
            r0.setDoInput(r5)     // Catch:{ all -> 0x00b7 }
            r1 = 0
            r0.setUseCaches(r1)     // Catch:{ all -> 0x00b7 }
            r2 = 60000(0xea60, float:8.4078E-41)
            r0.setConnectTimeout(r2)     // Catch:{ all -> 0x00b7 }
            r0.setReadTimeout(r2)     // Catch:{ all -> 0x00b7 }
            r0.setAllowUserInteraction(r1)     // Catch:{ all -> 0x00b7 }
            r0.setInstanceFollowRedirects(r8)     // Catch:{ all -> 0x00b7 }
            java.util.Set r6 = r6.entrySet()     // Catch:{ all -> 0x00b7 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x00b7 }
        L_0x0036:
            boolean r8 = r6.hasNext()     // Catch:{ all -> 0x00b7 }
            if (r8 == 0) goto L_0x0052
            java.lang.Object r8 = r6.next()     // Catch:{ all -> 0x00b7 }
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ all -> 0x00b7 }
            java.lang.Object r1 = r8.getKey()     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x00b7 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ all -> 0x00b7 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00b7 }
            r0.setRequestProperty(r1, r8)     // Catch:{ all -> 0x00b7 }
            goto L_0x0036
        L_0x0052:
            if (r7 == 0) goto L_0x0089
            r0.setDoOutput(r5)     // Catch:{ all -> 0x00b7 }
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = r7.getContentType()     // Catch:{ all -> 0x00b7 }
            r0.setRequestProperty(r5, r6)     // Catch:{ all -> 0x00b7 }
            boolean r5 = r7.getCompress()     // Catch:{ all -> 0x00b7 }
            if (r5 == 0) goto L_0x006d
            java.lang.String r5 = "Content-Encoding"
            java.lang.String r6 = "gzip"
            r0.setRequestProperty(r5, r6)     // Catch:{ all -> 0x00b7 }
        L_0x006d:
            java.io.OutputStream r5 = r0.getOutputStream()     // Catch:{ all -> 0x00b7 }
            java.lang.String r6 = r7.getContent()     // Catch:{ all -> 0x0082 }
            boolean r7 = r7.getCompress()     // Catch:{ all -> 0x0082 }
            com.urbanairship.http.DefaultHttpClientKt.b(r5, r6, r7)     // Catch:{ all -> 0x0082 }
            kotlin.Unit r6 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0082 }
            al.c.a(r5, r4)     // Catch:{ all -> 0x00b7 }
            goto L_0x0089
        L_0x0082:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0084 }
        L_0x0084:
            r6 = move-exception
            al.c.a(r5, r4)     // Catch:{ all -> 0x00b7 }
            throw r6     // Catch:{ all -> 0x00b7 }
        L_0x0089:
            java.io.InputStream r4 = r0.getInputStream()     // Catch:{ IOException -> 0x0092 }
            java.lang.String r4 = com.urbanairship.http.DefaultHttpClientKt.a(r4)     // Catch:{ IOException -> 0x0092 }
            goto L_0x009a
        L_0x0092:
            java.io.InputStream r4 = r0.getErrorStream()     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = com.urbanairship.http.DefaultHttpClientKt.a(r4)     // Catch:{ all -> 0x00b7 }
        L_0x009a:
            java.util.Map r5 = r0.getHeaderFields()     // Catch:{ all -> 0x00b7 }
            java.util.Map r5 = r3.a(r5)     // Catch:{ all -> 0x00b7 }
            int r6 = r0.getResponseCode()     // Catch:{ all -> 0x00b7 }
            java.lang.Object r6 = r9.parseResponse(r6, r5, r4)     // Catch:{ all -> 0x00b7 }
            com.urbanairship.http.Response r7 = new com.urbanairship.http.Response     // Catch:{ all -> 0x00b7 }
            int r8 = r0.getResponseCode()     // Catch:{ all -> 0x00b7 }
            r7.<init>(r8, r6, r4, r5)     // Catch:{ all -> 0x00b7 }
            r0.disconnect()
            return r7
        L_0x00b7:
            r4 = move-exception
            goto L_0x00bc
        L_0x00b9:
            r5 = move-exception
            r0 = r4
            r4 = r5
        L_0x00bc:
            if (r0 == 0) goto L_0x00c1
            r0.disconnect()
        L_0x00c1:
            throw r4
        L_0x00c2:
            r4 = move-exception
            com.urbanairship.http.RequestException r5 = new com.urbanairship.http.RequestException
            java.lang.String r6 = "Failed to build URL"
            r5.<init>(r6, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.http.DefaultHttpClient.execute(android.net.Uri, java.lang.String, java.util.Map, com.urbanairship.http.RequestBody, boolean, com.urbanairship.http.ResponseParser):com.urbanairship.http.Response");
    }
}
