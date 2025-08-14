package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.List;

public final /* synthetic */ class i implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10714a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f10715b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10716c;

    public /* synthetic */ i(SQLiteEventStore sQLiteEventStore, List list, TransportContext transportContext) {
        this.f10714a = sQLiteEventStore;
        this.f10715b = list;
        this.f10716c = transportContext;
    }

    public final Object apply(Object obj) {
        return this.f10714a.lambda$loadEvents$14(this.f10715b, this.f10716c, (Cursor) obj);
    }
}
