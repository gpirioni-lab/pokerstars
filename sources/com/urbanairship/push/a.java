package com.urbanairship.push;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.DownloadService;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.push.notifications.NotificationActionButton;
import com.urbanairship.push.notifications.NotificationActionButtonGroup;
import com.urbanairship.util.UAStringUtil;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

class a {
    @NonNull
    public static Map<String, NotificationActionButtonGroup> a(@NonNull Context context, int i10) {
        try {
            return b(context, context.getResources().getXml(i10));
        } catch (Resources.NotFoundException | IOException | NullPointerException | XmlPullParserException e10) {
            UALog.e(e10, "Failed to parse NotificationActionButtonGroups.", new Object[0]);
            return new HashMap();
        }
    }

    private static Map<String, NotificationActionButtonGroup> b(@NonNull Context context, XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException {
        HashMap hashMap = new HashMap();
        String str = null;
        NotificationActionButtonGroup.Builder builder = null;
        while (xmlResourceParser.next() != 1) {
            int eventType = xmlResourceParser.getEventType();
            String name = xmlResourceParser.getName();
            if (eventType == 2 && "UrbanAirshipActionButtonGroup".equals(name)) {
                String attributeValue = xmlResourceParser.getAttributeValue((String) null, TtmlNode.ATTR_ID);
                if (UAStringUtil.isEmpty(attributeValue)) {
                    UALog.e("%s missing id.", "UrbanAirshipActionButtonGroup");
                } else {
                    builder = NotificationActionButtonGroup.newBuilder();
                    str = attributeValue;
                }
            } else if (!UAStringUtil.isEmpty(str)) {
                if (eventType == 2 && "UrbanAirshipActionButton".equals(name)) {
                    String attributeValue2 = xmlResourceParser.getAttributeValue((String) null, TtmlNode.ATTR_ID);
                    if (UAStringUtil.isEmpty(attributeValue2)) {
                        UALog.e("%s missing id.", "UrbanAirshipActionButton");
                    } else {
                        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R.styleable.UrbanAirshipActionButton);
                        NotificationActionButton.Builder description = NotificationActionButton.newBuilder(attributeValue2).setPerformsInForeground(xmlResourceParser.getAttributeBooleanValue((String) null, DownloadService.KEY_FOREGROUND, true)).setIcon(obtainStyledAttributes.getResourceId(R.styleable.UrbanAirshipActionButton_android_icon, 0)).setDescription(xmlResourceParser.getAttributeValue((String) null, OTUXParamsKeys.OT_UX_DESCRIPTION));
                        int i10 = R.styleable.UrbanAirshipActionButton_android_label;
                        int resourceId = obtainStyledAttributes.getResourceId(i10, 0);
                        if (resourceId != 0) {
                            description.setLabel(resourceId);
                        } else {
                            description.setLabel(obtainStyledAttributes.getString(i10));
                        }
                        builder.addNotificationActionButton(description.build());
                        obtainStyledAttributes.recycle();
                    }
                } else if (eventType == 3 && "UrbanAirshipActionButtonGroup".equals(name)) {
                    NotificationActionButtonGroup build = builder.build();
                    if (build.getNotificationActionButtons().isEmpty()) {
                        UALog.e("%s %s missing action buttons.", "UrbanAirshipActionButtonGroup", str);
                    } else {
                        hashMap.put(str, build);
                    }
                }
            }
        }
        return hashMap;
    }
}
