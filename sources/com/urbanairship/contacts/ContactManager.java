package com.urbanairship.contacts;

import com.urbanairship.PreferenceDataStore;
import com.urbanairship.UALog;
import com.urbanairship.audience.AudienceOverrides;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.contacts.ContactApiClient;
import com.urbanairship.contacts.ContactOperation;
import com.urbanairship.http.AuthToken;
import com.urbanairship.http.AuthTokenProvider;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.util.CachedValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.SerialQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.j0;
import ln.m0;
import on.l0;
import on.n0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u0000 ²\u00012\u00020\u0001:\u0004²\u0001P\u0006BM\u0012\u0006\u0010K\u001a\u00020I\u0012\u0006\u0010N\u001a\u00020L\u0012\u0006\u0010R\u001a\u00020O\u0012\u0006\u0010U\u001a\u00020S\u0012\u0006\u0010Y\u001a\u00020V\u0012\u0006\u0010\\\u001a\u00020Z\u0012\b\b\u0002\u0010`\u001a\u00020]\u0012\b\b\u0002\u0010d\u001a\u00020a¢\u0006\u0006\b°\u0001\u0010±\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001b\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0018H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0017J\u001b\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001cH@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\"\u001a\u00020\u00112\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110 \u0012\u0006\u0012\u0004\u0018\u00010!0\u001fH@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020$H@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020'H@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020*H@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001b\u0010.\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020-H@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\"\u00104\u001a\u00020\u00022\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u00072\u0006\u00103\u001a\u00020\u0011H\u0002J(\u00108\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002J\u0013\u0010;\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b<\u0010=J*\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070@2\u0006\u0010?\u001a\u00020\u0007H@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\bA\u0010\u0017J\u000f\u0010E\u001a\u00020\u0002H\u0000¢\u0006\u0004\bC\u0010DJ\u001b\u0010G\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\bG\u0010\u0017J\u0013\u0010H\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\bH\u0010:R\u0014\u0010K\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8\u0002X\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020i8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010kR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010tR\u001f\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0v8\u0006¢\u0006\f\n\u0004\b%\u0010w\u001a\u0004\bx\u0010yR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010tR \u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070|8\u0006¢\u0006\f\n\u0004\b\u0013\u0010}\u001a\u0004\b~\u0010R#\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00018\u0006¢\u0006\u000f\n\u0005\b+\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0001R1\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u00118\u0000@@X\u000e¢\u0006\u0017\n\u0005\b(\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\"\u0010\u0001\u001a\f\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010\u0001R9\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00012\u000f\u0010\u0001\u001a\n\u0012\u0005\u0012\u00030\u00010\u00018B@BX\u000e¢\u0006\u000f\u001a\u0005\bj\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0016\u0010\u0001\u001a\u00020\u00118BX\u0004¢\u0006\u0007\u001a\u0005\bb\u0010\u0001R/\u0010£\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00018B@BX\u000e¢\u0006\u000f\u001a\u0005\b^\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R/\u0010§\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00018B@BX\u000e¢\u0006\u000f\u001a\u0005\bf\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010©\u0001\u001a\u0004\u0018\u00010\u00078BX\u0004¢\u0006\u0007\u001a\u0005\bo\u0010¨\u0001R\u0019\u0010¬\u0001\u001a\u0004\u0018\u00010s8@X\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u0018\u00102\u001a\u0004\u0018\u00010\u00078@X\u0004¢\u0006\b\u001a\u0006\b­\u0001\u0010¨\u0001R\u0016\u0010¯\u0001\u001a\u0004\u0018\u00010\u00078F¢\u0006\b\u001a\u0006\b®\u0001\u0010¨\u0001\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006³\u0001"}, d2 = {"Lcom/urbanairship/contacts/ContactManager;", "Lcom/urbanairship/http/AuthTokenProvider;", "", "C", "", "conflictStrategy", "d", "", "contactId", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "k", "Lcom/urbanairship/contacts/ContactManager$d;", "w", "A", "a", "Lcom/urbanairship/contacts/ContactOperation;", "operation", "", "m", "p", "(Lcom/urbanairship/contacts/ContactOperation;Lkotlin/coroutines/d;)Ljava/lang/Object;", "channelId", "t", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactOperation$Identify;", "o", "(Ljava/lang/String;Lcom/urbanairship/contacts/ContactOperation$Identify;Lkotlin/coroutines/d;)Ljava/lang/Object;", "u", "Lcom/urbanairship/contacts/ContactOperation$Update;", "v", "(Lcom/urbanairship/contacts/ContactOperation$Update;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "f", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactOperation$AssociateChannel;", "n", "(Lcom/urbanairship/contacts/ContactOperation$AssociateChannel;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactOperation$RegisterSms;", "s", "(Lcom/urbanairship/contacts/ContactOperation$RegisterSms;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactOperation$RegisterEmail;", "q", "(Lcom/urbanairship/contacts/ContactOperation$RegisterEmail;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactOperation$RegisterOpen;", "r", "(Lcom/urbanairship/contacts/ContactOperation$RegisterOpen;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/contacts/ContactApiClient$IdentityResult;", "result", "namedUserId", "isResolve", "B", "updateOperation", "Lcom/urbanairship/contacts/AssociatedChannel;", "associatedChannel", "b", "stableContactId$urbanairship_core_release", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "stableContactId", "addOperation$urbanairship_core_release", "(Lcom/urbanairship/contacts/ContactOperation;)V", "addOperation", "identifier", "Lsk/t;", "fetchToken-gIAlu-s", "fetchToken", "generateDefaultContactIdIfNotSet$urbanairship_core_release", "()V", "generateDefaultContactIdIfNotSet", "token", "expireToken", "performNextOperation", "Lcom/urbanairship/PreferenceDataStore;", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/channel/AirshipChannel;", "Lcom/urbanairship/channel/AirshipChannel;", "channel", "Lcom/urbanairship/job/JobDispatcher;", "c", "Lcom/urbanairship/job/JobDispatcher;", "jobDispatcher", "Lcom/urbanairship/contacts/ContactApiClient;", "Lcom/urbanairship/contacts/ContactApiClient;", "contactApiClient", "Lcom/urbanairship/locale/LocaleManager;", "e", "Lcom/urbanairship/locale/LocaleManager;", "localeManager", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "audienceOverridesProvider", "Lcom/urbanairship/util/Clock;", "g", "Lcom/urbanairship/util/Clock;", "clock", "Lln/j0;", "h", "Lln/j0;", "dispatcher", "Lcom/urbanairship/util/SerialQueue;", "i", "Lcom/urbanairship/util/SerialQueue;", "identifyOperationQueue", "Ljava/util/concurrent/locks/ReentrantLock;", "j", "Ljava/util/concurrent/locks/ReentrantLock;", "operationLock", "identityLock", "", "l", "J", "lastIdentifyTimeMs", "Lon/x;", "Lcom/urbanairship/contacts/ContactIdUpdate;", "Lon/x;", "_contactIdUpdates", "Lon/f;", "Lon/f;", "getContactIdUpdates", "()Lon/f;", "contactIdUpdates", "_currentNamedUserIdUpdates", "Lon/l0;", "Lon/l0;", "getCurrentNamedUserIdUpdates", "()Lon/l0;", "currentNamedUserIdUpdates", "Lnn/d;", "Lcom/urbanairship/contacts/ConflictEvent;", "Lnn/d;", "getConflictEvents", "()Lnn/d;", "conflictEvents", "Lcom/urbanairship/util/CachedValue;", "Lcom/urbanairship/http/AuthToken;", "Lcom/urbanairship/util/CachedValue;", "cachedAuthToken", "value", "Z", "isEnabled$urbanairship_core_release", "()Z", "setEnabled$urbanairship_core_release", "(Z)V", "isEnabled", "", "Lcom/urbanairship/contacts/ContactManager$c;", "Ljava/util/List;", "_operations", "Lcom/urbanairship/contacts/ContactIdentity;", "Lcom/urbanairship/contacts/ContactIdentity;", "_identity", "newValue", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "operations", "hasAnonDate", "Lcom/urbanairship/contacts/ContactData;", "()Lcom/urbanairship/contacts/ContactData;", "x", "(Lcom/urbanairship/contacts/ContactData;)V", "anonData", "()Lcom/urbanairship/contacts/ContactIdentity;", "y", "(Lcom/urbanairship/contacts/ContactIdentity;)V", "lastContactIdentity", "()Ljava/lang/String;", "possiblyOrphanedContactId", "getCurrentContactIdUpdate$urbanairship_core_release", "()Lcom/urbanairship/contacts/ContactIdUpdate;", "currentContactIdUpdate", "getNamedUserId$urbanairship_core_release", "getLastContactId", "lastContactId", "<init>", "(Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/channel/AirshipChannel;Lcom/urbanairship/job/JobDispatcher;Lcom/urbanairship/contacts/ContactApiClient;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/audience/AudienceOverridesProvider;Lcom/urbanairship/util/Clock;Lln/j0;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ContactManager implements AuthTokenProvider {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String IDENTITY_RATE_LIMIT = "Contact.identify";
    @NotNull
    public static final String UPDATE_RATE_LIMIT = "Contact.update";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f37100a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AirshipChannel f37101b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final JobDispatcher f37102c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final ContactApiClient f37103d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LocaleManager f37104e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final AudienceOverridesProvider f37105f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Clock f37106g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final j0 f37107h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final SerialQueue f37108i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final ReentrantLock f37109j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final ReentrantLock f37110k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f37111l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final x<ContactIdUpdate> f37112m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final on.f<ContactIdUpdate> f37113n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final x<String> f37114o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final l0<String> f37115p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final nn.d<ConflictEvent> f37116q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final CachedValue<AuthToken> f37117r;

    /* renamed from: s  reason: collision with root package name */
    private volatile boolean f37118s;

    /* renamed from: t  reason: collision with root package name */
    private List<c> f37119t;

    /* renamed from: u  reason: collision with root package name */
    private ContactIdentity f37120u;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/urbanairship/contacts/ContactManager$Companion;", "", "()V", "ANON_CONTACT_DATA_KEY", "", "IDENTITY_RATE_LIMIT", "LAST_CONTACT_IDENTITY_KEY", "OPERATIONS_KEY", "OPERATION_ENTRIES_KEY", "UPDATE_RATE_LIMIT", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "b", "(Ljava/lang/String;)Lcom/urbanairship/audience/AudienceOverrides$Contact;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<String, AudienceOverrides.Contact> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ContactManager f37126l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ContactManager contactManager) {
            super(1);
            this.f37126l = contactManager;
        }

        @NotNull
        /* renamed from: b */
        public final AudienceOverrides.Contact invoke(@NotNull String str) {
            return this.f37126l.k(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$3", f = "ContactManager.kt", l = {193}, m = "invokeSuspend")
    static final class b extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super String>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37127q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37128r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ContactManager contactManager, kotlin.coroutines.d<? super b> dVar) {
            super(1, dVar);
            this.f37128r = contactManager;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f37128r, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37127q;
            if (i10 == 0) {
                u.b(obj);
                ContactManager contactManager = this.f37128r;
                this.f37127q = 1;
                obj = contactManager.stableContactId$urbanairship_core_release(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super String> dVar) {
            return ((b) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/contacts/ContactManager$d;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "Lcom/urbanairship/contacts/ContactManager$c;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "operations", "Lcom/urbanairship/contacts/ContactOperation;", "Lcom/urbanairship/contacts/ContactOperation;", "()Lcom/urbanairship/contacts/ContactOperation;", "merged", "<init>", "(Ljava/util/List;Lcom/urbanairship/contacts/ContactOperation;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f37132a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ContactOperation f37133b;

        public d(@NotNull List<c> list, @NotNull ContactOperation contactOperation) {
            this.f37132a = list;
            this.f37133b = contactOperation;
        }

        @NotNull
        public final ContactOperation a() {
            return this.f37133b;
        }

        @NotNull
        public final List<c> b() {
            return this.f37132a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f37132a, dVar.f37132a) && Intrinsics.a(this.f37133b, dVar.f37133b);
        }

        public int hashCode() {
            return (this.f37132a.hashCode() * 31) + this.f37133b.hashCode();
        }

        @NotNull
        public String toString() {
            return "OperationGroup(operations=" + this.f37132a + ", merged=" + this.f37133b + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000b\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$doIdentify$2", f = "ContactManager.kt", l = {562, 565, 567}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37134q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37135r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function1<kotlin.coroutines.d<? super Boolean>, Object> f37136s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(ContactManager contactManager, Function1<? super kotlin.coroutines.d<? super Boolean>, ? extends Object> function1, kotlin.coroutines.d<? super e> dVar) {
            super(1, dVar);
            this.f37135r = contactManager;
            this.f37136s = function1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f37135r, this.f37136s, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0062 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.f37134q
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0025
                if (r1 == r4) goto L_0x0021
                if (r1 == r3) goto L_0x001d
                if (r1 != r2) goto L_0x0015
                sk.u.b(r10)
                goto L_0x0063
            L_0x0015:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x001d:
                sk.u.b(r10)
                goto L_0x0058
            L_0x0021:
                sk.u.b(r10)
                goto L_0x004d
            L_0x0025:
                sk.u.b(r10)
                com.urbanairship.contacts.ContactManager r10 = r9.f37135r
                long r5 = r10.f37111l
                java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
                r7 = 5
                long r7 = r10.toMillis(r7)
                long r5 = r5 + r7
                com.urbanairship.util.Clock r10 = com.urbanairship.util.Clock.DEFAULT_CLOCK
                long r7 = r10.currentTimeMillis()
                long r5 = r5 - r7
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L_0x004d
                r9.f37134q = r4
                java.lang.Object r10 = ln.w0.a(r5, r9)
                if (r10 != r0) goto L_0x004d
                return r0
            L_0x004d:
                r4 = 200(0xc8, double:9.9E-322)
                r9.f37134q = r3
                java.lang.Object r10 = ln.w0.a(r4, r9)
                if (r10 != r0) goto L_0x0058
                return r0
            L_0x0058:
                kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super java.lang.Boolean>, java.lang.Object> r10 = r9.f37136s
                r9.f37134q = r2
                java.lang.Object r10 = r10.invoke(r9)
                if (r10 != r0) goto L_0x0063
                return r0
            L_0x0063:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                com.urbanairship.contacts.ContactManager r0 = r9.f37135r
                com.urbanairship.util.Clock r1 = com.urbanairship.util.Clock.DEFAULT_CLOCK
                long r1 = r1.currentTimeMillis()
                r0.f37111l = r1
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r10)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super Boolean> dVar) {
            return ((e) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$expireToken$2", f = "ContactManager.kt", l = {}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37137q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37138r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37139s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(ContactManager contactManager, String str, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f37138r = contactManager;
            this.f37139s = str;
        }

        /* access modifiers changed from: private */
        public static final boolean n(String str, AuthToken authToken) {
            return Intrinsics.a(authToken.getToken(), str);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f37138r, this.f37139s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37137q == 0) {
                u.b(obj);
                this.f37138r.f37117r.expireIf(new a(this.f37139s));
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {218}, m = "fetchToken-gIAlu-s")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f37140q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37141r;

        /* renamed from: s  reason: collision with root package name */
        int f37142s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(ContactManager contactManager, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f37141r = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37140q = obj;
            this.f37142s |= Integer.MIN_VALUE;
            Object r22 = this.f37141r.m79fetchTokengIAlus((String) null, this);
            return r22 == d.f() ? r22 : sk.t.a(r22);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lsk/t;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$fetchToken$2", f = "ContactManager.kt", l = {224}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super sk.t<? extends String>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37143q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37144r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37145s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(ContactManager contactManager, String str, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f37144r = contactManager;
            this.f37145s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f37144r, this.f37145s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super sk.t<String>> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object f10 = d.f();
            int i10 = this.f37143q;
            String str2 = null;
            if (i10 == 0) {
                u.b(obj);
                String access$tokenIfValid = this.f37144r.A();
                String str3 = this.f37145s;
                ContactIdentity access$getLastContactIdentity = this.f37144r.i();
                if (access$getLastContactIdentity != null) {
                    str = access$getLastContactIdentity.getContactId();
                } else {
                    str = null;
                }
                if (Intrinsics.a(str3, str) && access$tokenIfValid != null) {
                    return sk.t.a(sk.t.b(access$tokenIfValid));
                }
                ContactManager contactManager = this.f37144r;
                ContactOperation.Resolve resolve = ContactOperation.Resolve.INSTANCE;
                this.f37143q = 1;
                if (contactManager.p(resolve, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f37144r.C();
            String str4 = this.f37145s;
            ContactIdentity access$getLastContactIdentity2 = this.f37144r.i();
            if (access$getLastContactIdentity2 != null) {
                str2 = access$getLastContactIdentity2.getContactId();
            }
            if (!Intrinsics.a(str4, str2)) {
                t.a aVar = sk.t.f39789b;
                return sk.t.a(sk.t.b(u.a(new RequestException("Stale contact Id"))));
            }
            String access$tokenIfValid2 = this.f37144r.A();
            if (access$tokenIfValid2 != null) {
                return sk.t.a(sk.t.b(access$tokenIfValid2));
            }
            t.a aVar2 = sk.t.f39789b;
            return sk.t.a(sk.t.b(u.a(new RequestException("Failed to refresh token"))));
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {576}, m = "performAssociateChannel")
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37146q;

        /* renamed from: r  reason: collision with root package name */
        Object f37147r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37148s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactManager f37149t;

        /* renamed from: u  reason: collision with root package name */
        int f37150u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(ContactManager contactManager, kotlin.coroutines.d<? super i> dVar) {
            super(dVar);
            this.f37149t = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37148s = obj;
            this.f37150u |= Integer.MIN_VALUE;
            return this.f37149t.n((ContactOperation.AssociateChannel) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000b\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$performIdentify$2", f = "ContactManager.kt", l = {507}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37151q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37152r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37153s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactOperation.Identify f37154t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(ContactManager contactManager, String str, ContactOperation.Identify identify, kotlin.coroutines.d<? super j> dVar) {
            super(1, dVar);
            this.f37152r = contactManager;
            this.f37153s = str;
            this.f37154t = identify;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new j(this.f37152r, this.f37153s, this.f37154t, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object f10 = d.f();
            int i10 = this.f37151q;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                ContactApiClient access$getContactApiClient$p = this.f37152r.f37103d;
                String str2 = this.f37153s;
                ContactIdentity access$getLastContactIdentity = this.f37152r.i();
                if (access$getLastContactIdentity != null) {
                    str = access$getLastContactIdentity.getContactId();
                } else {
                    str = null;
                }
                String identifier = this.f37154t.getIdentifier();
                String access$getPossiblyOrphanedContactId = this.f37152r.l();
                this.f37151q = 1;
                obj = access$getContactApiClient$p.identify(str2, str, identifier, access$getPossiblyOrphanedContactId, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (requestResult.getValue() != null && requestResult.isSuccessful()) {
                this.f37152r.B((ContactApiClient.IdentityResult) requestResult.getValue(), this.f37154t.getIdentifier(), false);
            }
            if (!requestResult.isSuccessful() && !requestResult.isClientError()) {
                z10 = false;
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super Boolean> dVar) {
            return ((j) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$performNextOperation$2", f = "ContactManager.kt", l = {276, 287}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37155q;

        /* renamed from: r  reason: collision with root package name */
        int f37156r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ ContactManager f37157s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(ContactManager contactManager, kotlin.coroutines.d<? super k> dVar) {
            super(2, dVar);
            this.f37157s = contactManager;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new k(this.f37157s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Boolean> dVar) {
            return ((k) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0083  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x009e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f37156r
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x0024
                if (r1 == r4) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r8.f37155q
                com.urbanairship.contacts.ContactManager$d r0 = (com.urbanairship.contacts.ContactManager.d) r0
                sk.u.b(r9)
                goto L_0x0096
            L_0x0018:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0020:
                sk.u.b(r9)
                goto L_0x005a
            L_0x0024:
                sk.u.b(r9)
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                boolean r9 = r9.isEnabled$urbanairship_core_release()
                if (r9 != 0) goto L_0x0034
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
                return r9
            L_0x0034:
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                java.util.List r9 = r9.j()
                boolean r9 = r9.isEmpty()
                if (r9 == 0) goto L_0x0045
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
                return r9
            L_0x0045:
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                java.lang.String r9 = r9.A()
                if (r9 != 0) goto L_0x006c
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                com.urbanairship.contacts.ContactOperation$Resolve r1 = com.urbanairship.contacts.ContactOperation.Resolve.INSTANCE
                r8.f37156r = r4
                java.lang.Object r9 = r9.p(r1, r8)
                if (r9 != r0) goto L_0x005a
                return r0
            L_0x005a:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                com.urbanairship.contacts.ContactManager r1 = r8.f37157s
                r1.C()
                if (r9 != 0) goto L_0x006c
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r3)
                return r9
            L_0x006c:
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                r9.a()
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                r9.C()
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                com.urbanairship.contacts.ContactManager$d r9 = r9.w()
                if (r9 != 0) goto L_0x0083
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
                return r9
            L_0x0083:
                com.urbanairship.contacts.ContactManager r1 = r8.f37157s
                com.urbanairship.contacts.ContactOperation r5 = r9.a()
                r8.f37155q = r9
                r8.f37156r = r2
                java.lang.Object r1 = r1.p(r5, r8)
                if (r1 != r0) goto L_0x0094
                return r0
            L_0x0094:
                r0 = r9
                r9 = r1
            L_0x0096:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L_0x0116
                com.urbanairship.contacts.ContactManager r9 = r8.f37157s
                java.util.concurrent.locks.ReentrantLock r9 = r9.f37109j
                com.urbanairship.contacts.ContactManager r1 = r8.f37157s
                r9.lock()
                java.util.List r0 = r0.b()     // Catch:{ all -> 0x0111 }
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0111 }
                r5 = 10
                int r5 = kotlin.collections.s.u(r0, r5)     // Catch:{ all -> 0x0111 }
                r2.<init>(r5)     // Catch:{ all -> 0x0111 }
                java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0111 }
            L_0x00bc:
                boolean r5 = r0.hasNext()     // Catch:{ all -> 0x0111 }
                if (r5 == 0) goto L_0x00d0
                java.lang.Object r5 = r0.next()     // Catch:{ all -> 0x0111 }
                com.urbanairship.contacts.ContactManager$c r5 = (com.urbanairship.contacts.ContactManager.c) r5     // Catch:{ all -> 0x0111 }
                java.lang.String r5 = r5.b()     // Catch:{ all -> 0x0111 }
                r2.add(r5)     // Catch:{ all -> 0x0111 }
                goto L_0x00bc
            L_0x00d0:
                java.util.List r0 = r1.j()     // Catch:{ all -> 0x0111 }
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x0111 }
                r5.<init>()     // Catch:{ all -> 0x0111 }
                java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0111 }
            L_0x00dd:
                boolean r6 = r0.hasNext()     // Catch:{ all -> 0x0111 }
                if (r6 == 0) goto L_0x00f9
                java.lang.Object r6 = r0.next()     // Catch:{ all -> 0x0111 }
                r7 = r6
                com.urbanairship.contacts.ContactManager$c r7 = (com.urbanairship.contacts.ContactManager.c) r7     // Catch:{ all -> 0x0111 }
                java.lang.String r7 = r7.b()     // Catch:{ all -> 0x0111 }
                boolean r7 = r2.contains(r7)     // Catch:{ all -> 0x0111 }
                r7 = r7 ^ r4
                if (r7 == 0) goto L_0x00dd
                r5.add(r6)     // Catch:{ all -> 0x0111 }
                goto L_0x00dd
            L_0x00f9:
                r1.z(r5)     // Catch:{ all -> 0x0111 }
                java.util.List r0 = r1.j()     // Catch:{ all -> 0x0111 }
                boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0111 }
                r0 = r0 ^ r4
                if (r0 == 0) goto L_0x010a
                r1.d(r3)     // Catch:{ all -> 0x0111 }
            L_0x010a:
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0111 }
                r9.unlock()
                r3 = 1
                goto L_0x0116
            L_0x0111:
                r0 = move-exception
                r9.unlock()
                throw r0
            L_0x0116:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r3)
                com.urbanairship.contacts.ContactManager r0 = r8.f37157s
                r9.booleanValue()
                r0.C()
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {607}, m = "performRegisterEmail")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37158q;

        /* renamed from: r  reason: collision with root package name */
        Object f37159r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37160s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactManager f37161t;

        /* renamed from: u  reason: collision with root package name */
        int f37162u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(ContactManager contactManager, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f37161t = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37160s = obj;
            this.f37162u |= Integer.MIN_VALUE;
            return this.f37161t.q((ContactOperation.RegisterEmail) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {624}, m = "performRegisterOpen")
    static final class m extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37163q;

        /* renamed from: r  reason: collision with root package name */
        Object f37164r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37165s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactManager f37166t;

        /* renamed from: u  reason: collision with root package name */
        int f37167u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(ContactManager contactManager, kotlin.coroutines.d<? super m> dVar) {
            super(dVar);
            this.f37166t = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37165s = obj;
            this.f37167u |= Integer.MIN_VALUE;
            return this.f37166t.r((ContactOperation.RegisterOpen) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {590}, m = "performRegisterSms")
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37168q;

        /* renamed from: r  reason: collision with root package name */
        Object f37169r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37170s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ContactManager f37171t;

        /* renamed from: u  reason: collision with root package name */
        int f37172u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(ContactManager contactManager, kotlin.coroutines.d<? super n> dVar) {
            super(dVar);
            this.f37171t = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37170s = obj;
            this.f37172u |= Integer.MIN_VALUE;
            return this.f37171t.s((ContactOperation.RegisterSms) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000b\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$performReset$2", f = "ContactManager.kt", l = {497}, m = "invokeSuspend")
    static final class o extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37173q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37174r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37175s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(ContactManager contactManager, String str, kotlin.coroutines.d<? super o> dVar) {
            super(1, dVar);
            this.f37174r = contactManager;
            this.f37175s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new o(this.f37174r, this.f37175s, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37173q;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                ContactApiClient access$getContactApiClient$p = this.f37174r.f37103d;
                String str = this.f37175s;
                String access$getPossiblyOrphanedContactId = this.f37174r.l();
                this.f37173q = 1;
                obj = access$getContactApiClient$p.reset(str, access$getPossiblyOrphanedContactId, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (requestResult.getValue() != null && requestResult.isSuccessful()) {
                this.f37174r.B((ContactApiClient.IdentityResult) requestResult.getValue(), (String) null, false);
            }
            if (!requestResult.isSuccessful() && !requestResult.isClientError()) {
                z10 = false;
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super Boolean> dVar) {
            return ((o) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000b\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$performResolve$2", f = "ContactManager.kt", l = {522}, m = "invokeSuspend")
    static final class p extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37176q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37177r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37178s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(ContactManager contactManager, String str, kotlin.coroutines.d<? super p> dVar) {
            super(1, dVar);
            this.f37177r = contactManager;
            this.f37178s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new p(this.f37177r, this.f37178s, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object f10 = d.f();
            int i10 = this.f37176q;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                ContactApiClient access$getContactApiClient$p = this.f37177r.f37103d;
                String str2 = this.f37178s;
                ContactIdentity access$getLastContactIdentity = this.f37177r.i();
                if (access$getLastContactIdentity != null) {
                    str = access$getLastContactIdentity.getContactId();
                } else {
                    str = null;
                }
                String access$getPossiblyOrphanedContactId = this.f37177r.l();
                this.f37176q = 1;
                obj = access$getContactApiClient$p.resolve(str2, str, access$getPossiblyOrphanedContactId, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (requestResult.getValue() != null && requestResult.isSuccessful()) {
                this.f37177r.B((ContactApiClient.IdentityResult) requestResult.getValue(), (String) null, true);
            }
            if (!requestResult.isSuccessful() && !requestResult.isClientError()) {
                z10 = false;
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super Boolean> dVar) {
            return ((p) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {538}, m = "performUpdate")
    static final class q extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37179q;

        /* renamed from: r  reason: collision with root package name */
        Object f37180r;

        /* renamed from: s  reason: collision with root package name */
        Object f37181s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f37182t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ ContactManager f37183u;

        /* renamed from: v  reason: collision with root package name */
        int f37184v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(ContactManager contactManager, kotlin.coroutines.d<? super q> dVar) {
            super(dVar);
            this.f37183u = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37182t = obj;
            this.f37184v |= Integer.MIN_VALUE;
            return this.f37183u.v((ContactOperation.Update) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager", f = "ContactManager.kt", l = {203}, m = "stableContactId$urbanairship_core_release")
    static final class r extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f37185q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ContactManager f37186r;

        /* renamed from: s  reason: collision with root package name */
        int f37187s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(ContactManager contactManager, kotlin.coroutines.d<? super r> dVar) {
            super(dVar);
            this.f37186r = contactManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37185q = obj;
            this.f37187s |= Integer.MIN_VALUE;
            return this.f37186r.stableContactId$urbanairship_core_release(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/urbanairship/contacts/ContactIdUpdate;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.ContactManager$stableContactId$3", f = "ContactManager.kt", l = {}, m = "invokeSuspend")
    static final class s extends kotlin.coroutines.jvm.internal.l implements Function2<ContactIdUpdate, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37188q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37189r;

        s(kotlin.coroutines.d<? super s> dVar) {
            super(2, dVar);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            s sVar = new s(dVar);
            sVar.f37189r = obj;
            return sVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37188q == 0) {
                u.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(((ContactIdUpdate) this.f37189r).isStable());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull ContactIdUpdate contactIdUpdate, kotlin.coroutines.d<? super Boolean> dVar) {
            return ((s) create(contactIdUpdate, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public ContactManager(@NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipChannel airshipChannel, @NotNull JobDispatcher jobDispatcher, @NotNull ContactApiClient contactApiClient, @NotNull LocaleManager localeManager, @NotNull AudienceOverridesProvider audienceOverridesProvider, @NotNull Clock clock, @NotNull j0 j0Var) {
        ArrayList<ContactOperation> arrayList;
        this.f37100a = preferenceDataStore;
        this.f37101b = airshipChannel;
        this.f37102c = jobDispatcher;
        this.f37103d = contactApiClient;
        this.f37104e = localeManager;
        this.f37105f = audienceOverridesProvider;
        this.f37106g = clock;
        this.f37107h = j0Var;
        this.f37108i = new SerialQueue();
        this.f37109j = new ReentrantLock();
        this.f37110k = new ReentrantLock();
        x<ContactIdUpdate> a10 = n0.a(null);
        this.f37112m = a10;
        this.f37113n = on.h.b(a10);
        x<String> a11 = n0.a(null);
        this.f37114o = a11;
        this.f37115p = on.h.b(a11);
        this.f37116q = nn.g.b(Integer.MAX_VALUE, (nn.a) null, (Function1) null, 6, (Object) null);
        this.f37117r = new CachedValue<>();
        JsonValue optJsonValue = preferenceDataStore.optJsonValue("com.urbanairship.contacts.OPERATIONS");
        if (optJsonValue != null) {
            if (!preferenceDataStore.isSet("com.urbanairship.contacts.OPERATION_ENTRIES")) {
                JsonList<JsonValue> optList = optJsonValue.optList();
                try {
                    arrayList = new ArrayList<>(s.u(optList, 10));
                    for (JsonValue fromJson : optList) {
                        arrayList.add(ContactOperation.Companion.fromJson(fromJson));
                    }
                } catch (JsonException e10) {
                    UALog.e("Failed to parse json", e10);
                    arrayList = null;
                }
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
                    for (ContactOperation cVar : arrayList) {
                        arrayList2.add(new c(this.f37106g.currentTimeMillis(), cVar, (String) null, 4, (DefaultConstructorMarker) null));
                    }
                    z(arrayList2);
                }
            }
            this.f37100a.remove("com.urbanairship.contacts.OPERATIONS");
        }
        this.f37105f.setPendingContactOverridesDelegate(new a(this));
        this.f37105f.setStableContactIdDelegate(new b(this, (kotlin.coroutines.d<? super b>) null));
        this.f37102c.setRateLimit(IDENTITY_RATE_LIMIT, 1, 5, TimeUnit.SECONDS);
        this.f37102c.setRateLimit(UPDATE_RATE_LIMIT, 1, 500, TimeUnit.MILLISECONDS);
        C();
    }

    /* access modifiers changed from: private */
    public final String A() {
        AuthToken authToken = this.f37117r.get();
        if (authToken == null || !Intrinsics.a(authToken.getIdentifier(), getLastContactId()) || this.f37106g.currentTimeMillis() > authToken.getExpirationDateMillis() - ((long) 30000)) {
            return null;
        }
        return authToken.getToken();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0109, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x010d, code lost:
        throw r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(com.urbanairship.contacts.ContactApiClient.IdentityResult r12, java.lang.String r13, boolean r14) {
        /*
            r11 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r11.f37110k
            r0.lock()
            com.urbanairship.http.AuthToken r1 = new com.urbanairship.http.AuthToken     // Catch:{ all -> 0x0117 }
            java.lang.String r2 = r12.getContactId()     // Catch:{ all -> 0x0117 }
            java.lang.String r3 = r12.getToken()     // Catch:{ all -> 0x0117 }
            long r4 = r12.getTokenExpiryDateMs()     // Catch:{ all -> 0x0117 }
            r1.<init>(r2, r3, r4)     // Catch:{ all -> 0x0117 }
            com.urbanairship.util.CachedValue<com.urbanairship.http.AuthToken> r2 = r11.f37117r     // Catch:{ all -> 0x0117 }
            long r3 = r12.getTokenExpiryDateMs()     // Catch:{ all -> 0x0117 }
            r2.set(r1, r3)     // Catch:{ all -> 0x0117 }
            java.lang.String r1 = r12.getContactId()     // Catch:{ all -> 0x0117 }
            com.urbanairship.contacts.ContactIdentity r2 = r11.i()     // Catch:{ all -> 0x0117 }
            r3 = 0
            if (r2 == 0) goto L_0x002f
            java.lang.String r2 = r2.getContactId()     // Catch:{ all -> 0x0117 }
            goto L_0x0030
        L_0x002f:
            r2 = r3
        L_0x0030:
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x0045
            if (r13 != 0) goto L_0x0045
            com.urbanairship.contacts.ContactIdentity r1 = r11.i()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x0043
            java.lang.String r1 = r1.getNamedUserId()     // Catch:{ all -> 0x0117 }
            goto L_0x0046
        L_0x0043:
            r1 = r3
            goto L_0x0046
        L_0x0045:
            r1 = r13
        L_0x0046:
            com.urbanairship.contacts.ContactIdentity r2 = new com.urbanairship.contacts.ContactIdentity     // Catch:{ all -> 0x0117 }
            java.lang.String r4 = r12.getContactId()     // Catch:{ all -> 0x0117 }
            boolean r5 = r12.isAnonymous()     // Catch:{ all -> 0x0117 }
            r2.<init>(r4, r5, r1)     // Catch:{ all -> 0x0117 }
            com.urbanairship.contacts.ContactIdentity r1 = r11.i()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x00a7
            java.lang.String r1 = r2.getContactId()     // Catch:{ all -> 0x0117 }
            com.urbanairship.contacts.ContactIdentity r4 = r11.i()     // Catch:{ all -> 0x0117 }
            if (r4 == 0) goto L_0x0068
            java.lang.String r4 = r4.getContactId()     // Catch:{ all -> 0x0117 }
            goto L_0x0069
        L_0x0068:
            r4 = r3
        L_0x0069:
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r4)     // Catch:{ all -> 0x0117 }
            if (r1 != 0) goto L_0x00a7
            boolean r1 = r11.h()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x00a7
            com.urbanairship.contacts.ContactData r1 = r11.g()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x009b
            nn.d<com.urbanairship.contacts.ConflictEvent> r4 = r11.f37116q     // Catch:{ all -> 0x0117 }
            java.util.Map r6 = r1.getTagGroups()     // Catch:{ all -> 0x0117 }
            java.util.Map r8 = r1.getSubscriptionLists()     // Catch:{ all -> 0x0117 }
            java.util.Map r7 = r1.getAttributes()     // Catch:{ all -> 0x0117 }
            java.util.List r9 = r1.getAssociatedChannels()     // Catch:{ all -> 0x0117 }
            com.urbanairship.contacts.ConflictEvent r1 = new com.urbanairship.contacts.ConflictEvent     // Catch:{ all -> 0x0117 }
            r5 = r1
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0117 }
            r4.k(r1)     // Catch:{ all -> 0x0117 }
            r11.x(r3)     // Catch:{ all -> 0x0117 }
            goto L_0x00a7
        L_0x009b:
            java.lang.String r12 = "Required value was null."
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0117 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0117 }
            r13.<init>(r12)     // Catch:{ all -> 0x0117 }
            throw r13     // Catch:{ all -> 0x0117 }
        L_0x00a7:
            boolean r13 = r2.isAnonymous()     // Catch:{ all -> 0x0117 }
            if (r13 != 0) goto L_0x00b0
            r11.x(r3)     // Catch:{ all -> 0x0117 }
        L_0x00b0:
            com.urbanairship.contacts.ContactIdentity r13 = r11.i()     // Catch:{ all -> 0x0117 }
            if (r13 == 0) goto L_0x010e
            java.lang.String r13 = r2.getContactId()     // Catch:{ all -> 0x0117 }
            com.urbanairship.contacts.ContactIdentity r1 = r11.i()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x00c4
            java.lang.String r3 = r1.getContactId()     // Catch:{ all -> 0x0117 }
        L_0x00c4:
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r13, r3)     // Catch:{ all -> 0x0117 }
            if (r13 != 0) goto L_0x010e
            if (r14 == 0) goto L_0x010e
            java.util.concurrent.locks.ReentrantLock r13 = r11.f37109j     // Catch:{ all -> 0x0117 }
            r13.lock()     // Catch:{ all -> 0x0117 }
            java.util.List r14 = r11.j()     // Catch:{ all -> 0x0109 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0109 }
            r1.<init>()     // Catch:{ all -> 0x0109 }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x0109 }
        L_0x00de:
            boolean r3 = r14.hasNext()     // Catch:{ all -> 0x0109 }
            if (r3 == 0) goto L_0x0100
            java.lang.Object r3 = r14.next()     // Catch:{ all -> 0x0109 }
            r4 = r3
            com.urbanairship.contacts.ContactManager$c r4 = (com.urbanairship.contacts.ContactManager.c) r4     // Catch:{ all -> 0x0109 }
            long r5 = r12.getChannelAssociatedDateMs()     // Catch:{ all -> 0x0109 }
            long r7 = r4.a()     // Catch:{ all -> 0x0109 }
            int r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r4 >= 0) goto L_0x00f9
            r4 = 1
            goto L_0x00fa
        L_0x00f9:
            r4 = 0
        L_0x00fa:
            if (r4 == 0) goto L_0x00de
            r1.add(r3)     // Catch:{ all -> 0x0109 }
            goto L_0x00de
        L_0x0100:
            r11.z(r1)     // Catch:{ all -> 0x0109 }
            kotlin.Unit r12 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0109 }
            r13.unlock()     // Catch:{ all -> 0x0117 }
            goto L_0x010e
        L_0x0109:
            r12 = move-exception
            r13.unlock()     // Catch:{ all -> 0x0117 }
            throw r12     // Catch:{ all -> 0x0117 }
        L_0x010e:
            r11.y(r2)     // Catch:{ all -> 0x0117 }
            kotlin.Unit r12 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0117 }
            r0.unlock()
            return
        L_0x0117:
            r12 = move-exception
            r0.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.B(com.urbanairship.contacts.ContactApiClient$IdentityResult, java.lang.String, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void C() {
        String value;
        ContactIdUpdate value2;
        x<String> xVar = this.f37114o;
        do {
            value = xVar.getValue();
            String str = value;
        } while (!xVar.j(value, getNamedUserId$urbanairship_core_release()));
        x<ContactIdUpdate> xVar2 = this.f37112m;
        do {
            value2 = xVar2.getValue();
            ContactIdUpdate contactIdUpdate = value2;
        } while (!xVar2.j(value2, getCurrentContactIdUpdate$urbanairship_core_release()));
    }

    /* access modifiers changed from: private */
    public final void a() {
        ReentrantLock reentrantLock = this.f37109j;
        reentrantLock.lock();
        try {
            List<c> j10 = j();
            ArrayList arrayList = new ArrayList();
            for (T next : j10) {
                if (!m(((c) next).c())) {
                    arrayList.add(next);
                }
            }
            z(arrayList);
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void b(String str, ContactOperation.Update update, AssociatedChannel associatedChannel) {
        String str2;
        ContactIdentity i10 = i();
        if (i10 != null) {
            str2 = i10.getContactId();
        } else {
            str2 = null;
        }
        if (Intrinsics.a(str, str2)) {
            ContactIdentity i11 = i();
            boolean z10 = true;
            if (i11 == null || !i11.isAnonymous()) {
                z10 = false;
            }
            if (z10) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                ContactData g10 = g();
                if (g10 != null) {
                    linkedHashMap.putAll(g10.getAttributes());
                    for (Map.Entry next : g10.getTagGroups().entrySet()) {
                        Object key = next.getKey();
                        Object obj = linkedHashMap2.get(key);
                        if (obj == null) {
                            obj = new LinkedHashSet();
                            linkedHashMap2.put(key, obj);
                        }
                        ((Set) obj).addAll((Collection) next.getValue());
                    }
                    arrayList.addAll(g10.getAssociatedChannels());
                    for (Map.Entry next2 : g10.getSubscriptionLists().entrySet()) {
                        Object key2 = next2.getKey();
                        Object obj2 = linkedHashMap3.get(key2);
                        if (obj2 == null) {
                            obj2 = new LinkedHashSet();
                            linkedHashMap3.put(key2, obj2);
                        }
                        ((Set) obj2).addAll((Collection) next2.getValue());
                    }
                }
                if (update != null) {
                    List<AttributeMutation> attributes = update.getAttributes();
                    if (attributes != null) {
                        for (AttributeMutation attributeMutation : attributes) {
                            String str3 = attributeMutation.action;
                            if (Intrinsics.a(str3, AttributeMutation.ATTRIBUTE_ACTION_SET)) {
                                linkedHashMap.put(attributeMutation.name, attributeMutation.value);
                            } else if (Intrinsics.a(str3, "remove")) {
                                linkedHashMap.remove(attributeMutation.name);
                            }
                        }
                    }
                    List<TagGroupsMutation> tags = update.getTags();
                    if (tags != null) {
                        for (TagGroupsMutation apply : tags) {
                            apply.apply(linkedHashMap2);
                        }
                    }
                    List<ScopedSubscriptionListMutation> subscriptions = update.getSubscriptions();
                    if (subscriptions != null) {
                        for (ScopedSubscriptionListMutation apply2 : subscriptions) {
                            apply2.apply(linkedHashMap3);
                        }
                    }
                }
                if (associatedChannel != null) {
                    arrayList.add(associatedChannel);
                }
                x(new ContactData(linkedHashMap2, linkedHashMap, linkedHashMap3, arrayList));
            }
        }
    }

    static /* synthetic */ void c(ContactManager contactManager, String str, ContactOperation.Update update, AssociatedChannel associatedChannel, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            update = null;
        }
        if ((i10 & 4) != 0) {
            associatedChannel = null;
        }
        contactManager.b(str, update, associatedChannel);
    }

    /* access modifiers changed from: private */
    public final void d(int i10) {
        boolean z10;
        ContactOperation contactOperation;
        T t10;
        String id2 = this.f37101b.getId();
        if (id2 == null || id2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && this.f37118s) {
            List<c> j10 = j();
            if (!j10.isEmpty()) {
                JobInfo.Builder addRateLimit = JobInfo.newBuilder().setAction(Contact.Companion.getACTION_UPDATE_CONTACT$urbanairship_core_release()).setNetworkAccessRequired(true).setAirshipComponent(Contact.class).setConflictStrategy(i10).addRateLimit(UPDATE_RATE_LIMIT);
                Iterator<T> it = j10.iterator();
                while (true) {
                    contactOperation = null;
                    if (!it.hasNext()) {
                        t10 = null;
                        break;
                    }
                    t10 = it.next();
                    if (!m(((c) t10).c())) {
                        break;
                    }
                }
                c cVar = (c) t10;
                if (cVar != null) {
                    contactOperation = cVar.c();
                }
                boolean z11 = contactOperation instanceof ContactOperation.Reset;
                if (z11 || (contactOperation instanceof ContactOperation.Resolve) || z11) {
                    addRateLimit.addRateLimit(IDENTITY_RATE_LIMIT);
                }
                this.f37102c.dispatch(addRateLimit.build());
            }
        }
    }

    static /* synthetic */ void e(ContactManager contactManager, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        contactManager.d(i10);
    }

    /* access modifiers changed from: private */
    public final Object f(Function1<? super kotlin.coroutines.d<? super Boolean>, ? extends Object> function1, kotlin.coroutines.d<? super Boolean> dVar) {
        return this.f37108i.run(new e(this, function1, (kotlin.coroutines.d<? super e>) null), dVar);
    }

    private final ContactData g() {
        JsonValue optJsonValue = this.f37100a.optJsonValue("com.urbanairship.contacts.ANON_CONTACT_DATA_KEY");
        if (optJsonValue == null) {
            return null;
        }
        try {
            return new ContactData(optJsonValue);
        } catch (JsonException unused) {
            return null;
        }
    }

    private final boolean h() {
        ContactIdentity i10 = i();
        if (i10 != null && i10.isAnonymous()) {
            ContactData g10 = g();
            if (g10 != null && !g10.isEmpty$urbanairship_core_release()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final ContactIdentity i() {
        ReentrantLock reentrantLock = this.f37110k;
        reentrantLock.lock();
        try {
            ContactIdentity contactIdentity = this.f37120u;
            if (contactIdentity == null) {
                JsonValue optJsonValue = this.f37100a.optJsonValue("com.urbanairship.contacts.LAST_CONTACT_IDENTITY_KEY");
                if (optJsonValue != null) {
                    try {
                        contactIdentity = new ContactIdentity(optJsonValue);
                    } catch (JsonException unused) {
                    }
                }
                contactIdentity = null;
            }
            this.f37120u = contactIdentity;
            return contactIdentity;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public final List<c> j() {
        ReentrantLock reentrantLock = this.f37109j;
        reentrantLock.lock();
        try {
            List<c> list = this.f37119t;
            if (list == null) {
                JsonValue optJsonValue = this.f37100a.optJsonValue("com.urbanairship.contacts.OPERATIONS");
                ArrayList arrayList = null;
                if (optJsonValue != null) {
                    try {
                        JsonList<JsonValue> requireList = optJsonValue.requireList();
                        ArrayList arrayList2 = new ArrayList(s.u(requireList, 10));
                        for (JsonValue cVar : requireList) {
                            arrayList2.add(new c(cVar));
                        }
                        arrayList = arrayList2;
                    } catch (JsonException unused) {
                    }
                }
                list = arrayList;
                if (list == null) {
                    list = r.j();
                }
            }
            this.f37119t = list;
            return list;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public final AudienceOverrides.Contact k(String str) {
        ContactIdentity i10 = i();
        if (i10 == null) {
            return new AudienceOverrides.Contact((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }
        List<c> j10 = j();
        ArrayList<ContactOperation> arrayList = new ArrayList<>(s.u(j10, 10));
        for (c c10 : j10) {
            arrayList.add(c10.c());
        }
        if (!Intrinsics.a(str, i10.getContactId())) {
            return new AudienceOverrides.Contact((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String str2 = null;
        for (ContactOperation contactOperation : arrayList) {
            if (contactOperation instanceof ContactOperation.Reset) {
                break;
            }
            if (contactOperation instanceof ContactOperation.Identify) {
                if ((!i10.isAnonymous() && !Intrinsics.a(((ContactOperation.Identify) contactOperation).getIdentifier(), i10.getNamedUserId())) || (str2 != null && !Intrinsics.a(str2, ((ContactOperation.Identify) contactOperation).getIdentifier()))) {
                    break;
                }
                str2 = ((ContactOperation.Identify) contactOperation).getIdentifier();
            }
            if (contactOperation instanceof ContactOperation.Update) {
                ContactOperation.Update update = (ContactOperation.Update) contactOperation;
                List<TagGroupsMutation> tags = update.getTags();
                if (tags != null) {
                    arrayList2.addAll(tags);
                }
                List<AttributeMutation> attributes = update.getAttributes();
                if (attributes != null) {
                    arrayList3.addAll(attributes);
                }
                List<ScopedSubscriptionListMutation> subscriptions = update.getSubscriptions();
                if (subscriptions != null) {
                    arrayList4.addAll(subscriptions);
                }
            }
        }
        return new AudienceOverrides.Contact(arrayList2, arrayList3, arrayList4);
    }

    /* access modifiers changed from: private */
    public final String l() {
        List<AssociatedChannel> associatedChannels;
        ContactIdentity i10 = i();
        if (i10 == null || !i10.isAnonymous()) {
            return null;
        }
        ContactData g10 = g();
        boolean z10 = false;
        if (!(g10 == null || (associatedChannels = g10.getAssociatedChannels()) == null || associatedChannels.isEmpty())) {
            z10 = true;
        }
        if (!z10) {
            return i10.getContactId();
        }
        return null;
    }

    private final boolean m(ContactOperation contactOperation) {
        boolean z10;
        String str;
        boolean z11;
        boolean z12;
        boolean z13;
        if (contactOperation instanceof ContactOperation.Update) {
            ContactOperation.Update update = (ContactOperation.Update) contactOperation;
            List<AttributeMutation> attributes = update.getAttributes();
            if (attributes == null || attributes.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                List<TagGroupsMutation> tags = update.getTags();
                if (tags == null || tags.isEmpty()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    List<ScopedSubscriptionListMutation> subscriptions = update.getSubscriptions();
                    if (subscriptions == null || subscriptions.isEmpty()) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        return true;
                    }
                }
            }
        } else if (contactOperation instanceof ContactOperation.Identify) {
            String identifier = ((ContactOperation.Identify) contactOperation).getIdentifier();
            ContactIdentity i10 = i();
            if (i10 != null) {
                str = i10.getNamedUserId();
            } else {
                str = null;
            }
            if (!Intrinsics.a(identifier, str) || A() == null) {
                return false;
            }
            return true;
        } else if (contactOperation instanceof ContactOperation.Reset) {
            ContactIdentity i11 = i();
            if (i11 == null || !i11.isAnonymous()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 || h() || A() == null) {
                return false;
            }
            return true;
        } else if (!(contactOperation instanceof ContactOperation.Resolve) || A() == null) {
            return false;
        } else {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(com.urbanairship.contacts.ContactOperation.AssociateChannel r12, kotlin.coroutines.d<? super java.lang.Boolean> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.urbanairship.contacts.ContactManager.i
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.urbanairship.contacts.ContactManager$i r0 = (com.urbanairship.contacts.ContactManager.i) r0
            int r1 = r0.f37150u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37150u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$i r0 = new com.urbanairship.contacts.ContactManager$i
            r0.<init>(r11, r13)
        L_0x0018:
            java.lang.Object r13 = r0.f37148s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37150u
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            java.lang.Object r12 = r0.f37147r
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r0 = r0.f37146q
            com.urbanairship.contacts.ContactManager r0 = (com.urbanairship.contacts.ContactManager) r0
            sk.u.b(r13)
            r6 = r12
            r5 = r0
            goto L_0x0064
        L_0x0034:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003c:
            sk.u.b(r13)
            java.lang.String r13 = r11.getLastContactId()
            if (r13 != 0) goto L_0x004a
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r12
        L_0x004a:
            com.urbanairship.contacts.ContactApiClient r2 = r11.f37103d
            java.lang.String r5 = r12.getChannelId()
            com.urbanairship.contacts.ChannelType r12 = r12.getChannelType()
            r0.f37146q = r11
            r0.f37147r = r13
            r0.f37150u = r4
            java.lang.Object r12 = r2.associatedChannel(r13, r5, r12, r0)
            if (r12 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r5 = r11
            r6 = r13
            r13 = r12
        L_0x0064:
            com.urbanairship.http.RequestResult r13 = (com.urbanairship.http.RequestResult) r13
            java.lang.Object r12 = r13.getValue()
            if (r12 == 0) goto L_0x007f
            boolean r12 = r13.isSuccessful()
            if (r12 == 0) goto L_0x007f
            r7 = 0
            java.lang.Object r12 = r13.getValue()
            r8 = r12
            com.urbanairship.contacts.AssociatedChannel r8 = (com.urbanairship.contacts.AssociatedChannel) r8
            r9 = 2
            r10 = 0
            c(r5, r6, r7, r8, r9, r10)
        L_0x007f:
            boolean r12 = r13.isSuccessful()
            if (r12 != 0) goto L_0x008b
            boolean r12 = r13.isClientError()
            if (r12 == 0) goto L_0x008c
        L_0x008b:
            r3 = 1
        L_0x008c:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.n(com.urbanairship.contacts.ContactOperation$AssociateChannel, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final Object o(String str, ContactOperation.Identify identify, kotlin.coroutines.d<? super Boolean> dVar) {
        return f(new j(this, str, identify, (kotlin.coroutines.d<? super j>) null), dVar);
    }

    /* access modifiers changed from: private */
    public final Object p(ContactOperation contactOperation, kotlin.coroutines.d<? super Boolean> dVar) {
        if (m(contactOperation)) {
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
        String id2 = this.f37101b.getId();
        if (id2 == null) {
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        if (contactOperation instanceof ContactOperation.Reset) {
            return t(id2, dVar);
        }
        if (contactOperation instanceof ContactOperation.Identify) {
            return o(id2, (ContactOperation.Identify) contactOperation, dVar);
        }
        if (contactOperation instanceof ContactOperation.Resolve) {
            return u(id2, dVar);
        }
        if (contactOperation instanceof ContactOperation.Update) {
            return v((ContactOperation.Update) contactOperation, dVar);
        }
        if (contactOperation instanceof ContactOperation.AssociateChannel) {
            return n((ContactOperation.AssociateChannel) contactOperation, dVar);
        }
        if (contactOperation instanceof ContactOperation.RegisterEmail) {
            return q((ContactOperation.RegisterEmail) contactOperation, dVar);
        }
        if (contactOperation instanceof ContactOperation.RegisterSms) {
            return s((ContactOperation.RegisterSms) contactOperation, dVar);
        }
        if (contactOperation instanceof ContactOperation.RegisterOpen) {
            return r((ContactOperation.RegisterOpen) contactOperation, dVar);
        }
        throw new sk.r();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(com.urbanairship.contacts.ContactOperation.RegisterEmail r10, kotlin.coroutines.d<? super java.lang.Boolean> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.urbanairship.contacts.ContactManager.l
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.contacts.ContactManager$l r0 = (com.urbanairship.contacts.ContactManager.l) r0
            int r1 = r0.f37162u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37162u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$l r0 = new com.urbanairship.contacts.ContactManager$l
            r0.<init>(r9, r11)
        L_0x0018:
            r6 = r0
            java.lang.Object r11 = r6.f37160s
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f37162u
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 != r8) goto L_0x0035
            java.lang.Object r10 = r6.f37159r
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r6.f37158q
            com.urbanairship.contacts.ContactManager r0 = (com.urbanairship.contacts.ContactManager) r0
            sk.u.b(r11)
            r2 = r10
            r1 = r0
            goto L_0x006c
        L_0x0035:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003d:
            sk.u.b(r11)
            java.lang.String r11 = r9.getLastContactId()
            if (r11 != 0) goto L_0x004b
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        L_0x004b:
            com.urbanairship.contacts.ContactApiClient r1 = r9.f37103d
            java.lang.String r3 = r10.getEmailAddress()
            com.urbanairship.contacts.EmailRegistrationOptions r4 = r10.getOptions()
            com.urbanairship.locale.LocaleManager r10 = r9.f37104e
            java.util.Locale r5 = r10.getLocale()
            r6.f37158q = r9
            r6.f37159r = r11
            r6.f37162u = r8
            r2 = r11
            java.lang.Object r10 = r1.registerEmail(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r1 = r9
            r2 = r11
            r11 = r10
        L_0x006c:
            com.urbanairship.http.RequestResult r11 = (com.urbanairship.http.RequestResult) r11
            java.lang.Object r10 = r11.getValue()
            if (r10 == 0) goto L_0x0087
            boolean r10 = r11.isSuccessful()
            if (r10 == 0) goto L_0x0087
            r3 = 0
            java.lang.Object r10 = r11.getValue()
            r4 = r10
            com.urbanairship.contacts.AssociatedChannel r4 = (com.urbanairship.contacts.AssociatedChannel) r4
            r5 = 2
            r6 = 0
            c(r1, r2, r3, r4, r5, r6)
        L_0x0087:
            boolean r10 = r11.isSuccessful()
            if (r10 != 0) goto L_0x0093
            boolean r10 = r11.isClientError()
            if (r10 == 0) goto L_0x0094
        L_0x0093:
            r7 = 1
        L_0x0094:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.q(com.urbanairship.contacts.ContactOperation$RegisterEmail, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(com.urbanairship.contacts.ContactOperation.RegisterOpen r10, kotlin.coroutines.d<? super java.lang.Boolean> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.urbanairship.contacts.ContactManager.m
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.contacts.ContactManager$m r0 = (com.urbanairship.contacts.ContactManager.m) r0
            int r1 = r0.f37167u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37167u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$m r0 = new com.urbanairship.contacts.ContactManager$m
            r0.<init>(r9, r11)
        L_0x0018:
            r6 = r0
            java.lang.Object r11 = r6.f37165s
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f37167u
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 != r8) goto L_0x0035
            java.lang.Object r10 = r6.f37164r
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r6.f37163q
            com.urbanairship.contacts.ContactManager r0 = (com.urbanairship.contacts.ContactManager) r0
            sk.u.b(r11)
            r2 = r10
            r1 = r0
            goto L_0x006c
        L_0x0035:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003d:
            sk.u.b(r11)
            java.lang.String r11 = r9.getLastContactId()
            if (r11 != 0) goto L_0x004b
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        L_0x004b:
            com.urbanairship.contacts.ContactApiClient r1 = r9.f37103d
            java.lang.String r3 = r10.getAddress()
            com.urbanairship.contacts.OpenChannelRegistrationOptions r4 = r10.getOptions()
            com.urbanairship.locale.LocaleManager r10 = r9.f37104e
            java.util.Locale r5 = r10.getLocale()
            r6.f37163q = r9
            r6.f37164r = r11
            r6.f37167u = r8
            r2 = r11
            java.lang.Object r10 = r1.registerOpen(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r1 = r9
            r2 = r11
            r11 = r10
        L_0x006c:
            com.urbanairship.http.RequestResult r11 = (com.urbanairship.http.RequestResult) r11
            java.lang.Object r10 = r11.getValue()
            if (r10 == 0) goto L_0x0087
            boolean r10 = r11.isSuccessful()
            if (r10 == 0) goto L_0x0087
            r3 = 0
            java.lang.Object r10 = r11.getValue()
            r4 = r10
            com.urbanairship.contacts.AssociatedChannel r4 = (com.urbanairship.contacts.AssociatedChannel) r4
            r5 = 2
            r6 = 0
            c(r1, r2, r3, r4, r5, r6)
        L_0x0087:
            boolean r10 = r11.isSuccessful()
            if (r10 != 0) goto L_0x0093
            boolean r10 = r11.isClientError()
            if (r10 == 0) goto L_0x0094
        L_0x0093:
            r7 = 1
        L_0x0094:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.r(com.urbanairship.contacts.ContactOperation$RegisterOpen, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s(com.urbanairship.contacts.ContactOperation.RegisterSms r10, kotlin.coroutines.d<? super java.lang.Boolean> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.urbanairship.contacts.ContactManager.n
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.contacts.ContactManager$n r0 = (com.urbanairship.contacts.ContactManager.n) r0
            int r1 = r0.f37172u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37172u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$n r0 = new com.urbanairship.contacts.ContactManager$n
            r0.<init>(r9, r11)
        L_0x0018:
            r6 = r0
            java.lang.Object r11 = r6.f37170s
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f37172u
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 != r8) goto L_0x0035
            java.lang.Object r10 = r6.f37169r
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r6.f37168q
            com.urbanairship.contacts.ContactManager r0 = (com.urbanairship.contacts.ContactManager) r0
            sk.u.b(r11)
            r2 = r10
            r1 = r0
            goto L_0x006c
        L_0x0035:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003d:
            sk.u.b(r11)
            java.lang.String r11 = r9.getLastContactId()
            if (r11 != 0) goto L_0x004b
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        L_0x004b:
            com.urbanairship.contacts.ContactApiClient r1 = r9.f37103d
            java.lang.String r3 = r10.getMsisdn()
            com.urbanairship.contacts.SmsRegistrationOptions r4 = r10.getOptions()
            com.urbanairship.locale.LocaleManager r10 = r9.f37104e
            java.util.Locale r5 = r10.getLocale()
            r6.f37168q = r9
            r6.f37169r = r11
            r6.f37172u = r8
            r2 = r11
            java.lang.Object r10 = r1.registerSms(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r1 = r9
            r2 = r11
            r11 = r10
        L_0x006c:
            com.urbanairship.http.RequestResult r11 = (com.urbanairship.http.RequestResult) r11
            java.lang.Object r10 = r11.getValue()
            if (r10 == 0) goto L_0x0087
            boolean r10 = r11.isSuccessful()
            if (r10 == 0) goto L_0x0087
            r3 = 0
            java.lang.Object r10 = r11.getValue()
            r4 = r10
            com.urbanairship.contacts.AssociatedChannel r4 = (com.urbanairship.contacts.AssociatedChannel) r4
            r5 = 2
            r6 = 0
            c(r1, r2, r3, r4, r5, r6)
        L_0x0087:
            boolean r10 = r11.isSuccessful()
            if (r10 != 0) goto L_0x0093
            boolean r10 = r11.isClientError()
            if (r10 == 0) goto L_0x0094
        L_0x0093:
            r7 = 1
        L_0x0094:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.s(com.urbanairship.contacts.ContactOperation$RegisterSms, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final Object t(String str, kotlin.coroutines.d<? super Boolean> dVar) {
        return f(new o(this, str, (kotlin.coroutines.d<? super o>) null), dVar);
    }

    /* access modifiers changed from: private */
    public final Object u(String str, kotlin.coroutines.d<? super Boolean> dVar) {
        return f(new p(this, str, (kotlin.coroutines.d<? super p>) null), dVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(com.urbanairship.contacts.ContactOperation.Update r18, kotlin.coroutines.d<? super java.lang.Boolean> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.urbanairship.contacts.ContactManager.q
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.urbanairship.contacts.ContactManager$q r2 = (com.urbanairship.contacts.ContactManager.q) r2
            int r3 = r2.f37184v
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f37184v = r3
            goto L_0x001c
        L_0x0017:
            com.urbanairship.contacts.ContactManager$q r2 = new com.urbanairship.contacts.ContactManager$q
            r2.<init>(r0, r1)
        L_0x001c:
            r8 = r2
            java.lang.Object r1 = r8.f37182t
            java.lang.Object r2 = vk.d.f()
            int r3 = r8.f37184v
            r9 = 0
            r10 = 1
            if (r3 == 0) goto L_0x0046
            if (r3 != r10) goto L_0x003e
            java.lang.Object r2 = r8.f37181s
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r8.f37180r
            com.urbanairship.contacts.ContactOperation$Update r3 = (com.urbanairship.contacts.ContactOperation.Update) r3
            java.lang.Object r4 = r8.f37179q
            com.urbanairship.contacts.ContactManager r4 = (com.urbanairship.contacts.ContactManager) r4
            sk.u.b(r1)
            r12 = r2
            r13 = r3
            r11 = r4
            goto L_0x0078
        L_0x003e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0046:
            sk.u.b(r1)
            java.lang.String r1 = r17.getLastContactId()
            if (r1 != 0) goto L_0x0054
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.b.a(r9)
            return r1
        L_0x0054:
            com.urbanairship.contacts.ContactApiClient r3 = r0.f37103d
            java.util.List r5 = r18.getTags()
            java.util.List r6 = r18.getAttributes()
            java.util.List r7 = r18.getSubscriptions()
            r8.f37179q = r0
            r11 = r18
            r8.f37180r = r11
            r8.f37181s = r1
            r8.f37184v = r10
            r4 = r1
            java.lang.Object r3 = r3.update(r4, r5, r6, r7, r8)
            if (r3 != r2) goto L_0x0074
            return r2
        L_0x0074:
            r12 = r1
            r1 = r3
            r13 = r11
            r11 = r0
        L_0x0078:
            com.urbanairship.http.RequestResult r1 = (com.urbanairship.http.RequestResult) r1
            boolean r2 = r1.isSuccessful()
            if (r2 == 0) goto L_0x0098
            com.urbanairship.audience.AudienceOverridesProvider r2 = r11.f37105f
            java.util.List r3 = r13.getTags()
            java.util.List r4 = r13.getAttributes()
            java.util.List r5 = r13.getSubscriptions()
            r2.recordContactUpdate(r12, r3, r4, r5)
            r14 = 0
            r15 = 4
            r16 = 0
            c(r11, r12, r13, r14, r15, r16)
        L_0x0098:
            boolean r2 = r1.isSuccessful()
            if (r2 != 0) goto L_0x00a4
            boolean r1 = r1.isClientError()
            if (r1 == 0) goto L_0x00a5
        L_0x00a4:
            r9 = 1
        L_0x00a5:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.b.a(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.v(com.urbanairship.contacts.ContactOperation$Update, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final d w() {
        boolean z10;
        List<c> V0 = z.V0(j());
        if (V0.isEmpty()) {
            return null;
        }
        c cVar = (c) w.F(V0);
        ContactOperation c10 = cVar.c();
        if (c10 instanceof ContactOperation.Update) {
            List p10 = r.p(cVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List<TagGroupsMutation> tags = ((ContactOperation.Update) cVar.c()).getTags();
            if (tags != null) {
                arrayList.addAll(tags);
            }
            List<AttributeMutation> attributes = ((ContactOperation.Update) cVar.c()).getAttributes();
            if (attributes != null) {
                arrayList2.addAll(attributes);
            }
            List<ScopedSubscriptionListMutation> subscriptions = ((ContactOperation.Update) cVar.c()).getSubscriptions();
            if (subscriptions != null) {
                arrayList3.addAll(subscriptions);
            }
            for (c cVar2 : V0) {
                if (!(cVar2.c() instanceof ContactOperation.Update)) {
                    break;
                }
                List<TagGroupsMutation> tags2 = ((ContactOperation.Update) cVar2.c()).getTags();
                if (tags2 != null) {
                    arrayList.addAll(tags2);
                }
                List<AttributeMutation> attributes2 = ((ContactOperation.Update) cVar2.c()).getAttributes();
                if (attributes2 != null) {
                    arrayList2.addAll(attributes2);
                }
                List<ScopedSubscriptionListMutation> subscriptions2 = ((ContactOperation.Update) cVar2.c()).getSubscriptions();
                if (subscriptions2 != null) {
                    arrayList3.addAll(subscriptions2);
                }
                p10.add(cVar2);
            }
            return new d(p10, new ContactOperation.Update(TagGroupsMutation.collapseMutations(arrayList), AttributeMutation.collapseMutations(arrayList2), ScopedSubscriptionListMutation.collapseMutations(arrayList3)));
        }
        if (c10 instanceof ContactOperation.Reset) {
            z10 = true;
        } else {
            z10 = c10 instanceof ContactOperation.Identify;
        }
        if (!z10) {
            return new d(q.e(cVar), cVar.c());
        }
        if (h()) {
            return new d(q.e(cVar), cVar.c());
        }
        List p11 = r.p(cVar);
        for (c cVar3 : V0) {
            if (!(cVar3.c() instanceof ContactOperation.Reset) && !(cVar3.c() instanceof ContactOperation.Identify)) {
                break;
            }
            p11.add(cVar3);
        }
        return new d(p11, ((c) z.t0(p11)).c());
    }

    private final void x(ContactData contactData) {
        this.f37100a.put("com.urbanairship.contacts.ANON_CONTACT_DATA_KEY", (JsonSerializable) contactData);
    }

    private final void y(ContactIdentity contactIdentity) {
        ReentrantLock reentrantLock = this.f37110k;
        reentrantLock.lock();
        try {
            this.f37120u = contactIdentity;
            this.f37100a.put("com.urbanairship.contacts.LAST_CONTACT_IDENTITY_KEY", (JsonSerializable) contactIdentity);
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public final void z(List<c> list) {
        ReentrantLock reentrantLock = this.f37109j;
        reentrantLock.lock();
        try {
            this.f37119t = list;
            this.f37100a.put("com.urbanairship.contacts.OPERATIONS", (JsonSerializable) JsonExtensionsKt.toJsonList(list));
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void addOperation$urbanairship_core_release(@NotNull ContactOperation contactOperation) {
        ReentrantLock reentrantLock = this.f37109j;
        reentrantLock.lock();
        try {
            List V0 = z.V0(j());
            V0.add(new c(this.f37106g.currentTimeMillis(), contactOperation, (String) null, 4, (DefaultConstructorMarker) null));
            z(V0);
            Unit unit = Unit.f39065a;
            reentrantLock.unlock();
            e(this, 0, 1, (Object) null);
            C();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public Object expireToken(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = ln.i.g(this.f37107h, new f(this, str, (kotlin.coroutines.d<? super f>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: fetchToken-gIAlu-s  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object m79fetchTokengIAlus(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<java.lang.String>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.urbanairship.contacts.ContactManager.g
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.contacts.ContactManager$g r0 = (com.urbanairship.contacts.ContactManager.g) r0
            int r1 = r0.f37142s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37142s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$g r0 = new com.urbanairship.contacts.ContactManager$g
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f37140q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37142s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            sk.u.b(r7)
            ln.j0 r7 = r5.f37107h
            com.urbanairship.contacts.ContactManager$h r2 = new com.urbanairship.contacts.ContactManager$h
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f37142s = r3
            java.lang.Object r7 = ln.i.g(r7, r2, r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            sk.t r7 = (sk.t) r7
            java.lang.Object r6 = r7.j()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.m79fetchTokengIAlus(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    public final void generateDefaultContactIdIfNotSet$urbanairship_core_release() {
        ReentrantLock reentrantLock = this.f37110k;
        reentrantLock.lock();
        try {
            if (i() == null) {
                y(new ContactIdentity(UUID.randomUUID().toString(), true, (String) null));
                addOperation$urbanairship_core_release(ContactOperation.Resolve.INSTANCE);
            }
            Unit unit = Unit.f39065a;
            reentrantLock.unlock();
            C();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @NotNull
    public final nn.d<ConflictEvent> getConflictEvents() {
        return this.f37116q;
    }

    @NotNull
    public final on.f<ContactIdUpdate> getContactIdUpdates() {
        return this.f37113n;
    }

    public final ContactIdUpdate getCurrentContactIdUpdate$urbanairship_core_release() {
        boolean z10;
        boolean z11;
        ContactIdentity i10 = i();
        T t10 = null;
        if (i10 == null) {
            return null;
        }
        Iterator<T> it = j().iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            c cVar = (c) next;
            ContactOperation c10 = cVar.c();
            if (!(c10 instanceof ContactOperation.Reset) && (!(c10 instanceof ContactOperation.Identify) || Intrinsics.a(((ContactOperation.Identify) cVar.c()).getIdentifier(), i10.getNamedUserId()))) {
                z11 = false;
                continue;
            } else {
                z11 = true;
                continue;
            }
            if (z11) {
                t10 = next;
                break;
            }
        }
        if (t10 == null) {
            z10 = true;
        }
        return new ContactIdUpdate(i10.getContactId(), z10);
    }

    @NotNull
    public final l0<String> getCurrentNamedUserIdUpdates() {
        return this.f37115p;
    }

    public final String getLastContactId() {
        ContactIdentity i10 = i();
        if (i10 != null) {
            return i10.getContactId();
        }
        return null;
    }

    public final String getNamedUserId$urbanairship_core_release() {
        String str;
        Object obj;
        boolean z10;
        ContactIdentity i10 = i();
        if (i10 != null) {
            str = i10.getNamedUserId();
        } else {
            str = null;
        }
        Iterator it = z.F0(j()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            c cVar = (c) obj;
            if ((cVar.c() instanceof ContactOperation.Identify) || (cVar.c() instanceof ContactOperation.Reset)) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        c cVar2 = (c) obj;
        if (cVar2 == null) {
            return str;
        }
        ContactOperation c10 = cVar2.c();
        if (c10 instanceof ContactOperation.Reset) {
            return null;
        }
        if (c10 instanceof ContactOperation.Identify) {
            return ((ContactOperation.Identify) cVar2.c()).getIdentifier();
        }
        return str;
    }

    public final boolean isEnabled$urbanairship_core_release() {
        return this.f37118s;
    }

    public final Object performNextOperation(@NotNull kotlin.coroutines.d<? super Boolean> dVar) {
        return ln.i.g(this.f37107h, new k(this, (kotlin.coroutines.d<? super k>) null), dVar);
    }

    public final void setEnabled$urbanairship_core_release(boolean z10) {
        this.f37118s = z10;
        if (z10) {
            e(this, 0, 1, (Object) null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object stableContactId$urbanairship_core_release(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.urbanairship.contacts.ContactManager.r
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.urbanairship.contacts.ContactManager$r r0 = (com.urbanairship.contacts.ContactManager.r) r0
            int r1 = r0.f37187s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37187s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.ContactManager$r r0 = new com.urbanairship.contacts.ContactManager$r
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f37185q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37187s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)
            goto L_0x004a
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0031:
            sk.u.b(r6)
            on.f<com.urbanairship.contacts.ContactIdUpdate> r6 = r5.f37113n
            com.urbanairship.contacts.ContactManager$stableContactId$$inlined$mapNotNull$1 r2 = new com.urbanairship.contacts.ContactManager$stableContactId$$inlined$mapNotNull$1
            r2.<init>(r6)
            com.urbanairship.contacts.ContactManager$s r6 = new com.urbanairship.contacts.ContactManager$s
            r4 = 0
            r6.<init>(r4)
            r0.f37187s = r3
            java.lang.Object r6 = on.h.y(r2, r6, r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            com.urbanairship.contacts.ContactIdUpdate r6 = (com.urbanairship.contacts.ContactIdUpdate) r6
            java.lang.String r6 = r6.getContactId()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.stableContactId$urbanairship_core_release(kotlin.coroutines.d):java.lang.Object");
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/urbanairship/contacts/ContactManager$c;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "J", "()J", "dateMillis", "Lcom/urbanairship/contacts/ContactOperation;", "b", "Lcom/urbanairship/contacts/ContactOperation;", "c", "()Lcom/urbanairship/contacts/ContactOperation;", "operation", "Ljava/lang/String;", "()Ljava/lang/String;", "identifier", "<init>", "(JLcom/urbanairship/contacts/ContactOperation;Ljava/lang/String;)V", "jsonValue", "(Lcom/urbanairship/json/JsonValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class c implements JsonSerializable {

        /* renamed from: a  reason: collision with root package name */
        private final long f37129a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ContactOperation f37130b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37131c;

        public c(long j10, @NotNull ContactOperation contactOperation, @NotNull String str) {
            this.f37129a = j10;
            this.f37130b = contactOperation;
            this.f37131c = str;
        }

        public final long a() {
            return this.f37129a;
        }

        @NotNull
        public final String b() {
            return this.f37131c;
        }

        @NotNull
        public final ContactOperation c() {
            return this.f37130b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f37129a == cVar.f37129a && Intrinsics.a(this.f37130b, cVar.f37130b) && Intrinsics.a(this.f37131c, cVar.f37131c);
        }

        public int hashCode() {
            return (((androidx.privacysandbox.ads.adservices.topics.d.a(this.f37129a) * 31) + this.f37130b.hashCode()) * 31) + this.f37131c.hashCode();
        }

        @NotNull
        public JsonValue toJsonValue() {
            return JsonExtensionsKt.jsonMapOf(y.a("timestamp", Long.valueOf(this.f37129a)), y.a("operation", this.f37130b), y.a("identifier", this.f37131c)).toJsonValue();
        }

        @NotNull
        public String toString() {
            return "OperationEntry(dateMillis=" + this.f37129a + ", operation=" + this.f37130b + ", identifier=" + this.f37131c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(long j10, ContactOperation contactOperation, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, contactOperation, (i10 & 4) != 0 ? UUID.randomUUID().toString() : str);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r17) {
            /*
                r16 = this;
                java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                com.urbanairship.json.JsonMap r3 = r17.requireMap()
                java.lang.String r4 = "timestamp"
                com.urbanairship.json.JsonValue r3 = r3.get(r4)
                java.lang.String r5 = "Missing required field: '"
                if (r3 == 0) goto L_0x0246
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r11 = 0
                r13 = 0
                java.lang.String r15 = "null cannot be cast to non-null type kotlin.Long"
                r6 = 0
                if (r8 == 0) goto L_0x003d
                java.lang.String r1 = r3.optString()
                if (r1 == 0) goto L_0x0037
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x0037:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x003d:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0055
                boolean r1 = r3.getBoolean(r6)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x0055:
                java.lang.Class r8 = java.lang.Long.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x006b
                long r3 = r3.getLong(r13)
                java.lang.Long r1 = java.lang.Long.valueOf(r3)
                goto L_0x00e1
            L_0x006b:
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0082
                double r3 = r3.getDouble(r11)
                java.lang.Double r1 = java.lang.Double.valueOf(r3)
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x0082:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r0)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0097
                int r1 = r3.getInt(r6)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x0097:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00b2
                com.urbanairship.json.JsonList r1 = r3.optList()
                if (r1 == 0) goto L_0x00ac
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x00ac:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00b2:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00cd
                com.urbanairship.json.JsonMap r1 = r3.optMap()
                if (r1 == 0) goto L_0x00c7
                java.lang.Long r1 = (java.lang.Long) r1
                goto L_0x00e1
            L_0x00c7:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00cd:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r7 == 0) goto L_0x0220
                com.urbanairship.json.JsonValue r1 = r3.toJsonValue()
                if (r1 == 0) goto L_0x0218
                java.lang.Long r1 = (java.lang.Long) r1
            L_0x00e1:
                long r3 = r1.longValue()
                com.urbanairship.contacts.ContactOperation$Companion r1 = com.urbanairship.contacts.ContactOperation.Companion
                com.urbanairship.json.JsonMap r7 = r17.requireMap()
                java.lang.String r8 = "operation"
                com.urbanairship.json.JsonValue r7 = r7.require(r8)
                com.urbanairship.contacts.ContactOperation r1 = r1.fromJson(r7)
                com.urbanairship.json.JsonMap r7 = r17.requireMap()
                java.lang.String r8 = "identifier"
                com.urbanairship.json.JsonValue r7 = r7.get(r8)
                if (r7 == 0) goto L_0x01fc
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r2)
                boolean r15 = kotlin.jvm.internal.Intrinsics.a(r5, r15)
                java.lang.String r11 = "null cannot be cast to non-null type kotlin.String"
                if (r15 == 0) goto L_0x0121
                java.lang.String r0 = r7.optString()
                if (r0 == 0) goto L_0x011b
            L_0x0117:
                r6 = r16
                goto L_0x01ca
            L_0x011b:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r11)
                throw r0
            L_0x0121:
                java.lang.Class r12 = java.lang.Boolean.TYPE
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r5, r12)
                if (r12 == 0) goto L_0x0138
                boolean r0 = r7.getBoolean(r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x0138:
                java.lang.Class r12 = java.lang.Long.TYPE
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r5, r12)
                if (r12 == 0) goto L_0x014f
                long r5 = r7.getLong(r13)
                java.lang.Long r0 = java.lang.Long.valueOf(r5)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x014f:
                java.lang.Class r12 = java.lang.Double.TYPE
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r5, r12)
                if (r12 == 0) goto L_0x0168
                r12 = 0
                double r5 = r7.getDouble(r12)
                java.lang.Double r0 = java.lang.Double.valueOf(r5)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x0168:
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
                if (r0 == 0) goto L_0x017d
                int r0 = r7.getInt(r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x017d:
                java.lang.Class<com.urbanairship.json.JsonList> r0 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
                if (r0 == 0) goto L_0x0198
                com.urbanairship.json.JsonList r0 = r7.optList()
                if (r0 == 0) goto L_0x0192
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x0192:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r11)
                throw r0
            L_0x0198:
                java.lang.Class<com.urbanairship.json.JsonMap> r0 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
                if (r0 == 0) goto L_0x01b4
                com.urbanairship.json.JsonMap r0 = r7.optMap()
                if (r0 == 0) goto L_0x01ae
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x01ae:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r11)
                throw r0
            L_0x01b4:
                java.lang.Class<com.urbanairship.json.JsonValue> r0 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
                if (r0 == 0) goto L_0x01d6
                com.urbanairship.json.JsonValue r0 = r7.toJsonValue()
                if (r0 == 0) goto L_0x01ce
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x0117
            L_0x01ca:
                r6.<init>(r3, r1, r0)
                return
            L_0x01ce:
                r6 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r11)
                throw r0
            L_0x01d6:
                r6 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r9)
                r1.append(r8)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x01fc:
                r6 = r16
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r5)
                r1.append(r8)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0218:
                r6 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0220:
                r6 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r10)
                java.lang.String r1 = r1.getSimpleName()
                r2.append(r1)
                r2.append(r9)
                r2.append(r4)
                r1 = 39
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L_0x0246:
                r6 = r16
                r1 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r4)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.c.<init>(com.urbanairship.json.JsonValue):void");
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ContactManager(com.urbanairship.PreferenceDataStore r12, com.urbanairship.channel.AirshipChannel r13, com.urbanairship.job.JobDispatcher r14, com.urbanairship.contacts.ContactApiClient r15, com.urbanairship.locale.LocaleManager r16, com.urbanairship.audience.AudienceOverridesProvider r17, com.urbanairship.util.Clock r18, ln.j0 r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r11 = this;
            r0 = r20
            r1 = r0 & 64
            if (r1 == 0) goto L_0x000a
            com.urbanairship.util.Clock r1 = com.urbanairship.util.Clock.DEFAULT_CLOCK
            r9 = r1
            goto L_0x000c
        L_0x000a:
            r9 = r18
        L_0x000c:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0018
            com.urbanairship.AirshipDispatchers r0 = com.urbanairship.AirshipDispatchers.INSTANCE
            ln.j0 r0 = r0.newSerialDispatcher()
            r10 = r0
            goto L_0x001a
        L_0x0018:
            r10 = r19
        L_0x001a:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactManager.<init>(com.urbanairship.PreferenceDataStore, com.urbanairship.channel.AirshipChannel, com.urbanairship.job.JobDispatcher, com.urbanairship.contacts.ContactApiClient, com.urbanairship.locale.LocaleManager, com.urbanairship.audience.AudienceOverridesProvider, com.urbanairship.util.Clock, ln.j0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
