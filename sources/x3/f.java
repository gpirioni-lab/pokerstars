package x3;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import androidx.collection.h;
import d4.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import k4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0002\u000f\rB!\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020\"\u0012\b\u0010(\u001a\u0004\u0018\u00010&¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u000f\u0010\u0010\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0000X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u001e\u001a\u00020\u00048\u0000@\u0000X\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u0018\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'¨\u0006+"}, d2 = {"Lx3/f;", "Lx3/c;", "", "f", "", "key", "Landroid/graphics/Bitmap;", "bitmap", "Lx3/f$b;", "g", "h", "c", "", "b", "isValid", "a", "e", "()V", "Landroidx/collection/h;", "Landroidx/collection/h;", "getValues$coil_base_release", "()Landroidx/collection/h;", "getValues$coil_base_release$annotations", "values", "I", "getOperationsSinceCleanUp$coil_base_release", "()I", "setOperationsSinceCleanUp$coil_base_release", "(I)V", "getOperationsSinceCleanUp$coil_base_release$annotations", "operationsSinceCleanUp", "Ld4/x;", "Ld4/x;", "weakMemoryCache", "Lx3/a;", "d", "Lx3/a;", "bitmapPool", "Lk4/k;", "Lk4/k;", "logger", "<init>", "(Ld4/x;Lx3/a;Lk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class f implements c {

    /* renamed from: f  reason: collision with root package name */
    private static final Handler f16117f = new Handler(Looper.getMainLooper());

    /* renamed from: g  reason: collision with root package name */
    public static final a f16118g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h<b> f16119a = new h<>();

    /* renamed from: b  reason: collision with root package name */
    private int f16120b;

    /* renamed from: c  reason: collision with root package name */
    private final x f16121c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final a f16122d;

    /* renamed from: e  reason: collision with root package name */
    private final k f16123e;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lx3/f$a;", "", "", "CLEAN_UP_INTERVAL", "I", "Landroid/os/Handler;", "MAIN_HANDLER", "Landroid/os/Handler;", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lx3/f$b;", "", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/Bitmap;", "a", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "bitmap", "", "b", "I", "()I", "d", "(I)V", "count", "", "c", "Z", "()Z", "e", "(Z)V", "isValid", "<init>", "(Ljava/lang/ref/WeakReference;IZ)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    @VisibleForTesting
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<Bitmap> f16124a;

        /* renamed from: b  reason: collision with root package name */
        private int f16125b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f16126c;

        public b(@NotNull WeakReference<Bitmap> weakReference, int i10, boolean z10) {
            this.f16124a = weakReference;
            this.f16125b = i10;
            this.f16126c = z10;
        }

        @NotNull
        public final WeakReference<Bitmap> a() {
            return this.f16124a;
        }

        public final int b() {
            return this.f16125b;
        }

        public final boolean c() {
            return this.f16126c;
        }

        public final void d(int i10) {
            this.f16125b = i10;
        }

        public final void e(boolean z10) {
            this.f16126c = z10;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
    static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f16127a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bitmap f16128b;

        c(f fVar, Bitmap bitmap) {
            this.f16127a = fVar;
            this.f16128b = bitmap;
        }

        public final void run() {
            this.f16127a.f16122d.b(this.f16128b);
        }
    }

    public f(@NotNull x xVar, @NotNull a aVar, k kVar) {
        this.f16121c = xVar;
        this.f16122d = aVar;
        this.f16123e = kVar;
    }

    private final void f() {
        int i10 = this.f16120b;
        this.f16120b = i10 + 1;
        if (i10 >= 50) {
            e();
        }
    }

    private final b g(int i10, Bitmap bitmap) {
        b h10 = h(i10, bitmap);
        if (h10 != null) {
            return h10;
        }
        b bVar = new b(new WeakReference(bitmap), 0, false);
        this.f16119a.k(i10, bVar);
        return bVar;
    }

    private final b h(int i10, Bitmap bitmap) {
        b f10 = this.f16119a.f(i10);
        if (f10 != null) {
            if (f10.a().get() == bitmap) {
                return f10;
            }
        }
        return null;
    }

    public synchronized void a(@NotNull Bitmap bitmap, boolean z10) {
        int identityHashCode = System.identityHashCode(bitmap);
        if (!z10) {
            g(identityHashCode, bitmap).e(false);
        } else if (h(identityHashCode, bitmap) == null) {
            this.f16119a.k(identityHashCode, new b(new WeakReference(bitmap), 0, true));
        }
        f();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a2, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean b(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            int r0 = java.lang.System.identityHashCode(r10)     // Catch:{ all -> 0x00a3 }
            x3.f$b r1 = r9.h(r0, r10)     // Catch:{ all -> 0x00a3 }
            r2 = 0
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L_0x007c
            int r5 = r1.b()     // Catch:{ all -> 0x00a3 }
            int r5 = r5 + -1
            r1.d(r5)     // Catch:{ all -> 0x00a3 }
            k4.k r5 = r9.f16123e     // Catch:{ all -> 0x00a3 }
            if (r5 == 0) goto L_0x0054
            java.lang.String r6 = "RealBitmapReferenceCounter"
            int r7 = r5.getLevel()     // Catch:{ all -> 0x00a3 }
            if (r7 > r3) goto L_0x0054
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a3 }
            r7.<init>()     // Catch:{ all -> 0x00a3 }
            java.lang.String r8 = "DECREMENT: ["
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            r7.append(r0)     // Catch:{ all -> 0x00a3 }
            java.lang.String r8 = ", "
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            int r8 = r1.b()     // Catch:{ all -> 0x00a3 }
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            java.lang.String r8 = ", "
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            boolean r8 = r1.c()     // Catch:{ all -> 0x00a3 }
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            r8 = 93
            r7.append(r8)     // Catch:{ all -> 0x00a3 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x00a3 }
            r5.a(r6, r3, r7, r2)     // Catch:{ all -> 0x00a3 }
        L_0x0054:
            int r2 = r1.b()     // Catch:{ all -> 0x00a3 }
            if (r2 > 0) goto L_0x0061
            boolean r1 = r1.c()     // Catch:{ all -> 0x00a3 }
            if (r1 == 0) goto L_0x0061
            r4 = 1
        L_0x0061:
            if (r4 == 0) goto L_0x0077
            androidx.collection.h<x3.f$b> r1 = r9.f16119a     // Catch:{ all -> 0x00a3 }
            r1.l(r0)     // Catch:{ all -> 0x00a3 }
            d4.x r0 = r9.f16121c     // Catch:{ all -> 0x00a3 }
            r0.c(r10)     // Catch:{ all -> 0x00a3 }
            android.os.Handler r0 = f16117f     // Catch:{ all -> 0x00a3 }
            x3.f$c r1 = new x3.f$c     // Catch:{ all -> 0x00a3 }
            r1.<init>(r9, r10)     // Catch:{ all -> 0x00a3 }
            r0.post(r1)     // Catch:{ all -> 0x00a3 }
        L_0x0077:
            r9.f()     // Catch:{ all -> 0x00a3 }
            monitor-exit(r9)
            return r4
        L_0x007c:
            k4.k r10 = r9.f16123e     // Catch:{ all -> 0x00a3 }
            if (r10 == 0) goto L_0x00a1
            java.lang.String r1 = "RealBitmapReferenceCounter"
            int r5 = r10.getLevel()     // Catch:{ all -> 0x00a3 }
            if (r5 > r3) goto L_0x00a1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a3 }
            r5.<init>()     // Catch:{ all -> 0x00a3 }
            java.lang.String r6 = "DECREMENT: ["
            r5.append(r6)     // Catch:{ all -> 0x00a3 }
            r5.append(r0)     // Catch:{ all -> 0x00a3 }
            java.lang.String r0 = ", UNKNOWN, UNKNOWN]"
            r5.append(r0)     // Catch:{ all -> 0x00a3 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x00a3 }
            r10.a(r1, r3, r0, r2)     // Catch:{ all -> 0x00a3 }
        L_0x00a1:
            monitor-exit(r9)
            return r4
        L_0x00a3:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.f.b(android.graphics.Bitmap):boolean");
    }

    public synchronized void c(@NotNull Bitmap bitmap) {
        int identityHashCode = System.identityHashCode(bitmap);
        b g10 = g(identityHashCode, bitmap);
        g10.d(g10.b() + 1);
        k kVar = this.f16123e;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealBitmapReferenceCounter", 2, "INCREMENT: [" + identityHashCode + ", " + g10.b() + ", " + g10.c() + ']', (Throwable) null);
        }
        f();
    }

    @VisibleForTesting
    public final void e() {
        ArrayList arrayList = new ArrayList();
        int n10 = this.f16119a.n();
        for (int i10 = 0; i10 < n10; i10++) {
            if (this.f16119a.o(i10).a().get() == null) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        h<b> hVar = this.f16119a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            hVar.m(((Number) arrayList.get(i11)).intValue());
        }
    }
}
