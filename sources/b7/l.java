package b7;

import androidx.annotation.Nullable;
import c7.f;
import com.google.android.gms.tagmanager.DataLayer;
import com.liveperson.api.response.model.h;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class l extends a {

    /* renamed from: b  reason: collision with root package name */
    private String f17257b;

    /* renamed from: c  reason: collision with root package name */
    private String f17258c;

    /* renamed from: d  reason: collision with root package name */
    private f f17259d;

    /* renamed from: e  reason: collision with root package name */
    private p8.b f17260e;

    /* renamed from: f  reason: collision with root package name */
    private String f17261f;

    /* renamed from: g  reason: collision with root package name */
    int[] f17262g;

    /* renamed from: h  reason: collision with root package name */
    private c f17263h;

    /* renamed from: i  reason: collision with root package name */
    private com.liveperson.api.response.model.c f17264i;

    /* renamed from: j  reason: collision with root package name */
    private String f17265j;

    /* renamed from: k  reason: collision with root package name */
    private h f17266k;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17267a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                b7.l$c[] r0 = b7.l.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17267a = r0
                b7.l$c r1 = b7.l.c.ContentEvent     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17267a     // Catch:{ NoSuchFieldError -> 0x001d }
                b7.l$c r1 = b7.l.c.ChatStateEvent     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f17267a     // Catch:{ NoSuchFieldError -> 0x0028 }
                b7.l$c r1 = b7.l.c.AcceptStatusEvent     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b7.l.a.<clinit>():void");
        }
    }

    public static class b extends d7.a<a> {

        /* renamed from: b  reason: collision with root package name */
        a f17268b = new a();

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f17269a;

            /* renamed from: b  reason: collision with root package name */
            public int f17270b;
        }

        public b(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            int optInt = jSONObject.optInt("code", -1);
            if (optInt == 200) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("body");
                if (jSONObject2 != null) {
                    this.f17268b.f17270b = jSONObject2.optInt("sequence", -1);
                }
            } else if (optInt == 400) {
                String string = jSONObject.getString("body");
                this.f17268b.f17270b = -1;
                if ("Bad Request, Conversation is close".equals(string)) {
                    this.f17268b.f17269a = 1;
                } else {
                    this.f17268b.f17269a = -1;
                }
            } else {
                a aVar = this.f17268b;
                aVar.f17270b = -1;
                aVar.f17269a = -1;
            }
        }

        public a a() {
            return this.f17268b;
        }
    }

    public enum c {
        ContentEvent,
        ChatStateEvent,
        AcceptStatusEvent
    }

    public l(String str, String str2, f fVar, c cVar, com.liveperson.api.response.model.c cVar2, String str3, @Nullable h hVar) {
        this.f17257b = str;
        this.f17258c = str2;
        this.f17259d = fVar;
        this.f17264i = cVar2;
        this.f17263h = cVar;
        this.f17265j = str3;
        this.f17266k = hVar;
    }

    public String a() {
        return "ms.PublishEvent";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dialogId", this.f17257b);
        jSONObject2.put("conversationId", this.f17258c);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(SessionDescription.ATTR_TYPE, this.f17263h.name());
        int i10 = a.f17267a[this.f17263h.ordinal()];
        if (i10 == 1) {
            jSONObject3.put("contentType", this.f17264i.getText());
            jSONObject3.put(WebComponentsConstants.StarsWebConstants.MESSAGE, this.f17259d.getMessage());
            jSONObject2.put("eventId", this.f17265j);
            h hVar = this.f17266k;
            if (hVar != null) {
                jSONObject.put(TtmlNode.TAG_METADATA, hVar.a());
            }
        } else if (i10 == 2) {
            jSONObject3.put("chatState", this.f17260e.name());
        } else if (i10 == 3) {
            jSONObject3.put("status", this.f17261f);
            JSONArray jSONArray = new JSONArray();
            for (int put : this.f17262g) {
                jSONArray.put(put);
            }
            jSONObject3.put("sequenceList", jSONArray);
            h hVar2 = this.f17266k;
            if (hVar2 != null) {
                jSONObject.put(TtmlNode.TAG_METADATA, hVar2.a());
            }
        }
        jSONObject2.put(DataLayer.EVENT_KEY, jSONObject3);
        jSONObject.put("body", jSONObject2);
    }

    public l(String str, String str2, c cVar, p8.b bVar) {
        this.f17257b = str;
        this.f17258c = str2;
        this.f17263h = cVar;
        this.f17260e = bVar;
    }

    public l(String str, String str2, c cVar, String str3, int[] iArr, @Nullable h hVar) {
        this.f17257b = str;
        this.f17258c = str2;
        this.f17263h = cVar;
        this.f17261f = str3;
        this.f17262g = iArr;
        this.f17266k = hVar;
    }
}
