package com.urbanairship.util;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.urbanairship.UALog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class DataManager {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteOpenHelper f38014a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38015b;

    class a extends SQLiteOpenHelper {
        a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
            super(context, str, cursorFactory, i10);
        }

        public void onConfigure(@NonNull SQLiteDatabase sQLiteDatabase) {
            super.onConfigure(sQLiteDatabase);
            DataManager.this.d(sQLiteDatabase);
        }

        public void onCreate(@NonNull SQLiteDatabase sQLiteDatabase) {
            DataManager.this.e(sQLiteDatabase);
        }

        public void onDowngrade(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            UALog.d("Downgrading database %s from version %s to %s", sQLiteDatabase, Integer.valueOf(i10), Integer.valueOf(i11));
            DataManager.this.f(sQLiteDatabase, i10, i11);
        }

        public void onOpen(@NonNull SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
            DataManager.this.g(sQLiteDatabase);
        }

        public void onUpgrade(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            UALog.d("Upgrading database %s from version %s to %s", sQLiteDatabase, Integer.valueOf(i10), Integer.valueOf(i11));
            DataManager.this.h(sQLiteDatabase, i10, i11);
        }
    }

    public DataManager(@NonNull Context context, @NonNull String str, @NonNull String str2, int i10) {
        String c10 = c(context, str, str2);
        this.f38015b = c10;
        this.f38014a = new a(context, c10, (SQLiteDatabase.CursorFactory) null, i10);
    }

    protected static String c(@NonNull Context context, String str, String str2) {
        String str3 = str + "_" + str2;
        File file = new File(androidx.core.content.a.getNoBackupFilesDir(context), "com.urbanairship.databases");
        if (!file.exists() && !file.mkdirs()) {
            UALog.e("Failed to create UA no backup directory.", new Object[0]);
        }
        File file2 = new File(file, str3);
        File[] fileArr = {context.getDatabasePath(str3), new File(file, str2), context.getDatabasePath(str2)};
        if (file2.exists()) {
            return file2.getAbsolutePath();
        }
        for (int i10 = 0; i10 < 3; i10++) {
            File file3 = fileArr[i10];
            if (file3.exists()) {
                if (!file3.renameTo(file2)) {
                    return file3.getAbsolutePath();
                }
                File file4 = new File(file3.getAbsolutePath() + "-journal");
                if (file4.exists()) {
                    if (!file4.renameTo(new File(file2.getAbsolutePath() + "-journal"))) {
                        UALog.e("Failed to move the journal file: " + file4, new Object[0]);
                    }
                }
            }
        }
        return file2.getAbsolutePath();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public SQLiteDatabase a() {
        int i10 = 0;
        while (i10 < 3) {
            try {
                return this.f38014a.getReadableDatabase();
            } catch (SQLiteException e10) {
                SystemClock.sleep(100);
                UALog.e(e10, "DataManager - Error opening readable database. Retrying...", new Object[0]);
                i10++;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public SQLiteDatabase b() {
        int i10 = 0;
        while (i10 < 3) {
            try {
                return this.f38014a.getWritableDatabase();
            } catch (SQLiteException e10) {
                SystemClock.sleep(100);
                UALog.e(e10, "DataManager - Error opening writable database. Retrying...", new Object[0]);
                i10++;
            }
        }
        return null;
    }

    @NonNull
    public List<ContentValues> bulkInsert(@NonNull String str, @NonNull ContentValues[] contentValuesArr) {
        SQLiteDatabase b10 = b();
        ArrayList arrayList = new ArrayList();
        if (b10 == null) {
            return arrayList;
        }
        b10.beginTransaction();
        int length = contentValuesArr.length;
        int i10 = 0;
        while (i10 < length) {
            try {
                b10.replaceOrThrow(str, (String) null, contentValuesArr[i10]);
                i10++;
            } catch (Exception e10) {
                UALog.e(e10, "Unable to insert into database", new Object[0]);
                b10.endTransaction();
                return Collections.emptyList();
            }
        }
        b10.setTransactionSuccessful();
        b10.endTransaction();
        return arrayList;
    }

    public void close() {
        try {
            this.f38014a.close();
        } catch (Exception e10) {
            UALog.e(e10, "Failed to close the database.", new Object[0]);
        }
    }

    /* access modifiers changed from: protected */
    @TargetApi(16)
    public void d(@NonNull SQLiteDatabase sQLiteDatabase) {
    }

    public boolean databaseExists(@NonNull Context context) {
        return context.getDatabasePath(this.f38015b).exists();
    }

    public int delete(@NonNull String str, @Nullable String str2, @Nullable String[] strArr) {
        if (str2 == null) {
            str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        }
        SQLiteDatabase b10 = b();
        if (b10 == null) {
            return -1;
        }
        int i10 = 0;
        while (i10 < 3) {
            try {
                return b10.delete(str, str2, strArr);
            } catch (Exception e10) {
                UALog.e(e10, "Unable to delete item from a database", new Object[0]);
                i10++;
            }
        }
        return -1;
    }

    public boolean deleteDatabase(@NonNull Context context) {
        try {
            return context.getDatabasePath(this.f38015b).delete();
        } catch (Exception e10) {
            UALog.e(e10, "Failed to delete database: " + this.f38015b, new Object[0]);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public abstract void e(@NonNull SQLiteDatabase sQLiteDatabase);

    /* access modifiers changed from: protected */
    public void f(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        throw new SQLiteException("Unable to downgrade database");
    }

    /* access modifiers changed from: protected */
    public void g(@NonNull SQLiteDatabase sQLiteDatabase) {
    }

    /* access modifiers changed from: protected */
    public void h(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        UALog.d("onUpgrade not implemented yet.", new Object[0]);
    }

    public long insert(@NonNull String str, @Nullable ContentValues contentValues) {
        if (b() == null) {
            return -1;
        }
        int i10 = 0;
        while (i10 < 3) {
            try {
                return b().replaceOrThrow(str, (String) null, contentValues);
            } catch (Exception e10) {
                UALog.e(e10, "Unable to insert into database", new Object[0]);
                i10++;
            }
        }
        return -1;
    }

    @Nullable
    public Cursor query(@NonNull String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String[] strArr2, @Nullable String str3) {
        return query(str, strArr, str2, strArr2, str3, (String) null);
    }

    @Nullable
    public Cursor rawQuery(@NonNull String str, @Nullable String[] strArr) {
        SQLiteDatabase a10 = a();
        if (a10 == null) {
            return null;
        }
        int i10 = 0;
        while (i10 < 3) {
            try {
                return a10.rawQuery(str, strArr);
            } catch (SQLException e10) {
                UALog.e(e10, "Query failed", new Object[0]);
                i10++;
            }
        }
        return null;
    }

    public int update(@NonNull String str, @Nullable ContentValues contentValues, @Nullable String str2, @Nullable String[] strArr) {
        SQLiteDatabase b10 = b();
        if (b10 == null) {
            return -1;
        }
        int i10 = 0;
        while (i10 < 3) {
            try {
                return b10.update(str, contentValues, str2, strArr);
            } catch (SQLException e10) {
                UALog.e(e10, "Update Failed", new Object[0]);
                i10++;
            }
        }
        return -1;
    }

    @Nullable
    public Cursor query(@NonNull String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String[] strArr2, @Nullable String str3, @Nullable String str4) {
        SQLiteDatabase a10 = a();
        if (a10 == null) {
            return null;
        }
        int i10 = 0;
        while (i10 < 3) {
            try {
                return a10.query(str, strArr, str2, strArr2, (String) null, (String) null, str3, str4);
            } catch (SQLException e10) {
                UALog.e(e10, "Query Failed", new Object[0]);
                i10++;
            }
        }
        return null;
    }
}
