package com.urbanairship.experiment;

import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/experiment/MessageInfo;", "", "other", "", "equals", "", "hashCode", "", "a", "Ljava/lang/String;", "getMessageType", "()Ljava/lang/String;", "messageType", "Lcom/urbanairship/json/JsonValue;", "b", "Lcom/urbanairship/json/JsonValue;", "getCampaigns", "()Lcom/urbanairship/json/JsonValue;", "campaigns", "<init>", "(Ljava/lang/String;Lcom/urbanairship/json/JsonValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class MessageInfo {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37288a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonValue f37289b;

    public MessageInfo(@NotNull String str, JsonValue jsonValue) {
        this.f37288a = str;
        this.f37289b = jsonValue;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<MessageInfo> cls2 = MessageInfo.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.a(cls2, cls) && Intrinsics.a(this.f37288a, ((MessageInfo) obj).f37288a)) {
            return true;
        }
        return false;
    }

    public final JsonValue getCampaigns() {
        return this.f37289b;
    }

    @NotNull
    public final String getMessageType() {
        return this.f37288a;
    }

    public int hashCode() {
        return this.f37288a.hashCode();
    }
}
