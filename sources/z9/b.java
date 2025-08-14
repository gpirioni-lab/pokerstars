package z9;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import w9.d;
import x9.e;
import y9.c;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lz9/b;", "", "a", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f28913a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lz9/b$a;", "", "Lorg/json/JSONObject;", "jsonObject", "Lw9/d;", "b", "", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return false;
            }
            try {
                String string = jSONObject.getString(SessionDescription.ATTR_TYPE);
                if ((Intrinsics.a("vertical", string) || Intrinsics.a("horizontal", string)) && jSONObject.getJSONArray("elements").length() == 0) {
                    return true;
                }
                return false;
            } catch (JSONException e10) {
                ba.a aVar = ba.a.f20422b;
                aVar.e("ElementParser", "parse: Error parsing json. Either missing mandatory element or incorrect json. jsonObject: " + e10);
                return false;
            }
        }

        public final d b(JSONObject jSONObject) {
            String str;
            if (jSONObject != null) {
                try {
                    str = jSONObject.getString(SessionDescription.ATTR_TYPE);
                } catch (JSONException e10) {
                    ba.a.f20422b.e("ElementParser", "parse: Error parsing json. Either missing mandatory element or incorrect json. jsonObject: " + e10);
                    return null;
                }
            } else {
                str = null;
            }
            if (str != null) {
                switch (str.hashCode()) {
                    case -1984141450:
                        if (str.equals("vertical")) {
                            return new c(jSONObject);
                        }
                        break;
                    case -1377687758:
                        if (str.equals("button")) {
                            return new x9.a(jSONObject);
                        }
                        break;
                    case 107868:
                        if (str.equals("map")) {
                            return new x9.d(jSONObject);
                        }
                        break;
                    case 2908512:
                        if (str.equals("carousel")) {
                            return new y9.a(jSONObject);
                        }
                        break;
                    case 3556653:
                        if (str.equals("text")) {
                            return new e(jSONObject);
                        }
                        break;
                    case 100313435:
                        if (str.equals("image")) {
                            return new x9.c(jSONObject);
                        }
                        break;
                    case 169422427:
                        if (str.equals("quickReplies")) {
                            return new y9.d(jSONObject);
                        }
                        break;
                    case 1387629604:
                        if (str.equals("horizontal")) {
                            return new c(jSONObject);
                        }
                        break;
                }
            }
            return null;
        }
    }
}
