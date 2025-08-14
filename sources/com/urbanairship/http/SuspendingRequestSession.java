package com.urbanairship.http;

import com.urbanairship.AirshipDispatchers;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import ri.b;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/urbanairship/http/SuspendingRequestSession;", "", "Lcom/urbanairship/http/Request;", "request", "Lcom/urbanairship/http/RequestResult;", "", "execute", "(Lcom/urbanairship/http/Request;Lkotlin/coroutines/d;)Ljava/lang/Object;", "T", "Lcom/urbanairship/http/ResponseParser;", "parser", "(Lcom/urbanairship/http/Request;Lcom/urbanairship/http/ResponseParser;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/http/RequestSession;", "a", "Lcom/urbanairship/http/RequestSession;", "requestSession", "<init>", "(Lcom/urbanairship/http/RequestSession;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class SuspendingRequestSession {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final RequestSession f37348a;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "Lcom/urbanairship/http/RequestResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.http.SuspendingRequestSession$execute$4", f = "SuspendingRequestSession.kt", l = {}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super RequestResult<T>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37349q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ SuspendingRequestSession f37350r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Request f37351s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ResponseParser<T> f37352t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(SuspendingRequestSession suspendingRequestSession, Request request, ResponseParser<T> responseParser, d<? super a> dVar) {
            super(2, dVar);
            this.f37350r = suspendingRequestSession;
            this.f37351s = request;
            this.f37352t = responseParser;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f37350r, this.f37351s, this.f37352t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super RequestResult<T>> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37349q == 0) {
                u.b(obj);
                try {
                    Response<T> execute = this.f37350r.f37348a.execute(this.f37351s, this.f37352t);
                    return new RequestResult(execute.getStatus(), execute.getResult(), execute.getBody(), execute.getHeaders());
                } catch (Exception e10) {
                    return new RequestResult(e10);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public SuspendingRequestSession(@NotNull RequestSession requestSession) {
        this.f37348a = requestSession;
    }

    /* access modifiers changed from: private */
    public static final Unit b(int i10, Map map, String str) {
        return Unit.f39065a;
    }

    public final Object execute(@NotNull Request request, @NotNull d<? super RequestResult<Unit>> dVar) {
        return execute(request, new b(), dVar);
    }

    public final <T> Object execute(@NotNull Request request, @NotNull ResponseParser<T> responseParser, @NotNull d<? super RequestResult<T>> dVar) {
        return i.g(AirshipDispatchers.INSTANCE.getIO(), new a(this, request, responseParser, (d<? super a>) null), dVar);
    }
}
