package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Map;

public final /* synthetic */ class m implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f10697b;

    public /* synthetic */ m(Uploader uploader, Map map) {
        this.f10696a = uploader;
        this.f10697b = map;
    }

    public final Object execute() {
        return this.f10696a.lambda$logAndUpdateState$7(this.f10697b);
    }
}
