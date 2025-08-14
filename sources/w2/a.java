package w2;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.c;
import androidx.privacysandbox.ads.adservices.topics.f;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.o0;
import org.jetbrains.annotations.NotNull;
import sk.u;

public abstract class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f15946a = new b((DefaultConstructorMarker) null);

    /* renamed from: w2.a$a  reason: collision with other inner class name */
    private static final class C0215a extends a {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final f f15947b;

        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$Api33Ext4JavaImpl$getTopicsAsync$1", f = "TopicsManagerFutures.kt", l = {56}, m = "invokeSuspend")
        /* renamed from: w2.a$a$a  reason: collision with other inner class name */
        static final class C0216a extends l implements Function2<m0, d<? super c>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f15948q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ C0215a f15949r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ androidx.privacysandbox.ads.adservices.topics.b f15950s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0216a(C0215a aVar, androidx.privacysandbox.ads.adservices.topics.b bVar, d<? super C0216a> dVar) {
                super(2, dVar);
                this.f15949r = aVar;
                this.f15950s = bVar;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0216a(this.f15949r, this.f15950s, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super c> dVar) {
                return ((C0216a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f15948q;
                if (i10 == 0) {
                    u.b(obj);
                    f c10 = this.f15949r.f15947b;
                    androidx.privacysandbox.ads.adservices.topics.b bVar = this.f15950s;
                    this.f15948q = 1;
                    obj = c10.a(bVar, this);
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

        public C0215a(@NotNull f fVar) {
            this.f15947b = fVar;
        }

        @NotNull
        public ListenableFuture<c> b(@NotNull androidx.privacysandbox.ads.adservices.topics.b bVar) {
            return u2.b.c(k.b(n0.a(c1.c()), (CoroutineContext) null, (o0) null, new C0216a(this, bVar, (d<? super C0216a>) null), 3, (Object) null), (Object) null, 1, (Object) null);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(@NotNull Context context) {
            f a10 = f.f6102a.a(context);
            if (a10 != null) {
                return new C0215a(a10);
            }
            return null;
        }
    }

    public static final a a(@NotNull Context context) {
        return f15946a.a(context);
    }

    @NotNull
    public abstract ListenableFuture<c> b(@NotNull androidx.privacysandbox.ads.adservices.topics.b bVar);
}
