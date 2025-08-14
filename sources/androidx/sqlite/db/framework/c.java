package androidx.sqlite.db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import c3.j;
import c3.m;
import c3.n;
import cl.o;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 92\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010*\u001a\u00020%¢\u0006\u0004\b7\u00108J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017JE\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u001d\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J)\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001c0\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\b\u0010$\u001a\u00020\u0006H\u0016J\u000e\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%R\u0014\u0010*\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\u000b8VX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u000b8WX\u0004¢\u0006\u0006\u001a\u0004\b0\u0010,R(\u00106\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000203\u0018\u0001028VX\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006:"}, d2 = {"Landroidx/sqlite/db/framework/c;", "Lc3/j;", "", "sql", "Lc3/n;", "p0", "", "l", "J", "Q", "H", "", "K0", "query", "Landroid/database/Cursor;", "B0", "Lc3/m;", "k", "Landroid/os/CancellationSignal;", "cancellationSignal", "S0", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "x0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "q", "bindArgs", "I", "(Ljava/lang/String;[Ljava/lang/Object;)V", "close", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "d", "a", "Landroid/database/sqlite/SQLiteDatabase;", "delegate", "isOpen", "()Z", "getPath", "()Ljava/lang/String;", "path", "P0", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "n", "()Ljava/util/List;", "attachedDbs", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "b", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public final class c implements j {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f6809b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f6810c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f6811d = new String[0];
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f6812a;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/sqlite/db/framework/c$a;", "", "", "", "CONFLICT_VALUES", "[Ljava/lang/String;", "EMPTY_STRING_ARRAY", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroid/database/sqlite/SQLiteDatabase;", "<anonymous parameter 0>", "Landroid/database/sqlite/SQLiteCursorDriver;", "masterQuery", "", "editTable", "Landroid/database/sqlite/SQLiteQuery;", "sqLiteQuery", "Landroid/database/sqlite/SQLiteCursor;", "a", "(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/sqlite/SQLiteCursor;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements o<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m f6813l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m mVar) {
            super(4);
            this.f6813l = mVar;
        }

        @NotNull
        /* renamed from: a */
        public final SQLiteCursor m(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f6813l.a(new f(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public c(@NotNull SQLiteDatabase sQLiteDatabase) {
        this.f6812a = sQLiteDatabase;
    }

    /* access modifiers changed from: private */
    public static final Cursor g(o oVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) oVar.m(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* access modifiers changed from: private */
    public static final Cursor m(m mVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        mVar.a(new f(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @NotNull
    public Cursor B0(@NotNull String str) {
        return k(new c3.a(str));
    }

    public void H() {
        this.f6812a.setTransactionSuccessful();
    }

    public void I(@NotNull String str, @NotNull Object[] objArr) throws SQLException {
        this.f6812a.execSQL(str, objArr);
    }

    public void J() {
        this.f6812a.beginTransactionNonExclusive();
    }

    public boolean K0() {
        return this.f6812a.inTransaction();
    }

    @RequiresApi
    public boolean P0() {
        return c3.b.d(this.f6812a);
    }

    public void Q() {
        this.f6812a.endTransaction();
    }

    @RequiresApi
    @NotNull
    public Cursor S0(@NotNull m mVar, CancellationSignal cancellationSignal) {
        return c3.b.e(this.f6812a, mVar.b(), f6811d, (String) null, cancellationSignal, new a(mVar));
    }

    public void close() throws IOException {
        this.f6812a.close();
    }

    public final boolean d(@NotNull SQLiteDatabase sQLiteDatabase) {
        return Intrinsics.a(this.f6812a, sQLiteDatabase);
    }

    public String getPath() {
        return this.f6812a.getPath();
    }

    public boolean isOpen() {
        return this.f6812a.isOpen();
    }

    @NotNull
    public Cursor k(@NotNull m mVar) {
        return this.f6812a.rawQueryWithFactory(new b(new b(mVar)), mVar.b(), f6811d, (String) null);
    }

    public void l() {
        this.f6812a.beginTransaction();
    }

    public List<Pair<String, String>> n() {
        return this.f6812a.getAttachedDbs();
    }

    @NotNull
    public n p0(@NotNull String str) {
        return new g(this.f6812a.compileStatement(str));
    }

    public void q(@NotNull String str) throws SQLException {
        this.f6812a.execSQL(str);
    }

    public int x0(@NotNull String str, int i10, @NotNull ContentValues contentValues, String str2, Object[] objArr) {
        boolean z10;
        int i11;
        String str3;
        int i12 = 0;
        if (contentValues.size() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int size = contentValues.size();
            if (objArr == null) {
                i11 = size;
            } else {
                i11 = objArr.length + size;
            }
            Object[] objArr2 = new Object[i11];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("UPDATE ");
            sb2.append(f6810c[i10]);
            sb2.append(str);
            sb2.append(" SET ");
            for (String next : contentValues.keySet()) {
                if (i12 > 0) {
                    str3 = ",";
                } else {
                    str3 = "";
                }
                sb2.append(str3);
                sb2.append(next);
                objArr2[i12] = contentValues.get(next);
                sb2.append("=?");
                i12++;
            }
            if (objArr != null) {
                for (int i13 = size; i13 < i11; i13++) {
                    objArr2[i13] = objArr[i13 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(" WHERE ");
                sb2.append(str2);
            }
            n p02 = p0(sb2.toString());
            c3.a.f8494c.b(p02, objArr2);
            return p02.v();
        }
        throw new IllegalArgumentException("Empty values".toString());
    }
}
