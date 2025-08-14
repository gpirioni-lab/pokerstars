package com.sumsub.log.cacher;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.q1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/log/cacher/d;", "", "Lcom/sumsub/log/cacher/b;", "processor", "", "a", "", "b", "c", "Lln/m0;", "Lln/m0;", "scope", "", "Ljava/util/Set;", "processors", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f32462a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m0 f32463b = n0.a(q1.b(Executors.newSingleThreadExecutor()));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Set<b> f32464c = new LinkedHashSet();

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.log.cacher.SinkCache$flush$1", f = "SinkCache.kt", l = {132}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f32465a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f32466b;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.sumsub.log.cacher.SinkCache$flush$1$1$1", f = "SinkCache.kt", l = {131}, m = "invokeSuspend")
        /* renamed from: com.sumsub.log.cacher.d$a$a  reason: collision with other inner class name */
        static final class C0500a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f32467a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b f32468b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0500a(b bVar, kotlin.coroutines.d<? super C0500a> dVar) {
                super(2, dVar);
                this.f32468b = bVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((C0500a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0500a(this.f32468b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f32467a;
                if (i10 == 0) {
                    u.b(obj);
                    b bVar = this.f32468b;
                    this.f32467a = 1;
                    if (bVar.a(this) == f10) {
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

        a(kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(dVar);
            aVar.f32466b = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f32465a;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f32466b;
                Set<b> a10 = d.f32464c;
                ArrayList arrayList = new ArrayList(s.u(a10, 10));
                for (b aVar : a10) {
                    arrayList.add(k.b(m0Var, (CoroutineContext) null, (o0) null, new C0500a(aVar, (kotlin.coroutines.d<? super C0500a>) null), 3, (Object) null));
                }
                this.f32465a = 1;
                if (ln.f.a(arrayList, this) == f10) {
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

    private d() {
    }

    public final void b() {
        y1 unused = k.d(f32463b, (CoroutineContext) null, (o0) null, new a((kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    public final void c() {
        n0.e(f32463b, (CancellationException) null, 1, (Object) null);
    }

    public final boolean a(@NotNull b bVar) {
        return f32464c.add(bVar);
    }
}
