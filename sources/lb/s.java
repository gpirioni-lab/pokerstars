package lb;

import b7.q;
import bb.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Llb/s;", "Lx8/a;", "Lb7/q$a;", "Llb/r;", "Lorg/json/JSONObject;", "jsonObject", "j", "data", "", "i", "", "a", "b", "Ljava/lang/String;", "dialogId", "<init>", "(Ljava/lang/String;)V", "c", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class s extends x8.a<q.a, r> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f26576c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f26577b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Llb/s$a;", "", "", "SUBSCRIBE_MESSAGING_EVENTS_RESPONSE_TYPE", "Ljava/lang/String;", "TAG", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public s(@NotNull String str) {
        this.f26577b = str;
    }

    @NotNull
    public String a() {
        return "GenericSubscribeResponse";
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public boolean f(q.a aVar) {
        int i10;
        JSONObject jSONObject;
        JSONObject a10;
        if (aVar != null) {
            i10 = aVar.f18334a;
        } else {
            i10 = 500;
        }
        if (i10 > 201) {
            f0.f20452c.d(this.f26577b);
        } else {
            if (aVar == null || (a10 = aVar.a()) == null) {
                jSONObject = null;
            } else {
                jSONObject = a10.optJSONObject("body");
            }
            if (jSONObject == null) {
                return true;
            }
            if (jSONObject.has("subscriptionId")) {
                String string = jSONObject.getString("subscriptionId");
                c cVar = c.f17176a;
                cVar.a("SubMsgingEventsResponse", "'subscriptionId' == " + string + ". Please review task LE-87598 !");
            } else {
                c.f17176a.p("SubMsgingEventsResponse", "'subscriptionId' doesn't exist! please review task LE-87598 !");
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: j */
    public q.a h(JSONObject jSONObject) {
        return new q.a(jSONObject);
    }
}
