package d4;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import d4.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Predicate;
import k4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0011\u0007\u000fB\u0011\u0012\b\u0010'\u001a\u0004\u0018\u00010%¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J(\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u000f\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\\\u0010\u001d\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00170\u0014j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017`\u00188\u0000X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR(\u0010$\u001a\u00020\f8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u001e\u0012\u0004\b#\u0010\u0013\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&¨\u0006*"}, d2 = {"Ld4/r;", "Ld4/x;", "", "f", "Ld4/l;", "key", "Ld4/o$a;", "b", "Landroid/graphics/Bitmap;", "bitmap", "", "isSampled", "", "size", "d", "c", "level", "a", "e", "()V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Ld4/r$c;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getCache$coil_base_release", "()Ljava/util/HashMap;", "getCache$coil_base_release$annotations", "cache", "I", "getOperationsSinceCleanUp$coil_base_release", "()I", "setOperationsSinceCleanUp$coil_base_release", "(I)V", "getOperationsSinceCleanUp$coil_base_release$annotations", "operationsSinceCleanUp", "Lk4/k;", "Lk4/k;", "logger", "<init>", "(Lk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class r implements x {

    /* renamed from: d  reason: collision with root package name */
    public static final a f10947d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<l, ArrayList<c>> f10948a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private int f10949b;

    /* renamed from: c  reason: collision with root package name */
    private final k f10950c;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Ld4/r$a;", "", "", "CLEAN_UP_INTERVAL", "I", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Ld4/r$b;", "Ld4/o$a;", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "bitmap", "", "Z", "()Z", "isSampled", "<init>", "(Landroid/graphics/Bitmap;Z)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    private static final class b implements o.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f10951a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f10952b;

        public b(@NotNull Bitmap bitmap, boolean z10) {
            this.f10951a = bitmap;
            this.f10952b = z10;
        }

        public boolean a() {
            return this.f10952b;
        }

        @NotNull
        public Bitmap b() {
            return this.f10951a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0016"}, d2 = {"Ld4/r$c;", "", "", "a", "I", "b", "()I", "identityHashCode", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/Bitmap;", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "bitmap", "", "c", "Z", "d", "()Z", "isSampled", "size", "<init>", "(ILjava/lang/ref/WeakReference;ZI)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    @VisibleForTesting
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f10953a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<Bitmap> f10954b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f10955c;

        /* renamed from: d  reason: collision with root package name */
        private final int f10956d;

        public c(int i10, @NotNull WeakReference<Bitmap> weakReference, boolean z10, int i11) {
            this.f10953a = i10;
            this.f10954b = weakReference;
            this.f10955c = z10;
            this.f10956d = i11;
        }

        @NotNull
        public final WeakReference<Bitmap> a() {
            return this.f10954b;
        }

        public final int b() {
            return this.f10953a;
        }

        public final int c() {
            return this.f10956d;
        }

        public final boolean d() {
            return this.f10955c;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld4/r$c;", "it", "", "a", "(Ld4/r$c;)Z"}, k = 3, mv = {1, 4, 0})
    static final class d<T> implements Predicate<c> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f10957a = new d();

        d() {
        }

        /* renamed from: a */
        public final boolean test(@NotNull c cVar) {
            return cVar.a().get() == null;
        }
    }

    public r(k kVar) {
        this.f10950c = kVar;
    }

    private final void f() {
        int i10 = this.f10949b;
        this.f10949b = i10 + 1;
        if (i10 >= 10) {
            e();
        }
    }

    public synchronized void a(int i10) {
        k kVar = this.f10950c;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealWeakMemoryCache", 2, "trimMemory, level=" + i10, (Throwable) null);
        }
        if (i10 >= 10 && i10 != 20) {
            e();
        }
    }

    public synchronized o.a b(@NotNull l lVar) {
        b bVar;
        ArrayList arrayList = this.f10948a.get(lVar);
        b bVar2 = null;
        if (arrayList == null) {
            return null;
        }
        int i10 = 0;
        int size = arrayList.size();
        while (true) {
            if (i10 >= size) {
                break;
            }
            c cVar = (c) arrayList.get(i10);
            Bitmap bitmap = cVar.a().get();
            if (bitmap != null) {
                bVar = new b(bitmap, cVar.d());
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar2 = bVar;
                break;
            }
            i10++;
        }
        f();
        return bVar2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v2, types: [int] */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean c(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            int r6 = java.lang.System.identityHashCode(r6)     // Catch:{ all -> 0x003b }
            java.util.HashMap<d4.l, java.util.ArrayList<d4.r$c>> r0 = r5.f10948a     // Catch:{ all -> 0x003b }
            java.util.Collection r0 = r0.values()     // Catch:{ all -> 0x003b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x003b }
        L_0x000f:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x003b }
            r2 = 0
            if (r1 == 0) goto L_0x0036
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x003b }
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch:{ all -> 0x003b }
            int r3 = r1.size()     // Catch:{ all -> 0x003b }
        L_0x0020:
            if (r2 >= r3) goto L_0x000f
            java.lang.Object r4 = r1.get(r2)     // Catch:{ all -> 0x003b }
            d4.r$c r4 = (d4.r.c) r4     // Catch:{ all -> 0x003b }
            int r4 = r4.b()     // Catch:{ all -> 0x003b }
            if (r4 != r6) goto L_0x0033
            r1.remove(r2)     // Catch:{ all -> 0x003b }
            r2 = 1
            goto L_0x0036
        L_0x0033:
            int r2 = r2 + 1
            goto L_0x0020
        L_0x0036:
            r5.f()     // Catch:{ all -> 0x003b }
            monitor-exit(r5)
            return r2
        L_0x003b:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.r.c(android.graphics.Bitmap):boolean");
    }

    public synchronized void d(@NotNull l lVar, @NotNull Bitmap bitmap, boolean z10, int i10) {
        HashMap<l, ArrayList<c>> hashMap = this.f10948a;
        ArrayList<c> arrayList = hashMap.get(lVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            hashMap.put(lVar, arrayList);
        }
        ArrayList arrayList2 = arrayList;
        int identityHashCode = System.identityHashCode(bitmap);
        c cVar = new c(identityHashCode, new WeakReference(bitmap), z10, i10);
        int i11 = 0;
        int size = arrayList2.size();
        while (true) {
            if (i11 >= size) {
                arrayList2.add(cVar);
                break;
            }
            c cVar2 = (c) arrayList2.get(i11);
            if (i10 < cVar2.c()) {
                i11++;
            } else if (cVar2.b() == identityHashCode && cVar2.a().get() == bitmap) {
                arrayList2.set(i11, cVar);
            } else {
                arrayList2.add(i11, cVar);
            }
        }
        f();
    }

    @VisibleForTesting
    public final void e() {
        boolean z10;
        Bitmap bitmap;
        WeakReference<Bitmap> a10;
        this.f10949b = 0;
        Iterator<ArrayList<c>> it = this.f10948a.values().iterator();
        while (it.hasNext()) {
            ArrayList next = it.next();
            if (next.size() <= 1) {
                c cVar = (c) z.j0(next);
                if (cVar == null || (a10 = cVar.a()) == null) {
                    bitmap = null;
                } else {
                    bitmap = a10.get();
                }
                if (bitmap == null) {
                    it.remove();
                }
            } else {
                if (Build.VERSION.SDK_INT >= 24) {
                    boolean unused = next.removeIf(d.f10957a);
                } else {
                    int size = next.size();
                    int i10 = 0;
                    for (int i11 = 0; i11 < size; i11++) {
                        int i12 = i11 - i10;
                        if (((c) next.get(i12)).a().get() == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            next.remove(i12);
                            i10++;
                        }
                    }
                }
                if (next.isEmpty()) {
                    it.remove();
                }
            }
        }
    }
}
