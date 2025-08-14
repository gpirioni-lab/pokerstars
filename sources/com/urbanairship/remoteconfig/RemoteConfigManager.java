package com.urbanairship.remoteconfig;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.remotedata.RemoteData;
import com.urbanairship.remotedata.RemoteDataPayload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import ln.j0;
import ln.m0;
import ln.o0;
import ln.v2;
import ln.y1;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 72\u00020\u0001:\u00018BC\b\u0001\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105B1\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b4\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0012J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0012J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0012J\u0016\u0010\r\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0012J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0012X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0012X\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010)\u001a\u00020'8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0012@\u0012X\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00069"}, d2 = {"Lcom/urbanairship/remoteconfig/RemoteConfigManager;", "Lcom/urbanairship/AirshipComponent;", "", "k", "Lcom/urbanairship/json/JsonMap;", "config", "i", "Lcom/urbanairship/json/JsonValue;", "value", "j", "", "Lcom/urbanairship/remoteconfig/DisableInfo;", "disableInfos", "g", "Lcom/urbanairship/remoteconfig/RemoteAirshipConfigListener;", "listener", "addRemoteAirshipConfigListener", "tearDown", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "e", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/PrivacyManager;", "f", "Lcom/urbanairship/PrivacyManager;", "privacyManager", "Lcom/urbanairship/remotedata/RemoteData;", "Lcom/urbanairship/remotedata/RemoteData;", "remoteData", "Lcom/urbanairship/remoteconfig/a;", "h", "Lcom/urbanairship/remoteconfig/a;", "moduleAdapter", "Lln/m0;", "Lln/m0;", "scope", "", "Ljava/util/Collection;", "listeners", "Lcom/urbanairship/PrivacyManager$Listener;", "Lcom/urbanairship/PrivacyManager$Listener;", "privacyManagerListener", "Lln/y1;", "l", "Lln/y1;", "subscription", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "dataStore", "Lln/j0;", "dispatcher", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/remotedata/RemoteData;Lcom/urbanairship/remoteconfig/a;Lln/j0;)V", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/remotedata/RemoteData;)V", "m", "a", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class RemoteConfigManager extends AirshipComponent {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final a f37821m = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final AirshipRuntimeConfig f37822e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final PrivacyManager f37823f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final RemoteData f37824g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f37825h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final m0 f37826i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Collection<RemoteAirshipConfigListener> f37827j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final PrivacyManager.Listener f37828k;

    /* renamed from: l  reason: collision with root package name */
    private y1 f37829l;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/urbanairship/remoteconfig/RemoteConfigManager$a;", "", "", "AIRSHIP_CONFIG_KEY", "Ljava/lang/String;", "CONFIG_TYPE_AMAZON", "CONFIG_TYPE_ANDROID", "CONFIG_TYPE_COMMON", "DISABLE_INFO_KEY", "FETCH_CONTACT_REMOTE_DATA_KEY", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.remoteconfig.RemoteConfigManager$updateSubscription$1", f = "RemoteConfigManager.kt", l = {71}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37830q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteConfigManager f37831r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37832s;

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "payloads", "", "b", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        static final class a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RemoteConfigManager f37833a;

            a(RemoteConfigManager remoteConfigManager) {
                this.f37833a = remoteConfigManager;
            }

            /* renamed from: b */
            public final Object emit(@NotNull List<RemoteDataPayload> list, @NotNull d<? super Unit> dVar) {
                JsonMap.Builder newBuilder = JsonMap.newBuilder();
                for (RemoteDataPayload component3 : list) {
                    newBuilder.putAll(component3.component3());
                }
                try {
                    this.f37833a.i(newBuilder.build());
                } catch (Exception e10) {
                    UALog.e(e10, "Failed to process remote data", new Object[0]);
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(RemoteConfigManager remoteConfigManager, String str, d<? super b> dVar) {
            super(2, dVar);
            this.f37831r = remoteConfigManager;
            this.f37832s = str;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f37831r, this.f37832s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37830q;
            if (i10 == 0) {
                u.b(obj);
                on.f<List<RemoteDataPayload>> payloadFlow = this.f37831r.f37824g.payloadFlow((List<String>) r.m("app_config", this.f37832s));
                a aVar = new a(this.f37831r);
                this.f37830q = 1;
                if (payloadFlow.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteConfigManager(Context context, PreferenceDataStore preferenceDataStore, AirshipRuntimeConfig airshipRuntimeConfig, PrivacyManager privacyManager, RemoteData remoteData, a aVar, j0 j0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, remoteData, aVar, (i10 & 64) != 0 ? AirshipDispatchers.INSTANCE.newSerialDispatcher() : j0Var);
    }

    private void g(List<? extends DisableInfo> list) {
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>(b.f37835a);
        long j10 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
        for (DisableInfo disableInfo : list) {
            hashSet.addAll(disableInfo.c());
            hashSet2.removeAll(disableInfo.c());
            j10 = m.e(j10, disableInfo.d());
        }
        for (String e10 : hashSet) {
            this.f37825h.e(e10, false);
        }
        for (String e11 : hashSet2) {
            this.f37825h.e(e11, true);
        }
        this.f37824g.setForegroundRefreshInterval(j10);
    }

    /* access modifiers changed from: private */
    public static final void h(RemoteConfigManager remoteConfigManager) {
        remoteConfigManager.k();
    }

    /* access modifiers changed from: private */
    public void i(JsonMap jsonMap) {
        boolean z10;
        Boolean bool;
        Boolean bool2;
        Class<Boolean> cls = Boolean.class;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        JsonValue jsonValue = JsonValue.NULL;
        Iterator<String> it = jsonMap.keySet().iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            JsonValue opt = jsonMap.opt(next);
            if (Intrinsics.a("airship_config", next)) {
                jsonValue = opt;
            } else if (Intrinsics.a("disable_features", next)) {
                Iterator<JsonValue> it2 = opt.optList().iterator();
                while (it2.hasNext()) {
                    try {
                        arrayList.add(DisableInfo.b(it2.next()));
                    } catch (JsonException e10) {
                        UALog.e(e10, "Failed to parse remote config: %s", jsonMap);
                    }
                }
            } else if (!Intrinsics.a("fetch_contact_remote_data", next)) {
                hashMap.put(next, opt);
            }
        }
        j(jsonValue);
        g(DisableInfo.a(arrayList, UAirship.getVersion(), UAirship.getAppVersion()));
        HashSet hashSet = new HashSet(b.f37835a);
        hashSet.addAll(hashMap.keySet());
        Iterator it3 = hashSet.iterator();
        while (true) {
            bool = null;
            if (!it3.hasNext()) {
                break;
            }
            String str = (String) it3.next();
            JsonValue jsonValue2 = (JsonValue) hashMap.get(str);
            if (jsonValue2 == null) {
                this.f37825h.d(str, (JsonMap) null);
            } else {
                this.f37825h.d(str, jsonValue2.optMap());
            }
        }
        JsonValue jsonValue3 = jsonMap.get("fetch_contact_remote_data");
        if (jsonValue3 != null) {
            kotlin.reflect.d b10 = n0.b(cls);
            if (Intrinsics.a(b10, n0.b(String.class))) {
                String optString = jsonValue3.optString();
                if (optString != null) {
                    bool2 = (Boolean) optString;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                bool2 = Boolean.valueOf(jsonValue3.getBoolean(false));
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                bool2 = (Boolean) Long.valueOf(jsonValue3.getLong(0));
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                bool2 = (Boolean) Double.valueOf(jsonValue3.getDouble(0.0d));
            } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
                bool2 = (Boolean) Integer.valueOf(jsonValue3.getInt(0));
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                JsonList optList = jsonValue3.optList();
                if (optList != null) {
                    bool2 = (Boolean) optList;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                JsonMap optMap = jsonValue3.optMap();
                if (optMap != null) {
                    bool2 = (Boolean) optMap;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                JsonValue jsonValue4 = jsonValue3.toJsonValue();
                if (jsonValue4 != null) {
                    bool2 = (Boolean) jsonValue4;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else {
                throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + "fetch_contact_remote_data" + '\'');
            }
            bool = bool2;
        }
        if (bool != null) {
            z10 = bool.booleanValue();
        }
        this.f37824g.setContactSourceEnabled$urbanairship_core_release(z10);
    }

    private void j(JsonValue jsonValue) {
        RemoteAirshipConfig fromJson = RemoteAirshipConfig.Companion.fromJson(jsonValue);
        for (RemoteAirshipConfigListener onRemoteConfigUpdated : this.f37827j) {
            onRemoteConfigUpdated.onRemoteConfigUpdated(fromJson);
        }
    }

    private void k() {
        String str;
        if (this.f37823f.isAnyFeatureEnabled()) {
            y1 y1Var = this.f37829l;
            boolean z10 = false;
            if (y1Var != null && y1Var.isActive()) {
                z10 = true;
            }
            if (!z10) {
                if (this.f37822e.getPlatform() == 1) {
                    str = "app_config:amazon";
                } else {
                    str = "app_config:android";
                }
                this.f37829l = k.d(this.f37826i, (CoroutineContext) null, (o0) null, new b(this, str, (d<? super b>) null), 3, (Object) null);
                return;
            }
            return;
        }
        y1 y1Var2 = this.f37829l;
        if (y1Var2 != null) {
            y1.a.a(y1Var2, (CancellationException) null, 1, (Object) null);
        }
    }

    public void addRemoteAirshipConfigListener(@NotNull RemoteAirshipConfigListener remoteAirshipConfigListener) {
        this.f37827j.add(remoteAirshipConfigListener);
    }

    /* access modifiers changed from: protected */
    public void tearDown() {
        super.tearDown();
        y1 y1Var = this.f37829l;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f37823f.removeListener(this.f37828k);
    }

    @VisibleForTesting
    public RemoteConfigManager(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull PrivacyManager privacyManager, @NotNull RemoteData remoteData, @NotNull a aVar, @NotNull j0 j0Var) {
        super(context, preferenceDataStore);
        this.f37822e = airshipRuntimeConfig;
        this.f37823f = privacyManager;
        this.f37824g = remoteData;
        this.f37825h = aVar;
        this.f37826i = ln.n0.a(j0Var.plus(v2.b((y1) null, 1, (Object) null)));
        this.f37827j = new CopyOnWriteArraySet();
        wi.a aVar2 = new wi.a(this);
        this.f37828k = aVar2;
        k();
        privacyManager.addListener(aVar2);
    }

    public RemoteConfigManager(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull PrivacyManager privacyManager, @NotNull RemoteData remoteData) {
        this(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, remoteData, new a(), (j0) null, 64, (DefaultConstructorMarker) null);
    }
}
