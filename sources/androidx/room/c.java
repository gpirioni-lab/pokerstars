package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import c3.j;
import c3.k;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010F\u001a\u00020%\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010I\u001a\u00020(¢\u0006\u0004\bJ\u0010KJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J'\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00102\u001a\u00020,8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00108\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b3\u0010&\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010=\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0014\u00109\u001a\u0004\b3\u0010:\"\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010?R\u0014\u0010A\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010C\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010\u001dR\u0011\u0010E\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\bB\u0010D¨\u0006L"}, d2 = {"Landroidx/room/c;", "", "Lc3/k;", "delegateOpenHelper", "", "k", "V", "Lkotlin/Function1;", "Lc3/j;", "block", "g", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "j", "e", "d", "Ljava/lang/Runnable;", "onAutoClose", "m", "a", "Lc3/k;", "i", "()Lc3/k;", "n", "(Lc3/k;)V", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "c", "Ljava/lang/Runnable;", "getOnAutoCloseCallback$room_runtime_release", "()Ljava/lang/Runnable;", "setOnAutoCloseCallback$room_runtime_release", "(Ljava/lang/Runnable;)V", "onAutoCloseCallback", "Ljava/lang/Object;", "lock", "", "J", "autoCloseTimeoutInMs", "Ljava/util/concurrent/Executor;", "f", "Ljava/util/concurrent/Executor;", "executor", "", "I", "getRefCount$room_runtime_release", "()I", "setRefCount$room_runtime_release", "(I)V", "refCount", "h", "getLastDecrementRefCountTimeStamp$room_runtime_release", "()J", "setLastDecrementRefCountTimeStamp$room_runtime_release", "(J)V", "lastDecrementRefCountTimeStamp", "Lc3/j;", "()Lc3/j;", "setDelegateDatabase$room_runtime_release", "(Lc3/j;)V", "delegateDatabase", "", "Z", "manuallyClosed", "executeAutoCloser", "l", "autoCloser", "()Z", "isActive", "autoCloseTimeoutAmount", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "autoCloseExecutor", "<init>", "(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f6557m = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    public k f6558a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f6559b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private Runnable f6560c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Object f6561d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private long f6562e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Executor f6563f;

    /* renamed from: g  reason: collision with root package name */
    private int f6564g;

    /* renamed from: h  reason: collision with root package name */
    private long f6565h;

    /* renamed from: i  reason: collision with root package name */
    private j f6566i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6567j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f6568k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Runnable f6569l;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/c$a;", "", "", "autoCloseBug", "Ljava/lang/String;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(long j10, @NotNull TimeUnit timeUnit, @NotNull Executor executor) {
        this.f6562e = timeUnit.toMillis(j10);
        this.f6563f = executor;
        this.f6565h = SystemClock.uptimeMillis();
        this.f6568k = new a(this);
        this.f6569l = new b(this);
    }

    /* access modifiers changed from: private */
    public static final void c(c cVar) {
        Unit unit;
        synchronized (cVar.f6561d) {
            if (SystemClock.uptimeMillis() - cVar.f6565h >= cVar.f6562e) {
                if (cVar.f6564g == 0) {
                    Runnable runnable = cVar.f6560c;
                    if (runnable != null) {
                        runnable.run();
                        unit = Unit.f39065a;
                    } else {
                        unit = null;
                    }
                    if (unit != null) {
                        j jVar = cVar.f6566i;
                        if (jVar != null && jVar.isOpen()) {
                            jVar.close();
                        }
                        cVar.f6566i = null;
                        Unit unit2 = Unit.f39065a;
                        return;
                    }
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568".toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f(c cVar) {
        cVar.f6563f.execute(cVar.f6569l);
    }

    public final void d() throws IOException {
        synchronized (this.f6561d) {
            this.f6567j = true;
            j jVar = this.f6566i;
            if (jVar != null) {
                jVar.close();
            }
            this.f6566i = null;
            Unit unit = Unit.f39065a;
        }
    }

    public final void e() {
        boolean z10;
        synchronized (this.f6561d) {
            int i10 = this.f6564g;
            if (i10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i11 = i10 - 1;
                this.f6564g = i11;
                if (i11 == 0) {
                    if (this.f6566i != null) {
                        this.f6559b.postDelayed(this.f6568k, this.f6562e);
                    } else {
                        return;
                    }
                }
                Unit unit = Unit.f39065a;
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement".toString());
        }
    }

    public final <V> V g(@NotNull Function1<? super j, ? extends V> function1) {
        try {
            return function1.invoke(j());
        } finally {
            e();
        }
    }

    public final j h() {
        return this.f6566i;
    }

    @NotNull
    public final k i() {
        k kVar = this.f6558a;
        if (kVar != null) {
            return kVar;
        }
        return null;
    }

    @NotNull
    public final j j() {
        synchronized (this.f6561d) {
            this.f6559b.removeCallbacks(this.f6568k);
            this.f6564g++;
            if (!this.f6567j) {
                j jVar = this.f6566i;
                if (jVar != null && jVar.isOpen()) {
                    return jVar;
                }
                j writableDatabase = i().getWritableDatabase();
                this.f6566i = writableDatabase;
                return writableDatabase;
            }
            throw new IllegalStateException("Attempting to open already closed database.".toString());
        }
    }

    public final void k(@NotNull k kVar) {
        n(kVar);
    }

    public final boolean l() {
        return !this.f6567j;
    }

    public final void m(@NotNull Runnable runnable) {
        this.f6560c = runnable;
    }

    public final void n(@NotNull k kVar) {
        this.f6558a = kVar;
    }
}
