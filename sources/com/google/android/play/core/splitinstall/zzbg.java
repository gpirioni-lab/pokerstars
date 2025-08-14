package com.google.android.play.core.splitinstall;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

final class zzbg {
    @Nullable
    static final zzk zza(XmlPullParser xmlPullParser, zzi zzi) {
        while (xmlPullParser.next() != 1) {
            try {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("splits")) {
                        while (xmlPullParser.next() != 3) {
                            if (xmlPullParser.getEventType() == 2) {
                                if (xmlPullParser.getName().equals("module")) {
                                    String zzb = zzb(AppMeasurementSdk.ConditionalUserProperty.NAME, xmlPullParser, zzi);
                                    if (zzb != null) {
                                        while (xmlPullParser.next() != 3) {
                                            if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("language")) {
                                                    while (xmlPullParser.next() != 3) {
                                                        if (xmlPullParser.getEventType() == 2) {
                                                            if (xmlPullParser.getName().equals("entry")) {
                                                                String zzb2 = zzb("key", xmlPullParser, zzi);
                                                                String zzb3 = zzb("split", xmlPullParser, zzi);
                                                                zzc(xmlPullParser, zzi);
                                                                if (!(zzb2 == null || zzb3 == null)) {
                                                                    zzi.zza(zzb, zzb2, zzb3);
                                                                }
                                                            } else {
                                                                zzc(xmlPullParser, zzi);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    zzc(xmlPullParser, zzi);
                                                }
                                            }
                                        }
                                    } else {
                                        zzc(xmlPullParser, zzi);
                                    }
                                } else {
                                    zzc(xmlPullParser, zzi);
                                }
                            }
                        }
                    } else {
                        zzc(xmlPullParser, zzi);
                    }
                }
            } catch (IOException | IllegalStateException | XmlPullParserException e10) {
                Log.e("SplitInstall", "Error while parsing splits.xml", e10);
                return null;
            }
        }
        return zzi.zzb();
    }

    @Nullable
    private static final String zzb(String str, XmlPullParser xmlPullParser, zzi zzi) {
        for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    private static final void zzc(XmlPullParser xmlPullParser, zzi zzi) throws IOException, XmlPullParserException {
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }
}
