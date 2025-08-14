package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.l;
import com.google.android.play.integrity.internal.w;

final class r extends l {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f17565a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Long f17566b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f17567c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f17568d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ t f17569e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    r(t tVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l10, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f17569e = tVar;
        this.f17565a = bArr;
        this.f17566b = l10;
        this.f17567c = taskCompletionSource2;
        this.f17568d = integrityTokenRequest;
    }

    public final void a(Exception exc) {
        if (exc instanceof w) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.integrity.internal.h] */
    /* access modifiers changed from: protected */
    public final void b() {
        try {
            this.f17569e.f17573a.e().c(t.a(this.f17569e, this.f17565a, this.f17566b), new s(this.f17569e, this.f17567c));
        } catch (RemoteException e10) {
            this.f17569e.f17574b.c(e10, "requestIntegrityToken(%s)", this.f17568d);
            this.f17567c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}
