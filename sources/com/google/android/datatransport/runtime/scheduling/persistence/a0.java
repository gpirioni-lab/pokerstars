package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class a0 implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10702b;

    public /* synthetic */ a0(SQLiteEventStore sQLiteEventStore, TransportContext transportContext) {
        this.f10701a = sQLiteEventStore;
        this.f10702b = transportContext;
    }

    public final Object apply(Object obj) {
        return this.f10701a.lambda$hasPendingEventsFor$6(this.f10702b, (SQLiteDatabase) obj);
    }
}
