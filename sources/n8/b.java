package n8;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n7.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.m;
import u7.c;

public final class b implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f18722a;

    /* renamed from: b  reason: collision with root package name */
    private int f18723b;

    /* renamed from: c  reason: collision with root package name */
    private List<e> f18724c;

    /* renamed from: d  reason: collision with root package name */
    private C0264b f18725d;

    class a implements Parcelable.Creator {
        a() {
        }

        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* renamed from: n8.b$b  reason: collision with other inner class name */
    public enum C0264b {
        FIRST_TIME_CONVERSATION,
        EVERY_CONVERSATION;

        public static C0264b fromOrdinal(int i10) {
            return values()[i10];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static boolean e(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Objects.requireNonNull(str);
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("replies");
            if (optJSONArray == null || optJSONArray.length() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            c.f17176a.q("LPWelcomeMessage", "getJsonString: error parsing quick reply json", e10);
            return false;
        }
    }

    public C0264b a() {
        return this.f18725d;
    }

    public List<e> b() {
        return Collections.unmodifiableList(this.f18724c);
    }

    public String c(boolean z10) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (e next : this.f18724c) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SessionDescription.ATTR_TYPE, "button");
                jSONObject.put("tooltip", next.a());
                jSONObject.put("title", next.a());
                JSONObject jSONObject2 = new JSONObject();
                if (z10) {
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(SessionDescription.ATTR_TYPE, "publishText");
                    jSONObject3.put("text", next.d());
                    jSONArray2.put(jSONObject3);
                    jSONObject2.put("actions", jSONArray2);
                    if (next.b() != null) {
                        jSONObject2.put(TtmlNode.TAG_METADATA, next.b());
                    }
                }
                h c10 = next.c();
                if (c10 != null) {
                    jSONObject.put(TtmlNode.TAG_STYLE, g.d(c10));
                }
                jSONObject.put("click", jSONObject2);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(SessionDescription.ATTR_TYPE, "quickReplies");
            jSONObject4.put("itemsPerRow", this.f18723b);
            jSONObject4.put("replies", jSONArray);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("quick_replies_key", jSONObject4);
            jSONObject5.put("timestamp_key", System.currentTimeMillis());
            jSONObject5.put("originator_id_key", "originatorId");
            jSONObject5.put("sequence_key", -4);
            jSONObject5.put("show_key", true);
            return e.b(m.VERSION_1, jSONObject5.toString());
        } catch (JSONException e10) {
            c.f17176a.e("LPWelcomeMessage", r7.a.ERR_00000042, "Error when parsing json for welcome message quick replies", e10);
            return "";
        }
    }

    public String d() {
        return this.f18722a;
    }

    public int describeContents() {
        return 0;
    }

    public void f(C0264b bVar) {
        this.f18725d = bVar;
    }

    public void g(@NonNull List<e> list) throws Exception {
        if (list.size() <= 24) {
            for (e next : list) {
                if (next.a().length() > 25) {
                    c.f17176a.d("LPWelcomeMessage", r7.a.ERR_00000040, "Maximum number of characters is 25");
                    throw new Exception("Maximum number of characters is 25");
                } else if (next.a().trim().length() >= 1) {
                    this.f18724c.add(next);
                    if (this.f18724c.size() == 24) {
                        return;
                    }
                } else {
                    c.f17176a.d("LPWelcomeMessage", r7.a.ERR_00000041, "Minimum number of characters is 1");
                    throw new Exception("Minimum number of characters is 1");
                }
            }
            return;
        }
        c.f17176a.d("LPWelcomeMessage", r7.a.ERR_0000003F, "Maximum number of quick replies is 24");
        throw new Exception("Maximum number of quick replies is 24");
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18722a);
        parcel.writeInt(this.f18723b);
        parcel.writeList(this.f18724c);
        parcel.writeInt(this.f18725d.ordinal());
    }

    public b(String str) {
        this.f18722a = str;
        this.f18723b = 8;
        this.f18724c = new ArrayList();
        this.f18725d = C0264b.FIRST_TIME_CONVERSATION;
    }

    private b(Parcel parcel) {
        this.f18722a = parcel.readString();
        this.f18723b = parcel.readInt();
        List<e> list = this.f18724c;
        if (list == null) {
            this.f18724c = new ArrayList();
        } else {
            list.clear();
        }
        parcel.readList(this.f18724c, b.class.getClassLoader());
        this.f18725d = C0264b.values()[parcel.readInt()];
    }
}
