package bj;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bj.e;
import bj.g;
import bj.k;
import bj.n;
import cj.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lo.d;

class f implements e.a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f29270a;

    /* renamed from: b  reason: collision with root package name */
    private final List<i> f29271b = new ArrayList(3);

    /* renamed from: c  reason: collision with root package name */
    private TextView.BufferType f29272c = TextView.BufferType.SPANNABLE;

    /* renamed from: d  reason: collision with root package name */
    private e.b f29273d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f29274e = true;

    f(@NonNull Context context) {
        this.f29270a = context;
    }

    @NonNull
    private static List<i> b(@NonNull List<i> list) {
        return new p(list).e();
    }

    @NonNull
    public e.a a(@NonNull i iVar) {
        this.f29271b.add(iVar);
        return this;
    }

    @NonNull
    public e build() {
        if (!this.f29271b.isEmpty()) {
            List<i> b10 = b(this.f29271b);
            d.b bVar = new d.b();
            c.a i10 = c.i(this.f29270a);
            g.b bVar2 = new g.b();
            n.a aVar = new n.a();
            k.a aVar2 = new k.a();
            for (i next : b10) {
                next.configureParser(bVar);
                next.configureTheme(i10);
                next.configureConfiguration(bVar2);
                next.configureVisitor(aVar);
                next.configureSpansFactory(aVar2);
            }
            g h10 = bVar2.h(i10.z(), aVar2.build());
            return new h(this.f29272c, this.f29273d, bVar.f(), m.b(aVar, h10), h10, Collections.unmodifiableList(b10), this.f29274e);
        }
        throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
    }
}
