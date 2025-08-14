package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.integrity.internal.e;
import com.google.android.play.integrity.internal.k;
import com.google.android.play.integrity.internal.q;
import com.google.android.play.integrity.internal.v;
import com.google.android.play.integrity.internal.y;
import java.util.ArrayList;

final class t {
    @VisibleForTesting
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    final v f17573a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final k f17574b;

    /* renamed from: c  reason: collision with root package name */
    private final String f17575c;

    t(Context context, k kVar) {
        this.f17575c = context.getPackageName();
        this.f17574b = kVar;
        if (!y.a(context)) {
            kVar.b("Phonesky is not installed.", new Object[0]);
            this.f17573a = null;
            return;
        }
        this.f17573a = new v(context, kVar, "IntegrityService", u.f17576a, q.f17564a, (q) null, (byte[]) null);
    }

    static /* bridge */ /* synthetic */ Bundle a(t tVar, byte[] bArr, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", tVar.f17575c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 1);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        ArrayList<e> arrayList = new ArrayList<>();
        arrayList.add(e.c(3, System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        for (e b10 : arrayList) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("event_type", 3);
            bundle2.putLong("event_timestamp", b10.b());
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList(arrayList2));
        return bundle;
    }

    public final Task b(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f17573a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, (Throwable) null));
        }
        try {
            byte[] decode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long cloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            this.f17574b.d("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f17573a.p(new r(this, taskCompletionSource, decode, cloudProjectNumber, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e10) {
            return Tasks.forException(new IntegrityServiceException(-13, e10));
        }
    }
}
