package com.urbanairship.remotedata;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DataManager;
import com.urbanairship.util.UAStringUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class RemoteDataStore extends DataManager {
    public RemoteDataStore(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        super(context, str, str2, 2);
    }

    @NonNull
    private Set<RemoteDataPayload> j(@NonNull Cursor cursor) {
        cursor.moveToFirst();
        HashSet hashSet = new HashSet();
        while (!cursor.isAfterLast()) {
            try {
                hashSet.add(new RemoteDataPayload(cursor.getString(cursor.getColumnIndex(SessionDescription.ATTR_TYPE)), cursor.getLong(cursor.getColumnIndex("time")), JsonValue.parseString(cursor.getString(cursor.getColumnIndex("data"))).optMap(), l(cursor.getString(cursor.getColumnIndex(TtmlNode.TAG_METADATA)))));
            } catch (JsonException | IllegalArgumentException e10) {
                UALog.e(e10, "RemoteDataStore - failed to retrieve payload", new Object[0]);
            }
            cursor.moveToNext();
        }
        return hashSet;
    }

    @Nullable
    private RemoteDataInfo l(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            JsonValue parseString = JsonValue.parseString(str);
            if (parseString.isNull()) {
                return null;
            }
            return new RemoteDataInfo(parseString);
        } catch (JsonException unused) {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull SQLiteDatabase sQLiteDatabase) {
        UALog.d("Creating database", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS payloads (id INTEGER PRIMARY KEY AUTOINCREMENT,type TEXT,time INTEGER,data TEXT,metadata TEXT);");
    }

    /* access modifiers changed from: protected */
    public void f(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        super.f(sQLiteDatabase, i10, i11);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS payloads");
        e(sQLiteDatabase);
    }

    @NonNull
    public Set<RemoteDataPayload> getPayloads() {
        return k((Collection<String>) null);
    }

    /* access modifiers changed from: protected */
    public void h(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 != 1) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS payloads");
            e(sQLiteDatabase);
            return;
        }
        sQLiteDatabase.execSQL("ALTER TABLE payloads ADD COLUMN metadata TEXT;");
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return delete("payloads", (String) null, (String[]) null);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Set<RemoteDataPayload> k(@Nullable Collection<String> collection) {
        Cursor query;
        Cursor cursor = null;
        if (collection == null) {
            try {
                query = query("payloads", (String[]) null, (String) null, (String[]) null, (String) null);
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        } else {
            query = query("payloads", (String[]) null, "type IN ( " + UAStringUtil.repeat("?", collection.size(), ", ") + " )", (String[]) collection.toArray(new String[0]), (String) null);
        }
        cursor = query;
        if (cursor == null) {
            Set<RemoteDataPayload> emptySet = Collections.emptySet();
            if (cursor != null) {
                cursor.close();
            }
            return emptySet;
        }
        Set<RemoteDataPayload> j10 = j(cursor);
        cursor.close();
        return j10;
    }

    public boolean savePayloads(@NonNull Set<RemoteDataPayload> set) {
        if (set.isEmpty()) {
            return true;
        }
        SQLiteDatabase b10 = b();
        if (b10 == null) {
            UALog.e("RemoteDataStore - Unable to save remote data payloads.", new Object[0]);
            return false;
        }
        try {
            b10.beginTransaction();
            for (RemoteDataPayload next : set) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SessionDescription.ATTR_TYPE, next.getType());
                contentValues.put("time", Long.valueOf(next.getTimestamp()));
                contentValues.put("data", next.getData().toString());
                if (next.getRemoteDataInfo() != null) {
                    contentValues.put(TtmlNode.TAG_METADATA, next.getRemoteDataInfo().toJsonValue().toString());
                } else {
                    contentValues.put(TtmlNode.TAG_METADATA, JsonValue.NULL.toString());
                }
                try {
                    if (b10.insert("payloads", (String) null, contentValues) == -1) {
                        b10.endTransaction();
                        return false;
                    }
                } catch (SQLException e10) {
                    UALog.e(e10, "RemoteDataStore - Unable to save remote data payload.", new Object[0]);
                }
            }
            b10.setTransactionSuccessful();
            b10.endTransaction();
            return true;
        } catch (SQLException e11) {
            UALog.e(e11, "RemoteDataStore - Unable to save remote data payloads.", new Object[0]);
            return false;
        }
    }
}
