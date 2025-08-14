package o7;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.liveperson.infra.g;
import com.liveperson.infra.i;
import java.util.ArrayList;
import java.util.List;
import p7.d;
import p7.e;
import p7.f;
import u7.c;

public class h {

    /* renamed from: c  reason: collision with root package name */
    private static h f17148c;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f17149a = new b();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<p7.a> f17150b = new ArrayList();

    class a implements g<Void, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            h.this.f17149a.close();
            c.f17176a.i("DatabaseManager", "closed db.");
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
            h.this.f17149a.close();
            c.f17176a.i("DatabaseManager", "closed db.");
        }
    }

    public class b extends SQLiteOpenHelper {

        /* renamed from: a  reason: collision with root package name */
        private final String f17152a = "DatabaseHelper";

        @VisibleForTesting
        public b() {
            super(i.instance.getApplicationContext(), "lp_infra_tables.db", (SQLiteDatabase.CursorFactory) null, 7);
            c.f17176a.i("DatabaseHelper", "initializing db...");
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            for (p7.a aVar : h.this.f17150b) {
                c cVar = c.f17176a;
                cVar.a("DatabaseHelper", "Creating table " + aVar.getName());
                sQLiteDatabase.execSQL(aVar.a());
            }
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            c cVar = c.f17176a;
            cVar.a("DatabaseHelper", "Upgrading DB oldVersion = " + i10 + " newVersion = " + i11);
            for (p7.a aVar : h.this.f17150b) {
                c cVar2 = c.f17176a;
                cVar2.a("DatabaseHelper", "Upgrading table " + aVar.getName());
                aVar.c(sQLiteDatabase, i10, i11);
            }
        }
    }

    private h() {
        f fVar = new f();
        d dVar = new d();
        p7.c cVar = new p7.c();
        p7.b bVar = new p7.b();
        p7.g gVar = new p7.g();
        e eVar = new e();
        g(fVar);
        g(dVar);
        g(cVar);
        g(bVar);
        g(gVar);
        g(eVar);
        this.f17149a.getWritableDatabase();
    }

    public static h f() {
        if (f17148c == null) {
            synchronized (h.class) {
                if (f17148c == null) {
                    f17148c = new h();
                }
            }
        }
        return f17148c;
    }

    private void g(@NonNull p7.a aVar) {
        this.f17150b.add(aVar);
    }

    public void c() {
        c.f17176a.a("DatabaseManager", "removing db");
        i.instance.getApplicationContext().deleteDatabase("lp_infra_tables.db");
        f17148c = null;
    }

    public void d() {
        c.f17176a.a("DatabaseManager", "deleting db");
        for (p7.a b10 : this.f17150b) {
            this.f17149a.getWritableDatabase().delete(b10.b(), (String) null, new String[0]);
        }
        this.f17149a.getWritableDatabase().delete("sqlite_sequence", (String) null, new String[0]);
        this.f17149a.getWritableDatabase().delete("android_metadata", (String) null, new String[0]);
    }

    /* access modifiers changed from: package-private */
    public b e() {
        return this.f17149a;
    }

    public void h() {
        g.d(new a());
    }
}
