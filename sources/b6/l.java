package b6;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final l f8153a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final l f8154b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static final l f8155c = new e();

    /* renamed from: d  reason: collision with root package name */
    public static final l f8156d = new c();

    /* renamed from: e  reason: collision with root package name */
    public static final l f8157e;

    /* renamed from: f  reason: collision with root package name */
    public static final l f8158f = new f();

    /* renamed from: g  reason: collision with root package name */
    public static final l f8159g;

    /* renamed from: h  reason: collision with root package name */
    public static final r5.g<l> f8160h;

    /* renamed from: i  reason: collision with root package name */
    static final boolean f8161i = true;

    private static class a extends l {
        a() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        public float b(int i10, int i11, int i12, int i13) {
            int min = Math.min(i11 / i13, i10 / i12);
            if (min == 0) {
                return 1.0f;
            }
            return 1.0f / ((float) Integer.highestOneBit(min));
        }
    }

    private static class b extends l {
        b() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        public float b(int i10, int i11, int i12, int i13) {
            int ceil = (int) Math.ceil((double) Math.max(((float) i11) / ((float) i13), ((float) i10) / ((float) i12)));
            int i14 = 1;
            int max = Math.max(1, Integer.highestOneBit(ceil));
            if (max >= ceil) {
                i14 = 0;
            }
            return 1.0f / ((float) (max << i14));
        }
    }

    private static class c extends l {
        c() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            if (b(i10, i11, i12, i13) == 1.0f) {
                return g.QUALITY;
            }
            return l.f8155c.a(i10, i11, i12, i13);
        }

        public float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, l.f8155c.b(i10, i11, i12, i13));
        }
    }

    private static class d extends l {
        d() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        public float b(int i10, int i11, int i12, int i13) {
            return Math.max(((float) i12) / ((float) i10), ((float) i13) / ((float) i11));
        }
    }

    private static class e extends l {
        e() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            if (l.f8161i) {
                return g.QUALITY;
            }
            return g.MEMORY;
        }

        public float b(int i10, int i11, int i12, int i13) {
            if (l.f8161i) {
                return Math.min(((float) i12) / ((float) i10), ((float) i13) / ((float) i11));
            }
            int max = Math.max(i11 / i13, i10 / i12);
            if (max == 0) {
                return 1.0f;
            }
            return 1.0f / ((float) Integer.highestOneBit(max));
        }
    }

    private static class f extends l {
        f() {
        }

        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        public float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f8157e = dVar;
        f8159g = dVar;
        f8160h = r5.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
