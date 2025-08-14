package com.urbanairship.http;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\t"}, d2 = {"Ljava/io/InputStream;", "", "a", "Ljava/io/OutputStream;", "content", "", "gzip", "", "b", "urbanairship-core_release"}, k = 2, mv = {1, 7, 1})
public final class DefaultHttpClientKt {
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0043, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0044, code lost:
        al.c.a(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(java.io.InputStream r4) {
        /*
            java.nio.charset.Charset r0 = kotlin.text.b.f43366b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r4, r0)
            boolean r4 = r1 instanceof java.io.BufferedReader
            if (r4 == 0) goto L_0x000e
            java.io.BufferedReader r1 = (java.io.BufferedReader) r1
            goto L_0x0016
        L_0x000e:
            java.io.BufferedReader r4 = new java.io.BufferedReader
            r0 = 8192(0x2000, float:1.14794E-41)
            r4.<init>(r1, r0)
            r1 = r4
        L_0x0016:
            r4 = 0
            kotlin.sequences.Sequence r0 = al.m.d(r1)     // Catch:{ all -> 0x0041 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
            r2.<init>()     // Catch:{ all -> 0x0041 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0041 }
        L_0x0024:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x0041 }
            if (r3 == 0) goto L_0x0039
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x0041 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0041 }
            r2.append(r3)     // Catch:{ all -> 0x0041 }
            r3 = 10
            r2.append(r3)     // Catch:{ all -> 0x0041 }
            goto L_0x0024
        L_0x0039:
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0041 }
            al.c.a(r1, r4)
            return r0
        L_0x0041:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0043 }
        L_0x0043:
            r0 = move-exception
            al.c.a(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.http.DefaultHttpClientKt.a(java.io.InputStream):java.lang.String");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        al.c.a(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0021, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0024, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0025, code lost:
        al.c.a(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0028, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x003b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x003c, code lost:
        al.c.a(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x003f, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(java.io.OutputStream r2, java.lang.String r3, boolean r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x0029
            java.util.zip.GZIPOutputStream r4 = new java.util.zip.GZIPOutputStream
            r4.<init>(r2)
            java.nio.charset.Charset r2 = kotlin.text.b.f43366b     // Catch:{ all -> 0x0022 }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0022 }
            r1.<init>(r4, r2)     // Catch:{ all -> 0x0022 }
            r1.write(r3)     // Catch:{ all -> 0x001b }
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x001b }
            al.c.a(r1, r0)     // Catch:{ all -> 0x0022 }
            al.c.a(r4, r0)
            goto L_0x0038
        L_0x001b:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001d }
        L_0x001d:
            r3 = move-exception
            al.c.a(r1, r2)     // Catch:{ all -> 0x0022 }
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0024 }
        L_0x0024:
            r3 = move-exception
            al.c.a(r4, r2)
            throw r3
        L_0x0029:
            java.nio.charset.Charset r4 = kotlin.text.b.f43366b
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter
            r1.<init>(r2, r4)
            r1.write(r3)     // Catch:{ all -> 0x0039 }
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0039 }
            al.c.a(r1, r0)
        L_0x0038:
            return
        L_0x0039:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x003b }
        L_0x003b:
            r3 = move-exception
            al.c.a(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.http.DefaultHttpClientKt.b(java.io.OutputStream, java.lang.String, boolean):void");
    }
}
