package h8;

import android.content.Context;
import android.widget.ImageView;
import android.widget.Toast;
import b8.g0;
import com.squareup.picasso.e;
import com.squareup.picasso.u;
import ja.c;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.i0;
import y7.s;
import y7.y;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010$\u001a\u00020\u0019\u0012\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002XD¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u001e\u0010\"¨\u0006'"}, d2 = {"Lh8/d;", "Lga/b;", "", "f", "g", "Lorg/json/JSONObject;", "data", "d", "Lka/c;", "appointment", "b", "w", "Landroid/widget/ImageView;", "imageView", "", "imageUrl", "a", "Ljava/lang/String;", "brandId", "TAG", "Lja/a;", "c", "Lja/a;", "appointmentSchedulerLog", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "contextRef", "Lb8/g0;", "e", "Lb8/g0;", "getConversationViewCallback", "()Lb8/g0;", "(Lb8/g0;)V", "conversationViewCallback", "context", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class d implements ga.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f18513a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f18514b = "LPAppointmentSchedulerHandler";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ja.a f18515c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<Context> f18516d;

    /* renamed from: e  reason: collision with root package name */
    private g0 f18517e;

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"h8/d$a", "Lja/a;", "Lja/c;", "level", "", "message", "", "a", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements ja.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f18518a;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        /* renamed from: h8.d$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0261a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f18519a;

            static {
                int[] iArr = new int[c.values().length];
                iArr[c.VERBOSE.ordinal()] = 1;
                iArr[c.INFO.ordinal()] = 2;
                iArr[c.WARNING.ordinal()] = 3;
                iArr[c.ERROR.ordinal()] = 4;
                iArr[c.DEBUG.ordinal()] = 5;
                f18519a = iArr;
            }
        }

        a(d dVar) {
            this.f18518a = dVar;
        }

        public void a(@NotNull c cVar, @NotNull String str) {
            int i10 = C0261a.f18519a[cVar.ordinal()];
            if (i10 == 1) {
                u7.c.f17176a.n(this.f18518a.f18514b, str);
            } else if (i10 == 2) {
                u7.c.f17176a.i(this.f18518a.f18514b, str);
            } else if (i10 == 3) {
                u7.c.f17176a.p(this.f18518a.f18514b, str);
            } else if (i10 == 4) {
                u7.c.f17176a.d(this.f18518a.f18514b, r7.a.ERR_00000155, str);
            } else if (i10 != 5) {
                u7.c.f17176a.a(this.f18518a.f18514b, str);
            } else {
                u7.c.f17176a.a(this.f18518a.f18514b, str);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¨\u0006\b"}, d2 = {"h8/d$b", "Lcom/squareup/picasso/e;", "", "onSuccess", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements e {
        b() {
        }

        public void onError(@NotNull Exception exc) {
        }

        public void onSuccess() {
        }
    }

    public d(@NotNull Context context, @NotNull String str) {
        this.f18513a = str;
        this.f18516d = new WeakReference<>(context);
        this.f18515c = new a(this);
        f();
    }

    private final void f() {
        ga.d.f25386a.b(this.f18515c);
    }

    public void a(@NotNull ImageView imageView, String str) {
        boolean z10;
        Context context = this.f18516d.get();
        if (context == null) {
            u7.c.f17176a.d(this.f18514b, r7.a.ERR_00000155, "Context is not initialized");
            return;
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u a10 = i0.a(context);
            int i10 = s.lp_default_appointment_avatar;
            a10.m(i10).x(new r9.a()).f(i10).k(imageView);
            return;
        }
        i0.a(context).p(str).x(new r9.a()).f(s.lp_default_appointment_avatar).l(imageView, new b());
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0078 A[Catch:{ JSONException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0087 A[Catch:{ JSONException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0093 A[Catch:{ JSONException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ab A[Catch:{ JSONException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull ka.c r14) {
        /*
            r13 = this;
            java.lang.ref.WeakReference<android.content.Context> r0 = r13.f18516d
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 != 0) goto L_0x0016
            u7.c r14 = u7.c.f17176a
            java.lang.String r0 = r13.f18514b
            r7.a r1 = r7.a.ERR_00000155
            java.lang.String r2 = "Context is not initialized"
            r14.d(r0, r1, r2)
            return
        L_0x0016:
            u7.c r1 = u7.c.f17176a
            java.lang.String r2 = r13.f18514b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "User confirmed appointment: "
            r3.append(r4)
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            r1.i(r2, r3)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = "type"
            java.lang.String r3 = "scheduleSlot"
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00b5 }
            java.lang.String r2 = "id"
            java.lang.String r3 = r14.c()     // Catch:{ JSONException -> 0x00b5 }
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00b5 }
            java.lang.String r2 = "start"
            long r3 = r14.e()     // Catch:{ JSONException -> 0x00b5 }
            r5 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r5     // Catch:{ JSONException -> 0x00b5 }
            long r3 = r3 / r5
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00b5 }
            long r2 = r14.b()     // Catch:{ JSONException -> 0x00b5 }
            r7 = 0
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x0064
            java.lang.String r2 = "end"
            long r3 = r14.b()     // Catch:{ JSONException -> 0x00b5 }
            long r3 = r3 / r5
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00b5 }
        L_0x0064:
            java.lang.String r2 = r14.f()     // Catch:{ JSONException -> 0x00b5 }
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0075
            int r2 = r2.length()     // Catch:{ JSONException -> 0x00b5 }
            if (r2 != 0) goto L_0x0073
            goto L_0x0075
        L_0x0073:
            r2 = 0
            goto L_0x0076
        L_0x0075:
            r2 = 1
        L_0x0076:
            if (r2 != 0) goto L_0x0081
            java.lang.String r2 = "title"
            java.lang.String r5 = r14.f()     // Catch:{ JSONException -> 0x00b5 }
            r1.put(r2, r5)     // Catch:{ JSONException -> 0x00b5 }
        L_0x0081:
            java.lang.String r2 = r14.a()     // Catch:{ JSONException -> 0x00b5 }
            if (r2 == 0) goto L_0x0090
            int r2 = r2.length()     // Catch:{ JSONException -> 0x00b5 }
            if (r2 != 0) goto L_0x008e
            goto L_0x0090
        L_0x008e:
            r2 = 0
            goto L_0x0091
        L_0x0090:
            r2 = 1
        L_0x0091:
            if (r2 != 0) goto L_0x009c
            java.lang.String r2 = "description"
            java.lang.String r5 = r14.a()     // Catch:{ JSONException -> 0x00b5 }
            r1.put(r2, r5)     // Catch:{ JSONException -> 0x00b5 }
        L_0x009c:
            java.lang.String r2 = r14.d()     // Catch:{ JSONException -> 0x00b5 }
            if (r2 == 0) goto L_0x00a8
            int r2 = r2.length()     // Catch:{ JSONException -> 0x00b5 }
            if (r2 != 0) goto L_0x00a9
        L_0x00a8:
            r3 = 1
        L_0x00a9:
            if (r3 != 0) goto L_0x00d0
            java.lang.String r2 = "imageUrl"
            java.lang.String r3 = r14.d()     // Catch:{ JSONException -> 0x00b5 }
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00b5 }
            goto L_0x00d0
        L_0x00b5:
            r2 = move-exception
            u7.c r3 = u7.c.f17176a
            java.lang.String r4 = r13.f18514b
            r7.a r5 = r7.a.ERR_00000156
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Failed to generate appointment response metadata. "
            r6.append(r7)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r3.d(r4, r5, r2)
        L_0x00d0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r14.f()
            r2.append(r3)
            java.lang.String r3 = r14.f()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            java.lang.String r4 = "\n"
            if (r3 != 0) goto L_0x00eb
            r2.append(r4)
        L_0x00eb:
            java.lang.String r3 = r14.a()
            r2.append(r3)
            java.lang.String r3 = r14.a()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00ff
            r2.append(r4)
        L_0x00ff:
            h8.g r5 = h8.g.f18521a
            long r6 = r14.e()
            long r8 = r14.b()
            int r14 = y7.y.lp_appointment_date_format
            java.lang.String r10 = r0.getString(r14)
            int r14 = y7.y.R
            java.lang.String r11 = r0.getString(r14)
            s9.c0 r14 = s9.c0.b()
            java.util.Locale r12 = r14.e()
            java.lang.String r14 = r5.a(r6, r8, r10, r11, r12)
            r2.append(r14)
            sa.n0 r14 = sa.n0.b()
            sa.j0 r14 = r14.a()
            java.lang.String r0 = r13.f18513a
            java.lang.String r2 = r2.toString()
            com.liveperson.api.response.model.h r3 = new com.liveperson.api.response.model.h
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
            org.json.JSONArray r1 = r4.put(r1)
            r3.<init>(r1)
            r14.O0(r0, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.d.b(ka.c):void");
    }

    public final void d(@NotNull JSONObject jSONObject) {
        Map<String, List<ka.c>> e10;
        Unit unit;
        Context context = this.f18516d.get();
        if (context == null) {
            u7.c.f17176a.d(this.f18514b, r7.a.ERR_00000155, "Context is not initialized");
            return;
        }
        try {
            ka.e a10 = ga.d.f25386a.a(context, jSONObject, this);
            boolean z10 = true;
            if (a10 == null || !(!a10.e().isEmpty())) {
                if (a10 == null || (e10 = a10.e()) == null || !e10.isEmpty()) {
                    z10 = false;
                }
                if (z10) {
                    Toast.makeText(context, y.lpmessaging_appointment_no_slots_error_message, 0).show();
                    u7.c.f17176a.d(this.f18514b, r7.a.ERR_00000155, "Failed to load AppointmentScheduler. No appointments available");
                    return;
                }
                Toast.makeText(context, y.lpmessaging_general_error_message, 0).show();
                u7.c.f17176a.d(this.f18514b, r7.a.ERR_00000155, "Failed to load AppointmentScheduler. LPAppointmentInfo is null");
                return;
            }
            g0 g0Var = this.f18517e;
            if (g0Var != null) {
                g0Var.q0(a10);
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                u7.c.f17176a.d(this.f18514b, r7.a.ERR_00000155, "Failed to load AppointmentScheduler. conversationViewCallback is null");
            }
        } catch (Exception e11) {
            Toast.makeText(context, y.lpmessaging_general_error_message, 0).show();
            u7.c cVar = u7.c.f17176a;
            String str = this.f18514b;
            r7.a aVar = r7.a.ERR_00000155;
            cVar.d(str, aVar, "Failed to initialize AppointmentScheduler. " + e11);
        }
    }

    public final void e(g0 g0Var) {
        this.f18517e = g0Var;
    }

    public final void g() {
        u7.c.f17176a.i(this.f18514b, "unSubscribeToAppointmentLogs");
        ga.d.f25386a.c(this.f18515c);
    }

    public void w() {
        g0 g0Var = this.f18517e;
        if (g0Var != null) {
            g0Var.w();
        }
    }
}
