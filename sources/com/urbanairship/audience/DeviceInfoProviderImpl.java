package com.urbanairship.audience;

import android.content.Context;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B\u0001\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0015\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0019\u0012\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001d0\u0015\u0012\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0015\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015\u0012\u0006\u0010'\u001a\u00020$\u0012\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110(\u0012\u0006\u0012\u0004\u0018\u00010)0\u0019\u0012\u0006\u00100\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001d0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u0017R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R-\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110(\u0012\u0006\u0012\u0004\u0018\u00010)0\u00198\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b*\u0010\u001bR\u001a\u00100\u001a\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d8VX\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010:\u001a\u0004\u0018\u00010\u00118VX\u0004¢\u0006\u0006\u001a\u0004\b9\u0010/\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/urbanairship/audience/DeviceInfoProviderImpl;", "Lcom/urbanairship/audience/DeviceInfoProvider;", "Landroid/content/Context;", "context", "", "userCutOffDate", "", "feature", "", "isFeatureEnabled", "Landroidx/core/os/k;", "getUserLocals", "", "Lcom/urbanairship/permission/Permission;", "Lcom/urbanairship/permission/PermissionStatus;", "getPermissionStatuses", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "getStableContactId", "snapshot", "(Landroid/content/Context;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "notificationStatusFetcher", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "privacyFeatureFetcher", "", "c", "channelTagsFetcher", "d", "channelIdFetcher", "e", "versionFetcher", "Lcom/urbanairship/permission/PermissionsManager;", "f", "Lcom/urbanairship/permission/PermissionsManager;", "permissionsManager", "Lkotlin/coroutines/d;", "", "g", "contactIdFetcher", "h", "Ljava/lang/String;", "getPlatform", "()Ljava/lang/String;", "platform", "isNotificationsOptedIn", "()Z", "getChannelTags", "()Ljava/util/Set;", "channelTags", "getAppVersion", "()J", "appVersion", "getChannelId", "channelId", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/urbanairship/permission/PermissionsManager;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class DeviceInfoProviderImpl implements DeviceInfoProvider {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function0<Boolean> f36676a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<Integer, Boolean> f36677b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function0<Set<String>> f36678c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function0<String> f36679d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function0<Long> f36680e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final PermissionsManager f36681f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Function1<kotlin.coroutines.d<? super String>, Object> f36682g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f36683h;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.DeviceInfoProviderImpl", f = "DeviceInfoProvider.kt", l = {97}, m = "getPermissionStatuses")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36684q;

        /* renamed from: r  reason: collision with root package name */
        Object f36685r;

        /* renamed from: s  reason: collision with root package name */
        Object f36686s;

        /* renamed from: t  reason: collision with root package name */
        Object f36687t;

        /* renamed from: u  reason: collision with root package name */
        Object f36688u;

        /* renamed from: v  reason: collision with root package name */
        /* synthetic */ Object f36689v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36690w;

        /* renamed from: x  reason: collision with root package name */
        int f36691x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(DeviceInfoProviderImpl deviceInfoProviderImpl, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f36690w = deviceInfoProviderImpl;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36689v = obj;
            this.f36691x |= Integer.MIN_VALUE;
            return this.f36690w.getPermissionStatuses(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/urbanairship/permission/Permission;", "it", "Lcom/urbanairship/permission/PermissionStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.DeviceInfoProviderImpl$getPermissionStatuses$resolver$1", f = "DeviceInfoProvider.kt", l = {91}, m = "invokeSuspend")
    static final class b extends l implements Function2<Permission, kotlin.coroutines.d<? super PermissionStatus>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f36692q;

        /* renamed from: r  reason: collision with root package name */
        int f36693r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36694s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36695t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(DeviceInfoProviderImpl deviceInfoProviderImpl, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f36695t = deviceInfoProviderImpl;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b bVar = new b(this.f36695t, dVar);
            bVar.f36694s = obj;
            return bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36693r;
            if (i10 == 0) {
                u.b(obj);
                Permission permission = (Permission) this.f36694s;
                DeviceInfoProviderImpl deviceInfoProviderImpl = this.f36695t;
                this.f36694s = permission;
                this.f36692q = deviceInfoProviderImpl;
                this.f36693r = 1;
                kotlin.coroutines.h hVar = new kotlin.coroutines.h(c.d(this));
                PermissionStatus result = deviceInfoProviderImpl.f36681f.checkPermissionStatus(permission).getResult();
                t.a aVar = t.f39789b;
                if (result == null) {
                    result = PermissionStatus.NOT_DETERMINED;
                }
                hVar.resumeWith(t.b(result));
                obj = hVar.a();
                if (obj == d.f()) {
                    kotlin.coroutines.jvm.internal.h.c(this);
                }
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                DeviceInfoProviderImpl deviceInfoProviderImpl2 = (DeviceInfoProviderImpl) this.f36692q;
                Permission permission2 = (Permission) this.f36694s;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        /* renamed from: l */
        public final Object invoke(@NotNull Permission permission, kotlin.coroutines.d<? super PermissionStatus> dVar) {
            return ((b) create(permission, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36696l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(DeviceInfoProviderImpl deviceInfoProviderImpl) {
            super(0);
            this.f36696l = deviceInfoProviderImpl;
        }

        @NotNull
        public final String invoke() {
            return this.f36696l.getPlatform();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1})
    static final class d extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36697l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Context f36698m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(DeviceInfoProviderImpl deviceInfoProviderImpl, Context context) {
            super(0);
            this.f36697l = deviceInfoProviderImpl;
            this.f36698m = context;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(this.f36697l.userCutOffDate(this.f36698m));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/core/os/k;", "b", "()Landroidx/core/os/k;"}, k = 3, mv = {1, 7, 1})
    static final class e extends kotlin.jvm.internal.t implements Function0<androidx.core.os.k> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36699l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Context f36700m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(DeviceInfoProviderImpl deviceInfoProviderImpl, Context context) {
            super(0);
            this.f36699l = deviceInfoProviderImpl;
            this.f36700m = context;
        }

        @NotNull
        /* renamed from: b */
        public final androidx.core.os.k invoke() {
            return this.f36699l.getUserLocals(this.f36700m);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H@"}, d2 = {"", "Lcom/urbanairship/permission/Permission;", "Lcom/urbanairship/permission/PermissionStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.DeviceInfoProviderImpl$snapshot$4", f = "DeviceInfoProvider.kt", l = {107}, m = "invokeSuspend")
    static final class f extends l implements Function1<kotlin.coroutines.d<? super Map<Permission, ? extends PermissionStatus>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36701q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36702r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(DeviceInfoProviderImpl deviceInfoProviderImpl, kotlin.coroutines.d<? super f> dVar) {
            super(1, dVar);
            this.f36702r = deviceInfoProviderImpl;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f36702r, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36701q;
            if (i10 == 0) {
                u.b(obj);
                DeviceInfoProviderImpl deviceInfoProviderImpl = this.f36702r;
                this.f36701q = 1;
                obj = deviceInfoProviderImpl.getPermissionStatuses(this);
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
        public final Object invoke(kotlin.coroutines.d<? super Map<Permission, ? extends PermissionStatus>> dVar) {
            return ((f) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.DeviceInfoProviderImpl$snapshot$5", f = "DeviceInfoProvider.kt", l = {108}, m = "invokeSuspend")
    static final class g extends l implements Function1<kotlin.coroutines.d<? super String>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36703q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36704r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(DeviceInfoProviderImpl deviceInfoProviderImpl, kotlin.coroutines.d<? super g> dVar) {
            super(1, dVar);
            this.f36704r = deviceInfoProviderImpl;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f36704r, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36703q;
            if (i10 == 0) {
                u.b(obj);
                DeviceInfoProviderImpl deviceInfoProviderImpl = this.f36704r;
                this.f36703q = 1;
                obj = deviceInfoProviderImpl.getStableContactId(this);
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
            return ((g) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class h extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36705l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(DeviceInfoProviderImpl deviceInfoProviderImpl) {
            super(0);
            this.f36705l = deviceInfoProviderImpl;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f36705l.isNotificationsOptedIn());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "b", "()Ljava/util/Set;"}, k = 3, mv = {1, 7, 1})
    static final class i extends kotlin.jvm.internal.t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36706l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(DeviceInfoProviderImpl deviceInfoProviderImpl) {
            super(0);
            this.f36706l = deviceInfoProviderImpl;
        }

        @NotNull
        /* renamed from: b */
        public final Set<String> invoke() {
            return this.f36706l.getChannelTags();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1})
    static final class j extends kotlin.jvm.internal.t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36707l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(DeviceInfoProviderImpl deviceInfoProviderImpl) {
            super(0);
            this.f36707l = deviceInfoProviderImpl;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(this.f36707l.getAppVersion());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class k extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeviceInfoProviderImpl f36708l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(DeviceInfoProviderImpl deviceInfoProviderImpl) {
            super(0);
            this.f36708l = deviceInfoProviderImpl;
        }

        public final String invoke() {
            return this.f36708l.getChannelId();
        }
    }

    public DeviceInfoProviderImpl(@NotNull Function0<Boolean> function0, @NotNull Function1<? super Integer, Boolean> function1, @NotNull Function0<? extends Set<String>> function02, @NotNull Function0<String> function03, @NotNull Function0<Long> function04, @NotNull PermissionsManager permissionsManager, @NotNull Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> function12, @NotNull String str) {
        this.f36676a = function0;
        this.f36677b = function1;
        this.f36678c = function02;
        this.f36679d = function03;
        this.f36680e = function04;
        this.f36681f = permissionsManager;
        this.f36682g = function12;
        this.f36683h = str;
    }

    public long getAppVersion() {
        return this.f36680e.invoke().longValue();
    }

    public String getChannelId() {
        return this.f36679d.invoke();
    }

    @NotNull
    public Set<String> getChannelTags() {
        return this.f36678c.invoke();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object getPermissionStatuses(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.util.Map<com.urbanairship.permission.Permission, ? extends com.urbanairship.permission.PermissionStatus>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.urbanairship.audience.DeviceInfoProviderImpl.a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.urbanairship.audience.DeviceInfoProviderImpl$a r0 = (com.urbanairship.audience.DeviceInfoProviderImpl.a) r0
            int r1 = r0.f36691x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36691x = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.DeviceInfoProviderImpl$a r0 = new com.urbanairship.audience.DeviceInfoProviderImpl$a
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f36689v
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36691x
            r3 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r2 = r0.f36688u
            java.lang.Object r4 = r0.f36687t
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r0.f36686s
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.f36685r
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            java.lang.Object r7 = r0.f36684q
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            sk.u.b(r9)
            goto L_0x008e
        L_0x003b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0043:
            sk.u.b(r9)
            com.urbanairship.audience.DeviceInfoProviderImpl$b r9 = new com.urbanairship.audience.DeviceInfoProviderImpl$b
            r2 = 0
            r9.<init>(r8, r2)
            com.urbanairship.permission.PermissionsManager r2 = r8.f36681f
            java.util.Set r2 = r2.getConfiguredPermissions()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 10
            int r5 = kotlin.collections.s.u(r2, r5)
            int r5 = kotlin.collections.m0.e(r5)
            r6 = 16
            int r5 = hl.m.d(r5, r6)
            r4.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
            r7 = r9
            r5 = r2
        L_0x006d:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0095
            java.lang.Object r2 = r5.next()
            r9 = r2
            com.urbanairship.permission.Permission r9 = (com.urbanairship.permission.Permission) r9
            r0.f36684q = r7
            r0.f36685r = r4
            r0.f36686s = r5
            r0.f36687t = r4
            r0.f36688u = r2
            r0.f36691x = r3
            java.lang.Object r9 = r7.invoke(r9, r0)
            if (r9 != r1) goto L_0x008d
            return r1
        L_0x008d:
            r6 = r4
        L_0x008e:
            com.urbanairship.permission.PermissionStatus r9 = (com.urbanairship.permission.PermissionStatus) r9
            r4.put(r2, r9)
            r4 = r6
            goto L_0x006d
        L_0x0095:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.DeviceInfoProviderImpl.getPermissionStatuses(kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public String getPlatform() {
        return this.f36683h;
    }

    public Object getStableContactId(@NotNull kotlin.coroutines.d<? super String> dVar) {
        return this.f36682g.invoke(dVar);
    }

    @NotNull
    public androidx.core.os.k getUserLocals(@NotNull Context context) {
        return androidx.core.os.f.a(context.getResources().getConfiguration());
    }

    public boolean isFeatureEnabled(int i10) {
        return this.f36677b.invoke(Integer.valueOf(i10)).booleanValue();
    }

    public boolean isNotificationsOptedIn() {
        return this.f36676a.invoke().booleanValue();
    }

    public Object snapshot(@NotNull Context context, @NotNull kotlin.coroutines.d<? super DeviceInfoProvider> dVar) {
        return new CachedDeviceInfoProvider(new OneTimeValue(new d(this, context)), new OneTimeValue(new e(this, context)), this.f36677b, new OneTimeValueSus(new f(this, (kotlin.coroutines.d<? super f>) null)), new OneTimeValueSus(new g(this, (kotlin.coroutines.d<? super g>) null)), new OneTimeValue(new h(this)), new OneTimeValue(new i(this)), new OneTimeValue(new j(this)), new OneTimeValue(new k(this)), new OneTimeValue(new c(this)));
    }

    public long userCutOffDate(@NotNull Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
    }
}
