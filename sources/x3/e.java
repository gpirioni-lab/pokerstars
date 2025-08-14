package x3;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import k4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001\u0016B5\u0012\u0006\u0010!\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\"\u0012\b\b\u0002\u0010'\u001a\u00020%\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010,J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J$\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J$\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0016R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0017j\b\u0012\u0004\u0012\u00020\u0002`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010(8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010)¨\u0006."}, d2 = {"Lx3/e;", "Lx3/a;", "Landroid/graphics/Bitmap;", "bitmap", "", "i", "", "size", "j", "", "h", "b", "width", "height", "Landroid/graphics/Bitmap$Config;", "config", "c", "g", "e", "f", "d", "level", "a", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "bitmaps", "I", "currentSize", "hits", "misses", "puts", "evictions", "maxSize", "", "Ljava/util/Set;", "allowedConfigs", "Lx3/b;", "Lx3/b;", "strategy", "Lk4/k;", "Lk4/k;", "logger", "<init>", "(ILjava/util/Set;Lx3/b;Lk4/k;)V", "l", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class e implements a {

    /* renamed from: k  reason: collision with root package name */
    private static final Set<Bitmap.Config> f16105k;

    /* renamed from: l  reason: collision with root package name */
    public static final a f16106l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<Bitmap> f16107a;

    /* renamed from: b  reason: collision with root package name */
    private int f16108b;

    /* renamed from: c  reason: collision with root package name */
    private int f16109c;

    /* renamed from: d  reason: collision with root package name */
    private int f16110d;

    /* renamed from: e  reason: collision with root package name */
    private int f16111e;

    /* renamed from: f  reason: collision with root package name */
    private int f16112f;

    /* renamed from: g  reason: collision with root package name */
    private final int f16113g;

    /* renamed from: h  reason: collision with root package name */
    private final Set<Bitmap.Config> f16114h;

    /* renamed from: i  reason: collision with root package name */
    private final b f16115i;

    /* renamed from: j  reason: collision with root package name */
    private final k f16116j;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\u0007R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lx3/e$a;", "", "", "Landroid/graphics/Bitmap$Config;", "ALLOWED_CONFIGS", "Ljava/util/Set;", "getALLOWED_CONFIGS$annotations", "()V", "", "TAG", "Ljava/lang/String;", "<init>", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Set b10 = s0.b();
        b10.add(Bitmap.Config.ALPHA_8);
        b10.add(Bitmap.Config.RGB_565);
        b10.add(Bitmap.Config.ARGB_4444);
        b10.add(Bitmap.Config.ARGB_8888);
        if (Build.VERSION.SDK_INT >= 26) {
            b10.add(Bitmap.Config.RGBA_F16);
        }
        f16105k = s0.a(b10);
    }

    public e(int i10, @NotNull Set<? extends Bitmap.Config> set, @NotNull b bVar, k kVar) {
        this.f16113g = i10;
        this.f16114h = set;
        this.f16115i = bVar;
        this.f16116j = kVar;
        this.f16107a = new HashSet<>();
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException("maxSize must be >= 0.".toString());
        }
    }

    private final String h() {
        return "Hits=" + this.f16109c + ", misses=" + this.f16110d + ", puts=" + this.f16111e + ", evictions=" + this.f16112f + ", " + "currentSize=" + this.f16108b + ", maxSize=" + this.f16113g + ", strategy=" + this.f16115i;
    }

    private final void i(Bitmap bitmap) {
        bitmap.setDensity(0);
        bitmap.setHasAlpha(true);
        bitmap.setPremultiplied(true);
    }

    private final synchronized void j(int i10) {
        while (this.f16108b > i10) {
            Bitmap removeLast = this.f16115i.removeLast();
            if (removeLast == null) {
                k kVar = this.f16116j;
                if (kVar != null && kVar.getLevel() <= 5) {
                    kVar.a("RealBitmapPool", 5, "Size mismatch, resetting.\n" + h(), (Throwable) null);
                }
                this.f16108b = 0;
                return;
            }
            this.f16107a.remove(removeLast);
            this.f16108b -= k4.a.a(removeLast);
            this.f16112f++;
            k kVar2 = this.f16116j;
            if (kVar2 != null && kVar2.getLevel() <= 2) {
                kVar2.a("RealBitmapPool", 2, "Evicting bitmap=" + this.f16115i.d(removeLast) + 10 + h(), (Throwable) null);
            }
            removeLast.recycle();
        }
    }

    public synchronized void a(int i10) {
        k kVar = this.f16116j;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealBitmapPool", 2, "trimMemory, level=" + i10, (Throwable) null);
        }
        if (i10 >= 40) {
            d();
        } else if (10 <= i10) {
            if (20 > i10) {
                j(this.f16108b / 2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0078, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void b(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r9.isRecycled()     // Catch:{ all -> 0x012c }
            r1 = 6
            r2 = 0
            if (r0 == 0) goto L_0x002b
            k4.k r0 = r8.f16116j     // Catch:{ all -> 0x012c }
            if (r0 == 0) goto L_0x0029
            java.lang.String r3 = "RealBitmapPool"
            int r4 = r0.getLevel()     // Catch:{ all -> 0x012c }
            if (r4 > r1) goto L_0x0029
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x012c }
            r4.<init>()     // Catch:{ all -> 0x012c }
            java.lang.String r5 = "Rejecting recycled bitmap from pool; bitmap: "
            r4.append(r5)     // Catch:{ all -> 0x012c }
            r4.append(r9)     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r4.toString()     // Catch:{ all -> 0x012c }
            r0.a(r3, r1, r9, r2)     // Catch:{ all -> 0x012c }
        L_0x0029:
            monitor-exit(r8)
            return
        L_0x002b:
            int r0 = k4.a.a(r9)     // Catch:{ all -> 0x012c }
            boolean r3 = r9.isMutable()     // Catch:{ all -> 0x012c }
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L_0x00c6
            int r3 = r8.f16113g     // Catch:{ all -> 0x012c }
            if (r0 > r3) goto L_0x00c6
            java.util.Set<android.graphics.Bitmap$Config> r3 = r8.f16114h     // Catch:{ all -> 0x012c }
            android.graphics.Bitmap$Config r6 = r9.getConfig()     // Catch:{ all -> 0x012c }
            boolean r3 = r3.contains(r6)     // Catch:{ all -> 0x012c }
            if (r3 != 0) goto L_0x0049
            goto L_0x00c6
        L_0x0049:
            java.util.HashSet<android.graphics.Bitmap> r3 = r8.f16107a     // Catch:{ all -> 0x012c }
            boolean r3 = r3.contains(r9)     // Catch:{ all -> 0x012c }
            if (r3 == 0) goto L_0x0079
            k4.k r0 = r8.f16116j     // Catch:{ all -> 0x012c }
            if (r0 == 0) goto L_0x0077
            java.lang.String r3 = "RealBitmapPool"
            int r4 = r0.getLevel()     // Catch:{ all -> 0x012c }
            if (r4 > r1) goto L_0x0077
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x012c }
            r4.<init>()     // Catch:{ all -> 0x012c }
            java.lang.String r5 = "Rejecting duplicate bitmap from pool; bitmap: "
            r4.append(r5)     // Catch:{ all -> 0x012c }
            x3.b r5 = r8.f16115i     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r5.d(r9)     // Catch:{ all -> 0x012c }
            r4.append(r9)     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r4.toString()     // Catch:{ all -> 0x012c }
            r0.a(r3, r1, r9, r2)     // Catch:{ all -> 0x012c }
        L_0x0077:
            monitor-exit(r8)
            return
        L_0x0079:
            x3.b r1 = r8.f16115i     // Catch:{ all -> 0x012c }
            r1.b(r9)     // Catch:{ all -> 0x012c }
            java.util.HashSet<android.graphics.Bitmap> r1 = r8.f16107a     // Catch:{ all -> 0x012c }
            r1.add(r9)     // Catch:{ all -> 0x012c }
            int r1 = r8.f16108b     // Catch:{ all -> 0x012c }
            int r1 = r1 + r0
            r8.f16108b = r1     // Catch:{ all -> 0x012c }
            int r0 = r8.f16111e     // Catch:{ all -> 0x012c }
            int r0 = r0 + r4
            r8.f16111e = r0     // Catch:{ all -> 0x012c }
            k4.k r0 = r8.f16116j     // Catch:{ all -> 0x012c }
            if (r0 == 0) goto L_0x00bf
            java.lang.String r1 = "RealBitmapPool"
            int r3 = r0.getLevel()     // Catch:{ all -> 0x012c }
            if (r3 > r5) goto L_0x00bf
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x012c }
            r3.<init>()     // Catch:{ all -> 0x012c }
            java.lang.String r4 = "Put bitmap="
            r3.append(r4)     // Catch:{ all -> 0x012c }
            x3.b r4 = r8.f16115i     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r4.d(r9)     // Catch:{ all -> 0x012c }
            r3.append(r9)     // Catch:{ all -> 0x012c }
            r9 = 10
            r3.append(r9)     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r8.h()     // Catch:{ all -> 0x012c }
            r3.append(r9)     // Catch:{ all -> 0x012c }
            java.lang.String r9 = r3.toString()     // Catch:{ all -> 0x012c }
            r0.a(r1, r5, r9, r2)     // Catch:{ all -> 0x012c }
        L_0x00bf:
            int r9 = r8.f16113g     // Catch:{ all -> 0x012c }
            r8.j(r9)     // Catch:{ all -> 0x012c }
            monitor-exit(r8)
            return
        L_0x00c6:
            k4.k r1 = r8.f16116j     // Catch:{ all -> 0x012c }
            if (r1 == 0) goto L_0x0127
            java.lang.String r3 = "RealBitmapPool"
            int r6 = r1.getLevel()     // Catch:{ all -> 0x012c }
            if (r6 > r5) goto L_0x0127
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x012c }
            r6.<init>()     // Catch:{ all -> 0x012c }
            java.lang.String r7 = "Rejecting bitmap from pool; bitmap: "
            r6.append(r7)     // Catch:{ all -> 0x012c }
            x3.b r7 = r8.f16115i     // Catch:{ all -> 0x012c }
            java.lang.String r7 = r7.d(r9)     // Catch:{ all -> 0x012c }
            r6.append(r7)     // Catch:{ all -> 0x012c }
            java.lang.String r7 = ", "
            r6.append(r7)     // Catch:{ all -> 0x012c }
            java.lang.String r7 = "is mutable: "
            r6.append(r7)     // Catch:{ all -> 0x012c }
            boolean r7 = r9.isMutable()     // Catch:{ all -> 0x012c }
            r6.append(r7)     // Catch:{ all -> 0x012c }
            java.lang.String r7 = ", "
            r6.append(r7)     // Catch:{ all -> 0x012c }
            java.lang.String r7 = "is greater than max size: "
            r6.append(r7)     // Catch:{ all -> 0x012c }
            int r7 = r8.f16113g     // Catch:{ all -> 0x012c }
            if (r0 <= r7) goto L_0x0105
            goto L_0x0106
        L_0x0105:
            r4 = 0
        L_0x0106:
            r6.append(r4)     // Catch:{ all -> 0x012c }
            java.lang.String r0 = ", "
            r6.append(r0)     // Catch:{ all -> 0x012c }
            java.lang.String r0 = "is allowed config: "
            r6.append(r0)     // Catch:{ all -> 0x012c }
            java.util.Set<android.graphics.Bitmap$Config> r0 = r8.f16114h     // Catch:{ all -> 0x012c }
            android.graphics.Bitmap$Config r4 = r9.getConfig()     // Catch:{ all -> 0x012c }
            boolean r0 = r0.contains(r4)     // Catch:{ all -> 0x012c }
            r6.append(r0)     // Catch:{ all -> 0x012c }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x012c }
            r1.a(r3, r5, r0, r2)     // Catch:{ all -> 0x012c }
        L_0x0127:
            r9.recycle()     // Catch:{ all -> 0x012c }
            monitor-exit(r8)
            return
        L_0x012c:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.e.b(android.graphics.Bitmap):void");
    }

    @NotNull
    public Bitmap c(int i10, int i11, @NotNull Bitmap.Config config) {
        Bitmap g10 = g(i10, i11, config);
        if (g10 != null) {
            return g10;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public final void d() {
        k kVar = this.f16116j;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealBitmapPool", 2, "clearMemory", (Throwable) null);
        }
        j(-1);
    }

    @NotNull
    public Bitmap e(int i10, int i11, @NotNull Bitmap.Config config) {
        Bitmap f10 = f(i10, i11, config);
        if (f10 != null) {
            return f10;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public synchronized Bitmap f(int i10, int i11, @NotNull Bitmap.Config config) {
        Bitmap c10;
        if (!k4.a.d(config)) {
            c10 = this.f16115i.c(i10, i11, config);
            if (c10 == null) {
                k kVar = this.f16116j;
                if (kVar != null && kVar.getLevel() <= 2) {
                    kVar.a("RealBitmapPool", 2, "Missing bitmap=" + this.f16115i.a(i10, i11, config), (Throwable) null);
                }
                this.f16110d++;
            } else {
                this.f16107a.remove(c10);
                this.f16108b -= k4.a.a(c10);
                this.f16109c++;
                i(c10);
            }
            k kVar2 = this.f16116j;
            if (kVar2 != null && kVar2.getLevel() <= 2) {
                kVar2.a("RealBitmapPool", 2, "Get bitmap=" + this.f16115i.a(i10, i11, config) + 10 + h(), (Throwable) null);
            }
        } else {
            throw new IllegalArgumentException("Cannot create a mutable hardware bitmap.".toString());
        }
        return c10;
    }

    public Bitmap g(int i10, int i11, @NotNull Bitmap.Config config) {
        Bitmap f10 = f(i10, i11, config);
        if (f10 == null) {
            return null;
        }
        f10.eraseColor(0);
        return f10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10, Set<Bitmap.Config> set, b bVar, k kVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? f16105k : set, (i11 & 4) != 0 ? b.f16102a.a() : bVar, (i11 & 8) != 0 ? null : kVar);
    }
}
