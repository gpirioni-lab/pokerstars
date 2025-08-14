package a3;

import android.database.Cursor;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.util.PlatformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a%\u0010\u0001\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0001\u0010\f¨\u0006\r"}, d2 = {"Landroid/database/Cursor;", "c", "a", "", "name", "", "d", "e", "cursor", "b", "", "columnNames", "([Ljava/lang/String;Ljava/lang/String;)I", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006d, code lost:
        al.c.a(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0070, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.database.Cursor a(@org.jetbrains.annotations.NotNull android.database.Cursor r7) {
        /*
            android.database.MatrixCursor r0 = new android.database.MatrixCursor     // Catch:{ all -> 0x006a }
            java.lang.String[] r1 = r7.getColumnNames()     // Catch:{ all -> 0x006a }
            int r2 = r7.getCount()     // Catch:{ all -> 0x006a }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x006a }
        L_0x000d:
            boolean r1 = r7.moveToNext()     // Catch:{ all -> 0x006a }
            r2 = 0
            if (r1 == 0) goto L_0x0066
            int r1 = r7.getColumnCount()     // Catch:{ all -> 0x006a }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x006a }
            r3 = 0
            int r4 = r7.getColumnCount()     // Catch:{ all -> 0x006a }
        L_0x001f:
            if (r3 >= r4) goto L_0x0062
            int r5 = r7.getType(r3)     // Catch:{ all -> 0x006a }
            if (r5 == 0) goto L_0x005d
            r6 = 1
            if (r5 == r6) goto L_0x0052
            r6 = 2
            if (r5 == r6) goto L_0x0047
            r6 = 3
            if (r5 == r6) goto L_0x0040
            r6 = 4
            if (r5 != r6) goto L_0x003a
            byte[] r5 = r7.getBlob(r3)     // Catch:{ all -> 0x006a }
            r1[r3] = r5     // Catch:{ all -> 0x006a }
            goto L_0x005f
        L_0x003a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x006a }
            r0.<init>()     // Catch:{ all -> 0x006a }
            throw r0     // Catch:{ all -> 0x006a }
        L_0x0040:
            java.lang.String r5 = r7.getString(r3)     // Catch:{ all -> 0x006a }
            r1[r3] = r5     // Catch:{ all -> 0x006a }
            goto L_0x005f
        L_0x0047:
            double r5 = r7.getDouble(r3)     // Catch:{ all -> 0x006a }
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x006a }
            r1[r3] = r5     // Catch:{ all -> 0x006a }
            goto L_0x005f
        L_0x0052:
            long r5 = r7.getLong(r3)     // Catch:{ all -> 0x006a }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x006a }
            r1[r3] = r5     // Catch:{ all -> 0x006a }
            goto L_0x005f
        L_0x005d:
            r1[r3] = r2     // Catch:{ all -> 0x006a }
        L_0x005f:
            int r3 = r3 + 1
            goto L_0x001f
        L_0x0062:
            r0.addRow(r1)     // Catch:{ all -> 0x006a }
            goto L_0x000d
        L_0x0066:
            al.c.a(r7, r2)
            return r0
        L_0x006a:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x006c }
        L_0x006c:
            r1 = move-exception
            al.c.a(r7, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.a.a(android.database.Cursor):android.database.Cursor");
    }

    private static final int b(Cursor cursor, String str) {
        boolean z10;
        if (Build.VERSION.SDK_INT > 25) {
            return -1;
        }
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return -1;
        }
        return c(cursor.getColumnNames(), str);
    }

    @VisibleForTesting
    public static final int c(@NotNull String[] strArr, @NotNull String str) {
        String str2 = '.' + str;
        String str3 = '.' + str + '`';
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str4 = strArr[i10];
            int i12 = i11 + 1;
            if (str4.length() >= str.length() + 2) {
                if (r.A(str4, str2, false, 2, (Object) null)) {
                    return i11;
                }
                if (str4.charAt(0) == '`' && r.A(str4, str3, false, 2, (Object) null)) {
                    return i11;
                }
            }
            i10++;
            i11 = i12;
        }
        return -1;
    }

    public static final int d(@NotNull Cursor cursor, @NotNull String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex('`' + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return b(cursor, str);
    }

    public static final int e(@NotNull Cursor cursor, @NotNull String str) {
        String str2;
        int d10 = d(cursor, str);
        if (d10 >= 0) {
            return d10;
        }
        try {
            str2 = m.Z(cursor.getColumnNames(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            str2 = PlatformUtils.UNKNOWN;
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }
}
