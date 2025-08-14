package fa;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sk.z;
import u9.j;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u001a\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006*\u00020\u0005H\u0001\u001a\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0003H\u0001\u001a\u001c\u0010\u0012\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u001a$\u0010\u0015\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u001a&\u0010\u0017\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0001\u001a\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a\"\u001e\u0010 \u001a\u00020\u0010*\u00020\u00008@X\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\"\u001e\u0010$\u001a\u00020\u0013*\u00020\u00008@X\u0004¢\u0006\f\u0012\u0004\b#\u0010\u001f\u001a\u0004\b!\u0010\"\"\u001e\u0010\u0011\u001a\u00020\u0010*\u00020\u00008@X\u0004¢\u0006\f\u0012\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010\u001d\" \u0010*\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0004¢\u0006\f\u0012\u0004\b)\u0010\u001f\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lorg/json/JSONObject;", "Landroid/content/Context;", "context", "", "j", "Lorg/json/JSONArray;", "Lkotlin/sequences/Sequence;", "", "kotlin.jvm.PlatformType", "b", "key", "m", "a", "accessibilityTitle", "c", "title", "", "hasLink", "d", "", "resId", "f", "link", "e", "", "l", "Ljava/util/List;", "ALLOWED_EMPTY_ANNOUNCEMENT_TYPES", "k", "(Lorg/json/JSONObject;)Z", "isCarousel$annotations", "(Lorg/json/JSONObject;)V", "isCarousel", "g", "(Lorg/json/JSONObject;)I", "elementsCount$annotations", "elementsCount", "h", "hasLink$annotations", "i", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "linkElement$annotations", "linkElement", "lp_structured_content_release"}, k = 2, mv = {1, 4, 0})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f25309a = r.m("map", "image");

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/sequences/k;", "", "kotlin.jvm.PlatformType", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    @kotlin.coroutines.jvm.internal.f(c = "com.liveperson.lp_structured_content.utils.StructuredContentAccessibilityUtilsKt$asSequence$1", f = "StructuredContentAccessibilityUtils.kt", l = {47}, m = "invokeSuspend")
    static final class a extends k implements Function2<kotlin.sequences.k<? super Object>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: r  reason: collision with root package name */
        private kotlin.sequences.k f25310r;

        /* renamed from: s  reason: collision with root package name */
        Object f25311s;

        /* renamed from: t  reason: collision with root package name */
        int f25312t;

        /* renamed from: u  reason: collision with root package name */
        int f25313u;

        /* renamed from: v  reason: collision with root package name */
        int f25314v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ JSONArray f25315w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(JSONArray jSONArray, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f25315w = jSONArray;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f25315w, dVar);
            aVar.f25310r = (kotlin.sequences.k) obj;
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((a) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0032  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f25314v
                r2 = 1
                if (r1 == 0) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                int r1 = r6.f25313u
                int r3 = r6.f25312t
                java.lang.Object r4 = r6.f25311s
                kotlin.sequences.k r4 = (kotlin.sequences.k) r4
                sk.u.b(r7)
                r7 = r6
                goto L_0x0047
            L_0x0018:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0020:
                sk.u.b(r7)
                kotlin.sequences.k r7 = r6.f25310r
                r1 = 0
                org.json.JSONArray r3 = r6.f25315w
                int r3 = r3.length()
                r4 = r7
                r1 = r3
                r3 = 0
                r7 = r6
            L_0x0030:
                if (r3 >= r1) goto L_0x0049
                org.json.JSONArray r5 = r7.f25315w
                java.lang.Object r5 = r5.opt(r3)
                r7.f25311s = r4
                r7.f25312t = r3
                r7.f25313u = r1
                r7.f25314v = r2
                java.lang.Object r5 = r4.c(r5, r7)
                if (r5 != r0) goto L_0x0047
                return r0
            L_0x0047:
                int r3 = r3 + r2
                goto L_0x0030
            L_0x0049:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: fa.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "L;", "it", "", "invoke", "(L;)Z", "kotlin/Any", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class b extends t implements Function1<Object, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f25316l = new b();

        public b() {
            super(1);
        }

        public final boolean a(Object obj) {
            return obj instanceof JSONObject;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a(obj));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lorg/json/JSONObject;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lorg/json/JSONObject;)Ljava/lang/String;"}, k = 3, mv = {1, 4, 0})
    /* renamed from: fa.c$c  reason: collision with other inner class name */
    static final class C0364c extends t implements Function1<JSONObject, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0364c f25317l = new C0364c();

        C0364c() {
            super(1);
        }

        /* renamed from: a */
        public final String invoke(@NotNull JSONObject jSONObject) {
            return jSONObject.optString(SessionDescription.ATTR_TYPE);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "L;", "it", "", "invoke", "(L;)Z", "kotlin/Any", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class d extends t implements Function1<Object, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f25318l = new d();

        public d() {
            super(1);
        }

        public final boolean a(Object obj) {
            return obj instanceof JSONObject;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a(obj));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "L;", "it", "", "invoke", "(L;)Z", "kotlin/Any", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class e extends t implements Function1<Object, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f25319l = new e();

        public e() {
            super(1);
        }

        public final boolean a(Object obj) {
            return obj instanceof JSONObject;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a(obj));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lorg/json/JSONObject;", "it", "", "", "a", "(Lorg/json/JSONObject;)Ljava/util/List;"}, k = 3, mv = {1, 4, 0})
    static final class f extends t implements Function1<JSONObject, List<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Context f25320l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(1);
            this.f25320l = context;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> invoke(@NotNull JSONObject jSONObject) {
            return c.l(jSONObject, this.f25320l);
        }
    }

    @NotNull
    @VisibleForTesting
    public static final String a(@NotNull JSONObject jSONObject, @NotNull Context context) {
        List<String> l10 = l(jSONObject, context);
        ArrayList arrayList = new ArrayList();
        for (T next : l10) {
            if (!r.E((String) next)) {
                arrayList.add(next);
            }
        }
        return z.r0(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
    }

    @NotNull
    @VisibleForTesting
    public static final Sequence<Object> b(@NotNull JSONArray jSONArray) {
        return m.b(new a(jSONArray, (kotlin.coroutines.d) null));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0058, code lost:
        if (r0.equals("link") != false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return r5 + ", " + r4.getString(u9.j.lp_accessibility_sc_link);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (r0.equals("navigate") != false) goto L_0x005a;
     */
    @org.jetbrains.annotations.NotNull
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String c(@org.jetbrains.annotations.NotNull org.json.JSONObject r3, @org.jetbrains.annotations.NotNull android.content.Context r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            java.lang.String r0 = "type"
            java.lang.String r0 = r3.optString(r0)
            if (r0 != 0) goto L_0x000a
            goto L_0x0097
        L_0x000a:
            int r1 = r0.hashCode()
            java.lang.String r2 = ", "
            switch(r1) {
                case -1377687758: goto L_0x0086;
                case 107868: goto L_0x0073;
                case 3321850: goto L_0x0052;
                case 3556653: goto L_0x0031;
                case 100313435: goto L_0x001e;
                case 2102494577: goto L_0x0015;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x0097
        L_0x0015:
            java.lang.String r3 = "navigate"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0097
            goto L_0x005a
        L_0x001e:
            java.lang.String r1 = "image"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0097
            int r0 = u9.j.lp_accessibility_sc_image
            org.json.JSONObject r3 = i(r3)
            java.lang.String r3 = e(r4, r0, r5, r3)
            goto L_0x0099
        L_0x0031:
            java.lang.String r3 = "text"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0097
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r0 = u9.j.lp_accessibility_sc_text
            java.lang.String r4 = r4.getString(r0)
            r3.append(r4)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto L_0x0099
        L_0x0052:
            java.lang.String r3 = "link"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0097
        L_0x005a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r2)
            int r5 = u9.j.lp_accessibility_sc_link
            java.lang.String r4 = r4.getString(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L_0x0099
        L_0x0073:
            java.lang.String r1 = "map"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0097
            int r0 = u9.j.lp_accessibility_sc_map
            boolean r3 = h(r3)
            java.lang.String r3 = f(r4, r0, r5, r3)
            goto L_0x0099
        L_0x0086:
            java.lang.String r1 = "button"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0097
            boolean r3 = h(r3)
            java.lang.String r3 = d(r4, r5, r3)
            goto L_0x0099
        L_0x0097:
            java.lang.String r3 = ""
        L_0x0099:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.c.c(org.json.JSONObject, android.content.Context, java.lang.String):java.lang.String");
    }

    @NotNull
    @VisibleForTesting
    public static final String d(@NotNull Context context, @NotNull String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", ");
        if (z10) {
            sb2.append(context.getString(j.lp_accessibility_sc_link));
        } else {
            sb2.append(context.getString(j.f28418c));
        }
        return sb2.toString();
    }

    @NotNull
    @VisibleForTesting
    public static final String e(@NotNull Context context, int i10, @NotNull String str, JSONObject jSONObject) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(i10));
        String str3 = null;
        if (!r.E(str)) {
            if (jSONObject != null) {
                str2 = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            } else {
                str2 = null;
            }
            if (!Intrinsics.a(str, str2)) {
                sb2.append(", ");
                sb2.append(str);
            }
        }
        if (jSONObject != null) {
            sb2.append(", ");
            String optString = jSONObject.optString(SessionDescription.ATTR_TYPE);
            if (optString != null) {
                int hashCode = optString.hashCode();
                if (hashCode != 3321850) {
                    if (hashCode == 2102494577 && optString.equals("navigate") && (str3 = m(jSONObject, AppMeasurementSdk.ConditionalUserProperty.NAME)) == null) {
                        str3 = jSONObject.optString("la") + ' ' + jSONObject.optString("lo");
                    }
                } else if (optString.equals("link") && (str3 = m(jSONObject, AppMeasurementSdk.ConditionalUserProperty.NAME)) == null) {
                    str3 = m(jSONObject, "uri");
                }
            }
            if (str3 == null) {
                str3 = context.getString(j.lp_accessibility_sc_link);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    @NotNull
    @VisibleForTesting
    public static final String f(@NotNull Context context, int i10, @NotNull String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(i10));
        if (!r.E(str)) {
            sb2.append(", ");
            sb2.append(str);
        }
        if (z10) {
            sb2.append(", ");
            sb2.append(context.getString(j.lp_accessibility_sc_link));
        }
        return sb2.toString();
    }

    public static final int g(@NotNull JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("elements");
        if (optJSONArray != null) {
            return optJSONArray.length();
        }
        return 0;
    }

    public static final boolean h(@NotNull JSONObject jSONObject) {
        JSONArray optJSONArray;
        Sequence<Object> b10;
        boolean z10;
        JSONObject optJSONObject = jSONObject.optJSONObject("click");
        if (!(optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("actions")) == null || (b10 = b(optJSONArray)) == null)) {
            Sequence r10 = q.r(b10, b.f25316l);
            if (r10 != null) {
                Sequence<String> B = q.B(r10, C0364c.f25317l);
                if (B != null) {
                    for (String str : B) {
                        if (Intrinsics.a(str, "link") || Intrinsics.a(str, "navigate")) {
                            z10 = true;
                            continue;
                        } else {
                            z10 = false;
                            continue;
                        }
                        if (z10) {
                            return true;
                        }
                    }
                }
            } else {
                throw new z("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
            }
        }
        return false;
    }

    public static final JSONObject i(@NotNull JSONObject jSONObject) {
        JSONArray optJSONArray;
        Sequence<Object> b10;
        JSONObject optJSONObject = jSONObject.optJSONObject("click");
        if (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("actions")) == null || (b10 = b(optJSONArray)) == null) {
            return null;
        }
        Sequence r10 = q.r(b10, d.f25318l);
        if (r10 != null) {
            return (JSONObject) q.u(r10);
        }
        throw new z("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
    }

    @NotNull
    public static final String j(@NotNull JSONObject jSONObject, @NotNull Context context) throws JSONException {
        int g10 = g(jSONObject);
        if (!k(jSONObject)) {
            return context.getString(j.lp_sc_single_element, new Object[]{a(jSONObject, context)});
        } else if (g10 < 1) {
            return context.getString(j.lp_sc_single_element, new Object[]{a(jSONObject, context)});
        } else {
            return context.getString(j.lp_sc_plural_elements, new Object[]{Integer.valueOf(g10)});
        }
    }

    public static final boolean k(@NotNull JSONObject jSONObject) {
        return Intrinsics.a(jSONObject.optString(SessionDescription.ATTR_TYPE), "carousel");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b6, code lost:
        if (r5 != null) goto L_0x00c5;
     */
    @org.jetbrains.annotations.NotNull
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<java.lang.String> l(@org.jetbrains.annotations.NotNull org.json.JSONObject r5, @org.jetbrains.annotations.NotNull android.content.Context r6) {
        /*
            r0 = 3
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "tooltip"
            java.lang.String r1 = r5.optString(r1)
            r2 = 0
            r0[r2] = r1
            java.lang.String r1 = "title"
            java.lang.String r1 = r5.optString(r1)
            r2 = 1
            r0[r2] = r1
            java.lang.String r1 = "text"
            java.lang.String r1 = r5.optString(r1)
            r3 = 2
            r0[r3] = r1
            java.util.List r0 = kotlin.collections.r.m(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x002b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0043
            java.lang.Object r3 = r0.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = kotlin.text.r.E(r4)
            r4 = r4 ^ r2
            if (r4 == 0) goto L_0x002b
            r1.add(r3)
            goto L_0x002b
        L_0x0043:
            java.util.List r0 = kotlin.collections.z.M0(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0056:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x006a
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = c(r5, r6, r2)
            r1.add(r2)
            goto L_0x0056
        L_0x006a:
            java.util.List r0 = kotlin.collections.z.V0(r1)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x008b
            java.util.List<java.lang.String> r1 = f25309a
            java.lang.String r2 = "type"
            java.lang.String r2 = r5.optString(r2)
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x008b
            java.lang.String r1 = ""
            java.lang.String r1 = c(r5, r6, r1)
            r0.add(r1)
        L_0x008b:
            java.lang.String r1 = "elements"
            org.json.JSONArray r5 = r5.optJSONArray(r1)
            if (r5 == 0) goto L_0x00c1
            kotlin.sequences.Sequence r5 = b(r5)
            if (r5 == 0) goto L_0x00c1
            fa.c$e r1 = fa.c.e.f25319l
            kotlin.sequences.Sequence r5 = kotlin.sequences.q.r(r5, r1)
            if (r5 == 0) goto L_0x00b9
            fa.c$f r1 = new fa.c$f
            r1.<init>(r6)
            kotlin.sequences.Sequence r5 = kotlin.sequences.q.B(r5, r1)
            if (r5 == 0) goto L_0x00c1
            kotlin.sequences.Sequence r5 = kotlin.sequences.o.h(r5)
            if (r5 == 0) goto L_0x00c1
            java.util.List r5 = kotlin.sequences.q.I(r5)
            if (r5 == 0) goto L_0x00c1
            goto L_0x00c5
        L_0x00b9:
            sk.z r5 = new sk.z
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.sequences.Sequence<R>"
            r5.<init>(r6)
            throw r5
        L_0x00c1:
            java.util.List r5 = kotlin.collections.r.j()
        L_0x00c5:
            java.util.List r5 = kotlin.collections.z.C0(r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.c.l(org.json.JSONObject, android.content.Context):java.util.List");
    }

    public static final String m(@NotNull JSONObject jSONObject, @NotNull String str) {
        String optString = jSONObject.optString(str);
        if (!r.E(optString)) {
            return optString;
        }
        return null;
    }
}
