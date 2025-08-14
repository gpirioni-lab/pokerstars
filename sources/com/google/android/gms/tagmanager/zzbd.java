package com.google.android.gms.tagmanager;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.gtm.zzgb;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

final class zzbd implements zzaw {
    /* access modifiers changed from: private */
    public static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", new Object[]{"datalayer", "ID", "key", "value", "expires"});
    private final Executor zzb;
    /* access modifiers changed from: private */
    public final Context zzc;
    private final zzbb zzd;
    private final Clock zze;

    public zzbd(Context context) {
        Clock instance = DefaultClock.getInstance();
        ExecutorService zza2 = zzgb.zza().zza(2);
        this.zzc = context;
        this.zze = instance;
        this.zzb = zza2;
        this.zzd = new zzbb(this, context, "google_tagmanager.db");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: java.io.ObjectInputStream} */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0089 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x009a */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0083 A[SYNTHETIC, Splitter:B:29:0x0083] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008e A[SYNTHETIC, Splitter:B:37:0x008e] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0096 A[Catch:{ IOException -> 0x009a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* bridge */ /* synthetic */ java.util.List zzf(com.google.android.gms.tagmanager.zzbd r10) {
        /*
            com.google.android.gms.common.util.Clock r0 = r10.zze     // Catch:{ all -> 0x00aa }
            long r0 = r0.currentTimeMillis()     // Catch:{ all -> 0x00aa }
            r10.zzk(r0)     // Catch:{ all -> 0x00aa }
            java.lang.String r0 = "Error opening database for loadSerialized."
            android.database.sqlite.SQLiteDatabase r1 = r10.zzi(r0)     // Catch:{ all -> 0x00aa }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x00aa }
            r0.<init>()     // Catch:{ all -> 0x00aa }
            if (r1 != 0) goto L_0x0017
            goto L_0x0048
        L_0x0017:
            java.lang.String r2 = "key"
            java.lang.String r3 = "value"
            java.lang.String[] r3 = new java.lang.String[]{r2, r3}     // Catch:{ all -> 0x00aa }
            java.lang.String r2 = "datalayer"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r8 = "ID"
            r9 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x00aa }
        L_0x002c:
            boolean r2 = r1.moveToNext()     // Catch:{ all -> 0x00a5 }
            if (r2 == 0) goto L_0x0045
            com.google.android.gms.tagmanager.zzbc r2 = new com.google.android.gms.tagmanager.zzbc     // Catch:{ all -> 0x00a5 }
            r3 = 0
            java.lang.String r3 = r1.getString(r3)     // Catch:{ all -> 0x00a5 }
            r4 = 1
            byte[] r4 = r1.getBlob(r4)     // Catch:{ all -> 0x00a5 }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x00a5 }
            r0.add(r2)     // Catch:{ all -> 0x00a5 }
            goto L_0x002c
        L_0x0045:
            r1.close()     // Catch:{ all -> 0x00aa }
        L_0x0048:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x00aa }
            r1.<init>()     // Catch:{ all -> 0x00aa }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00aa }
        L_0x0051:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x00aa }
            if (r2 == 0) goto L_0x00a1
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x00aa }
            com.google.android.gms.tagmanager.zzbc r2 = (com.google.android.gms.tagmanager.zzbc) r2     // Catch:{ all -> 0x00aa }
            com.google.android.gms.tagmanager.zzat r3 = new com.google.android.gms.tagmanager.zzat     // Catch:{ all -> 0x00aa }
            java.lang.String r4 = r2.zza     // Catch:{ all -> 0x00aa }
            byte[] r2 = r2.zzb     // Catch:{ all -> 0x00aa }
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x00aa }
            r5.<init>(r2)     // Catch:{ all -> 0x00aa }
            r2 = 0
            java.io.ObjectInputStream r6 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0092, ClassNotFoundException -> 0x008a, all -> 0x0080 }
            r6.<init>(r5)     // Catch:{ IOException -> 0x0092, ClassNotFoundException -> 0x008a, all -> 0x0080 }
            java.lang.Object r2 = r6.readObject()     // Catch:{ IOException -> 0x007e, ClassNotFoundException -> 0x007c, all -> 0x0079 }
            r6.close()     // Catch:{ IOException -> 0x009a }
        L_0x0075:
            r5.close()     // Catch:{ IOException -> 0x009a }
            goto L_0x009a
        L_0x0079:
            r0 = move-exception
            r2 = r6
            goto L_0x0081
        L_0x007c:
            goto L_0x008c
        L_0x007e:
            goto L_0x0094
        L_0x0080:
            r0 = move-exception
        L_0x0081:
            if (r2 == 0) goto L_0x0086
            r2.close()     // Catch:{ IOException -> 0x0089 }
        L_0x0086:
            r5.close()     // Catch:{ IOException -> 0x0089 }
        L_0x0089:
            throw r0     // Catch:{ all -> 0x00aa }
        L_0x008a:
            r6 = r2
        L_0x008c:
            if (r6 == 0) goto L_0x0075
            r6.close()     // Catch:{ IOException -> 0x009a }
            goto L_0x0075
        L_0x0092:
            r6 = r2
        L_0x0094:
            if (r6 == 0) goto L_0x0075
            r6.close()     // Catch:{ IOException -> 0x009a }
            goto L_0x0075
        L_0x009a:
            r3.<init>(r4, r2)     // Catch:{ all -> 0x00aa }
            r1.add(r3)     // Catch:{ all -> 0x00aa }
            goto L_0x0051
        L_0x00a1:
            r10.zzj()
            return r1
        L_0x00a5:
            r0 = move-exception
            r1.close()     // Catch:{ all -> 0x00aa }
            throw r0     // Catch:{ all -> 0x00aa }
        L_0x00aa:
            r0 = move-exception
            r10.zzj()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbd.zzf(com.google.android.gms.tagmanager.zzbd):java.util.List");
    }

    static /* synthetic */ void zzg(zzbd zzbd, String str) {
        SQLiteDatabase zzi = zzbd.zzi("Error opening database for clearKeysWithPrefix.");
        if (zzi != null) {
            try {
                int delete = zzi.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, str + ".%"});
                zzdg.zzb.zzd("Cleared " + delete + " items");
            } catch (SQLiteException e10) {
                String obj = e10.toString();
                Log.w("GoogleTagManager", "Error deleting entries with key prefix: " + str + " (" + obj + ").");
            } finally {
                zzbd.zzj();
            }
        }
    }

    private final SQLiteDatabase zzi(String str) {
        try {
            return this.zzd.getWritableDatabase();
        } catch (SQLiteException unused) {
            Log.w("GoogleTagManager", str);
            return null;
        }
    }

    private final void zzj() {
        try {
            this.zzd.close();
        } catch (SQLiteException unused) {
        }
    }

    private final void zzk(long j10) {
        SQLiteDatabase zzi = zzi("Error opening database for deleteOlderThan.");
        if (zzi != null) {
            try {
                int delete = zzi.delete("datalayer", "expires <= ?", new String[]{Long.toString(j10)});
                zzdg.zzb.zzd("Deleted " + delete + " expired items");
            } catch (SQLiteException unused) {
                Log.w("GoogleTagManager", "Error deleting old entries.");
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00b8, code lost:
        if (r5 != null) goto L_0x008f;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:64:0x0111 */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0040 A[SYNTHETIC, Splitter:B:26:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0049 A[Catch:{ all -> 0x0176 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0127 A[Catch:{ all -> 0x0176 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0135 A[Catch:{ all -> 0x0176 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0136 A[Catch:{ all -> 0x0176 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0172 A[SYNTHETIC, Splitter:B:83:0x0172] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzl(java.util.List r19, long r20) {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            com.google.android.gms.common.util.Clock r0 = r1.zze     // Catch:{ all -> 0x0176 }
            long r2 = r0.currentTimeMillis()     // Catch:{ all -> 0x0176 }
            r1.zzk(r2)     // Catch:{ all -> 0x0176 }
            int r0 = r19.size()     // Catch:{ all -> 0x0176 }
            java.lang.String r4 = "Error opening database for getNumStoredEntries."
            android.database.sqlite.SQLiteDatabase r4 = r1.zzi(r4)     // Catch:{ all -> 0x0176 }
            r5 = 0
            r6 = 0
            if (r4 != 0) goto L_0x001c
        L_0x001a:
            r8 = 0
            goto L_0x0044
        L_0x001c:
            java.lang.String r7 = "SELECT COUNT(*) from datalayer"
            android.database.Cursor r4 = r4.rawQuery(r7, r5)     // Catch:{ SQLiteException -> 0x0036, all -> 0x0033 }
            boolean r7 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x0037 }
            if (r7 == 0) goto L_0x002e
            long r7 = r4.getLong(r6)     // Catch:{ SQLiteException -> 0x0037 }
            int r8 = (int) r7
            goto L_0x002f
        L_0x002e:
            r8 = 0
        L_0x002f:
            r4.close()     // Catch:{ all -> 0x0176 }
            goto L_0x0044
        L_0x0033:
            r0 = move-exception
            goto L_0x0170
        L_0x0036:
            r4 = r5
        L_0x0037:
            java.lang.String r7 = "Error getting numStoredEntries"
            java.lang.String r8 = "GoogleTagManager"
            android.util.Log.w(r8, r7)     // Catch:{ all -> 0x016e }
            if (r4 == 0) goto L_0x001a
            r4.close()     // Catch:{ all -> 0x0176 }
            goto L_0x001a
        L_0x0044:
            int r8 = r8 + -2000
            int r8 = r8 + r0
            if (r8 <= 0) goto L_0x012b
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x0176 }
            r4.<init>()     // Catch:{ all -> 0x0176 }
            java.lang.String r0 = "Error opening database for peekEntryIds."
            android.database.sqlite.SQLiteDatabase r9 = r1.zzi(r0)     // Catch:{ all -> 0x0176 }
            r7 = 1
            if (r9 != 0) goto L_0x0058
            goto L_0x00bb
        L_0x0058:
            java.lang.String r10 = "datalayer"
            java.lang.String r0 = "ID"
            java.lang.String[] r11 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            java.lang.String r0 = "%s ASC"
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            java.lang.String r16 = "ID"
            r5[r6] = r16     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            java.lang.String r16 = java.lang.String.format(r0, r5)     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            java.lang.String r17 = java.lang.Integer.toString(r8)     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            android.database.Cursor r5 = r9.query(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch:{ SQLiteException -> 0x009c, all -> 0x0098 }
            boolean r0 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0096 }
            if (r0 == 0) goto L_0x008f
        L_0x007e:
            long r8 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0096 }
            java.lang.String r0 = java.lang.String.valueOf(r8)     // Catch:{ SQLiteException -> 0x0096 }
            r4.add(r0)     // Catch:{ SQLiteException -> 0x0096 }
            boolean r0 = r5.moveToNext()     // Catch:{ SQLiteException -> 0x0096 }
            if (r0 != 0) goto L_0x007e
        L_0x008f:
            r5.close()     // Catch:{ all -> 0x0176 }
            goto L_0x00bb
        L_0x0093:
            r0 = move-exception
            goto L_0x0125
        L_0x0096:
            r0 = move-exception
            goto L_0x009e
        L_0x0098:
            r0 = move-exception
            r5 = 0
            goto L_0x0125
        L_0x009c:
            r0 = move-exception
            r5 = 0
        L_0x009e:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0093 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0093 }
            r8.<init>()     // Catch:{ all -> 0x0093 }
            java.lang.String r9 = "Error in peekEntries fetching entryIds: "
            r8.append(r9)     // Catch:{ all -> 0x0093 }
            r8.append(r0)     // Catch:{ all -> 0x0093 }
            java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x0093 }
            java.lang.String r8 = "GoogleTagManager"
            android.util.Log.w(r8, r0)     // Catch:{ all -> 0x0093 }
            if (r5 == 0) goto L_0x00bb
            goto L_0x008f
        L_0x00bb:
            int r0 = r4.size()     // Catch:{ all -> 0x0176 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0176 }
            r5.<init>()     // Catch:{ all -> 0x0176 }
            java.lang.String r8 = "DataLayer store full, deleting "
            r5.append(r8)     // Catch:{ all -> 0x0176 }
            r5.append(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String r0 = " entries to make room."
            r5.append(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0176 }
            com.google.android.gms.tagmanager.zzbf r5 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ all -> 0x0176 }
            r5.zzb(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String[] r0 = new java.lang.String[r6]     // Catch:{ all -> 0x0176 }
            java.lang.Object[] r0 = r4.toArray(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ all -> 0x0176 }
            if (r0 == 0) goto L_0x012b
            int r4 = r0.length     // Catch:{ all -> 0x0176 }
            if (r4 != 0) goto L_0x00e8
            goto L_0x012b
        L_0x00e8:
            java.lang.String r5 = "Error opening database for deleteEntries."
            android.database.sqlite.SQLiteDatabase r5 = r1.zzi(r5)     // Catch:{ all -> 0x0176 }
            if (r5 == 0) goto L_0x012b
            java.lang.String r8 = "%s in (%s)"
            r9 = 2
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch:{ all -> 0x0176 }
            java.lang.String r10 = "ID"
            r9[r6] = r10     // Catch:{ all -> 0x0176 }
            java.lang.String r6 = ","
            java.lang.String r10 = "?"
            java.util.List r4 = java.util.Collections.nCopies(r4, r10)     // Catch:{ all -> 0x0176 }
            java.lang.String r4 = android.text.TextUtils.join(r6, r4)     // Catch:{ all -> 0x0176 }
            r9[r7] = r4     // Catch:{ all -> 0x0176 }
            java.lang.String r4 = java.lang.String.format(r8, r9)     // Catch:{ all -> 0x0176 }
            java.lang.String r6 = "datalayer"
            r5.delete(r6, r4, r0)     // Catch:{ SQLiteException -> 0x0111 }
            goto L_0x012b
        L_0x0111:
            java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String r4 = "Error deleting entries "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String r0 = r4.concat(r0)     // Catch:{ all -> 0x0176 }
            java.lang.String r4 = "GoogleTagManager"
            android.util.Log.w(r4, r0)     // Catch:{ all -> 0x0176 }
            goto L_0x012b
        L_0x0125:
            if (r5 == 0) goto L_0x012a
            r5.close()     // Catch:{ all -> 0x0176 }
        L_0x012a:
            throw r0     // Catch:{ all -> 0x0176 }
        L_0x012b:
            long r2 = r2 + r20
            java.lang.String r0 = "Error opening database for writeEntryToDatabase."
            android.database.sqlite.SQLiteDatabase r0 = r1.zzi(r0)     // Catch:{ all -> 0x0176 }
            if (r0 != 0) goto L_0x0136
            goto L_0x0169
        L_0x0136:
            java.util.Iterator r4 = r19.iterator()     // Catch:{ all -> 0x0176 }
        L_0x013a:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x0176 }
            if (r5 == 0) goto L_0x0169
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x0176 }
            com.google.android.gms.tagmanager.zzbc r5 = (com.google.android.gms.tagmanager.zzbc) r5     // Catch:{ all -> 0x0176 }
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch:{ all -> 0x0176 }
            r6.<init>()     // Catch:{ all -> 0x0176 }
            java.lang.String r7 = "expires"
            java.lang.Long r8 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0176 }
            r6.put(r7, r8)     // Catch:{ all -> 0x0176 }
            java.lang.String r7 = "key"
            java.lang.String r8 = r5.zza     // Catch:{ all -> 0x0176 }
            r6.put(r7, r8)     // Catch:{ all -> 0x0176 }
            java.lang.String r7 = "value"
            byte[] r5 = r5.zzb     // Catch:{ all -> 0x0176 }
            r6.put(r7, r5)     // Catch:{ all -> 0x0176 }
            java.lang.String r5 = "datalayer"
            r7 = 0
            r0.insert(r5, r7, r6)     // Catch:{ all -> 0x0176 }
            goto L_0x013a
        L_0x0169:
            r18.zzj()     // Catch:{ all -> 0x017b }
            monitor-exit(r18)
            return
        L_0x016e:
            r0 = move-exception
            r5 = r4
        L_0x0170:
            if (r5 == 0) goto L_0x0175
            r5.close()     // Catch:{ all -> 0x0176 }
        L_0x0175:
            throw r0     // Catch:{ all -> 0x0176 }
        L_0x0176:
            r0 = move-exception
            r18.zzj()     // Catch:{ all -> 0x017b }
            throw r0     // Catch:{ all -> 0x017b }
        L_0x017b:
            r0 = move-exception
            monitor-exit(r18)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbd.zzl(java.util.List, long):void");
    }

    public final void zza(String str) {
        this.zzb.execute(new zzba(this, str));
    }

    public final void zzb(zzav zzav) {
        this.zzb.execute(new zzaz(this, zzav));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: java.io.ObjectOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.io.ObjectOutputStream} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r6 != null) goto L_0x002d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c A[SYNTHETIC, Splitter:B:16:0x003c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc(java.util.List r8, long r9) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x0009:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x004f
            java.lang.Object r1 = r8.next()
            com.google.android.gms.tagmanager.zzat r1 = (com.google.android.gms.tagmanager.zzat) r1
            com.google.android.gms.tagmanager.zzbc r2 = new com.google.android.gms.tagmanager.zzbc
            java.lang.String r3 = r1.zza
            java.lang.Object r1 = r1.zzb
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            r5 = 0
            java.io.ObjectOutputStream r6 = new java.io.ObjectOutputStream     // Catch:{ IOException -> 0x0043, all -> 0x0039 }
            r6.<init>(r4)     // Catch:{ IOException -> 0x0043, all -> 0x0039 }
            r6.writeObject(r1)     // Catch:{ IOException -> 0x0037, all -> 0x0034 }
            byte[] r5 = r4.toByteArray()     // Catch:{ IOException -> 0x0037, all -> 0x0034 }
        L_0x002d:
            r6.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0030:
            r4.close()     // Catch:{ IOException -> 0x0048 }
            goto L_0x0048
        L_0x0034:
            r8 = move-exception
            r5 = r6
            goto L_0x003a
        L_0x0037:
            goto L_0x0045
        L_0x0039:
            r8 = move-exception
        L_0x003a:
            if (r5 == 0) goto L_0x003f
            r5.close()     // Catch:{ IOException -> 0x0042 }
        L_0x003f:
            r4.close()     // Catch:{ IOException -> 0x0042 }
        L_0x0042:
            throw r8
        L_0x0043:
            r6 = r5
        L_0x0045:
            if (r6 == 0) goto L_0x0030
            goto L_0x002d
        L_0x0048:
            r2.<init>(r3, r5)
            r0.add(r2)
            goto L_0x0009
        L_0x004f:
            java.util.concurrent.Executor r8 = r7.zzb
            com.google.android.gms.tagmanager.zzay r1 = new com.google.android.gms.tagmanager.zzay
            r1.<init>(r7, r0, r9)
            r8.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbd.zzc(java.util.List, long):void");
    }
}
