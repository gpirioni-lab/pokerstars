package km;

import im.c;
import im.j;
import im.k;
import im.x;
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import org.jetbrains.annotations.NotNull;

public class b {
    public static final C0777b A;
    public static final C0777b B;
    public static final C0777b C;
    public static final C0777b D;
    public static final C0777b E;
    public static final C0777b F;
    public static final C0777b G;
    public static final C0777b H;
    public static final C0777b I;
    public static final C0777b J;
    public static final C0777b K;
    public static final C0777b L;
    public static final C0777b M;
    public static final C0777b N;
    public static final C0777b O = d.c();

    /* renamed from: a  reason: collision with root package name */
    public static final C0777b f42485a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0777b f42486b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0777b f42487c;

    /* renamed from: d  reason: collision with root package name */
    public static final d<x> f42488d;

    /* renamed from: e  reason: collision with root package name */
    public static final d<k> f42489e;

    /* renamed from: f  reason: collision with root package name */
    public static final d<c.C0766c> f42490f;

    /* renamed from: g  reason: collision with root package name */
    public static final C0777b f42491g;

    /* renamed from: h  reason: collision with root package name */
    public static final C0777b f42492h;

    /* renamed from: i  reason: collision with root package name */
    public static final C0777b f42493i;

    /* renamed from: j  reason: collision with root package name */
    public static final C0777b f42494j;

    /* renamed from: k  reason: collision with root package name */
    public static final C0777b f42495k;

    /* renamed from: l  reason: collision with root package name */
    public static final C0777b f42496l;

    /* renamed from: m  reason: collision with root package name */
    public static final C0777b f42497m;

    /* renamed from: n  reason: collision with root package name */
    public static final C0777b f42498n;

    /* renamed from: o  reason: collision with root package name */
    public static final d<j> f42499o;

    /* renamed from: p  reason: collision with root package name */
    public static final C0777b f42500p;

    /* renamed from: q  reason: collision with root package name */
    public static final C0777b f42501q;

    /* renamed from: r  reason: collision with root package name */
    public static final C0777b f42502r;

    /* renamed from: s  reason: collision with root package name */
    public static final C0777b f42503s;

    /* renamed from: t  reason: collision with root package name */
    public static final C0777b f42504t;

    /* renamed from: u  reason: collision with root package name */
    public static final C0777b f42505u;

    /* renamed from: v  reason: collision with root package name */
    public static final C0777b f42506v;

    /* renamed from: w  reason: collision with root package name */
    public static final C0777b f42507w;

    /* renamed from: x  reason: collision with root package name */
    public static final C0777b f42508x;

    /* renamed from: y  reason: collision with root package name */
    public static final C0777b f42509y;

    /* renamed from: z  reason: collision with root package name */
    public static final C0777b f42510z;

    /* renamed from: km.b$b  reason: collision with other inner class name */
    public static class C0777b extends d<Boolean> {
        public C0777b(int i10) {
            super(i10, 1);
        }

        private static /* synthetic */ void f(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", new Object[]{"kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"}));
        }

        @NotNull
        /* renamed from: g */
        public Boolean d(int i10) {
            boolean z10 = true;
            if ((i10 & (1 << this.f42512a)) == 0) {
                z10 = false;
            }
            Boolean valueOf = Boolean.valueOf(z10);
            if (valueOf == null) {
                f(0);
            }
            return valueOf;
        }

