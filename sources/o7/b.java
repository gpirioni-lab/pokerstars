package o7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import o7.h;
import q7.a;
import q7.d;
import u7.c;

public class b implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final h.b f17135a;

    /* renamed from: b  reason: collision with root package name */
    private String f17136b;

    b(h.b bVar) {
        this.f17135a = bVar;
    }

    private long e(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, ContentValues contentValues2, String str, String[] strArr) {
        long j10;
        Cursor query = sQLiteDatabase.query(this.f17136b, (String[]) null, str, strArr, (String) null, (String) null, (String) null);
        if (!query.moveToFirst() || query.getCount() <= 0) {
            c.f17176a.a("DBUtilities", "insertOrUpdate: insert");
            j10 = sQLiteDatabase.insertWithOnConflict(this.f17136b, (String) null, contentValues, 4);
        } else {
            c.f17176a.a("DBUtilities", "insertOrUpdate: update");
            sQLiteDatabase.update(this.f17136b, contentValues2, str, strArr);
            j10 = -1;
        }
        query.close();
        return j10;
    }

    /* access modifiers changed from: package-private */
    public void a(String str) {
        this.f17136b = str;
    }

    public long b(ContentValues contentValues) {
        return this.f17135a.getWritableDatabase().insert(this.f17136b, (String) null, contentValues);
    }

    public long c(ContentValues contentValues, ContentValues contentValues2, String str, String[] strArr) {
        SQLiteDatabase writableDatabase = this.f17135a.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            c.f17176a.a("DBUtilities", "insertOrUpdate started");
            long e10 = e(writableDatabase, contentValues, contentValues2, str, strArr);
            writableDatabase.setTransactionSuccessful();
            return e10;
        } finally {
            try {
                writableDatabase.endTransaction();
            } catch (Exception e11) {
                c.f17176a.q("DBUtilities", "Error while ending transaction: ", e11);
            }
        }
    }

    public long f(ContentValues contentValues) {
        return this.f17135a.getWritableDatabase().insertWithOnConflict(this.f17136b, (String) null, contentValues, 4);
    }

    public Cursor h(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        SQLiteDatabase readableDatabase = this.f17135a.getReadableDatabase();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f17136b);
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        String str7 = str;
        sb2.append(str);
        Cursor query = readableDatabase.query(sb2.toString(), strArr, str2, strArr2, str3, str4, str5, str6);
        if (query != null) {
            query.moveToFirst();
        }
        return query;
    }

    public Cursor i(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        return j(strArr, str, strArr2, str2, str3, str4, (String) null);
    }

    public Cursor j(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor query = this.f17135a.getReadableDatabase().query(this.f17136b, strArr, str, strArr2, str2, str3, str4, str5);
        if (query != null) {
            query.moveToFirst();
        }
        return query;
    }

    public Cursor k(String str, List<Object> list) {
        SQLiteDatabase readableDatabase = this.f17135a.getReadableDatabase();
        String[] strArr = new String[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            strArr[i10] = list.get(i10).toString();
        }
        return readableDatabase.rawQuery(str, strArr);
    }

    public Cursor l(String str, Object... objArr) {
        SQLiteDatabase readableDatabase = this.f17135a.getReadableDatabase();
        String[] strArr = new String[objArr.length];
        for (int i10 = 0; i10 < objArr.length; i10++) {
            strArr[i10] = String.valueOf(objArr[i10]);
        }
        return readableDatabase.rawQuery(str, strArr);
    }

    public int m(String str, String[] strArr) {
        return this.f17135a.getWritableDatabase().delete(this.f17136b, str, strArr);
    }

    public long n(ContentValues contentValues) {
        return this.f17135a.getWritableDatabase().replace(this.f17136b, (String) null, contentValues);
    }

    public void o(List<q7.c> list) {
        SQLiteDatabase writableDatabase = this.f17135a.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            c.f17176a.a("DBUtilities", "Transaction started");
            for (q7.c next : list) {
                int b10 = next.b();
                if (b10 == 0) {
                    next.c(writableDatabase.insertWithOnConflict(this.f17136b, (String) null, next.a(), 4));
                } else if (b10 == 1) {
                    d dVar = (d) next;
                    writableDatabase.update(this.f17136b, dVar.a(), dVar.f(), dVar.e());
                } else if (b10 == 2) {
                    a aVar = (a) next;
                    ContentValues g10 = aVar.g();
                    ContentValues h10 = aVar.h();
                    h10.putAll(g10);
                    long e10 = e(writableDatabase, g10, h10, aVar.f(), aVar.e());
                    if (e10 != -1) {
                        next.c(e10);
                    }
                }
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            try {
                writableDatabase.endTransaction();
            } catch (Exception e11) {
                c.f17176a.q("DBUtilities", "Error while ending transaction: ", e11);
            }
        }
    }

    public int p(ContentValues contentValues, String str, String[] strArr) {
        return this.f17135a.getWritableDatabase().update(this.f17136b, contentValues, str, strArr);
    }
}
