package androidx.core.text;

import java.util.Locale;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final i f4638a = new e((c) null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final i f4639b = new e((c) null, true);

    /* renamed from: c  reason: collision with root package name */
    public static final i f4640c;

    /* renamed from: d  reason: collision with root package name */
    public static final i f4641d;

    /* renamed from: e  reason: collision with root package name */
    public static final i f4642e = new e(a.f4644b, false);

    /* renamed from: f  reason: collision with root package name */
    public static final i f4643f = f.f4649b;

    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f4644b = new a(true);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f4645a;

        private a(boolean z10) {
            this.f4645a = z10;
        }

        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int a10 = j.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (a10 != 0) {
                    if (a10 != 1) {
                        continue;
                        i10++;
                    } else if (!this.f4645a) {
                        return 1;
                    }
                } else if (this.f4645a) {
                    return 0;
                }
                z10 = true;
                i10++;
            }
            if (z10) {
                return this.f4645a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f4646a = new b();

        private b() {
        }

        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int i13 = 2;
            while (i10 < i12 && i13 == 2) {
                i13 = j.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return i13;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    private static abstract class d implements i {

        /* renamed from: a  reason: collision with root package name */
        private final c f4647a;

        d(c cVar) {
            this.f4647a = cVar;
        }

        private boolean b(CharSequence charSequence, int i10, int i11) {
            int a10 = this.f4647a.a(charSequence, i10, i11);
            if (a10 == 0) {
                return true;
            }
            if (a10 != 1) {
                return a();
            }
            return false;
        }

        /* access modifiers changed from: protected */
        public abstract boolean a();

        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            } else if (this.f4647a == null) {
                return a();
            } else {
                return b(charSequence, i10, i11);
            }
        }
    }

    private static class e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4648b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f4648b = z10;
        }

        /* access modifiers changed from: protected */
        public boolean a() {
            return this.f4648b;
        }
    }

    private static class f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final f f4649b = new f();

        f() {
            super((c) null);
        }

        /* access modifiers changed from: protected */
        public boolean a() {
            return k.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f4646a;
        f4640c = new e(bVar, false);
        f4641d = new e(bVar, true);
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
