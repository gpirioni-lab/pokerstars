package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.Collections;

@VisibleForTesting
final class zzdv implements zzcc {
    /* access modifiers changed from: private */
    public static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", new Object[]{"gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time"});
    private final zzdu zzb;
    private volatile zzbj zzc;
    /* access modifiers changed from: private */
    public final Context zzd;
    /* access modifiers changed from: private */
    public final String zze = "gtm_urls.db";
    private long zzf;
    /* access modifiers changed from: private */
    public final Clock zzg;
    private final int zzh;
    private final zzey zzi;

    zzdv(zzey zzey, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.zzd = applicationContext;
        this.zzi = zzey;
        this.zzg = DefaultClock.getInstance();
        this.zzb = new zzdu(this, applicationContext, "gtm_urls.db");
        this.zzc = new zzfi(applicationContext, new zzdt(this));
        this.zzf = 0;
        this.zzh = 2000;
    }

    static /* synthetic */ void zzi(zzdv zzdv, long j10, long j11) {
        SQLiteDatabase zzk = zzdv.zzk("Error opening database for getNumStoredHits.");
        if (zzk != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_first_send_time", Long.valueOf(j11));
            try {
                zzk.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j10)});
            } catch (SQLiteException unused) {
                Log.w("GoogleTagManager", "Error setting HIT_FIRST_DISPATCH_TIME for hitId: " + j10);
                zzdv.zzl(j10);
            }
        }
    }

    private final SQLiteDatabase zzk(String str) {
        try {
            return this.zzb.getWritableDatabase();
        } catch (SQLiteException unused) {
            Log.w("GoogleTagManager", str);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final void zzl(long j10) {
        zzj(new String[]{String.valueOf(j10)});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0107, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0108, code lost:
        r17 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0169, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x016a, code lost:
        r15 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0170, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0171, code lost:
        r17 = r12;
        r21 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x017c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x017d, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0180, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0181, code lost:
        r21 = "hit_id";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x019f, code lost:
        r12.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0155 A[EDGE_INSN: B:117:0x0155->B:55:0x0155 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0107 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:19:0x0088] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x013d A[Catch:{ all -> 0x00f7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0169 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:11:0x0057] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x017c A[ExcHandler: all (th java.lang.Throwable), Splitter:B:6:0x0031] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza() {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r0 = "%s ASC"
            com.google.android.gms.tagmanager.zzbf r2 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r3 = "GTM Dispatch running..."
            r2.zzd(r3)
            com.google.android.gms.tagmanager.zzbj r2 = r1.zzc
            boolean r2 = r2.zzb()
            if (r2 == 0) goto L_0x0208
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = "Error opening database for peekHits"
            android.database.sqlite.SQLiteDatabase r3 = r1.zzk(r3)
            java.lang.String r13 = "hit_first_send_time"
            java.lang.String r14 = "GoogleTagManager"
            java.lang.String r12 = "hit_id"
            r11 = 0
            r10 = 1
            if (r3 != 0) goto L_0x002d
            r21 = r12
            r15 = 0
            goto L_0x01a2
        L_0x002d:
            java.lang.String r5 = "gtm_hits"
            java.lang.String r4 = "hit_time"
            java.lang.String[] r6 = new java.lang.String[]{r12, r4, r13}     // Catch:{ SQLiteException -> 0x0180, all -> 0x017c }
            r7 = 0
            r8 = 0
            r9 = 0
            r16 = 0
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ SQLiteException -> 0x0180, all -> 0x017c }
            r4[r11] = r12     // Catch:{ SQLiteException -> 0x0180, all -> 0x017c }
            java.lang.String r17 = java.lang.String.format(r0, r4)     // Catch:{ SQLiteException -> 0x0180, all -> 0x017c }
            r18 = 40
            java.lang.String r19 = java.lang.Integer.toString(r18)     // Catch:{ SQLiteException -> 0x0180, all -> 0x017c }
            r4 = r3
            r15 = 1
            r10 = r16
            r15 = 0
            r11 = r17
            r20 = r12
            r12 = r19
            android.database.Cursor r12 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x0178, all -> 0x017c }
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0170, all -> 0x0169 }
            r11.<init>()     // Catch:{ SQLiteException -> 0x0170, all -> 0x0169 }
            boolean r2 = r12.moveToFirst()     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            if (r2 == 0) goto L_0x007f
        L_0x0062:
            com.google.android.gms.tagmanager.zzbz r2 = new com.google.android.gms.tagmanager.zzbz     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            long r5 = r12.getLong(r15)     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            r4 = 1
            long r7 = r12.getLong(r4)     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            r4 = 2
            long r9 = r12.getLong(r4)     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            r4 = r2
            r4.<init>(r5, r7, r9)     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            r11.add(r2)     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            boolean r2 = r12.moveToNext()     // Catch:{ SQLiteException -> 0x0161, all -> 0x0169 }
            if (r2 != 0) goto L_0x0062
        L_0x007f:
            r12.close()
            java.lang.String r5 = "gtm_hits"
            java.lang.String r2 = "hit_url"
            r10 = r20
            java.lang.String[] r6 = new java.lang.String[]{r10, r2}     // Catch:{ SQLiteException -> 0x0100, all -> 0x0107 }
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = 1
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ SQLiteException -> 0x0100, all -> 0x0107 }
            r2[r15] = r10     // Catch:{ SQLiteException -> 0x0100, all -> 0x0107 }
            java.lang.String r0 = java.lang.String.format(r0, r2)     // Catch:{ SQLiteException -> 0x0100, all -> 0x0107 }
            java.lang.String r2 = java.lang.Integer.toString(r18)     // Catch:{ SQLiteException -> 0x0100, all -> 0x0107 }
            r4 = r3
            r21 = r10
            r3 = 0
            r10 = r3
            r3 = r11
            r11 = r0
            r17 = r12
            r12 = r2
            android.database.Cursor r12 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x00fe, all -> 0x00fc }
            boolean r0 = r12.moveToFirst()     // Catch:{ SQLiteException -> 0x00fa }
            if (r0 == 0) goto L_0x00f1
            r11 = 0
        L_0x00b1:
            r0 = r12
            android.database.sqlite.SQLiteCursor r0 = (android.database.sqlite.SQLiteCursor) r0     // Catch:{ SQLiteException -> 0x00fa }
            android.database.CursorWindow r0 = r0.getWindow()     // Catch:{ SQLiteException -> 0x00fa }
            int r0 = r0.getNumRows()     // Catch:{ SQLiteException -> 0x00fa }
            if (r0 <= 0) goto L_0x00cd
            java.lang.Object r0 = r3.get(r11)     // Catch:{ SQLiteException -> 0x00fa }
            com.google.android.gms.tagmanager.zzbz r0 = (com.google.android.gms.tagmanager.zzbz) r0     // Catch:{ SQLiteException -> 0x00fa }
            r2 = 1
            java.lang.String r4 = r12.getString(r2)     // Catch:{ SQLiteException -> 0x00fa }
            r0.zzd(r4)     // Catch:{ SQLiteException -> 0x00fa }
            goto L_0x00e9
        L_0x00cd:
            java.lang.String r0 = "HitString for hitId %d too large.  Hit will be deleted."
            r2 = 1
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ SQLiteException -> 0x00fa }
            java.lang.Object r2 = r3.get(r11)     // Catch:{ SQLiteException -> 0x00fa }
            com.google.android.gms.tagmanager.zzbz r2 = (com.google.android.gms.tagmanager.zzbz) r2     // Catch:{ SQLiteException -> 0x00fa }
            long r5 = r2.zzb()     // Catch:{ SQLiteException -> 0x00fa }
            java.lang.Long r2 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x00fa }
            r4[r15] = r2     // Catch:{ SQLiteException -> 0x00fa }
            java.lang.String r0 = java.lang.String.format(r0, r4)     // Catch:{ SQLiteException -> 0x00fa }
            android.util.Log.w(r14, r0)     // Catch:{ SQLiteException -> 0x00fa }
        L_0x00e9:
            int r11 = r11 + 1
            boolean r0 = r12.moveToNext()     // Catch:{ SQLiteException -> 0x00fa }
            if (r0 != 0) goto L_0x00b1
        L_0x00f1:
            r12.close()
            r2 = r3
            goto L_0x01a2
        L_0x00f7:
            r0 = move-exception
            goto L_0x015b
        L_0x00fa:
            r0 = move-exception
            goto L_0x0115
        L_0x00fc:
            r0 = move-exception
            goto L_0x010a
        L_0x00fe:
            r0 = move-exception
            goto L_0x0113
        L_0x0100:
            r0 = move-exception
            r21 = r10
            r3 = r11
            r17 = r12
            goto L_0x0113
        L_0x0107:
            r0 = move-exception
            r17 = r12
        L_0x010a:
            r12 = r17
            goto L_0x015b
        L_0x010d:
            r0 = move-exception
            r3 = r11
            r17 = r12
            r21 = r20
        L_0x0113:
            r12 = r17
        L_0x0115:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x00f7 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f7 }
            r2.<init>()     // Catch:{ all -> 0x00f7 }
            java.lang.String r4 = "Error in peekHits fetching hit url: "
            r2.append(r4)     // Catch:{ all -> 0x00f7 }
            r2.append(r0)     // Catch:{ all -> 0x00f7 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x00f7 }
            android.util.Log.w(r14, r0)     // Catch:{ all -> 0x00f7 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x00f7 }
            r2.<init>()     // Catch:{ all -> 0x00f7 }
            java.util.Iterator r0 = r3.iterator()     // Catch:{ all -> 0x00f7 }
            r11 = 0
        L_0x0137:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x00f7 }
            if (r3 == 0) goto L_0x0155
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x00f7 }
            com.google.android.gms.tagmanager.zzbz r3 = (com.google.android.gms.tagmanager.zzbz) r3     // Catch:{ all -> 0x00f7 }
            java.lang.String r4 = r3.zzc()     // Catch:{ all -> 0x00f7 }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x00f7 }
            if (r4 == 0) goto L_0x0151
            if (r11 == 0) goto L_0x0150
            goto L_0x0155
        L_0x0150:
            r11 = 1
        L_0x0151:
            r2.add(r3)     // Catch:{ all -> 0x00f7 }
            goto L_0x0137
        L_0x0155:
            if (r12 == 0) goto L_0x01a2
            r12.close()
            goto L_0x01a2
        L_0x015b:
            if (r12 == 0) goto L_0x0160
            r12.close()
        L_0x0160:
            throw r0
        L_0x0161:
            r0 = move-exception
            r3 = r11
            r17 = r12
            r21 = r20
            r2 = r3
            goto L_0x0175
        L_0x0169:
            r0 = move-exception
            r17 = r12
            r15 = r17
            goto L_0x0202
        L_0x0170:
            r0 = move-exception
            r17 = r12
            r21 = r20
        L_0x0175:
            r12 = r17
            goto L_0x0185
        L_0x0178:
            r0 = move-exception
            r21 = r20
            goto L_0x0184
        L_0x017c:
            r0 = move-exception
            r15 = 0
            goto L_0x0202
        L_0x0180:
            r0 = move-exception
            r21 = r12
            r15 = 0
        L_0x0184:
            r12 = 0
        L_0x0185:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0200 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0200 }
            r3.<init>()     // Catch:{ all -> 0x0200 }
            java.lang.String r4 = "Error in peekHits fetching hitIds: "
            r3.append(r4)     // Catch:{ all -> 0x0200 }
            r3.append(r0)     // Catch:{ all -> 0x0200 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0200 }
            android.util.Log.w(r14, r0)     // Catch:{ all -> 0x0200 }
            if (r12 == 0) goto L_0x01a2
            r12.close()
        L_0x01a2:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x01b6
            com.google.android.gms.tagmanager.zzbf r0 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r2 = "...nothing to dispatch"
            r0.zzd(r2)
            com.google.android.gms.tagmanager.zzey r0 = r1.zzi
            r2 = 1
            r0.zza(r2)
            return
        L_0x01b6:
            com.google.android.gms.tagmanager.zzbj r0 = r1.zzc
            r0.zza(r2)
            java.lang.String r0 = "Error opening database for getNumStoredHits."
            android.database.sqlite.SQLiteDatabase r2 = r1.zzk(r0)
            if (r2 != 0) goto L_0x01c4
            goto L_0x01f3
        L_0x01c4:
            java.lang.String r3 = "gtm_hits"
            r4 = r21
            java.lang.String[] r4 = new java.lang.String[]{r4, r13}     // Catch:{ SQLiteException -> 0x01e1, all -> 0x01de }
            java.lang.String r5 = "hit_first_send_time=0"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x01e1, all -> 0x01de }
            int r11 = r2.getCount()     // Catch:{ SQLiteException -> 0x01e2 }
            r2.close()
            goto L_0x01ea
        L_0x01de:
            r0 = move-exception
            r15 = 0
            goto L_0x01fa
        L_0x01e1:
            r2 = 0
        L_0x01e2:
            java.lang.String r0 = "Error getting num untried hits"
            android.util.Log.w(r14, r0)     // Catch:{ all -> 0x01f8 }
            if (r2 != 0) goto L_0x01f4
            r11 = 0
        L_0x01ea:
            if (r11 <= 0) goto L_0x01f3
            com.google.android.gms.tagmanager.zzfe r0 = com.google.android.gms.tagmanager.zzfe.zzg()
            r0.zza()
        L_0x01f3:
            return
        L_0x01f4:
            r2.close()
            return
        L_0x01f8:
            r0 = move-exception
            r15 = r2
        L_0x01fa:
            if (r15 == 0) goto L_0x01ff
            r15.close()
        L_0x01ff:
            throw r0
        L_0x0200:
            r0 = move-exception
            r15 = r12
        L_0x0202:
            if (r15 == 0) goto L_0x0207
            r15.close()
        L_0x0207:
            throw r0
        L_0x0208:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzdv.zza():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b8, code lost:
        if (r2 != null) goto L_0x00ba;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzb(long r20, java.lang.String r22) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r0 = "hit_id"
            com.google.android.gms.common.util.Clock r2 = r1.zzg
            long r2 = r2.currentTimeMillis()
            long r4 = r1.zzf
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            long r4 = r4 + r6
            java.lang.String r6 = "gtm_hits"
            r7 = 1
            r8 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 > 0) goto L_0x0019
            goto L_0x004a
        L_0x0019:
            r1.zzf = r2
            java.lang.String r2 = "Error opening database for deleteStaleHits."
            android.database.sqlite.SQLiteDatabase r2 = r1.zzk(r2)
            if (r2 == 0) goto L_0x004a
            com.google.android.gms.common.util.Clock r3 = r1.zzg
            long r3 = r3.currentTimeMillis()
            r9 = -2592000000(0xffffffff65813800, double:NaN)
            long r3 = r3 + r9
            java.lang.String[] r5 = new java.lang.String[r7]
            java.lang.String r3 = java.lang.Long.toString(r3)
            r5[r8] = r3
            java.lang.String r3 = "HIT_TIME < ?"
            r2.delete(r6, r3, r5)
            com.google.android.gms.tagmanager.zzey r2 = r1.zzi
            int r3 = r19.zzc()
            if (r3 != 0) goto L_0x0046
            r3 = 1
            goto L_0x0047
        L_0x0046:
            r3 = 0
        L_0x0047:
            r2.zza(r3)
        L_0x004a:
            int r2 = r19.zzc()
            int r3 = r1.zzh
            int r2 = r2 - r3
            int r2 = r2 + r7
            java.lang.String r3 = "GoogleTagManager"
            r4 = 0
            if (r2 <= 0) goto L_0x00f0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r9 = "Error opening database for peekHitIds."
            android.database.sqlite.SQLiteDatabase r10 = r1.zzk(r9)
            if (r10 != 0) goto L_0x0065
            goto L_0x00bd
        L_0x0065:
            java.lang.String r11 = "gtm_hits"
            java.lang.String[] r12 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            java.lang.String r9 = "%s ASC"
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            r7[r8] = r0     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            java.lang.String r17 = java.lang.String.format(r9, r7)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            java.lang.String r18 = java.lang.Integer.toString(r2)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            android.database.Cursor r2 = r10.query(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009c }
            boolean r0 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x009a }
            if (r0 == 0) goto L_0x00ba
        L_0x0088:
            long r9 = r2.getLong(r8)     // Catch:{ SQLiteException -> 0x009a }
            java.lang.String r0 = java.lang.String.valueOf(r9)     // Catch:{ SQLiteException -> 0x009a }
            r5.add(r0)     // Catch:{ SQLiteException -> 0x009a }
            boolean r0 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x009a }
            if (r0 != 0) goto L_0x0088
            goto L_0x00ba
        L_0x009a:
            r0 = move-exception
            goto L_0x00a0
        L_0x009c:
            r0 = move-exception
            goto L_0x00ea
        L_0x009e:
            r0 = move-exception
            r2 = r4
        L_0x00a0:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x00e8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e8 }
            r7.<init>()     // Catch:{ all -> 0x00e8 }
            java.lang.String r9 = "Error in peekHits fetching hitIds: "
            r7.append(r9)     // Catch:{ all -> 0x00e8 }
            r7.append(r0)     // Catch:{ all -> 0x00e8 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x00e8 }
            android.util.Log.w(r3, r0)     // Catch:{ all -> 0x00e8 }
            if (r2 == 0) goto L_0x00bd
        L_0x00ba:
            r2.close()
        L_0x00bd:
            int r0 = r5.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r7 = "Store full, deleting "
            r2.append(r7)
            r2.append(r0)
            java.lang.String r0 = " hits to make room."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.google.android.gms.tagmanager.zzbf r2 = com.google.android.gms.tagmanager.zzdg.zzb
            r2.zzd(r0)
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.Object[] r0 = r5.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r1.zzj(r0)
            goto L_0x00f0
        L_0x00e8:
            r0 = move-exception
            r4 = r2
        L_0x00ea:
            if (r4 == 0) goto L_0x00ef
            r4.close()
        L_0x00ef:
            throw r0
        L_0x00f0:
            java.lang.String r0 = "Error opening database for putHit"
            android.database.sqlite.SQLiteDatabase r0 = r1.zzk(r0)
            if (r0 != 0) goto L_0x00f9
            return
        L_0x00f9:
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            java.lang.Long r5 = java.lang.Long.valueOf(r20)
            java.lang.String r7 = "hit_time"
            r2.put(r7, r5)
            java.lang.String r5 = "hit_url"
            r7 = r22
            r2.put(r5, r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            java.lang.String r7 = "hit_first_send_time"
            r2.put(r7, r5)
            r0.insert(r6, r4, r2)     // Catch:{ SQLiteException -> 0x0120 }
            com.google.android.gms.tagmanager.zzey r0 = r1.zzi     // Catch:{ SQLiteException -> 0x0120 }
            r0.zza(r8)     // Catch:{ SQLiteException -> 0x0120 }
            return
        L_0x0120:
            java.lang.String r0 = "Error storing hit"
            android.util.Log.w(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzdv.zzb(long, java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.String[], android.database.Cursor] */
    /* access modifiers changed from: package-private */
    public final int zzc() {
        SQLiteDatabase zzk = zzk("Error opening database for getNumStoredHits.");
        int i10 = 0;
        if (zzk == null) {
            return 0;
        }
        ? r22 = 0;
        try {
            Cursor rawQuery = zzk.rawQuery("SELECT COUNT(*) from gtm_hits", r22);
            if (rawQuery.moveToFirst()) {
                i10 = (int) rawQuery.getLong(0);
            }
            rawQuery.close();
            return i10;
        } catch (SQLiteException unused) {
            Log.w("GoogleTagManager", "Error getting numStoredHits");
            if (r22 == 0) {
                return 0;
            }
            r22.close();
            return 0;
        } catch (Throwable th2) {
            if (r22 != 0) {
                r22.close();
            }
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzj(String[] strArr) {
        int length;
        SQLiteDatabase zzk;
        if (strArr != null && (length = strArr.length) != 0 && (zzk = zzk("Error opening database for deleteHits.")) != null) {
            boolean z10 = true;
            try {
                zzk.delete("gtm_hits", String.format("HIT_ID in (%s)", new Object[]{TextUtils.join(",", Collections.nCopies(length, "?"))}), strArr);
                zzey zzey = this.zzi;
                if (zzc() != 0) {
                    z10 = false;
                }
                zzey.zza(z10);
            } catch (SQLiteException unused) {
                Log.w("GoogleTagManager", "Error deleting hits");
            }
        }
    }
}
