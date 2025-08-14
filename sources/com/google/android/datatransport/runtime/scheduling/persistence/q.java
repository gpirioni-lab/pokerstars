package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class q implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10723a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f10724b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f10725c;

    public /* synthetic */ q(SQLiteEventStore sQLiteEventStore, String str, String str2) {
        this.f10723a = sQLiteEventStore;
        this.f10724b = str;
        this.f10725c = str2;
    }

    public final Object apply(Object obj) {
        return this.f10723a.lambda$recordFailure$4(this.f10724b, this.f10725c, (SQLiteDatabase) obj);
    }
}
