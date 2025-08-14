package y9;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import w9.c;

public class a extends b {

    /* renamed from: j  reason: collision with root package name */
    private int f28877j;

    public a(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f28877j = jSONObject.optInt(StyleConstants.PropertyNames.PADDING, 0);
    }

    public void a(aa.a aVar) {
        aVar.e(this);
    }

    public int h() {
        return this.f28877j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + "{\n");
        sb2.append("Elements[\n");
        List<c> list = this.f28878h;
        if (list != null) {
            for (c cVar : list) {
                sb2.append(cVar.toString());
            }
        }
        sb2.append("]\n");
        sb2.append("}\n");
        return sb2.toString();
    }
}
