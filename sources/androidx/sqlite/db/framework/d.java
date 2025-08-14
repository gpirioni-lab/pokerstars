package androidx.sqlite.db.framework;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import c3.k;

public final /* synthetic */ class d implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f6814a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameworkSQLiteOpenHelper.b f6815b;

    public /* synthetic */ d(k.a aVar, FrameworkSQLiteOpenHelper.b bVar) {
        this.f6814a = aVar;
        this.f6815b = bVar;
    }

    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        FrameworkSQLiteOpenHelper.OpenHelper._init_$lambda$0(this.f6814a, this.f6815b, sQLiteDatabase);
    }
}
