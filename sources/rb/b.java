package rb;

import android.database.Cursor;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001e\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0006H\u0000\u001a\u001e\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\tH\u0000\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000bH\u0000¨\u0006\r"}, d2 = {"Landroid/database/Cursor;", "", "index", "", "defaultValue", "a", "", "c", "e", "", "g", "", "i", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class b {
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0027, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0028, code lost:
        al.c.a(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002b, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(@org.jetbrains.annotations.NotNull android.database.Cursor r2, int r3, boolean r4) {
        /*
            boolean r0 = r2.moveToFirst()     // Catch:{ all -> 0x0025 }
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r2
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x001a
            int r3 = r0.getInt(r3)     // Catch:{ all -> 0x0025 }
            if (r3 <= 0) goto L_0x0014
            r3 = 1
            goto L_0x0015
        L_0x0014:
            r3 = 0
        L_0x0015:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x0025 }
            goto L_0x001b
        L_0x001a:
            r3 = r1
        L_0x001b:
            al.c.a(r2, r1)
            if (r3 == 0) goto L_0x0024
            boolean r4 = r3.booleanValue()
        L_0x0024:
            return r4
        L_0x0025:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r4 = move-exception
            al.c.a(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.b.a(android.database.Cursor, int, boolean):boolean");
    }

    public static /* synthetic */ boolean b(Cursor cursor, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a(cursor, i10, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        al.c.a(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final float c(@org.jetbrains.annotations.NotNull android.database.Cursor r2, int r3, float r4) {
        /*
            boolean r0 = r2.moveToFirst()     // Catch:{ all -> 0x0020 }
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r2
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x0015
            float r3 = r0.getFloat(r3)     // Catch:{ all -> 0x0020 }
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch:{ all -> 0x0020 }
            goto L_0x0016
        L_0x0015:
            r3 = r1
        L_0x0016:
            al.c.a(r2, r1)
            if (r3 == 0) goto L_0x001f
            float r4 = r3.floatValue()
        L_0x001f:
            return r4
        L_0x0020:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r4 = move-exception
            al.c.a(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.b.c(android.database.Cursor, int, float):float");
    }

    public static /* synthetic */ float d(Cursor cursor, int i10, float f10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return c(cursor, i10, f10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        al.c.a(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int e(@org.jetbrains.annotations.NotNull android.database.Cursor r2, int r3, int r4) {
        /*
            boolean r0 = r2.moveToFirst()     // Catch:{ all -> 0x0020 }
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r2
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x0015
            int r3 = r0.getInt(r3)     // Catch:{ all -> 0x0020 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0020 }
            goto L_0x0016
        L_0x0015:
            r3 = r1
        L_0x0016:
            al.c.a(r2, r1)
            if (r3 == 0) goto L_0x001f
            int r4 = r3.intValue()
        L_0x001f:
            return r4
        L_0x0020:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r4 = move-exception
            al.c.a(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.b.e(android.database.Cursor, int, int):int");
    }

    public static /* synthetic */ int f(Cursor cursor, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        return e(cursor, i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        al.c.a(r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long g(@org.jetbrains.annotations.NotNull android.database.Cursor r4, int r5, long r6) {
        /*
            boolean r0 = r4.moveToFirst()     // Catch:{ all -> 0x0020 }
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r4
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x0015
            long r2 = r0.getLong(r5)     // Catch:{ all -> 0x0020 }
            java.lang.Long r5 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0020 }
            goto L_0x0016
        L_0x0015:
            r5 = r1
        L_0x0016:
            al.c.a(r4, r1)
            if (r5 == 0) goto L_0x001f
            long r6 = r5.longValue()
        L_0x001f:
            return r6
        L_0x0020:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r6 = move-exception
            al.c.a(r4, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.b.g(android.database.Cursor, int, long):long");
    }

    public static /* synthetic */ long h(Cursor cursor, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return g(cursor, i10, j10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001c, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001d, code lost:
        al.c.a(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0020, code lost:
        throw r4;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String i(@org.jetbrains.annotations.NotNull android.database.Cursor r2, int r3, @org.jetbrains.annotations.NotNull java.lang.String r4) {
        /*
            boolean r0 = r2.moveToFirst()     // Catch:{ all -> 0x001a }
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r2
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x0011
            java.lang.String r3 = r0.getString(r3)     // Catch:{ all -> 0x001a }
            goto L_0x0012
        L_0x0011:
            r3 = r1
        L_0x0012:
            al.c.a(r2, r1)
            if (r3 != 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r4 = r3
        L_0x0019:
            return r4
        L_0x001a:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x001c }
        L_0x001c:
            r4 = move-exception
            al.c.a(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.b.i(android.database.Cursor, int, java.lang.String):java.lang.String");
    }

    public static /* synthetic */ String j(Cursor cursor, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return i(cursor, i10, str);
    }
}
