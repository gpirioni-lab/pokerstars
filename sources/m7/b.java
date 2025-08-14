package m7;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.liveperson.infra.i;
import com.liveperson.infra.u;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c;
import s9.h0;

public class b {

    public static class a {
        public static String a() {
            try {
                InputStream openRawResource = c.f().openRawResource(u.runtime_configuration_keys);
                byte[] bArr = new byte[openRawResource.available()];
                openRawResource.read(bArr);
                openRawResource.close();
                return new String(bArr, StandardCharsets.UTF_8);
            } catch (IOException e10) {
                u7.c.f17176a.e("Configuration", r7.a.ERR_00000033, "IOException while loading configurationKeys from disk.", e10);
                return null;
            }
        }
    }

    public static void a() {
        d().edit().clear().apply();
    }

    public static boolean b(int i10) throws Resources.NotFoundException {
        return d().getBoolean(String.valueOf(i10), i.instance.getApplicationContext().getResources().getBoolean(i10));
    }

    private static Set<String> c() {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONObject(a.a()).getJSONArray("runtimeConfigurationKeys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                hashSet.add(jSONArray.getString(i10));
            }
        } catch (JSONException e10) {
            u7.c.f17176a.e("Configuration", r7.a.ERR_00000032, "JSONException while parsing configurationKeys JSON.", e10);
        }
        return hashSet;
    }

    private static SharedPreferences d() {
        return i.instance.getApplicationContext().getSharedPreferences("lp_runtime_config", 0);
    }

    public static float e(int i10) {
        return f(i10, 1);
    }

    public static float f(int i10, int i11) {
        float f10;
        Context applicationContext = i.instance.getApplicationContext();
        try {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("lp_runtime_config", 0);
            if (i11 == 0) {
                f10 = applicationContext.getResources().getDimension(i10);
            } else if (i11 == 1) {
                h0 h0Var = h0.f27888a;
                f10 = h0.a(applicationContext.getResources().getDimension(i10), applicationContext);
            } else if (i11 != 2) {
                u7.c.f17176a.p("Configuration", "not supported unit");
                f10 = 0.0f;
            } else {
                h0 h0Var2 = h0.f27888a;
                f10 = h0.b(applicationContext.getResources().getDimension(i10), applicationContext);
            }
            return sharedPreferences.getFloat(String.valueOf(i10), f10);
        } catch (Resources.NotFoundException e10) {
            u7.c.f17176a.e("Configuration", r7.a.ERR_0000002F, "getDimension: ", e10);
            return -1.0f;
        }
    }

    public static int g(int i10) throws Resources.NotFoundException {
        return d().getInt(String.valueOf(i10), i.instance.getApplicationContext().getResources().getInteger(i10));
    }

    public static String h(int i10) throws Resources.NotFoundException {
        return d().getString(String.valueOf(i10), i.instance.getApplicationContext().getResources().getString(i10));
    }

    public static HashMap<Integer, String> i(Class<?> cls) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        if (cls == null) {
            return hashMap;
        }
        try {
            Field[] fields = cls.getFields();
            Set<String> c10 = c();
            for (Field field : fields) {
                if (field != null) {
                    int i10 = field.getInt((Object) null);
                    if (c10.contains(field.getName())) {
                        hashMap.put(Integer.valueOf(i10), field.getName());
                    }
                }
            }
        } catch (Exception e10) {
            u7.c.f17176a.e("Configuration", r7.a.ERR_00000031, "Failed to generate key-value map.", e10);
        }
        return hashMap;
    }
}
