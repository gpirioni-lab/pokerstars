package com.urbanairship.push;

import kotlin.Metadata;
import on.l0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/push/PushManager;", "Lon/l0;", "Lcom/urbanairship/push/PushNotificationStatus;", "getPushNotificationStatusFlow", "(Lcom/urbanairship/push/PushManager;)Lon/l0;", "pushNotificationStatusFlow", "urbanairship-core_release"}, k = 2, mv = {1, 7, 1})
/* renamed from: com.urbanairship.push.-PushManagerExtensions  reason: invalid class name */
public final class PushManagerExtensions {
    @NotNull
    public static final l0<PushNotificationStatus> getPushNotificationStatusFlow(@NotNull PushManager pushManager) {
        return pushManager.E.getPushNotificationStatusFlow();
    }
}
