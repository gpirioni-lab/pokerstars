package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;

public final /* synthetic */ class b implements TransportScheduleCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReportQueue f17817a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17818b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f17819c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CrashlyticsReportWithSessionId f17820d;

    public /* synthetic */ b(ReportQueue reportQueue, TaskCompletionSource taskCompletionSource, boolean z10, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.f17817a = reportQueue;
        this.f17818b = taskCompletionSource;
        this.f17819c = z10;
        this.f17820d = crashlyticsReportWithSessionId;
    }

    public final void onSchedule(Exception exc) {
        this.f17817a.lambda$sendReport$1(this.f17818b, this.f17819c, this.f17820d, exc);
    }
}
