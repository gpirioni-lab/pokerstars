package com.urbanairship.actions;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.UALog;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.util.UAStringUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

class a {
    @NonNull
    public static List<ActionRegistry.Entry> a(@NonNull Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            return b(xml);
        } catch (Resources.NotFoundException | IOException | NullPointerException | XmlPullParserException e10) {
            UALog.e(e10, "Failed to parse action entries.", new Object[0]);
            return new ArrayList();
        } finally {
            xml.close();
        }
    }

    private static List<ActionRegistry.Entry> b(XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException {
        ActionRegistry.Entry c10;
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 1) {
            int eventType = xmlResourceParser.getEventType();
            String name = xmlResourceParser.getName();
            if (eventType == 2 && "ActionEntry".equals(name) && (c10 = c(xmlResourceParser)) != null) {
                arrayList.add(c10);
            }
        }
        return arrayList;
    }

    @Nullable
    private static ActionRegistry.Entry c(XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException {
        String d10;
        String attributeValue = xmlResourceParser.getAttributeValue((String) null, "class");
        String attributeValue2 = xmlResourceParser.getAttributeValue((String) null, "predicate");
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 1) {
            int eventType = xmlResourceParser.getEventType();
            String name = xmlResourceParser.getName();
            if (eventType == 2 && AppMeasurementSdk.ConditionalUserProperty.NAME.equals(name) && (d10 = d(xmlResourceParser)) != null) {
                arrayList.add(d10);
            }
            if (eventType == 3 && "ActionEntry".equals(name)) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            UALog.e("Action names not found.", new Object[0]);
            return null;
        }
        try {
            ActionRegistry.Entry entry = new ActionRegistry.Entry((Class) Class.forName(attributeValue).asSubclass(Action.class), (List<String>) arrayList);
            if (!UAStringUtil.isEmpty(attributeValue2)) {
                try {
                    entry.setPredicate((ActionRegistry.Predicate) Class.forName(attributeValue2).asSubclass(ActionRegistry.Predicate.class).newInstance());
                } catch (Exception unused) {
                    UALog.e("Predicate class %s not found. Skipping predicate.", attributeValue2);
                }
            }
            return entry;
        } catch (ClassNotFoundException unused2) {
            UALog.e("Action class %s not found.", attributeValue);
            return null;
        }
    }

    @Nullable
    private static String d(XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException {
        while (xmlResourceParser.next() != 1) {
            int eventType = xmlResourceParser.getEventType();
            String name = xmlResourceParser.getName();
            if (eventType == 4) {
                return xmlResourceParser.getText();
            }
            if (eventType == 3 && AppMeasurementSdk.ConditionalUserProperty.NAME.equals(name)) {
                return null;
            }
        }
        return null;
    }
}
