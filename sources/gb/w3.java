package gb;

import gb.v3;
import java.util.HashMap;
import java.util.Map;
import u7.c;

public class w3 {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, v3> f25951a = new HashMap();

    public void a(String str, v3 v3Var) {
        c cVar = c.f17176a;
        cVar.a("FormsManager", "form add with id: " + str + " map size: " + this.f25951a.size());
        Map<String, v3> map = this.f25951a;
        if (map != null) {
            map.put(str, v3Var);
        }
    }

    public v3 b(String str) {
        c cVar = c.f17176a;
        cVar.a("FormsManager", "form get with id: " + str + " map size: " + this.f25951a.size());
        Map<String, v3> map = this.f25951a;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f25951a.get(str);
    }

    public void c(String str, String str2) {
        Map<String, v3> map = this.f25951a;
        if (map == null || !map.containsKey(str)) {
            c cVar = c.f17176a;
            cVar.a("FormsManager", "form with id: " + str + " could not be found in map ");
        } else {
            v3 v3Var = this.f25951a.get(str);
            v3Var.n(str2);
            v3Var.l(v3.a.SUBMITTED);
        }
        c cVar2 = c.f17176a;
        cVar2.a("FormsManager", "form update2 with id: " + str + " map size: " + this.f25951a.size());
    }

    public void d(String str, String str2, String str3) {
        Map<String, v3> map = this.f25951a;
        if (map == null || !map.containsKey(str)) {
            c cVar = c.f17176a;
            cVar.a("FormsManager", "form with id: " + str + " could not be found in map ");
        } else {
            v3 v3Var = this.f25951a.get(str);
            v3Var.m(str2);
            v3Var.o(str3);
        }
        c cVar2 = c.f17176a;
        cVar2.a("FormsManager", "form update1 with id: " + str + " map size: " + this.f25951a.size());
    }
}
