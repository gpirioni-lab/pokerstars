package gb;

import a7.a;
import com.liveperson.api.response.model.e;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class y3 {

    /* renamed from: a  reason: collision with root package name */
    public String f25977a;

    /* renamed from: b  reason: collision with root package name */
    private int f25978b = 0;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<e> f25979c = null;

    public y3(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("_responseMetadata")) {
                c.f17176a.a("IncaGetConversationsListResponse", "Missing _responseMetadata field. This could be a new user.");
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("_responseMetadata");
            this.f25978b = jSONObject2.optInt("count");
            JSONObject optJSONObject = jSONObject2.optJSONObject("next");
            if (optJSONObject != null) {
                this.f25977a = optJSONObject.optString("href");
            }
            JSONArray jSONArray = jSONObject.getJSONArray("conversationHistoryMetadataRecords");
            this.f25979c = new ArrayList<>(jSONArray.length());
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                try {
                    this.f25979c.add(new e(jSONObject3));
                } catch (a e10) {
                    c cVar = c.f17176a;
                    cVar.q("IncaGetConversationsListResponse", "Failed to create new ConversationINCADetails from conversation: " + cVar.m(jSONObject3), e10);
                }
            }
        } catch (JSONException e11) {
            c.f17176a.e("IncaGetConversationsListResponse", r7.a.ERR_000000D1, "Failed to parse INCA response details.", e11);
        }
    }

    public ArrayList<e> a() {
        return this.f25979c;
    }

    public int b() {
        return this.f25978b;
    }
}
