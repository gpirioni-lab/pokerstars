package lb;

import b7.b;
import b7.n;
import b7.r;
import com.liveperson.infra.g;
import gb.g3;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001B/\u0012\u0006\u0010\u001d\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010\b\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u000bH\u0014R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00148\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002XD¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR(\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006 "}, d2 = {"Llb/t;", "Lb7/b;", "Lb7/n;", "Lcom/liveperson/infra/g;", "", "", "callBack", "", "n", "e", "g", "Lx8/a;", "h", "d", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "conversationId", "Ljava/util/ArrayList;", "Lgb/g3;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getConversationFieldList", "()Ljava/util/ArrayList;", "conversationFieldList", "f", "TAG", "Lcom/liveperson/infra/g;", "callback", "socketUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class t extends b<n, t> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f26578d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<g3> f26579e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final String f26580f = "UpdateConversationFieldRequest";
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public g<String, Throwable> f26581g;

    @Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"lb/t$a", "Lx8/a;", "Lb7/n;", "Llb/t;", "Lorg/json/JSONObject;", "jsonObject", "j", "response", "", "i", "", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends x8.a<n, t> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f26582b;

        a(t tVar) {
            this.f26582b = tVar;
        }

        public String a() {
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(n nVar) {
            Integer num;
            if (nVar != null) {
                num = Integer.valueOf(nVar.f18334a);
            } else {
                num = null;
            }
            if (num.intValue() > 201) {
                c cVar = c.f17176a;
                String m10 = this.f26582b.f26580f;
                cVar.p(m10, "Received bad response ( " + nVar.f18334a + " ).");
                g l10 = this.f26582b.f26581g;
                if (l10 == null) {
                    return true;
                }
                l10.onError(new Exception("Failed to update conversation field, response: " + nVar));
                return true;
            }
            c cVar2 = c.f17176a;
            String m11 = this.f26582b.f26580f;
            cVar2.a(m11, "Successfully updated conversation fields: " + nVar);
            g l11 = this.f26582b.f26581g;
            if (l11 == null) {
                return true;
            }
            l11.onSuccess(nVar.a());
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: j */
        public n h(JSONObject jSONObject) {
            return new n(jSONObject);
        }
    }

    public t(@NotNull String str, @NotNull String str2, @NotNull ArrayList<g3> arrayList) {
        super(str);
        this.f26578d = str2;
        this.f26579e = arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String e() {
        return new r(this.f26578d, "ParticipantsChange", this.f26579e).c(f());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String g() {
        return this.f26580f;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public x8.a<n, t> h() {
        return new a(this);
    }

    public final void n(@NotNull g<String, Throwable> gVar) {
        this.f26581g = gVar;
    }
}
