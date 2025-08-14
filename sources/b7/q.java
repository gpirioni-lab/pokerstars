package b7;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0003B#\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lb7/q;", "Lb7/a;", "", "a", "Lorg/json/JSONObject;", "json", "", "b", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "conversationId", "c", "getDialogId", "dialogId", "", "d", "Ljava/lang/Integer;", "fromSeq", "e", "requestType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class q extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f17284b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f17285c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f17286d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f17287e = "ms.SubscribeMessagingEvents";

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\tR\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lb7/q$a;", "Ld7/a;", "", "Lorg/json/JSONObject;", "b", "Lorg/json/JSONObject;", "a", "()Lorg/json/JSONObject;", "setObj", "(Lorg/json/JSONObject;)V", "obj", "<init>", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends d7.a<Unit> {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private JSONObject f17288b;

        public a(@NotNull JSONObject jSONObject) {
            super(jSONObject);
            this.f17288b = jSONObject;
        }

        @NotNull
        public final JSONObject a() {
            return this.f17288b;
        }
    }

    public q(@NotNull String str, @NotNull String str2, Integer num) {
        this.f17284b = str;
        this.f17285c = str2;
        this.f17286d = num;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a() {
        return this.f17287e;
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) {
        JSONObject jSONObject2 = this.f17224a;
        if (jSONObject2 != null) {
            jSONObject2.put("dialogId", this.f17285c);
        }
        JSONObject jSONObject3 = this.f17224a;
        if (jSONObject3 != null) {
            jSONObject3.put("conversationId", this.f17284b);
        }
        Integer num = this.f17286d;
        if (num != null) {
            num.intValue();
            JSONObject jSONObject4 = this.f17224a;
            if (jSONObject4 != null) {
                jSONObject4.put("fromSeq", this.f17286d.intValue());
            }
        }
        if (jSONObject != null) {
            jSONObject.put("body", this.f17224a);
        }
    }
}
