package mg;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import gg.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lg.h;
import qg.i;
import rg.d;
import tg.a;

public class c implements gg.c {

    /* renamed from: g  reason: collision with root package name */
    private static final String f39341g = "c";

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f39342a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final String f39343b;

    /* renamed from: c  reason: collision with root package name */
    private SQLiteDatabase f39344c;

    /* renamed from: d  reason: collision with root package name */
    private a f39345d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f39346e = {TtmlNode.ATTR_ID, "eventData", "dateCreated"};

    /* renamed from: f  reason: collision with root package name */
    private long f39347f = -1;

    public c(@NonNull Context context, @NonNull String str) {
        this.f39343b = str;
        h.f(new b(this, context, str));
    }

    private void g() {
        if (h() && this.f39342a.size() > 0) {
            synchronized (this) {
                for (a f10 : this.f39342a) {
                    f(f10);
                }
                this.f39342a.clear();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void i(Context context, String str) throws Exception {
        this.f39345d = a.a(context, str);
        j();
        i.a(f39341g, "DB Path: %s", this.f39344c.getPath());
        return null;
    }

    @NonNull
    private List<Map<String, Object>> k(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (h()) {
            Cursor cursor = null;
            try {
                Cursor query = this.f39344c.query("events", this.f39346e, str, (String[]) null, (String) null, (String) null, str2);
                query.moveToFirst();
                while (!query.isAfterLast()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TtmlNode.ATTR_ID, Long.valueOf(query.getLong(0)));
                    hashMap.put("eventData", d.c(query.getBlob(1)));
                    hashMap.put("dateCreated", query.getString(2));
                    query.moveToNext();
                    arrayList.add(hashMap);
                }
                query.close();
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }
        return arrayList;
    }

    public boolean a(@NonNull List<Long> list) {
        if (list.size() == 0) {
            return false;
        }
        int i10 = -1;
        if (h()) {
            SQLiteDatabase sQLiteDatabase = this.f39344c;
            i10 = sQLiteDatabase.delete("events", "id in (" + d.l(list) + ")", (String[]) null);
        }
        i.a(f39341g, "Removed events from database: %s", Integer.valueOf(i10));
        if (i10 == list.size()) {
            return true;
        }
        return false;
    }

    public void b(@NonNull a aVar) {
        if (!h()) {
            synchronized (this) {
                this.f39342a.add(aVar);
            }
            return;
        }
        g();
        f(aVar);
    }

    @NonNull
    public List<b> c(int i10) {
        if (!h()) {
            return Collections.emptyList();
        }
        g();
        ArrayList arrayList = new ArrayList();
        for (Map next : e(i10)) {
            tg.c cVar = new tg.c();
            cVar.b((Map) next.get("eventData"));
            Long l10 = (Long) next.get(TtmlNode.ATTR_ID);
            if (l10 == null) {
                i.b(f39341g, "Unable to get ID of an event extracted from the database.", new Object[0]);
            } else {
                arrayList.add(new b(cVar, l10.longValue()));
            }
        }
        return arrayList;
    }

    @NonNull
    public List<Map<String, Object>> e(int i10) {
        return k((String) null, "id DESC LIMIT " + i10);
    }

    public long f(@NonNull a aVar) {
        if (h()) {
            byte[] n10 = d.n(aVar.getMap());
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("eventData", n10);
            this.f39347f = this.f39344c.insert("events", (String) null, contentValues);
        }
        i.a(f39341g, "Added event to database: %s", Long.valueOf(this.f39347f));
        return this.f39347f;
    }

    public long getSize() {
        if (!h()) {
            return (long) this.f39342a.size();
        }
        g();
        return DatabaseUtils.queryNumEntries(this.f39344c, "events");
    }

    public boolean h() {
        SQLiteDatabase sQLiteDatabase = this.f39344c;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    public void j() {
        if (!h()) {
            SQLiteDatabase writableDatabase = this.f39345d.getWritableDatabase();
            this.f39344c = writableDatabase;
            writableDatabase.enableWriteAheadLogging();
        }
    }
}
