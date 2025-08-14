package com.urbanairship.util;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.io.Closeable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

public class XmlConfigParser extends AttributeSetConfigParser implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    private final XmlResourceParser f38074c;

    private XmlConfigParser(@NonNull Context context, @NonNull AttributeSet attributeSet, @NonNull XmlResourceParser xmlResourceParser) {
        super(context, attributeSet);
        this.f38074c = xmlResourceParser;
    }

    @NonNull
    public static XmlConfigParser parseElement(@NonNull Context context, int i10, @NonNull String str) throws IOException, XmlPullParserException {
        AttributeSet attributeSet;
        XmlResourceParser xml = context.getResources().getXml(i10);
        while (true) {
            try {
                int next = xml.next();
                if (next != 2 || !xml.getName().equals(str)) {
                    if (next == 1) {
                        attributeSet = null;
                        break;
                    }
                } else {
                    attributeSet = Xml.asAttributeSet(xml);
                    break;
                }
            } catch (IOException | XmlPullParserException e10) {
                xml.close();
                throw e10;
            }
        }
        if (attributeSet != null) {
            return new XmlConfigParser(context, attributeSet, xml);
        }
        xml.close();
        throw new IOException("Element " + str + " not found");
    }

    public void close() {
        XmlResourceParser xmlResourceParser = this.f38074c;
        if (xmlResourceParser != null) {
            xmlResourceParser.close();
        }
    }
}
