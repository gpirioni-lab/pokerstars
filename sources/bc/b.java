package bc;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0003B/\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0003\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lbc/b;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "sessionId", "b", "d", "visitorId", "pageId", "", "Lbc/a;", "Ljava/util/List;", "()Ljava/util/List;", "setEngagementDetailsList", "(Ljava/util/List;)V", "engagementDetailsList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "e", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f20592e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f20593a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f20594b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f20595c;

    /* renamed from: d  reason: collision with root package name */
    private List<a> f20596d;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lbc/b$a;", "", "", "engagementJson", "Lbc/b;", "a", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull String str) {
            ArrayList arrayList;
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(d.f20599a);
            String string2 = jSONObject.getString(d.f20600b);
            String string3 = jSONObject.getString(d.f20601c);
            JSONArray optJSONArray = jSONObject.optJSONArray(d.f20602d);
            if (optJSONArray != null) {
                arrayList = new ArrayList(optJSONArray.length());
                int length = optJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(a.f20584h.a(optJSONArray.getJSONObject(i10)));
                }
            } else {
                arrayList = null;
            }
            return new b(string, string2, string3, arrayList);
        }
    }

    public b(@NotNull String str, @NotNull String str2, @NotNull String str3, List<a> list) {
        this.f20593a = str;
        this.f20594b = str2;
        this.f20595c = str3;
        this.f20596d = list;
    }

    public final List<a> a() {
        return this.f20596d;
    }

    @NotNull
    public final String b() {
        return this.f20595c;
    }

    @NotNull
    public final String c() {
        return this.f20593a;
    }

    @NotNull
    public final String d() {
        return this.f20594b;
    }
}
