package s9;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import r7.a;
import u7.c;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J$\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0003R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0019"}, d2 = {"Ls9/p;", "", "Landroid/content/Context;", "context", "Ljava/io/File;", "privateDirectory", "Landroid/net/Uri;", "publicDirectory", "", "g", "", "path", "filename", "f", "root", "", "d", "b", "fileOrDirectory", "e", "", "[Ljava/lang/String;", "FILE_DIRS", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f27927a = new p();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f27928b = {"/images", "/voice", "/documents"};

    private p() {
    }

    public static final void b(@NotNull File file) {
        s0.a(new o(file));
    }

    /* access modifiers changed from: private */
    public static final void c(File file) {
        d(file);
    }

    public static final void d(@NotNull File file) {
        String path = file.getPath();
        try {
            for (String str : f27928b) {
                boolean unused = k.h(new File(path + str));
            }
        } catch (IOException unused2) {
            for (String str2 : f27928b) {
                e(new File(path + str2));
            }
        }
    }

    private static final void e(File file) {
        if (file == null) {
            c.f17176a.d("FileUtils", a.ERR_00000143, "file path is null");
            return;
        }
        if (file.isDirectory()) {
            c cVar = c.f17176a;
            cVar.a("FileUtils", "deleteRecursive: deleting directory: " + file.getAbsolutePath());
            if (file.listFiles() == null) {
                cVar.d("FileUtils", a.ERR_00000144, "File list is null");
                return;
            }
            for (File file2 : file.listFiles()) {
                c.f17176a.a("FileUtils", "deleteRecursive: deleting file: " + file2.getAbsolutePath());
                e(file2);
            }
        }
        file.delete();
    }

    public static final File f(@NotNull Context context, @NotNull String str, String str2) {
        File file = new File(context.getApplicationContext().getFilesDir().toString() + str);
        File file2 = new File(file, str2);
        if (file.exists() || file.mkdirs()) {
            return file2;
        }
        c.f17176a.d("FileUtils", a.ERR_00000014, "getFilePath: folder could not be created");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x007e A[SYNTHETIC, Splitter:B:46:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0086 A[Catch:{ IOException -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x008b A[Catch:{ IOException -> 0x0082 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x009a A[SYNTHETIC, Splitter:B:58:0x009a] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00a2 A[Catch:{ IOException -> 0x009e }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00a7 A[Catch:{ IOException -> 0x009e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean g(@org.jetbrains.annotations.NotNull android.content.Context r8, java.io.File r9, android.net.Uri r10) {
        /*
            java.lang.String r0 = "Failed to close fileOutputStream/parcelFileDescriptor "
            java.lang.String r1 = "FileUtils"
            r2 = 0
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0070, all -> 0x006c }
            r4.<init>(r9)     // Catch:{ Exception -> 0x0070, all -> 0x006c }
            if (r10 == 0) goto L_0x0024
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch:{ Exception -> 0x001e, all -> 0x0018 }
            java.lang.String r9 = "w"
            android.os.ParcelFileDescriptor r8 = r8.openFileDescriptor(r10, r9)     // Catch:{ Exception -> 0x001e, all -> 0x0018 }
            goto L_0x0025
        L_0x0018:
            r8 = move-exception
            r9 = r3
            r10 = r9
        L_0x001b:
            r3 = r4
            goto L_0x0098
        L_0x001e:
            r8 = move-exception
            r9 = r3
            r10 = r9
        L_0x0021:
            r3 = r4
            goto L_0x0073
        L_0x0024:
            r8 = r3
        L_0x0025:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0067, all -> 0x0062 }
            if (r8 == 0) goto L_0x002e
            java.io.FileDescriptor r10 = r8.getFileDescriptor()     // Catch:{ Exception -> 0x0067, all -> 0x0062 }
            goto L_0x002f
        L_0x002e:
            r10 = r3
        L_0x002f:
            r9.<init>(r10)     // Catch:{ Exception -> 0x0067, all -> 0x0062 }
            r10 = 5120(0x1400, float:7.175E-42)
            byte[] r10 = new byte[r10]     // Catch:{ Exception -> 0x005c, all -> 0x0056 }
        L_0x0036:
            int r3 = r4.read(r10)     // Catch:{ Exception -> 0x005c, all -> 0x0056 }
            if (r3 <= 0) goto L_0x0040
            r9.write(r10, r2, r3)     // Catch:{ Exception -> 0x005c, all -> 0x0056 }
            goto L_0x0036
        L_0x0040:
            r4.close()     // Catch:{ IOException -> 0x004c }
            r9.close()     // Catch:{ IOException -> 0x004c }
            if (r8 == 0) goto L_0x0054
            r8.close()     // Catch:{ IOException -> 0x004c }
            goto L_0x0054
        L_0x004c:
            r8 = move-exception
            u7.c r9 = u7.c.f17176a
            r7.a r10 = r7.a.ERR_00000013
            r9.e(r1, r10, r0, r8)
        L_0x0054:
            r8 = 1
            return r8
        L_0x0056:
            r10 = move-exception
            r3 = r4
            r7 = r10
            r10 = r8
            r8 = r7
            goto L_0x0098
        L_0x005c:
            r10 = move-exception
            r3 = r4
            r7 = r10
            r10 = r8
            r8 = r7
            goto L_0x0073
        L_0x0062:
            r9 = move-exception
            r10 = r8
            r8 = r9
            r9 = r3
            goto L_0x001b
        L_0x0067:
            r9 = move-exception
            r10 = r8
            r8 = r9
            r9 = r3
            goto L_0x0021
        L_0x006c:
            r8 = move-exception
            r9 = r3
            r10 = r9
            goto L_0x0098
        L_0x0070:
            r8 = move-exception
            r9 = r3
            r10 = r9
        L_0x0073:
            u7.c r4 = u7.c.f17176a     // Catch:{ all -> 0x0097 }
            r7.a r5 = r7.a.ERR_00000012     // Catch:{ all -> 0x0097 }
            java.lang.String r6 = "Failed to copy file from privateDir to publicDir. "
            r4.e(r1, r5, r6, r8)     // Catch:{ all -> 0x0097 }
            if (r3 == 0) goto L_0x0084
            r3.close()     // Catch:{ IOException -> 0x0082 }
            goto L_0x0084
        L_0x0082:
            r8 = move-exception
            goto L_0x008f
        L_0x0084:
            if (r9 == 0) goto L_0x0089
            r9.close()     // Catch:{ IOException -> 0x0082 }
        L_0x0089:
            if (r10 == 0) goto L_0x0096
            r10.close()     // Catch:{ IOException -> 0x0082 }
            goto L_0x0096
        L_0x008f:
            u7.c r9 = u7.c.f17176a
            r7.a r10 = r7.a.ERR_00000013
            r9.e(r1, r10, r0, r8)
        L_0x0096:
            return r2
        L_0x0097:
            r8 = move-exception
        L_0x0098:
            if (r3 == 0) goto L_0x00a0
            r3.close()     // Catch:{ IOException -> 0x009e }
            goto L_0x00a0
        L_0x009e:
            r9 = move-exception
            goto L_0x00ab
        L_0x00a0:
            if (r9 == 0) goto L_0x00a5
            r9.close()     // Catch:{ IOException -> 0x009e }
        L_0x00a5:
            if (r10 == 0) goto L_0x00b2
            r10.close()     // Catch:{ IOException -> 0x009e }
            goto L_0x00b2
        L_0x00ab:
            u7.c r10 = u7.c.f17176a
            r7.a r2 = r7.a.ERR_00000013
            r10.e(r1, r2, r0, r9)
        L_0x00b2:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.p.g(android.content.Context, java.io.File, android.net.Uri):boolean");
    }
}
