package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class b implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f10703a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogEventDropped.Reason f10704b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f10705c;

    public /* synthetic */ b(String str, LogEventDropped.Reason reason, long j10) {
        this.f10703a = str;
        this.f10704b = reason;
        this.f10705c = j10;
    }

    public final Object apply(Object obj) {
        return SQLiteEventStore.lambda$recordLogEventDropped$18(this.f10703a, this.f10704b, this.f10705c, (SQLiteDatabase) obj);
    }
}
