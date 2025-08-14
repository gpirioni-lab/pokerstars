package so;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.f;

public class h implements f {

    /* renamed from: a  reason: collision with root package name */
    private final File f46504a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46505b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final ClassLoader f46506c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Object> f46507d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f46508e;

    class a implements PrivilegedAction<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f46509a;

        a(String str) {
            this.f46509a = str;
        }

        /* renamed from: a */
        public InputStream run() {
            if (h.this.f46506c != null) {
                return h.this.f46506c.getResourceAsStream(this.f46509a);
            }
            return ClassLoader.getSystemResourceAsStream(this.f46509a);
        }
    }

    public h(File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("No file directory provided");
        } else if (!file.exists()) {
            throw new IOException("File directory doesn't exist: " + file);
        } else if (file.isDirectory()) {
            this.f46504a = file;
            this.f46505b = null;
            this.f46506c = null;
            Map<String, Object> e10 = e(f("ZoneInfoMap"));
            this.f46507d = e10;
            this.f46508e = Collections.unmodifiableSortedSet(new TreeSet(e10.keySet()));
        } else {
            throw new IOException("File doesn't refer to a directory: " + file);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x002c A[SYNTHETIC, Splitter:B:19:0x002c] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0032 A[SYNTHETIC, Splitter:B:24:0x0032] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.joda.time.f d(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            java.io.InputStream r1 = r5.f(r6)     // Catch:{ IOException -> 0x0020, all -> 0x001e }
            org.joda.time.f r2 = so.b.b(r1, r6)     // Catch:{ IOException -> 0x001c }
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.f46507d     // Catch:{ IOException -> 0x001c }
            java.lang.ref.SoftReference r4 = new java.lang.ref.SoftReference     // Catch:{ IOException -> 0x001c }
            r4.<init>(r2)     // Catch:{ IOException -> 0x001c }
            r3.put(r6, r4)     // Catch:{ IOException -> 0x001c }
            if (r1 == 0) goto L_0x0018
            r1.close()     // Catch:{ IOException -> 0x0018 }
        L_0x0018:
            return r2
        L_0x0019:
            r6 = move-exception
            r0 = r1
            goto L_0x0030
        L_0x001c:
            r2 = move-exception
            goto L_0x0022
        L_0x001e:
            r6 = move-exception
            goto L_0x0030
        L_0x0020:
            r2 = move-exception
            r1 = r0
        L_0x0022:
            r5.h(r2)     // Catch:{ all -> 0x0019 }
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.f46507d     // Catch:{ all -> 0x0019 }
            r2.remove(r6)     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x002f
            r1.close()     // Catch:{ IOException -> 0x002f }
        L_0x002f:
            return r0
        L_0x0030:
            if (r0 == 0) goto L_0x0035
            r0.close()     // Catch:{ IOException -> 0x0035 }
        L_0x0035:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: so.h.d(java.lang.String):org.joda.time.f");
    }

    private static Map<String, Object> e(InputStream inputStream) throws IOException {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            g(dataInputStream, concurrentHashMap);
            concurrentHashMap.put("UTC", new SoftReference(f.f45274b));
            return concurrentHashMap;
        } finally {
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    private InputStream f(String str) throws IOException {
        String str2;
        if (this.f46504a != null) {
            return new FileInputStream(new File(this.f46504a, str));
        }
        String concat = this.f46505b.concat(str);
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new a(concat));
        if (inputStream != null) {
            return inputStream;
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Resource not found: \"");
        sb2.append(concat);
        sb2.append("\" ClassLoader: ");
        ClassLoader classLoader = this.f46506c;
        if (classLoader != null) {
            str2 = classLoader.toString();
        } else {
            str2 = "system";
        }
        sb2.append(str2);
        throw new IOException(sb2.toString());
    }

    private static void g(DataInputStream dataInputStream, Map<String, Object> map) throws IOException {
        int readUnsignedShort = dataInputStream.readUnsignedShort();
        String[] strArr = new String[readUnsignedShort];
        int i10 = 0;
        for (int i11 = 0; i11 < readUnsignedShort; i11++) {
            strArr[i11] = dataInputStream.readUTF().intern();
        }
        int readUnsignedShort2 = dataInputStream.readUnsignedShort();
        while (i10 < readUnsignedShort2) {
            try {
                map.put(strArr[dataInputStream.readUnsignedShort()], strArr[dataInputStream.readUnsignedShort()]);
                i10++;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Corrupt zone info map");
            }
        }
    }

    public f a(String str) {
        Object obj;
        if (str == null || (obj = this.f46507d.get(str)) == null) {
            return null;
        }
        if (obj instanceof SoftReference) {
            f fVar = (f) ((SoftReference) obj).get();
            if (fVar != null) {
                return fVar;
            }
            return d(str);
        } else if (str.equals(obj)) {
            return d(str);
        } else {
            return a((String) obj);
        }
    }

    public Set<String> b() {
        return this.f46508e;
    }

    /* access modifiers changed from: protected */
    public void h(Exception exc) {
        exc.printStackTrace();
    }

    public h(String str) throws IOException {
        this(str, (ClassLoader) null, false);
    }

    private h(String str, ClassLoader classLoader, boolean z10) throws IOException {
        if (str != null) {
            if (!str.endsWith("/")) {
                str = str + '/';
            }
            this.f46504a = null;
            this.f46505b = str;
            if (classLoader == null && !z10) {
                classLoader = getClass().getClassLoader();
            }
            this.f46506c = classLoader;
            Map<String, Object> e10 = e(f("ZoneInfoMap"));
            this.f46507d = e10;
            this.f46508e = Collections.unmodifiableSortedSet(new TreeSet(e10.keySet()));
            return;
        }
        throw new IllegalArgumentException("No resource path provided");
    }
}
