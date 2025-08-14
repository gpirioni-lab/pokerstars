package com.urbanairship.experiment;

import com.google.firebase.messaging.Constants;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/urbanairship/experiment/MessageCriteria;", "", "Lcom/urbanairship/experiment/MessageInfo;", "info", "", "evaluate", "Lcom/urbanairship/json/JsonPredicate;", "component1", "component2", "messageTypePredicate", "campaignPredicate", "copy", "", "toString", "", "hashCode", "other", "equals", "a", "Lcom/urbanairship/json/JsonPredicate;", "getMessageTypePredicate", "()Lcom/urbanairship/json/JsonPredicate;", "b", "getCampaignPredicate", "<init>", "(Lcom/urbanairship/json/JsonPredicate;Lcom/urbanairship/json/JsonPredicate;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class MessageCriteria {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final JsonPredicate f37285a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonPredicate f37286b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/experiment/MessageCriteria$Companion;", "", "()V", "KEY_PREDICATE", "", "KEY_PREDICATE_CAMPAIGNS", "fromJson", "Lcom/urbanairship/experiment/MessageCriteria;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f37287l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f37287l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse MessageCriteria from json " + this.f37287l;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MessageCriteria fromJson$urbanairship_core_release(@NotNull JsonMap jsonMap) {
            JsonPredicate jsonPredicate;
            JsonPredicate jsonPredicate2;
            try {
                if (jsonMap.containsKey(Constants.MessagePayloadKeys.MESSAGE_TYPE)) {
                    jsonPredicate = JsonPredicate.parse(jsonMap.opt(Constants.MessagePayloadKeys.MESSAGE_TYPE));
                } else {
                    jsonPredicate = null;
                }
                if (jsonMap.containsKey("campaigns")) {
                    jsonPredicate2 = JsonPredicate.parse(jsonMap.opt("campaigns"));
                } else {
                    jsonPredicate2 = null;
                }
                return new MessageCriteria(jsonPredicate, jsonPredicate2);
            } catch (JsonException unused) {
                UALog.e$default((Throwable) null, new a(jsonMap), 1, (Object) null);
                return null;
            }
        }
    }

    public MessageCriteria(JsonPredicate jsonPredicate, JsonPredicate jsonPredicate2) {
        this.f37285a = jsonPredicate;
        this.f37286b = jsonPredicate2;
    }

    public static /* synthetic */ MessageCriteria copy$default(MessageCriteria messageCriteria, JsonPredicate jsonPredicate, JsonPredicate jsonPredicate2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonPredicate = messageCriteria.f37285a;
        }
        if ((i10 & 2) != 0) {
            jsonPredicate2 = messageCriteria.f37286b;
        }
        return messageCriteria.copy(jsonPredicate, jsonPredicate2);
    }

    public final JsonPredicate component1() {
        return this.f37285a;
    }

    public final JsonPredicate component2() {
        return this.f37286b;
    }

    @NotNull
    public final MessageCriteria copy(JsonPredicate jsonPredicate, JsonPredicate jsonPredicate2) {
        return new MessageCriteria(jsonPredicate, jsonPredicate2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageCriteria)) {
            return false;
        }
        MessageCriteria messageCriteria = (MessageCriteria) obj;
        return Intrinsics.a(this.f37285a, messageCriteria.f37285a) && Intrinsics.a(this.f37286b, messageCriteria.f37286b);
    }

    public final boolean evaluate(@NotNull MessageInfo messageInfo) {
        boolean z10;
        boolean z11;
        JsonPredicate jsonPredicate = this.f37285a;
        if (jsonPredicate != null) {
            z10 = jsonPredicate.apply((JsonSerializable) JsonValue.wrap(messageInfo.getMessageType()));
        } else {
            z10 = false;
        }
        JsonPredicate jsonPredicate2 = this.f37286b;
        if (jsonPredicate2 != null) {
            z11 = jsonPredicate2.apply((JsonSerializable) messageInfo.getCampaigns());
        } else {
            z11 = false;
        }
        if (z10 || z11) {
            return true;
        }
        return false;
    }

    public final JsonPredicate getCampaignPredicate() {
        return this.f37286b;
    }

    public final JsonPredicate getMessageTypePredicate() {
        return this.f37285a;
    }

    public int hashCode() {
        JsonPredicate jsonPredicate = this.f37285a;
        int i10 = 0;
        int hashCode = (jsonPredicate == null ? 0 : jsonPredicate.hashCode()) * 31;
        JsonPredicate jsonPredicate2 = this.f37286b;
        if (jsonPredicate2 != null) {
            i10 = jsonPredicate2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "MessageCriteria(messageTypePredicate=" + this.f37285a + ", campaignPredicate=" + this.f37286b + ')';
    }
}
