package ig;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import qg.i;
import rg.c;
import rg.d;

public class h extends c {

    /* renamed from: n  reason: collision with root package name */
    private static final String f38740n = "h";
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final String f38741c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final String f38742d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public String f38743e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public String f38744f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public String f38745g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public String f38746h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public String f38747i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public String f38748j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public String f38749k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    public String f38750l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public String f38751m;

    public h(@NonNull String str) {
        this(str, (UUID) null);
    }

    @NonNull
    public static h k(@NonNull Activity activity) {
        String localClassName = activity.getLocalClassName();
        String n10 = n(activity);
        return new h(o(localClassName, n10)).i(localClassName).j(n10).l((String) null).m((String) null).q(localClassName).p((String) null);
    }

    @Nullable
    private static String n(Activity activity) {
        Class<?> cls = activity.getClass();
        try {
            Object obj = cls.getField("snowplowScreenId").get(activity);
            if (obj instanceof String) {
                return (String) obj;
            }
            i.b(f38740n, String.format("The value of field `snowplowScreenId` on Activity `%s` has to be a String.", new Object[]{cls.getSimpleName()}), new Object[0]);
            return null;
        } catch (NoSuchFieldException e10) {
            i.a(f38740n, String.format("Field `snowplowScreenId` not found on Activity `%s`.", new Object[]{cls.getSimpleName()}), e10);
            return null;
        } catch (Exception e11) {
            String str = f38740n;
            i.b(str, "Error retrieving value of field `snowplowScreenId`: " + e11.getMessage(), e11);
            return null;
        }
    }

    @NonNull
    private static String o(@Nullable String str, @Nullable String str2) {
        if (str != null && str.length() > 0) {
            return str;
        }
        if (str2 == null || str2.length() <= 0) {
            return mpsrvConstants.PYRStatusUnknown;
        }
        return str2;
    }

    @NonNull
    public Map<String, Object> e() {
        HashMap hashMap = new HashMap();
        hashMap.put(TtmlNode.ATTR_ID, this.f38742d);
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f38741c);
        String str = this.f38743e;
        if (str != null) {
            hashMap.put(SessionDescription.ATTR_TYPE, str);
        }
        String str2 = this.f38745g;
        if (str2 != null) {
            hashMap.put("previousId", str2);
        }
        String str3 = this.f38744f;
        if (str3 != null) {
            hashMap.put("previousName", str3);
        }
        String str4 = this.f38746h;
        if (str4 != null) {
            hashMap.put("previousType", str4);
        }
        String str5 = this.f38747i;
        if (str5 != null) {
            hashMap.put("transitionType", str5);
        }
        return hashMap;
    }

    @NonNull
    public String h() {
        return "iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0";
    }

    @NonNull
    public h i(@Nullable String str) {
        this.f38750l = str;
        return this;
    }

    @NonNull
    public h j(@Nullable String str) {
        this.f38751m = str;
        return this;
    }

    @NonNull
    public h l(@Nullable String str) {
        this.f38748j = str;
        return this;
    }

    @NonNull
    public h m(@Nullable String str) {
        this.f38749k = str;
        return this;
    }

    @NonNull
    public h p(@Nullable String str) {
        this.f38747i = str;
        return this;
    }

    @NonNull
    public h q(@Nullable String str) {
        this.f38743e = str;
        return this;
    }

    public h(@NonNull String str, @Nullable UUID uuid) {
        c.b(str);
        c.a(!str.isEmpty(), "Name cannot be empty.");
        this.f38741c = str;
        if (uuid != null) {
            this.f38742d = uuid.toString();
        } else {
            this.f38742d = d.j();
        }
    }
}
