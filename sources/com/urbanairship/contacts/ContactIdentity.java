package com.urbanairship.contacts;

import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\b\b\u0018\u0000  2\u00020\u0001:\u0001 B!\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\n\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006!"}, d2 = {"Lcom/urbanairship/contacts/ContactIdentity;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "component1", "", "component2", "component3", "contactId", "isAnonymous", "namedUserId", "copy", "toString", "", "hashCode", "", "other", "equals", "a", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "b", "Z", "()Z", "c", "getNamedUserId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "jsonValue", "(Lcom/urbanairship/json/JsonValue;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class ContactIdentity implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37097a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37098b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37099c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/contacts/ContactIdentity$Companion;", "", "()V", "CONTACT_ID_KEY", "", "IS_ANONYMOUS_KEY", "NAMED_USER_ID_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ContactIdentity(@NotNull String str, boolean z10, String str2) {
        this.f37097a = str;
        this.f37098b = z10;
        this.f37099c = str2;
    }

    public static /* synthetic */ ContactIdentity copy$default(ContactIdentity contactIdentity, String str, boolean z10, String str2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = contactIdentity.getContactId();
            }
            if ((i10 & 2) != 0) {
                z10 = contactIdentity.isAnonymous();
            }
            if ((i10 & 4) != 0) {
                str2 = contactIdentity.getNamedUserId();
            }
            return contactIdentity.copy(str, z10, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @NotNull
    public final String component1() {
        return getContactId();
    }

    public final boolean component2() {
        return isAnonymous();
    }

    public final String component3() {
        return getNamedUserId();
    }

    @NotNull
    public final ContactIdentity copy(@NotNull String str, boolean z10, String str2) {
        return new ContactIdentity(str, z10, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContactIdentity)) {
            return false;
        }
        ContactIdentity contactIdentity = (ContactIdentity) obj;
        return Intrinsics.a(getContactId(), contactIdentity.getContactId()) && isAnonymous() == contactIdentity.isAnonymous() && Intrinsics.a(getNamedUserId(), contactIdentity.getNamedUserId());
    }

    @NotNull
    public String getContactId() {
        return this.f37097a;
    }

    public String getNamedUserId() {
        return this.f37099c;
    }

    public int hashCode() {
        int hashCode = getContactId().hashCode() * 31;
        boolean isAnonymous = isAnonymous();
        if (isAnonymous) {
            isAnonymous = true;
        }
        return ((hashCode + (isAnonymous ? 1 : 0)) * 31) + (getNamedUserId() == null ? 0 : getNamedUserId().hashCode());
    }

    public boolean isAnonymous() {
        return this.f37098b;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("contact_id", getContactId()), y.a("is_anonymous", Boolean.valueOf(isAnonymous())), y.a("named_user_id", getNamedUserId())).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "ContactIdentity(contactId=" + getContactId() + ", isAnonymous=" + isAnonymous() + ", namedUserId=" + getNamedUserId() + ')';
    }

    public ContactIdentity(@NotNull JsonValue jsonValue) {
        this(jsonValue.requireMap().require("contact_id").requireString(), jsonValue.requireMap().opt("is_anonymous").getBoolean(false), jsonValue.requireMap().opt("named_user_id").optString());
    }
}
