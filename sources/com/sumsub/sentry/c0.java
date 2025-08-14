package com.sumsub.sentry;

import android.content.Context;
import com.plaid.internal.f;
import com.sumsub.log.cacher.e;
import com.sumsub.sentry.android.c;
import com.sumsub.sentry.android.h;
import java.lang.Thread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.q1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\u0005B)\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016J!\u0010\u0005\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006#"}, d2 = {"Lcom/sumsub/sentry/c0;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "", "ex", "", "a", "Ljava/lang/Thread;", "t", "e", "", "uncaughtException", "thread", "Lcom/sumsub/sentry/v;", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Lcom/sumsub/sentry/v;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "b", "Lkotlin/jvm/functions/Function0;", "getApplicantId", "c", "Ljava/lang/Thread$UncaughtExceptionHandler;", "previousHandler", "Lln/m0;", "d", "Lln/m0;", "scope", "Lcom/sumsub/log/cacher/e;", "Lcom/sumsub/log/cacher/e;", "sink", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Ljava/lang/Thread$UncaughtExceptionHandler;)V", "f", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c0 implements Thread.UncaughtExceptionHandler {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f32787f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f32788g = "SentryExceptionHandler";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32789a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<String> f32790b;

    /* renamed from: c  reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f32791c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m0 f32792d = n0.a(q1.b(Executors.newSingleThreadExecutor()));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final e<v> f32793e;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/sumsub/sentry/c0$a;", "", "Ljava/lang/Thread;", "thread", "", "e", "a", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Throwable a(@NotNull Thread thread, @NotNull Throwable th2) {
            return new i(new o((Thread) null, "UncaughtExceptionHandler", (String) null, (String) null, Boolean.FALSE, (Map) null, (Map) null, (Boolean) null, f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_01_VALUE, (DefaultConstructorMarker) null), th2, thread, false, 8, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sentry.SentryExceptionHandler$uncaughtException$1", f = "SentryExceptionHandler.kt", l = {38}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f32794a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c0 f32795b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ v f32796c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c0 c0Var, v vVar, d<? super b> dVar) {
            super(2, dVar);
            this.f32795b = c0Var;
            this.f32796c = vVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f32795b, this.f32796c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f32794a;
            if (i10 == 0) {
                u.b(obj);
                e a10 = this.f32795b.f32793e;
                v vVar = this.f32796c;
                this.f32794a = 1;
                if (a10.a(vVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    u.b(obj);
                } catch (Exception e10) {
                    com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                    wg.a.b(aVar, c0.f32788g, "Error while sending uncaught exception: " + e10, (Throwable) null, 4, (Object) null);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public c0(@NotNull Context context, @NotNull Function0<String> function0, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f32789a = context;
        this.f32790b = function0;
        this.f32791c = uncaughtExceptionHandler;
        e<v> eVar = new e<>(new g0("https://sentry.sumsub.com/"), context.getCacheDir());
        eVar.a("_SentrySink");
        com.sumsub.log.cacher.d.f32462a.a(eVar);
        this.f32793e = eVar;
    }

    public void uncaughtException(@NotNull Thread thread, @NotNull Throwable th2) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            v a10 = a(thread, th2);
            if (a10 != null) {
                y1 unused = k.d(this.f32792d, (CoroutineContext) null, (o0) null, new b(this, a10, (d<? super b>) null), 3, (Object) null);
            } else {
                wg.a.c(com.sumsub.log.a.f32454a, f32788g, "Ignoring host application's exceptions", (Throwable) null, 4, (Object) null);
            }
            uncaughtExceptionHandler = this.f32791c;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Exception e10) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            wg.a.b(aVar, f32788g, "Error while preparing Sentry evenelope: " + e10, (Throwable) null, 4, (Object) null);
            uncaughtExceptionHandler = this.f32791c;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Throwable th3) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f32791c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th2);
            }
            throw th3;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th2);
    }

    public final v a(@NotNull Thread thread, @NotNull Throwable th2) {
        Throwable th3 = th2;
        if (!a(th3)) {
            return null;
        }
        Throwable a10 = f32787f.a(thread, th3);
        String invoke = this.f32790b.invoke();
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.a(aVar, f32788g, "prepare envelope: applicantId=" + invoke + " exception=" + th3, (Throwable) null, 4, (Object) null);
        try {
            z zVar = new z((String) null, (String) null, (p) null, (String) null, (m0) null, (m0) null, (SentryLevel) null, (String) null, (List) null, (Map) null, (g) null, 2047, (DefaultConstructorMarker) null);
            zVar.a(a10);
            z a11 = new c(this.f32789a, new com.sumsub.sentry.android.a(), new h(this.f32789a, (com.sumsub.sentry.android.a) null, (String[]) null, (String[]) null, (Runtime) null, 30, (DefaultConstructorMarker) null), invoke).a(new n((l0) null, (b0) null, k.f32887g.a(), 3, (DefaultConstructorMarker) null).a(zVar));
            return new v(new w(a11.j(), (s) null, 2, (DefaultConstructorMarker) null), q.e(x.f33006c.a(a11)));
        } catch (Throwable th4) {
            com.sumsub.log.a.f32454a.e(f32788g, "Failed to create event", th4);
            return null;
        }
    }

    private final boolean a(Throwable th2) {
        boolean z10 = false;
        if (th2 == null) {
            return false;
        }
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            } else if (r.R(stackTrace[i10].getClassName(), "com.sumsub", false, 2, (Object) null)) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        return !z10 ? a(th2.getCause()) : z10;
    }
}
