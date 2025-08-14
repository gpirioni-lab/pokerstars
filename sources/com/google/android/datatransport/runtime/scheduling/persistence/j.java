package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class j implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10717a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f10718b;

    public /* synthetic */ j(SQLiteEventStore sQLiteEventStore, long j10) {
        this.f10717a = sQLiteEventStore;
        this.f10718b = j10;
    }

    public final Object apply(Object obj) {
        return this.f10717a.lambda$cleanUp$12(this.f10718b, (SQLiteDatabase) obj);
    }
}
