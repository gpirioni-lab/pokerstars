package com.urbanairship.remotedata;

import com.urbanairship.app.SimpleApplicationListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/urbanairship/remotedata/RemoteData$applicationListener$1", "Lcom/urbanairship/app/SimpleApplicationListener;", "onForeground", "", "time", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RemoteData$applicationListener$1 extends SimpleApplicationListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ RemoteData f37913a;

    RemoteData$applicationListener$1(RemoteData remoteData) {
        this.f37913a = remoteData;
    }

    public void onForeground(long j10) {
        long currentTimeMillis = this.f37913a.f37860n.currentTimeMillis();
        if (currentTimeMillis >= this.f37913a.f37862p + this.f37913a.getForegroundRefreshInterval()) {
            this.f37913a.n();
            this.f37913a.i();
            this.f37913a.f37862p = currentTimeMillis;
        }
    }
}
