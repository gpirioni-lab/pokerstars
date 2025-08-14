package ho;

import java.util.List;
import java.util.Map;
import ko.p;
import lo.b;
import no.a;

public class m implements b {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f41885a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, p> f41886b;

    public m(List<a> list, Map<String, p> map) {
        this.f41885a = list;
        this.f41886b = map;
    }

    public p a(String str) {
        return this.f41886b.get(str);
    }

    public List<a> b() {
        return this.f41885a;
    }
}
