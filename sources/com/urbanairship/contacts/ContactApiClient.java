package com.urbanairship.contacts;

import android.net.Uri;
import com.appsflyer.AppsFlyerProperties;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.DateUtils;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u0000 D2\u00020\u0001:\u00027EB#\u0012\u0006\u00109\u001a\u000206\u0012\b\b\u0002\u0010=\u001a\u00020:\u0012\b\b\u0002\u0010A\u001a\u00020>¢\u0006\u0004\bB\u0010CJ;\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0004\b \u0010!J9\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J9\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J1\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b*\u0010+JQ\u00104\u001a\b\u0012\u0004\u0012\u0002030\n2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010,2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010,H@ø\u0001\u0000¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0012X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0012X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0012X\u0004¢\u0006\u0006\n\u0004\b?\u0010@\u0002\u0004\n\u0002\b\u0019¨\u0006F"}, d2 = {"Lcom/urbanairship/contacts/ContactApiClient;", "", "", "contactId", "Landroid/net/Uri;", "url", "Lcom/urbanairship/json/JsonSerializable;", "payload", "Lcom/urbanairship/contacts/ChannelType;", "channelType", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/contacts/AssociatedChannel;", "i", "(Ljava/lang/String;Landroid/net/Uri;Lcom/urbanairship/json/JsonSerializable;Lcom/urbanairship/contacts/ChannelType;Lkotlin/coroutines/d;)Ljava/lang/Object;", "channelId", "requestAction", "Lcom/urbanairship/contacts/ContactApiClient$IdentityResult;", "g", "(Ljava/lang/String;Lcom/urbanairship/json/JsonSerializable;Lkotlin/coroutines/d;)Ljava/lang/Object;", "possiblyOrphanedContactId", "resolve", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "namedUserId", "identify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "reset", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "emailAddress", "Lcom/urbanairship/contacts/EmailRegistrationOptions;", "options", "Ljava/util/Locale;", "locale", "registerEmail", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/EmailRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/d;)Ljava/lang/Object;", "msisdn", "Lcom/urbanairship/contacts/SmsRegistrationOptions;", "registerSms", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/SmsRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/d;)Ljava/lang/Object;", "address", "Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "registerOpen", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/d;)Ljava/lang/Object;", "associatedChannel", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "tagGroupMutations", "Lcom/urbanairship/channel/AttributeMutation;", "attributeMutations", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "subscriptionListMutations", "", "update", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "Lcom/urbanairship/util/Clock;", "c", "Lcom/urbanairship/util/Clock;", "clock", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;Lcom/urbanairship/util/Clock;)V", "d", "IdentityResult", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class ContactApiClient {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a f37044d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f37045a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f37046b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Clock f37047c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b'\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b&\u0010\u0004¨\u0006)"}, d2 = {"Lcom/urbanairship/contacts/ContactApiClient$a;", "", "", "ACTION_KEY", "Ljava/lang/String;", "ADDRESS", "ASSOCIATE_KEY", "ATTRIBUTES", "CHANNEL_ID", "CHANNEL_KEY", "COMMERCIAL_OPTED_IN_KEY", "CONTACT_ID", "DEVICE_INFO", "DEVICE_TYPE", "EMAIL_PATH", "IDENTIFIERS_KEY", "IDENTIFY_PATH", "LOCALE_COUNTRY", "LOCALE_LANGUAGE", "MSISDN_KEY", "NAMED_USER_ID", "OPEN_CHANNEL_PATH", "OPEN_KEY", "OPT_IN_CLASSIC", "OPT_IN_DOUBLE", "OPT_IN_KEY", "OPT_IN_MODE_KEY", "PLATFORM_NAME_KEY", "POSSIBLY_ORPHANED_CONTACT_ID_KEY", "PROPERTIES_KEY", "SENDER_KEY", "SMS_PATH", "SUBSCRIPTION_LISTS", "TAGS", "TIMEZONE", "TRANSACTIONAL_OPTED_IN_KEY", "TYPE", "TYPE_KEY", "UPDATE_PATH", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactApiClient", f = "ContactApiClient.kt", l = {207}, m = "associatedChannel$suspendImpl")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37053q;

        /* renamed from: r  reason: collision with root package name */
        Object f37054r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37055s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactApiClient f37056t;

        /* renamed from: u  reason: collision with root package name */
        int f37057u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ContactApiClient contactApiClient, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f37056t = contactApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37055s = obj;
            this.f37057u |= Integer.MIN_VALUE;
            return ContactApiClient.e(this.f37056t, (String) null, (String) null, (ChannelType) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37058l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ ChannelType f37059m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ Request f37060n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, ChannelType channelType, Request request) {
            super(0);
            this.f37058l = str;
            this.f37059m = channelType;
            this.f37060n = request;
        }

        @NotNull
        public final String invoke() {
            return "Associating channel " + this.f37058l + " type " + this.f37059m + " request: " + this.f37060n;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37061l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ ChannelType f37062m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ RequestResult<AssociatedChannel> f37063n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, ChannelType channelType, RequestResult<AssociatedChannel> requestResult) {
            super(0);
            this.f37061l = str;
            this.f37062m = channelType;
            this.f37063n = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Association channel " + this.f37061l + " type " + this.f37062m + " result: " + this.f37063n;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactApiClient", f = "ContactApiClient.kt", l = {318}, m = "performIdentify")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37064q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37065r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ ContactApiClient f37066s;

        /* renamed from: t  reason: collision with root package name */
        int f37067t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(ContactApiClient contactApiClient, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f37066s = contactApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37065r = obj;
            this.f37067t |= Integer.MIN_VALUE;
            return this.f37066s.g((String) null, (JsonSerializable) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37068l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Request f37069m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, Request request) {
            super(0);
            this.f37068l = str;
            this.f37069m = request;
        }

        @NotNull
        public final String invoke() {
            return "Identifying contact for channel " + this.f37068l + " request: " + this.f37069m;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37070l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<IdentityResult> f37071m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, RequestResult<IdentityResult> requestResult) {
            super(0);
            this.f37070l = str;
            this.f37071m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Identifying contact for channel " + this.f37070l + " result: " + this.f37071m;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactApiClient", f = "ContactApiClient.kt", l = {276, 287}, m = "registerAndAssociate")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37072q;

        /* renamed from: r  reason: collision with root package name */
        Object f37073r;

        /* renamed from: s  reason: collision with root package name */
        Object f37074s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f37075t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ ContactApiClient f37076u;

        /* renamed from: v  reason: collision with root package name */
        int f37077v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(ContactApiClient contactApiClient, kotlin.coroutines.d<? super h> dVar) {
            super(dVar);
            this.f37076u = contactApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37075t = obj;
            this.f37077v |= Integer.MIN_VALUE;
            return this.f37076u.i((String) null, (Uri) null, (JsonSerializable) null, (ChannelType) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ChannelType f37078l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Request f37079m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(ChannelType channelType, Request request) {
            super(0);
            this.f37078l = channelType;
            this.f37079m = request;
        }

        @NotNull
        public final String invoke() {
            return "Registering channel " + this.f37078l + " request: " + this.f37079m;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/contacts/AssociatedChannel;", "b", "(Ljava/lang/String;)Lcom/urbanairship/contacts/AssociatedChannel;"}, k = 3, mv = {1, 7, 1})
    static final class j extends t implements Function1<String, AssociatedChannel> {

        /* renamed from: l  reason: collision with root package name */
        public static final j f37080l = new j();

        j() {
            super(1);
        }

        /* renamed from: b */
        public final AssociatedChannel invoke(String str) {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class k extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ChannelType f37081l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<String> f37082m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(ChannelType channelType, RequestResult<String> requestResult) {
            super(0);
            this.f37081l = channelType;
            this.f37082m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Registering channel " + this.f37081l + " result: " + this.f37082m;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactApiClient", f = "ContactApiClient.kt", l = {249}, m = "update$suspendImpl")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37083q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37084r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ ContactApiClient f37085s;

        /* renamed from: t  reason: collision with root package name */
        int f37086t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(ContactApiClient contactApiClient, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f37085s = contactApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37084r = obj;
            this.f37086t |= Integer.MIN_VALUE;
            return ContactApiClient.p(this.f37085s, (String) null, (List) null, (List) null, (List) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class m extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37087l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Request f37088m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(String str, Request request) {
            super(0);
            this.f37087l = str;
            this.f37088m = request;
        }

        @NotNull
        public final String invoke() {
            return "Updating contact " + this.f37087l + " request: " + this.f37088m;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class n extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f37089l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<Unit> f37090m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(String str, RequestResult<Unit> requestResult) {
            super(0);
            this.f37089l = str;
            this.f37090m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Updating contact " + this.f37089l + " result: " + this.f37090m;
        }
    }

    public ContactApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession, @NotNull Clock clock) {
        this.f37045a = airshipRuntimeConfig;
        this.f37046b = suspendingRequestSession;
        this.f37047c = clock;
    }

    /* access modifiers changed from: private */
    public static final AssociatedChannel d(String str, ChannelType channelType, int i10, Map map, String str2) {
        if (i10 == 200) {
            return new AssociatedChannel(str, channelType);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object e(com.urbanairship.contacts.ContactApiClient r18, java.lang.String r19, java.lang.String r20, com.urbanairship.contacts.ChannelType r21, kotlin.coroutines.d r22) throws com.urbanairship.http.RequestException {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            boolean r5 = r4 instanceof com.urbanairship.contacts.ContactApiClient.b
            if (r5 == 0) goto L_0x001d
            r5 = r4
            com.urbanairship.contacts.ContactApiClient$b r5 = (com.urbanairship.contacts.ContactApiClient.b) r5
            int r6 = r5.f37057u
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L_0x001d
            int r6 = r6 - r7
            r5.f37057u = r6
            goto L_0x0022
        L_0x001d:
            com.urbanairship.contacts.ContactApiClient$b r5 = new com.urbanairship.contacts.ContactApiClient$b
            r5.<init>(r0, r4)
        L_0x0022:
            java.lang.Object r4 = r5.f37055s
            java.lang.Object r6 = vk.d.f()
            int r7 = r5.f37057u
            r8 = 1
            if (r7 == 0) goto L_0x0044
            if (r7 != r8) goto L_0x003c
            java.lang.Object r0 = r5.f37054r
            com.urbanairship.contacts.ChannelType r0 = (com.urbanairship.contacts.ChannelType) r0
            java.lang.Object r1 = r5.f37053q
            java.lang.String r1 = (java.lang.String) r1
            sk.u.b(r4)
            goto L_0x00f4
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            sk.u.b(r4)
            com.urbanairship.config.AirshipRuntimeConfig r4 = r0.f37045a
            com.urbanairship.config.AirshipUrlConfig r4 = r4.getUrlConfig()
            com.urbanairship.config.UrlBuilder r4 = r4.deviceUrl()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "api/contacts/"
            r7.append(r9)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            com.urbanairship.config.UrlBuilder r4 = r4.appendEncodedPath(r7)
            android.net.Uri r10 = r4.build()
            kotlin.Pair[] r4 = new kotlin.Pair[r8]
            r7 = 2
            kotlin.Pair[] r9 = new kotlin.Pair[r7]
            java.lang.String r11 = r21.toString()
            java.util.Locale r12 = java.util.Locale.ROOT
            java.lang.String r11 = r11.toLowerCase(r12)
            java.lang.String r12 = "device_type"
            kotlin.Pair r11 = sk.y.a(r12, r11)
            r12 = 0
            r9[r12] = r11
            java.lang.String r11 = "channel_id"
            kotlin.Pair r11 = sk.y.a(r11, r2)
            r9[r8] = r11
            com.urbanairship.json.JsonMap r9 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r9)
            java.util.List r9 = kotlin.collections.q.e(r9)
            java.lang.String r11 = "associate"
            kotlin.Pair r9 = sk.y.a(r11, r9)
            r4[r12] = r9
            com.urbanairship.json.JsonMap r4 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r4)
            kotlin.Pair[] r7 = new kotlin.Pair[r7]
            java.lang.String r9 = "Accept"
            java.lang.String r11 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r9 = sk.y.a(r9, r11)
            r7[r12] = r9
            com.urbanairship.config.AirshipRuntimeConfig r9 = r0.f37045a
            com.urbanairship.AirshipConfigOptions r9 = r9.getConfigOptions()
            java.lang.String r9 = r9.appKey
            java.lang.String r11 = "X-UA-Appkey"
            kotlin.Pair r9 = sk.y.a(r11, r9)
            r7[r8] = r9
            java.util.Map r14 = kotlin.collections.n0.l(r7)
            com.urbanairship.http.Request r7 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$ContactTokenAuth r12 = new com.urbanairship.http.RequestAuth$ContactTokenAuth
            r12.<init>(r1)
            com.urbanairship.http.RequestBody$Json r13 = new com.urbanairship.http.RequestBody$Json
            r13.<init>((com.urbanairship.json.JsonSerializable) r4)
            r15 = 0
            r16 = 32
            r17 = 0
            java.lang.String r11 = "POST"
            r9 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            com.urbanairship.contacts.ContactApiClient$c r1 = new com.urbanairship.contacts.ContactApiClient$c
            r1.<init>(r2, r3, r7)
            r4 = 0
            com.urbanairship.UALog.d$default(r4, r1, r8, r4)
            com.urbanairship.http.SuspendingRequestSession r0 = r0.f37046b
            qi.f r1 = new qi.f
            r1.<init>(r2, r3)
            r5.f37053q = r2
            r5.f37054r = r3
            r5.f37057u = r8
            java.lang.Object r4 = r0.execute(r7, r1, r5)
            if (r4 != r6) goto L_0x00f2
            return r6
        L_0x00f2:
            r1 = r2
            r0 = r3
        L_0x00f4:
            r2 = r4
            com.urbanairship.http.RequestResult r2 = (com.urbanairship.http.RequestResult) r2
            com.urbanairship.contacts.ContactApiClient$d r3 = new com.urbanairship.contacts.ContactApiClient$d
            r3.<init>(r1, r0, r2)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactApiClient.e(com.urbanairship.contacts.ContactApiClient, java.lang.String, java.lang.String, com.urbanairship.contacts.ChannelType, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(java.lang.String r17, com.urbanairship.json.JsonSerializable r18, kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<com.urbanairship.contacts.ContactApiClient.IdentityResult>> r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            boolean r3 = r2 instanceof com.urbanairship.contacts.ContactApiClient.e
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.urbanairship.contacts.ContactApiClient$e r3 = (com.urbanairship.contacts.ContactApiClient.e) r3
            int r4 = r3.f37067t
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f37067t = r4
            goto L_0x001e
        L_0x0019:
            com.urbanairship.contacts.ContactApiClient$e r3 = new com.urbanairship.contacts.ContactApiClient$e
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f37065r
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f37067t
            r6 = 1
            if (r5 == 0) goto L_0x003c
            if (r5 != r6) goto L_0x0034
            java.lang.Object r1 = r3.f37064q
            java.lang.String r1 = (java.lang.String) r1
            sk.u.b(r2)
            goto L_0x00c2
        L_0x0034:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003c:
            sk.u.b(r2)
            com.urbanairship.config.AirshipRuntimeConfig r2 = r0.f37045a
            com.urbanairship.config.AirshipUrlConfig r2 = r2.getUrlConfig()
            com.urbanairship.config.UrlBuilder r2 = r2.deviceUrl()
            java.lang.String r5 = "api/contacts/identify/v2"
            com.urbanairship.config.UrlBuilder r2 = r2.appendEncodedPath(r5)
            android.net.Uri r8 = r2.build()
            r2 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r2]
            kotlin.Pair[] r5 = new kotlin.Pair[r6]
            com.urbanairship.config.AirshipRuntimeConfig r7 = r0.f37045a
            int r7 = r7.getPlatform()
            java.lang.String r7 = com.urbanairship.util.PlatformUtils.getDeviceType(r7)
            java.lang.String r9 = "device_type"
            kotlin.Pair r7 = sk.y.a(r9, r7)
            r9 = 0
            r5[r9] = r7
            com.urbanairship.json.JsonMap r5 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r5)
            java.lang.String r7 = "device_info"
            kotlin.Pair r5 = sk.y.a(r7, r5)
            r2[r9] = r5
            java.lang.String r5 = "action"
            r7 = r18
            kotlin.Pair r5 = sk.y.a(r5, r7)
            r2[r6] = r5
            com.urbanairship.json.JsonMap r2 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r2)
            java.lang.String r5 = "Accept"
            java.lang.String r7 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r5 = sk.y.a(r5, r7)
            java.util.Map r12 = kotlin.collections.m0.f(r5)
            com.urbanairship.http.Request r5 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$GeneratedChannelToken r10 = new com.urbanairship.http.RequestAuth$GeneratedChannelToken
            r10.<init>(r1)
            com.urbanairship.http.RequestBody$Json r11 = new com.urbanairship.http.RequestBody$Json
            r11.<init>((com.urbanairship.json.JsonSerializable) r2)
            r13 = 0
            r14 = 32
            r15 = 0
            java.lang.String r9 = "POST"
            r7 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            com.urbanairship.contacts.ContactApiClient$f r2 = new com.urbanairship.contacts.ContactApiClient$f
            r2.<init>(r1, r5)
            r7 = 0
            com.urbanairship.UALog.d$default(r7, r2, r6, r7)
            com.urbanairship.http.SuspendingRequestSession r2 = r0.f37046b
            qi.e r7 = new qi.e
            r7.<init>(r0)
            r3.f37064q = r1
            r3.f37067t = r6
            java.lang.Object r2 = r2.execute(r5, r7, r3)
            if (r2 != r4) goto L_0x00c2
            return r4
        L_0x00c2:
            r3 = r2
            com.urbanairship.http.RequestResult r3 = (com.urbanairship.http.RequestResult) r3
            com.urbanairship.contacts.ContactApiClient$g r4 = new com.urbanairship.contacts.ContactApiClient$g
            r4.<init>(r1, r3)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactApiClient.g(java.lang.String, com.urbanairship.json.JsonSerializable, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final IdentityResult h(ContactApiClient contactApiClient, int i10, Map map, String str) {
        if (UAHttpStatusUtil.inSuccessRange(i10)) {
            return new IdentityResult(JsonValue.parseString(str).requireMap(), contactApiClient.f37047c);
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object i(java.lang.String r19, android.net.Uri r20, com.urbanairship.json.JsonSerializable r21, com.urbanairship.contacts.ChannelType r22, kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<com.urbanairship.contacts.AssociatedChannel>> r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r22
            r2 = r23
            boolean r3 = r2 instanceof com.urbanairship.contacts.ContactApiClient.h
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.urbanairship.contacts.ContactApiClient$h r3 = (com.urbanairship.contacts.ContactApiClient.h) r3
            int r4 = r3.f37077v
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f37077v = r4
            goto L_0x001e
        L_0x0019:
            com.urbanairship.contacts.ContactApiClient$h r3 = new com.urbanairship.contacts.ContactApiClient$h
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f37075t
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f37077v
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L_0x004d
            if (r5 == r7) goto L_0x003c
            if (r5 != r6) goto L_0x0034
            sk.u.b(r2)
            goto L_0x00d2
        L_0x0034:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003c:
            java.lang.Object r1 = r3.f37074s
            com.urbanairship.contacts.ChannelType r1 = (com.urbanairship.contacts.ChannelType) r1
            java.lang.Object r5 = r3.f37073r
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r3.f37072q
            com.urbanairship.contacts.ContactApiClient r7 = (com.urbanairship.contacts.ContactApiClient) r7
            sk.u.b(r2)
            r10 = r5
            goto L_0x00aa
        L_0x004d:
            sk.u.b(r2)
            kotlin.Pair[] r2 = new kotlin.Pair[r6]
            r5 = 0
            java.lang.String r9 = "Accept"
            java.lang.String r10 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r9 = sk.y.a(r9, r10)
            r2[r5] = r9
            com.urbanairship.config.AirshipRuntimeConfig r5 = r0.f37045a
            com.urbanairship.AirshipConfigOptions r5 = r5.getConfigOptions()
            java.lang.String r5 = r5.appKey
            java.lang.String r9 = "X-UA-Appkey"
            kotlin.Pair r5 = sk.y.a(r9, r5)
            r2[r7] = r5
            java.util.Map r14 = kotlin.collections.n0.l(r2)
            com.urbanairship.http.Request r2 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$GeneratedAppToken r12 = com.urbanairship.http.RequestAuth.GeneratedAppToken.INSTANCE
            com.urbanairship.http.RequestBody$Json r13 = new com.urbanairship.http.RequestBody$Json
            r5 = r21
            r13.<init>((com.urbanairship.json.JsonSerializable) r5)
            r15 = 0
            r16 = 32
            r17 = 0
            java.lang.String r11 = "POST"
            r9 = r2
            r10 = r20
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            com.urbanairship.contacts.ContactApiClient$i r5 = new com.urbanairship.contacts.ContactApiClient$i
            r5.<init>(r1, r2)
            com.urbanairship.UALog.d$default(r8, r5, r7, r8)
            com.urbanairship.http.SuspendingRequestSession r5 = r0.f37046b
            qi.d r9 = new qi.d
            r9.<init>()
            r3.f37072q = r0
            r10 = r19
            r3.f37073r = r10
            r3.f37074s = r1
            r3.f37077v = r7
            java.lang.Object r2 = r5.execute(r2, r9, r3)
            if (r2 != r4) goto L_0x00a9
            return r4
        L_0x00a9:
            r7 = r0
        L_0x00aa:
            com.urbanairship.http.RequestResult r2 = (com.urbanairship.http.RequestResult) r2
            com.urbanairship.contacts.ContactApiClient$k r5 = new com.urbanairship.contacts.ContactApiClient$k
            r5.<init>(r1, r2)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r2, r5)
            java.lang.Object r5 = r2.getValue()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x00c3
            com.urbanairship.contacts.ContactApiClient$j r1 = com.urbanairship.contacts.ContactApiClient.j.f37080l
            com.urbanairship.http.RequestResult r1 = r2.map(r1)
            return r1
        L_0x00c3:
            r3.f37072q = r8
            r3.f37073r = r8
            r3.f37074s = r8
            r3.f37077v = r6
            java.lang.Object r2 = r7.associatedChannel(r10, r5, r1, r3)
            if (r2 != r4) goto L_0x00d2
            return r4
        L_0x00d2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactApiClient.i(java.lang.String, android.net.Uri, com.urbanairship.json.JsonSerializable, com.urbanairship.contacts.ChannelType, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final String j(int i10, Map map, String str) {
        if (UAHttpStatusUtil.inSuccessRange(i10)) {
            return JsonValue.parseString(str).optMap().opt("channel_id").requireString();
        }
        return null;
    }

    static /* synthetic */ Object k(ContactApiClient contactApiClient, String str, String str2, EmailRegistrationOptions emailRegistrationOptions, Locale locale, kotlin.coroutines.d dVar) {
        String str3;
        String str4;
        Uri build = contactApiClient.f37045a.getUrlConfig().deviceUrl().appendEncodedPath("api/channels/restricted/email/").build();
        Pair[] pairArr = new Pair[3];
        Pair[] pairArr2 = new Pair[7];
        pairArr2[0] = y.a(SessionDescription.ATTR_TYPE, "email");
        pairArr2[1] = y.a("address", str2);
        pairArr2[2] = y.a("timezone", TimeZone.getDefault().getID());
        pairArr2[3] = y.a("locale_language", locale.getLanguage());
        pairArr2[4] = y.a("locale_country", locale.getCountry());
        long b10 = emailRegistrationOptions.b();
        String str5 = null;
        if (b10 > 0) {
            str3 = DateUtils.createIso8601TimeStamp(b10);
        } else {
            str3 = null;
        }
        pairArr2[5] = y.a(EmailRegistrationOptions.COMMERCIAL_OPTED_IN_KEY, str3);
        long d10 = emailRegistrationOptions.d();
        if (d10 > 0) {
            str5 = DateUtils.createIso8601TimeStamp(d10);
        }
        pairArr2[6] = y.a(EmailRegistrationOptions.TRANSACTIONAL_OPTED_IN_KEY, str5);
        pairArr[0] = y.a(AppsFlyerProperties.CHANNEL, JsonExtensionsKt.jsonMapOf(pairArr2));
        emailRegistrationOptions.e();
        if (emailRegistrationOptions.e()) {
            str4 = "double";
        } else {
            str4 = "classic";
        }
        pairArr[1] = y.a("opt_in_mode", str4);
        pairArr[2] = y.a("properties", emailRegistrationOptions.c());
        return contactApiClient.i(str, build, JsonExtensionsKt.jsonMapOf(pairArr), ChannelType.EMAIL, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object p(com.urbanairship.contacts.ContactApiClient r16, java.lang.String r17, java.util.List r18, java.util.List r19, java.util.List r20, kotlin.coroutines.d r21) throws com.urbanairship.http.RequestException {
        /*
            r0 = r16
            r1 = r17
            r2 = r21
            boolean r3 = r2 instanceof com.urbanairship.contacts.ContactApiClient.l
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.urbanairship.contacts.ContactApiClient$l r3 = (com.urbanairship.contacts.ContactApiClient.l) r3
            int r4 = r3.f37086t
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f37086t = r4
            goto L_0x001e
        L_0x0019:
            com.urbanairship.contacts.ContactApiClient$l r3 = new com.urbanairship.contacts.ContactApiClient$l
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f37084r
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f37086t
            r6 = 1
            if (r5 == 0) goto L_0x003c
            if (r5 != r6) goto L_0x0034
            java.lang.Object r0 = r3.f37083q
            java.lang.String r0 = (java.lang.String) r0
            sk.u.b(r2)
            goto L_0x00f4
        L_0x0034:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003c:
            sk.u.b(r2)
            com.urbanairship.config.AirshipRuntimeConfig r2 = r0.f37045a
            com.urbanairship.config.AirshipUrlConfig r2 = r2.getUrlConfig()
            com.urbanairship.config.UrlBuilder r2 = r2.deviceUrl()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "api/contacts/"
            r5.append(r7)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            com.urbanairship.config.UrlBuilder r2 = r2.appendEncodedPath(r5)
            android.net.Uri r8 = r2.build()
            r2 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r2]
            if (r18 == 0) goto L_0x006c
            com.urbanairship.json.JsonMap r7 = com.urbanairship.contacts.ContactApiClientKt.a(r18)
            goto L_0x006d
        L_0x006c:
            r7 = 0
        L_0x006d:
            java.lang.String r9 = "tags"
            kotlin.Pair r7 = sk.y.a(r9, r7)
            r9 = 0
            r2[r9] = r7
            if (r19 == 0) goto L_0x0082
            boolean r7 = r19.isEmpty()
            if (r7 == 0) goto L_0x007f
            goto L_0x0082
        L_0x007f:
            r7 = r19
            goto L_0x0083
        L_0x0082:
            r7 = 0
        L_0x0083:
            java.lang.String r10 = "attributes"
            kotlin.Pair r7 = sk.y.a(r10, r7)
            r2[r6] = r7
            if (r20 == 0) goto L_0x0097
            boolean r7 = r20.isEmpty()
            if (r7 == 0) goto L_0x0094
            goto L_0x0097
        L_0x0094:
            r7 = r20
            goto L_0x0098
        L_0x0097:
            r7 = 0
        L_0x0098:
            java.lang.String r10 = "subscription_lists"
            kotlin.Pair r7 = sk.y.a(r10, r7)
            r10 = 2
            r2[r10] = r7
            com.urbanairship.json.JsonMap r2 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r2)
            kotlin.Pair[] r7 = new kotlin.Pair[r10]
            java.lang.String r10 = "Accept"
            java.lang.String r11 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r10 = sk.y.a(r10, r11)
            r7[r9] = r10
            com.urbanairship.config.AirshipRuntimeConfig r9 = r0.f37045a
            com.urbanairship.AirshipConfigOptions r9 = r9.getConfigOptions()
            java.lang.String r9 = r9.appKey
            java.lang.String r10 = "X-UA-Appkey"
            kotlin.Pair r9 = sk.y.a(r10, r9)
            r7[r6] = r9
            java.util.Map r12 = kotlin.collections.n0.l(r7)
            com.urbanairship.http.Request r15 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$ContactTokenAuth r10 = new com.urbanairship.http.RequestAuth$ContactTokenAuth
            r10.<init>(r1)
            com.urbanairship.http.RequestBody$Json r11 = new com.urbanairship.http.RequestBody$Json
            r11.<init>((com.urbanairship.json.JsonSerializable) r2)
            r13 = 0
            r14 = 32
            r2 = 0
            java.lang.String r9 = "POST"
            r7 = r15
            r5 = r15
            r15 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            com.urbanairship.contacts.ContactApiClient$m r2 = new com.urbanairship.contacts.ContactApiClient$m
            r2.<init>(r1, r5)
            r7 = 0
            com.urbanairship.UALog.d$default(r7, r2, r6, r7)
            com.urbanairship.http.SuspendingRequestSession r0 = r0.f37046b
            r3.f37083q = r1
            r3.f37086t = r6
            java.lang.Object r2 = r0.execute(r5, r3)
            if (r2 != r4) goto L_0x00f3
            return r4
        L_0x00f3:
            r0 = r1
        L_0x00f4:
            r1 = r2
            com.urbanairship.http.RequestResult r1 = (com.urbanairship.http.RequestResult) r1
            com.urbanairship.contacts.ContactApiClient$n r3 = new com.urbanairship.contacts.ContactApiClient$n
            r3.<init>(r0, r1)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactApiClient.p(com.urbanairship.contacts.ContactApiClient, java.lang.String, java.util.List, java.util.List, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    public Object associatedChannel(@NotNull String str, @NotNull String str2, @NotNull ChannelType channelType, @NotNull kotlin.coroutines.d<? super RequestResult<AssociatedChannel>> dVar) throws RequestException {
        return e(this, str, str2, channelType, dVar);
    }

    public Object identify(@NotNull String str, String str2, @NotNull String str3, String str4, @NotNull kotlin.coroutines.d<? super RequestResult<IdentityResult>> dVar) throws RequestException {
        return g(str, JsonExtensionsKt.jsonMapOf(y.a("named_user_id", str3), y.a(SessionDescription.ATTR_TYPE, "identify"), y.a("contact_id", str2), y.a("possibly_orphaned_contact_id", str4)), dVar);
    }

    public Object registerEmail(@NotNull String str, @NotNull String str2, @NotNull EmailRegistrationOptions emailRegistrationOptions, @NotNull Locale locale, @NotNull kotlin.coroutines.d<? super RequestResult<AssociatedChannel>> dVar) {
        return k(this, str, str2, emailRegistrationOptions, locale, dVar);
    }

    public Object registerOpen(@NotNull String str, @NotNull String str2, @NotNull OpenChannelRegistrationOptions openChannelRegistrationOptions, @NotNull Locale locale, @NotNull kotlin.coroutines.d<? super RequestResult<AssociatedChannel>> dVar) throws RequestException {
        return i(str, this.f37045a.getUrlConfig().deviceUrl().appendEncodedPath("api/channels/restricted/open/").build(), JsonExtensionsKt.jsonMapOf(y.a(AppsFlyerProperties.CHANNEL, JsonExtensionsKt.jsonMapOf(y.a(SessionDescription.ATTR_TYPE, "open"), y.a("opt_in", kotlin.coroutines.jvm.internal.b.a(true)), y.a("address", str2), y.a("timezone", TimeZone.getDefault().getID()), y.a("locale_language", locale.getLanguage()), y.a("locale_country", locale.getCountry()), y.a("open", JsonExtensionsKt.jsonMapOf(y.a("open_platform_name", openChannelRegistrationOptions.c()), y.a(OpenChannelRegistrationOptions.IDENTIFIERS_KEY, openChannelRegistrationOptions.b())))))), ChannelType.OPEN, dVar);
    }

    public Object registerSms(@NotNull String str, @NotNull String str2, @NotNull SmsRegistrationOptions smsRegistrationOptions, @NotNull Locale locale, @NotNull kotlin.coroutines.d<? super RequestResult<AssociatedChannel>> dVar) throws RequestException {
        return i(str, this.f37045a.getUrlConfig().deviceUrl().appendEncodedPath("api/channels/restricted/sms/").build(), JsonExtensionsKt.jsonMapOf(y.a("msisdn", str2), y.a("sender", smsRegistrationOptions.b()), y.a("timezone", TimeZone.getDefault().getID()), y.a("locale_language", locale.getLanguage()), y.a("locale_country", locale.getCountry())), ChannelType.SMS, dVar);
    }

    public Object reset(@NotNull String str, String str2, @NotNull kotlin.coroutines.d<? super RequestResult<IdentityResult>> dVar) throws RequestException {
        return g(str, JsonExtensionsKt.jsonMapOf(y.a(SessionDescription.ATTR_TYPE, "reset"), y.a("possibly_orphaned_contact_id", str2)), dVar);
    }

    public Object resolve(@NotNull String str, String str2, String str3, @NotNull kotlin.coroutines.d<? super RequestResult<IdentityResult>> dVar) throws RequestException {
        return g(str, JsonExtensionsKt.jsonMapOf(y.a("contact_id", str2), y.a(SessionDescription.ATTR_TYPE, WebComponentsConstants.RESOLVE), y.a("possibly_orphaned_contact_id", str3)), dVar);
    }

    public Object update(@NotNull String str, List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3, @NotNull kotlin.coroutines.d<? super RequestResult<Unit>> dVar) throws RequestException {
        return p(this, str, list, list2, list3, dVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ContactApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession, (i10 & 4) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%B\u0019\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b$\u0010*J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\u0006HÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000b\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006+"}, d2 = {"Lcom/urbanairship/contacts/ContactApiClient$IdentityResult;", "", "", "component1", "", "component2", "", "component3", "component4", "component5", "contactId", "isAnonymous", "channelAssociatedDateMs", "token", "tokenExpiryDateMs", "copy", "toString", "", "hashCode", "other", "equals", "a", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "b", "Z", "()Z", "c", "J", "getChannelAssociatedDateMs", "()J", "d", "getToken", "e", "getTokenExpiryDateMs", "<init>", "(Ljava/lang/String;ZJLjava/lang/String;J)V", "Lcom/urbanairship/json/JsonMap;", "jsonMap", "Lcom/urbanairship/util/Clock;", "clock", "(Lcom/urbanairship/json/JsonMap;Lcom/urbanairship/util/Clock;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class IdentityResult {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37048a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f37049b;

        /* renamed from: c  reason: collision with root package name */
        private final long f37050c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f37051d;

        /* renamed from: e  reason: collision with root package name */
        private final long f37052e;

        public IdentityResult(@NotNull String str, boolean z10, long j10, @NotNull String str2, long j11) {
            this.f37048a = str;
            this.f37049b = z10;
            this.f37050c = j10;
            this.f37051d = str2;
            this.f37052e = j11;
        }

        public static /* synthetic */ IdentityResult copy$default(IdentityResult identityResult, String str, boolean z10, long j10, String str2, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = identityResult.f37048a;
            }
            if ((i10 & 2) != 0) {
                z10 = identityResult.f37049b;
            }
            boolean z11 = z10;
            if ((i10 & 4) != 0) {
                j10 = identityResult.f37050c;
            }
            long j12 = j10;
            if ((i10 & 8) != 0) {
                str2 = identityResult.f37051d;
            }
            String str3 = str2;
            if ((i10 & 16) != 0) {
                j11 = identityResult.f37052e;
            }
            return identityResult.copy(str, z11, j12, str3, j11);
        }

        @NotNull
        public final String component1() {
            return this.f37048a;
        }

        public final boolean component2() {
            return this.f37049b;
        }

        public final long component3() {
            return this.f37050c;
        }

        @NotNull
        public final String component4() {
            return this.f37051d;
        }

        public final long component5() {
            return this.f37052e;
        }

        @NotNull
        public final IdentityResult copy(@NotNull String str, boolean z10, long j10, @NotNull String str2, long j11) {
            return new IdentityResult(str, z10, j10, str2, j11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IdentityResult)) {
                return false;
            }
            IdentityResult identityResult = (IdentityResult) obj;
            return Intrinsics.a(this.f37048a, identityResult.f37048a) && this.f37049b == identityResult.f37049b && this.f37050c == identityResult.f37050c && Intrinsics.a(this.f37051d, identityResult.f37051d) && this.f37052e == identityResult.f37052e;
        }

        public final long getChannelAssociatedDateMs() {
            return this.f37050c;
        }

        @NotNull
        public final String getContactId() {
            return this.f37048a;
        }

        @NotNull
        public final String getToken() {
            return this.f37051d;
        }

        public final long getTokenExpiryDateMs() {
            return this.f37052e;
        }

        public int hashCode() {
            int hashCode = this.f37048a.hashCode() * 31;
            boolean z10 = this.f37049b;
            if (z10) {
                z10 = true;
            }
            return ((((((hashCode + (z10 ? 1 : 0)) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f37050c)) * 31) + this.f37051d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f37052e);
        }

        public final boolean isAnonymous() {
            return this.f37049b;
        }

        @NotNull
        public String toString() {
            return "IdentityResult(contactId=" + this.f37048a + ", isAnonymous=" + this.f37049b + ", channelAssociatedDateMs=" + this.f37050c + ", token=" + this.f37051d + ", tokenExpiryDateMs=" + this.f37052e + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* JADX WARNING: Removed duplicated region for block: B:161:0x0369  */
        /* JADX WARNING: Removed duplicated region for block: B:341:0x07b4  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public IdentityResult(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r27, @org.jetbrains.annotations.NotNull com.urbanairship.util.Clock r28) {
            /*
                r26 = this;
                r0 = r27
                java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
                java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
                java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r4 = java.lang.String.class
                java.lang.String r5 = "contact"
                com.urbanairship.json.JsonValue r6 = r0.get(r5)
                java.lang.String r7 = "Missing required field: '"
                if (r6 == 0) goto L_0x08d1
                java.lang.Class<com.urbanairship.json.JsonMap> r9 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r4)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                java.lang.String r11 = "' for field '"
                java.lang.String r12 = "Invalid type '"
                r13 = 0
                java.lang.String r15 = "null cannot be cast to non-null type com.urbanairship.json.JsonMap"
                r8 = 0
                if (r10 == 0) goto L_0x003d
                java.lang.String r6 = r6.optString()
                if (r6 == 0) goto L_0x0037
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x0037:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x003d:
                java.lang.Class r10 = java.lang.Boolean.TYPE
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x0055
                boolean r6 = r6.getBoolean(r8)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x0055:
                java.lang.Class r10 = java.lang.Long.TYPE
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x006d
                long r9 = r6.getLong(r13)
                java.lang.Long r6 = java.lang.Long.valueOf(r9)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x006d:
                java.lang.Class r10 = java.lang.Double.TYPE
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x0086
                r13 = 0
                double r9 = r6.getDouble(r13)
                java.lang.Double r6 = java.lang.Double.valueOf(r9)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x0086:
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r3)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x009b
                int r6 = r6.getInt(r8)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x009b:
                java.lang.Class<com.urbanairship.json.JsonList> r10 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x00b6
                com.urbanairship.json.JsonList r6 = r6.optList()
                if (r6 == 0) goto L_0x00b0
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x00e3
            L_0x00b0:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00b6:
                java.lang.Class<com.urbanairship.json.JsonMap> r10 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x00cf
                com.urbanairship.json.JsonMap r6 = r6.optMap()
                if (r6 == 0) goto L_0x00c9
                goto L_0x00e3
            L_0x00c9:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00cf:
                java.lang.Class<com.urbanairship.json.JsonValue> r10 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r9 == 0) goto L_0x08ab
                com.urbanairship.json.JsonValue r6 = r6.toJsonValue()
                if (r6 == 0) goto L_0x08a5
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
            L_0x00e3:
                java.lang.String r9 = "contact_id"
                com.urbanairship.json.JsonValue r6 = r6.get(r9)
                if (r6 == 0) goto L_0x0889
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r4)
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r4)
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r10, r13)
                java.lang.String r14 = "null cannot be cast to non-null type kotlin.String"
                if (r13 == 0) goto L_0x010b
                java.lang.String r6 = r6.optString()
                if (r6 == 0) goto L_0x0105
            L_0x0101:
                r19 = r6
                goto L_0x01b9
            L_0x0105:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x010b:
                java.lang.Class r13 = java.lang.Boolean.TYPE
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r10, r13)
                if (r13 == 0) goto L_0x0122
                boolean r6 = r6.getBoolean(r8)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x0122:
                java.lang.Class r13 = java.lang.Long.TYPE
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r10, r13)
                if (r13 == 0) goto L_0x013b
                r8 = 0
                long r18 = r6.getLong(r8)
                java.lang.Long r6 = java.lang.Long.valueOf(r18)
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x013b:
                r16 = r9
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r10, r8)
                if (r8 == 0) goto L_0x0156
                r8 = 0
                double r16 = r6.getDouble(r8)
                java.lang.Double r6 = java.lang.Double.valueOf(r16)
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x0156:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r3)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r10, r8)
                if (r8 == 0) goto L_0x016c
                r8 = 0
                int r6 = r6.getInt(r8)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x016c:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r10, r8)
                if (r8 == 0) goto L_0x0187
                com.urbanairship.json.JsonList r6 = r6.optList()
                if (r6 == 0) goto L_0x0181
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x0181:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x0187:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r10, r8)
                if (r8 == 0) goto L_0x01a3
                com.urbanairship.json.JsonMap r6 = r6.optMap()
                if (r6 == 0) goto L_0x019d
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x019d:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x01a3:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r10, r8)
                if (r8 == 0) goto L_0x0863
                com.urbanairship.json.JsonValue r6 = r6.toJsonValue()
                if (r6 == 0) goto L_0x085d
                java.lang.String r6 = (java.lang.String) r6
                goto L_0x0101
            L_0x01b9:
                com.urbanairship.json.JsonValue r6 = r0.get(r5)
                if (r6 == 0) goto L_0x0842
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r4)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x01df
                java.lang.String r6 = r6.optString()
                if (r6 == 0) goto L_0x01d9
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x01d9:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x01df:
                java.lang.Class r9 = java.lang.Boolean.TYPE
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x01f8
                r9 = 0
                boolean r6 = r6.getBoolean(r9)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x01f8:
                java.lang.Class r9 = java.lang.Long.TYPE
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x0212
                r9 = 0
                long r20 = r6.getLong(r9)
                java.lang.Long r6 = java.lang.Long.valueOf(r20)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x0212:
                java.lang.Class r9 = java.lang.Double.TYPE
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x022b
                r9 = 0
                double r16 = r6.getDouble(r9)
                java.lang.Double r6 = java.lang.Double.valueOf(r16)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x022b:
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r3)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x0241
                r9 = 0
                int r6 = r6.getInt(r9)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x0241:
                java.lang.Class<com.urbanairship.json.JsonList> r9 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x025c
                com.urbanairship.json.JsonList r6 = r6.optList()
                if (r6 == 0) goto L_0x0256
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
                goto L_0x0289
            L_0x0256:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x025c:
                java.lang.Class<com.urbanairship.json.JsonMap> r9 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r9 == 0) goto L_0x0275
                com.urbanairship.json.JsonMap r6 = r6.optMap()
                if (r6 == 0) goto L_0x026f
                goto L_0x0289
            L_0x026f:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0275:
                java.lang.Class<com.urbanairship.json.JsonValue> r9 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
                if (r8 == 0) goto L_0x081c
                com.urbanairship.json.JsonValue r6 = r6.toJsonValue()
                if (r6 == 0) goto L_0x0816
                com.urbanairship.json.JsonMap r6 = (com.urbanairship.json.JsonMap) r6
            L_0x0289:
                java.lang.String r8 = "is_anonymous"
                com.urbanairship.json.JsonValue r6 = r6.get(r8)
                if (r6 == 0) goto L_0x07fa
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r4)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                java.lang.String r13 = "null cannot be cast to non-null type kotlin.Boolean"
                if (r10 == 0) goto L_0x02b0
                java.lang.String r2 = r6.optString()
                if (r2 == 0) goto L_0x02aa
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x02c5
            L_0x02aa:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r13)
                throw r0
            L_0x02b0:
                java.lang.Class r10 = java.lang.Boolean.TYPE
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x02c8
                r10 = 0
                boolean r2 = r6.getBoolean(r10)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            L_0x02c5:
                r10 = r7
                goto L_0x035f
            L_0x02c8:
                java.lang.Class r16 = java.lang.Long.TYPE
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r16)
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r9, r10)
                if (r10 == 0) goto L_0x02e3
                r10 = r7
                r7 = 0
                long r20 = r6.getLong(r7)
                java.lang.Long r2 = java.lang.Long.valueOf(r20)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x035f
            L_0x02e3:
                r10 = r7
                r16 = r8
                java.lang.Class r7 = java.lang.Double.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r9, r7)
                if (r7 == 0) goto L_0x02ff
                r7 = 0
                double r16 = r6.getDouble(r7)
                java.lang.Double r2 = java.lang.Double.valueOf(r16)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x035f
            L_0x02ff:
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r3)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r9, r7)
                if (r7 == 0) goto L_0x0315
                r7 = 0
                int r2 = r6.getInt(r7)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x035f
            L_0x0315:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r9, r8)
                if (r8 == 0) goto L_0x0330
                com.urbanairship.json.JsonList r2 = r6.optList()
                if (r2 == 0) goto L_0x032a
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x035f
            L_0x032a:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r13)
                throw r0
            L_0x0330:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r9, r8)
                if (r8 == 0) goto L_0x034b
                com.urbanairship.json.JsonMap r2 = r6.optMap()
                if (r2 == 0) goto L_0x0345
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                goto L_0x035f
            L_0x0345:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r13)
                throw r0
            L_0x034b:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r9, r8)
                if (r8 == 0) goto L_0x07d4
                com.urbanairship.json.JsonValue r2 = r6.toJsonValue()
                if (r2 == 0) goto L_0x07ce
                java.lang.Boolean r2 = (java.lang.Boolean) r2
            L_0x035f:
                boolean r20 = r2.booleanValue()
                com.urbanairship.json.JsonValue r2 = r0.get(r5)
                if (r2 == 0) goto L_0x07b4
                java.lang.Class<com.urbanairship.json.JsonMap> r6 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r6)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r4)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
                if (r8 == 0) goto L_0x0389
                java.lang.String r2 = r2.optString()
                if (r2 == 0) goto L_0x0383
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x0383:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0389:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
                if (r8 == 0) goto L_0x03a2
                r7 = 0
                boolean r2 = r2.getBoolean(r7)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x03a2:
                java.lang.Class r7 = java.lang.Long.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x03bc
                r7 = 0
                long r5 = r2.getLong(r7)
                java.lang.Long r2 = java.lang.Long.valueOf(r5)
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x03bc:
                java.lang.Class r7 = java.lang.Double.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x03d5
                r7 = 0
                double r5 = r2.getDouble(r7)
                java.lang.Double r2 = java.lang.Double.valueOf(r5)
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x03d5:
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r3)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x03eb
                r9 = 0
                int r2 = r2.getInt(r9)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x03eb:
                java.lang.Class<com.urbanairship.json.JsonList> r9 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x0406
                com.urbanairship.json.JsonList r2 = r2.optList()
                if (r2 == 0) goto L_0x0400
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
                goto L_0x0433
            L_0x0400:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0406:
                java.lang.Class<com.urbanairship.json.JsonMap> r9 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x041f
                com.urbanairship.json.JsonMap r2 = r2.optMap()
                if (r2 == 0) goto L_0x0419
                goto L_0x0433
            L_0x0419:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x041f:
                java.lang.Class<com.urbanairship.json.JsonValue> r9 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r6 == 0) goto L_0x078e
                com.urbanairship.json.JsonValue r2 = r2.toJsonValue()
                if (r2 == 0) goto L_0x0788
                com.urbanairship.json.JsonMap r2 = (com.urbanairship.json.JsonMap) r2
            L_0x0433:
                java.lang.String r5 = "channel_association_timestamp"
                com.urbanairship.json.JsonValue r2 = r2.get(r5)
                if (r2 == 0) goto L_0x076e
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r4)
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r4)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x0457
                java.lang.String r2 = r2.optString()
                if (r2 == 0) goto L_0x0451
                goto L_0x0503
            L_0x0451:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x0457:
                java.lang.Class r9 = java.lang.Boolean.TYPE
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x0470
                r9 = 0
                boolean r2 = r2.getBoolean(r9)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x0470:
                java.lang.Class r9 = java.lang.Long.TYPE
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r6, r9)
                if (r9 == 0) goto L_0x048a
                r7 = 0
                long r5 = r2.getLong(r7)
                java.lang.Long r2 = java.lang.Long.valueOf(r5)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x048a:
                java.lang.Class r7 = java.lang.Double.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x04a3
                r7 = 0
                double r5 = r2.getDouble(r7)
                java.lang.Double r2 = java.lang.Double.valueOf(r5)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x04a3:
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r3)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x04b9
                r7 = 0
                int r2 = r2.getInt(r7)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x04b9:
                java.lang.Class<com.urbanairship.json.JsonList> r7 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x04d4
                com.urbanairship.json.JsonList r2 = r2.optList()
                if (r2 == 0) goto L_0x04ce
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x04ce:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x04d4:
                java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x04ef
                com.urbanairship.json.JsonMap r2 = r2.optMap()
                if (r2 == 0) goto L_0x04e9
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0503
            L_0x04e9:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x04ef:
                java.lang.Class<com.urbanairship.json.JsonValue> r7 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r6 == 0) goto L_0x074a
                com.urbanairship.json.JsonValue r2 = r2.toJsonValue()
                if (r2 == 0) goto L_0x0744
                java.lang.String r2 = (java.lang.String) r2
            L_0x0503:
                long r21 = com.urbanairship.util.DateUtils.parseIso8601(r2)
                java.lang.String r2 = "token"
                com.urbanairship.json.JsonValue r5 = r0.get(r2)
                if (r5 == 0) goto L_0x072a
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r4)
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r4)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x052d
                java.lang.String r2 = r5.optString()
                if (r2 == 0) goto L_0x0527
            L_0x0523:
                r23 = r2
                goto L_0x05da
            L_0x0527:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x052d:
                java.lang.Class r7 = java.lang.Boolean.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x0545
                r7 = 0
                boolean r2 = r5.getBoolean(r7)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x0545:
                java.lang.Class r7 = java.lang.Long.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x055e
                r7 = 0
                long r5 = r5.getLong(r7)
                java.lang.Long r2 = java.lang.Long.valueOf(r5)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x055e:
                java.lang.Class r7 = java.lang.Double.TYPE
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x0577
                r7 = 0
                double r5 = r5.getDouble(r7)
                java.lang.Double r2 = java.lang.Double.valueOf(r5)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x0577:
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r3)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x058d
                r7 = 0
                int r2 = r5.getInt(r7)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x058d:
                java.lang.Class<com.urbanairship.json.JsonList> r7 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x05a8
                com.urbanairship.json.JsonList r2 = r5.optList()
                if (r2 == 0) goto L_0x05a2
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x05a2:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x05a8:
                java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r7 == 0) goto L_0x05c4
                com.urbanairship.json.JsonMap r2 = r5.optMap()
                if (r2 == 0) goto L_0x05be
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x05be:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x05c4:
                java.lang.Class<com.urbanairship.json.JsonValue> r7 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
                if (r6 == 0) goto L_0x0706
                com.urbanairship.json.JsonValue r2 = r5.toJsonValue()
                if (r2 == 0) goto L_0x0700
                java.lang.String r2 = (java.lang.String) r2
                goto L_0x0523
            L_0x05da:
                long r5 = r28.currentTimeMillis()
                java.lang.String r2 = "token_expires_in"
                com.urbanairship.json.JsonValue r0 = r0.get(r2)
                if (r0 == 0) goto L_0x06e6
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r7, r4)
                java.lang.String r8 = "null cannot be cast to non-null type kotlin.Long"
                if (r4 == 0) goto L_0x0606
                java.lang.String r0 = r0.optString()
                if (r0 == 0) goto L_0x0600
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x0600:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r8)
                throw r0
            L_0x0606:
                java.lang.Class r4 = java.lang.Boolean.TYPE
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r7, r4)
                if (r4 == 0) goto L_0x061f
                r4 = 0
                boolean r0 = r0.getBoolean(r4)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x061f:
                java.lang.Class r4 = java.lang.Long.TYPE
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r7, r4)
                if (r4 == 0) goto L_0x0637
                r9 = 0
                long r0 = r0.getLong(r9)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                goto L_0x06b0
            L_0x0637:
                java.lang.Class r4 = java.lang.Double.TYPE
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r7, r4)
                if (r4 == 0) goto L_0x0650
                r9 = 0
                double r0 = r0.getDouble(r9)
                java.lang.Double r0 = java.lang.Double.valueOf(r0)
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x0650:
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)
                if (r3 == 0) goto L_0x0666
                r3 = 0
                int r0 = r0.getInt(r3)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x0666:
                java.lang.Class<com.urbanairship.json.JsonList> r3 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)
                if (r3 == 0) goto L_0x0681
                com.urbanairship.json.JsonList r0 = r0.optList()
                if (r0 == 0) goto L_0x067b
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x067b:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r8)
                throw r0
            L_0x0681:
                java.lang.Class<com.urbanairship.json.JsonMap> r3 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)
                if (r3 == 0) goto L_0x069c
                com.urbanairship.json.JsonMap r0 = r0.optMap()
                if (r0 == 0) goto L_0x0696
                java.lang.Long r0 = (java.lang.Long) r0
                goto L_0x06b0
            L_0x0696:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r8)
                throw r0
            L_0x069c:
                java.lang.Class<com.urbanairship.json.JsonValue> r3 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)
                if (r3 == 0) goto L_0x06c2
                com.urbanairship.json.JsonValue r0 = r0.toJsonValue()
                if (r0 == 0) goto L_0x06bc
                java.lang.Long r0 = (java.lang.Long) r0
            L_0x06b0:
                long r0 = r0.longValue()
                long r24 = r5 + r0
                r18 = r26
                r18.<init>(r19, r20, r21, r23, r24)
                return
            L_0x06bc:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r8)
                throw r0
            L_0x06c2:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r12)
                java.lang.String r1 = r1.getSimpleName()
                r3.append(r1)
                r3.append(r11)
                r3.append(r2)
                r1 = 39
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                r0.<init>(r1)
                throw r0
            L_0x06e6:
                r1 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r10)
                r3.append(r2)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                r0.<init>(r1)
                throw r0
            L_0x0700:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x0706:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.String r3 = r4.getSimpleName()
                r1.append(r3)
                r1.append(r11)
                r1.append(r2)
                r3 = 39
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x072a:
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0744:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x074a:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.String r2 = r4.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r1.append(r5)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x076e:
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r5)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0788:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x078e:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.Class<com.urbanairship.json.JsonMap> r2 = com.urbanairship.json.JsonMap.class
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r1.append(r5)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x07b4:
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r5)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x07ce:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r13)
                throw r0
            L_0x07d4:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r2 = r16
                r1.append(r2)
                r3 = 39
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x07fa:
                r10 = r7
                r2 = r8
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0816:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x081c:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.Class<com.urbanairship.json.JsonMap> r2 = com.urbanairship.json.JsonMap.class
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r1.append(r5)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0842:
                r10 = r7
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r5)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x085d:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r14)
                throw r0
            L_0x0863:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.String r2 = r4.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r2 = r16
                r1.append(r2)
                r3 = 39
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0889:
                r10 = r7
                r2 = r9
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x08a5:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x08ab:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r12)
                java.lang.Class<com.urbanairship.json.JsonMap> r2 = com.urbanairship.json.JsonMap.class
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r11)
                r1.append(r5)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x08d1:
                r10 = r7
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                r1.append(r5)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactApiClient.IdentityResult.<init>(com.urbanairship.json.JsonMap, com.urbanairship.util.Clock):void");
        }
    }
}
