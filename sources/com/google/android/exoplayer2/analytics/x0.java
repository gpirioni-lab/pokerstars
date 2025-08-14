package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;
import java.io.IOException;

public final /* synthetic */ class x0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16581a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16582b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16583c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ IOException f16584d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f16585e;

    public /* synthetic */ x0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z10) {
        this.f16581a = eventTime;
        this.f16582b = loadEventInfo;
        this.f16583c = mediaLoadData;
        this.f16584d = iOException;
        this.f16585e = z10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadError(this.f16581a, this.f16582b, this.f16583c, this.f16584d, this.f16585e);
    }
}
