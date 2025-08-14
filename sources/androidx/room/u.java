package androidx.room;

import androidx.room.t;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f6759a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f6760b;

    public /* synthetic */ u(t tVar, String[] strArr) {
        this.f6759a = tVar;
        this.f6760b = strArr;
    }

    public final void run() {
        t.b.g(this.f6759a, this.f6760b);
    }
}
