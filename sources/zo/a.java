package zo;

import java.util.TreeMap;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final C0883a f47192a;

    /* renamed from: b  reason: collision with root package name */
    private Exception f47193b;

    /* renamed from: c  reason: collision with root package name */
    private TreeMap<String, String> f47194c = new TreeMap<>();

    /* renamed from: zo.a$a  reason: collision with other inner class name */
    public enum C0883a {
        OPENED,
        CLOSED,
        ERROR,
        FAILED_SERVER_HEARTBEAT
    }

    public a(C0883a aVar) {
        this.f47192a = aVar;
    }

    public Exception a() {
        return this.f47193b;
    }

    public C0883a b() {
        return this.f47192a;
    }

    public void c(TreeMap<String, String> treeMap) {
        this.f47194c = treeMap;
    }

    public a(C0883a aVar, Exception exc) {
        this.f47192a = aVar;
        this.f47193b = exc;
    }
}
