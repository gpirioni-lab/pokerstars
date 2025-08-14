package w8;

import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import t8.d;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\u00020\u0001:\u0001\u0005BW\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0005\u0010\u001e¨\u0006#"}, d2 = {"Lw8/f;", "Lcom/liveperson/infra/c;", "", "execute", "", "a", "Ljava/lang/String;", "getDomain", "()Ljava/lang/String;", "domain", "b", "getAccountId", "accountId", "c", "getToken", "token", "", "Lorg/json/JSONObject;", "d", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "messages", "e", "getCertificates", "certificates", "Lcom/liveperson/infra/g;", "Ljava/lang/Exception;", "f", "Lcom/liveperson/infra/g;", "()Lcom/liveperson/infra/g;", "callback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/liveperson/infra/g;)V", "g", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class f implements c {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f18851g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f18852a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f18853b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f18854c;

    /* renamed from: d  reason: collision with root package name */
    private final List<JSONObject> f18855d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f18856e;

    /* renamed from: f  reason: collision with root package name */
    private final g<String, Exception> f18857f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lw8/f$a;", "", "", "EVENT_MANAGER_URL", "Ljava/lang/String;", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\t"}, d2 = {"w8/f$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "response", "", "b", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f18858a;

        b(f fVar) {
            this.f18858a = fVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.j("EventManagerRequest", "Error uploading report to event manager.", exc);
            g<String, Exception> a10 = this.f18858a.a();
            if (a10 != null) {
                a10.onError(exc);
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c.f17176a.i("EventManagerRequest", "Successfully uploaded report to event manager.");
            g<String, Exception> a10 = this.f18858a.a();
            if (a10 != null) {
                a10.onSuccess(str);
            }
        }
    }

    public f(String str, @NotNull String str2, @NotNull String str3, List<? extends JSONObject> list, List<String> list2, g<String, Exception> gVar) {
        this.f18852a = str;
        this.f18853b = str2;
        this.f18854c = str3;
        this.f18855d = list;
        this.f18856e = list2;
        this.f18857f = gVar;
    }

    public final g<String, Exception> a() {
        return this.f18857f;
    }

    public void execute() {
        boolean z10;
        List<JSONObject> list = this.f18855d;
        if (list == null || list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u7.c.f17176a.p("EventManagerRequest", "Domain or Message is empty. Did not send log to event manager.");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (JSONObject next : this.f18855d) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("EventManagerRequest", "sending event: " + next);
            jSONArray.put(next);
        }
        s0 s0Var = s0.f39155a;
        v8.c cVar2 = new v8.c(String.format("https://%s/api/account/%s/events", Arrays.copyOf(new Object[]{this.f18852a, this.f18853b}, 2)), z8.f.HTTP_REQUEST);
        cVar2.a("Authorization", "Bearer " + this.f18854c);
        cVar2.m(new d(jSONArray));
        cVar2.o(this.f18856e);
        cVar2.n(new b(this));
        s8.c.d(cVar2);
    }
}
