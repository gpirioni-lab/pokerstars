package com.urbanairship.http;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/http/RequestAuth;", "", "()V", "BasicAppAuth", "BasicAuth", "BearerToken", "ChannelTokenAuth", "ContactTokenAuth", "GeneratedAppToken", "GeneratedChannelToken", "Lcom/urbanairship/http/RequestAuth$BasicAppAuth;", "Lcom/urbanairship/http/RequestAuth$BasicAuth;", "Lcom/urbanairship/http/RequestAuth$BearerToken;", "Lcom/urbanairship/http/RequestAuth$ChannelTokenAuth;", "Lcom/urbanairship/http/RequestAuth$ContactTokenAuth;", "Lcom/urbanairship/http/RequestAuth$GeneratedAppToken;", "Lcom/urbanairship/http/RequestAuth$GeneratedChannelToken;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RequestAuth {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/urbanairship/http/RequestAuth$BasicAppAuth;", "Lcom/urbanairship/http/RequestAuth;", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BasicAppAuth extends RequestAuth {
        @NotNull
        public static final BasicAppAuth INSTANCE = new BasicAppAuth();

        private BasicAppAuth() {
            super((DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/urbanairship/http/RequestAuth$BasicAuth;", "Lcom/urbanairship/http/RequestAuth;", "", "component1", "component2", "user", "password", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getUser", "()Ljava/lang/String;", "b", "getPassword", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class BasicAuth extends RequestAuth {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37328a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f37329b;

        public BasicAuth(@NotNull String str, @NotNull String str2) {
            super((DefaultConstructorMarker) null);
            this.f37328a = str;
            this.f37329b = str2;
        }

        public static /* synthetic */ BasicAuth copy$default(BasicAuth basicAuth, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = basicAuth.f37328a;
            }
            if ((i10 & 2) != 0) {
                str2 = basicAuth.f37329b;
            }
            return basicAuth.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f37328a;
        }

        @NotNull
        public final String component2() {
            return this.f37329b;
        }

        @NotNull
        public final BasicAuth copy(@NotNull String str, @NotNull String str2) {
            return new BasicAuth(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BasicAuth)) {
                return false;
            }
            BasicAuth basicAuth = (BasicAuth) obj;
            return Intrinsics.a(this.f37328a, basicAuth.f37328a) && Intrinsics.a(this.f37329b, basicAuth.f37329b);
        }

        @NotNull
        public final String getPassword() {
            return this.f37329b;
        }

        @NotNull
        public final String getUser() {
            return this.f37328a;
        }

        public int hashCode() {
            return (this.f37328a.hashCode() * 31) + this.f37329b.hashCode();
        }

        @NotNull
        public String toString() {
            return "BasicAuth(user=" + this.f37328a + ", password=" + this.f37329b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/http/RequestAuth$BearerToken;", "Lcom/urbanairship/http/RequestAuth;", "", "component1", "token", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class BearerToken extends RequestAuth {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37330a;

        public BearerToken(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f37330a = str;
        }

        public static /* synthetic */ BearerToken copy$default(BearerToken bearerToken, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bearerToken.f37330a;
            }
            return bearerToken.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f37330a;
        }

        @NotNull
        public final BearerToken copy(@NotNull String str) {
            return new BearerToken(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BearerToken) && Intrinsics.a(this.f37330a, ((BearerToken) obj).f37330a);
        }

        @NotNull
        public final String getToken() {
            return this.f37330a;
        }

        public int hashCode() {
            return this.f37330a.hashCode();
        }

        @NotNull
        public String toString() {
            return "BearerToken(token=" + this.f37330a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/http/RequestAuth$ChannelTokenAuth;", "Lcom/urbanairship/http/RequestAuth;", "", "component1", "channelId", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class ChannelTokenAuth extends RequestAuth {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37331a;

        public ChannelTokenAuth(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f37331a = str;
        }

        public static /* synthetic */ ChannelTokenAuth copy$default(ChannelTokenAuth channelTokenAuth, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = channelTokenAuth.f37331a;
            }
            return channelTokenAuth.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f37331a;
        }

        @NotNull
        public final ChannelTokenAuth copy(@NotNull String str) {
            return new ChannelTokenAuth(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ChannelTokenAuth) && Intrinsics.a(this.f37331a, ((ChannelTokenAuth) obj).f37331a);
        }

        @NotNull
        public final String getChannelId() {
            return this.f37331a;
        }

        public int hashCode() {
            return this.f37331a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChannelTokenAuth(channelId=" + this.f37331a + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/http/RequestAuth$ContactTokenAuth;", "Lcom/urbanairship/http/RequestAuth;", "", "component1", "contactId", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class ContactTokenAuth extends RequestAuth {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37332a;

        public ContactTokenAuth(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f37332a = str;
        }

        public static /* synthetic */ ContactTokenAuth copy$default(ContactTokenAuth contactTokenAuth, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = contactTokenAuth.f37332a;
            }
            return contactTokenAuth.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f37332a;
        }

        @NotNull
        public final ContactTokenAuth copy(@NotNull String str) {
            return new ContactTokenAuth(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ContactTokenAuth) && Intrinsics.a(this.f37332a, ((ContactTokenAuth) obj).f37332a);
        }

        @NotNull
        public final String getContactId() {
            return this.f37332a;
        }

        public int hashCode() {
            return this.f37332a.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactTokenAuth(contactId=" + this.f37332a + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/urbanairship/http/RequestAuth$GeneratedAppToken;", "Lcom/urbanairship/http/RequestAuth;", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GeneratedAppToken extends RequestAuth {
        @NotNull
        public static final GeneratedAppToken INSTANCE = new GeneratedAppToken();

        private GeneratedAppToken() {
            super((DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/http/RequestAuth$GeneratedChannelToken;", "Lcom/urbanairship/http/RequestAuth;", "", "component1", "channelId", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class GeneratedChannelToken extends RequestAuth {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37333a;

        public GeneratedChannelToken(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f37333a = str;
        }

        public static /* synthetic */ GeneratedChannelToken copy$default(GeneratedChannelToken generatedChannelToken, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = generatedChannelToken.f37333a;
            }
            return generatedChannelToken.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f37333a;
        }

        @NotNull
        public final GeneratedChannelToken copy(@NotNull String str) {
            return new GeneratedChannelToken(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GeneratedChannelToken) && Intrinsics.a(this.f37333a, ((GeneratedChannelToken) obj).f37333a);
        }

        @NotNull
        public final String getChannelId() {
            return this.f37333a;
        }

        public int hashCode() {
            return this.f37333a.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeneratedChannelToken(channelId=" + this.f37333a + ')';
        }
    }

    private RequestAuth() {
    }

    public /* synthetic */ RequestAuth(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
