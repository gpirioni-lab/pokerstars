package com.urbanairship.remotedata;

import com.google.android.gms.common.util.VisibleForTesting;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.http.RequestResult;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.remotedata.RemoteDataApiClient;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b \u0018\u00002\u00020\u0001:\u0002\u0014IB)\u0012\u0006\u0010+\u001a\u00020%\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\b\b\u0002\u00105\u001a\u00020\n¢\u0006\u0004\bG\u0010HJ5\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0014\u001a\u00020\u0013H\u0004J\u0016\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH'J3\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016H§@ø\u0001\u0000¢\u0006\u0004\b \u0010!J+\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u001bR\"\u0010+\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u00108\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R(\u0010B\u001a\u0004\u0018\u00010\u00022\b\u0010?\u001a\u0004\u0018\u00010\u00028B@BX\u000e¢\u0006\f\u001a\u0004\b-\u0010@\"\u0004\b1\u0010AR$\u0010C\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F\u0002\u0004\n\u0002\b\u0019¨\u0006J"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataProvider;", "", "Lcom/urbanairship/remotedata/RemoteDataProvider$a;", "refreshState", "", "changeToken", "Ljava/util/Locale;", "locale", "", "randomValue", "", "d", "(Lcom/urbanairship/remotedata/RemoteDataProvider$a;Ljava/lang/String;Ljava/util/Locale;ILkotlin/coroutines/d;)Ljava/lang/Object;", "", "type", "", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "payloads", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "a", "isCurrent", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "notifyOutdated", "Lcom/urbanairship/remotedata/RemoteDataProvider$RefreshResult;", "refresh", "(Ljava/lang/String;Ljava/util/Locale;ILkotlin/coroutines/d;)Ljava/lang/Object;", "isRemoteDataInfoUpToDate", "lastRemoteDataInfo", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "fetchRemoteData", "(Ljava/util/Locale;ILcom/urbanairship/remotedata/RemoteDataInfo;Lkotlin/coroutines/d;)Ljava/lang/Object;", "token", "Lcom/urbanairship/remotedata/RemoteData$Status;", "status", "Lcom/urbanairship/remotedata/RemoteDataSource;", "Lcom/urbanairship/remotedata/RemoteDataSource;", "getSource", "()Lcom/urbanairship/remotedata/RemoteDataSource;", "setSource", "(Lcom/urbanairship/remotedata/RemoteDataSource;)V", "source", "Lcom/urbanairship/remotedata/RemoteDataStore;", "b", "Lcom/urbanairship/remotedata/RemoteDataStore;", "remoteDataStore", "Lcom/urbanairship/PreferenceDataStore;", "c", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Z", "defaultEnabled", "e", "Ljava/lang/String;", "enabledKey", "f", "lastRefreshStateKey", "Ljava/util/concurrent/locks/ReentrantLock;", "g", "Ljava/util/concurrent/locks/ReentrantLock;", "lastRefreshStateLock", "value", "()Lcom/urbanairship/remotedata/RemoteDataProvider$a;", "(Lcom/urbanairship/remotedata/RemoteDataProvider$a;)V", "lastRefreshState", "isEnabled", "()Z", "setEnabled", "(Z)V", "<init>", "(Lcom/urbanairship/remotedata/RemoteDataSource;Lcom/urbanairship/remotedata/RemoteDataStore;Lcom/urbanairship/PreferenceDataStore;Z)V", "RefreshResult", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class RemoteDataProvider {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private RemoteDataSource f37944a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final RemoteDataStore f37945b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final PreferenceDataStore f37946c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f37947d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f37948e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f37949f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ReentrantLock f37950g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataProvider$RefreshResult;", "", "(Ljava/lang/String;I)V", "SKIPPED", "NEW_DATA", "FAILED", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum RefreshResult {
        SKIPPED,
        NEW_DATA,
        FAILED
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.remotedata.RemoteDataProvider$payloads$2", f = "RemoteDataProvider.kt", l = {}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Set<? extends RemoteDataPayload>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37953q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteDataProvider f37954r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ List<String> f37955s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(RemoteDataProvider remoteDataProvider, List<String> list, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f37954r = remoteDataProvider;
            this.f37955s = list;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f37954r, this.f37955s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Set<RemoteDataPayload>> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37953q == 0) {
                u.b(obj);
                if (this.f37954r.isEnabled()) {
                    return this.f37954r.f37945b.k(this.f37955s);
                }
                return t0.e();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.remotedata.RemoteDataProvider", f = "RemoteDataProvider.kt", l = {95, 106}, m = "refresh")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37956q;

        /* renamed from: r  reason: collision with root package name */
        Object f37957r;

        /* renamed from: s  reason: collision with root package name */
        Object f37958s;

        /* renamed from: t  reason: collision with root package name */
        Object f37959t;

        /* renamed from: u  reason: collision with root package name */
        int f37960u;

        /* renamed from: v  reason: collision with root package name */
        /* synthetic */ Object f37961v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ RemoteDataProvider f37962w;

        /* renamed from: x  reason: collision with root package name */
        int f37963x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(RemoteDataProvider remoteDataProvider, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f37962w = remoteDataProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37961v = obj;
            this.f37963x |= Integer.MIN_VALUE;
            return this.f37962w.refresh((String) null, (Locale) null, 0, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f37964l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Received a 304 without a previous refresh state";
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.remotedata.RemoteDataProvider", f = "RemoteDataProvider.kt", l = {153}, m = "status")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37965q;

        /* renamed from: r  reason: collision with root package name */
        Object f37966r;

        /* renamed from: s  reason: collision with root package name */
        int f37967s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f37968t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ RemoteDataProvider f37969u;

        /* renamed from: v  reason: collision with root package name */
        int f37970v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(RemoteDataProvider remoteDataProvider, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f37969u = remoteDataProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37968t = obj;
            this.f37970v |= Integer.MIN_VALUE;
            return this.f37969u.status((String) null, (Locale) null, 0, this);
        }
    }

    public RemoteDataProvider(@NotNull RemoteDataSource remoteDataSource, @NotNull RemoteDataStore remoteDataStore, @NotNull PreferenceDataStore preferenceDataStore, boolean z10) {
        this.f37944a = remoteDataSource;
        this.f37945b = remoteDataStore;
        this.f37946c = preferenceDataStore;
        this.f37947d = z10;
        this.f37948e = "RemoteDataProvider." + this.f37944a.name() + "_enabled";
        this.f37949f = "RemoteDataProvider." + this.f37944a.name() + "_refresh_state";
        this.f37950g = new ReentrantLock();
    }

    private final a b() {
        a aVar;
        ReentrantLock reentrantLock = this.f37950g;
        reentrantLock.lock();
        try {
            try {
                aVar = new a(this.f37946c.getJsonValue(this.f37949f));
            } catch (JsonException unused) {
                aVar = null;
            }
            return aVar;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void c(a aVar) {
        ReentrantLock reentrantLock = this.f37950g;
        reentrantLock.lock();
        try {
            this.f37946c.put(this.f37949f, (JsonSerializable) aVar);
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public final Object d(a aVar, String str, Locale locale, int i10, kotlin.coroutines.d<? super Boolean> dVar) {
        if (aVar == null) {
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
        if (!Intrinsics.a(aVar.a(), str)) {
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
        return kotlin.coroutines.jvm.internal.b.a(!isRemoteDataInfoUpToDate(aVar.b(), locale, i10));
    }

    /* access modifiers changed from: protected */
    public final void a() {
        c((a) null);
    }

    @VisibleForTesting
    public abstract Object fetchRemoteData(@NotNull Locale locale, int i10, RemoteDataInfo remoteDataInfo, @NotNull kotlin.coroutines.d<? super RequestResult<RemoteDataApiClient.Result>> dVar);

    @NotNull
    public final RemoteDataSource getSource() {
        return this.f37944a;
    }

    public final boolean isCurrent(@NotNull Locale locale, int i10) {
        a b10;
        if (isEnabled() && (b10 = b()) != null) {
            return isRemoteDataInfoUpToDate(b10.b(), locale, i10);
        }
        return false;
    }

    public final boolean isEnabled() {
        return this.f37946c.getBoolean(this.f37948e, this.f37947d);
    }

    @VisibleForTesting
    public abstract boolean isRemoteDataInfoUpToDate(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Locale locale, int i10);

    public final void notifyOutdated(@NotNull RemoteDataInfo remoteDataInfo) {
        RemoteDataInfo remoteDataInfo2;
        ReentrantLock reentrantLock = this.f37950g;
        reentrantLock.lock();
        try {
            a b10 = b();
            if (b10 != null) {
                remoteDataInfo2 = b10.b();
            } else {
                remoteDataInfo2 = null;
            }
            if (Intrinsics.a(remoteDataInfo2, remoteDataInfo)) {
                c((a) null);
            }
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object payloads(@NotNull List<String> list, @NotNull kotlin.coroutines.d<? super Set<RemoteDataPayload>> dVar) {
        return i.g(AirshipDispatchers.INSTANCE.getIO(), new b(this, list, (kotlin.coroutines.d<? super b>) null), dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object refresh(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.util.Locale r18, int r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.remotedata.RemoteDataProvider.RefreshResult> r20) {
        /*
            r16 = this;
            r6 = r16
            r0 = r20
            boolean r1 = r0 instanceof com.urbanairship.remotedata.RemoteDataProvider.c
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.urbanairship.remotedata.RemoteDataProvider$c r1 = (com.urbanairship.remotedata.RemoteDataProvider.c) r1
            int r2 = r1.f37963x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f37963x = r2
            goto L_0x001c
        L_0x0017:
            com.urbanairship.remotedata.RemoteDataProvider$c r1 = new com.urbanairship.remotedata.RemoteDataProvider$c
            r1.<init>(r6, r0)
        L_0x001c:
            r7 = r1
            java.lang.Object r0 = r7.f37961v
            java.lang.Object r8 = vk.d.f()
            int r1 = r7.f37963x
            r9 = 2
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x0062
            if (r1 == r10) goto L_0x0047
            if (r1 != r9) goto L_0x003f
            java.lang.Object r1 = r7.f37958s
            com.urbanairship.remotedata.RemoteDataProvider$a r1 = (com.urbanairship.remotedata.RemoteDataProvider.a) r1
            java.lang.Object r2 = r7.f37957r
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r7.f37956q
            com.urbanairship.remotedata.RemoteDataProvider r3 = (com.urbanairship.remotedata.RemoteDataProvider) r3
            sk.u.b(r0)
            goto L_0x00c7
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0047:
            int r1 = r7.f37960u
            java.lang.Object r2 = r7.f37959t
            com.urbanairship.remotedata.RemoteDataProvider$a r2 = (com.urbanairship.remotedata.RemoteDataProvider.a) r2
            java.lang.Object r3 = r7.f37958s
            java.util.Locale r3 = (java.util.Locale) r3
            java.lang.Object r4 = r7.f37957r
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r7.f37956q
            com.urbanairship.remotedata.RemoteDataProvider r5 = (com.urbanairship.remotedata.RemoteDataProvider) r5
            sk.u.b(r0)
            r15 = r1
            r1 = r2
            r14 = r3
            r13 = r4
            r3 = r5
            goto L_0x00a2
        L_0x0062:
            sk.u.b(r0)
            boolean r0 = r16.isEnabled()
            if (r0 != 0) goto L_0x0079
            com.urbanairship.remotedata.RemoteDataStore r0 = r6.f37945b
            int r0 = r0.i()
            if (r0 <= 0) goto L_0x0076
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.NEW_DATA
            return r0
        L_0x0076:
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.SKIPPED
            return r0
        L_0x0079:
            com.urbanairship.remotedata.RemoteDataProvider$a r12 = r16.b()
            r7.f37956q = r6
            r13 = r17
            r7.f37957r = r13
            r14 = r18
            r7.f37958s = r14
            r7.f37959t = r12
            r15 = r19
            r7.f37960u = r15
            r7.f37963x = r10
            r0 = r16
            r1 = r12
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r7
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5)
            if (r0 != r8) goto L_0x00a0
            return r8
        L_0x00a0:
            r3 = r6
            r1 = r12
        L_0x00a2:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x00ad
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.SKIPPED
            return r0
        L_0x00ad:
            if (r1 == 0) goto L_0x00b4
            com.urbanairship.remotedata.RemoteDataInfo r0 = r1.b()
            goto L_0x00b5
        L_0x00b4:
            r0 = r11
        L_0x00b5:
            r7.f37956q = r3
            r7.f37957r = r13
            r7.f37958s = r1
            r7.f37959t = r11
            r7.f37963x = r9
            java.lang.Object r0 = r3.fetchRemoteData(r14, r15, r0, r7)
            if (r0 != r8) goto L_0x00c6
            return r8
        L_0x00c6:
            r2 = r13
        L_0x00c7:
            com.urbanairship.http.RequestResult r0 = (com.urbanairship.http.RequestResult) r0
            java.lang.Throwable r4 = r0.getException()
            if (r4 == 0) goto L_0x00d2
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.FAILED
            return r0
        L_0x00d2:
            boolean r4 = r0.isSuccessful()
            if (r4 == 0) goto L_0x0107
            java.lang.Object r4 = r0.getValue()
            if (r4 == 0) goto L_0x0107
            com.urbanairship.remotedata.RemoteDataStore r1 = r3.f37945b
            r1.i()
            com.urbanairship.remotedata.RemoteDataStore r1 = r3.f37945b
            java.lang.Object r4 = r0.getValue()
            com.urbanairship.remotedata.RemoteDataApiClient$Result r4 = (com.urbanairship.remotedata.RemoteDataApiClient.Result) r4
            java.util.Set r4 = r4.getPayloads()
            r1.savePayloads(r4)
            com.urbanairship.remotedata.RemoteDataProvider$a r1 = new com.urbanairship.remotedata.RemoteDataProvider$a
            java.lang.Object r0 = r0.getValue()
            com.urbanairship.remotedata.RemoteDataApiClient$Result r0 = (com.urbanairship.remotedata.RemoteDataApiClient.Result) r0
            com.urbanairship.remotedata.RemoteDataInfo r0 = r0.getRemoteDataInfo()
            r1.<init>(r2, r0)
            r3.c(r1)
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.NEW_DATA
            return r0
        L_0x0107:
            java.lang.Integer r0 = r0.getStatus()
            r4 = 304(0x130, float:4.26E-43)
            if (r0 != 0) goto L_0x0110
            goto L_0x012f
        L_0x0110:
            int r0 = r0.intValue()
            if (r0 != r4) goto L_0x012f
            if (r1 != 0) goto L_0x0120
            com.urbanairship.remotedata.RemoteDataProvider$d r0 = com.urbanairship.remotedata.RemoteDataProvider.d.f37964l
            com.urbanairship.UALog.e$default(r11, r0, r10, r11)
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.FAILED
            return r0
        L_0x0120:
            com.urbanairship.remotedata.RemoteDataProvider$a r0 = new com.urbanairship.remotedata.RemoteDataProvider$a
            com.urbanairship.remotedata.RemoteDataInfo r1 = r1.b()
            r0.<init>(r2, r1)
            r3.c(r0)
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.SKIPPED
            return r0
        L_0x012f:
            com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r0 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.FAILED
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteDataProvider.refresh(java.lang.String, java.util.Locale, int, kotlin.coroutines.d):java.lang.Object");
    }

    public final void setEnabled(boolean z10) {
        this.f37946c.put(this.f37948e, z10);
    }

    public final void setSource(@NotNull RemoteDataSource remoteDataSource) {
        this.f37944a = remoteDataSource;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.util.Locale} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object status(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.util.Locale r9, int r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.remotedata.RemoteData.Status> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.urbanairship.remotedata.RemoteDataProvider.e
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.remotedata.RemoteDataProvider$e r0 = (com.urbanairship.remotedata.RemoteDataProvider.e) r0
            int r1 = r0.f37970v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37970v = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.remotedata.RemoteDataProvider$e r0 = new com.urbanairship.remotedata.RemoteDataProvider$e
            r0.<init>(r7, r11)
        L_0x0018:
            r6 = r0
            java.lang.Object r11 = r6.f37968t
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f37970v
            r2 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 != r2) goto L_0x0035
            int r10 = r6.f37967s
            java.lang.Object r8 = r6.f37966r
            r9 = r8
            java.util.Locale r9 = (java.util.Locale) r9
            java.lang.Object r8 = r6.f37965q
            com.urbanairship.remotedata.RemoteDataProvider r8 = (com.urbanairship.remotedata.RemoteDataProvider) r8
            sk.u.b(r11)
            goto L_0x0059
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003d:
            sk.u.b(r11)
            com.urbanairship.remotedata.RemoteDataProvider$a r11 = r7.b()
            r6.f37965q = r7
            r6.f37966r = r9
            r6.f37967s = r10
            r6.f37970v = r2
            r1 = r7
            r2 = r11
            r3 = r8
            r4 = r9
            r5 = r10
            java.lang.Object r11 = r1.d(r2, r3, r4, r5, r6)
            if (r11 != r0) goto L_0x0058
            return r0
        L_0x0058:
            r8 = r7
        L_0x0059:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x0064
            com.urbanairship.remotedata.RemoteData$Status r8 = com.urbanairship.remotedata.RemoteData.Status.UP_TO_DATE
            return r8
        L_0x0064:
            boolean r8 = r8.isCurrent(r9, r10)
            if (r8 == 0) goto L_0x006d
            com.urbanairship.remotedata.RemoteData$Status r8 = com.urbanairship.remotedata.RemoteData.Status.STALE
            return r8
        L_0x006d:
            com.urbanairship.remotedata.RemoteData$Status r8 = com.urbanairship.remotedata.RemoteData.Status.OUT_OF_DATE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteDataProvider.status(java.lang.String, java.util.Locale, int, kotlin.coroutines.d):java.lang.Object");
    }

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataProvider$a;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "changeToken", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "b", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "()Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "<init>", "(Ljava/lang/String;Lcom/urbanairship/remotedata/RemoteDataInfo;)V", "json", "(Lcom/urbanairship/json/JsonValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements JsonSerializable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37951a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final RemoteDataInfo f37952b;

        public a(@NotNull String str, @NotNull RemoteDataInfo remoteDataInfo) {
            this.f37951a = str;
            this.f37952b = remoteDataInfo;
        }

        @NotNull
        public final String a() {
            return this.f37951a;
        }

        @NotNull
        public final RemoteDataInfo b() {
            return this.f37952b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f37951a, aVar.f37951a) && Intrinsics.a(this.f37952b, aVar.f37952b);
        }

        public int hashCode() {
            return (this.f37951a.hashCode() * 31) + this.f37952b.hashCode();
        }

        @NotNull
        public JsonValue toJsonValue() {
            return JsonExtensionsKt.jsonMapOf(y.a("changeToken", this.f37951a), y.a("remoteDataInfo", this.f37952b)).toJsonValue();
        }

        @NotNull
        public String toString() {
            return "LastRefreshState(changeToken=" + this.f37951a + ", remoteDataInfo=" + this.f37952b + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r9) {
            /*
                r8 = this;
                java.lang.Class<java.lang.String> r0 = java.lang.String.class
                com.urbanairship.json.JsonMap r1 = r9.requireMap()
                java.lang.String r2 = "changeToken"
                com.urbanairship.json.JsonValue r1 = r1.get(r2)
                r3 = 39
                if (r1 == 0) goto L_0x011a
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r0)
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r0)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                java.lang.String r6 = "null cannot be cast to non-null type kotlin.String"
                if (r5 == 0) goto L_0x002e
                java.lang.String r0 = r1.optString()
                if (r0 == 0) goto L_0x0028
                goto L_0x00db
            L_0x0028:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                r9.<init>(r6)
                throw r9
            L_0x002e:
                java.lang.Class r5 = java.lang.Boolean.TYPE
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                r7 = 0
                if (r5 == 0) goto L_0x0047
                boolean r0 = r1.getBoolean(r7)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x0047:
                java.lang.Class r5 = java.lang.Long.TYPE
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r5 == 0) goto L_0x0061
                r2 = 0
                long r0 = r1.getLong(r2)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x0061:
                java.lang.Class r5 = java.lang.Double.TYPE
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r5 == 0) goto L_0x007a
                r2 = 0
                double r0 = r1.getDouble(r2)
                java.lang.Double r0 = java.lang.Double.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x007a:
                java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r5 == 0) goto L_0x0091
                int r0 = r1.getInt(r7)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x0091:
                java.lang.Class<com.urbanairship.json.JsonList> r5 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r5 == 0) goto L_0x00ac
                com.urbanairship.json.JsonList r0 = r1.optList()
                if (r0 == 0) goto L_0x00a6
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x00a6:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                r9.<init>(r6)
                throw r9
            L_0x00ac:
                java.lang.Class<com.urbanairship.json.JsonMap> r5 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r5 == 0) goto L_0x00c7
                com.urbanairship.json.JsonMap r0 = r1.optMap()
                if (r0 == 0) goto L_0x00c1
                java.lang.String r0 = (java.lang.String) r0
                goto L_0x00db
            L_0x00c1:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                r9.<init>(r6)
                throw r9
            L_0x00c7:
                java.lang.Class<com.urbanairship.json.JsonValue> r5 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                if (r4 == 0) goto L_0x00f4
                com.urbanairship.json.JsonValue r0 = r1.toJsonValue()
                if (r0 == 0) goto L_0x00ee
                java.lang.String r0 = (java.lang.String) r0
            L_0x00db:
                com.urbanairship.remotedata.RemoteDataInfo r1 = new com.urbanairship.remotedata.RemoteDataInfo
                com.urbanairship.json.JsonMap r9 = r9.requireMap()
                java.lang.String r2 = "remoteDataInfo"
                com.urbanairship.json.JsonValue r9 = r9.require(r2)
                r1.<init>(r9)
                r8.<init>(r0, r1)
                return
            L_0x00ee:
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                r9.<init>(r6)
                throw r9
            L_0x00f4:
                com.urbanairship.json.JsonException r9 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r4 = "Invalid type '"
                r1.append(r4)
                java.lang.String r0 = r0.getSimpleName()
                r1.append(r0)
                java.lang.String r0 = "' for field '"
                r1.append(r0)
                r1.append(r2)
                r1.append(r3)
                java.lang.String r0 = r1.toString()
                r9.<init>(r0)
                throw r9
            L_0x011a:
                com.urbanairship.json.JsonException r9 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Missing required field: '"
                r0.append(r1)
                r0.append(r2)
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteDataProvider.a.<init>(com.urbanairship.json.JsonValue):void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteDataProvider(RemoteDataSource remoteDataSource, RemoteDataStore remoteDataStore, PreferenceDataStore preferenceDataStore, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteDataSource, remoteDataStore, preferenceDataStore, (i10 & 8) != 0 ? true : z10);
    }
}
