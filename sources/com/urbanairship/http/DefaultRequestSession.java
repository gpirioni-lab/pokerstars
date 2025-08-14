package com.urbanairship.http;

import android.util.Base64;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.UAirship;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.util.Clock;
import com.urbanairship.util.DateUtils;
import com.urbanairship.util.PlatformUtils;
import com.urbanairship.util.UAStringUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002\b\u001fB\u0019\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b6\u00107B;\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\b\b\u0002\u0010$\u001a\u00020\"\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0%¢\u0006\u0004\b6\u00108J*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R$\u0010-\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00101\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/urbanairship/http/DefaultRequestSession;", "Lcom/urbanairship/http/RequestSession;", "T", "Lcom/urbanairship/http/Request;", "request", "Lcom/urbanairship/http/ResponseParser;", "parser", "Lcom/urbanairship/http/DefaultRequestSession$b;", "b", "Lcom/urbanairship/http/RequestAuth;", "auth", "Lcom/urbanairship/http/DefaultRequestSession$c;", "f", "", "token", "", "d", "identifier", "Lcom/urbanairship/http/AuthTokenProvider;", "provider", "e", "Lcom/urbanairship/http/Response;", "execute", "Lcom/urbanairship/AirshipConfigOptions;", "a", "Lcom/urbanairship/AirshipConfigOptions;", "configOptions", "Lcom/urbanairship/http/HttpClient;", "Lcom/urbanairship/http/HttpClient;", "httpClient", "", "c", "I", "platform", "Lcom/urbanairship/util/Clock;", "Lcom/urbanairship/util/Clock;", "clock", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "nonceTokenFactory", "Lcom/urbanairship/http/AuthTokenProvider;", "getChannelAuthTokenProvider", "()Lcom/urbanairship/http/AuthTokenProvider;", "setChannelAuthTokenProvider", "(Lcom/urbanairship/http/AuthTokenProvider;)V", "channelAuthTokenProvider", "g", "getContactAuthTokenProvider", "setContactAuthTokenProvider", "contactAuthTokenProvider", "", "h", "Ljava/util/Map;", "defaultHeaders", "<init>", "(Lcom/urbanairship/AirshipConfigOptions;I)V", "(Lcom/urbanairship/AirshipConfigOptions;ILcom/urbanairship/http/HttpClient;Lcom/urbanairship/util/Clock;Lkotlin/jvm/functions/Function0;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class DefaultRequestSession implements RequestSession {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipConfigOptions f37300a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final HttpClient f37301b;

    /* renamed from: c  reason: collision with root package name */
    private final int f37302c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Clock f37303d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function0<String> f37304e;

    /* renamed from: f  reason: collision with root package name */
    private AuthTokenProvider f37305f;

    /* renamed from: g  reason: collision with root package name */
    private AuthTokenProvider f37306g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, String> f37307h;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f37308l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return UUID.randomUUID().toString();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0004\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/http/DefaultRequestSession$b;", "T", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "b", "()Z", "shouldRetry", "Lcom/urbanairship/http/Response;", "Lcom/urbanairship/http/Response;", "()Lcom/urbanairship/http/Response;", "response", "<init>", "(ZLcom/urbanairship/http/Response;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f37309a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Response<T> f37310b;

        public b(boolean z10, @NotNull Response<T> response) {
            this.f37309a = z10;
            this.f37310b = response;
        }

        @NotNull
        public final Response<T> a() {
            return this.f37310b;
        }

        public final boolean b() {
            return this.f37309a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f37309a == bVar.f37309a && Intrinsics.a(this.f37310b, bVar.f37310b);
        }

        public int hashCode() {
            boolean z10 = this.f37309a;
            if (z10) {
                z10 = true;
            }
            return ((z10 ? 1 : 0) * true) + this.f37310b.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestResult(shouldRetry=" + this.f37309a + ", response=" + this.f37310b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.http.DefaultRequestSession$expireAuth$1", f = "DefaultRequestSession.kt", l = {218}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37313q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ DefaultRequestSession f37314r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37315s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(DefaultRequestSession defaultRequestSession, String str, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f37314r = defaultRequestSession;
            this.f37315s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f37314r, this.f37315s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37313q;
            if (i10 == 0) {
                u.b(obj);
                AuthTokenProvider channelAuthTokenProvider = this.f37314r.getChannelAuthTokenProvider();
                if (channelAuthTokenProvider == null) {
                    return null;
                }
                String str = this.f37315s;
                this.f37313q = 1;
                if (channelAuthTokenProvider.expireToken(str, this) == f10) {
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

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.http.DefaultRequestSession$expireAuth$2", f = "DefaultRequestSession.kt", l = {221}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37316q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ DefaultRequestSession f37317r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37318s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(DefaultRequestSession defaultRequestSession, String str, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f37317r = defaultRequestSession;
            this.f37318s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f37317r, this.f37318s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37316q;
            if (i10 == 0) {
                u.b(obj);
                AuthTokenProvider contactAuthTokenProvider = this.f37317r.getContactAuthTokenProvider();
                if (contactAuthTokenProvider == null) {
                    return null;
                }
                String str = this.f37318s;
                this.f37316q = 1;
                if (contactAuthTokenProvider.expireToken(str, this) == f10) {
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

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lsk/t;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.http.DefaultRequestSession$getToken$result$1", f = "DefaultRequestSession.kt", l = {229}, m = "invokeSuspend")
    static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super sk.t<? extends String>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37319q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ AuthTokenProvider f37320r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37321s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(AuthTokenProvider authTokenProvider, String str, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f37320r = authTokenProvider;
            this.f37321s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f37320r, this.f37321s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super sk.t<String>> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object f10 = d.f();
            int i10 = this.f37319q;
            if (i10 == 0) {
                u.b(obj);
                AuthTokenProvider authTokenProvider = this.f37320r;
                String str = this.f37321s;
                this.f37319q = 1;
                obj2 = authTokenProvider.m80fetchTokengIAlus(str, this);
                if (obj2 == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
                obj2 = ((sk.t) obj).j();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return sk.t.a(obj2);
        }
    }

    public DefaultRequestSession(@NotNull AirshipConfigOptions airshipConfigOptions, int i10) {
        this(airshipConfigOptions, i10, new DefaultHttpClient(), (Clock) null, (Function0) null, 24, (DefaultConstructorMarker) null);
    }

    private final <T> b<T> b(Request request, ResponseParser<T> responseParser) throws RequestException {
        c cVar;
        if (request.getUrl() != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.f37307h);
            linkedHashMap.putAll(request.getHeaders());
            try {
                RequestAuth auth = request.getAuth();
                if (auth != null) {
                    cVar = f(auth);
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    linkedHashMap.putAll(cVar.b());
                }
                Response<T> execute = this.f37301b.execute(request.getUrl(), request.getMethod(), linkedHashMap, request.getBody(), request.getFollowRedirects(), responseParser);
                if (execute.getStatus() != 401 || cVar == null || cVar.a() == null) {
                    return new b<>(false, execute);
                }
                d(request.getAuth(), cVar.a());
                return new b<>(true, execute);
            } catch (Exception e10) {
                throw new RequestException("Request failed: " + request, e10);
            }
        } else {
            throw new RequestException("Missing URL");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c(int i10, Map map, String str) {
        return Unit.f39065a;
    }

    private final void d(RequestAuth requestAuth, String str) {
        if (requestAuth instanceof RequestAuth.ChannelTokenAuth) {
            Object unused = j.b((CoroutineContext) null, new d(this, str, (kotlin.coroutines.d<? super d>) null), 1, (Object) null);
        } else if (requestAuth instanceof RequestAuth.ContactTokenAuth) {
            Object unused2 = j.b((CoroutineContext) null, new e(this, str, (kotlin.coroutines.d<? super e>) null), 1, (Object) null);
        }
    }

    private final String e(String str, AuthTokenProvider authTokenProvider) {
        Object j10 = ((sk.t) j.b((CoroutineContext) null, new f(authTokenProvider, str, (kotlin.coroutines.d<? super f>) null), 1, (Object) null)).j();
        u.b(j10);
        return (String) j10;
    }

    private final c f(RequestAuth requestAuth) {
        RequestAuth requestAuth2 = requestAuth;
        if (requestAuth2 instanceof RequestAuth.BasicAppAuth) {
            String encodeToString = Base64.encodeToString((this.f37300a.appKey + ':' + this.f37300a.appSecret).getBytes(kotlin.text.b.f43366b), 2);
            return new c(m0.f(y.a("Authorization", "Basic " + encodeToString)), (String) null, 2, (DefaultConstructorMarker) null);
        } else if (requestAuth2 instanceof RequestAuth.BasicAuth) {
            StringBuilder sb2 = new StringBuilder();
            RequestAuth.BasicAuth basicAuth = (RequestAuth.BasicAuth) requestAuth2;
            sb2.append(basicAuth.getUser());
            sb2.append(':');
            sb2.append(basicAuth.getPassword());
            String encodeToString2 = Base64.encodeToString(sb2.toString().getBytes(kotlin.text.b.f43366b), 2);
            return new c(m0.f(y.a("Authorization", "Basic " + encodeToString2)), (String) null, 2, (DefaultConstructorMarker) null);
        } else if (requestAuth2 instanceof RequestAuth.BearerToken) {
            return new c(m0.f(y.a("Authorization", "Bearer " + ((RequestAuth.BearerToken) requestAuth2).getToken())), (String) null, 2, (DefaultConstructorMarker) null);
        } else if (requestAuth2 instanceof RequestAuth.ChannelTokenAuth) {
            String channelId = ((RequestAuth.ChannelTokenAuth) requestAuth2).getChannelId();
            AuthTokenProvider channelAuthTokenProvider = getChannelAuthTokenProvider();
            if (channelAuthTokenProvider != null) {
                String e10 = e(channelId, channelAuthTokenProvider);
                return new c(n0.l(y.a("Authorization", "Bearer " + e10), y.a("X-UA-Appkey", this.f37300a.appKey)), e10);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        } else if (requestAuth2 instanceof RequestAuth.ContactTokenAuth) {
            String contactId = ((RequestAuth.ContactTokenAuth) requestAuth2).getContactId();
            AuthTokenProvider contactAuthTokenProvider = getContactAuthTokenProvider();
            if (contactAuthTokenProvider != null) {
                String e11 = e(contactId, contactAuthTokenProvider);
                return new c(n0.l(y.a("Authorization", "Bearer " + e11), y.a("X-UA-Appkey", this.f37300a.appKey)), e11);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        } else if (requestAuth2 instanceof RequestAuth.GeneratedAppToken) {
            long currentTimeMillis = this.f37303d.currentTimeMillis();
            String invoke = this.f37304e.invoke();
            String createIso8601TimeStamp = DateUtils.createIso8601TimeStamp(currentTimeMillis);
            AirshipConfigOptions airshipConfigOptions = this.f37300a;
            String generateSignedToken = UAStringUtil.generateSignedToken(airshipConfigOptions.appSecret, r.m(airshipConfigOptions.appKey, invoke, createIso8601TimeStamp));
            return new c(n0.l(y.a("X-UA-Appkey", this.f37300a.appKey), y.a("X-UA-Nonce", invoke), y.a("X-UA-Timestamp", createIso8601TimeStamp), y.a("Authorization", "Bearer " + generateSignedToken)), (String) null, 2, (DefaultConstructorMarker) null);
        } else if (requestAuth2 instanceof RequestAuth.GeneratedChannelToken) {
            long currentTimeMillis2 = this.f37303d.currentTimeMillis();
            String invoke2 = this.f37304e.invoke();
            String createIso8601TimeStamp2 = DateUtils.createIso8601TimeStamp(currentTimeMillis2);
            AirshipConfigOptions airshipConfigOptions2 = this.f37300a;
            RequestAuth.GeneratedChannelToken generatedChannelToken = (RequestAuth.GeneratedChannelToken) requestAuth2;
            String generateSignedToken2 = UAStringUtil.generateSignedToken(airshipConfigOptions2.appSecret, r.m(airshipConfigOptions2.appKey, generatedChannelToken.getChannelId(), invoke2, createIso8601TimeStamp2));
            return new c(n0.l(y.a("X-UA-Appkey", this.f37300a.appKey), y.a("X-UA-Nonce", invoke2), y.a("X-UA-Channel-ID", generatedChannelToken.getChannelId()), y.a("X-UA-Timestamp", createIso8601TimeStamp2), y.a("Authorization", "Bearer " + generateSignedToken2)), (String) null, 2, (DefaultConstructorMarker) null);
        } else {
            throw new r();
        }
    }

    @NotNull
    public Response<Unit> execute(@NotNull Request request) throws RequestException {
        return execute(request, new ri.a());
    }

    public AuthTokenProvider getChannelAuthTokenProvider() {
        return this.f37305f;
    }

    public AuthTokenProvider getContactAuthTokenProvider() {
        return this.f37306g;
    }

    public void setChannelAuthTokenProvider(AuthTokenProvider authTokenProvider) {
        this.f37305f = authTokenProvider;
    }

    public void setContactAuthTokenProvider(AuthTokenProvider authTokenProvider) {
        this.f37306g = authTokenProvider;
    }

    @NotNull
    public <T> Response<T> execute(@NotNull Request request, @NotNull ResponseParser<T> responseParser) throws RequestException {
        b<T> b10 = b(request, responseParser);
        if (b10.b()) {
            return b(request, responseParser).a();
        }
        return b10.a();
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B'\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/urbanairship/http/DefaultRequestSession$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "headers", "Ljava/lang/String;", "()Ljava/lang/String;", "authToken", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, String> f37311a;

        /* renamed from: b  reason: collision with root package name */
        private final String f37312b;

        public c(@NotNull Map<String, String> map, String str) {
            this.f37311a = map;
            this.f37312b = str;
        }

        public final String a() {
            return this.f37312b;
        }

        @NotNull
        public final Map<String, String> b() {
            return this.f37311a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.a(this.f37311a, cVar.f37311a) && Intrinsics.a(this.f37312b, cVar.f37312b);
        }

        public int hashCode() {
            int hashCode = this.f37311a.hashCode() * 31;
            String str = this.f37312b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ResolvedAuth(headers=" + this.f37311a + ", authToken=" + this.f37312b + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(Map map, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(map, (i10 & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DefaultRequestSession(AirshipConfigOptions airshipConfigOptions, int i10, HttpClient httpClient, Clock clock, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipConfigOptions, i10, httpClient, (i11 & 8) != 0 ? Clock.DEFAULT_CLOCK : clock, (i11 & 16) != 0 ? a.f37308l : function0);
    }

    public DefaultRequestSession(@NotNull AirshipConfigOptions airshipConfigOptions, int i10, @NotNull HttpClient httpClient, @NotNull Clock clock, @NotNull Function0<String> function0) {
        this.f37300a = airshipConfigOptions;
        this.f37302c = i10;
        this.f37301b = httpClient;
        this.f37304e = function0;
        this.f37303d = clock;
        this.f37307h = n0.l(y.a("X-UA-App-Key", airshipConfigOptions.appKey), y.a("User-Agent", "(UrbanAirshipLib-" + PlatformUtils.asString(i10) + '/' + UAirship.getVersion() + "; " + airshipConfigOptions.appKey + ')'));
    }
}
