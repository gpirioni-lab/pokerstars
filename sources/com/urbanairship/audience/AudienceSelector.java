package com.urbanairship.audience;

import android.content.Context;
import androidx.core.os.k;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PendingResult;
import com.urbanairship.UALog;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.util.UAStringUtil;
import com.urbanairship.util.VersionUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0003[Z\\B\u0011\b\u0002\u0012\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\u0012\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u001c\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J%\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J\b\u0010!\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\u0013\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H\u0002J\b\u0010'\u001a\u00020&H\u0016J0\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018J7\u0010+\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H@ø\u0001\u0000¢\u0006\u0004\b+\u0010,R\u0019\u00100\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/R\u0019\u00102\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b1\u0010/R\u0019\u00104\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b3\u0010/R\u0019\u00106\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b5\u0010/R\u0019\u0010;\u001a\u0004\u0018\u0001078\u0006¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\b9\u0010:R\u0019\u0010=\u001a\u0004\u0018\u0001078\u0006¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b<\u0010:R\u0017\u0010B\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010AR$\u0010I\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0006X\u0004¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bK\u0010LR \u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010J\u001a\u0004\bM\u0010LR\u001c\u0010S\u001a\u0004\u0018\u00010O8\u0000X\u0004¢\u0006\f\n\u0004\b\u0014\u0010P\u001a\u0004\bQ\u0010RR\"\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001c8\u0000X\u0004¢\u0006\f\n\u0004\b\u001f\u0010J\u001a\u0004\bT\u0010L\u0002\u0004\n\u0002\b\u0019¨\u0006]"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/audience/DeviceInfoProvider;", "infoProvider", "", "b", "j", "dataProvider", "g", "Landroid/content/Context;", "context", "d", "i", "a", "", "Lcom/urbanairship/permission/Permission;", "Lcom/urbanairship/permission/PermissionStatus;", "permissions", "h", "e", "k", "", "cutOffDate", "f", "", "contactId", "c", "(Lcom/urbanairship/audience/DeviceInfoProvider;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "languageTags", "", "l", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "toString", "", "other", "equals", "", "hashCode", "newEvaluationDate", "Lcom/urbanairship/PendingResult;", "evaluateAsPendingResult", "evaluate", "(Landroid/content/Context;JLcom/urbanairship/audience/DeviceInfoProvider;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/lang/Boolean;", "getNewUser", "()Ljava/lang/Boolean;", "newUser", "getNotificationsOptIn", "notificationsOptIn", "getLocationOptIn", "locationOptIn", "getRequiresAnalytics", "requiresAnalytics", "Lcom/urbanairship/json/JsonPredicate;", "Lcom/urbanairship/json/JsonPredicate;", "getVersionPredicate", "()Lcom/urbanairship/json/JsonPredicate;", "versionPredicate", "getPermissionsPredicate", "permissionsPredicate", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "getMissBehavior", "()Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "missBehavior", "Lcom/urbanairship/audience/DeviceTagSelector;", "Lcom/urbanairship/audience/DeviceTagSelector;", "getTagSelector", "()Lcom/urbanairship/audience/DeviceTagSelector;", "setTagSelector", "(Lcom/urbanairship/audience/DeviceTagSelector;)V", "tagSelector", "Ljava/util/List;", "getLanguageTags", "()Ljava/util/List;", "getTestDevices", "testDevices", "Lcom/urbanairship/audience/AudienceHashSelector;", "Lcom/urbanairship/audience/AudienceHashSelector;", "getHashSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceHashSelector;", "hashSelector", "getDeviceTypes$urbanairship_core_release", "deviceTypes", "Lcom/urbanairship/audience/AudienceSelector$Builder;", "builder", "<init>", "(Lcom/urbanairship/audience/AudienceSelector$Builder;)V", "Companion", "Builder", "MissBehavior", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AudienceSelector implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f36617a;

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f36618b;

    /* renamed from: c  reason: collision with root package name */
    private final Boolean f36619c;

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f36620d;

    /* renamed from: e  reason: collision with root package name */
    private final JsonPredicate f36621e;

    /* renamed from: f  reason: collision with root package name */
    private final JsonPredicate f36622f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final MissBehavior f36623g;

    /* renamed from: h  reason: collision with root package name */
    private DeviceTagSelector f36624h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f36625i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final List<String> f36626j;

    /* renamed from: k  reason: collision with root package name */
    private final AudienceHashSelector f36627k;

    /* renamed from: l  reason: collision with root package name */
    private final List<String> f36628l;

    @Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b.\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\bc\u0010dJ\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010#\u001a\u00020\u00002\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!J\u0006\u0010%\u001a\u00020$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00103\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b0\u0010'\u001a\u0004\b1\u0010)\"\u0004\b2\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R \u0010<\u001a\b\u0012\u0004\u0012\u00020\u0005078\u0000X\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010?\u001a\b\u0012\u0004\u0012\u00020\u0005078\u0000X\u0004¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\"\u0010\u001f\u001a\u00020\u001e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010L\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010P\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bM\u0010G\u001a\u0004\bN\u0010I\"\u0004\bO\u0010KR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010]\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b^\u00109\u001a\u0004\b_\u0010;\"\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$Builder;", "", "", "newUser", "setNewUser", "", "hash", "addTestDevice", "Lcom/urbanairship/audience/AudienceHashSelector;", "selector", "setAudienceHashSelector$urbanairship_core_release", "(Lcom/urbanairship/audience/AudienceHashSelector;)Lcom/urbanairship/audience/AudienceSelector$Builder;", "setAudienceHashSelector", "optIn", "setLocationOptIn", "requiresAnalytics", "setRequiresAnalytics", "setNotificationsOptIn", "languageTag", "addLanguageTag", "Lcom/urbanairship/json/JsonPredicate;", "predicate", "setVersionPredicate", "setPermissionsPredicate", "Lcom/urbanairship/json/ValueMatcher;", "valueMatcher", "setVersionMatcher", "Lcom/urbanairship/audience/DeviceTagSelector;", "tagSelector", "setTagSelector", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "missBehavior", "setMissBehavior", "", "types", "setDeviceTypes", "Lcom/urbanairship/audience/AudienceSelector;", "build", "a", "Ljava/lang/Boolean;", "getNewUser$urbanairship_core_release", "()Ljava/lang/Boolean;", "setNewUser$urbanairship_core_release", "(Ljava/lang/Boolean;)V", "b", "getNotificationsOptIn$urbanairship_core_release", "setNotificationsOptIn$urbanairship_core_release", "notificationsOptIn", "c", "getLocationOptIn$urbanairship_core_release", "setLocationOptIn$urbanairship_core_release", "locationOptIn", "d", "getRequiresAnalytics$urbanairship_core_release", "setRequiresAnalytics$urbanairship_core_release", "", "e", "Ljava/util/List;", "getLanguageTags$urbanairship_core_release", "()Ljava/util/List;", "languageTags", "f", "getTestDevices$urbanairship_core_release", "testDevices", "g", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "getMissBehavior$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "setMissBehavior$urbanairship_core_release", "(Lcom/urbanairship/audience/AudienceSelector$MissBehavior;)V", "h", "Lcom/urbanairship/json/JsonPredicate;", "getVersionPredicate$urbanairship_core_release", "()Lcom/urbanairship/json/JsonPredicate;", "setVersionPredicate$urbanairship_core_release", "(Lcom/urbanairship/json/JsonPredicate;)V", "versionPredicate", "i", "getPermissionsPredicate$urbanairship_core_release", "setPermissionsPredicate$urbanairship_core_release", "permissionsPredicate", "j", "Lcom/urbanairship/audience/DeviceTagSelector;", "getTagSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/DeviceTagSelector;", "setTagSelector$urbanairship_core_release", "(Lcom/urbanairship/audience/DeviceTagSelector;)V", "k", "Lcom/urbanairship/audience/AudienceHashSelector;", "getHashSelector$urbanairship_core_release", "()Lcom/urbanairship/audience/AudienceHashSelector;", "setHashSelector$urbanairship_core_release", "(Lcom/urbanairship/audience/AudienceHashSelector;)V", "hashSelector", "l", "getDeviceTypes$urbanairship_core_release", "setDeviceTypes$urbanairship_core_release", "(Ljava/util/List;)V", "deviceTypes", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f36629a;

        /* renamed from: b  reason: collision with root package name */
        private Boolean f36630b;

        /* renamed from: c  reason: collision with root package name */
        private Boolean f36631c;

        /* renamed from: d  reason: collision with root package name */
        private Boolean f36632d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final List<String> f36633e = new ArrayList();
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f36634f = new ArrayList();
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private MissBehavior f36635g = MissBehavior.PENALIZE;

        /* renamed from: h  reason: collision with root package name */
        private JsonPredicate f36636h;

        /* renamed from: i  reason: collision with root package name */
        private JsonPredicate f36637i;

        /* renamed from: j  reason: collision with root package name */
        private DeviceTagSelector f36638j;

        /* renamed from: k  reason: collision with root package name */
        private AudienceHashSelector f36639k;

        /* renamed from: l  reason: collision with root package name */
        private List<String> f36640l;

        @NotNull
        public final Builder addLanguageTag(@NotNull String str) {
            this.f36633e.add(str);
            return this;
        }

        @NotNull
        public final Builder addTestDevice(@NotNull String str) {
            this.f36634f.add(str);
            return this;
        }

        @NotNull
        public final AudienceSelector build() {
            return new AudienceSelector(this, (DefaultConstructorMarker) null);
        }

        public final List<String> getDeviceTypes$urbanairship_core_release() {
            return this.f36640l;
        }

        public final AudienceHashSelector getHashSelector$urbanairship_core_release() {
            return this.f36639k;
        }

        @NotNull
        public final List<String> getLanguageTags$urbanairship_core_release() {
            return this.f36633e;
        }

        public final Boolean getLocationOptIn$urbanairship_core_release() {
            return this.f36631c;
        }

        @NotNull
        public final MissBehavior getMissBehavior$urbanairship_core_release() {
            return this.f36635g;
        }

        public final Boolean getNewUser$urbanairship_core_release() {
            return this.f36629a;
        }

        public final Boolean getNotificationsOptIn$urbanairship_core_release() {
            return this.f36630b;
        }

        public final JsonPredicate getPermissionsPredicate$urbanairship_core_release() {
            return this.f36637i;
        }

        public final Boolean getRequiresAnalytics$urbanairship_core_release() {
            return this.f36632d;
        }

        public final DeviceTagSelector getTagSelector$urbanairship_core_release() {
            return this.f36638j;
        }

        @NotNull
        public final List<String> getTestDevices$urbanairship_core_release() {
            return this.f36634f;
        }

        public final JsonPredicate getVersionPredicate$urbanairship_core_release() {
            return this.f36636h;
        }

        @NotNull
        public final Builder setAudienceHashSelector$urbanairship_core_release(@NotNull AudienceHashSelector audienceHashSelector) {
            this.f36639k = audienceHashSelector;
            return this;
        }

        @NotNull
        public final Builder setDeviceTypes(List<String> list) {
            this.f36640l = list;
            return this;
        }

        public final void setDeviceTypes$urbanairship_core_release(List<String> list) {
            this.f36640l = list;
        }

        public final void setHashSelector$urbanairship_core_release(AudienceHashSelector audienceHashSelector) {
            this.f36639k = audienceHashSelector;
        }

        @NotNull
        public final Builder setLocationOptIn(boolean z10) {
            this.f36631c = Boolean.valueOf(z10);
            return this;
        }

        public final void setLocationOptIn$urbanairship_core_release(Boolean bool) {
            this.f36631c = bool;
        }

        @NotNull
        public final Builder setMissBehavior(@NotNull MissBehavior missBehavior) {
            this.f36635g = missBehavior;
            return this;
        }

        public final void setMissBehavior$urbanairship_core_release(@NotNull MissBehavior missBehavior) {
            this.f36635g = missBehavior;
        }

        @NotNull
        public final Builder setNewUser(boolean z10) {
            this.f36629a = Boolean.valueOf(z10);
            return this;
        }

        public final void setNewUser$urbanairship_core_release(Boolean bool) {
            this.f36629a = bool;
        }

        @NotNull
        public final Builder setNotificationsOptIn(boolean z10) {
            this.f36630b = Boolean.valueOf(z10);
            return this;
        }

        public final void setNotificationsOptIn$urbanairship_core_release(Boolean bool) {
            this.f36630b = bool;
        }

        @NotNull
        public final Builder setPermissionsPredicate(@NotNull JsonPredicate jsonPredicate) {
            this.f36637i = jsonPredicate;
            return this;
        }

        public final void setPermissionsPredicate$urbanairship_core_release(JsonPredicate jsonPredicate) {
            this.f36637i = jsonPredicate;
        }

        @NotNull
        public final Builder setRequiresAnalytics(boolean z10) {
            this.f36632d = Boolean.valueOf(z10);
            return this;
        }

        public final void setRequiresAnalytics$urbanairship_core_release(Boolean bool) {
            this.f36632d = bool;
        }

        @NotNull
        public final Builder setTagSelector(DeviceTagSelector deviceTagSelector) {
            this.f36638j = deviceTagSelector;
            return this;
        }

        public final void setTagSelector$urbanairship_core_release(DeviceTagSelector deviceTagSelector) {
            this.f36638j = deviceTagSelector;
        }

        @NotNull
        public final Builder setVersionMatcher(ValueMatcher valueMatcher) {
            JsonPredicate jsonPredicate;
            if (valueMatcher == null) {
                jsonPredicate = null;
            } else {
                jsonPredicate = VersionUtils.createVersionPredicate(valueMatcher);
            }
            return setVersionPredicate(jsonPredicate);
        }

        @NotNull
        public final Builder setVersionPredicate(JsonPredicate jsonPredicate) {
            this.f36636h = jsonPredicate;
            return this;
        }

        public final void setVersionPredicate$urbanairship_core_release(JsonPredicate jsonPredicate) {
            this.f36636h = jsonPredicate;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$Companion;", "", "()V", "APP_VERSION_KEY", "", "DEVICE_TYPES_KEY", "HASH_KEY", "LOCALE_KEY", "LOCATION_OPT_IN_KEY", "MISS_BEHAVIOR_KEY", "NEW_USER_KEY", "NOTIFICATION_OPT_IN_KEY", "PERMISSIONS_KEY", "REQUIRES_ANALYTICS_KEY", "TAGS_KEY", "TEST_DEVICES_KEY", "fromJson", "Lcom/urbanairship/audience/AudienceSelector;", "value", "Lcom/urbanairship/json/JsonValue;", "newBuilder", "Lcom/urbanairship/audience/AudienceSelector$Builder;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AudienceSelector fromJson(@NotNull JsonValue jsonValue) throws JsonException {
            JsonMap optMap = jsonValue.optMap();
            Builder newBuilder = newBuilder();
            if (optMap.containsKey("new_user")) {
                if (optMap.opt("new_user").isBoolean()) {
                    newBuilder.setNewUser(optMap.opt("new_user").getBoolean(false));
                } else {
                    throw new JsonException("new_user must be a boolean: " + optMap.get("new_user"));
                }
            }
            if (optMap.containsKey("notification_opt_in")) {
                if (optMap.opt("notification_opt_in").isBoolean()) {
                    newBuilder.setNotificationsOptIn(optMap.opt("notification_opt_in").getBoolean(false));
                } else {
                    throw new JsonException("notification_opt_in must be a boolean: " + optMap.get("notification_opt_in"));
                }
            }
            if (optMap.containsKey("location_opt_in")) {
                if (optMap.opt("location_opt_in").isBoolean()) {
                    newBuilder.setLocationOptIn(optMap.opt("location_opt_in").getBoolean(false));
                } else {
                    throw new JsonException("location_opt_in must be a boolean: " + optMap.get("location_opt_in"));
                }
            }
            if (optMap.containsKey("requires_analytics")) {
                if (optMap.opt("requires_analytics").isBoolean()) {
                    newBuilder.setRequiresAnalytics(optMap.opt("requires_analytics").getBoolean(false));
                } else {
                    throw new JsonException("requires_analytics must be a boolean: " + optMap.get("requires_analytics"));
                }
            }
            if (optMap.containsKey("locale")) {
                if (optMap.opt("locale").isJsonList()) {
                    Iterator<JsonValue> it = optMap.opt("locale").optList().iterator();
                    while (it.hasNext()) {
                        JsonValue next = it.next();
                        String string = next.getString();
                        if (string != null) {
                            newBuilder.addLanguageTag(string);
                        } else {
                            throw new JsonException("Invalid locale: " + next);
                        }
                    }
                } else {
                    throw new JsonException("locales must be an array: " + optMap.get("locale"));
                }
            }
            if (optMap.containsKey("app_version")) {
                newBuilder.setVersionPredicate(JsonPredicate.parse(optMap.get("app_version")));
            }
            if (optMap.containsKey("permissions")) {
                newBuilder.setPermissionsPredicate(JsonPredicate.parse(optMap.get("permissions")));
            }
            if (optMap.containsKey(FetchDeviceInfoAction.TAGS_KEY)) {
                newBuilder.setTagSelector(DeviceTagSelector.Companion.fromJson(optMap.opt(FetchDeviceInfoAction.TAGS_KEY)));
            }
            if (optMap.containsKey("test_devices")) {
                if (optMap.opt("test_devices").isJsonList()) {
                    Iterator<JsonValue> it2 = optMap.opt("test_devices").optList().iterator();
                    while (it2.hasNext()) {
                        JsonValue next2 = it2.next();
                        if (next2.isString()) {
                            newBuilder.addTestDevice(next2.getString());
                        } else {
                            throw new JsonException("Invalid test device: " + next2);
                        }
                    }
                } else {
                    throw new JsonException("test devices must be an array: " + optMap.get("locale"));
                }
            }
            if (optMap.containsKey("miss_behavior")) {
                if (optMap.opt("miss_behavior").isString()) {
                    MissBehavior parse = MissBehavior.Companion.parse(optMap.opt("miss_behavior").optString());
                    if (parse != null) {
                        newBuilder.setMissBehavior(parse);
                    } else {
                        throw new JsonException("Invalid miss behavior: " + optMap.opt("miss_behavior"));
                    }
                } else {
                    throw new JsonException("miss_behavior must be a string: " + optMap.get("miss_behavior"));
                }
            }
            if (optMap.containsKey("hash")) {
                if (optMap.opt("hash").isJsonMap()) {
                    AudienceHashSelector fromJson$urbanairship_core_release = AudienceHashSelector.Companion.fromJson$urbanairship_core_release(optMap.opt("hash").optMap());
                    if (fromJson$urbanairship_core_release != null) {
                        newBuilder.setAudienceHashSelector$urbanairship_core_release(fromJson$urbanairship_core_release);
                    } else {
                        throw new JsonException("failed to parse audience hash from: " + optMap.get("hash"));
                    }
                } else {
                    throw new JsonException("hash must be a json map: " + optMap.get("hash"));
                }
            }
            if (optMap.containsKey("device_types")) {
                if (optMap.opt("device_types").isJsonList()) {
                    JsonList<JsonValue> optList = optMap.opt("device_types").optList();
                    ArrayList arrayList = new ArrayList(s.u(optList, 10));
                    for (JsonValue requireString : optList) {
                        arrayList.add(requireString.requireString());
                    }
                    newBuilder.setDeviceTypes$urbanairship_core_release(arrayList);
                } else {
                    throw new JsonException("device types must be a json list: " + optMap.get("device_types"));
                }
            }
            return newBuilder.build();
        }

        @NotNull
        public final Builder newBuilder() {
            return new Builder();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CANCEL", "SKIP", "PENALIZE", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum MissBehavior {
        CANCEL(mpsrvConstants.PYRBEButtonNameCancel),
        SKIP("skip"),
        PENALIZE("penalize");
        
        @NotNull
        public static final Companion Companion = null;
        @NotNull
        private final String value;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/audience/AudienceSelector$MissBehavior$Companion;", "", "()V", "parse", "Lcom/urbanairship/audience/AudienceSelector$MissBehavior;", "input", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MissBehavior parse(@NotNull String str) {
                for (MissBehavior missBehavior : MissBehavior.values()) {
                    if (Intrinsics.a(missBehavior.getValue(), str)) {
                        return missBehavior;
                    }
                }
                return null;
            }
        }

        static {
            Companion = new Companion((DefaultConstructorMarker) null);
        }

        private MissBehavior(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.audience.AudienceSelector", f = "AudienceSelector.kt", l = {653}, m = "checkHash")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f36641q;

        /* renamed from: r  reason: collision with root package name */
        Object f36642r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36643s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ AudienceSelector f36644t;

        /* renamed from: u  reason: collision with root package name */
        int f36645u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(AudienceSelector audienceSelector, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f36644t = audienceSelector;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36643s = obj;
            this.f36645u |= Integer.MIN_VALUE;
            return this.f36644t.c((DeviceInfoProvider) null, (String) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.audience.AudienceSelector", f = "AudienceSelector.kt", l = {534, 539}, m = "evaluate")
    static final class b extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f36646q;

        /* renamed from: r  reason: collision with root package name */
        Object f36647r;

        /* renamed from: s  reason: collision with root package name */
        Object f36648s;

        /* renamed from: t  reason: collision with root package name */
        long f36649t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f36650u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ AudienceSelector f36651v;

        /* renamed from: w  reason: collision with root package name */
        int f36652w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(AudienceSelector audienceSelector, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36651v = audienceSelector;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36650u = obj;
            this.f36652w |= Integer.MIN_VALUE;
            return this.f36651v.evaluate((Context) null, 0, (DeviceInfoProvider) null, (String) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.audience.AudienceSelector$evaluateAsPendingResult$1", f = "AudienceSelector.kt", l = {514}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f36653q;

        /* renamed from: r  reason: collision with root package name */
        int f36654r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PendingResult<Boolean> f36655s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ AudienceSelector f36656t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Context f36657u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ long f36658v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProvider f36659w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ String f36660x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(PendingResult<Boolean> pendingResult, AudienceSelector audienceSelector, Context context, long j10, DeviceInfoProvider deviceInfoProvider, String str, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f36655s = pendingResult;
            this.f36656t = audienceSelector;
            this.f36657u = context;
            this.f36658v = j10;
            this.f36659w = deviceInfoProvider;
            this.f36660x = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f36655s, this.f36656t, this.f36657u, this.f36658v, this.f36659w, this.f36660x, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            PendingResult<Boolean> pendingResult;
            Object f10 = d.f();
            int i10 = this.f36654r;
            if (i10 == 0) {
                u.b(obj);
                PendingResult<Boolean> pendingResult2 = this.f36655s;
                AudienceSelector audienceSelector = this.f36656t;
                Context context = this.f36657u;
                long j10 = this.f36658v;
                DeviceInfoProvider deviceInfoProvider = this.f36659w;
                String str = this.f36660x;
                this.f36653q = pendingResult2;
                this.f36654r = 1;
                Object evaluate = audienceSelector.evaluate(context, j10, deviceInfoProvider, str, this);
                if (evaluate == f10) {
                    return f10;
                }
                pendingResult = pendingResult2;
                obj = evaluate;
            } else if (i10 == 1) {
                pendingResult = (PendingResult) this.f36653q;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pendingResult.setResult(obj);
            return Unit.f39065a;
        }
    }

    private AudienceSelector(Builder builder) {
        this.f36617a = builder.getNewUser$urbanairship_core_release();
        this.f36618b = builder.getNotificationsOptIn$urbanairship_core_release();
        this.f36619c = builder.getLocationOptIn$urbanairship_core_release();
        this.f36620d = builder.getRequiresAnalytics$urbanairship_core_release();
        this.f36625i = builder.getLanguageTags$urbanairship_core_release();
        this.f36621e = builder.getVersionPredicate$urbanairship_core_release();
        this.f36626j = builder.getTestDevices$urbanairship_core_release();
        this.f36623g = builder.getMissBehavior$urbanairship_core_release();
        this.f36622f = builder.getPermissionsPredicate$urbanairship_core_release();
        this.f36624h = builder.getTagSelector$urbanairship_core_release();
        this.f36627k = builder.getHashSelector$urbanairship_core_release();
        this.f36628l = builder.getDeviceTypes$urbanairship_core_release();
    }

    public /* synthetic */ AudienceSelector(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final boolean a(DeviceInfoProvider deviceInfoProvider) {
        Boolean bool = this.f36620d;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        return deviceInfoProvider.isFeatureEnabled(16);
    }

    private final boolean b(DeviceInfoProvider deviceInfoProvider) {
        List<String> list = this.f36628l;
        if (list != null) {
            return list.contains(deviceInfoProvider.getPlatform());
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(com.urbanairship.audience.DeviceInfoProvider r6, java.lang.String r7, kotlin.coroutines.d<? super java.lang.Boolean> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.urbanairship.audience.AudienceSelector.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.urbanairship.audience.AudienceSelector$a r0 = (com.urbanairship.audience.AudienceSelector.a) r0
            int r1 = r0.f36645u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36645u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.AudienceSelector$a r0 = new com.urbanairship.audience.AudienceSelector$a
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f36643s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36645u
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r6 = r0.f36642r
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.f36641q
            com.urbanairship.audience.AudienceHashSelector r7 = (com.urbanairship.audience.AudienceHashSelector) r7
            sk.u.b(r8)
            goto L_0x0063
        L_0x0031:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0039:
            sk.u.b(r8)
            com.urbanairship.audience.AudienceHashSelector r8 = r5.f36627k
            if (r8 != 0) goto L_0x0045
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r6
        L_0x0045:
            java.lang.String r2 = r6.getChannelId()
            if (r2 != 0) goto L_0x0051
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r6
        L_0x0051:
            if (r7 != 0) goto L_0x0069
            r0.f36641q = r8
            r0.f36642r = r2
            r0.f36645u = r3
            java.lang.Object r6 = r6.getStableContactId(r0)
            if (r6 != r1) goto L_0x0060
            return r1
        L_0x0060:
            r7 = r8
            r8 = r6
            r6 = r2
        L_0x0063:
            java.lang.String r8 = (java.lang.String) r8
            r2 = r6
            r4 = r8
            r8 = r7
            r7 = r4
        L_0x0069:
            boolean r6 = r8.evaluate$urbanairship_core_release(r2, r7)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.AudienceSelector.c(com.urbanairship.audience.DeviceInfoProvider, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    private final boolean d(Context context, DeviceInfoProvider deviceInfoProvider) {
        if (this.f36625i.isEmpty()) {
            return true;
        }
        Locale f10 = deviceInfoProvider.getUserLocals(context).f((String[]) this.f36625i.toArray(new String[0]));
        if (f10 == null) {
            return false;
        }
        try {
            k c10 = k.c(UAStringUtil.join(l(this.f36625i), ","));
            int h10 = c10.h();
            for (int i10 = 0; i10 < h10; i10++) {
                Locale d10 = c10.d(i10);
                if (Intrinsics.a(f10.getLanguage(), d10.getLanguage())) {
                    if (UAStringUtil.isEmpty(d10.getCountry()) || Intrinsics.a(d10.getCountry(), f10.getCountry())) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            UALog.e("Unable to construct locale list: ", e10);
        }
        return false;
    }

    private final boolean e(Map<Permission, ? extends PermissionStatus> map) {
        boolean z10;
        Boolean bool = this.f36619c;
        if (bool == null) {
            return true;
        }
        boolean booleanValue = bool.booleanValue();
        PermissionStatus permissionStatus = (PermissionStatus) map.get(Permission.LOCATION);
        if (permissionStatus == null) {
            return false;
        }
        if (PermissionStatus.GRANTED == permissionStatus) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 == booleanValue) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ Object evaluate$default(AudienceSelector audienceSelector, Context context, long j10, DeviceInfoProvider deviceInfoProvider, String str, kotlin.coroutines.d dVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        return audienceSelector.evaluate(context, j10, deviceInfoProvider, str, dVar);
    }

    public static /* synthetic */ PendingResult evaluateAsPendingResult$default(AudienceSelector audienceSelector, Context context, long j10, DeviceInfoProvider deviceInfoProvider, String str, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        return audienceSelector.evaluateAsPendingResult(context, j10, deviceInfoProvider, str);
    }

    private final boolean f(DeviceInfoProvider deviceInfoProvider, long j10) {
        boolean z10;
        Boolean bool = this.f36617a;
        if (bool == null) {
            return true;
        }
        boolean booleanValue = bool.booleanValue();
        if (deviceInfoProvider.getAppVersion() >= j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (booleanValue == z10) {
            return true;
        }
        return false;
    }

    private final boolean g(DeviceInfoProvider deviceInfoProvider) {
        Boolean bool = this.f36618b;
        if (bool == null || bool.booleanValue() == deviceInfoProvider.isNotificationsOptedIn()) {
            return true;
        }
        return false;
    }

    private final boolean h(Map<Permission, ? extends PermissionStatus> map) {
        JsonPredicate jsonPredicate = this.f36622f;
        if (jsonPredicate == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            arrayList.add(y.a(((Permission) next.getKey()).getValue(), ((PermissionStatus) next.getValue()).getValue()));
        }
        return jsonPredicate.apply((JsonSerializable) JsonValue.wrap((Object) n0.t(arrayList)));
    }

    private final boolean i(DeviceInfoProvider deviceInfoProvider) {
        DeviceTagSelector deviceTagSelector = this.f36624h;
        if (deviceTagSelector == null) {
            return true;
        }
        if (!deviceInfoProvider.isFeatureEnabled(32)) {
            return false;
        }
        return deviceTagSelector.apply(deviceInfoProvider.getChannelTags());
    }

    private final boolean j(DeviceInfoProvider deviceInfoProvider) {
        if (this.f36626j.isEmpty()) {
            return true;
        }
        byte[] sha256Digest = UAStringUtil.sha256Digest(deviceInfoProvider.getChannelId());
        if (sha256Digest != null && sha256Digest.length >= 16) {
            byte[] copyOf = Arrays.copyOf(sha256Digest, 16);
            for (String base64Decode : this.f36626j) {
                if (Arrays.equals(copyOf, UAStringUtil.base64Decode(base64Decode))) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean k(DeviceInfoProvider deviceInfoProvider) {
        JsonPredicate jsonPredicate = this.f36621e;
        if (jsonPredicate == null) {
            return true;
        }
        return jsonPredicate.apply(VersionUtils.createVersionObject(deviceInfoProvider.getAppVersion()));
    }

    private final Set<String> l(List<String> list) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str = null;
            } else if (r.A(str, "_", false, 2, (Object) null) || r.A(str, "-", false, 2, (Object) null)) {
                str = u.u1(str, 1);
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return z.X0(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(AudienceSelector.class, obj.getClass())) {
            return false;
        }
        AudienceSelector audienceSelector = (AudienceSelector) obj;
        if (!androidx.core.util.c.a(this.f36617a, audienceSelector.f36617a) || !androidx.core.util.c.a(this.f36618b, audienceSelector.f36618b) || !androidx.core.util.c.a(this.f36619c, audienceSelector.f36619c) || !androidx.core.util.c.a(this.f36620d, audienceSelector.f36620d) || !androidx.core.util.c.a(this.f36625i, audienceSelector.f36625i) || !androidx.core.util.c.a(this.f36626j, audienceSelector.f36626j) || !androidx.core.util.c.a(this.f36624h, audienceSelector.f36624h) || !androidx.core.util.c.a(this.f36621e, audienceSelector.f36621e) || !androidx.core.util.c.a(this.f36622f, audienceSelector.f36622f) || !androidx.core.util.c.a(this.f36623g, audienceSelector.f36623g)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v19, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: com.urbanairship.audience.DeviceInfoProvider} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object evaluate(@org.jetbrains.annotations.NotNull android.content.Context r7, long r8, @org.jetbrains.annotations.NotNull com.urbanairship.audience.DeviceInfoProvider r10, java.lang.String r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r12) {
        /*
            r6 = this;
            boolean r0 = r12 instanceof com.urbanairship.audience.AudienceSelector.b
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.urbanairship.audience.AudienceSelector$b r0 = (com.urbanairship.audience.AudienceSelector.b) r0
            int r1 = r0.f36652w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36652w = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.AudienceSelector$b r0 = new com.urbanairship.audience.AudienceSelector$b
            r0.<init>(r6, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f36650u
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36652w
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x004a
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            sk.u.b(r12)
            goto L_0x00df
        L_0x002e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0036:
            long r8 = r0.f36649t
            java.lang.Object r7 = r0.f36648s
            r11 = r7
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r7 = r0.f36647r
            r10 = r7
            com.urbanairship.audience.DeviceInfoProvider r10 = (com.urbanairship.audience.DeviceInfoProvider) r10
            java.lang.Object r7 = r0.f36646q
            com.urbanairship.audience.AudienceSelector r7 = (com.urbanairship.audience.AudienceSelector) r7
            sk.u.b(r12)
            goto L_0x00a1
        L_0x004a:
            sk.u.b(r12)
            boolean r12 = r6.b(r10)
            if (r12 != 0) goto L_0x0058
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x0058:
            boolean r12 = r6.j(r10)
            if (r12 != 0) goto L_0x0063
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x0063:
            boolean r12 = r6.g(r10)
            if (r12 != 0) goto L_0x006e
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x006e:
            boolean r7 = r6.d(r7, r10)
            if (r7 != 0) goto L_0x0079
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x0079:
            boolean r7 = r6.i(r10)
            if (r7 != 0) goto L_0x0084
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x0084:
            boolean r7 = r6.a(r10)
            if (r7 != 0) goto L_0x008f
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x008f:
            r0.f36646q = r6
            r0.f36647r = r10
            r0.f36648s = r11
            r0.f36649t = r8
            r0.f36652w = r4
            java.lang.Object r12 = r10.getPermissionStatuses(r0)
            if (r12 != r1) goto L_0x00a0
            return r1
        L_0x00a0:
            r7 = r6
        L_0x00a1:
            java.util.Map r12 = (java.util.Map) r12
            boolean r2 = r7.h(r12)
            if (r2 != 0) goto L_0x00ae
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x00ae:
            boolean r12 = r7.e(r12)
            if (r12 != 0) goto L_0x00b9
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x00b9:
            boolean r12 = r7.k(r10)
            if (r12 != 0) goto L_0x00c4
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x00c4:
            boolean r8 = r7.f(r10, r8)
            if (r8 != 0) goto L_0x00cf
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x00cf:
            r8 = 0
            r0.f36646q = r8
            r0.f36647r = r8
            r0.f36648s = r8
            r0.f36652w = r3
            java.lang.Object r12 = r7.c(r10, r11, r0)
            if (r12 != r1) goto L_0x00df
            return r1
        L_0x00df:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r7 = r12.booleanValue()
            if (r7 != 0) goto L_0x00ec
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r7
        L_0x00ec:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.AudienceSelector.evaluate(android.content.Context, long, com.urbanairship.audience.DeviceInfoProvider, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public final PendingResult<Boolean> evaluateAsPendingResult(@NotNull Context context, long j10, @NotNull DeviceInfoProvider deviceInfoProvider, String str) {
        m0 a10 = n0.a(AirshipDispatchers.INSTANCE.getIO().plus(v2.b((y1) null, 1, (Object) null)));
        PendingResult<Boolean> pendingResult = new PendingResult<>();
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new c(pendingResult, this, context, j10, deviceInfoProvider, str, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        return pendingResult;
    }

    public final List<String> getDeviceTypes$urbanairship_core_release() {
        return this.f36628l;
    }

    public final AudienceHashSelector getHashSelector$urbanairship_core_release() {
        return this.f36627k;
    }

    @NotNull
    public final List<String> getLanguageTags() {
        return this.f36625i;
    }

    public final Boolean getLocationOptIn() {
        return this.f36619c;
    }

    @NotNull
    public final MissBehavior getMissBehavior() {
        return this.f36623g;
    }

    public final Boolean getNewUser() {
        return this.f36617a;
    }

    public final Boolean getNotificationsOptIn() {
        return this.f36618b;
    }

    public final JsonPredicate getPermissionsPredicate() {
        return this.f36622f;
    }

    public final Boolean getRequiresAnalytics() {
        return this.f36620d;
    }

    public final DeviceTagSelector getTagSelector() {
        return this.f36624h;
    }

    @NotNull
    public final List<String> getTestDevices() {
        return this.f36626j;
    }

    public final JsonPredicate getVersionPredicate() {
        return this.f36621e;
    }

    public int hashCode() {
        return androidx.core.util.c.b(this.f36617a, this.f36618b, this.f36619c, this.f36620d, this.f36625i, this.f36626j, this.f36624h, this.f36621e, this.f36622f, this.f36623g);
    }

    public final void setTagSelector(DeviceTagSelector deviceTagSelector) {
        this.f36624h = deviceTagSelector;
    }

    @NotNull
    public JsonValue toJsonValue() {
        JsonValue jsonValue;
        JsonValue jsonValue2;
        JsonMap.Builder putOpt = JsonMap.newBuilder().putOpt("new_user", this.f36617a).putOpt("notification_opt_in", this.f36618b).putOpt("location_opt_in", this.f36619c).putOpt("requires_analytics", this.f36620d);
        JsonValue jsonValue3 = null;
        if (this.f36625i.isEmpty()) {
            jsonValue = null;
        } else {
            jsonValue = JsonValue.wrapOpt(this.f36625i);
        }
        JsonMap.Builder put = putOpt.put("locale", (JsonSerializable) jsonValue);
        if (this.f36626j.isEmpty()) {
            jsonValue2 = null;
        } else {
            jsonValue2 = JsonValue.wrapOpt(this.f36626j);
        }
        JsonMap.Builder put2 = put.put("test_devices", (JsonSerializable) jsonValue2).put(FetchDeviceInfoAction.TAGS_KEY, (JsonSerializable) this.f36624h);
        AudienceHashSelector audienceHashSelector = this.f36627k;
        if (audienceHashSelector != null) {
            jsonValue3 = audienceHashSelector.toJsonValue();
        }
        return put2.put("hash", (JsonSerializable) jsonValue3).put("app_version", (JsonSerializable) this.f36621e).put("miss_behavior", this.f36623g.getValue()).put("permissions", (JsonSerializable) this.f36622f).putOpt("device_types", this.f36628l).build().toJsonValue();
    }

    @NotNull
    public String toString() {
        return "AudienceSelector{newUser=" + this.f36617a + ", notificationsOptIn=" + this.f36618b + ", locationOptIn=" + this.f36619c + ", requiresAnalytics=" + this.f36620d + ", languageTags=" + this.f36625i + ", testDevices=" + this.f36626j + ", tagSelector=" + this.f36624h + ", audienceHash=" + this.f36627k + ", versionPredicate=" + this.f36621e + ", permissionsPredicate=" + this.f36622f + ", missBehavior='" + this.f36623g + "'}";
    }
}
