package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.provider.f;
import androidx.core.provider.g;

class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final g.c f4560a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4561b;

    /* renamed from: androidx.core.provider.a$a  reason: collision with other inner class name */
    class C0046a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.c f4562a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f4563b;

        C0046a(g.c cVar, Typeface typeface) {
            this.f4562a = cVar;
            this.f4563b = typeface;
        }

        public void run() {
            this.f4562a.b(this.f4563b);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.c f4565a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4566b;

        b(g.c cVar, int i10) {
            this.f4565a = cVar;
            this.f4566b = i10;
        }

        public void run() {
            this.f4565a.a(this.f4566b);
        }
    }

    a(@NonNull g.c cVar, @NonNull Handler handler) {
        this.f4560a = cVar;
        this.f4561b = handler;
    }

    private void a(int i10) {
        this.f4561b.post(new b(this.f4560a, i10));
    }

    private void c(@NonNull Typeface typeface) {
        this.f4561b.post(new C0046a(this.f4560a, typeface));
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull f.e eVar) {
        if (eVar.a()) {
            c(eVar.f4589a);
        } else {
            a(eVar.f4590b);
        }
    }
}
