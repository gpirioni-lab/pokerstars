package com.urbanairship.push;

import androidx.core.util.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/urbanairship/push/PushNotificationStatus;", "", "", "hashCode", "other", "", "equals", "", "toString", "a", "Z", "isUserNotificationsEnabled", "()Z", "b", "getAreNotificationsAllowed", "areNotificationsAllowed", "c", "isPushPrivacyFeatureEnabled", "d", "isPushTokenRegistered", "isUserOptedIn", "isOptIn", "<init>", "(ZZZZ)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class PushNotificationStatus {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f37536a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37537b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f37538c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f37539d;

    public PushNotificationStatus(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f37536a = z10;
        this.f37537b = z11;
        this.f37538c = z12;
        this.f37539d = z13;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<PushNotificationStatus> cls2 = PushNotificationStatus.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        PushNotificationStatus pushNotificationStatus = (PushNotificationStatus) obj;
        if (this.f37536a == pushNotificationStatus.f37536a && this.f37537b == pushNotificationStatus.f37537b && this.f37538c == pushNotificationStatus.f37538c && this.f37539d == pushNotificationStatus.f37539d) {
            return true;
        }
        return false;
    }

    public final boolean getAreNotificationsAllowed() {
        return this.f37537b;
    }

    public int hashCode() {
        return c.b(Boolean.valueOf(this.f37536a), Boolean.valueOf(this.f37537b), Boolean.valueOf(this.f37538c), Boolean.valueOf(this.f37539d));
    }

    public final boolean isOptIn() {
        return isUserOptedIn() && this.f37539d;
    }

    public final boolean isPushPrivacyFeatureEnabled() {
        return this.f37538c;
    }

    public final boolean isPushTokenRegistered() {
        return this.f37539d;
    }

    public final boolean isUserNotificationsEnabled() {
        return this.f37536a;
    }

    public final boolean isUserOptedIn() {
        return this.f37536a && this.f37537b && this.f37538c;
    }

    @NotNull
    public String toString() {
        return "PushNotificationStatus(isUserNotificationsEnabled=" + this.f37536a + ", isPushPermissionGranted=" + this.f37537b + ", isPushPrivacyFeatureEnabled=" + this.f37538c + ", isPushTokenRegistered=" + this.f37539d + ')';
    }
}
