package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class b0 implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EventInternal f10707b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10708c;

    public /* synthetic */ b0(SQLiteEventStore sQLiteEventStore, EventInternal eventInternal, TransportContext transportContext) {
        this.f10706a = sQLiteEventStore;
        this.f10707b = eventInternal;
        this.f10708c = transportContext;
    }

    public final Object apply(Object obj) {
        return this.f10706a.lambda$persist$1(this.f10707b, this.f10708c, (SQLiteDatabase) obj);
    }
}
