package com.urbanairship.audience;

import android.content.Context;
import androidx.core.os.k;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001B­\u0001\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001b\u0012\u0018\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u001f\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f\u0012\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\u0015\u0012\u0012\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110)0\u0015\u0012\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015\u0012\u000e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0015\u0012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015¢\u0006\u0004\bA\u0010BJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010'\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110)8\u0016X\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00103\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u00108\u001a\u0004\u0018\u00010\u00118\u0016X\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010;\u001a\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u00107\u0002\u0004\n\u0002\b\u0019¨\u0006C"}, d2 = {"Lcom/urbanairship/audience/CachedDeviceInfoProvider;", "Lcom/urbanairship/audience/DeviceInfoProvider;", "Landroid/content/Context;", "context", "", "userCutOffDate", "Landroidx/core/os/k;", "getUserLocals", "", "feature", "", "isFeatureEnabled", "", "Lcom/urbanairship/permission/Permission;", "Lcom/urbanairship/permission/PermissionStatus;", "getPermissionStatuses", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "getStableContactId", "snapshot", "(Landroid/content/Context;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/audience/OneTimeValue;", "a", "Lcom/urbanairship/audience/OneTimeValue;", "cutOffTime", "b", "localeList", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "privacyFeatureFetcher", "Lcom/urbanairship/audience/OneTimeValueSus;", "d", "Lcom/urbanairship/audience/OneTimeValueSus;", "permissionStatuses", "e", "stableContactId", "f", "Z", "isNotificationsOptedIn", "()Z", "", "g", "Ljava/util/Set;", "getChannelTags", "()Ljava/util/Set;", "channelTags", "h", "J", "getAppVersion", "()J", "appVersion", "i", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "channelId", "j", "getPlatform", "platform", "cachedIsNotificationsOptedIn", "cachedChannelTags", "cachedAppVersion", "cachedChannelId", "cachedPlatform", "<init>", "(Lcom/urbanairship/audience/OneTimeValue;Lcom/urbanairship/audience/OneTimeValue;Lkotlin/jvm/functions/Function1;Lcom/urbanairship/audience/OneTimeValueSus;Lcom/urbanairship/audience/OneTimeValueSus;Lcom/urbanairship/audience/OneTimeValue;Lcom/urbanairship/audience/OneTimeValue;Lcom/urbanairship/audience/OneTimeValue;Lcom/urbanairship/audience/OneTimeValue;Lcom/urbanairship/audience/OneTimeValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class CachedDeviceInfoProvider implements DeviceInfoProvider {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final OneTimeValue<Long> f36665a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final OneTimeValue<k> f36666b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<Integer, Boolean> f36667c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final OneTimeValueSus<Map<Permission, PermissionStatus>> f36668d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final OneTimeValueSus<String> f36669e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f36670f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Set<String> f36671g;

    /* renamed from: h  reason: collision with root package name */
    private final long f36672h;

    /* renamed from: i  reason: collision with root package name */
    private final String f36673i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f36674j;

    public CachedDeviceInfoProvider(@NotNull OneTimeValue<Long> oneTimeValue, @NotNull OneTimeValue<k> oneTimeValue2, @NotNull Function1<? super Integer, Boolean> function1, @NotNull OneTimeValueSus<Map<Permission, PermissionStatus>> oneTimeValueSus, @NotNull OneTimeValueSus<String> oneTimeValueSus2, @NotNull OneTimeValue<Boolean> oneTimeValue3, @NotNull OneTimeValue<Set<String>> oneTimeValue4, @NotNull OneTimeValue<Long> oneTimeValue5, @NotNull OneTimeValue<String> oneTimeValue6, @NotNull OneTimeValue<String> oneTimeValue7) {
        this.f36665a = oneTimeValue;
        this.f36666b = oneTimeValue2;
        this.f36667c = function1;
        this.f36668d = oneTimeValueSus;
        this.f36669e = oneTimeValueSus2;
        this.f36670f = oneTimeValue3.getValue().booleanValue();
        this.f36671g = oneTimeValue4.getValue();
        this.f36672h = oneTimeValue5.getValue().longValue();
        this.f36673i = oneTimeValue6.getValue();
        this.f36674j = oneTimeValue7.getValue();
    }

    public long getAppVersion() {
        return this.f36672h;
    }

    public String getChannelId() {
        return this.f36673i;
    }

    @NotNull
    public Set<String> getChannelTags() {
        return this.f36671g;
    }

    public Object getPermissionStatuses(@NotNull d<? super Map<Permission, ? extends PermissionStatus>> dVar) {
        return this.f36668d.getValue(dVar);
    }

    @NotNull
    public String getPlatform() {
        return this.f36674j;
    }

    public Object getStableContactId(@NotNull d<? super String> dVar) {
        return this.f36669e.getValue(dVar);
    }

    @NotNull
    public k getUserLocals(@NotNull Context context) {
        return this.f36666b.getValue();
    }

    public boolean isFeatureEnabled(int i10) {
        return this.f36667c.invoke(Integer.valueOf(i10)).booleanValue();
    }

    public boolean isNotificationsOptedIn() {
        return this.f36670f;
    }

    public Object snapshot(@NotNull Context context, @NotNull d<? super DeviceInfoProvider> dVar) {
        return this;
    }

    public long userCutOffDate(@NotNull Context context) {
        return this.f36665a.getValue().longValue();
    }
}
