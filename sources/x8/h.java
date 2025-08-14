package x8;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import u7.c;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<Long, a> f18895a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private c f18896b = null;

    private a a(String str) {
        c cVar = this.f18896b;
        if (cVar == null) {
            return null;
        }
        return cVar.a(str);
    }

    public a b(String str, long j10) {
        a aVar = this.f18895a.get(Long.valueOf(j10));
        if (aVar == null) {
            c cVar = c.f17176a;
            cVar.a("FLOW_RESPONSES_ResponseMap", "Getting general response for message type :" + str);
            return a(str);
        }
        c cVar2 = c.f17176a;
        cVar2.a("FLOW_RESPONSES_ResponseMap", "Found response in map :" + str + " requestId = " + j10);
        return aVar;
    }

    public void c(long j10) {
        if (this.f18895a.containsKey(Long.valueOf(j10))) {
            this.f18895a.remove(Long.valueOf(j10));
            c cVar = c.f17176a;
            cVar.a("ResponseMap", "onRequestHandled: " + j10 + ", removing it from map. map = " + cVar.m(Arrays.toString(this.f18895a.keySet().toArray())));
            return;
        }
        c cVar2 = c.f17176a;
        cVar2.p("ResponseMap", "onRequestHandled NOT IN MAP! " + j10 + ", map = " + cVar2.m(Arrays.toString(this.f18895a.keySet().toArray())));
    }

    public void d() {
        c cVar = c.f17176a;
        cVar.a("ResponseMap", "onSocketClosed: sending event to all waiting requests. map = " + cVar.m(Arrays.toString(this.f18895a.keySet().toArray())));
        for (a e10 : this.f18895a.values()) {
            e10.e();
        }
        this.f18895a.clear();
    }

    public void e(c cVar) {
        this.f18896b = cVar;
    }

    public void f(long j10, a aVar) {
        this.f18895a.remove(Long.valueOf(j10));
        this.f18895a.put(Long.valueOf(j10), aVar);
    }

    public void g() {
        d();
        this.f18895a.clear();
    }
}
