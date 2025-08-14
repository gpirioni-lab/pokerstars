package a3;

import a3.e;
import al.c;
import android.database.Cursor;
import c3.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u001a$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a \u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a\"\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¨\u0006\u0017"}, d2 = {"Lc3/j;", "database", "", "tableName", "La3/e;", "f", "", "La3/e$c;", "c", "Landroid/database/Cursor;", "cursor", "", "La3/e$d;", "b", "", "La3/e$a;", "a", "La3/e$e;", "e", "name", "", "unique", "d", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    private static final Map<String, e.a> a(j jVar, String str) {
        Throwable th2;
        boolean z10;
        Cursor B0 = jVar.B0("PRAGMA table_info(`" + str + "`)");
        try {
            if (B0.getColumnCount() <= 0) {
                Map<String, e.a> i10 = n0.i();
                c.a(B0, (Throwable) null);
                return i10;
            }
            int columnIndex = B0.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            int columnIndex2 = B0.getColumnIndex(SessionDescription.ATTR_TYPE);
            int columnIndex3 = B0.getColumnIndex("notnull");
            int columnIndex4 = B0.getColumnIndex("pk");
            int columnIndex5 = B0.getColumnIndex("dflt_value");
            Map c10 = m0.c();
            while (B0.moveToNext()) {
                String string = B0.getString(columnIndex);
                String string2 = B0.getString(columnIndex2);
                if (B0.getInt(columnIndex3) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                e.a aVar = r9;
                e.a aVar2 = new e.a(string, string2, z10, B0.getInt(columnIndex4), B0.getString(columnIndex5), 2);
                c10.put(string, aVar);
            }
            Map<String, e.a> b10 = m0.b(c10);
            c.a(B0, (Throwable) null);
            return b10;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            c.a(B0, th2);
            throw th4;
        }
    }

    private static final List<e.d> b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(TtmlNode.ATTR_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(Constants.MessagePayloadKeys.FROM);
        int columnIndex4 = cursor.getColumnIndex("to");
        List c10 = q.c();
        while (cursor.moveToNext()) {
            c10.add(new e.d(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        return z.K0(q.a(c10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00c4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c5, code lost:
        al.c.a(r14, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c8, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.util.Set<a3.e.c> c(c3.j r14, java.lang.String r15) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA foreign_key_list(`"
            r0.append(r1)
            r0.append(r15)
            java.lang.String r15 = "`)"
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            android.database.Cursor r14 = r14.B0(r15)
            r15 = 0
            java.lang.String r0 = "id"
            int r0 = r14.getColumnIndex(r0)     // Catch:{ all -> 0x00c2 }
            java.lang.String r1 = "seq"
            int r1 = r14.getColumnIndex(r1)     // Catch:{ all -> 0x00c2 }
            java.lang.String r2 = "table"
            int r2 = r14.getColumnIndex(r2)     // Catch:{ all -> 0x00c2 }
            java.lang.String r3 = "on_delete"
            int r3 = r14.getColumnIndex(r3)     // Catch:{ all -> 0x00c2 }
            java.lang.String r4 = "on_update"
            int r4 = r14.getColumnIndex(r4)     // Catch:{ all -> 0x00c2 }
            java.util.List r5 = b(r14)     // Catch:{ all -> 0x00c2 }
            r6 = -1
            r14.moveToPosition(r6)     // Catch:{ all -> 0x00c2 }
            java.util.Set r6 = kotlin.collections.s0.b()     // Catch:{ all -> 0x00c2 }
        L_0x0045:
            boolean r7 = r14.moveToNext()     // Catch:{ all -> 0x00c2 }
            if (r7 == 0) goto L_0x00ba
            int r7 = r14.getInt(r1)     // Catch:{ all -> 0x00c2 }
            if (r7 == 0) goto L_0x0052
            goto L_0x0045
        L_0x0052:
            int r7 = r14.getInt(r0)     // Catch:{ all -> 0x00c2 }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ all -> 0x00c2 }
            r12.<init>()     // Catch:{ all -> 0x00c2 }
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ all -> 0x00c2 }
            r13.<init>()     // Catch:{ all -> 0x00c2 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x00c2 }
            r8.<init>()     // Catch:{ all -> 0x00c2 }
            java.util.Iterator r9 = r5.iterator()     // Catch:{ all -> 0x00c2 }
        L_0x0069:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x00c2 }
            if (r10 == 0) goto L_0x0085
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x00c2 }
            r11 = r10
            a3.e$d r11 = (a3.e.d) r11     // Catch:{ all -> 0x00c2 }
            int r11 = r11.d()     // Catch:{ all -> 0x00c2 }
            if (r11 != r7) goto L_0x007e
            r11 = 1
            goto L_0x007f
        L_0x007e:
            r11 = 0
        L_0x007f:
            if (r11 == 0) goto L_0x0069
            r8.add(r10)     // Catch:{ all -> 0x00c2 }
            goto L_0x0069
        L_0x0085:
            java.util.Iterator r7 = r8.iterator()     // Catch:{ all -> 0x00c2 }
        L_0x0089:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x00c2 }
            if (r8 == 0) goto L_0x00a4
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x00c2 }
            a3.e$d r8 = (a3.e.d) r8     // Catch:{ all -> 0x00c2 }
            java.lang.String r9 = r8.c()     // Catch:{ all -> 0x00c2 }
            r12.add(r9)     // Catch:{ all -> 0x00c2 }
            java.lang.String r8 = r8.g()     // Catch:{ all -> 0x00c2 }
            r13.add(r8)     // Catch:{ all -> 0x00c2 }
            goto L_0x0089
        L_0x00a4:
            a3.e$c r7 = new a3.e$c     // Catch:{ all -> 0x00c2 }
            java.lang.String r9 = r14.getString(r2)     // Catch:{ all -> 0x00c2 }
            java.lang.String r10 = r14.getString(r3)     // Catch:{ all -> 0x00c2 }
            java.lang.String r11 = r14.getString(r4)     // Catch:{ all -> 0x00c2 }
            r8 = r7
            r8.<init>(r9, r10, r11, r12, r13)     // Catch:{ all -> 0x00c2 }
            r6.add(r7)     // Catch:{ all -> 0x00c2 }
            goto L_0x0045
        L_0x00ba:
            java.util.Set r0 = kotlin.collections.s0.a(r6)     // Catch:{ all -> 0x00c2 }
            al.c.a(r14, r15)
            return r0
        L_0x00c2:
            r15 = move-exception
            throw r15     // Catch:{ all -> 0x00c4 }
        L_0x00c4:
            r0 = move-exception
            al.c.a(r14, r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.f.c(c3.j, java.lang.String):java.util.Set");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0095, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0096, code lost:
        al.c.a(r11, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0099, code lost:
        throw r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final a3.e.C0006e d(c3.j r11, java.lang.String r12, boolean r13) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA index_xinfo(`"
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = "`)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.database.Cursor r11 = r11.B0(r0)
            java.lang.String r0 = "seqno"
            int r0 = r11.getColumnIndex(r0)     // Catch:{ all -> 0x0093 }
            java.lang.String r1 = "cid"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ all -> 0x0093 }
            java.lang.String r2 = "name"
            int r2 = r11.getColumnIndex(r2)     // Catch:{ all -> 0x0093 }
            java.lang.String r3 = "desc"
            int r3 = r11.getColumnIndex(r3)     // Catch:{ all -> 0x0093 }
            r4 = 0
            r5 = -1
            if (r0 == r5) goto L_0x008f
            if (r1 == r5) goto L_0x008f
            if (r2 == r5) goto L_0x008f
            if (r3 != r5) goto L_0x003d
            goto L_0x008f
        L_0x003d:
            java.util.TreeMap r5 = new java.util.TreeMap     // Catch:{ all -> 0x0093 }
            r5.<init>()     // Catch:{ all -> 0x0093 }
            java.util.TreeMap r6 = new java.util.TreeMap     // Catch:{ all -> 0x0093 }
            r6.<init>()     // Catch:{ all -> 0x0093 }
        L_0x0047:
            boolean r7 = r11.moveToNext()     // Catch:{ all -> 0x0093 }
            if (r7 == 0) goto L_0x0076
            int r7 = r11.getInt(r1)     // Catch:{ all -> 0x0093 }
            if (r7 >= 0) goto L_0x0054
            goto L_0x0047
        L_0x0054:
            int r7 = r11.getInt(r0)     // Catch:{ all -> 0x0093 }
            java.lang.String r8 = r11.getString(r2)     // Catch:{ all -> 0x0093 }
            int r9 = r11.getInt(r3)     // Catch:{ all -> 0x0093 }
            if (r9 <= 0) goto L_0x0065
            java.lang.String r9 = "DESC"
            goto L_0x0067
        L_0x0065:
            java.lang.String r9 = "ASC"
        L_0x0067:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0093 }
            r5.put(r10, r8)     // Catch:{ all -> 0x0093 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0093 }
            r6.put(r7, r9)     // Catch:{ all -> 0x0093 }
            goto L_0x0047
        L_0x0076:
            java.util.Collection r0 = r5.values()     // Catch:{ all -> 0x0093 }
            java.util.List r0 = kotlin.collections.z.T0(r0)     // Catch:{ all -> 0x0093 }
            java.util.Collection r1 = r6.values()     // Catch:{ all -> 0x0093 }
            java.util.List r1 = kotlin.collections.z.T0(r1)     // Catch:{ all -> 0x0093 }
            a3.e$e r2 = new a3.e$e     // Catch:{ all -> 0x0093 }
            r2.<init>(r12, r13, r0, r1)     // Catch:{ all -> 0x0093 }
            al.c.a(r11, r4)
            return r2
        L_0x008f:
            al.c.a(r11, r4)
            return r4
        L_0x0093:
            r12 = move-exception
            throw r12     // Catch:{ all -> 0x0095 }
        L_0x0095:
            r13 = move-exception
            al.c.a(r11, r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.f.d(c3.j, java.lang.String, boolean):a3.e$e");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0075, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0076, code lost:
        al.c.a(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0079, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.util.Set<a3.e.C0006e> e(c3.j r8, java.lang.String r9) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA index_list(`"
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = "`)"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            android.database.Cursor r9 = r8.B0(r9)
            java.lang.String r0 = "name"
            int r0 = r9.getColumnIndex(r0)     // Catch:{ all -> 0x0073 }
            java.lang.String r1 = "origin"
            int r1 = r9.getColumnIndex(r1)     // Catch:{ all -> 0x0073 }
            java.lang.String r2 = "unique"
            int r2 = r9.getColumnIndex(r2)     // Catch:{ all -> 0x0073 }
            r3 = -1
            r4 = 0
            if (r0 == r3) goto L_0x006f
            if (r1 == r3) goto L_0x006f
            if (r2 != r3) goto L_0x0035
            goto L_0x006f
        L_0x0035:
            java.util.Set r3 = kotlin.collections.s0.b()     // Catch:{ all -> 0x0073 }
        L_0x0039:
            boolean r5 = r9.moveToNext()     // Catch:{ all -> 0x0073 }
            if (r5 == 0) goto L_0x0067
            java.lang.String r5 = r9.getString(r1)     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = "c"
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r6, r5)     // Catch:{ all -> 0x0073 }
            if (r5 != 0) goto L_0x004c
            goto L_0x0039
        L_0x004c:
            java.lang.String r5 = r9.getString(r0)     // Catch:{ all -> 0x0073 }
            int r6 = r9.getInt(r2)     // Catch:{ all -> 0x0073 }
            r7 = 1
            if (r6 != r7) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r7 = 0
        L_0x0059:
            a3.e$e r5 = d(r8, r5, r7)     // Catch:{ all -> 0x0073 }
            if (r5 != 0) goto L_0x0063
            al.c.a(r9, r4)
            return r4
        L_0x0063:
            r3.add(r5)     // Catch:{ all -> 0x0073 }
            goto L_0x0039
        L_0x0067:
            java.util.Set r8 = kotlin.collections.s0.a(r3)     // Catch:{ all -> 0x0073 }
            al.c.a(r9, r4)
            return r8
        L_0x006f:
            al.c.a(r9, r4)
            return r4
        L_0x0073:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0075 }
        L_0x0075:
            r0 = move-exception
            al.c.a(r9, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.f.e(c3.j, java.lang.String):java.util.Set");
    }

    @NotNull
    public static final e f(@NotNull j jVar, @NotNull String str) {
        return new e(str, a(jVar, str), c(jVar, str), e(jVar, str));
    }
}
