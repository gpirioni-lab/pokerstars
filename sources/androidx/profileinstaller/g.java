package androidx.profileinstaller;

import androidx.profileinstaller.h;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f6132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6133b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f6134c;

    public /* synthetic */ g(h.c cVar, int i10, Object obj) {
        this.f6132a = cVar;
        this.f6133b = i10;
        this.f6134c = obj;
    }

    public final void run() {
        this.f6132a.a(this.f6133b, this.f6134c);
    }
}
