package v2;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.o0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import x2.c;

public abstract class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f15729a = new b((DefaultConstructorMarker) null);

    /* renamed from: v2.a$a  reason: collision with other inner class name */
    private static final class C0207a extends a {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final x2.c f15730b;

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", f = "MeasurementManagerFutures.kt", l = {122}, m = "invokeSuspend")
        /* renamed from: v2.a$a$a  reason: collision with other inner class name */
        static final class C0208a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15731q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15732r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0208a(C0207a aVar, x2.a aVar2, kotlin.coroutines.d<? super C0208a> dVar) {
                super(2, dVar);
                this.f15732r = aVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0208a(this.f15732r, (x2.a) null, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((C0208a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15731q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15732r.f15730b;
                    this.f15731q = 1;
                    if (e10.a((x2.a) null, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", l = {169}, m = "invokeSuspend")
        /* renamed from: v2.a$a$b */
        static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Integer>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15733q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15734r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(C0207a aVar, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f15734r = aVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f15734r, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Integer> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15733q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15734r.f15730b;
                    this.f15733q = 1;
                    obj = e10.b(this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {133}, m = "invokeSuspend")
        /* renamed from: v2.a$a$c */
        static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15735q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15736r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ Uri f15737s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ InputEvent f15738t;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(C0207a aVar, Uri uri, InputEvent inputEvent, kotlin.coroutines.d<? super c> dVar) {
                super(2, dVar);
                this.f15736r = aVar;
                this.f15737s = uri;
                this.f15738t = inputEvent;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new c(this.f15736r, this.f15737s, this.f15738t, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15735q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15736r.f15730b;
                    Uri uri = this.f15737s;
                    InputEvent inputEvent = this.f15738t;
                    this.f15735q = 1;
                    if (e10.c(uri, inputEvent, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {141}, m = "invokeSuspend")
        /* renamed from: v2.a$a$d */
        static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15739q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15740r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ Uri f15741s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(C0207a aVar, Uri uri, kotlin.coroutines.d<? super d> dVar) {
                super(2, dVar);
                this.f15740r = aVar;
                this.f15741s = uri;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new d(this.f15740r, this.f15741s, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15739q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15740r.f15730b;
                    Uri uri = this.f15741s;
                    this.f15739q = 1;
                    if (e10.d(uri, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {151}, m = "invokeSuspend")
        /* renamed from: v2.a$a$e */
        static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15742q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15743r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(C0207a aVar, x2.d dVar, kotlin.coroutines.d<? super e> dVar2) {
                super(2, dVar2);
                this.f15743r = aVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new e(this.f15743r, (x2.d) null, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15742q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15743r.f15730b;
                    this.f15742q = 1;
                    if (e10.e((x2.d) null, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {161}, m = "invokeSuspend")
        /* renamed from: v2.a$a$f */
        static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15744q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0207a f15745r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(C0207a aVar, x2.e eVar, kotlin.coroutines.d<? super f> dVar) {
                super(2, dVar);
                this.f15745r = aVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new f(this.f15745r, (x2.e) null, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15744q;
                if (i10 == 0) {
                    u.b(obj);
                    x2.c e10 = this.f15745r.f15730b;
                    this.f15744q = 1;
                    if (e10.f((x2.e) null, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        public C0207a(@NotNull x2.c cVar) {
            this.f15730b = cVar;
        }

        @NotNull
        public ListenableFuture<Integer> b() {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new b(this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }

        @NotNull
        public ListenableFuture<Unit> c(@NotNull Uri uri, InputEvent inputEvent) {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new c(this, uri, inputEvent, (kotlin.coroutines.d<? super c>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }

        @NotNull
        public ListenableFuture<Unit> d(@NotNull Uri uri) {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new d(this, uri, (kotlin.coroutines.d<? super d>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }

        @NotNull
        public ListenableFuture<Unit> f(@NotNull x2.a aVar) {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new C0208a(this, aVar, (kotlin.coroutines.d<? super C0208a>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }

        @NotNull
        public ListenableFuture<Unit> g(@NotNull x2.d dVar) {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new e(this, dVar, (kotlin.coroutines.d<? super e>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }

        @NotNull
        public ListenableFuture<Unit> h(@NotNull x2.e eVar) {
            return u2.b.c(k.b(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new f(this, eVar, (kotlin.coroutines.d<? super f>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(@NotNull Context context) {
            c a10 = c.f16100a.a(context);
            if (a10 != null) {
                return new C0207a(a10);
            }
            return null;
        }
    }

    public static final a a(@NotNull Context context) {
        return f15729a.a(context);
    }

    @NotNull
    public abstract ListenableFuture<Integer> b();

    @NotNull
    public abstract ListenableFuture<Unit> c(@NotNull Uri uri, InputEvent inputEvent);

    @NotNull
    public abstract ListenableFuture<Unit> d(@NotNull Uri uri);
}
