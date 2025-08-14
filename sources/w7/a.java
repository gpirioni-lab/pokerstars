package w7;

import android.content.Context;
import com.liveperson.infra.e;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00062\u00020\u0001:\u0002-0B\u0017\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\bI\u0010JJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004J\u001c\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014J\\\u0010\"\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0016J\u000e\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020#J\u0006\u0010'\u001a\u00020\u0004J\u0010\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\u0018J\b\u0010+\u001a\u00020\u0004H\u0016R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010(\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020 0B8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020#0B8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0014\u0010H\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010G¨\u0006K"}, d2 = {"Lw7/a;", "", "Ln8/a;", "newConsumer", "", "j", "k", "Lo8/a;", "authError", "Lk7/a;", "initialAuthParams", "i", "", "m", "f", "n", "p", "q", "Ljava/lang/Exception;", "exception", "Lkotlin/Function0;", "block", "l", "authParams", "", "idpDomain", "hostVersion", "", "certs", "unAuthConnectorId", "authConnectorId", "performSteUp", "Ll7/a;", "callback", "o", "Ll7/b;", "subscription", "s", "t", "r", "brandId", "Lk7/b;", "h", "e", "Landroid/content/Context;", "a", "Landroid/content/Context;", "appContext", "b", "Ljava/lang/String;", "Lw7/a$a;", "c", "Lw7/a$a;", "authState", "Lc9/a;", "d", "Lc9/a;", "authPrefs", "Ln8/a;", "activeConsumer", "Lo8/a;", "mostRecentError", "Lw8/b;", "g", "Lw8/b;", "activeRequest", "", "Ljava/util/Set;", "callbacks", "subscriptions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isTokenExpirationHandled", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class a {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final b f17204k = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f17205a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f17206b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private C0243a f17207c = C0243a.NOT_AUTHENTICATED;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final c9.a f17208d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public n8.a f17209e;

    /* renamed from: f  reason: collision with root package name */
    private o8.a f17210f;

    /* renamed from: g  reason: collision with root package name */
    private w8.b f17211g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Set<l7.a> f17212h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Set<l7.b> f17213i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final AtomicBoolean f17214j;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lw7/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_AUTHENTICATED", "AUTH_IN_PROGRESS", "AUTHENTICATED", "AUTH_FAILED", "EXPIRED", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: w7.a$a  reason: collision with other inner class name */
    public enum C0243a {
        NOT_AUTHENTICATED,
        AUTH_IN_PROGRESS,
        AUTHENTICATED,
        AUTH_FAILED,
        EXPIRED
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00038\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lw7/a$b;", "", "Ln8/a;", "", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(n8.a aVar) {
            k7.a c10;
            boolean z10;
            if (aVar == null || (c10 = aVar.c()) == null) {
                return null;
            }
            if (c10.c() == k7.b.AUTH) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                c10 = null;
            }
            if (c10 != null) {
                return c10.f();
            }
            return null;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"w7/a$c", "Ll7/a;", "Ln8/a;", "consumer", "", "c", "oldConsumer", "newConsumer", "b", "Lo8/a;", "error", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements l7.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f17215a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k7.a f17216b;

        c(a aVar, k7.a aVar2) {
            this.f17215a = aVar;
            this.f17216b = aVar2;
        }

        public void a(@NotNull o8.a aVar) {
            this.f17215a.i(aVar, this.f17216b);
        }

        public void b(@NotNull n8.a aVar, @NotNull n8.a aVar2) {
        }

        public void c(@NotNull n8.a aVar) {
            boolean z10;
            a aVar2 = this.f17215a;
            synchronized (aVar2) {
                if (aVar2.f17209e != null) {
                    String b10 = aVar2.f17209e.b();
                    if (b10 != null) {
                        if (b10.length() != 0) {
                            z10 = false;
                            if (!z10 && !Intrinsics.a(aVar2.f17209e, aVar)) {
                                aVar2.k(aVar);
                                Unit unit = Unit.f39065a;
                            }
                        }
                    }
                    z10 = true;
                    aVar2.k(aVar);
                    Unit unit2 = Unit.f39065a;
                }
                aVar2.j(aVar);
                Unit unit22 = Unit.f39065a;
            }
        }
    }

    public a(@NotNull Context context, @NotNull String str) {
        this.f17205a = context;
        this.f17206b = str;
        c9.a a10 = c9.a.f17401b.a(context);
        this.f17208d = a10;
        this.f17212h = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f17213i = Collections.newSetFromMap(new ConcurrentHashMap());
        boolean z10 = false;
        this.f17214j = new AtomicBoolean(false);
        if (str.length() > 0 ? true : z10) {
            this.f17209e = a10.f(str);
        }
    }

    public static final String g(n8.a aVar) {
        return f17204k.a(aVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(o8.a r8, k7.a r9) {
        /*
            r7 = this;
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "ConsumerManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Auth failed. Reason: "
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r0.p(r1, r2)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.f17214j
            r1 = 0
            r0.set(r1)
            monitor-enter(r7)
            w7.a$a r0 = r7.f17207c     // Catch:{ all -> 0x00bb }
            n8.a r2 = r7.f17209e     // Catch:{ all -> 0x00bb }
            r3 = 0
            if (r9 == 0) goto L_0x0066
            k7.b r4 = r9.c()     // Catch:{ all -> 0x00bb }
            k7.b r5 = k7.b.AUTH     // Catch:{ all -> 0x00bb }
            r6 = 1
            if (r4 != r5) goto L_0x0043
            java.lang.String r9 = r9.b()     // Catch:{ all -> 0x00bb }
            if (r9 == 0) goto L_0x003e
            boolean r9 = kotlin.text.r.E(r9)     // Catch:{ all -> 0x00bb }
            if (r9 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r9 = 0
            goto L_0x003f
        L_0x003e:
            r9 = 1
        L_0x003f:
            if (r9 != 0) goto L_0x0043
            r9 = 1
            goto L_0x0044
        L_0x0043:
            r9 = 0
        L_0x0044:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)     // Catch:{ all -> 0x00bb }
            r9.booleanValue()     // Catch:{ all -> 0x00bb }
            java.lang.Integer r4 = r8.c()     // Catch:{ all -> 0x00bb }
            r5 = 401(0x191, float:5.62E-43)
            if (r4 != 0) goto L_0x0054
            goto L_0x005b
        L_0x0054:
            int r4 = r4.intValue()     // Catch:{ all -> 0x00bb }
            if (r4 != r5) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r6 = 0
        L_0x005c:
            if (r6 == 0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r9 = r3
        L_0x0060:
            if (r9 == 0) goto L_0x0066
            boolean r1 = r9.booleanValue()     // Catch:{ all -> 0x00bb }
        L_0x0066:
            w7.a$a r9 = w7.a.C0243a.AUTH_FAILED     // Catch:{ all -> 0x00bb }
            r7.f17207c = r9     // Catch:{ all -> 0x00bb }
            if (r2 == 0) goto L_0x0078
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x00bb }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x00bb }
            if (r9 == 0) goto L_0x0078
            r9 = r2
            goto L_0x0079
        L_0x0078:
            r9 = r3
        L_0x0079:
            r7.f17209e = r9     // Catch:{ all -> 0x00bb }
            r7.f17210f = r8     // Catch:{ all -> 0x00bb }
            c9.a r9 = r7.f17208d     // Catch:{ all -> 0x00bb }
            java.lang.String r1 = r7.f17206b     // Catch:{ all -> 0x00bb }
            r9.j(r1, r3)     // Catch:{ all -> 0x00bb }
            java.util.Set<l7.b> r9 = r7.f17213i     // Catch:{ all -> 0x00bb }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x00bb }
        L_0x008a:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x00bb }
            if (r1 == 0) goto L_0x009c
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x00bb }
            l7.b r1 = (l7.b) r1     // Catch:{ all -> 0x00bb }
            w7.a$a r4 = r7.f17207c     // Catch:{ all -> 0x00bb }
            r1.a(r0, r4, r2, r3)     // Catch:{ all -> 0x00bb }
            goto L_0x008a
        L_0x009c:
            java.util.Set<l7.a> r9 = r7.f17212h     // Catch:{ all -> 0x00bb }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x00bb }
        L_0x00a2:
            boolean r0 = r9.hasNext()     // Catch:{ all -> 0x00bb }
            if (r0 == 0) goto L_0x00b2
            java.lang.Object r0 = r9.next()     // Catch:{ all -> 0x00bb }
            l7.a r0 = (l7.a) r0     // Catch:{ all -> 0x00bb }
            r0.a(r8)     // Catch:{ all -> 0x00bb }
            goto L_0x00a2
        L_0x00b2:
            java.util.Set<l7.a> r8 = r7.f17212h     // Catch:{ all -> 0x00bb }
            r8.clear()     // Catch:{ all -> 0x00bb }
            kotlin.Unit r8 = kotlin.Unit.f39065a     // Catch:{ all -> 0x00bb }
            monitor-exit(r7)
            return
        L_0x00bb:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.a.i(o8.a, k7.a):void");
    }

    /* access modifiers changed from: private */
    public final void j(n8.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("ConsumerManager", "Successfully logged in " + cVar.m(aVar));
        this.f17214j.set(false);
        synchronized (this) {
            C0243a aVar2 = this.f17207c;
            n8.a aVar3 = this.f17209e;
            this.f17207c = C0243a.AUTHENTICATED;
            this.f17209e = aVar;
            this.f17210f = null;
            if (e.b().a(this.f17206b)) {
                this.f17208d.j(this.f17206b, aVar);
            }
            for (l7.b a10 : this.f17213i) {
                a10.a(aVar2, this.f17207c, aVar3, aVar);
            }
            for (l7.a c10 : this.f17212h) {
                c10.c(aVar);
            }
            this.f17212h.clear();
            Unit unit = Unit.f39065a;
        }
    }

    /* access modifiers changed from: private */
    public final void k(n8.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("ConsumerManager", "Encountered unexpected consumerId; performing consumer swap from " + cVar.m(this.f17209e) + " to " + cVar.m(aVar) + '.');
        this.f17214j.set(false);
        synchronized (this) {
            n8.a aVar2 = this.f17209e;
            this.f17207c = C0243a.AUTHENTICATED;
            this.f17209e = aVar;
            this.f17210f = null;
            if (e.b().a(this.f17206b)) {
                this.f17208d.j(this.f17206b, aVar);
            }
            for (l7.b a10 : this.f17213i) {
                C0243a aVar3 = C0243a.AUTHENTICATED;
                a10.a(aVar3, aVar3, aVar2, aVar);
            }
            for (l7.a b10 : this.f17212h) {
                b10.b(aVar2, aVar);
            }
            this.f17212h.clear();
            Unit unit = Unit.f39065a;
        }
    }

    public synchronized void e() {
        this.f17208d.d();
        r();
    }

    public synchronized n8.a f() {
        return this.f17209e;
    }

    public final k7.b h(@NotNull String str) {
        return this.f17208d.g(str);
    }

    public final void l(@NotNull Exception exc, @NotNull Function0<Unit> function0) {
        if (this.f17214j.compareAndSet(false, true)) {
            function0.invoke();
        }
        synchronized (this) {
            C0243a aVar = this.f17207c;
            n8.a aVar2 = this.f17209e;
            for (l7.b a10 : this.f17213i) {
                a10.a(aVar, C0243a.EXPIRED, aVar2, (n8.a) null);
            }
            for (l7.a a11 : this.f17212h) {
                a11.a(new o8.a(p8.a.TOKEN_EXPIRED, exc, 401));
            }
            this.f17212h.clear();
            Unit unit = Unit.f39065a;
        }
    }

    public synchronized boolean m() {
        return this.f17209e != null;
    }

    public final synchronized boolean n() {
        return this.f17207c == C0243a.AUTHENTICATED && this.f17209e != null;
    }

    public final synchronized void o(k7.a aVar, String str, String str2, List<String> list, String str3, String str4, boolean z10, l7.a aVar2) {
        l7.a aVar3 = aVar2;
        synchronized (this) {
            w8.b bVar = this.f17211g;
            if (bVar != null) {
                bVar.q();
                this.f17211g = null;
            }
            C0243a aVar4 = this.f17207c;
            this.f17207c = C0243a.AUTH_IN_PROGRESS;
            if (aVar3 != null) {
                this.f17212h.add(aVar3);
            }
            w8.b bVar2 = new w8.b(this.f17205a, this.f17206b, str, aVar, str2, list, str3, str4, z10, new c(this, aVar));
            bVar2.p();
            this.f17211g = bVar2;
            for (l7.b a10 : this.f17213i) {
                C0243a aVar5 = this.f17207c;
                n8.a aVar6 = this.f17209e;
                a10.a(aVar4, aVar5, aVar6, aVar6);
            }
        }
    }

    public final synchronized void p() {
        this.f17207c = C0243a.NOT_AUTHENTICATED;
    }

    public final synchronized void q() {
        this.f17207c = C0243a.AUTHENTICATED;
    }

    public final void r() {
        w8.b bVar = this.f17211g;
        if (bVar != null) {
            bVar.q();
            this.f17211g = null;
        }
        C0243a aVar = this.f17207c;
        n8.a aVar2 = this.f17209e;
        this.f17207c = C0243a.NOT_AUTHENTICATED;
        this.f17209e = null;
        for (l7.b a10 : this.f17213i) {
            a10.a(aVar, this.f17207c, aVar2, (n8.a) null);
        }
        this.f17212h.clear();
        this.f17213i.clear();
    }

    public synchronized void s(@NotNull l7.b bVar) {
        this.f17213i.add(bVar);
    }

    public final synchronized boolean t(@NotNull l7.b bVar) {
        return this.f17213i.remove(bVar);
    }
}
