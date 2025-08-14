package n3;

import androidx.annotation.NonNull;
import androidx.work.p;
import androidx.work.w;
import java.util.HashMap;
import java.util.Map;

public class a {

    /* renamed from: d  reason: collision with root package name */
    static final String f12623d = p.i("DelayedWorkTracker");

    /* renamed from: a  reason: collision with root package name */
    final b f12624a;

    /* renamed from: b  reason: collision with root package name */
    private final w f12625b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Runnable> f12626c = new HashMap();

    /* renamed from: n3.a$a  reason: collision with other inner class name */
    class C0170a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.model.a f12627a;

        C0170a(androidx.work.impl.model.a aVar) {
            this.f12627a = aVar;
        }

        public void run() {
            p e10 = p.e();
            String str = a.f12623d;
            e10.a(str, "Scheduling work " + this.f12627a.f7609a);
            a.this.f12624a.c(this.f12627a);
        }
    }

    public a(@NonNull b bVar, @NonNull w wVar) {
        this.f12624a = bVar;
        this.f12625b = wVar;
    }

    public void a(@NonNull androidx.work.impl.model.a aVar) {
        Runnable remove = this.f12626c.remove(aVar.f7609a);
        if (remove != null) {
            this.f12625b.a(remove);
        }
        C0170a aVar2 = new C0170a(aVar);
        this.f12626c.put(aVar.f7609a, aVar2);
        long currentTimeMillis = System.currentTimeMillis();
        this.f12625b.b(aVar.c() - currentTimeMillis, aVar2);
    }

    public void b(@NonNull String str) {
        Runnable remove = this.f12626c.remove(str);
        if (remove != null) {
            this.f12625b.a(remove);
        }
    }
}
