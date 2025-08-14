package okio;

import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;

public final class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final y f44279a = new y();

    /* renamed from: b  reason: collision with root package name */
    private static final int f44280b = 65536;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final x f44281c = new x(new byte[0], 0, 0, false, false);

    /* renamed from: d  reason: collision with root package name */
    private static final int f44282d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReference<x>[] f44283e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f44282d = highestOneBit;
        AtomicReference<x>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f44283e = atomicReferenceArr;
    }

    private y() {
    }

    private final AtomicReference<x> a() {
        return f44283e[(int) (Thread.currentThread().getId() & (((long) f44282d) - 1))];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0013, code lost:
        r0 = f44279a.a();
        r2 = f44281c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(@org.jetbrains.annotations.NotNull okio.x r5) {
        /*
            okio.x r0 = r5.f44277f
            r1 = 0
            if (r0 != 0) goto L_0x000b
            okio.x r0 = r5.f44278g
            if (r0 != 0) goto L_0x000b
            r0 = 1
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            if (r0 == 0) goto L_0x003e
            boolean r0 = r5.f44275d
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            okio.y r0 = f44279a
            java.util.concurrent.atomic.AtomicReference r0 = r0.a()
            okio.x r2 = f44281c
            java.lang.Object r3 = r0.getAndSet(r2)
            okio.x r3 = (okio.x) r3
            if (r3 != r2) goto L_0x0024
            return
        L_0x0024:
            if (r3 == 0) goto L_0x0029
            int r2 = r3.f44274c
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            int r4 = f44280b
            if (r2 < r4) goto L_0x0032
            r0.set(r3)
            return
        L_0x0032:
            r5.f44277f = r3
            r5.f44273b = r1
            int r2 = r2 + 8192
            r5.f44274c = r2
            r0.set(r5)
            return
        L_0x003e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.y.b(okio.x):void");
    }

    @NotNull
    public static final x c() {
        AtomicReference<x> a10 = f44279a.a();
        x xVar = f44281c;
        x andSet = a10.getAndSet(xVar);
        if (andSet == xVar) {
            return new x();
        }
        if (andSet == null) {
            a10.set((Object) null);
            return new x();
        }
        a10.set(andSet.f44277f);
        andSet.f44277f = null;
        andSet.f44274c = 0;
        return andSet;
    }
}
