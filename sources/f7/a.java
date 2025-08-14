package f7;

import org.json.JSONObject;
import u7.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f18435a = -1;

    /* renamed from: b  reason: collision with root package name */
    public String f18436b;

    /* renamed from: c  reason: collision with root package name */
    public d f18437c;

    /* renamed from: d  reason: collision with root package name */
    private C0257a f18438d = C0257a.NO_VALUE;

    /* renamed from: f7.a$a  reason: collision with other inner class name */
    public enum C0257a {
        NO_VALUE(-1),
        NOT_SHOWN(0),
        SHOWN(1),
        NO_NEED_TO_SHOW(2);
        
        private final int csatValue;

        private C0257a(int i10) {
            this.csatValue = i10;
        }

        public static C0257a parse(int i10) {
            for (C0257a aVar : values()) {
                if (aVar.csatValue == i10) {
                    return aVar;
                }
            }
            return NO_VALUE;
        }

        public int getValue() {
            return this.csatValue;
        }
    }

    public a(JSONObject jSONObject) {
        String str;
        int i10 = -1;
        JSONObject optJSONObject = jSONObject.optJSONObject("csat");
        if (optJSONObject != null && !jSONObject.isNull("csat")) {
            this.f18435a = !optJSONObject.isNull("csatRate") ? optJSONObject.optInt("csatRate", -1) : i10;
            String str2 = null;
            if (optJSONObject.isNull("csatResolutionConfirmation")) {
                str = null;
            } else {
                str = optJSONObject.optString("csatResolutionConfirmation", (String) null);
            }
            this.f18436b = str;
            this.f18437c = d.get(!optJSONObject.isNull("status") ? optJSONObject.optString("status", (String) null) : str2);
        }
        a();
    }

    private void a() {
        if (this.f18435a > 0 || this.f18437c == d.SKIPPED || this.f18436b != null) {
            this.f18438d = C0257a.SHOWN;
        } else {
            this.f18438d = C0257a.NOT_SHOWN;
        }
    }

    public C0257a b() {
        c cVar = c.f17176a;
        cVar.a("CSAT", "CSAT state = " + this.f18438d.name());
        return this.f18438d;
    }
}
