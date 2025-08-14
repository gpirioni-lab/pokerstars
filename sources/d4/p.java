package d4;

import android.graphics.Bitmap;
import androidx.collection.e;
import d4.o;
import k4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0010\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0002\u000f\u0011B)\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010#\u001a\u00020\r\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b$\u0010%J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006&"}, d2 = {"Ld4/p;", "Ld4/t;", "Ld4/l;", "key", "Ld4/p$b;", "g", "Landroid/graphics/Bitmap;", "bitmap", "", "isSampled", "", "c", "f", "", "level", "a", "d4/p$c", "b", "Ld4/p$c;", "cache", "Ld4/x;", "Ld4/x;", "weakMemoryCache", "Lx3/c;", "d", "Lx3/c;", "referenceCounter", "Lk4/k;", "e", "Lk4/k;", "logger", "i", "()I", "size", "h", "maxSize", "<init>", "(Ld4/x;Lx3/c;ILk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
final class p implements t {

    /* renamed from: f  reason: collision with root package name */
    public static final a f10937f = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final c f10938b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final x f10939c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final x3.c f10940d;

    /* renamed from: e  reason: collision with root package name */
    private final k f10941e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Ld4/p$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0013"}, d2 = {"Ld4/p$b;", "Ld4/o$a;", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "bitmap", "", "Z", "()Z", "isSampled", "", "c", "I", "()I", "size", "<init>", "(Landroid/graphics/Bitmap;ZI)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    private static final class b implements o.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f10942a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f10943b;

        /* renamed from: c  reason: collision with root package name */
        private final int f10944c;

        public b(@NotNull Bitmap bitmap, boolean z10, int i10) {
            this.f10942a = bitmap;
            this.f10943b = z10;
            this.f10944c = i10;
        }

        public boolean a() {
            return this.f10943b;
        }

        @NotNull
        public Bitmap b() {
            return this.f10942a;
        }

        public final int c() {
            return this.f10944c;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J*\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0014J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0014¨\u0006\u000e"}, d2 = {"d4/p$c", "Landroidx/collection/e;", "Ld4/l;", "Ld4/p$b;", "", "evicted", "key", "oldValue", "newValue", "", "a", "value", "", "b", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class c extends e<l, b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f10945a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10946b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(p pVar, int i10, int i11) {
            super(i11);
            this.f10945a = pVar;
            this.f10946b = i10;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public void entryRemoved(boolean z10, @NotNull l lVar, @NotNull b bVar, b bVar2) {
            if (!this.f10945a.f10940d.b(bVar.b())) {
                this.f10945a.f10939c.d(lVar, bVar.b(), bVar.a(), bVar.c());
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public int sizeOf(@NotNull l lVar, @NotNull b bVar) {
            return bVar.c();
        }
    }

    public p(@NotNull x xVar, @NotNull x3.c cVar, int i10, k kVar) {
        this.f10939c = xVar;
        this.f10940d = cVar;
        this.f10941e = kVar;
        this.f10938b = new c(this, i10, i10);
    }

    public synchronized void a(int i10) {
        k kVar = this.f10941e;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealStrongMemoryCache", 2, "trimMemory, level=" + i10, (Throwable) null);
        }
        if (i10 >= 40) {
            f();
        } else if (10 <= i10) {
            if (20 > i10) {
                this.f10938b.trimToSize(i() / 2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void c(@org.jetbrains.annotations.NotNull d4.l r4, @org.jetbrains.annotations.NotNull android.graphics.Bitmap r5, boolean r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = k4.a.a(r5)     // Catch:{ all -> 0x002d }
            int r1 = r3.h()     // Catch:{ all -> 0x002d }
            if (r0 <= r1) goto L_0x001c
            d4.p$c r1 = r3.f10938b     // Catch:{ all -> 0x002d }
            java.lang.Object r1 = r1.remove(r4)     // Catch:{ all -> 0x002d }
            d4.p$b r1 = (d4.p.b) r1     // Catch:{ all -> 0x002d }
            if (r1 != 0) goto L_0x001a
            d4.x r1 = r3.f10939c     // Catch:{ all -> 0x002d }
            r1.d(r4, r5, r6, r0)     // Catch:{ all -> 0x002d }
        L_0x001a:
            monitor-exit(r3)
            return
        L_0x001c:
            x3.c r1 = r3.f10940d     // Catch:{ all -> 0x002d }
            r1.c(r5)     // Catch:{ all -> 0x002d }
            d4.p$c r1 = r3.f10938b     // Catch:{ all -> 0x002d }
            d4.p$b r2 = new d4.p$b     // Catch:{ all -> 0x002d }
            r2.<init>(r5, r6, r0)     // Catch:{ all -> 0x002d }
            r1.put(r4, r2)     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return
        L_0x002d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.p.c(d4.l, android.graphics.Bitmap, boolean):void");
    }

    public synchronized void f() {
        k kVar = this.f10941e;
        if (kVar != null && kVar.getLevel() <= 2) {
            kVar.a("RealStrongMemoryCache", 2, "clearMemory", (Throwable) null);
        }
        this.f10938b.trimToSize(-1);
    }

    /* renamed from: g */
    public synchronized b b(@NotNull l lVar) {
        return (b) this.f10938b.get(lVar);
    }

    public int h() {
        return this.f10938b.maxSize();
    }

    public int i() {
        return this.f10938b.size();
    }
}
