package com.urbanairship.db;

import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c3.j;
import c3.k;
import java.io.File;

public class RetryingSQLiteOpenHelper implements k {

    /* renamed from: a  reason: collision with root package name */
    private final Object f37229a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final k f37230b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f37231c;

    public static class Factory implements k.c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final k.c f37232a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f37233b;

        public Factory(@NonNull k.c cVar, boolean z10) {
            this.f37232a = cVar;
            this.f37233b = z10;
        }

        @NonNull
        public k create(@NonNull k.b bVar) {
            return new RetryingSQLiteOpenHelper(this.f37232a.create(bVar), this.f37233b);
        }
    }

    public RetryingSQLiteOpenHelper(@NonNull k kVar, boolean z10) {
        this.f37230b = kVar;
        this.f37231c = z10;
    }

    private j a(boolean z10) {
        if (z10) {
            return this.f37230b.getWritableDatabase();
        }
        return this.f37230b.getReadableDatabase();
    }

    private j b(boolean z10) {
        File parentFile;
        synchronized (this.f37229a) {
            String databaseName = getDatabaseName();
            if (!(databaseName == null || (parentFile = new File(getDatabaseName()).getParentFile()) == null || parentFile.exists())) {
                parentFile.mkdirs();
            }
            int i10 = 0;
            while (i10 < 4) {
                try {
                    j a10 = a(z10);
                    return a10;
                } catch (Exception e10) {
                    g();
                    if (databaseName == null || !this.f37231c) {
                        throw new RuntimeException(e10);
                    }
                    if (d(e10) != null) {
                        m();
                    }
                    return a(z10);
                } catch (Exception unused) {
                    g();
                    SystemClock.sleep(350);
                    i10++;
                }
            }
            j a11 = a(z10);
            return a11;
        }
    }

    private static SQLiteException d(Exception exc) {
        if (exc.getCause() instanceof SQLiteCantOpenDatabaseException) {
            return (SQLiteCantOpenDatabaseException) exc.getCause();
        }
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            return (SQLiteCantOpenDatabaseException) exc;
        }
        if (exc.getCause() instanceof SQLiteDatabaseLockedException) {
            return (SQLiteDatabaseLockedException) exc.getCause();
        }
        if (exc instanceof SQLiteDatabaseLockedException) {
            return (SQLiteDatabaseLockedException) exc;
        }
        return null;
    }

    private void g() {
        try {
            close();
        } catch (Exception unused) {
        }
    }

    private void m() {
        String databaseName = getDatabaseName();
        if (databaseName != null) {
            try {
                new File(databaseName).delete();
            } catch (Exception unused) {
            }
        }
    }

    public void close() {
        this.f37230b.close();
    }

    @Nullable
    public String getDatabaseName() {
        return this.f37230b.getDatabaseName();
    }

    @NonNull
    public j getReadableDatabase() {
        j b10;
        synchronized (this.f37229a) {
            b10 = b(false);
        }
        return b10;
    }

    @NonNull
    public j getWritableDatabase() {
        j b10;
        synchronized (this.f37229a) {
            b10 = b(true);
        }
        return b10;
    }

    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f37230b.setWriteAheadLoggingEnabled(z10);
    }
}