        /* renamed from: h */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f42512a;
            }
            return 0;
        }
    }

    private static class c<E extends j.a> extends d<E> {

        /* renamed from: c  reason: collision with root package name */
        private final E[] f42511c;

        public c(int i10, E[] eArr) {
            super(i10, g(eArr));
            this.f42511c = eArr;
        }

        private static /* synthetic */ void f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"}));
        }

        private static <E> int g(@NotNull E[] eArr) {
            if (eArr == null) {
                f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        /* renamed from: h */
        public E d(int i10) {
            int i11 = this.f42512a;
            int i12 = (i10 & (((1 << this.f42513b) - 1) << i11)) >> i11;
            for (E e10 : this.f42511c) {
                if (e10.getNumber() == i12) {
                    return e10;
                }
            }
            return null;
        }

        /* renamed from: i */
        public int e(E e10) {
            return e10.getNumber() << this.f42512a;
        }
    }

    public static abstract class d<E> {

        /* renamed from: a  reason: collision with root package name */
        public final int f42512a;

        /* renamed from: b  reason: collision with root package name */
        public final int f42513b;

        public static <E extends j.a> d<E> a(d<?> dVar, E[] eArr) {
            return new c(dVar.f42512a + dVar.f42513b, eArr);
        }

        public static C0777b b(d<?> dVar) {
            return new C0777b(dVar.f42512a + dVar.f42513b);
        }

        public static C0777b c() {
            return new C0777b(0);
        }

        public abstract E d(int i10);

        public abstract int e(E e10);

        private d(int i10, int i11) {
            this.f42512a = i10;
            this.f42513b = i11;
        }
    }

    static {
        C0777b c10 = d.c();
        f42485a = c10;
        f42486b = d.b(c10);
        C0777b c11 = d.c();
        f42487c = c11;
        d<x> a10 = d.a(c11, x.values());
        f42488d = a10;
        d<k> a11 = d.a(a10, k.values());
        f42489e = a11;
        d<c.C0766c> a12 = d.a(a11, c.C0766c.values());
        f42490f = a12;
        C0777b b10 = d.b(a12);
        f42491g = b10;
        C0777b b11 = d.b(b10);
        f42492h = b11;
        C0777b b12 = d.b(b11);
        f42493i = b12;
        C0777b b13 = d.b(b12);
        f42494j = b13;
        C0777b b14 = d.b(b13);
        f42495k = b14;
        f42496l = d.b(b14);
        C0777b b15 = d.b(a10);
        f42497m = b15;
        f42498n = d.b(b15);
        d<im.j> a13 = d.a(a11, im.j.values());
        f42499o = a13;
        C0777b b16 = d.b(a13);
        f42500p = b16;
        C0777b b17 = d.b(b16);
        f42501q = b17;
        C0777b b18 = d.b(b17);
        f42502r = b18;
        C0777b b19 = d.b(b18);
        f42503s = b19;
        C0777b b20 = d.b(b19);
        f42504t = b20;
        C0777b b21 = d.b(b20);
        f42505u = b21;
        C0777b b22 = d.b(b21);
        f42506v = b22;
        f42507w = d.b(b22);
        C0777b b23 = d.b(a13);
        f42508x = b23;
        C0777b b24 = d.b(b23);
        f42509y = b24;
        C0777b b25 = d.b(b24);
        f42510z = b25;
        C0777b b26 = d.b(b25);
        A = b26;
        C0777b b27 = d.b(b26);
        B = b27;
        C0777b b28 = d.b(b27);
        C = b28;
        C0777b b29 = d.b(b28);
        D = b29;
        C0777b b30 = d.b(b29);
        E = b30;
        F = d.b(b30);
        C0777b b31 = d.b(c11);
        G = b31;
        C0777b b32 = d.b(b31);
        H = b32;
        I = d.b(b32);
        C0777b b33 = d.b(a11);
        J = b33;
        C0777b b34 = d.b(b33);
        K = b34;
        L = d.b(b34);
        C0777b c12 = d.c();
        M = c12;
        N = d.b(c12);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ void a(int r5) {
        /*
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 1
            r2 = 0
            r3 = 2
            if (r5 == r1) goto L_0x002b
            if (r5 == r3) goto L_0x0026
            r4 = 5
            if (r5 == r4) goto L_0x002b
            r4 = 6
            if (r5 == r4) goto L_0x0021
            r4 = 8
            if (r5 == r4) goto L_0x002b
            r4 = 9
            if (r5 == r4) goto L_0x0021
            r4 = 11
            if (r5 == r4) goto L_0x002b
            java.lang.String r4 = "visibility"
            r0[r2] = r4
            goto L_0x002f
        L_0x0021:
            java.lang.String r4 = "memberKind"
            r0[r2] = r4
            goto L_0x002f
        L_0x0026:
            java.lang.String r4 = "kind"
            r0[r2] = r4
            goto L_0x002f
        L_0x002b:
            java.lang.String r4 = "modality"
            r0[r2] = r4
        L_0x002f:
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r1] = r2
            switch(r5) {
                case 3: goto L_0x004a;
                case 4: goto L_0x0045;
                case 5: goto L_0x0045;
                case 6: goto L_0x0045;
                case 7: goto L_0x0040;
                case 8: goto L_0x0040;
                case 9: goto L_0x0040;
                case 10: goto L_0x003b;
                case 11: goto L_0x003b;
                default: goto L_0x0036;
            }
        L_0x0036:
            java.lang.String r5 = "getClassFlags"
            r0[r3] = r5
            goto L_0x004e
        L_0x003b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r3] = r5
            goto L_0x004e
        L_0x0040:
            java.lang.String r5 = "getPropertyFlags"
            r0[r3] = r5
            goto L_0x004e
        L_0x0045:
            java.lang.String r5 = "getFunctionFlags"
            r0[r3] = r5
            goto L_0x004e
        L_0x004a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r3] = r5
        L_0x004e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: km.b.a(int):void");
    }

    public static int b(boolean z10, @NotNull x xVar, @NotNull k kVar, boolean z11, boolean z12, boolean z13) {
        if (xVar == null) {
            a(10);
        }
        if (kVar == null) {
            a(11);
        }
        return f42487c.e(Boolean.valueOf(z10)) | f42489e.e(kVar) | f42488d.e(xVar) | J.e(Boolean.valueOf(z11)) | K.e(Boolean.valueOf(z12)) | L.e(Boolean.valueOf(z13));
    }
}
