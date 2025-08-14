package v3;

import android.content.Context;
import d4.r;
import d4.x;
import f4.h;
import java.util.Set;
import k4.e;
import k4.i;
import k4.k;
import k4.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import v3.c;
import x3.f;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\u0005J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lv3/d;", "", "Lf4/h;", "request", "Lf4/e;", "b", "Lf4/i;", "a", "(Lf4/h;Lkotlin/coroutines/d;)Ljava/lang/Object;", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public interface d {

    /* renamed from: a  reason: collision with root package name */
    public static final b f15762a = b.f15776a;

    @Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u001c\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010)\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010+\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010$¨\u0006/"}, d2 = {"Lv3/d$a;", "", "Lokhttp3/Call$Factory;", "c", "Lv3/d;", "b", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "applicationContext", "Lokhttp3/Call$Factory;", "callFactory", "Lv3/c$c;", "Lv3/c$c;", "eventListenerFactory", "Lv3/b;", "d", "Lv3/b;", "registry", "Lk4/k;", "e", "Lk4/k;", "logger", "Lf4/c;", "f", "Lf4/c;", "defaults", "", "g", "D", "availableMemoryPercentage", "h", "bitmapPoolPercentage", "", "i", "Z", "addLastModifiedToFileCacheKey", "j", "bitmapPoolingEnabled", "k", "launchInterceptorChainOnMainThread", "l", "trackWeakReferences", "context", "<init>", "(Landroid/content/Context;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Context f15763a;

        /* renamed from: b  reason: collision with root package name */
        private Call.Factory f15764b;

        /* renamed from: c  reason: collision with root package name */
        private c.C0210c f15765c;

        /* renamed from: d  reason: collision with root package name */
        private b f15766d;

        /* renamed from: e  reason: collision with root package name */
        private k f15767e;

        /* renamed from: f  reason: collision with root package name */
        private f4.c f15768f = f4.c.f11159m;

        /* renamed from: g  reason: collision with root package name */
        private double f15769g;

        /* renamed from: h  reason: collision with root package name */
        private double f15770h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f15771i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f15772j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f15773k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f15774l;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/Call$Factory;", "b", "()Lokhttp3/Call$Factory;"}, k = 3, mv = {1, 4, 0})
        /* renamed from: v3.d$a$a  reason: collision with other inner class name */
        static final class C0212a extends t implements Function0<Call.Factory> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f15775l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0212a(a aVar) {
                super(0);
                this.f15775l = aVar;
            }

            @NotNull
            /* renamed from: b */
            public final Call.Factory invoke() {
                return new OkHttpClient.Builder().cache(i.a(this.f15775l.f15763a)).build();
            }
        }

        public a(@NotNull Context context) {
            Context applicationContext = context.getApplicationContext();
            this.f15763a = applicationContext;
            m mVar = m.f11864a;
            this.f15769g = mVar.e(applicationContext);
            this.f15770h = mVar.f();
            this.f15771i = true;
            this.f15772j = true;
            this.f15773k = true;
            this.f15774l = true;
        }

        private final Call.Factory c() {
            return e.l(new C0212a(this));
        }

        @NotNull
        public final d b() {
            double d10;
            x xVar;
            x3.c cVar;
            long b10 = m.f11864a.b(this.f15763a, this.f15769g);
            if (this.f15772j) {
                d10 = this.f15770h;
            } else {
                d10 = 0.0d;
            }
            int i10 = (int) (d10 * ((double) b10));
            int i11 = (int) (b10 - ((long) i10));
            x3.e eVar = new x3.e(i10, (Set) null, (x3.b) null, this.f15767e, 6, (DefaultConstructorMarker) null);
            if (this.f15774l) {
                xVar = new r(this.f15767e);
            } else {
                xVar = d4.d.f10869a;
            }
            x xVar2 = xVar;
            if (this.f15772j) {
                cVar = new f(xVar2, eVar, this.f15767e);
            } else {
                cVar = x3.d.f16104a;
            }
            x3.c cVar2 = cVar;
            d4.t a10 = d4.t.f10962a.a(xVar2, cVar2, i11, this.f15767e);
            Context context = this.f15763a;
            f4.c cVar3 = this.f15768f;
            Call.Factory factory = this.f15764b;
            if (factory == null) {
                factory = c();
            }
            Call.Factory factory2 = factory;
            c.C0210c cVar4 = this.f15765c;
            if (cVar4 == null) {
                cVar4 = c.C0210c.f15759a;
            }
            c.C0210c cVar5 = cVar4;
            b bVar = this.f15766d;
            if (bVar == null) {
                bVar = new b();
            }
            return new f(context, cVar3, eVar, cVar2, a10, xVar2, factory2, cVar5, bVar, this.f15771i, this.f15773k, this.f15767e);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lv3/d$b;", "", "Landroid/content/Context;", "context", "Lv3/d;", "a", "(Landroid/content/Context;)Lv3/d;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f15776a = new b();

        private b() {
        }

        @NotNull
        public final d a(@NotNull Context context) {
            return new a(context).b();
        }
    }

    Object a(@NotNull h hVar, @NotNull kotlin.coroutines.d<? super f4.i> dVar);

    @NotNull
    f4.e b(@NotNull h hVar);
}
