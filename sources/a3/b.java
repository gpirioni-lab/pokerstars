package a3;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.room.m0;
import c3.m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a(\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u001a\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\n\u001a\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r\u001a\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/room/m0;", "db", "Lc3/m;", "sqLiteQuery", "", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "c", "Lc3/j;", "", "b", "Ljava/io/File;", "databaseFile", "", "d", "a", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final CancellationSignal a() {
        return c3.b.b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0054, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        al.c.a(r1, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(@org.jetbrains.annotations.NotNull c3.j r6) {
        /*
            java.util.List r0 = kotlin.collections.q.c()
            java.lang.String r1 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            android.database.Cursor r1 = r6.B0(r1)
        L_0x000a:
            boolean r2 = r1.moveToNext()     // Catch:{ all -> 0x0052 }
            r3 = 0
            if (r2 == 0) goto L_0x0019
            java.lang.String r2 = r1.getString(r3)     // Catch:{ all -> 0x0052 }
            r0.add(r2)     // Catch:{ all -> 0x0052 }
            goto L_0x000a
        L_0x0019:
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0052 }
            r2 = 0
            al.c.a(r1, r2)
            java.util.List r0 = kotlin.collections.q.a(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x0027:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0051
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r4 = 2
            java.lang.String r5 = "room_fts_content_sync_"
            boolean r4 = kotlin.text.r.R(r1, r5, r3, r4, r2)
            if (r4 == 0) goto L_0x0027
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r6.q(r1)
            goto L_0x0027
        L_0x0051:
            return
        L_0x0052:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            al.c.a(r1, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.b.b(c3.j):void");
    }

    @NotNull
    public static final Cursor c(@NotNull m0 m0Var, @NotNull m mVar, boolean z10, CancellationSignal cancellationSignal) {
        int i10;
        Cursor query = m0Var.query(mVar, cancellationSignal);
        if (!z10 || !(query instanceof AbstractWindowedCursor)) {
            return query;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
        int count = abstractWindowedCursor.getCount();
        if (abstractWindowedCursor.hasWindow()) {
            i10 = abstractWindowedCursor.getWindow().getNumRows();
        } else {
            i10 = count;
        }
        if (Build.VERSION.SDK_INT < 23 || i10 < count) {
            return a.a(query);
        }
        return query;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        al.c.a(r8, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003c, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int d(@org.jetbrains.annotations.NotNull java.io.File r8) throws java.io.IOException {
        /*
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r8)
            java.nio.channels.FileChannel r8 = r0.getChannel()
            r0 = 4
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ all -> 0x0036 }
            r2 = 60
            r4 = 4
            r6 = 1
            r1 = r8
            r1.tryLock(r2, r4, r6)     // Catch:{ all -> 0x0036 }
            r1 = 60
            r8.position(r1)     // Catch:{ all -> 0x0036 }
            int r1 = r8.read(r7)     // Catch:{ all -> 0x0036 }
            if (r1 != r0) goto L_0x002e
            r7.rewind()     // Catch:{ all -> 0x0036 }
            int r0 = r7.getInt()     // Catch:{ all -> 0x0036 }
            r1 = 0
            al.c.a(r8, r1)
            return r0
        L_0x002e:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0036 }
            java.lang.String r1 = "Bad database header, unable to read 4 bytes at offset 60"
            r0.<init>(r1)     // Catch:{ all -> 0x0036 }
            throw r0     // Catch:{ all -> 0x0036 }
        L_0x0036:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0038 }
        L_0x0038:
            r1 = move-exception
            al.c.a(r8, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.b.d(java.io.File):int");
    }
}
