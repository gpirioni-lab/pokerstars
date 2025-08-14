package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.Map;

public final /* synthetic */ class v implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10728a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f10729b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f10730c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClientMetrics.Builder f10731d;

    public /* synthetic */ v(SQLiteEventStore sQLiteEventStore, String str, Map map, ClientMetrics.Builder builder) {
        this.f10728a = sQLiteEventStore;
        this.f10729b = str;
        this.f10730c = map;
        this.f10731d = builder;
    }

    public final Object apply(Object obj) {
        return this.f10728a.lambda$loadClientMetrics$20(this.f10729b, this.f10730c, this.f10731d, (SQLiteDatabase) obj);
    }
}
