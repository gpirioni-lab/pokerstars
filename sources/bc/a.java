package bc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0004BG\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0005\u001a\u0004\b\u000b\u0010\u0006R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0005\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0005\u001a\u0004\b\b\u0010\u0006\"\u0004\b\u0018\u0010\u0011¨\u0006\u001d"}, d2 = {"Lbc/a;", "", "", "toString", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "campaignId", "b", "e", "engagementId", "c", "getEngagementRevision", "engagementRevision", "d", "contextId", "setConversationId", "(Ljava/lang/String;)V", "conversationId", "f", "getStatus", "setStatus", "status", "g", "setConnectorId", "connectorId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final C0277a f20584h = new C0277a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f20585a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f20586b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f20587c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f20588d;

    /* renamed from: e  reason: collision with root package name */
    private String f20589e;

    /* renamed from: f  reason: collision with root package name */
    private String f20590f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private String f20591g;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lbc/a$a;", "", "Lorg/json/JSONObject;", "engagementDetailsJson", "Lbc/a;", "a", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: bc.a$a  reason: collision with other inner class name */
    public static final class C0277a {
        private C0277a() {
        }

        public /* synthetic */ C0277a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull JSONObject jSONObject) {
            return new a(jSONObject.optString(d.f20603e), jSONObject.optString(d.f20604f), jSONObject.optString(d.f20605g), jSONObject.optString(d.f20606h), jSONObject.optString(d.f20607i), jSONObject.optString(d.f20608j), jSONObject.optString(d.f20609k));
        }
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6, @NotNull String str7) {
        this.f20585a = str;
        this.f20586b = str2;
        this.f20587c = str3;
        this.f20588d = str4;
        this.f20589e = str5;
        this.f20590f = str6;
        this.f20591g = str7;
    }

    @NotNull
    public final String a() {
        return this.f20585a;
    }

    @NotNull
    public final String b() {
        return this.f20591g;
    }

    @NotNull
    public final String c() {
        return this.f20588d;
    }

    public final String d() {
        return this.f20589e;
    }

    @NotNull
    public final String e() {
        return this.f20586b;
    }

    @NotNull
    public String toString() {
        return "{campaignId=" + this.f20585a + ", engagementId=" + this.f20586b + ", engagementRevision=" + this.f20587c + ", contextId=" + this.f20588d + ", conversationId=" + this.f20589e + ", status=" + this.f20590f + ", connectorId=" + this.f20591g + '}';
    }
}
