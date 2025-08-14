package com.urbanairship.push.notifications;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DataManager;
import java.util.HashSet;
import java.util.Set;

public class NotificationChannelRegistryDataManager extends DataManager {
    public NotificationChannelRegistryDataManager(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        super(context, str, str2, 2);
    }

    @Nullable
    private NotificationChannelCompat i(@NonNull Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("data"));
        try {
            return NotificationChannelCompat.fromJson(JsonValue.parseString(string));
        } catch (JsonException unused) {
            UALog.e("Unable to parse notification channel: %s", string);
            return null;
        }
    }

    private void j(NotificationChannelCompat notificationChannelCompat, @NonNull SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("channel_id", notificationChannelCompat.getId());
        contentValues.put("data", notificationChannelCompat.toJsonValue().toString());
        sQLiteDatabase.insertWithOnConflict("notification_channels", (String) null, contentValues, 5);
    }

    public boolean createChannel(@NonNull NotificationChannelCompat notificationChannelCompat) {
        SQLiteDatabase b10 = b();
        if (b10 == null) {
            UALog.e("NotificationChannelRegistryDataManager - Unable to save notification channel.", new Object[0]);
            return false;
        }
        j(notificationChannelCompat, b10);
        return true;
    }

    public boolean deleteChannel(@NonNull String str) {
        if (delete("notification_channels", "channel_id = ?", new String[]{str}) != -1) {
            return true;
        }
        UALog.e("Unable to remove notification channel: %s", str);
        return false;
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull SQLiteDatabase sQLiteDatabase) {
        UALog.d("Creating database", new Object[0]);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS notification_channels (id INTEGER PRIMARY KEY AUTOINCREMENT,channel_id TEXT UNIQUE,data TEXT);");
    }

    /* access modifiers changed from: protected */
    public void f(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS notification_channels");
        e(sQLiteDatabase);
    }

    @Nullable
    public NotificationChannelCompat getChannel(@NonNull String str) {
        Cursor query = query("notification_channels", (String[]) null, "channel_id = ?", new String[]{str}, (String) null);
        NotificationChannelCompat notificationChannelCompat = null;
        if (query == null) {
            return null;
        }
        query.moveToFirst();
        if (!query.isAfterLast()) {
            notificationChannelCompat = i(query);
        }
        query.close();
        return notificationChannelCompat;
    }

    @NonNull
    public Set<NotificationChannelCompat> getChannels() {
        Cursor query = query("notification_channels", (String[]) null, (String) null, (String[]) null, (String) null);
        HashSet hashSet = new HashSet();
        if (query == null) {
            return hashSet;
        }
        query.moveToFirst();
        while (!query.isAfterLast()) {
            hashSet.add(i(query));
            query.moveToNext();
        }
        return hashSet;
    }

    /* access modifiers changed from: protected */
    public void h(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 == 1) {
            sQLiteDatabase.execSQL("DELETE FROM notification_channels WHERE rowid NOT IN ( SELECT max(rowid) FROM notification_channels GROUP BY channel_id);");
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX notification_channels_channel_id ON notification_channels(channel_id);");
        } else if (i10 != 2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS notification_channels");
            e(sQLiteDatabase);
        }
    }
}
