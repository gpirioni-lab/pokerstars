package p5;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class b implements Closeable {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final File f13542a;

    /* renamed from: b  reason: collision with root package name */
    private final File f13543b;

    /* renamed from: c  reason: collision with root package name */
    private final File f13544c;

    /* renamed from: d  reason: collision with root package name */
    private final File f13545d;

    /* renamed from: e  reason: collision with root package name */
    private final int f13546e;

    /* renamed from: f  reason: collision with root package name */
    private long f13547f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final int f13548g;

    /* renamed from: h  reason: collision with root package name */
    private long f13549h = 0;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Writer f13550i;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<String, d> f13551j = new LinkedHashMap<>(0, 0.75f, true);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f13552k;

    /* renamed from: l  reason: collision with root package name */
    private long f13553l = 0;

    /* renamed from: m  reason: collision with root package name */
    final ThreadPoolExecutor f13554m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C0189b((a) null));

    /* renamed from: n  reason: collision with root package name */
    private final Callable<Void> f13555n = new a();

    class a implements Callable<Void> {
        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
            return null;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void call() throws java.lang.Exception {
            /*
                r4 = this;
                p5.b r0 = p5.b.this
                monitor-enter(r0)
                p5.b r1 = p5.b.this     // Catch:{ all -> 0x0028 }
                java.io.Writer r1 = r1.f13550i     // Catch:{ all -> 0x0028 }
                r2 = 0
                if (r1 != 0) goto L_0x000e
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                return r2
            L_0x000e:
                p5.b r1 = p5.b.this     // Catch:{ all -> 0x0028 }
                r1.X0()     // Catch:{ all -> 0x0028 }
                p5.b r1 = p5.b.this     // Catch:{ all -> 0x0028 }
                boolean r1 = r1.c0()     // Catch:{ all -> 0x0028 }
                if (r1 == 0) goto L_0x0026
                p5.b r1 = p5.b.this     // Catch:{ all -> 0x0028 }
                r1.z0()     // Catch:{ all -> 0x0028 }
                p5.b r1 = p5.b.this     // Catch:{ all -> 0x0028 }
                r3 = 0
                int unused = r1.f13552k = r3     // Catch:{ all -> 0x0028 }
            L_0x0026:
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                return r2
            L_0x0028:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p5.b.a.call():java.lang.Void");
        }
    }

    /* renamed from: p5.b$b  reason: collision with other inner class name */
    private static final class C0189b implements ThreadFactory {
        private C0189b() {
        }

        /* synthetic */ C0189b(a aVar) {
            this();
        }

        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final d f13557a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final boolean[] f13558b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f13559c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        public void a() throws IOException {
            b.this.L(this, false);
        }

        public void b() {
            if (!this.f13559c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void e() throws IOException {
            b.this.L(this, true);
            this.f13559c = true;
        }

        public File f(int i10) throws IOException {
            File k10;
            synchronized (b.this) {
                if (this.f13557a.f13566f == this) {
                    if (!this.f13557a.f13565e) {
                        this.f13558b[i10] = true;
                    }
                    k10 = this.f13557a.k(i10);
                    if (!b.this.f13542a.exists()) {
                        b.this.f13542a.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return k10;
        }

        private c(d dVar) {
            this.f13557a = dVar;
            this.f13558b = dVar.f13565e ? null : new boolean[b.this.f13548g];
        }
    }

    private final class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f13561a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final long[] f13562b;

        /* renamed from: c  reason: collision with root package name */
        File[] f13563c;

        /* renamed from: d  reason: collision with root package name */
        File[] f13564d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f13565e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public c f13566f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public long f13567g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length == b.this.f13548g) {
                int i10 = 0;
                while (i10 < strArr.length) {
                    try {
                        this.f13562b[i10] = Long.parseLong(strArr[i10]);
                        i10++;
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i10) {
            return this.f13563c[i10];
        }

        public File k(int i10) {
            return this.f13564d[i10];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long append : this.f13562b) {
                sb2.append(' ');
                sb2.append(append);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f13561a = str;
            this.f13562b = new long[b.this.f13548g];
            this.f13563c = new File[b.this.f13548g];
            this.f13564d = new File[b.this.f13548g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f13548g; i10++) {
                sb2.append(i10);
                this.f13563c[i10] = new File(b.this.f13542a, sb2.toString());
                sb2.append(".tmp");
                this.f13564d[i10] = new File(b.this.f13542a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f13569a;

        /* renamed from: b  reason: collision with root package name */
        private final long f13570b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f13571c;

        /* renamed from: d  reason: collision with root package name */
        private final File[] f13572d;

        /* synthetic */ e(b bVar, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f13572d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f13569a = str;
            this.f13570b = j10;
            this.f13572d = fileArr;
            this.f13571c = jArr;
        }
    }

    private b(File file, int i10, int i11, long j10) {
        File file2 = file;
        this.f13542a = file2;
        this.f13546e = i10;
        this.f13543b = new File(file2, "journal");
        this.f13544c = new File(file2, "journal.tmp");
        this.f13545d = new File(file2, "journal.bkp");
        this.f13548g = i11;
        this.f13547f = j10;
    }

    private void D() {
        if (this.f13550i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void E(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0107, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void L(p5.b.c r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            p5.b$d r0 = r10.f13557a     // Catch:{ all -> 0x010e }
            p5.b$c r1 = r0.f13566f     // Catch:{ all -> 0x010e }
            if (r1 != r10) goto L_0x0108
            r1 = 0
            if (r11 == 0) goto L_0x004d
            boolean r2 = r0.f13565e     // Catch:{ all -> 0x010e }
            if (r2 != 0) goto L_0x004d
            r2 = 0
        L_0x0015:
            int r3 = r9.f13548g     // Catch:{ all -> 0x010e }
            if (r2 >= r3) goto L_0x004d
            boolean[] r3 = r10.f13558b     // Catch:{ all -> 0x010e }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x010e }
            if (r3 == 0) goto L_0x0033
            java.io.File r3 = r0.k(r2)     // Catch:{ all -> 0x010e }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x010e }
            if (r3 != 0) goto L_0x0030
            r10.a()     // Catch:{ all -> 0x010e }
            monitor-exit(r9)
            return
        L_0x0030:
            int r2 = r2 + 1
            goto L_0x0015
        L_0x0033:
            r10.a()     // Catch:{ all -> 0x010e }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x010e }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x010e }
            r11.<init>()     // Catch:{ all -> 0x010e }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x010e }
            r11.append(r2)     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x010e }
            r10.<init>(r11)     // Catch:{ all -> 0x010e }
            throw r10     // Catch:{ all -> 0x010e }
        L_0x004d:
            int r10 = r9.f13548g     // Catch:{ all -> 0x010e }
            if (r1 >= r10) goto L_0x0081
            java.io.File r10 = r0.k(r1)     // Catch:{ all -> 0x010e }
            if (r11 == 0) goto L_0x007b
            boolean r2 = r10.exists()     // Catch:{ all -> 0x010e }
            if (r2 == 0) goto L_0x007e
            java.io.File r2 = r0.j(r1)     // Catch:{ all -> 0x010e }
            r10.renameTo(r2)     // Catch:{ all -> 0x010e }
            long[] r10 = r0.f13562b     // Catch:{ all -> 0x010e }
            r3 = r10[r1]     // Catch:{ all -> 0x010e }
            long r5 = r2.length()     // Catch:{ all -> 0x010e }
            long[] r10 = r0.f13562b     // Catch:{ all -> 0x010e }
            r10[r1] = r5     // Catch:{ all -> 0x010e }
            long r7 = r9.f13549h     // Catch:{ all -> 0x010e }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f13549h = r7     // Catch:{ all -> 0x010e }
            goto L_0x007e
        L_0x007b:
            W(r10)     // Catch:{ all -> 0x010e }
        L_0x007e:
            int r1 = r1 + 1
            goto L_0x004d
        L_0x0081:
            int r10 = r9.f13552k     // Catch:{ all -> 0x010e }
            r1 = 1
            int r10 = r10 + r1
            r9.f13552k = r10     // Catch:{ all -> 0x010e }
            r10 = 0
            p5.b.c unused = r0.f13566f = r10     // Catch:{ all -> 0x010e }
            boolean r10 = r0.f13565e     // Catch:{ all -> 0x010e }
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto L_0x00c9
            boolean unused = r0.f13565e = r1     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = "CLEAN"
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            r10.append(r3)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = r0.f13561a     // Catch:{ all -> 0x010e }
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = r0.l()     // Catch:{ all -> 0x010e }
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            r10.append(r2)     // Catch:{ all -> 0x010e }
            if (r11 == 0) goto L_0x00ec
            long r10 = r9.f13553l     // Catch:{ all -> 0x010e }
            r1 = 1
            long r1 = r1 + r10
            r9.f13553l = r1     // Catch:{ all -> 0x010e }
            long unused = r0.f13567g = r10     // Catch:{ all -> 0x010e }
            goto L_0x00ec
        L_0x00c9:
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r10 = r9.f13551j     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r0.f13561a     // Catch:{ all -> 0x010e }
            r10.remove(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            r10.append(r3)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r0.f13561a     // Catch:{ all -> 0x010e }
            r10.append(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            r10.append(r2)     // Catch:{ all -> 0x010e }
        L_0x00ec:
            java.io.Writer r10 = r9.f13550i     // Catch:{ all -> 0x010e }
            a0(r10)     // Catch:{ all -> 0x010e }
            long r10 = r9.f13549h     // Catch:{ all -> 0x010e }
            long r0 = r9.f13547f     // Catch:{ all -> 0x010e }
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x00ff
            boolean r10 = r9.c0()     // Catch:{ all -> 0x010e }
            if (r10 == 0) goto L_0x0106
        L_0x00ff:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f13554m     // Catch:{ all -> 0x010e }
            java.util.concurrent.Callable<java.lang.Void> r11 = r9.f13555n     // Catch:{ all -> 0x010e }
            r10.submit(r11)     // Catch:{ all -> 0x010e }
        L_0x0106:
            monitor-exit(r9)
            return
        L_0x0108:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x010e }
            r10.<init>()     // Catch:{ all -> 0x010e }
            throw r10     // Catch:{ all -> 0x010e }
        L_0x010e:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p5.b.L(p5.b$c, boolean):void");
    }

    private static void T0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            W(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private static void W(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* access modifiers changed from: private */
    public void X0() throws IOException {
        while (this.f13549h > this.f13547f) {
            J0((String) this.f13551j.entrySet().iterator().next().getKey());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized p5.b.c Y(java.lang.String r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.D()     // Catch:{ all -> 0x005d }
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r0 = r5.f13551j     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ all -> 0x005d }
            p5.b$d r0 = (p5.b.d) r0     // Catch:{ all -> 0x005d }
            r1 = -1
            r3 = 0
            int r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x001f
            if (r0 == 0) goto L_0x001d
            long r1 = r0.f13567g     // Catch:{ all -> 0x005d }
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x001f
        L_0x001d:
            monitor-exit(r5)
            return r3
        L_0x001f:
            if (r0 != 0) goto L_0x002c
            p5.b$d r0 = new p5.b$d     // Catch:{ all -> 0x005d }
            r0.<init>(r5, r6, r3)     // Catch:{ all -> 0x005d }
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r7 = r5.f13551j     // Catch:{ all -> 0x005d }
            r7.put(r6, r0)     // Catch:{ all -> 0x005d }
            goto L_0x0034
        L_0x002c:
            p5.b$c r7 = r0.f13566f     // Catch:{ all -> 0x005d }
            if (r7 == 0) goto L_0x0034
            monitor-exit(r5)
            return r3
        L_0x0034:
            p5.b$c r7 = new p5.b$c     // Catch:{ all -> 0x005d }
            r7.<init>(r5, r0, r3)     // Catch:{ all -> 0x005d }
            p5.b.c unused = r0.f13566f = r7     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f13550i     // Catch:{ all -> 0x005d }
            java.lang.String r0 = "DIRTY"
            r8.append(r0)     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f13550i     // Catch:{ all -> 0x005d }
            r0 = 32
            r8.append(r0)     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f13550i     // Catch:{ all -> 0x005d }
            r8.append(r6)     // Catch:{ all -> 0x005d }
            java.io.Writer r6 = r5.f13550i     // Catch:{ all -> 0x005d }
            r8 = 10
            r6.append(r8)     // Catch:{ all -> 0x005d }
            java.io.Writer r6 = r5.f13550i     // Catch:{ all -> 0x005d }
            a0(r6)     // Catch:{ all -> 0x005d }
            monitor-exit(r5)
            return r7
        L_0x005d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p5.b.Y(java.lang.String, long):p5.b$c");
    }

    @TargetApi(26)
    private static void a0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* access modifiers changed from: private */
    public boolean c0() {
        int i10 = this.f13552k;
        if (i10 < 2000 || i10 < this.f13551j.size()) {
            return false;
        }
        return true;
    }

    public static b f0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i11 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    T0(file2, file3, false);
                }
            }
            b bVar = new b(file, i10, i11, j10);
            if (bVar.f13543b.exists()) {
                try {
                    bVar.h0();
                    bVar.g0();
                    return bVar;
                } catch (IOException e10) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                    bVar.V();
                }
            }
            file.mkdirs();
            b bVar2 = new b(file, i10, i11, j10);
            bVar2.z0();
            return bVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private void g0() throws IOException {
        W(this.f13544c);
        Iterator<d> it = this.f13551j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f13566f == null) {
                while (i10 < this.f13548g) {
                    this.f13549h += next.f13562b[i10];
                    i10++;
                }
            } else {
                c unused = next.f13566f = null;
                while (i10 < this.f13548g) {
                    W(next.j(i10));
                    W(next.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|(1:19)(1:20)|21|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r9.f13552k = r0 - r9.f13551j.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006c, code lost:
        if (r1.d() != false) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        z0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0072, code lost:
        r9.f13550i = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r9.f13543b, true), p5.d.f13580a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008b, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x005f */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:23:0x008c=Splitter:B:23:0x008c, B:16:0x005f=Splitter:B:16:0x005f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h0() throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            p5.c r1 = new p5.c
            java.io.FileInputStream r2 = new java.io.FileInputStream
            java.io.File r3 = r9.f13543b
            r2.<init>(r3)
            java.nio.charset.Charset r3 = p5.d.f13580a
            r1.<init>(r2, r3)
            java.lang.String r2 = r1.g()     // Catch:{ all -> 0x00ba }
            java.lang.String r3 = r1.g()     // Catch:{ all -> 0x00ba }
            java.lang.String r4 = r1.g()     // Catch:{ all -> 0x00ba }
            java.lang.String r5 = r1.g()     // Catch:{ all -> 0x00ba }
            java.lang.String r6 = r1.g()     // Catch:{ all -> 0x00ba }
            java.lang.String r7 = "libcore.io.DiskLruCache"
            boolean r7 = r7.equals(r2)     // Catch:{ all -> 0x00ba }
            if (r7 == 0) goto L_0x008c
            java.lang.String r7 = "1"
            boolean r7 = r7.equals(r3)     // Catch:{ all -> 0x00ba }
            if (r7 == 0) goto L_0x008c
            int r7 = r9.f13546e     // Catch:{ all -> 0x00ba }
            java.lang.String r7 = java.lang.Integer.toString(r7)     // Catch:{ all -> 0x00ba }
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x00ba }
            if (r4 == 0) goto L_0x008c
            int r4 = r9.f13548g     // Catch:{ all -> 0x00ba }
            java.lang.String r4 = java.lang.Integer.toString(r4)     // Catch:{ all -> 0x00ba }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x00ba }
            if (r4 == 0) goto L_0x008c
            java.lang.String r4 = ""
            boolean r4 = r4.equals(r6)     // Catch:{ all -> 0x00ba }
            if (r4 == 0) goto L_0x008c
            r0 = 0
        L_0x0055:
            java.lang.String r2 = r1.g()     // Catch:{ EOFException -> 0x005f }
            r9.q0(r2)     // Catch:{ EOFException -> 0x005f }
            int r0 = r0 + 1
            goto L_0x0055
        L_0x005f:
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r2 = r9.f13551j     // Catch:{ all -> 0x00ba }
            int r2 = r2.size()     // Catch:{ all -> 0x00ba }
            int r0 = r0 - r2
            r9.f13552k = r0     // Catch:{ all -> 0x00ba }
            boolean r0 = r1.d()     // Catch:{ all -> 0x00ba }
            if (r0 == 0) goto L_0x0072
            r9.z0()     // Catch:{ all -> 0x00ba }
            goto L_0x0088
        L_0x0072:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00ba }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00ba }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x00ba }
            java.io.File r4 = r9.f13543b     // Catch:{ all -> 0x00ba }
            r5 = 1
            r3.<init>(r4, r5)     // Catch:{ all -> 0x00ba }
            java.nio.charset.Charset r4 = p5.d.f13580a     // Catch:{ all -> 0x00ba }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x00ba }
            r0.<init>(r2)     // Catch:{ all -> 0x00ba }
            r9.f13550i = r0     // Catch:{ all -> 0x00ba }
        L_0x0088:
            p5.d.a(r1)
            return
        L_0x008c:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x00ba }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ba }
            r7.<init>()     // Catch:{ all -> 0x00ba }
            java.lang.String r8 = "unexpected journal header: ["
            r7.append(r8)     // Catch:{ all -> 0x00ba }
            r7.append(r2)     // Catch:{ all -> 0x00ba }
            r7.append(r0)     // Catch:{ all -> 0x00ba }
            r7.append(r3)     // Catch:{ all -> 0x00ba }
            r7.append(r0)     // Catch:{ all -> 0x00ba }
            r7.append(r5)     // Catch:{ all -> 0x00ba }
            r7.append(r0)     // Catch:{ all -> 0x00ba }
            r7.append(r6)     // Catch:{ all -> 0x00ba }
            java.lang.String r0 = "]"
            r7.append(r0)     // Catch:{ all -> 0x00ba }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x00ba }
            r4.<init>(r0)     // Catch:{ all -> 0x00ba }
            throw r4     // Catch:{ all -> 0x00ba }
        L_0x00ba:
            r0 = move-exception
            p5.d.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p5.b.h0():void");
    }

    private void q0(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                str2 = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f13551j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i10, indexOf2);
            }
            d dVar = this.f13551j.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2, (a) null);
                this.f13551j.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                boolean unused = dVar.f13565e = true;
                c unused2 = dVar.f13566f = null;
                dVar.n(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                c unused3 = dVar.f13566f = new c(this, dVar, (a) null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    public synchronized void z0() throws IOException {
        Writer writer = this.f13550i;
        if (writer != null) {
            E(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13544c), d.f13580a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f13546e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f13548g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d next : this.f13551j.values()) {
                if (next.f13566f != null) {
                    bufferedWriter.write("DIRTY " + next.f13561a + 10);
                } else {
                    bufferedWriter.write("CLEAN " + next.f13561a + next.l() + 10);
                }
            }
            E(bufferedWriter);
            if (this.f13543b.exists()) {
                T0(this.f13543b, this.f13545d, true);
            }
            T0(this.f13544c, this.f13543b, false);
            this.f13545d.delete();
            this.f13550i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13543b, true), d.f13580a));
        } catch (Throwable th2) {
            E(bufferedWriter);
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008c, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean J0(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            monitor-enter(r7)
            r7.D()     // Catch:{ all -> 0x008f }
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r0 = r7.f13551j     // Catch:{ all -> 0x008f }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x008f }
            p5.b$d r0 = (p5.b.d) r0     // Catch:{ all -> 0x008f }
            r1 = 0
            if (r0 == 0) goto L_0x008d
            p5.b$c r2 = r0.f13566f     // Catch:{ all -> 0x008f }
            if (r2 == 0) goto L_0x0017
            goto L_0x008d
        L_0x0017:
            int r2 = r7.f13548g     // Catch:{ all -> 0x008f }
            if (r1 >= r2) goto L_0x0059
            java.io.File r2 = r0.j(r1)     // Catch:{ all -> 0x008f }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x008f }
            if (r3 == 0) goto L_0x0043
            boolean r3 = r2.delete()     // Catch:{ all -> 0x008f }
            if (r3 == 0) goto L_0x002c
            goto L_0x0043
        L_0x002c:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x008f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x008f }
            r0.<init>()     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "failed to delete "
            r0.append(r1)     // Catch:{ all -> 0x008f }
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008f }
            r8.<init>(r0)     // Catch:{ all -> 0x008f }
            throw r8     // Catch:{ all -> 0x008f }
        L_0x0043:
            long r2 = r7.f13549h     // Catch:{ all -> 0x008f }
            long[] r4 = r0.f13562b     // Catch:{ all -> 0x008f }
            r5 = r4[r1]     // Catch:{ all -> 0x008f }
            long r2 = r2 - r5
            r7.f13549h = r2     // Catch:{ all -> 0x008f }
            long[] r2 = r0.f13562b     // Catch:{ all -> 0x008f }
            r3 = 0
            r2[r1] = r3     // Catch:{ all -> 0x008f }
            int r1 = r1 + 1
            goto L_0x0017
        L_0x0059:
            int r0 = r7.f13552k     // Catch:{ all -> 0x008f }
            r1 = 1
            int r0 = r0 + r1
            r7.f13552k = r0     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f13550i     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "REMOVE"
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f13550i     // Catch:{ all -> 0x008f }
            r2 = 32
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f13550i     // Catch:{ all -> 0x008f }
            r0.append(r8)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f13550i     // Catch:{ all -> 0x008f }
            r2 = 10
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.util.LinkedHashMap<java.lang.String, p5.b$d> r0 = r7.f13551j     // Catch:{ all -> 0x008f }
            r0.remove(r8)     // Catch:{ all -> 0x008f }
            boolean r8 = r7.c0()     // Catch:{ all -> 0x008f }
            if (r8 == 0) goto L_0x008b
            java.util.concurrent.ThreadPoolExecutor r8 = r7.f13554m     // Catch:{ all -> 0x008f }
            java.util.concurrent.Callable<java.lang.Void> r0 = r7.f13555n     // Catch:{ all -> 0x008f }
            r8.submit(r0)     // Catch:{ all -> 0x008f }
        L_0x008b:
            monitor-exit(r7)
            return r1
        L_0x008d:
            monitor-exit(r7)
            return r1
        L_0x008f:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p5.b.J0(java.lang.String):boolean");
    }

    public void V() throws IOException {
        close();
        d.b(this.f13542a);
    }

    public c X(String str) throws IOException {
        return Y(str, -1);
    }

    public synchronized e b0(String str) throws IOException {
        D();
        d dVar = this.f13551j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f13565e) {
            return null;
        }
        for (File exists : dVar.f13563c) {
            if (!exists.exists()) {
                return null;
            }
        }
        this.f13552k++;
        this.f13550i.append("READ");
        this.f13550i.append(' ');
        this.f13550i.append(str);
        this.f13550i.append(10);
        if (c0()) {
            this.f13554m.submit(this.f13555n);
        }
        return new e(this, str, dVar.f13567g, dVar.f13563c, dVar.f13562b, (a) null);
    }

    public synchronized void close() throws IOException {
        if (this.f13550i != null) {
            Iterator it = new ArrayList(this.f13551j.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f13566f != null) {
                    dVar.f13566f.a();
                }
            }
            X0();
            E(this.f13550i);
            this.f13550i = null;
        }
    }
}
