package sb;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import n8.e;
import n8.g;
import n8.h;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002\u001a\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007*\u00020\u0006H\u0000¨\u0006\t"}, d2 = {"Landroid/content/Context;", "Landroid/content/SharedPreferences;", "b", "Lorg/json/JSONObject;", "Ln8/e;", "c", "Lorg/json/JSONArray;", "", "d", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class d {

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "key", "type", "Landroid/net/Uri;", "b", "(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;"}, k = 3, mv = {1, 6, 0})
    static final class a extends t implements Function2<String, String, Uri> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Context f28115l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(2);
            this.f28115l = context;
        }

        @NotNull
        /* renamed from: b */
        public final Uri invoke(@NotNull String str, @NotNull String str2) {
            return vb.c.a(this.f28115l, str, str2);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "b", "(I)Lorg/json/JSONObject;"}, k = 3, mv = {1, 6, 0})
    static final class b extends t implements Function1<Integer, JSONObject> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ JSONArray f28116l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(JSONArray jSONArray) {
            super(1);
            this.f28116l = jSONArray;
        }

        public final JSONObject b(int i10) {
            return this.f28116l.getJSONObject(i10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "it", "Ln8/e;", "a", "(Lorg/json/JSONObject;)Ln8/e;"}, k = 3, mv = {1, 6, 0})
    static final class c extends t implements Function1<JSONObject, e> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f28117l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final e invoke(JSONObject jSONObject) {
            return d.c(jSONObject);
        }
    }

    @NotNull
    public static final SharedPreferences b(@NotNull Context context) {
        a aVar = new a(context);
        return new tb.c(new vb.a(context.getContentResolver(), aVar), new vb.b(context.getContentResolver(), aVar));
    }

    /* access modifiers changed from: private */
    public static final e c(JSONObject jSONObject) {
        h hVar;
        String optString = jSONObject.optString("action.text");
        String optString2 = jSONObject.optString("action.value");
        JSONArray optJSONArray = jSONObject.optJSONArray("action.metadata");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("action.style");
        if (optJSONObject != null) {
            hVar = g.a(optJSONObject);
        } else {
            hVar = null;
        }
        return new e(optString, optString2, optJSONArray, hVar);
    }

    @NotNull
    public static final List<e> d(@NotNull JSONArray jSONArray) {
        return q.I(q.B(q.B(z.V(m.r(0, jSONArray.length())), new b(jSONArray)), c.f28117l));
    }
}
