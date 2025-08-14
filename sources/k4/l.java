package k4;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import e4.c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import v3.f;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001\rB\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0010\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0006\u0010\u000e\u001a\u00020\u0005R.\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0000X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010&¨\u0006*"}, d2 = {"Lk4/l;", "Landroid/content/ComponentCallbacks2;", "Le4/c$b;", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "", "level", "onTrimMemory", "onLowMemory", "", "isOnline", "a", "c", "Ljava/lang/ref/WeakReference;", "Lv3/f;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "getImageLoader$coil_base_release", "()Ljava/lang/ref/WeakReference;", "getImageLoader$coil_base_release$annotations", "()V", "imageLoader", "Le4/c;", "b", "Le4/c;", "networkObserver", "Z", "_isOnline", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isShutdown", "Landroid/content/Context;", "e", "Landroid/content/Context;", "context", "()Z", "<init>", "(Lv3/f;Landroid/content/Context;)V", "f", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class l implements ComponentCallbacks2, c.b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f11858f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<f> f11859a;

    /* renamed from: b  reason: collision with root package name */
    private final c f11860b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f11861c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f11862d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private final Context f11863e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lk4/l$a;", "", "", "OFFLINE", "Ljava/lang/String;", "ONLINE", "TAG", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public l(@NotNull f fVar, @NotNull Context context) {
        this.f11863e = context;
        this.f11859a = new WeakReference<>(fVar);
        c a10 = c.f11109a.a(context, this, fVar.i());
        this.f11860b = a10;
        this.f11861c = a10.a();
        context.registerComponentCallbacks(this);
    }

    public void a(boolean z10) {
        String str;
        f fVar = this.f11859a.get();
        if (fVar == null) {
            c();
            return;
        }
        this.f11861c = z10;
        k i10 = fVar.i();
        if (i10 != null && i10.getLevel() <= 4) {
            if (z10) {
                str = "ONLINE";
            } else {
                str = "OFFLINE";
            }
            i10.a("NetworkObserver", 4, str, (Throwable) null);
        }
    }

    public final boolean b() {
        return this.f11861c;
    }

    public final void c() {
        if (!this.f11862d.getAndSet(true)) {
            this.f11863e.unregisterComponentCallbacks(this);
            this.f11860b.shutdown();
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        if (this.f11859a.get() == null) {
            c();
            Unit unit = Unit.f39065a;
        }
    }

    public void onLowMemory() {
        onTrimMemory(80);
    }

    public void onTrimMemory(int i10) {
        f fVar = this.f11859a.get();
        if (fVar != null) {
            fVar.k(i10);
        } else {
            c();
        }
    }
}
