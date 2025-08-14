package r3;

import android.os.Build;
import androidx.work.q;
import androidx.work.t;
import androidx.work.y;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0016\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¨\u0006\u001d"}, d2 = {"Lr3/y;", "", "Landroidx/work/y$a;", "state", "", "j", "value", "f", "Landroidx/work/a;", "backoffPolicy", "a", "c", "Landroidx/work/q;", "networkType", "g", "d", "Landroidx/work/t;", "policy", "h", "e", "", "Landroidx/work/c$c;", "triggers", "", "i", "bytes", "b", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final y f14247a = new y();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14248a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f14249b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f14250c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f14251d;

        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|(2:19|20)|21|23|24|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|41|42|(2:43|44)|45|47) */
        /* JADX WARNING: Can't wrap try/catch for region: R(37:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|(2:19|20)|21|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|39|41|42|43|44|45|47) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0067 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x007f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0098 */
        static {
            /*
                androidx.work.y$a[] r0 = androidx.work.y.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.work.y$a r2 = androidx.work.y.a.ENQUEUED     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                androidx.work.y$a r3 = androidx.work.y.a.RUNNING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                androidx.work.y$a r4 = androidx.work.y.a.SUCCEEDED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                androidx.work.y$a r5 = androidx.work.y.a.FAILED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                androidx.work.y$a r6 = androidx.work.y.a.BLOCKED     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                androidx.work.y$a r6 = androidx.work.y.a.CANCELLED     // Catch:{ NoSuchFieldError -> 0x003d }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r7 = 6
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f14248a = r0
                androidx.work.a[] r0 = androidx.work.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.work.a r6 = androidx.work.a.EXPONENTIAL     // Catch:{ NoSuchFieldError -> 0x004e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                androidx.work.a r6 = androidx.work.a.LINEAR     // Catch:{ NoSuchFieldError -> 0x0056 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
                r0[r6] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
            L_0x0056:
                f14249b = r0
                androidx.work.q[] r0 = androidx.work.q.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.work.q r6 = androidx.work.q.NOT_REQUIRED     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                androidx.work.q r6 = androidx.work.q.CONNECTED     // Catch:{ NoSuchFieldError -> 0x006f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r0[r6] = r2     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                androidx.work.q r6 = androidx.work.q.UNMETERED     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r6] = r3     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                androidx.work.q r3 = androidx.work.q.NOT_ROAMING     // Catch:{ NoSuchFieldError -> 0x007f }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                androidx.work.q r3 = androidx.work.q.METERED     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r3] = r5     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                f14250c = r0
                androidx.work.t[] r0 = androidx.work.t.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.work.t r3 = androidx.work.t.RUN_AS_NON_EXPEDITED_WORK_REQUEST     // Catch:{ NoSuchFieldError -> 0x0098 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0098 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0098 }
            L_0x0098:
                androidx.work.t r1 = androidx.work.t.DROP_WORK_REQUEST     // Catch:{ NoSuchFieldError -> 0x00a0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a0 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a0 }
            L_0x00a0:
                f14251d = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: r3.y.a.<clinit>():void");
        }
    }

    private y() {
    }

    public static final int a(@NotNull androidx.work.a aVar) {
        int i10 = a.f14249b[aVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new r();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003f, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        al.c.a(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0043, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0051, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0052, code lost:
        al.c.a(r1, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0055, code lost:
        throw r0;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.Set<androidx.work.c.C0109c> b(@org.jetbrains.annotations.NotNull byte[] r8) {
        /*
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r8.length
            r2 = 0
            if (r1 != 0) goto L_0x000b
            r1 = 1
            goto L_0x000c
        L_0x000b:
            r1 = 0
        L_0x000c:
            if (r1 == 0) goto L_0x000f
            return r0
        L_0x000f:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r8)
            r8 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0046 }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0046 }
            int r4 = r3.readInt()     // Catch:{ all -> 0x003d }
        L_0x001e:
            if (r2 >= r4) goto L_0x0037
            java.lang.String r5 = r3.readUTF()     // Catch:{ all -> 0x003d }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x003d }
            boolean r6 = r3.readBoolean()     // Catch:{ all -> 0x003d }
            androidx.work.c$c r7 = new androidx.work.c$c     // Catch:{ all -> 0x003d }
            r7.<init>(r5, r6)     // Catch:{ all -> 0x003d }
            r0.add(r7)     // Catch:{ all -> 0x003d }
            int r2 = r2 + 1
            goto L_0x001e
        L_0x0037:
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x003d }
            al.c.a(r3, r8)     // Catch:{ IOException -> 0x0046 }
            goto L_0x004a
        L_0x003d:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x003f }
        L_0x003f:
            r4 = move-exception
            al.c.a(r3, r2)     // Catch:{ IOException -> 0x0046 }
            throw r4     // Catch:{ IOException -> 0x0046 }
        L_0x0044:
            r8 = move-exception
            goto L_0x0050
        L_0x0046:
            r2 = move-exception
            r2.printStackTrace()     // Catch:{ all -> 0x0044 }
        L_0x004a:
            kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0044 }
            al.c.a(r1, r8)
            return r0
        L_0x0050:
            throw r8     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r0 = move-exception
            al.c.a(r1, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.y.b(byte[]):java.util.Set");
    }

    @NotNull
    public static final androidx.work.a c(int i10) {
        if (i10 == 0) {
            return androidx.work.a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return androidx.work.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to BackoffPolicy");
    }

    @NotNull
    public static final q d(int i10) {
        if (i10 == 0) {
            return q.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return q.CONNECTED;
        }
        if (i10 == 2) {
            return q.UNMETERED;
        }
        if (i10 == 3) {
            return q.NOT_ROAMING;
        }
        if (i10 == 4) {
            return q.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return q.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to NetworkType");
    }

    @NotNull
    public static final t e(int i10) {
        if (i10 == 0) {
            return t.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return t.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to OutOfQuotaPolicy");
    }

    @NotNull
    public static final y.a f(int i10) {
        if (i10 == 0) {
            return y.a.ENQUEUED;
        }
        if (i10 == 1) {
            return y.a.RUNNING;
        }
        if (i10 == 2) {
            return y.a.SUCCEEDED;
        }
        if (i10 == 3) {
            return y.a.FAILED;
        }
        if (i10 == 4) {
            return y.a.BLOCKED;
        }
        if (i10 == 5) {
            return y.a.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to State");
    }

    public static final int g(@NotNull q qVar) {
        int i10 = a.f14250c[qVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && qVar == q.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + qVar + " to int");
    }

    public static final int h(@NotNull t tVar) {
        int i10 = a.f14251d[tVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new r();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        al.c.a(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0055, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0056, code lost:
        al.c.a(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0059, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] i(@org.jetbrains.annotations.NotNull java.util.Set<androidx.work.c.C0109c> r4) {
        /*
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x000a
            r4 = 0
            byte[] r4 = new byte[r4]
            return r4
        L_0x000a:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch:{ all -> 0x0053 }
            r1.<init>(r0)     // Catch:{ all -> 0x0053 }
            int r2 = r4.size()     // Catch:{ all -> 0x004c }
            r1.writeInt(r2)     // Catch:{ all -> 0x004c }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x004c }
        L_0x001f:
            boolean r2 = r4.hasNext()     // Catch:{ all -> 0x004c }
            if (r2 == 0) goto L_0x003e
            java.lang.Object r2 = r4.next()     // Catch:{ all -> 0x004c }
            androidx.work.c$c r2 = (androidx.work.c.C0109c) r2     // Catch:{ all -> 0x004c }
            android.net.Uri r3 = r2.a()     // Catch:{ all -> 0x004c }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x004c }
            r1.writeUTF(r3)     // Catch:{ all -> 0x004c }
            boolean r2 = r2.b()     // Catch:{ all -> 0x004c }
            r1.writeBoolean(r2)     // Catch:{ all -> 0x004c }
            goto L_0x001f
        L_0x003e:
            kotlin.Unit r4 = kotlin.Unit.f39065a     // Catch:{ all -> 0x004c }
            r4 = 0
            al.c.a(r1, r4)     // Catch:{ all -> 0x0053 }
            al.c.a(r0, r4)
            byte[] r4 = r0.toByteArray()
            return r4
        L_0x004c:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x004e }
        L_0x004e:
            r2 = move-exception
            al.c.a(r1, r4)     // Catch:{ all -> 0x0053 }
            throw r2     // Catch:{ all -> 0x0053 }
        L_0x0053:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0055 }
        L_0x0055:
            r1 = move-exception
            al.c.a(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.y.i(java.util.Set):byte[]");
    }

    public static final int j(@NotNull y.a aVar) {
        switch (a.f14248a[aVar.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new r();
        }
    }
}
