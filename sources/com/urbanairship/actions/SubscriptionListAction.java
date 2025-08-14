package com.urbanairship.actions;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.c;
import com.appsflyer.AppsFlyerProperties;
import com.urbanairship.UALog;
import com.urbanairship.base.Supplier;
import com.urbanairship.channel.SubscriptionListEditor;
import com.urbanairship.contacts.Scope;
import com.urbanairship.contacts.ScopedSubscriptionListEditor;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.Iterator;
import mi.h;
import mi.i;

public class SubscriptionListAction extends Action {
    @NonNull
    public static final String ALT_DEFAULT_REGISTRY_NAME = "edit_subscription_list_action";
    @NonNull
    public static final String ALT_DEFAULT_REGISTRY_SHORT_NAME = "^sl";
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "subscription_list_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^sla";

    /* renamed from: a  reason: collision with root package name */
    private final Supplier<SubscriptionListEditor> f36384a;

    /* renamed from: b  reason: collision with root package name */
    private final Supplier<ScopedSubscriptionListEditor> f36385b;

    public SubscriptionListAction() {
        this(new h(), new i());
    }

    private void d(@NonNull SubscriptionListEditor subscriptionListEditor, @NonNull String str, @NonNull String str2) throws JsonException {
        str2.hashCode();
        if (str2.equals("subscribe")) {
            subscriptionListEditor.subscribe(str);
        } else if (str2.equals("unsubscribe")) {
            subscriptionListEditor.unsubscribe(str);
        } else {
            throw new JsonException("Invalid action: " + str2);
        }
    }

    private void e(@NonNull ScopedSubscriptionListEditor scopedSubscriptionListEditor, @NonNull String str, @NonNull String str2, @NonNull Scope scope) throws JsonException {
        str2.hashCode();
        if (str2.equals("subscribe")) {
            scopedSubscriptionListEditor.subscribe(str, scope);
        } else if (str2.equals("unsubscribe")) {
            scopedSubscriptionListEditor.unsubscribe(str, scope);
        } else {
            throw new JsonException("Invalid action: " + str2);
        }
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        return !actionArguments.getValue().isNull() && actionArguments.getSituation() != 1;
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        SubscriptionListEditor subscriptionListEditor = (SubscriptionListEditor) c.c(this.f36384a.get());
        ScopedSubscriptionListEditor scopedSubscriptionListEditor = (ScopedSubscriptionListEditor) c.c(this.f36385b.get());
        Iterator<JsonValue> it = actionArguments.getValue().toJsonValue().optList().iterator();
        while (it.hasNext()) {
            try {
                JsonMap requireMap = it.next().requireMap();
                String requireString = requireMap.require("list").requireString();
                String requireString2 = requireMap.require(SessionDescription.ATTR_TYPE).requireString();
                String requireString3 = requireMap.require("action").requireString();
                char c10 = 65535;
                int hashCode = requireString2.hashCode();
                if (hashCode != 738950403) {
                    if (hashCode == 951526432) {
                        if (requireString2.equals("contact")) {
                            c10 = 1;
                        }
                    }
                } else if (requireString2.equals(AppsFlyerProperties.CHANNEL)) {
                    c10 = 0;
                }
                if (c10 == 0) {
                    d(subscriptionListEditor, requireString, requireString3);
                } else if (c10 == 1) {
                    e(scopedSubscriptionListEditor, requireString, requireString3, Scope.fromJson(requireMap.require("scope")));
                }
            } catch (JsonException e10) {
                UALog.e(e10, "Invalid argument", new Object[0]);
                return ActionResult.newErrorResult(e10);
            }
        }
        subscriptionListEditor.apply();
        scopedSubscriptionListEditor.apply();
        return ActionResult.newResult(actionArguments.getValue());
    }

    @VisibleForTesting
    SubscriptionListAction(@NonNull Supplier<SubscriptionListEditor> supplier, @NonNull Supplier<ScopedSubscriptionListEditor> supplier2) {
        this.f36384a = supplier;
        this.f36385b = supplier2;
    }
}
