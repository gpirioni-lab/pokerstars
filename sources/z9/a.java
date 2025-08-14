package z9;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v9.b;
import v9.c;
import v9.d;
import v9.e;

public class a {
    public static List<v9.a> a(JSONArray jSONArray, @Nullable JSONArray jSONArray2) {
        Object obj;
        if (jSONArray == null) {
            ba.a.f20422b.e("ActionParser", "parse: empty json");
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString(SessionDescription.ATTR_TYPE);
                char c10 = 65535;
                switch (string.hashCode()) {
                    case -614648100:
                        if (string.equals("publishText")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 3321850:
                        if (string.equals("link")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 435546588:
                        if (string.equals("datePicker")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case 1327845235:
                        if (string.equals("scheduleSlotList")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case 2102494577:
                        if (string.equals("navigate")) {
                            c10 = 1;
                            break;
                        }
                        break;
                }
                if (c10 == 0) {
                    obj = new c(jSONObject);
                } else if (c10 == 1) {
                    obj = new d(jSONObject);
                } else if (c10 == 2) {
                    obj = new e(jSONObject, jSONArray2);
                } else if (c10 != 3 && c10 != 4) {
                    return null;
                } else {
                    obj = new b(jSONObject);
                }
                arrayList.add(obj);
            }
            return arrayList;
        } catch (JSONException e10) {
            ba.a aVar = ba.a.f20422b;
            aVar.e("ActionParser", "parse: error parsing action. Return null " + e10);
            return null;
        }
    }
}
