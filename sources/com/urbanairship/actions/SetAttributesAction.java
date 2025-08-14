package com.urbanairship.actions;

import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.channel.AttributeEditor;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.json.JsonValue;
import java.util.Date;
import java.util.Map;

public class SetAttributesAction extends Action {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "set_attributes_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^a";

    public static class SetAttributesPredicate implements ActionRegistry.Predicate {
        public boolean apply(@NonNull ActionArguments actionArguments) {
            return 1 != actionArguments.getSituation();
        }
    }

    private boolean b(@NonNull JsonValue jsonValue) {
        if (jsonValue.getMap() == null) {
            return false;
        }
        JsonValue opt = jsonValue.optMap().opt(AttributeMutation.ATTRIBUTE_ACTION_SET);
        JsonValue jsonValue2 = JsonValue.NULL;
        if (opt != jsonValue2 && !e(opt)) {
            return false;
        }
        JsonValue opt2 = jsonValue.optMap().opt("remove");
        if (opt2 == jsonValue2 || d(opt2)) {
            return true;
        }
        return false;
    }

    private void c(@NonNull AttributeEditor attributeEditor, @NonNull Map.Entry<String, JsonValue> entry) {
        String key = entry.getKey();
        key.hashCode();
        if (key.equals("remove")) {
            for (JsonValue optString : entry.getValue().optList().getList()) {
                attributeEditor.removeAttribute(optString.optString());
            }
        } else if (key.equals(AttributeMutation.ATTRIBUTE_ACTION_SET)) {
            for (Map.Entry next : entry.getValue().optMap().entrySet()) {
                f(attributeEditor, (String) next.getKey(), ((JsonValue) next.getValue()).getValue());
            }
        }
    }

    private boolean d(@NonNull JsonValue jsonValue) {
        return jsonValue.getList() != null;
    }

    private boolean e(@NonNull JsonValue jsonValue) {
        return jsonValue.getMap() != null;
    }

    private void f(@NonNull AttributeEditor attributeEditor, @NonNull String str, @NonNull Object obj) {
        if (obj instanceof Integer) {
            attributeEditor.setAttribute(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            attributeEditor.setAttribute(str, ((Long) obj).longValue());
        } else if (obj instanceof Float) {
            attributeEditor.setAttribute(str, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            attributeEditor.setAttribute(str, ((Double) obj).doubleValue());
        } else if (obj instanceof String) {
            attributeEditor.setAttribute(str, (String) obj);
        } else if (obj instanceof Date) {
            attributeEditor.setAttribute(str, (Date) obj);
        } else {
            UALog.w("SetAttributesAction - Invalid value type for the key: %s", str);
        }
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().isNull() || actionArguments.getValue().getMap() == null) {
            return false;
        }
        JsonValue opt = actionArguments.getValue().getMap().opt(AppsFlyerProperties.CHANNEL);
        JsonValue jsonValue = JsonValue.NULL;
        if (opt != jsonValue && !b(opt)) {
            return false;
        }
        JsonValue opt2 = actionArguments.getValue().getMap().opt(FetchDeviceInfoAction.NAMED_USER_ID_KEY);
        if (opt2 != jsonValue && !b(opt2)) {
            return false;
        }
        if (opt == jsonValue && opt2 == jsonValue) {
            return false;
        }
        return true;
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().getMap() != null) {
            if (actionArguments.getValue().getMap().containsKey(AppsFlyerProperties.CHANNEL)) {
                AttributeEditor editAttributes = UAirship.shared().getChannel().editAttributes();
                for (Map.Entry<String, JsonValue> c10 : actionArguments.getValue().getMap().opt(AppsFlyerProperties.CHANNEL).optMap().getMap().entrySet()) {
                    c(editAttributes, c10);
                }
                editAttributes.apply();
            }
            if (actionArguments.getValue().getMap().containsKey(FetchDeviceInfoAction.NAMED_USER_ID_KEY)) {
                AttributeEditor editAttributes2 = UAirship.shared().getContact().editAttributes();
                for (Map.Entry<String, JsonValue> c11 : actionArguments.getValue().getMap().opt(FetchDeviceInfoAction.NAMED_USER_ID_KEY).optMap().getMap().entrySet()) {
                    c(editAttributes2, c11);
                }
                editAttributes2.apply();
            }
        }
        return ActionResult.newEmptyResult();
    }
}
