package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nn.r;
import org.jetbrains.annotations.NotNull;
import pn.e;

final class b<T> extends d<T> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function2<r<? super T>, d<? super Unit>, Object> f44368e;

    @f(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {334}, m = "collectTo")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44369q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44370r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ b<T> f44371s;

        /* renamed from: t  reason: collision with root package name */
        int f44372t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b<T> bVar, d<? super a> dVar) {
            super(dVar);
            this.f44371s = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44370r = obj;
            this.f44372t |= Integer.MIN_VALUE;
            return this.f44371s.g((r) null, this);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Function2 function2, CoroutineContext coroutineContext, int i10, nn.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? g.f39114a : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? nn.a.SUSPEND : aVar);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(@org.jetbrains.annotations.NotNull nn.r<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof on.b.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            on.b$a r0 = (on.b.a) r0
            int r1 = r0.f44372t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44372t = r1
            goto L_0x0018
        L_0x0013:
            on.b$a r0 = new on.b$a
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f44370r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44372t
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.f44369q
            nn.r r5 = (nn.r) r5
            sk.u.b(r6)
            goto L_0x0043
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            sk.u.b(r6)
            r0.f44369q = r5
            r0.f44372t = r3
            java.lang.Object r6 = super.g(r5, r0)
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            boolean r5 = r5.v()
            if (r5 == 0) goto L_0x004c
            kotlin.Unit r5 = kotlin.Unit.f39065a
            return r5
        L_0x004c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: on.b.g(nn.r, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public e<T> h(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        return new b(this.f44368e, coroutineContext, i10, aVar);
    }

    public b(@NotNull Function2<? super r<? super T>, ? super d<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        super(function2, coroutineContext, i10, aVar);
        this.f44368e = function2;
    }
}
