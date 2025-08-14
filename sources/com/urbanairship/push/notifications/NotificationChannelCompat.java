package com.urbanairship.push.notifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.provider.Settings;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mpbba.api.components.starsweb.MiniGamesModule;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.AttributeSetConfigParser;
import com.urbanairship.util.UAStringUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

public class NotificationChannelCompat implements JsonSerializable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f37659a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f37660b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f37661c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f37662d = false;

    /* renamed from: e  reason: collision with root package name */
    private String f37663e = null;

    /* renamed from: f  reason: collision with root package name */
    private String f37664f = null;

    /* renamed from: g  reason: collision with root package name */
    private final String f37665g;

    /* renamed from: h  reason: collision with root package name */
    private CharSequence f37666h;

    /* renamed from: i  reason: collision with root package name */
    private Uri f37667i = Settings.System.DEFAULT_NOTIFICATION_URI;

    /* renamed from: j  reason: collision with root package name */
    private int f37668j;

    /* renamed from: k  reason: collision with root package name */
    private int f37669k = 0;

    /* renamed from: l  reason: collision with root package name */
    private int f37670l = -1000;

    /* renamed from: m  reason: collision with root package name */
    private long[] f37671m = null;

    @RequiresApi
    public NotificationChannelCompat(@NonNull NotificationChannel notificationChannel) {
        this.f37659a = notificationChannel.canBypassDnd();
        this.f37660b = notificationChannel.canShowBadge();
        this.f37661c = notificationChannel.shouldShowLights();
        this.f37662d = notificationChannel.shouldVibrate();
        this.f37663e = notificationChannel.getDescription();
        this.f37664f = notificationChannel.getGroup();
        this.f37665g = notificationChannel.getId();
        this.f37666h = notificationChannel.getName();
        this.f37667i = notificationChannel.getSound();
        this.f37668j = notificationChannel.getImportance();
        this.f37669k = notificationChannel.getLightColor();
        this.f37670l = notificationChannel.getLockscreenVisibility();
        this.f37671m = notificationChannel.getVibrationPattern();
    }

    private static List<NotificationChannelCompat> a(Context context, XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException {
        ArrayList arrayList = new ArrayList();
        while (1 != xmlResourceParser.next()) {
            if (2 == xmlResourceParser.getEventType() && "NotificationChannel".equals(xmlResourceParser.getName())) {
                AttributeSetConfigParser attributeSetConfigParser = new AttributeSetConfigParser(context, Xml.asAttributeSet(xmlResourceParser));
                String string = attributeSetConfigParser.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                String string2 = attributeSetConfigParser.getString(TtmlNode.ATTR_ID);
                int i10 = attributeSetConfigParser.getInt("importance", -1);
                if (UAStringUtil.isEmpty(string) || UAStringUtil.isEmpty(string2) || i10 == -1) {
                    UALog.e("Invalid notification channel. Missing name (%s), id (%s), or importance (%s)", string, string2, Integer.valueOf(i10));
                } else {
                    NotificationChannelCompat notificationChannelCompat = new NotificationChannelCompat(string2, string, i10);
                    notificationChannelCompat.setBypassDnd(attributeSetConfigParser.getBoolean("can_bypass_dnd", false));
                    notificationChannelCompat.setShowBadge(attributeSetConfigParser.getBoolean("can_show_badge", true));
                    notificationChannelCompat.enableLights(attributeSetConfigParser.getBoolean("should_show_lights", false));
                    notificationChannelCompat.enableVibration(attributeSetConfigParser.getBoolean("should_vibrate", false));
                    notificationChannelCompat.setDescription(attributeSetConfigParser.getString(OTUXParamsKeys.OT_UX_DESCRIPTION));
                    notificationChannelCompat.setGroup(attributeSetConfigParser.getString("group"));
                    notificationChannelCompat.setLightColor(attributeSetConfigParser.getColor("light_color", 0));
                    notificationChannelCompat.setLockscreenVisibility(attributeSetConfigParser.getInt("lockscreen_visibility", -1000));
                    int rawResourceId = attributeSetConfigParser.getRawResourceId(MiniGamesModule.sound);
                    if (rawResourceId != 0) {
                        notificationChannelCompat.setSound(Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + context.getResources().getResourceEntryName(rawResourceId)));
                    } else {
                        String string3 = attributeSetConfigParser.getString(MiniGamesModule.sound);
                        if (!UAStringUtil.isEmpty(string3)) {
                            notificationChannelCompat.setSound(Uri.parse(string3));
                        }
                    }
                    String string4 = attributeSetConfigParser.getString("vibration_pattern");
                    if (!UAStringUtil.isEmpty(string4)) {
                        String[] split = string4.split(",");
                        long[] jArr = new long[split.length];
                        for (int i11 = 0; i11 < split.length; i11++) {
                            jArr[i11] = Long.parseLong(split[i11]);
                        }
                        notificationChannelCompat.setVibrationPattern(jArr);
                    }
                    arrayList.add(notificationChannelCompat);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static NotificationChannelCompat fromJson(@NonNull JsonValue jsonValue) {
        JsonMap map = jsonValue.getMap();
        if (map != null) {
            String string = map.opt(TtmlNode.ATTR_ID).getString();
            String string2 = map.opt(AppMeasurementSdk.ConditionalUserProperty.NAME).getString();
            int i10 = map.opt("importance").getInt(-1);
            if (!(string == null || string2 == null || i10 == -1)) {
                NotificationChannelCompat notificationChannelCompat = new NotificationChannelCompat(string, string2, i10);
                notificationChannelCompat.setBypassDnd(map.opt("can_bypass_dnd").getBoolean(false));
                notificationChannelCompat.setShowBadge(map.opt("can_show_badge").getBoolean(true));
                notificationChannelCompat.enableLights(map.opt("should_show_lights").getBoolean(false));
                notificationChannelCompat.enableVibration(map.opt("should_vibrate").getBoolean(false));
                notificationChannelCompat.setDescription(map.opt(OTUXParamsKeys.OT_UX_DESCRIPTION).getString());
                notificationChannelCompat.setGroup(map.opt("group").getString());
                notificationChannelCompat.setLightColor(map.opt("light_color").getInt(0));
                notificationChannelCompat.setLockscreenVisibility(map.opt("lockscreen_visibility").getInt(-1000));
                notificationChannelCompat.setName(map.opt(AppMeasurementSdk.ConditionalUserProperty.NAME).optString());
                String string3 = map.opt(MiniGamesModule.sound).getString();
                if (!UAStringUtil.isEmpty(string3)) {
                    notificationChannelCompat.setSound(Uri.parse(string3));
                }
                JsonList list = map.opt("vibration_pattern").getList();
                if (list != null) {
                    long[] jArr = new long[list.size()];
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        jArr[i11] = list.get(i11).getLong(0);
                    }
                    notificationChannelCompat.setVibrationPattern(jArr);
                }
                return notificationChannelCompat;
            }
        }
        UALog.e("Unable to deserialize notification channel: %s", jsonValue);
        return null;
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    public static List<NotificationChannelCompat> fromXml(@NonNull Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            List<NotificationChannelCompat> a10 = a(context, xml);
            xml.close();
            return a10;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to parse channels", new Object[0]);
            xml.close();
            return Collections.emptyList();
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }

    public void enableLights(boolean z10) {
        this.f37661c = z10;
    }

    public void enableVibration(boolean z10) {
        this.f37662d = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotificationChannelCompat notificationChannelCompat = (NotificationChannelCompat) obj;
        if (this.f37659a != notificationChannelCompat.f37659a || this.f37660b != notificationChannelCompat.f37660b || this.f37661c != notificationChannelCompat.f37661c || this.f37662d != notificationChannelCompat.f37662d || this.f37668j != notificationChannelCompat.f37668j || this.f37669k != notificationChannelCompat.f37669k || this.f37670l != notificationChannelCompat.f37670l) {
            return false;
        }
        String str = this.f37663e;
        if (str == null ? notificationChannelCompat.f37663e != null : !str.equals(notificationChannelCompat.f37663e)) {
            return false;
        }
        String str2 = this.f37664f;
        if (str2 == null ? notificationChannelCompat.f37664f != null : !str2.equals(notificationChannelCompat.f37664f)) {
            return false;
        }
        String str3 = this.f37665g;
        if (str3 == null ? notificationChannelCompat.f37665g != null : !str3.equals(notificationChannelCompat.f37665g)) {
            return false;
        }
        CharSequence charSequence = this.f37666h;
        if (charSequence == null ? notificationChannelCompat.f37666h != null : !charSequence.equals(notificationChannelCompat.f37666h)) {
            return false;
        }
        Uri uri = this.f37667i;
        if (uri == null ? notificationChannelCompat.f37667i == null : uri.equals(notificationChannelCompat.f37667i)) {
            return Arrays.equals(this.f37671m, notificationChannelCompat.f37671m);
        }
        return false;
    }

    public boolean getBypassDnd() {
        return this.f37659a;
    }

    @Nullable
    public String getDescription() {
        return this.f37663e;
    }

    @Nullable
    public String getGroup() {
        return this.f37664f;
    }

    @NonNull
    public String getId() {
        return this.f37665g;
    }

    public int getImportance() {
        return this.f37668j;
    }

    public int getLightColor() {
        return this.f37669k;
    }

    public int getLockscreenVisibility() {
        return this.f37670l;
    }

    @NonNull
    public CharSequence getName() {
        return this.f37666h;
    }

    public boolean getShowBadge() {
        return this.f37660b;
    }

    @Nullable
    public Uri getSound() {
        return this.f37667i;
    }

    @Nullable
    public long[] getVibrationPattern() {
        return this.f37671m;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = (((((((this.f37659a ? 1 : 0) * true) + (this.f37660b ? 1 : 0)) * 31) + (this.f37661c ? 1 : 0)) * 31) + (this.f37662d ? 1 : 0)) * 31;
        String str = this.f37663e;
        int i15 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i16 = (i14 + i10) * 31;
        String str2 = this.f37664f;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i17 = (i16 + i11) * 31;
        String str3 = this.f37665g;
        if (str3 != null) {
            i12 = str3.hashCode();
        } else {
            i12 = 0;
        }
        int i18 = (i17 + i12) * 31;
        CharSequence charSequence = this.f37666h;
        if (charSequence != null) {
            i13 = charSequence.hashCode();
        } else {
            i13 = 0;
        }
        int i19 = (i18 + i13) * 31;
        Uri uri = this.f37667i;
        if (uri != null) {
            i15 = uri.hashCode();
        }
        return ((((((((i19 + i15) * 31) + this.f37668j) * 31) + this.f37669k) * 31) + this.f37670l) * 31) + Arrays.hashCode(this.f37671m);
    }

    public void setBypassDnd(boolean z10) {
        this.f37659a = z10;
    }

    public void setDescription(@Nullable String str) {
        this.f37663e = str;
    }

    public void setGroup(@Nullable String str) {
        this.f37664f = str;
    }

    public void setImportance(int i10) {
        this.f37668j = i10;
    }

    public void setLightColor(int i10) {
        this.f37669k = i10;
    }

    public void setLockscreenVisibility(int i10) {
        this.f37670l = i10;
    }

    public void setName(@NonNull CharSequence charSequence) {
        this.f37666h = charSequence;
    }

    public void setShowBadge(boolean z10) {
        this.f37660b = z10;
    }

    public void setSound(@Nullable Uri uri) {
        this.f37667i = uri;
    }

    public void setVibrationPattern(@Nullable long[] jArr) {
        this.f37671m = jArr;
    }

    public boolean shouldShowLights() {
        return this.f37661c;
    }

    public boolean shouldVibrate() {
        return this.f37662d;
    }

    @NonNull
    public JsonValue toJsonValue() {
        String str;
        JsonMap.Builder putOpt = JsonMap.newBuilder().putOpt("can_bypass_dnd", Boolean.valueOf(getBypassDnd())).putOpt("can_show_badge", Boolean.valueOf(getShowBadge())).putOpt("should_show_lights", Boolean.valueOf(shouldShowLights())).putOpt("should_vibrate", Boolean.valueOf(shouldVibrate())).putOpt(OTUXParamsKeys.OT_UX_DESCRIPTION, getDescription()).putOpt("group", getGroup()).putOpt(TtmlNode.ATTR_ID, getId()).putOpt("importance", Integer.valueOf(getImportance())).putOpt("light_color", Integer.valueOf(getLightColor())).putOpt("lockscreen_visibility", Integer.valueOf(getLockscreenVisibility())).putOpt(AppMeasurementSdk.ConditionalUserProperty.NAME, getName().toString());
        if (getSound() != null) {
            str = getSound().toString();
        } else {
            str = null;
        }
        return putOpt.putOpt(MiniGamesModule.sound, str).putOpt("vibration_pattern", JsonValue.wrapOpt(getVibrationPattern())).build().toJsonValue();
    }

    @RequiresApi
    @NonNull
    public NotificationChannel toNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(this.f37665g, this.f37666h, this.f37668j);
        notificationChannel.setBypassDnd(this.f37659a);
        notificationChannel.setShowBadge(this.f37660b);
        notificationChannel.enableLights(this.f37661c);
        notificationChannel.enableVibration(this.f37662d);
        notificationChannel.setDescription(this.f37663e);
        notificationChannel.setGroup(this.f37664f);
        notificationChannel.setLightColor(this.f37669k);
        notificationChannel.setVibrationPattern(this.f37671m);
        notificationChannel.setLockscreenVisibility(this.f37670l);
        notificationChannel.setSound(this.f37667i, Notification.AUDIO_ATTRIBUTES_DEFAULT);
        return notificationChannel;
    }

    @NonNull
    public String toString() {
        return "NotificationChannelCompat{bypassDnd=" + this.f37659a + ", showBadge=" + this.f37660b + ", showLights=" + this.f37661c + ", shouldVibrate=" + this.f37662d + ", description='" + this.f37663e + '\'' + ", group='" + this.f37664f + '\'' + ", identifier='" + this.f37665g + '\'' + ", name=" + this.f37666h + ", sound=" + this.f37667i + ", importance=" + this.f37668j + ", lightColor=" + this.f37669k + ", lockscreenVisibility=" + this.f37670l + ", vibrationPattern=" + Arrays.toString(this.f37671m) + '}';
    }

    public NotificationChannelCompat(@NonNull String str, @NonNull CharSequence charSequence, int i10) {
        this.f37665g = str;
        this.f37666h = charSequence;
        this.f37668j = i10;
    }
}
