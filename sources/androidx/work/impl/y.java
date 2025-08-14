package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import c3.k;

public final /* synthetic */ class y implements k.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f7717a;

    public /* synthetic */ y(Context context) {
        this.f7717a = context;
    }

    public final k create(k.b bVar) {
        return WorkDatabase.a.c(this.f7717a, bVar);
    }
}
