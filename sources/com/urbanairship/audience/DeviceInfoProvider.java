package com.urbanairship.audience;

import android.content.Context;
import androidx.core.os.k;
import com.google.firebase.perf.util.Constants;
import com.urbanairship.ApplicationMetrics;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UAirship;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.contacts.Contact;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.push.PushManager;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.w;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\r\bg\u0018\u0000 #2\u00020\u0001:\u0001#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&J\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH¦@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/urbanairship/audience/DeviceInfoProvider;", "", "Landroid/content/Context;", "context", "", "userCutOffDate", "Landroidx/core/os/k;", "getUserLocals", "", "feature", "", "isFeatureEnabled", "", "Lcom/urbanairship/permission/Permission;", "Lcom/urbanairship/permission/PermissionStatus;", "getPermissionStatuses", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "getStableContactId", "snapshot", "(Landroid/content/Context;Lkotlin/coroutines/d;)Ljava/lang/Object;", "isNotificationsOptedIn", "()Z", "", "getChannelTags", "()Ljava/util/Set;", "channelTags", "getAppVersion", "()J", "appVersion", "getChannelId", "()Ljava/lang/String;", "channelId", "getPlatform", "platform", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public interface DeviceInfoProvider {
    @NotNull
    public static final Companion Companion = Companion.f36675a;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/audience/DeviceInfoProvider$Companion;", "", "()V", "legacy", "Lcom/urbanairship/audience/DeviceInfoProvider;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ Companion f36675a = new Companion();

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class a extends p implements Function0<Boolean> {
            a(Object obj) {
                super(0, obj, PushManager.class, "areNotificationsOptedIn", "areNotificationsOptedIn()Z", 0);
            }

            @NotNull
            /* renamed from: j */
            public final Boolean invoke() {
                return Boolean.valueOf(((PushManager) this.receiver).areNotificationsOptedIn());
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class b extends kotlin.jvm.internal.a implements Function1<Integer, Boolean> {
            b(Object obj) {
                super(1, obj, PrivacyManager.class, Constants.ENABLE_DISABLE, "isEnabled([I)Z", 0);
            }

            @NotNull
            public final Boolean b(int i10) {
                return Boolean.valueOf(((PrivacyManager) this.receiver).isEnabled(i10));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return b(((Number) obj).intValue());
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class c extends w {
            c(Object obj) {
                super(obj, AirshipChannel.class, FetchDeviceInfoAction.TAGS_KEY, "getTags()Ljava/util/Set;", 0);
            }

            public Object get() {
                return ((AirshipChannel) this.receiver).getTags();
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class d extends c0 {
            d(Object obj) {
                super(obj, AirshipChannel.class, TtmlNode.ATTR_ID, "getId()Ljava/lang/String;", 0);
            }

            public Object get() {
                return ((AirshipChannel) this.receiver).getId();
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class e extends p implements Function0<Long> {
            e(Object obj) {
                super(0, obj, ApplicationMetrics.class, "getCurrentAppVersion", "getCurrentAppVersion()J", 0);
            }

            @NotNull
            /* renamed from: j */
            public final Long invoke() {
                return Long.valueOf(((ApplicationMetrics) this.receiver).getCurrentAppVersion());
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class f extends p implements Function1<kotlin.coroutines.d<? super String>, Object> {
            f(Object obj) {
                super(1, obj, Contact.class, "stableContactId", "stableContactId$urbanairship_core_release(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            /* renamed from: j */
            public final Object invoke(@NotNull kotlin.coroutines.d<? super String> dVar) {
                return ((Contact) this.receiver).stableContactId$urbanairship_core_release(dVar);
            }
        }

        private Companion() {
        }

        @NotNull
        public final DeviceInfoProvider legacy() {
            return new DeviceInfoProviderImpl(new a(UAirship.shared().getPushManager()), new b(UAirship.shared().getPrivacyManager()), new c(UAirship.shared().getChannel()), new d(UAirship.shared().getChannel()), new e(UAirship.shared().getApplicationMetrics()), UAirship.shared().getPermissionsManager(), new f(UAirship.shared().getContact()), PlatformUtils.asString(UAirship.shared().getPlatformType()));
        }
    }

    long getAppVersion();

    String getChannelId();

    @NotNull
    Set<String> getChannelTags();

    Object getPermissionStatuses(@NotNull d<? super Map<Permission, ? extends PermissionStatus>> dVar);

    @NotNull
    String getPlatform();

    Object getStableContactId(@NotNull d<? super String> dVar);

    @NotNull
    k getUserLocals(@NotNull Context context);

    boolean isFeatureEnabled(int i10);

    boolean isNotificationsOptedIn();

    Object snapshot(@NotNull Context context, @NotNull d<? super DeviceInfoProvider> dVar);

    long userCutOffDate(@NotNull Context context);
}
