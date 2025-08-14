package n8;

import java.util.HashMap;
import java.util.List;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private String f18763a;

    /* renamed from: b  reason: collision with root package name */
    private int f18764b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f18765c;

    /* renamed from: d  reason: collision with root package name */
    private HashMap<String, String> f18766d = new HashMap<>();

    public i(String str, int i10, List<String> list) {
        this.f18763a = str;
        this.f18764b = i10;
        this.f18765c = list;
    }

    public void a(String str, String str2) {
        this.f18766d.put(str, str2);
    }

    public List<String> b() {
        return this.f18765c;
    }

    public HashMap<String, String> c() {
        return this.f18766d;
    }

    public String d() {
        return this.f18763a;
    }
}
