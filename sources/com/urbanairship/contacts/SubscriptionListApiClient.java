package com.urbanairship.contacts;

import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 \u00142\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/contacts/SubscriptionListApiClient;", "", "", "contactId", "Lcom/urbanairship/http/RequestResult;", "", "", "Lcom/urbanairship/contacts/Scope;", "getSubscriptionLists", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "c", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class SubscriptionListApiClient {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f37217c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f37218a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f37219b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/urbanairship/contacts/SubscriptionListApiClient$a;", "", "", "LIST_IDS_KEY", "Ljava/lang/String;", "SCOPE_KEY", "SUBSCRIPTION_LISTS_KEY", "SUBSCRIPTION_LIST_PATH", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.contacts.SubscriptionListApiClient", f = "SubscriptionListApiClient.kt", l = {47}, m = "getSubscriptionLists$suspendImpl")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37220q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37221r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ SubscriptionListApiClient f37222s;

        /* renamed from: t  reason: collision with root package name */
        int f37223t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(SubscriptionListApiClient subscriptionListApiClient, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f37222s = subscriptionListApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37221r = obj;
            this.f37223t |= Integer.MIN_VALUE;
            return SubscriptionListApiClient.c(this.f37222s, (String) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37224l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Request f37225m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, Request request) {
            super(0);
            this.f37224l = str;
            this.f37225m = request;
        }

        @NotNull
        public final String invoke() {
            return "Fetching contact subscription lists for " + this.f37224l + " request: " + this.f37225m;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37226l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<Map<String, Set<Scope>>> f37227m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, RequestResult<Map<String, Set<Scope>>> requestResult) {
            super(0);
            this.f37226l = str;
            this.f37227m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Fetching contact subscription lists for " + this.f37226l + " finished with result: " + this.f37227m;
        }
    }

    public SubscriptionListApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession) {
        this.f37218a = airshipRuntimeConfig;
        this.f37219b = suspendingRequestSession;
    }

    /* access modifiers changed from: private */
    public static final Map b(int i10, Map map, String str) {
        if (!UAHttpStatusUtil.inSuccessRange(i10)) {
            return null;
        }
        JsonList<JsonValue> requireList = JsonValue.parseString(str).requireMap().require("subscription_lists").requireList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(s.u(requireList, 10));
        for (JsonValue jsonValue : requireList) {
            Scope fromJson = Scope.fromJson(jsonValue.optMap().opt("scope"));
            Iterator<JsonValue> it = jsonValue.optMap().opt("list_ids").optList().iterator();
            while (it.hasNext()) {
                String requireString = it.next().requireString();
                Set set = (Set) linkedHashMap.get(requireString);
                if (set == null) {
                    set = new HashSet();
                    linkedHashMap.put(requireString, set);
                }
                set.add(fromJson);
            }
            arrayList.add(Unit.f39065a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), z.X0((Iterable) entry.getValue()));
        }
        return n0.v(linkedHashMap2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object c(com.urbanairship.contacts.SubscriptionListApiClient r13, java.lang.String r14, kotlin.coroutines.d r15) {
        /*
            boolean r0 = r15 instanceof com.urbanairship.contacts.SubscriptionListApiClient.b
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.urbanairship.contacts.SubscriptionListApiClient$b r0 = (com.urbanairship.contacts.SubscriptionListApiClient.b) r0
            int r1 = r0.f37223t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37223t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.SubscriptionListApiClient$b r0 = new com.urbanairship.contacts.SubscriptionListApiClient$b
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f37221r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37223t
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r13 = r0.f37220q
            r14 = r13
            java.lang.String r14 = (java.lang.String) r14
            sk.u.b(r15)
            goto L_0x00ac
        L_0x002f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0037:
            sk.u.b(r15)
            com.urbanairship.config.AirshipRuntimeConfig r15 = r13.f37218a
            com.urbanairship.config.AirshipUrlConfig r15 = r15.getUrlConfig()
            com.urbanairship.config.UrlBuilder r15 = r15.deviceUrl()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "api/subscription_lists/contacts/"
            r2.append(r4)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            com.urbanairship.config.UrlBuilder r15 = r15.appendEncodedPath(r2)
            android.net.Uri r5 = r15.build()
            r15 = 2
            kotlin.Pair[] r15 = new kotlin.Pair[r15]
            r2 = 0
            java.lang.String r4 = "Accept"
            java.lang.String r6 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r4 = sk.y.a(r4, r6)
            r15[r2] = r4
            com.urbanairship.config.AirshipRuntimeConfig r2 = r13.f37218a
            com.urbanairship.AirshipConfigOptions r2 = r2.getConfigOptions()
            java.lang.String r2 = r2.appKey
            java.lang.String r4 = "X-UA-Appkey"
            kotlin.Pair r2 = sk.y.a(r4, r2)
            r15[r3] = r2
            java.util.Map r9 = kotlin.collections.n0.l(r15)
            com.urbanairship.http.Request r15 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$ContactTokenAuth r7 = new com.urbanairship.http.RequestAuth$ContactTokenAuth
            r7.<init>(r14)
            r8 = 0
            r10 = 0
            r11 = 40
            r12 = 0
            java.lang.String r6 = "GET"
            r4 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            com.urbanairship.contacts.SubscriptionListApiClient$c r2 = new com.urbanairship.contacts.SubscriptionListApiClient$c
            r2.<init>(r14, r15)
            r4 = 0
            com.urbanairship.UALog.d$default(r4, r2, r3, r4)
            com.urbanairship.http.SuspendingRequestSession r13 = r13.f37219b
            qi.g r2 = new qi.g
            r2.<init>()
            r0.f37220q = r14
            r0.f37223t = r3
            java.lang.Object r15 = r13.execute(r15, r2, r0)
            if (r15 != r1) goto L_0x00ac
            return r1
        L_0x00ac:
            r13 = r15
            com.urbanairship.http.RequestResult r13 = (com.urbanairship.http.RequestResult) r13
            com.urbanairship.contacts.SubscriptionListApiClient$d r0 = new com.urbanairship.contacts.SubscriptionListApiClient$d
            r0.<init>(r14, r13)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r13, r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.SubscriptionListApiClient.c(com.urbanairship.contacts.SubscriptionListApiClient, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public Object getSubscriptionLists(@NotNull String str, @NotNull kotlin.coroutines.d<? super RequestResult<Map<String, Set<Scope>>>> dVar) {
        return c(this, str, dVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionListApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }
}
