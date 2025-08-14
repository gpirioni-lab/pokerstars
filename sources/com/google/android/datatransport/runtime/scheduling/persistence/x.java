package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.Map;

public final /* synthetic */ class x implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f10733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f10734b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientMetrics.Builder f10735c;

    public /* synthetic */ x(SQLiteEventStore sQLiteEventStore, Map map, ClientMetrics.Builder builder) {
        this.f10733a = sQLiteEventStore;
        this.f10734b = map;
        this.f10735c = builder;
    }

    public final Object apply(Object obj) {
        return this.f10733a.lambda$loadClientMetrics$19(this.f10734b, this.f10735c, (Cursor) obj);
    }
}
