package s9;

import android.util.LruCache;
import u7.c;

public class y {

    /* renamed from: b  reason: collision with root package name */
    private static y f27968b;

    /* renamed from: a  reason: collision with root package name */
    private LruCache<String, l0> f27969a = new LruCache<>(10);

    private y() {
    }

    public static y b() {
        if (f27968b == null) {
            f27968b = new y();
        }
        return f27968b;
    }

    public void a(l0 l0Var) {
        if (l0Var != null) {
            String b10 = l0Var.b();
            if (c(b10) == null) {
                c cVar = c.f17176a;
                cVar.a("LinkPreviewLruCache", "cache -- : ADD Key: " + b10 + " in total: " + this.f27969a.size());
                this.f27969a.put(b10, l0Var);
            }
        }
    }

    public l0 c(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        if (this.f27969a.get(lowerCase) != null) {
            c cVar = c.f17176a;
            cVar.a("LinkPreviewLruCache", "cache -- : GET found: " + lowerCase + " hit count: " + this.f27969a.hitCount());
        }
        return this.f27969a.get(lowerCase);
    }
}
