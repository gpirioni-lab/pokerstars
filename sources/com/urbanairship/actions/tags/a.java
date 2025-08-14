package com.urbanairship.actions.tags;

import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.sumsub.sentry.Device;
import com.urbanairship.UAirship;
import com.urbanairship.actions.Action;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

abstract class a extends Action {
    a() {
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().isNull()) {
            return false;
        }
        if (actionArguments.getValue().getString() == null && actionArguments.getValue().getList() == null && actionArguments.getValue().getMap() == null) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public abstract void b(@NonNull Map<String, Set<String>> map);

    /* access modifiers changed from: package-private */
    public abstract void c(@NonNull Set<String> set);

    /* access modifiers changed from: package-private */
    public abstract void d(@NonNull Map<String, Set<String>> map);

    /* access modifiers changed from: protected */
    @NonNull
    public AirshipChannel e() {
        return UAirship.shared().getChannel();
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().getString() != null) {
            HashSet hashSet = new HashSet();
            hashSet.add(String.valueOf(actionArguments.getValue().getString()));
            c(hashSet);
        }
        if (actionArguments.getValue().getList() != null) {
            HashSet hashSet2 = new HashSet();
            Iterator<JsonValue> it = actionArguments.getValue().getList().iterator();
            while (it.hasNext()) {
                JsonValue next = it.next();
                if (next.getString() != null) {
                    hashSet2.add(next.getString());
                }
            }
            c(hashSet2);
        }
        if (actionArguments.getValue().getMap() != null) {
            HashMap hashMap = new HashMap();
            for (Map.Entry next2 : actionArguments.getValue().getMap().opt(AppsFlyerProperties.CHANNEL).optMap().getMap().entrySet()) {
                String str = (String) next2.getKey();
                HashSet hashSet3 = new HashSet();
                for (JsonValue string : ((JsonValue) next2.getValue()).optList().getList()) {
                    hashSet3.add(string.getString());
                }
                if (!UAStringUtil.isEmpty(str) && !hashSet3.isEmpty()) {
                    hashMap.put(str, hashSet3);
                }
            }
            if (!hashMap.isEmpty()) {
                b(hashMap);
            }
            HashMap hashMap2 = new HashMap();
            for (Map.Entry next3 : actionArguments.getValue().getMap().opt(FetchDeviceInfoAction.NAMED_USER_ID_KEY).optMap().getMap().entrySet()) {
                String str2 = (String) next3.getKey();
                HashSet hashSet4 = new HashSet();
                for (JsonValue string2 : ((JsonValue) next3.getValue()).optList().getList()) {
                    hashSet4.add(string2.getString());
                }
                if (!UAStringUtil.isEmpty(str2) && !hashSet4.isEmpty()) {
                    hashMap2.put(str2, hashSet4);
                }
            }
            if (!hashMap2.isEmpty()) {
                d(hashMap2);
            }
            HashSet hashSet5 = new HashSet();
            Iterator<JsonValue> it2 = actionArguments.getValue().getMap().opt(Device.F).optList().iterator();
            while (it2.hasNext()) {
                JsonValue next4 = it2.next();
                if (next4.getString() != null) {
                    hashSet5.add(next4.getString());
                }
            }
            if (!hashSet5.isEmpty()) {
                c(hashSet5);
            }
        }
        return ActionResult.newEmptyResult();
    }
}
