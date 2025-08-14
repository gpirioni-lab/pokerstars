package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.l;
import androidx.room.m;
import androidx.room.q;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010E\u001a\u00020\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\bH\u0010IJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020 8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b1\u00102R\u0017\u00109\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010>\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b7\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010C\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b5\u0010BR\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b$\u0010A\u001a\u0004\b(\u0010B¨\u0006J"}, d2 = {"Landroidx/room/t;", "", "", "o", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Landroidx/room/q;", "b", "Landroidx/room/q;", "e", "()Landroidx/room/q;", "invalidationTracker", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "executor", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "", "I", "()I", "setClientId", "(I)V", "clientId", "Landroidx/room/q$c;", "f", "Landroidx/room/q$c;", "()Landroidx/room/q$c;", "l", "(Landroidx/room/q$c;)V", "observer", "Landroidx/room/m;", "g", "Landroidx/room/m;", "h", "()Landroidx/room/m;", "m", "(Landroidx/room/m;)V", "service", "Landroidx/room/l;", "Landroidx/room/l;", "getCallback", "()Landroidx/room/l;", "callback", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "stopped", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "getServiceConnection", "()Landroid/content/ServiceConnection;", "serviceConnection", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "setUpRunnable", "removeObserverRunnable", "context", "Landroid/content/Intent;", "serviceIntent", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroidx/room/q;Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f6742a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final q f6743b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f6744c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f6745d;

    /* renamed from: e  reason: collision with root package name */
    private int f6746e;

    /* renamed from: f  reason: collision with root package name */
    public q.c f6747f;

    /* renamed from: g  reason: collision with root package name */
    private m f6748g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final l f6749h = new b(this);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final AtomicBoolean f6750i = new AtomicBoolean(false);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ServiceConnection f6751j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f6752k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Runnable f6753l;

    @Metadata(bv = {}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0014\u0010\n\u001a\u00020\u00078PX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"androidx/room/t$a", "Landroidx/room/q$c;", "", "", "tables", "", "c", "", "b", "()Z", "isRemote", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends q.c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f6754b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(t tVar, String[] strArr) {
            super(strArr);
            this.f6754b = tVar;
        }

        public boolean b() {
            return true;
        }

        public void c(@NotNull Set<String> set) {
            if (!this.f6754b.j().get()) {
                try {
                    m h10 = this.f6754b.h();
                    if (h10 != null) {
                        h10.b(this.f6754b.c(), (String[]) set.toArray(new String[0]));
                    }
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot broadcast invalidation", e10);
                }
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/t$b", "Landroidx/room/l$a;", "", "", "tables", "", "a", "([Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f6755a;

        b(t tVar) {
            this.f6755a = tVar;
        }

        /* access modifiers changed from: private */
        public static final void g(t tVar, String[] strArr) {
            tVar.e().k((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public void a(@NotNull String[] strArr) {
            this.f6755a.d().execute(new u(this.f6755a, strArr));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"androidx/room/t$c", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "onServiceDisconnected", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f6756a;

        c(t tVar) {
            this.f6756a = tVar;
        }

        public void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
            this.f6756a.m(m.a.e(iBinder));
            this.f6756a.d().execute(this.f6756a.i());
        }

        public void onServiceDisconnected(@NotNull ComponentName componentName) {
            this.f6756a.d().execute(this.f6756a.g());
            this.f6756a.m((m) null);
        }
    }

    public t(@NotNull Context context, @NotNull String str, @NotNull Intent intent, @NotNull q qVar, @NotNull Executor executor) {
        this.f6742a = str;
        this.f6743b = qVar;
        this.f6744c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f6745d = applicationContext;
        c cVar = new c(this);
        this.f6751j = cVar;
        this.f6752k = new r(this);
        this.f6753l = new s(this);
        l(new a(this, (String[]) qVar.i().keySet().toArray(new String[0])));
        applicationContext.bindService(intent, cVar, 1);
    }

    /* access modifiers changed from: private */
    public static final void k(t tVar) {
        tVar.f6743b.n(tVar.f());
    }

    /* access modifiers changed from: private */
    public static final void n(t tVar) {
        try {
            m mVar = tVar.f6748g;
            if (mVar != null) {
                tVar.f6746e = mVar.c(tVar.f6749h, tVar.f6742a);
                tVar.f6743b.c(tVar.f());
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    public final int c() {
        return this.f6746e;
    }

    @NotNull
    public final Executor d() {
        return this.f6744c;
    }

    @NotNull
    public final q e() {
        return this.f6743b;
    }

    @NotNull
    public final q.c f() {
        q.c cVar = this.f6747f;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @NotNull
    public final Runnable g() {
        return this.f6753l;
    }

    public final m h() {
        return this.f6748g;
    }

    @NotNull
    public final Runnable i() {
        return this.f6752k;
    }

    @NotNull
    public final AtomicBoolean j() {
        return this.f6750i;
    }

    public final void l(@NotNull q.c cVar) {
        this.f6747f = cVar;
    }

    public final void m(m mVar) {
        this.f6748g = mVar;
    }

    public final void o() {
        if (this.f6750i.compareAndSet(false, true)) {
            this.f6743b.n(f());
            try {
                m mVar = this.f6748g;
                if (mVar != null) {
                    mVar.d(this.f6749h, this.f6746e);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            this.f6745d.unbindService(this.f6751j);
        }
    }
}
