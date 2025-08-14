package s9;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import r7.a;
import u7.c;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f27903a = Arrays.asList(new String[]{"pdf", "docx", "pptx", "xlsx"});

    private static String a(Uri uri, Context context, String str) {
        String[] split = str.split("\\.");
        String str2 = split[split.length - 1];
        if (!TextUtils.isEmpty(str2) && f27903a.contains(str2.toLowerCase())) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
    }

    public static String b(Uri uri, Context context) {
        Cursor query;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("content")) {
            try {
                return new File(uri.getPath()).getName();
            } catch (Exception e10) {
                c.f17176a.e("DocumentUtils", a.ERR_0000001E, "Failed to retrieve file name", e10);
                return null;
            }
        } else {
            try {
                query = context.getContentResolver().query(uri, (String[]) null, (String) null, (String[]) null, (String) null, (CancellationSignal) null);
                if (query != null) {
                    if (query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndex("_display_name"));
                        c cVar = c.f17176a;
                        cVar.i("DocumentUtils", "File Name: " + string);
                        query.close();
                        return string;
                    }
                }
                if (query == null) {
                    return null;
                }
                query.close();
                return null;
            } catch (Exception e11) {
                c.f17176a.e("DocumentUtils", a.ERR_0000001D, "Failed to retrieve file name", e11);
                return null;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        throw th;
    }

    public static int c(Uri uri, Context context) {
        Cursor query;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("content")) {
            try {
                int length = (int) new File(uri.getPath()).length();
                c cVar = c.f17176a;
                cVar.a("DocumentUtils", "File size: " + length);
                return length;
            } catch (Exception e10) {
                c.f17176a.e("DocumentUtils", a.ERR_0000001C, "Failed to calculate file size", e10);
            }
        } else {
            try {
                query = context.getContentResolver().query(uri, (String[]) null, (String) null, (String[]) null, (String) null, (CancellationSignal) null);
                if (query != null) {
                    if (query.moveToFirst()) {
                        int columnIndex = query.getColumnIndex("_size");
                        if (!query.isNull(columnIndex)) {
                            int parseInt = Integer.parseInt(query.getString(columnIndex));
                            query.close();
                            return parseInt;
                        }
                        query.close();
                        return 0;
                    }
                }
                if (query != null) {
                    query.close();
                }
            } catch (Exception e11) {
                c.f17176a.e("DocumentUtils", a.ERR_0000001B, "Failed to get document size", e11);
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            return 0;
        }
        throw th;
    }

    private static String d(Context context, String str, String str2, byte[] bArr) {
        File f10 = p.f(context, "/documents/" + str2, str);
        if (f10 == null) {
            return null;
        }
        return e(bArr, f10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0048 A[SYNTHETIC, Splitter:B:19:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0077 A[SYNTHETIC, Splitter:B:28:0x0077] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[Catch:{ IOException -> 0x002b }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:25:0x006c=Splitter:B:25:0x006c, B:16:0x003d=Splitter:B:16:0x003d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String e(byte[] r7, java.io.File r8) {
        /*
            java.lang.String r0 = "saveDocumentToDisk: error closing file"
            u7.c r1 = u7.c.f17176a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "saveDocumentToDisk: filePath: "
            r2.append(r3)
            java.lang.String r3 = r8.getAbsolutePath()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "DocumentUtils"
            r1.a(r3, r2)
            r1 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x006a, IOException -> 0x003b, all -> 0x0038 }
            r2.<init>(r8)     // Catch:{ FileNotFoundException -> 0x006a, IOException -> 0x003b, all -> 0x0038 }
            r2.write(r7)     // Catch:{ FileNotFoundException -> 0x0036, IOException -> 0x0034 }
            r2.close()     // Catch:{ IOException -> 0x002b }
            goto L_0x004b
        L_0x002b:
            r7 = move-exception
            u7.c r8 = u7.c.f17176a
            r7.a r2 = r7.a.ERR_00000021
            r8.e(r3, r2, r0, r7)
            return r1
        L_0x0034:
            r7 = move-exception
            goto L_0x003d
        L_0x0036:
            r7 = move-exception
            goto L_0x006c
        L_0x0038:
            r7 = move-exception
            r2 = r1
            goto L_0x007c
        L_0x003b:
            r7 = move-exception
            r2 = r1
        L_0x003d:
            u7.c r4 = u7.c.f17176a     // Catch:{ all -> 0x007b }
            r7.a r5 = r7.a.ERR_00000020     // Catch:{ all -> 0x007b }
            java.lang.String r6 = "saveDocumentToDisk: IOException"
            r4.e(r3, r5, r6, r7)     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x004b
            r2.close()     // Catch:{ IOException -> 0x002b }
        L_0x004b:
            u7.c r7 = u7.c.f17176a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "saveDocumentToDisk: file absolute path: "
            r0.append(r1)
            java.lang.String r1 = r8.getAbsolutePath()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.a(r3, r0)
            java.lang.String r7 = r8.getAbsolutePath()
            return r7
        L_0x006a:
            r7 = move-exception
            r2 = r1
        L_0x006c:
            u7.c r8 = u7.c.f17176a     // Catch:{ all -> 0x007b }
            r7.a r4 = r7.a.ERR_0000001F     // Catch:{ all -> 0x007b }
            java.lang.String r5 = "saveDocumentToDisk: File not found"
            r8.e(r3, r4, r5, r7)     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x007a
            r2.close()     // Catch:{ IOException -> 0x002b }
        L_0x007a:
            return r1
        L_0x007b:
            r7 = move-exception
        L_0x007c:
            if (r2 == 0) goto L_0x0081
            r2.close()     // Catch:{ IOException -> 0x002b }
        L_0x0081:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.l.e(byte[], java.io.File):java.lang.String");
    }

    public static String f(Uri uri, Context context, String str, byte[] bArr) {
        String b10 = b(uri, context);
        String uuid = UUID.randomUUID().toString();
        String a10 = a(uri, context, b10);
        if (a10 != null) {
            uuid = uuid + "." + a10;
        }
        c.f17176a.a("DocumentUtils", "new file name: " + uuid);
        return d(context, uuid, str, bArr);
    }
}
