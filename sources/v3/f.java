package v3;

import a4.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import d4.m;
import d4.o;
import d4.s;
import d4.t;
import d4.x;
import f4.h;
import f4.i;
import f4.n;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.k;
import k4.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.k0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import sk.u;
import v3.c;
import z3.g;

@Metadata(bv = {}, d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 f2\u00020\u0001:\u0001\tBi\u0012\u0006\u0010_\u001a\u00020^\u0012\u0006\u0010?\u001a\u00020;\u0012\u0006\u0010D\u001a\u00020@\u0012\u0006\u0010H\u001a\u00020E\u0012\u0006\u0010L\u001a\u00020I\u0012\u0006\u0010P\u001a\u00020M\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010T\u001a\u00020Q\u0012\u0006\u0010b\u001a\u000200\u0012\u0006\u0010c\u001a\u00020U\u0012\u0006\u0010X\u001a\u00020U\u0012\b\u0010]\u001a\u0004\u0018\u00010Y¢\u0006\u0004\bd\u0010eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eR\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\u00020#8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R\u001a\u0010?\u001a\u00020;8\u0016X\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b-\u0010>R\u001a\u0010D\u001a\u00020@8\u0016X\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b)\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0019\u0010]\u001a\u0004\u0018\u00010Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b1\u0010\\\u0002\u0004\n\u0002\b\u0019¨\u0006g"}, d2 = {"Lv3/f;", "Lv3/d;", "Lf4/h;", "request", "Lv3/c;", "eventListener", "", "j", "Lf4/e;", "b", "Lf4/i;", "a", "(Lf4/h;Lkotlin/coroutines/d;)Ljava/lang/Object;", "initialRequest", "", "type", "f", "(Lf4/h;ILkotlin/coroutines/d;)Ljava/lang/Object;", "level", "k", "Lln/m0;", "Lln/m0;", "scope", "Ld4/a;", "c", "Ld4/a;", "delegateService", "Ld4/m;", "d", "Ld4/m;", "memoryCacheService", "Ld4/s;", "e", "Ld4/s;", "requestService", "Ld4/o;", "Ld4/o;", "getMemoryCache", "()Ld4/o;", "memoryCache", "Lz3/g;", "g", "Lz3/g;", "drawableDecoder", "Lk4/l;", "h", "Lk4/l;", "systemCallbacks", "Lv3/b;", "i", "Lv3/b;", "registry", "", "Lb4/b;", "Ljava/util/List;", "interceptors", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isShutdown", "Lf4/c;", "l", "Lf4/c;", "()Lf4/c;", "defaults", "Lx3/a;", "m", "Lx3/a;", "()Lx3/a;", "bitmapPool", "Lx3/c;", "n", "Lx3/c;", "referenceCounter", "Ld4/t;", "o", "Ld4/t;", "strongMemoryCache", "Ld4/x;", "p", "Ld4/x;", "weakMemoryCache", "Lv3/c$c;", "q", "Lv3/c$c;", "eventListenerFactory", "", "r", "Z", "launchInterceptorChainOnMainThread", "Lk4/k;", "s", "Lk4/k;", "()Lk4/k;", "logger", "Landroid/content/Context;", "context", "Lokhttp3/Call$Factory;", "callFactory", "componentRegistry", "addLastModifiedToFileCacheKey", "<init>", "(Landroid/content/Context;Lf4/c;Lx3/a;Lx3/c;Ld4/t;Ld4/x;Lokhttp3/Call$Factory;Lv3/c$c;Lv3/b;ZZLk4/k;)V", "t", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class f implements d {

    /* renamed from: t  reason: collision with root package name */
    public static final b f15777t = new b((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final m0 f15778b = n0.a(v2.b((y1) null, 1, (Object) null).plus(c1.c().b1()).plus(new a(k0.f43805b0, this)));

    /* renamed from: c  reason: collision with root package name */
    private final d4.a f15779c;

    /* renamed from: d  reason: collision with root package name */
    private final m f15780d;

    /* renamed from: e  reason: collision with root package name */
    private final s f15781e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final o f15782f;

    /* renamed from: g  reason: collision with root package name */
    private final g f15783g;

    /* renamed from: h  reason: collision with root package name */
    private final l f15784h;

    /* renamed from: i  reason: collision with root package name */
    private final b f15785i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final List<b4.b> f15786j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicBoolean f15787k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f4.c f15788l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final x3.a f15789m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final x3.c f15790n;

    /* renamed from: o  reason: collision with root package name */
    private final t f15791o;

    /* renamed from: p  reason: collision with root package name */
    private final x f15792p;

    /* renamed from: q  reason: collision with root package name */
    private final c.C0210c f15793q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final boolean f15794r;

    /* renamed from: s  reason: collision with root package name */
    private final k f15795s;

    @Metadata(bv = {}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"v3/f$a", "Lkotlin/coroutines/a;", "Lln/k0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
    public static final class a extends kotlin.coroutines.a implements k0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f15796a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(CoroutineContext.b bVar, f fVar) {
            super(bVar);
            this.f15796a = fVar;
        }

        public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
            k i10 = this.f15796a.i();
            if (i10 != null) {
                k4.f.a(i10, "RealImageLoader", th2);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lv3/f$b;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln/m0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    @kotlin.coroutines.jvm.internal.f(c = "coil.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {119}, m = "invokeSuspend")
    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        private m0 f15797q;

        /* renamed from: r  reason: collision with root package name */
        Object f15798r;

        /* renamed from: s  reason: collision with root package name */
        int f15799s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ f f15800t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ h f15801u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(f fVar, h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f15800t = fVar;
            this.f15801u = hVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            c cVar = new c(this.f15800t, this.f15801u, dVar);
            cVar.f15797q = (m0) obj;
            return cVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((c) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f15799s;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = this.f15797q;
                f fVar = this.f15800t;
                h hVar = this.f15801u;
                this.f15798r = m0Var;
                this.f15799s = 1;
                obj = fVar.f(hVar, 0, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                m0 m0Var2 = (m0) this.f15798r;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i iVar = (i) obj;
            if (!(iVar instanceof f4.f)) {
                return Unit.f39065a;
            }
            throw ((f4.f) iVar).c();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln/m0;", "Lf4/i;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    @kotlin.coroutines.jvm.internal.f(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {140}, m = "invokeSuspend")
    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super i>, Object> {

        /* renamed from: q  reason: collision with root package name */
        private m0 f15802q;

        /* renamed from: r  reason: collision with root package name */
        Object f15803r;

        /* renamed from: s  reason: collision with root package name */
        int f15804s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ f f15805t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ h f15806u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(f fVar, h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f15805t = fVar;
            this.f15806u = hVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            d dVar2 = new d(this.f15805t, this.f15806u, dVar);
            dVar2.f15802q = (m0) obj;
            return dVar2;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((d) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f15804s;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = this.f15802q;
                f fVar = this.f15805t;
                h hVar = this.f15806u;
                this.f15803r = m0Var;
                this.f15804s = 1;
                obj = fVar.f(hVar, 1, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                m0 m0Var2 = (m0) this.f15803r;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H@"}, d2 = {"Lf4/h;", "initialRequest", "", "type", "Lkotlin/coroutines/d;", "Lf4/i;", "continuation", "", "executeMain"}, k = 3, mv = {1, 4, 0})
    @kotlin.coroutines.jvm.internal.f(c = "coil.RealImageLoader", f = "RealImageLoader.kt", l = {292, 181, 300, 302, 313, 330, 341}, m = "executeMain")
    static final class e extends kotlin.coroutines.jvm.internal.d {
        Object A;
        Object B;
        Object C;
        Object D;
        Object E;
        Object F;
        int G;

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f15807q;

        /* renamed from: r  reason: collision with root package name */
        int f15808r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ f f15809s;

        /* renamed from: t  reason: collision with root package name */
        Object f15810t;

        /* renamed from: u  reason: collision with root package name */
        Object f15811u;

        /* renamed from: v  reason: collision with root package name */
        Object f15812v;

        /* renamed from: w  reason: collision with root package name */
        Object f15813w;

        /* renamed from: x  reason: collision with root package name */
        Object f15814x;

        /* renamed from: y  reason: collision with root package name */
        Object f15815y;

        /* renamed from: z  reason: collision with root package name */
        Object f15816z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(f fVar, kotlin.coroutines.d dVar) {
            super(dVar);
            this.f15809s = fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15807q = obj;
            this.f15808r |= Integer.MIN_VALUE;
            return this.f15809s.f((h) null, 0, this);
        }
    }

    public f(@NotNull Context context, @NotNull f4.c cVar, @NotNull x3.a aVar, @NotNull x3.c cVar2, @NotNull t tVar, @NotNull x xVar, @NotNull Call.Factory factory, @NotNull c.C0210c cVar3, @NotNull b bVar, boolean z10, boolean z11, k kVar) {
        Context context2 = context;
        x3.c cVar4 = cVar2;
        t tVar2 = tVar;
        x xVar2 = xVar;
        Call.Factory factory2 = factory;
        k kVar2 = kVar;
        this.f15788l = cVar;
        this.f15789m = aVar;
        this.f15790n = cVar4;
        this.f15791o = tVar2;
        this.f15792p = xVar2;
        this.f15793q = cVar3;
        this.f15794r = z11;
        this.f15795s = kVar2;
        this.f15779c = new d4.a(this, cVar4, kVar2);
        m mVar = new m(cVar4, tVar2, xVar2);
        this.f15780d = mVar;
        s sVar = new s(kVar2);
        this.f15781e = sVar;
        this.f15782f = new o(tVar2, xVar2, cVar4);
        g gVar = new g(g());
        this.f15783g = gVar;
        l lVar = new l(this, context);
        this.f15784h = lVar;
        b d10 = bVar.e().b(new c4.e(), String.class).b(new c4.a(), Uri.class).b(new c4.d(context), Uri.class).b(new c4.c(context), Integer.class).a(new j(factory2), Uri.class).a(new a4.k(factory2), HttpUrl.class).a(new a4.h(z10), File.class).a(new a4.a(context), Uri.class).a(new a4.c(context), Uri.class).a(new a4.l(context, gVar), Uri.class).a(new a4.d(gVar), Drawable.class).a(new a4.b(), Bitmap.class).c(new z3.a(context)).d();
        this.f15785i = d10;
        this.f15786j = z.D0(d10.c(), new b4.a(d10, g(), cVar4, tVar2, mVar, sVar, lVar, gVar, kVar2));
        this.f15787k = new AtomicBoolean(false);
    }

    private final void j(h hVar, c cVar) {
        k kVar = this.f15795s;
        if (kVar != null && kVar.getLevel() <= 4) {
            kVar.a("RealImageLoader", 4, "🏗  Cancelled - " + hVar.l(), (Throwable) null);
        }
        cVar.a(hVar);
        h.b w10 = hVar.w();
        if (w10 != null) {
            w10.a(hVar);
        }
    }

    public Object a(@NotNull h hVar, @NotNull kotlin.coroutines.d<? super i> dVar) {
        if (hVar.G() instanceof h4.c) {
            k4.e.g(((h4.c) hVar.G()).getView()).f((y1) dVar.getContext().get(y1.f43843c0));
        }
        return ln.i.g(c1.c().b1(), new d(this, hVar, (kotlin.coroutines.d) null), dVar);
    }

    @NotNull
    public f4.e b(@NotNull h hVar) {
        y1 d10 = k.d(this.f15778b, (CoroutineContext) null, (o0) null, new c(this, hVar, (kotlin.coroutines.d) null), 3, (Object) null);
        if (hVar.G() instanceof h4.c) {
            return new n(k4.e.g(((h4.c) hVar.G()).getView()).f(d10), (h4.c) hVar.G());
        }
        return new f4.a(d10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v18, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v27, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v16, resolved type: d4.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v40, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v16, resolved type: f4.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v44, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v18, resolved type: d4.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v27, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v18, resolved type: f4.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v32, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v21, resolved type: d4.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v35, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v21, resolved type: f4.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v35, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v23, resolved type: d4.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v38, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v23, resolved type: f4.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v44, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v46, resolved type: java.lang.String} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        r0 = (f4.i) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0350, code lost:
        r16 = " - ";
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0354, code lost:
        r7 = r6;
        r6 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0357, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0358, code lost:
        r19 = " - ";
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x035c, code lost:
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:?, code lost:
        r1 = r14.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0363, code lost:
        r16 = " - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0367, code lost:
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:?, code lost:
        r7 = new v3.g(r15, r14, (kotlin.coroutines.d) null);
        r4.f15810t = r11;
        r4.f15811u = r2;
        r4.G = r3;
        r4.f15812v = r14;
        r4.f15813w = r10;
        r4.f15814x = r12;
        r4.f15815y = r6;
        r4.f15816z = r13;
        r4.A = r0;
        r4.B = r11;
        r4.C = r15;
        r4.f15808r = 4;
        r1 = ln.i.g(r1, r7, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x038a, code lost:
        if (r1 != r5) goto L_0x038d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x038c, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x038d, code lost:
        r25 = r2;
        r2 = r0;
        r0 = r1;
        r1 = r13;
        r13 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:?, code lost:
        r0 = (f4.i) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0399, code lost:
        if ((r6 instanceof f4.m) == false) goto L_0x04af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:?, code lost:
        r0 = ((f4.m) r6).b();
        r8 = ((f4.m) r6).c();
        r15 = r8.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03ad, code lost:
        r18 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:?, code lost:
        r5 = r11.i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03b3, code lost:
        if (r5 == null) goto L_0x03fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x03b5, code lost:
        r19 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:?, code lost:
        r20 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x03be, code lost:
        if (r5.getLevel() > 4) goto L_0x03f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x03c0, code lost:
        r28 = r15;
        r5.a("RealImageLoader", 4, k4.e.b(r15) + " Successful (" + r15.name() + ") - " + r0.l(), (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x03f0, code lost:
        r28 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x03f2, code lost:
        r1 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03f5, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03f6, code lost:
        r5 = r10;
        r15 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x03fb, code lost:
        r20 = r1;
        r19 = r2;
        r28 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:?, code lost:
        k4.e.o(r12, r8);
        r4.f15810t = r11;
        r4.f15811u = r13;
        r4.G = r3;
        r4.f15812v = r14;
        r4.f15813w = r10;
        r4.f15814x = r12;
        r4.f15815y = r7;
        r4.f15816z = r20;
        r4.A = r19;
        r4.B = r6;
        r4.C = r11;
        r4.D = r0;
        r4.E = r8;
        r4.F = r28;
        r4.f15808r = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0430, code lost:
        r15 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0432, code lost:
        if (r12.f((f4.m) r6, r4) != r15) goto L_0x0435;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0434, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0435, code lost:
        r2 = r8;
        r5 = r10;
        r1 = r11;
        r10 = r6;
        r6 = r1;
        r11 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        r5.b(r0, r2);
        r7 = r0.w();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0442, code lost:
        if (r7 == null) goto L_0x0449;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0444, code lost:
        r7.b(r0, r2);
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:?, code lost:
        r0 = e(r6);
        r2 = ((f4.m) r10).a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0454, code lost:
        if (r2 == null) goto L_0x0469;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0458, code lost:
        if ((r2 instanceof android.graphics.drawable.BitmapDrawable) == false) goto L_0x0469;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x045a, code lost:
        r2 = ((android.graphics.drawable.BitmapDrawable) r2).getBitmap();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0460, code lost:
        if (r2 == null) goto L_0x0469;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0462, code lost:
        kotlin.coroutines.jvm.internal.b.a(r0.b(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0469, code lost:
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x046b, code lost:
        r6 = r10;
        r7 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x046f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0470, code lost:
        r10 = r5;
        r6 = r11;
        r2 = r13;
        r5 = r15;
        r19 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0479, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x047a, code lost:
        r7 = r11;
        r11 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x047d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x047e, code lost:
        r15 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0481, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0482, code lost:
        r15 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0483, code lost:
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0484, code lost:
        r10 = r6;
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x04af, code lost:
        r15 = r5;
        r5 = r2;
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x04b4, code lost:
        if ((r6 instanceof f4.f) == false) goto L_0x057f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x04b6, code lost:
        r0 = ((f4.f) r6).b();
        r1 = r11.i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x04c1, code lost:
        if (r1 == null) goto L_0x051f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x04c7, code lost:
        r18 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x04ca, code lost:
        if (r1.getLevel() > 4) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x04cc, code lost:
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:?, code lost:
        r8 = new java.lang.StringBuilder();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x04d1, code lost:
        r15 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x04d3, code lost:
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:?, code lost:
        r8.append(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x04d6, code lost:
        r17 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:?, code lost:
        r8.append(r0.l());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x04df, code lost:
        r15 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x04e1, code lost:
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:?, code lost:
        r8.append(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x04e8, code lost:
        r19 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x04ea, code lost:
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:?, code lost:
        r8.append(((f4.f) r6).c());
        r16 = r5;
        r1.a("RealImageLoader", 4, r8.toString(), (java.lang.Throwable) null);
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x04fd, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x04fe, code lost:
        r19 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0501, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0502, code lost:
        r17 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0505, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x0506, code lost:
        r19 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0509, code lost:
        r19 = r16;
        r16 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x050d, code lost:
        r1 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0510, code lost:
        r0 = th;
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0511, code lost:
        r6 = r7;
        r2 = r13;
        r5 = r18;
        r19 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0517, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0518, code lost:
        r19 = r16;
        r6 = r7;
        r2 = r13;
        r5 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x051f, code lost:
        r18 = r15;
        r19 = r16;
        r16 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:?, code lost:
        k4.e.o(r12, (f4.i.a) null);
        r4.f15810t = r11;
        r4.f15811u = r13;
        r4.G = r3;
        r4.f15812v = r14;
        r4.f15813w = r10;
        r4.f15814x = r12;
        r4.f15815y = r7;
        r4.f15816z = r2;
        r4.A = r16;
        r4.B = r6;
        r4.C = r11;
        r4.D = r0;
        r4.f15808r = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x054d, code lost:
        r5 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x054f, code lost:
        if (r12.b((f4.f) r6, r4) != r5) goto L_0x0552;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0551, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0552, code lost:
        r2 = r0;
        r15 = r3;
        r3 = r6;
        r6 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:?, code lost:
        r10.d(r2, ((f4.f) r3).c());
        r0 = r2.w();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0564, code lost:
        if (r0 == null) goto L_0x0572;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0566, code lost:
        r0.d(r2, ((f4.f) r3).c());
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x0572, code lost:
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0574, code lost:
        r7 = r6;
        r6 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0577, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0578, code lost:
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x057b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x057c, code lost:
        r5 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x057f, code lost:
        r7.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0582, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0583, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0584, code lost:
        r5 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0586, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0587, code lost:
        r19 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0589, code lost:
        r6 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x058c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x058d, code lost:
        r19 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0591, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0594, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0595, code lost:
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0599, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x059a, code lost:
        r19 = " - ";
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x059f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x05a0, code lost:
        r19 = " - ";
        r17 = "🚨 Failed - ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:?, code lost:
        r1 = r11.f15790n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x05a6, code lost:
        if (r13 != null) goto L_0x05a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x05a8, code lost:
        r1.b(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x05ab, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x05ac, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0278, code lost:
        r25 = r11;
        r11 = r6;
        r6 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x027e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x027f, code lost:
        r19 = " - ";
        r17 = "🚨 Failed - ";
        r25 = r11;
        r11 = r6;
        r6 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        r0 = r11.f15780d.a(r14.C());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x029e, code lost:
        if (r0 == null) goto L_0x02a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02a4, code lost:
        r13 = r0.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x02a6, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        k4.e.o(r12, (f4.i.a) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02ab, code lost:
        if (r13 == null) goto L_0x02bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02ad, code lost:
        r15 = new android.graphics.drawable.BitmapDrawable(r14.k().getResources(), r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02bb, code lost:
        r15 = r14.B();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02bf, code lost:
        r12.e(r15, r13);
        r10.c(r14);
        r0 = r14.w();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02c9, code lost:
        if (r0 == null) goto L_0x02d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02cb, code lost:
        r0.c(r14);
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        r0 = r11.f15790n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02d2, code lost:
        if (r13 == null) goto L_0x02d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02d4, code lost:
        r0.b(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02d7, code lost:
        r10.l(r14);
        r0 = r14.F();
        r4.f15810t = r11;
        r4.f15811u = r2;
        r4.G = r3;
        r4.f15812v = r14;
        r4.f15813w = r10;
        r4.f15814x = r12;
        r4.f15815y = r6;
        r4.f15816z = r13;
        r4.f15808r = 2;
        r0 = r0.b(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02f5, code lost:
        if (r0 != r5) goto L_0x02f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02f7, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02f8, code lost:
        r0 = (g4.g) r0;
        r10.p(r14, r0);
        r15 = new kotlin.jvm.internal.m0();
        r19 = c(r11);
        r15.f39149a = new b4.c(r14, r3, r19, 0, r14, r0, r13, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0321, code lost:
        if (d(r11) == false) goto L_0x035f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0323, code lost:
        r4.f15810t = r11;
        r4.f15811u = r2;
        r4.G = r3;
        r4.f15812v = r14;
        r4.f15813w = r10;
        r4.f15814x = r12;
        r4.f15815y = r6;
        r4.f15816z = r13;
        r4.A = r0;
        r4.B = r11;
        r4.C = r15;
        r4.f15808r = 3;
        r1 = r15.f39149a.g(r14, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0344, code lost:
        if (r1 != r5) goto L_0x0347;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0346, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0347, code lost:
        r25 = r2;
        r2 = r0;
        r0 = r1;
        r1 = r13;
        r13 = r25;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x05c6 A[Catch:{ all -> 0x0657 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x0653 A[SYNTHETIC, Splitter:B:291:0x0653] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ java.lang.Object f(@org.jetbrains.annotations.NotNull f4.h r28, int r29, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super f4.i> r30) {
        /*
            r27 = this;
            r1 = r27
            r2 = r28
            r3 = r29
            r0 = r30
            boolean r4 = r0 instanceof v3.f.e
            if (r4 == 0) goto L_0x001b
            r4 = r0
            v3.f$e r4 = (v3.f.e) r4
            int r5 = r4.f15808r
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.f15808r = r5
            goto L_0x0020
        L_0x001b:
            v3.f$e r4 = new v3.f$e
            r4.<init>(r1, r0)
        L_0x0020:
            java.lang.Object r0 = r4.f15807q
            java.lang.Object r5 = vk.d.f()
            int r6 = r4.f15808r
            java.lang.String r7 = " - "
            java.lang.String r8 = "🚨 Failed - "
            java.lang.String r9 = "RealImageLoader"
            switch(r6) {
                case 0: goto L_0x01fa;
                case 1: goto L_0x01bf;
                case 2: goto L_0x017f;
                case 3: goto L_0x0141;
                case 4: goto L_0x0109;
                case 5: goto L_0x00af;
                case 6: goto L_0x0069;
                case 7: goto L_0x0039;
                default: goto L_0x0031;
            }
        L_0x0031:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0039:
            java.lang.Object r2 = r4.C
            f4.h r2 = (f4.h) r2
            java.lang.Object r3 = r4.B
            v3.f r3 = (v3.f) r3
            java.lang.Object r3 = r4.A
            f4.f r3 = (f4.f) r3
            java.lang.Object r5 = r4.f15816z
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f15815y
            coil.memory.RequestDelegate r5 = (coil.memory.RequestDelegate) r5
            java.lang.Object r6 = r4.f15814x
            d4.u r6 = (d4.u) r6
            java.lang.Object r6 = r4.f15813w
            v3.c r6 = (v3.c) r6
            java.lang.Object r7 = r4.f15812v
            f4.h r7 = (f4.h) r7
            java.lang.Object r7 = r4.f15811u
            f4.h r7 = (f4.h) r7
            java.lang.Object r4 = r4.f15810t
            v3.f r4 = (v3.f) r4
            sk.u.b(r0)     // Catch:{ all -> 0x0066 }
            goto L_0x0637
        L_0x0066:
            r0 = move-exception
            goto L_0x0659
        L_0x0069:
            java.lang.Object r2 = r4.D
            f4.h r2 = (f4.h) r2
            java.lang.Object r3 = r4.C
            v3.f r3 = (v3.f) r3
            java.lang.Object r3 = r4.B
            f4.i r3 = (f4.i) r3
            java.lang.Object r6 = r4.A
            g4.g r6 = (g4.g) r6
            java.lang.Object r6 = r4.f15816z
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            java.lang.Object r6 = r4.f15815y
            coil.memory.RequestDelegate r6 = (coil.memory.RequestDelegate) r6
            java.lang.Object r12 = r4.f15814x
            d4.u r12 = (d4.u) r12
            java.lang.Object r13 = r4.f15813w
            v3.c r13 = (v3.c) r13
            java.lang.Object r14 = r4.f15812v
            f4.h r14 = (f4.h) r14
            int r15 = r4.G
            java.lang.Object r10 = r4.f15811u
            f4.h r10 = (f4.h) r10
            java.lang.Object r11 = r4.f15810t
            v3.f r11 = (v3.f) r11
            sk.u.b(r0)     // Catch:{ all -> 0x00a5 }
            r19 = r7
            r17 = r8
            r25 = r13
            r13 = r10
            r10 = r25
            goto L_0x0556
        L_0x00a5:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r2 = r10
            r10 = r13
        L_0x00ac:
            r3 = r15
            goto L_0x05c2
        L_0x00af:
            java.lang.Object r2 = r4.F
            z3.b r2 = (z3.b) r2
            java.lang.Object r2 = r4.E
            f4.i$a r2 = (f4.i.a) r2
            java.lang.Object r3 = r4.D
            f4.h r3 = (f4.h) r3
            java.lang.Object r6 = r4.C
            v3.f r6 = (v3.f) r6
            java.lang.Object r10 = r4.B
            f4.i r10 = (f4.i) r10
            java.lang.Object r11 = r4.A
            g4.g r11 = (g4.g) r11
            java.lang.Object r11 = r4.f15816z
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            java.lang.Object r11 = r4.f15815y
            coil.memory.RequestDelegate r11 = (coil.memory.RequestDelegate) r11
            java.lang.Object r12 = r4.f15814x
            d4.u r12 = (d4.u) r12
            java.lang.Object r13 = r4.f15813w
            v3.c r13 = (v3.c) r13
            java.lang.Object r14 = r4.f15812v
            f4.h r14 = (f4.h) r14
            int r15 = r4.G
            r28 = r2
            java.lang.Object r2 = r4.f15811u
            f4.h r2 = (f4.h) r2
            r29 = r2
            java.lang.Object r2 = r4.f15810t
            v3.f r2 = (v3.f) r2
            sk.u.b(r0)     // Catch:{ all -> 0x00fb }
            r1 = r2
            r0 = r3
            r16 = r7
            r17 = r8
            r3 = r15
            r2 = r28
            r15 = r5
            r5 = r13
            r13 = r29
            goto L_0x043b
        L_0x00fb:
            r0 = move-exception
            r16 = r7
            r17 = r8
            r7 = r11
            r3 = r15
            r11 = r2
            r15 = r5
            r5 = r13
            r13 = r29
            goto L_0x0486
        L_0x0109:
            java.lang.Object r2 = r4.C
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r4.B
            v3.f r2 = (v3.f) r2
            java.lang.Object r2 = r4.A
            g4.g r2 = (g4.g) r2
            java.lang.Object r3 = r4.f15816z
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            java.lang.Object r6 = r4.f15815y
            coil.memory.RequestDelegate r6 = (coil.memory.RequestDelegate) r6
            java.lang.Object r10 = r4.f15814x
            r12 = r10
            d4.u r12 = (d4.u) r12
            java.lang.Object r10 = r4.f15813w
            v3.c r10 = (v3.c) r10
            java.lang.Object r11 = r4.f15812v
            r14 = r11
            f4.h r14 = (f4.h) r14
            int r11 = r4.G
            java.lang.Object r13 = r4.f15811u
            f4.h r13 = (f4.h) r13
            java.lang.Object r15 = r4.f15810t
            v3.f r15 = (v3.f) r15
            sk.u.b(r0)     // Catch:{ all -> 0x0175 }
            r1 = r3
            r16 = r7
            r17 = r8
            r3 = r11
            r11 = r15
            goto L_0x0394
        L_0x0141:
            java.lang.Object r2 = r4.C
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r2 = r4.B
            v3.f r2 = (v3.f) r2
            java.lang.Object r2 = r4.A
            g4.g r2 = (g4.g) r2
            java.lang.Object r3 = r4.f15816z
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            java.lang.Object r6 = r4.f15815y
            coil.memory.RequestDelegate r6 = (coil.memory.RequestDelegate) r6
            java.lang.Object r10 = r4.f15814x
            r12 = r10
            d4.u r12 = (d4.u) r12
            java.lang.Object r10 = r4.f15813w
            v3.c r10 = (v3.c) r10
            java.lang.Object r11 = r4.f15812v
            r14 = r11
            f4.h r14 = (f4.h) r14
            int r11 = r4.G
            java.lang.Object r13 = r4.f15811u
            f4.h r13 = (f4.h) r13
            java.lang.Object r15 = r4.f15810t
            v3.f r15 = (v3.f) r15
            sk.u.b(r0)     // Catch:{ all -> 0x0175 }
            r1 = r3
            r3 = r11
            r11 = r15
            goto L_0x034e
        L_0x0175:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r3 = r11
            r2 = r13
            r11 = r15
            goto L_0x05c2
        L_0x017f:
            java.lang.Object r2 = r4.f15816z
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            java.lang.Object r3 = r4.f15815y
            coil.memory.RequestDelegate r3 = (coil.memory.RequestDelegate) r3
            java.lang.Object r6 = r4.f15814x
            r12 = r6
            d4.u r12 = (d4.u) r12
            java.lang.Object r6 = r4.f15813w
            v3.c r6 = (v3.c) r6
            java.lang.Object r10 = r4.f15812v
            r14 = r10
            f4.h r14 = (f4.h) r14
            int r10 = r4.G
            java.lang.Object r11 = r4.f15811u
            f4.h r11 = (f4.h) r11
            java.lang.Object r13 = r4.f15810t
            v3.f r13 = (v3.f) r13
            sk.u.b(r0)     // Catch:{ all -> 0x01b0 }
            r25 = r13
            r13 = r2
            r2 = r11
            r11 = r25
            r26 = r6
            r6 = r3
            r3 = r10
            r10 = r26
            goto L_0x02f8
        L_0x01b0:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r2 = r11
            r11 = r13
            r25 = r6
            r6 = r3
            r3 = r10
            r10 = r25
            goto L_0x05c2
        L_0x01bf:
            java.lang.Object r2 = r4.f15816z
            androidx.lifecycle.m r2 = (androidx.lifecycle.m) r2
            java.lang.Object r2 = r4.f15815y
            coil.memory.RequestDelegate r2 = (coil.memory.RequestDelegate) r2
            java.lang.Object r3 = r4.f15814x
            r12 = r3
            d4.u r12 = (d4.u) r12
            java.lang.Object r3 = r4.f15813w
            v3.c r3 = (v3.c) r3
            java.lang.Object r6 = r4.f15812v
            r14 = r6
            f4.h r14 = (f4.h) r14
            int r6 = r4.G
            java.lang.Object r10 = r4.f15811u
            f4.h r10 = (f4.h) r10
            java.lang.Object r11 = r4.f15810t
            v3.f r11 = (v3.f) r11
            sk.u.b(r0)     // Catch:{ all -> 0x01ec }
            r25 = r11
            r11 = r2
            r2 = r10
            r10 = r3
            r3 = r6
            r6 = r25
            goto L_0x0276
        L_0x01ec:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r25 = r6
            r6 = r2
            r2 = r10
            r10 = r3
            r3 = r25
            goto L_0x05c2
        L_0x01fa:
            sk.u.b(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f15787k
            boolean r0 = r0.get()
            r6 = 1
            r0 = r0 ^ r6
            if (r0 == 0) goto L_0x065d
            r10 = 0
            f4.h$a r0 = f4.h.K(r2, r10, r6, r10)
            f4.c r10 = r27.h()
            f4.h$a r0 = r0.c(r10)
            f4.h r14 = r0.a()
            v3.c$c r0 = r1.f15793q
            v3.c r10 = r0.a(r14)
            d4.a r0 = r1.f15779c
            h4.b r11 = r14.G()
            d4.u r12 = r0.b(r11, r3, r10)
            d4.a r0 = r1.f15779c
            kotlin.coroutines.CoroutineContext r11 = r4.getContext()
            ln.y1$b r13 = ln.y1.f43843c0
            kotlin.coroutines.CoroutineContext$Element r11 = r11.get(r13)
            ln.y1 r11 = (ln.y1) r11
            coil.memory.RequestDelegate r11 = r0.a(r14, r12, r11)
            java.lang.Object r0 = r14.l()     // Catch:{ all -> 0x05ba }
            f4.j r13 = f4.j.f11247a     // Catch:{ all -> 0x05ba }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r13)     // Catch:{ all -> 0x05ba }
            if (r0 != 0) goto L_0x05ae
            if (r3 != 0) goto L_0x0292
            androidx.lifecycle.m r0 = r14.v()     // Catch:{ all -> 0x028a }
            androidx.lifecycle.m$b r13 = r0.b()     // Catch:{ all -> 0x028a }
            androidx.lifecycle.m$b r15 = androidx.lifecycle.m.b.STARTED     // Catch:{ all -> 0x028a }
            boolean r13 = r13.isAtLeast(r15)     // Catch:{ all -> 0x028a }
            if (r13 == 0) goto L_0x025c
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x028a }
            r6 = r1
            goto L_0x0278
        L_0x025c:
            r4.f15810t = r1     // Catch:{ all -> 0x028a }
            r4.f15811u = r2     // Catch:{ all -> 0x028a }
            r4.G = r3     // Catch:{ all -> 0x028a }
            r4.f15812v = r14     // Catch:{ all -> 0x028a }
            r4.f15813w = r10     // Catch:{ all -> 0x028a }
            r4.f15814x = r12     // Catch:{ all -> 0x028a }
            r4.f15815y = r11     // Catch:{ all -> 0x028a }
            r4.f15816z = r0     // Catch:{ all -> 0x028a }
            r4.f15808r = r6     // Catch:{ all -> 0x028a }
            java.lang.Object r0 = coil.util.Lifecycles.a(r0, r4)     // Catch:{ all -> 0x028a }
            if (r0 != r5) goto L_0x0275
            return r5
        L_0x0275:
            r6 = r1
        L_0x0276:
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x027e }
        L_0x0278:
            r25 = r11
            r11 = r6
            r6 = r25
            goto L_0x0294
        L_0x027e:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r25 = r11
            r11 = r6
            r6 = r25
            goto L_0x05c2
        L_0x028a:
            r0 = move-exception
            r19 = r7
            r17 = r8
            r6 = r11
            goto L_0x0476
        L_0x0292:
            r6 = r11
            r11 = r1
        L_0x0294:
            d4.m r0 = r11.f15780d     // Catch:{ all -> 0x0599 }
            d4.l r13 = r14.C()     // Catch:{ all -> 0x0599 }
            d4.o$a r0 = r0.a(r13)     // Catch:{ all -> 0x0599 }
            if (r0 == 0) goto L_0x02a6
            android.graphics.Bitmap r0 = r0.b()     // Catch:{ all -> 0x0599 }
            r13 = r0
            goto L_0x02a7
        L_0x02a6:
            r13 = 0
        L_0x02a7:
            r15 = 0
            k4.e.o(r12, r15)     // Catch:{ all -> 0x059f }
            if (r13 == 0) goto L_0x02bb
            android.content.Context r0 = r14.k()     // Catch:{ all -> 0x059f }
            android.content.res.Resources r0 = r0.getResources()     // Catch:{ all -> 0x059f }
            android.graphics.drawable.BitmapDrawable r15 = new android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x059f }
            r15.<init>(r0, r13)     // Catch:{ all -> 0x059f }
            goto L_0x02bf
        L_0x02bb:
            android.graphics.drawable.Drawable r15 = r14.B()     // Catch:{ all -> 0x059f }
        L_0x02bf:
            r12.e(r15, r13)     // Catch:{ all -> 0x059f }
            r10.c(r14)     // Catch:{ all -> 0x059f }
            f4.h$b r0 = r14.w()     // Catch:{ all -> 0x059f }
            if (r0 == 0) goto L_0x02d0
            r0.c(r14)     // Catch:{ all -> 0x059f }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x059f }
        L_0x02d0:
            x3.c r0 = r11.f15790n     // Catch:{ all -> 0x0599 }
            if (r13 == 0) goto L_0x02d7
            r0.b(r13)     // Catch:{ all -> 0x0599 }
        L_0x02d7:
            r10.l(r14)     // Catch:{ all -> 0x0599 }
            g4.h r0 = r14.F()     // Catch:{ all -> 0x0599 }
            r4.f15810t = r11     // Catch:{ all -> 0x0599 }
            r4.f15811u = r2     // Catch:{ all -> 0x0599 }
            r4.G = r3     // Catch:{ all -> 0x0599 }
            r4.f15812v = r14     // Catch:{ all -> 0x0599 }
            r4.f15813w = r10     // Catch:{ all -> 0x0599 }
            r4.f15814x = r12     // Catch:{ all -> 0x0599 }
            r4.f15815y = r6     // Catch:{ all -> 0x0599 }
            r4.f15816z = r13     // Catch:{ all -> 0x0599 }
            r15 = 2
            r4.f15808r = r15     // Catch:{ all -> 0x0599 }
            java.lang.Object r0 = r0.b(r4)     // Catch:{ all -> 0x0599 }
            if (r0 != r5) goto L_0x02f8
            return r5
        L_0x02f8:
            g4.g r0 = (g4.g) r0     // Catch:{ all -> 0x0599 }
            r10.p(r14, r0)     // Catch:{ all -> 0x0599 }
            kotlin.jvm.internal.m0 r15 = new kotlin.jvm.internal.m0     // Catch:{ all -> 0x0599 }
            r15.<init>()     // Catch:{ all -> 0x0599 }
            b4.c r1 = new b4.c     // Catch:{ all -> 0x0599 }
            java.util.List r19 = r11.f15786j     // Catch:{ all -> 0x0599 }
            r20 = 0
            r16 = r1
            r17 = r14
            r18 = r3
            r21 = r14
            r22 = r0
            r23 = r13
            r24 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0599 }
            r15.f39149a = r1     // Catch:{ all -> 0x0599 }
            boolean r1 = r11.f15794r     // Catch:{ all -> 0x0599 }
            if (r1 == 0) goto L_0x035f
            T r1 = r15.f39149a     // Catch:{ all -> 0x0599 }
            b4.c r1 = (b4.c) r1     // Catch:{ all -> 0x0599 }
            r4.f15810t = r11     // Catch:{ all -> 0x0599 }
            r4.f15811u = r2     // Catch:{ all -> 0x0599 }
            r4.G = r3     // Catch:{ all -> 0x0599 }
            r4.f15812v = r14     // Catch:{ all -> 0x0599 }
            r4.f15813w = r10     // Catch:{ all -> 0x0599 }
            r4.f15814x = r12     // Catch:{ all -> 0x0599 }
            r4.f15815y = r6     // Catch:{ all -> 0x0599 }
            r4.f15816z = r13     // Catch:{ all -> 0x0599 }
            r4.A = r0     // Catch:{ all -> 0x0599 }
            r4.B = r11     // Catch:{ all -> 0x0599 }
            r4.C = r15     // Catch:{ all -> 0x0599 }
            r15 = 3
            r4.f15808r = r15     // Catch:{ all -> 0x0599 }
            java.lang.Object r1 = r1.g(r14, r4)     // Catch:{ all -> 0x0599 }
            if (r1 != r5) goto L_0x0347
            return r5
        L_0x0347:
            r25 = r2
            r2 = r0
            r0 = r1
            r1 = r13
            r13 = r25
        L_0x034e:
            f4.i r0 = (f4.i) r0     // Catch:{ all -> 0x0357 }
            r16 = r7
            r17 = r8
        L_0x0354:
            r7 = r6
            r6 = r0
            goto L_0x0397
        L_0x0357:
            r0 = move-exception
            r19 = r7
            r17 = r8
        L_0x035c:
            r2 = r13
            goto L_0x05c2
        L_0x035f:
            ln.j0 r1 = r14.q()     // Catch:{ all -> 0x0599 }
            r16 = r7
            v3.g r7 = new v3.g     // Catch:{ all -> 0x0594 }
            r17 = r8
            r8 = 0
            r7.<init>(r15, r14, r8)     // Catch:{ all -> 0x0591 }
            r4.f15810t = r11     // Catch:{ all -> 0x0591 }
            r4.f15811u = r2     // Catch:{ all -> 0x0591 }
            r4.G = r3     // Catch:{ all -> 0x0591 }
            r4.f15812v = r14     // Catch:{ all -> 0x0591 }
            r4.f15813w = r10     // Catch:{ all -> 0x0591 }
            r4.f15814x = r12     // Catch:{ all -> 0x0591 }
            r4.f15815y = r6     // Catch:{ all -> 0x0591 }
            r4.f15816z = r13     // Catch:{ all -> 0x0591 }
            r4.A = r0     // Catch:{ all -> 0x0591 }
            r4.B = r11     // Catch:{ all -> 0x0591 }
            r4.C = r15     // Catch:{ all -> 0x0591 }
            r8 = 4
            r4.f15808r = r8     // Catch:{ all -> 0x0591 }
            java.lang.Object r1 = ln.i.g(r1, r7, r4)     // Catch:{ all -> 0x0591 }
            if (r1 != r5) goto L_0x038d
            return r5
        L_0x038d:
            r25 = r2
            r2 = r0
            r0 = r1
            r1 = r13
            r13 = r25
        L_0x0394:
            f4.i r0 = (f4.i) r0     // Catch:{ all -> 0x058c }
            goto L_0x0354
        L_0x0397:
            boolean r0 = r6 instanceof f4.m     // Catch:{ all -> 0x0586 }
            if (r0 == 0) goto L_0x04af
            r0 = r6
            f4.m r0 = (f4.m) r0     // Catch:{ all -> 0x0481 }
            f4.h r0 = r0.b()     // Catch:{ all -> 0x0481 }
            r8 = r6
            f4.m r8 = (f4.m) r8     // Catch:{ all -> 0x0481 }
            f4.i$a r8 = r8.c()     // Catch:{ all -> 0x0481 }
            z3.b r15 = r8.a()     // Catch:{ all -> 0x0481 }
            r18 = r5
            k4.k r5 = r11.i()     // Catch:{ all -> 0x047d }
            if (r5 == 0) goto L_0x03fb
            r19 = r2
            int r2 = r5.getLevel()     // Catch:{ all -> 0x03f5 }
            r20 = r1
            r1 = 4
            if (r2 > r1) goto L_0x03f0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x03f5 }
            r1.<init>()     // Catch:{ all -> 0x03f5 }
            java.lang.String r2 = k4.e.b(r15)     // Catch:{ all -> 0x03f5 }
            r1.append(r2)     // Catch:{ all -> 0x03f5 }
            java.lang.String r2 = " Successful ("
            r1.append(r2)     // Catch:{ all -> 0x03f5 }
            java.lang.String r2 = r15.name()     // Catch:{ all -> 0x03f5 }
            r1.append(r2)     // Catch:{ all -> 0x03f5 }
            java.lang.String r2 = ") - "
            r1.append(r2)     // Catch:{ all -> 0x03f5 }
            java.lang.Object r2 = r0.l()     // Catch:{ all -> 0x03f5 }
            r1.append(r2)     // Catch:{ all -> 0x03f5 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x03f5 }
            r28 = r15
            r2 = 4
            r15 = 0
            r5.a(r9, r2, r1, r15)     // Catch:{ all -> 0x03f5 }
            goto L_0x03f2
        L_0x03f0:
            r28 = r15
        L_0x03f2:
            kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x03f5 }
            goto L_0x0401
        L_0x03f5:
            r0 = move-exception
            r5 = r10
            r15 = r18
            goto L_0x0484
        L_0x03fb:
            r20 = r1
            r19 = r2
            r28 = r15
        L_0x0401:
            k4.e.o(r12, r8)     // Catch:{ all -> 0x047d }
            r1 = r6
            f4.m r1 = (f4.m) r1     // Catch:{ all -> 0x047d }
            r4.f15810t = r11     // Catch:{ all -> 0x047d }
            r4.f15811u = r13     // Catch:{ all -> 0x047d }
            r4.G = r3     // Catch:{ all -> 0x047d }
            r4.f15812v = r14     // Catch:{ all -> 0x047d }
            r4.f15813w = r10     // Catch:{ all -> 0x047d }
            r4.f15814x = r12     // Catch:{ all -> 0x047d }
            r4.f15815y = r7     // Catch:{ all -> 0x047d }
            r2 = r20
            r4.f15816z = r2     // Catch:{ all -> 0x047d }
            r5 = r19
            r4.A = r5     // Catch:{ all -> 0x047d }
            r4.B = r6     // Catch:{ all -> 0x047d }
            r4.C = r11     // Catch:{ all -> 0x047d }
            r4.D = r0     // Catch:{ all -> 0x047d }
            r4.E = r8     // Catch:{ all -> 0x047d }
            r2 = r28
            r4.F = r2     // Catch:{ all -> 0x047d }
            r2 = 5
            r4.f15808r = r2     // Catch:{ all -> 0x047d }
            java.lang.Object r1 = r12.f(r1, r4)     // Catch:{ all -> 0x047d }
            r15 = r18
            if (r1 != r15) goto L_0x0435
            return r15
        L_0x0435:
            r2 = r8
            r5 = r10
            r1 = r11
            r10 = r6
            r6 = r1
            r11 = r7
        L_0x043b:
            r5.b(r0, r2)     // Catch:{ all -> 0x0479 }
            f4.h$b r7 = r0.w()     // Catch:{ all -> 0x0479 }
            if (r7 == 0) goto L_0x0449
            r7.b(r0, r2)     // Catch:{ all -> 0x0479 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0479 }
        L_0x0449:
            x3.c r0 = r6.f15790n     // Catch:{ all -> 0x046f }
            r2 = r10
            f4.m r2 = (f4.m) r2     // Catch:{ all -> 0x046f }
            android.graphics.drawable.Drawable r2 = r2.a()     // Catch:{ all -> 0x046f }
            if (r2 == 0) goto L_0x0469
            boolean r6 = r2 instanceof android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x046f }
            if (r6 == 0) goto L_0x0469
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2     // Catch:{ all -> 0x046f }
            android.graphics.Bitmap r2 = r2.getBitmap()     // Catch:{ all -> 0x046f }
            if (r2 == 0) goto L_0x0469
            boolean r0 = r0.b(r2)     // Catch:{ all -> 0x046f }
            kotlin.coroutines.jvm.internal.b.a(r0)     // Catch:{ all -> 0x046f }
        L_0x0469:
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x046f }
            r6 = r10
            r7 = r11
            goto L_0x057f
        L_0x046f:
            r0 = move-exception
            r10 = r5
            r6 = r11
            r2 = r13
            r5 = r15
            r19 = r16
        L_0x0476:
            r11 = r1
            goto L_0x05c2
        L_0x0479:
            r0 = move-exception
            r7 = r11
            r11 = r1
            goto L_0x0486
        L_0x047d:
            r0 = move-exception
            r15 = r18
            goto L_0x0483
        L_0x0481:
            r0 = move-exception
            r15 = r5
        L_0x0483:
            r5 = r10
        L_0x0484:
            r10 = r6
            r6 = r11
        L_0x0486:
            x3.c r1 = r6.f15790n     // Catch:{ all -> 0x04a6 }
            f4.m r10 = (f4.m) r10     // Catch:{ all -> 0x04a6 }
            android.graphics.drawable.Drawable r2 = r10.a()     // Catch:{ all -> 0x04a6 }
            if (r2 == 0) goto L_0x04a5
            boolean r6 = r2 instanceof android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x04a6 }
            if (r6 == 0) goto L_0x04a5
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2     // Catch:{ all -> 0x04a6 }
            android.graphics.Bitmap r2 = r2.getBitmap()     // Catch:{ all -> 0x04a6 }
            if (r2 == 0) goto L_0x04a5
            boolean r1 = r1.b(r2)     // Catch:{ all -> 0x04a6 }
            kotlin.coroutines.jvm.internal.b.a(r1)     // Catch:{ all -> 0x04a6 }
        L_0x04a5:
            throw r0     // Catch:{ all -> 0x04a6 }
        L_0x04a6:
            r0 = move-exception
            r10 = r5
            r6 = r7
            r2 = r13
            r5 = r15
        L_0x04ab:
            r19 = r16
            goto L_0x05c2
        L_0x04af:
            r15 = r5
            r5 = r2
            r2 = r1
            boolean r0 = r6 instanceof f4.f     // Catch:{ all -> 0x0583 }
            if (r0 == 0) goto L_0x057f
            r0 = r6
            f4.f r0 = (f4.f) r0     // Catch:{ all -> 0x0583 }
            f4.h r0 = r0.b()     // Catch:{ all -> 0x0583 }
            k4.k r1 = r11.i()     // Catch:{ all -> 0x0583 }
            if (r1 == 0) goto L_0x051f
            int r8 = r1.getLevel()     // Catch:{ all -> 0x0517 }
            r18 = r15
            r15 = 4
            if (r8 > r15) goto L_0x0509
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0505 }
            r8.<init>()     // Catch:{ all -> 0x0505 }
            r15 = r17
            r8.append(r15)     // Catch:{ all -> 0x0501 }
            r17 = r15
            java.lang.Object r15 = r0.l()     // Catch:{ all -> 0x0505 }
            r8.append(r15)     // Catch:{ all -> 0x0505 }
            r15 = r16
            r8.append(r15)     // Catch:{ all -> 0x04fd }
            r16 = r6
            f4.f r16 = (f4.f) r16     // Catch:{ all -> 0x04fd }
            r19 = r15
            java.lang.Throwable r15 = r16.c()     // Catch:{ all -> 0x0510 }
            r8.append(r15)     // Catch:{ all -> 0x0510 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0510 }
            r16 = r5
            r5 = 0
            r15 = 4
            r1.a(r9, r15, r8, r5)     // Catch:{ all -> 0x0510 }
            goto L_0x050d
        L_0x04fd:
            r0 = move-exception
            r19 = r15
            goto L_0x0511
        L_0x0501:
            r0 = move-exception
            r17 = r15
            goto L_0x0506
        L_0x0505:
            r0 = move-exception
        L_0x0506:
            r19 = r16
            goto L_0x0511
        L_0x0509:
            r19 = r16
            r16 = r5
        L_0x050d:
            kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0510 }
            goto L_0x0525
        L_0x0510:
            r0 = move-exception
        L_0x0511:
            r6 = r7
            r2 = r13
            r5 = r18
            goto L_0x05c2
        L_0x0517:
            r0 = move-exception
            r19 = r16
            r6 = r7
            r2 = r13
            r5 = r15
            goto L_0x05c2
        L_0x051f:
            r18 = r15
            r19 = r16
            r16 = r5
        L_0x0525:
            r1 = 0
            k4.e.o(r12, r1)     // Catch:{ all -> 0x057b }
            r1 = r6
            f4.f r1 = (f4.f) r1     // Catch:{ all -> 0x057b }
            r4.f15810t = r11     // Catch:{ all -> 0x057b }
            r4.f15811u = r13     // Catch:{ all -> 0x057b }
            r4.G = r3     // Catch:{ all -> 0x057b }
            r4.f15812v = r14     // Catch:{ all -> 0x057b }
            r4.f15813w = r10     // Catch:{ all -> 0x057b }
            r4.f15814x = r12     // Catch:{ all -> 0x057b }
            r4.f15815y = r7     // Catch:{ all -> 0x057b }
            r4.f15816z = r2     // Catch:{ all -> 0x057b }
            r2 = r16
            r4.A = r2     // Catch:{ all -> 0x057b }
            r4.B = r6     // Catch:{ all -> 0x057b }
            r4.C = r11     // Catch:{ all -> 0x057b }
            r4.D = r0     // Catch:{ all -> 0x057b }
            r2 = 6
            r4.f15808r = r2     // Catch:{ all -> 0x057b }
            java.lang.Object r1 = r12.b(r1, r4)     // Catch:{ all -> 0x057b }
            r5 = r18
            if (r1 != r5) goto L_0x0552
            return r5
        L_0x0552:
            r2 = r0
            r15 = r3
            r3 = r6
            r6 = r7
        L_0x0556:
            r0 = r3
            f4.f r0 = (f4.f) r0     // Catch:{ all -> 0x0577 }
            java.lang.Throwable r0 = r0.c()     // Catch:{ all -> 0x0577 }
            r10.d(r2, r0)     // Catch:{ all -> 0x0577 }
            f4.h$b r0 = r2.w()     // Catch:{ all -> 0x0577 }
            if (r0 == 0) goto L_0x0572
            r1 = r3
            f4.f r1 = (f4.f) r1     // Catch:{ all -> 0x0577 }
            java.lang.Throwable r1 = r1.c()     // Catch:{ all -> 0x0577 }
            r0.d(r2, r1)     // Catch:{ all -> 0x0577 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0577 }
        L_0x0572:
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0577 }
            r7 = r6
            r6 = r3
            goto L_0x057f
        L_0x0577:
            r0 = move-exception
            r2 = r13
            goto L_0x00ac
        L_0x057b:
            r0 = move-exception
            r5 = r18
            goto L_0x0589
        L_0x057f:
            r7.a()
            return r6
        L_0x0583:
            r0 = move-exception
            r5 = r15
            goto L_0x0587
        L_0x0586:
            r0 = move-exception
        L_0x0587:
            r19 = r16
        L_0x0589:
            r6 = r7
            goto L_0x035c
        L_0x058c:
            r0 = move-exception
            r19 = r16
            goto L_0x035c
        L_0x0591:
            r0 = move-exception
            goto L_0x04ab
        L_0x0594:
            r0 = move-exception
            r17 = r8
            goto L_0x04ab
        L_0x0599:
            r0 = move-exception
            r19 = r7
            r17 = r8
            goto L_0x05c2
        L_0x059f:
            r0 = move-exception
            r19 = r7
            r17 = r8
            x3.c r1 = r11.f15790n     // Catch:{ all -> 0x05ac }
            if (r13 == 0) goto L_0x05ab
            r1.b(r13)     // Catch:{ all -> 0x05ac }
        L_0x05ab:
            throw r0     // Catch:{ all -> 0x05ac }
        L_0x05ac:
            r0 = move-exception
            goto L_0x05c2
        L_0x05ae:
            r19 = r7
            r17 = r8
            f4.k r0 = new f4.k     // Catch:{ all -> 0x05b8 }
            r0.<init>()     // Catch:{ all -> 0x05b8 }
            throw r0     // Catch:{ all -> 0x05b8 }
        L_0x05b8:
            r0 = move-exception
            goto L_0x05bf
        L_0x05ba:
            r0 = move-exception
            r19 = r7
            r17 = r8
        L_0x05bf:
            r6 = r11
            r11 = r27
        L_0x05c2:
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x0657 }
            if (r1 != 0) goto L_0x0653
            d4.s r1 = r11.f15781e     // Catch:{ all -> 0x0657 }
            f4.f r1 = r1.a(r14, r0)     // Catch:{ all -> 0x0657 }
            f4.h r7 = r1.b()     // Catch:{ all -> 0x0657 }
            k4.k r8 = r11.i()     // Catch:{ all -> 0x0657 }
            if (r8 == 0) goto L_0x060b
            int r13 = r8.getLevel()     // Catch:{ all -> 0x0657 }
            r15 = 4
            if (r13 > r15) goto L_0x0606
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x0657 }
            r13.<init>()     // Catch:{ all -> 0x0657 }
            r15 = r17
            r13.append(r15)     // Catch:{ all -> 0x0657 }
            java.lang.Object r15 = r7.l()     // Catch:{ all -> 0x0657 }
            r13.append(r15)     // Catch:{ all -> 0x0657 }
            r15 = r19
            r13.append(r15)     // Catch:{ all -> 0x0657 }
            java.lang.Throwable r15 = r1.c()     // Catch:{ all -> 0x0657 }
            r13.append(r15)     // Catch:{ all -> 0x0657 }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x0657 }
            r18 = r5
            r5 = 0
            r15 = 4
            r8.a(r9, r15, r13, r5)     // Catch:{ all -> 0x0657 }
            goto L_0x0608
        L_0x0606:
            r18 = r5
        L_0x0608:
            kotlin.Unit r5 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0657 }
            goto L_0x060d
        L_0x060b:
            r18 = r5
        L_0x060d:
            r5 = 0
            k4.e.o(r12, r5)     // Catch:{ all -> 0x0657 }
            r4.f15810t = r11     // Catch:{ all -> 0x0657 }
            r4.f15811u = r2     // Catch:{ all -> 0x0657 }
            r4.G = r3     // Catch:{ all -> 0x0657 }
            r4.f15812v = r14     // Catch:{ all -> 0x0657 }
            r4.f15813w = r10     // Catch:{ all -> 0x0657 }
            r4.f15814x = r12     // Catch:{ all -> 0x0657 }
            r4.f15815y = r6     // Catch:{ all -> 0x0657 }
            r4.f15816z = r0     // Catch:{ all -> 0x0657 }
            r4.A = r1     // Catch:{ all -> 0x0657 }
            r4.B = r11     // Catch:{ all -> 0x0657 }
            r4.C = r7     // Catch:{ all -> 0x0657 }
            r0 = 7
            r4.f15808r = r0     // Catch:{ all -> 0x0657 }
            java.lang.Object r0 = r12.b(r1, r4)     // Catch:{ all -> 0x0657 }
            r2 = r18
            if (r0 != r2) goto L_0x0633
            return r2
        L_0x0633:
            r3 = r1
            r5 = r6
            r2 = r7
            r6 = r10
        L_0x0637:
            java.lang.Throwable r0 = r3.c()     // Catch:{ all -> 0x0066 }
            r6.d(r2, r0)     // Catch:{ all -> 0x0066 }
            f4.h$b r0 = r2.w()     // Catch:{ all -> 0x0066 }
            if (r0 == 0) goto L_0x064d
            java.lang.Throwable r1 = r3.c()     // Catch:{ all -> 0x0066 }
            r0.d(r2, r1)     // Catch:{ all -> 0x0066 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0066 }
        L_0x064d:
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0066 }
            r5.a()
            return r3
        L_0x0653:
            r11.j(r14, r10)     // Catch:{ all -> 0x0657 }
            throw r0     // Catch:{ all -> 0x0657 }
        L_0x0657:
            r0 = move-exception
            r5 = r6
        L_0x0659:
            r5.a()
            throw r0
        L_0x065d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The image loader is shutdown."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.f.f(f4.h, int, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public x3.a g() {
        return this.f15789m;
    }

    @NotNull
    public f4.c h() {
        return this.f15788l;
    }

    public final k i() {
        return this.f15795s;
    }

    public final void k(int i10) {
        this.f15791o.a(i10);
        this.f15792p.a(i10);
        g().a(i10);
    }
}
