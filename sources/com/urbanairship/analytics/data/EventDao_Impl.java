package com.urbanairship.analytics.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.j;
import androidx.room.k;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import c3.n;
import com.urbanairship.analytics.data.EventEntity;
import com.urbanairship.json.JsonTypeConverters;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EventDao_Impl extends EventDao {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f36503a;

    /* renamed from: b  reason: collision with root package name */
    private final k<EventEntity> f36504b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final JsonTypeConverters f36505c = new JsonTypeConverters();

    /* renamed from: d  reason: collision with root package name */
    private final j<EventEntity> f36506d;

    /* renamed from: e  reason: collision with root package name */
    private final s0 f36507e;

    /* renamed from: f  reason: collision with root package name */
    private final s0 f36508f;

    /* renamed from: g  reason: collision with root package name */
    private final s0 f36509g;

    class a extends k<EventEntity> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, EventEntity eventEntity) {
            nVar.w0(1, (long) eventEntity.f36515id);
            String str = eventEntity.type;
            if (str == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, str);
            }
            String str2 = eventEntity.eventId;
            if (str2 == null) {
                nVar.H0(3);
            } else {
                nVar.o0(3, str2);
            }
            String str3 = eventEntity.time;
            if (str3 == null) {
                nVar.H0(4);
            } else {
                nVar.o0(4, str3);
            }
            String jsonValueToString = EventDao_Impl.this.f36505c.jsonValueToString(eventEntity.data);
            if (jsonValueToString == null) {
                nVar.H0(5);
            } else {
                nVar.o0(5, jsonValueToString);
            }
            String str4 = eventEntity.sessionId;
            if (str4 == null) {
                nVar.H0(6);
            } else {
                nVar.o0(6, str4);
            }
            nVar.w0(7, (long) eventEntity.eventSize);
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `events` (`id`,`type`,`eventId`,`time`,`data`,`sessionId`,`eventSize`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }
    }

    class b extends j<EventEntity> {
        b(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: a */
        public void bind(n nVar, EventEntity eventEntity) {
            nVar.w0(1, (long) eventEntity.f36515id);
        }

        public String createQuery() {
            return "DELETE FROM `events` WHERE `id` = ?";
        }
    }

    class c extends s0 {
        c(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM events WHERE eventId = ?";
        }
    }

    class d extends s0 {
        d(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM events";
        }
    }

    class e extends s0 {
        e(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM events WHERE sessionId = ?";
        }
    }

    public EventDao_Impl(m0 m0Var) {
        this.f36503a = m0Var;
        this.f36504b = new a(m0Var);
        this.f36506d = new b(m0Var);
        this.f36507e = new c(m0Var);
        this.f36508f = new d(m0Var);
        this.f36509g = new e(m0Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: package-private */
    public void a(String str) {
        this.f36503a.assertNotSuspendingTransaction();
        n acquire = this.f36507e.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f36503a.beginTransaction();
        try {
            acquire.v();
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
            this.f36507e.release(acquire);
        }
    }

    /* access modifiers changed from: package-private */
    public int b(String str) {
        this.f36503a.assertNotSuspendingTransaction();
        n acquire = this.f36509g.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f36503a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f36503a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f36503a.endTransaction();
            this.f36509g.release(acquire);
        }
    }

    /* access modifiers changed from: package-private */
    public String c() {
        p0 d10 = p0.d("SELECT sessionId FROM events ORDER BY id ASC LIMIT 1", 0);
        this.f36503a.assertNotSuspendingTransaction();
        String str = null;
        Cursor c10 = a3.b.c(this.f36503a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                if (!c10.isNull(0)) {
                    str = c10.getString(0);
                }
            }
            return str;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public int count() {
        int i10 = 0;
        p0 d10 = p0.d("SELECT COUNT(*) FROM events", 0);
        this.f36503a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f36503a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                i10 = c10.getInt(0);
            }
            return i10;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public int databaseSize() {
        int i10 = 0;
        p0 d10 = p0.d("SELECT SUM(eventSize) FROM events", 0);
        this.f36503a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f36503a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                i10 = c10.getInt(0);
            }
            return i10;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public void delete(EventEntity... eventEntityArr) {
        this.f36503a.assertNotSuspendingTransaction();
        this.f36503a.beginTransaction();
        try {
            this.f36506d.handleMultiple((T[]) eventEntityArr);
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
        }
    }

    public void deleteAll() {
        this.f36503a.assertNotSuspendingTransaction();
        n acquire = this.f36508f.acquire();
        this.f36503a.beginTransaction();
        try {
            acquire.v();
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
            this.f36508f.release(acquire);
        }
    }

    public void deleteBatch(List<EventEntity.EventIdAndData> list) {
        this.f36503a.beginTransaction();
        try {
            super.deleteBatch(list);
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
        }
    }

    public List<EventEntity> get() {
        Cursor c10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        p0 d10 = p0.d("SELECT * FROM events ORDER BY id ASC", 0);
        this.f36503a.assertNotSuspendingTransaction();
        this.f36503a.beginTransaction();
        try {
            c10 = a3.b.c(this.f36503a, d10, false, (CancellationSignal) null);
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, SessionDescription.ATTR_TYPE);
            int e12 = a3.a.e(c10, "eventId");
            int e13 = a3.a.e(c10, "time");
            int e14 = a3.a.e(c10, "data");
            int e15 = a3.a.e(c10, "sessionId");
            int e16 = a3.a.e(c10, "eventSize");
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(e11)) {
                    str = null;
                } else {
                    str = c10.getString(e11);
                }
                if (c10.isNull(e12)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(e12);
                }
                if (c10.isNull(e13)) {
                    str3 = null;
                } else {
                    str3 = c10.getString(e13);
                }
                if (c10.isNull(e14)) {
                    str4 = null;
                } else {
                    str4 = c10.getString(e14);
                }
                JsonValue jsonValueFromString = this.f36505c.jsonValueFromString(str4);
                if (c10.isNull(e15)) {
                    str5 = null;
                } else {
                    str5 = c10.getString(e15);
                }
                EventEntity eventEntity = new EventEntity(str, str2, str3, jsonValueFromString, str5, c10.getInt(e16));
                eventEntity.f36515id = c10.getInt(e10);
                arrayList.add(eventEntity);
            }
            this.f36503a.setTransactionSuccessful();
            c10.close();
            d10.release();
            this.f36503a.endTransaction();
            return arrayList;
        } catch (Throwable th2) {
            this.f36503a.endTransaction();
            throw th2;
        }
    }

    public List<EventEntity.EventIdAndData> getBatch(int i10) {
        Cursor c10;
        String str;
        String str2;
        p0 d10 = p0.d("SELECT id, eventId, data FROM events ORDER BY id ASC LIMIT ?", 1);
        d10.w0(1, (long) i10);
        this.f36503a.assertNotSuspendingTransaction();
        this.f36503a.beginTransaction();
        try {
            c10 = a3.b.c(this.f36503a, d10, false, (CancellationSignal) null);
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                int i11 = c10.getInt(0);
                if (c10.isNull(1)) {
                    str = null;
                } else {
                    str = c10.getString(1);
                }
                if (c10.isNull(2)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(2);
                }
                arrayList.add(new EventEntity.EventIdAndData(i11, str, this.f36505c.jsonValueFromString(str2)));
            }
            this.f36503a.setTransactionSuccessful();
            c10.close();
            d10.release();
            this.f36503a.endTransaction();
            return arrayList;
        } catch (Throwable th2) {
            this.f36503a.endTransaction();
            throw th2;
        }
    }

    public void insert(EventEntity eventEntity) {
        this.f36503a.assertNotSuspendingTransaction();
        this.f36503a.beginTransaction();
        try {
            this.f36504b.a(eventEntity);
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
        }
    }

    public void trimDatabase(int i10) {
        this.f36503a.beginTransaction();
        try {
            super.trimDatabase(i10);
            this.f36503a.setTransactionSuccessful();
        } finally {
            this.f36503a.endTransaction();
        }
    }
}
