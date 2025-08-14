package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.i;
import com.google.android.play.integrity.internal.k;
import com.google.firebase.messaging.Constants;

final class s extends i {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ t f17570a;

    /* renamed from: b  reason: collision with root package name */
    private final k f17571b = new k("OnRequestIntegrityTokenCallback");

    /* renamed from: c  reason: collision with root package name */
    private final TaskCompletionSource f17572c;

    s(t tVar, TaskCompletionSource taskCompletionSource) {
        this.f17570a = tVar;
        this.f17572c = taskCompletionSource;
    }

    public final void b(Bundle bundle) {
        this.f17570a.f17573a.r(this.f17572c);
        this.f17571b.d("onRequestIntegrityToken", new Object[0]);
        int i10 = bundle.getInt(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        if (i10 != 0) {
            this.f17572c.trySetException(new IntegrityServiceException(i10, (Throwable) null));
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f17572c.trySetException(new IntegrityServiceException(-100, (Throwable) null));
            return;
        }
        TaskCompletionSource taskCompletionSource = this.f17572c;
        d dVar = new d();
        dVar.a(string);
        taskCompletionSource.trySetResult(dVar.b());
    }
}
