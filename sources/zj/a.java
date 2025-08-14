package zj;

import java.util.Comparator;
import java.util.concurrent.Callable;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    static final xj.e<Object, Object> f40982a = new g();

    /* renamed from: b  reason: collision with root package name */
    public static final Runnable f40983b = new d();

    /* renamed from: c  reason: collision with root package name */
    public static final xj.a f40984c = new C0725a();

    /* renamed from: d  reason: collision with root package name */
    static final xj.d<Object> f40985d = new b();

    /* renamed from: e  reason: collision with root package name */
    public static final xj.d<Throwable> f40986e = new e();

    /* renamed from: f  reason: collision with root package name */
    public static final xj.d<Throwable> f40987f = new l();

    /* renamed from: g  reason: collision with root package name */
    public static final xj.f f40988g = new c();

    /* renamed from: h  reason: collision with root package name */
    static final xj.g<Object> f40989h = new m();

    /* renamed from: i  reason: collision with root package name */
    static final xj.g<Object> f40990i = new f();

    /* renamed from: j  reason: collision with root package name */
    static final Callable<Object> f40991j = new k();

    /* renamed from: k  reason: collision with root package name */
    static final Comparator<Object> f40992k = new j();

    /* renamed from: l  reason: collision with root package name */
    public static final xj.d<to.c> f40993l = new i();

    /* renamed from: zj.a$a  reason: collision with other inner class name */
    static final class C0725a implements xj.a {
        C0725a() {
        }

        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class b implements xj.d<Object> {
        b() {
        }

        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class c implements xj.f {
        c() {
        }
    }

    static final class d implements Runnable {
        d() {
        }

        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    static final class e implements xj.d<Throwable> {
        e() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) {
            nk.a.p(th2);
        }
    }

    static final class f implements xj.g<Object> {
        f() {
        }

        public boolean test(Object obj) {
            return false;
        }
    }

    static final class g implements xj.e<Object, Object> {
        g() {
        }

        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    static final class h<T, U> implements Callable<U>, xj.e<T, U> {

        /* renamed from: a  reason: collision with root package name */
        final U f40994a;

        h(U u10) {
            this.f40994a = u10;
        }

        public U apply(T t10) throws Exception {
            return this.f40994a;
        }

        public U call() throws Exception {
            return this.f40994a;
        }
    }

    static final class i implements xj.d<to.c> {
        i() {
        }

        /* renamed from: a */
        public void accept(to.c cVar) throws Exception {
            cVar.request(Long.MAX_VALUE);
        }
    }

    static final class j implements Comparator<Object> {
        j() {
        }

        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class k implements Callable<Object> {
        k() {
        }

        public Object call() {
            return null;
        }
    }

    static final class l implements xj.d<Throwable> {
        l() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) {
            nk.a.p(new vj.d(th2));
        }
    }

    static final class m implements xj.g<Object> {
        m() {
        }

        public boolean test(Object obj) {
            return true;
        }
    }

    public static <T> xj.g<T> a() {
        return f40989h;
    }

    public static <T> xj.d<T> b() {
        return f40985d;
    }

    public static <T> xj.e<T, T> c() {
        return f40982a;
    }

    public static <T> Callable<T> d(T t10) {
        return new h(t10);
    }
}
