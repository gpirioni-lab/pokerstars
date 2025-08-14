package androidx.work;

import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\r\u0012\u0015B]\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b#\u0010$B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b#\u0010%J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0007J\u0013\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001a\u0010\u0011\u001a\u00020\f8\u0006X\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00198\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00198\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\r\u0010\u001bR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006X\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\u0015\u0010!¨\u0006&"}, d2 = {"Landroidx/work/c;", "", "", "g", "h", "f", "i", "e", "other", "equals", "", "hashCode", "Landroidx/work/q;", "a", "Landroidx/work/q;", "d", "()Landroidx/work/q;", "requiredNetworkType", "b", "Z", "requiresCharging", "c", "requiresDeviceIdle", "requiresBatteryNotLow", "requiresStorageNotLow", "", "J", "()J", "contentTriggerUpdateDelayMillis", "contentTriggerMaxDelayMillis", "", "Landroidx/work/c$c;", "Ljava/util/Set;", "()Ljava/util/Set;", "contentUriTriggers", "<init>", "(Landroidx/work/q;ZZZZJJLjava/util/Set;)V", "(Landroidx/work/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final b f7376i = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final c f7377j = new c((q) null, false, false, false, false, 0, 0, (Set) null, 255, (DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final q f7378a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f7379b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7380c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f7381d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f7382e;

    /* renamed from: f  reason: collision with root package name */
    private final long f7383f;

    /* renamed from: g  reason: collision with root package name */
    private final long f7384g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Set<C0109c> f7385h;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\bR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/work/c$a;", "", "Landroidx/work/q;", "networkType", "b", "Landroidx/work/c;", "a", "", "Z", "requiresCharging", "requiresDeviceIdle", "c", "Landroidx/work/q;", "requiredNetworkType", "d", "requiresBatteryNotLow", "e", "requiresStorageNotLow", "", "f", "J", "triggerContentUpdateDelay", "g", "triggerContentMaxDelay", "", "Landroidx/work/c$c;", "h", "Ljava/util/Set;", "contentUriTriggers", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7386a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7387b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private q f7388c = q.NOT_REQUIRED;

        /* renamed from: d  reason: collision with root package name */
        private boolean f7389d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f7390e;

        /* renamed from: f  reason: collision with root package name */
        private long f7391f = -1;

        /* renamed from: g  reason: collision with root package name */
        private long f7392g = -1;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private Set<C0109c> f7393h = new LinkedHashSet();

        @NotNull
        public final c a() {
            Set set;
            long j10;
            long j11;
            boolean z10;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                set = z.X0(this.f7393h);
                j11 = this.f7391f;
                j10 = this.f7392g;
            } else {
                j11 = -1;
                j10 = -1;
                set = t0.e();
            }
            boolean z11 = this.f7386a;
            if (i10 < 23 || !this.f7387b) {
                z10 = false;
            } else {
                z10 = true;
            }
            return new c(this.f7388c, z11, z10, this.f7389d, this.f7390e, j11, j10, set);
        }

        @NotNull
        public final a b(@NotNull q qVar) {
            this.f7388c = qVar;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/work/c$b;", "", "Landroidx/work/c;", "NONE", "Landroidx/work/c;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/work/c$c;", "", "other", "", "equals", "", "hashCode", "Landroid/net/Uri;", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "uri", "b", "Z", "()Z", "isTriggeredForDescendants", "<init>", "(Landroid/net/Uri;Z)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: androidx.work.c$c  reason: collision with other inner class name */
    public static final class C0109c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Uri f7394a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f7395b;

        public C0109c(@NotNull Uri uri, boolean z10) {
            this.f7394a = uri;
            this.f7395b = z10;
        }

        @NotNull
        public final Uri a() {
            return this.f7394a;
        }

        public final boolean b() {
            return this.f7395b;
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            Class<C0109c> cls2 = C0109c.class;
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.a(cls2, cls)) {
                return false;
            }
            C0109c cVar = (C0109c) obj;
            if (Intrinsics.a(this.f7394a, cVar.f7394a) && this.f7395b == cVar.f7395b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f7394a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f7395b);
        }
    }

    public c() {
        this((q) null, false, false, false, false, 0, 0, (Set) null, 255, (DefaultConstructorMarker) null);
    }

    public c(@NotNull q qVar, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, @NotNull Set<C0109c> set) {
        this.f7378a = qVar;
        this.f7379b = z10;
        this.f7380c = z11;
        this.f7381d = z12;
        this.f7382e = z13;
        this.f7383f = j10;
        this.f7384g = j11;
        this.f7385h = set;
    }

    public final long a() {
        return this.f7384g;
    }

    public final long b() {
        return this.f7383f;
    }

    @NotNull
    public final Set<C0109c> c() {
        return this.f7385h;
    }

    @NotNull
    public final q d() {
        return this.f7378a;
    }

    public final boolean e() {
        return !this.f7385h.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(c.class, obj.getClass())) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f7379b == cVar.f7379b && this.f7380c == cVar.f7380c && this.f7381d == cVar.f7381d && this.f7382e == cVar.f7382e && this.f7383f == cVar.f7383f && this.f7384g == cVar.f7384g && this.f7378a == cVar.f7378a) {
            return Intrinsics.a(this.f7385h, cVar.f7385h);
        }
        return false;
    }

    public final boolean f() {
        return this.f7381d;
    }

    public final boolean g() {
        return this.f7379b;
    }

    @RequiresApi
    public final boolean h() {
        return this.f7380c;
    }

    public int hashCode() {
        long j10 = this.f7383f;
        long j11 = this.f7384g;
        return (((((((((((((this.f7378a.hashCode() * 31) + (this.f7379b ? 1 : 0)) * 31) + (this.f7380c ? 1 : 0)) * 31) + (this.f7381d ? 1 : 0)) * 31) + (this.f7382e ? 1 : 0)) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f7385h.hashCode();
    }

    public final boolean i() {
        return this.f7382e;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(androidx.work.q r12, boolean r13, boolean r14, boolean r15, boolean r16, long r17, long r19, java.util.Set r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            androidx.work.q r1 = androidx.work.q.NOT_REQUIRED
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0011
            r2 = 0
            goto L_0x0012
        L_0x0011:
            r2 = r13
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x0019
        L_0x0018:
            r4 = r14
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = 0
            goto L_0x0020
        L_0x001f:
            r5 = r15
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r3 = r16
        L_0x0027:
            r6 = r0 & 32
            r7 = -1
            if (r6 == 0) goto L_0x002f
            r9 = r7
            goto L_0x0031
        L_0x002f:
            r9 = r17
        L_0x0031:
            r6 = r0 & 64
            if (r6 == 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r7 = r19
        L_0x0038:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0041
            java.util.Set r0 = kotlin.collections.t0.e()
            goto L_0x0043
        L_0x0041:
            r0 = r21
        L_0x0043:
            r12 = r11
            r13 = r1
            r14 = r2
            r15 = r4
            r16 = r5
            r17 = r3
            r18 = r9
            r20 = r7
            r22 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r20, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.c.<init>(androidx.work.q, boolean, boolean, boolean, boolean, long, long, java.util.Set, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(@org.jetbrains.annotations.NotNull androidx.work.c r12) {
        /*
            r11 = this;
            boolean r2 = r12.f7379b
            boolean r3 = r12.f7380c
            androidx.work.q r1 = r12.f7378a
            boolean r4 = r12.f7381d
            boolean r5 = r12.f7382e
            java.util.Set<androidx.work.c$c> r10 = r12.f7385h
            long r6 = r12.f7383f
            long r8 = r12.f7384g
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.c.<init>(androidx.work.c):void");
    }
}
