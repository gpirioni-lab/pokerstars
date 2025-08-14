package com.google.android.gms.tagmanager;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.VisibleForTesting;

@VisibleForTesting
final class zzdu extends SQLiteOpenHelper {
    final /* synthetic */ zzdv zza;
    private boolean zzb;
    private long zzc = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzdu(zzdv zzdv, Context context, String str) {
        super(context, "gtm_urls.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.zza = zzdv;
    }

    public final SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabase;
        if (!this.zzb || this.zzc + 3600000 <= this.zza.zzg.currentTimeMillis()) {
            this.zzb = true;
            this.zzc = this.zza.zzg.currentTimeMillis();
            try {
                sQLiteDatabase = super.getWritableDatabase();
            } catch (SQLiteException unused) {
                zzdv zzdv = this.zza;
                zzdv.zzd.getDatabasePath(zzdv.zze).delete();
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase = super.getWritableDatabase();
            }
            this.zzb = false;
            return sQLiteDatabase;
        }
        throw new SQLiteException("Database creation failed");
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        zzbu.zza(sQLiteDatabase.getPath());
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:35|34|37|38|(0)|41|42) */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0083, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009d, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00aa, code lost:
        r1.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0085 */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onOpen(android.database.sqlite.SQLiteDatabase r11) {
        /*
            r10 = this;
            java.lang.String r0 = "gtm_hits"
            r1 = 0
            java.lang.String r3 = "SQLITE_MASTER"
            java.lang.String r2 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x0085 }
            java.lang.String r5 = "name=?"
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x0085 }
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x0085 }
            boolean r0 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x0081, all -> 0x007e }
            r2.close()
            if (r0 != 0) goto L_0x0024
            goto L_0x00a0
        L_0x0024:
            java.lang.String r0 = "SELECT * FROM gtm_hits WHERE 0"
            android.database.Cursor r11 = r11.rawQuery(r0, r1)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.String[] r1 = r11.getColumnNames()     // Catch:{ all -> 0x0079 }
            r2 = 0
        L_0x0034:
            int r3 = r1.length     // Catch:{ all -> 0x0079 }
            if (r2 >= r3) goto L_0x003f
            r3 = r1[r2]     // Catch:{ all -> 0x0079 }
            r0.add(r3)     // Catch:{ all -> 0x0079 }
            int r2 = r2 + 1
            goto L_0x0034
        L_0x003f:
            r11.close()
            java.lang.String r11 = "hit_id"
            boolean r11 = r0.remove(r11)
            if (r11 == 0) goto L_0x0071
            java.lang.String r11 = "hit_url"
            boolean r11 = r0.remove(r11)
            if (r11 == 0) goto L_0x0071
            java.lang.String r11 = "hit_time"
            boolean r11 = r0.remove(r11)
            if (r11 == 0) goto L_0x0071
            java.lang.String r11 = "hit_first_send_time"
            boolean r11 = r0.remove(r11)
            if (r11 == 0) goto L_0x0071
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x0069
            return
        L_0x0069:
            android.database.sqlite.SQLiteException r11 = new android.database.sqlite.SQLiteException
            java.lang.String r0 = "Database has extra columns"
            r11.<init>(r0)
            throw r11
        L_0x0071:
            android.database.sqlite.SQLiteException r11 = new android.database.sqlite.SQLiteException
            java.lang.String r0 = "Database column missing"
            r11.<init>(r0)
            throw r11
        L_0x0079:
            r0 = move-exception
            r11.close()
            throw r0
        L_0x007e:
            r11 = move-exception
            r1 = r2
            goto L_0x00a8
        L_0x0081:
            r1 = r2
            goto L_0x0085
        L_0x0083:
            r11 = move-exception
            goto L_0x00a8
        L_0x0085:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0083 }
            r2.<init>()     // Catch:{ all -> 0x0083 }
            java.lang.String r3 = "Error querying for table "
            r2.append(r3)     // Catch:{ all -> 0x0083 }
            r2.append(r0)     // Catch:{ all -> 0x0083 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = "GoogleTagManager"
            android.util.Log.w(r2, r0)     // Catch:{ all -> 0x0083 }
            if (r1 == 0) goto L_0x00a0
            r1.close()
        L_0x00a0:
            java.lang.String r0 = com.google.android.gms.tagmanager.zzdv.zza
            r11.execSQL(r0)
            return
        L_0x00a8:
            if (r1 == 0) goto L_0x00ad
            r1.close()
        L_0x00ad:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzdu.onOpen(android.database.sqlite.SQLiteDatabase):void");
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
