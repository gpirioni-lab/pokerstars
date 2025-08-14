package u5;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final j f15481a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final j f15482b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static final j f15483c = new c();

    /* renamed from: d  reason: collision with root package name */
    public static final j f15484d = new d();

    /* renamed from: e  reason: collision with root package name */
    public static final j f15485e = new e();

    class a extends j {
        a() {
        }

        public boolean a() {
            return true;
        }

        public boolean b() {
            return true;
        }

        public boolean c(r5.a aVar) {
            return aVar == r5.a.REMOTE;
        }

        public boolean d(boolean z10, r5.a aVar, r5.c cVar) {
            return (aVar == r5.a.RESOURCE_DISK_CACHE || aVar == r5.a.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends j {
        b() {
        }

        public boolean a() {
            return false;
        }

        public boolean b() {
            return false;
        }

        public boolean c(r5.a aVar) {
            return false;
        }

        public boolean d(boolean z10, r5.a aVar, r5.c cVar) {
            return false;
        }
    }

    class c extends j {
        c() {
        }

        public boolean a() {
            return true;
        }

        public boolean b() {
            return false;
        }

        public boolean c(r5.a aVar) {
            return (aVar == r5.a.DATA_DISK_CACHE || aVar == r5.a.MEMORY_CACHE) ? false : true;
        }

        public boolean d(boolean z10, r5.a aVar, r5.c cVar) {
            return false;
        }
    }

    class d extends j {
        d() {
        }

        public boolean a() {
            return false;
        }

        public boolean b() {
            return true;
        }

        public boolean c(r5.a aVar) {
            return false;
        }

        public boolean d(boolean z10, r5.a aVar, r5.c cVar) {
            return (aVar == r5.a.RESOURCE_DISK_CACHE || aVar == r5.a.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends j {
        e() {
        }

        public boolean a() {
            return true;
        }

        public boolean b() {
            return true;
        }

        public boolean c(r5.a aVar) {
            return aVar == r5.a.REMOTE;
        }

        public boolean d(boolean z10, r5.a aVar, r5.c cVar) {
            return ((z10 && aVar == r5.a.DATA_DISK_CACHE) || aVar == r5.a.LOCAL) && cVar == r5.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(r5.a aVar);

    public abstract boolean d(boolean z10, r5.a aVar, r5.c cVar);
}
