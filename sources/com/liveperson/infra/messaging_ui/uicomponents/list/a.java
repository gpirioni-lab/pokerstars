package com.liveperson.infra.messaging_ui.uicomponents.list;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import b8.g0;
import com.liveperson.infra.messaging_ui.uicomponents.list.n;
import com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager;
import com.liveperson.infra.ui.view.sticky.a;
import com.urbanairship.remotedata.RemoteData;
import d8.s;
import f8.i;
import f8.j;
import f8.k;
import f8.l;
import f8.m;
import gb.d3;
import gb.e3;
import gb.o3;
import gb.u3;
import gb.x3;
import gb.z3;
import h7.g;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.List;
import l8.i0;
import l8.m0;
import l8.o0;
import l8.p;
import l8.q;
import l8.q0;
import l8.r0;
import l8.s0;
import l8.t0;
import l8.u;
import l8.u0;
import l8.v;
import l8.v0;
import l9.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c0;
import s9.w;
import sa.n0;
import y7.x;
import y7.y;

public class a extends RecyclerView.h<l9.b> implements n.f, com.liveperson.infra.ui.view.sticky.a, a.C0287a, b.c {
    private int A = 0;
    /* access modifiers changed from: private */
    public int B = -1;
    /* access modifiers changed from: private */
    public boolean C = false;
    /* access modifiers changed from: private */
    public AccessibilityEvent D;
    private final Handler E = new Handler(Looper.getMainLooper());
    private boolean F = false;
    private long G = 0;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference<ChatMessageListRecyclerView> f18219f;

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<s> f18220g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public n f18221h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public k8.a f18222i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public g0 f18223j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public h8.d f18224k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f18225l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f18226m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f18227n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f18228o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f18229p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f18230q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f18231r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f18232s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f18233t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f18234u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f18235v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f18236w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f18237x = false;

    /* renamed from: y  reason: collision with root package name */
    private int f18238y = 0;

    /* renamed from: z  reason: collision with root package name */
    private int f18239z = 0;

    /* renamed from: com.liveperson.infra.messaging_ui.uicomponents.list.a$a  reason: collision with other inner class name */
    class C0253a extends RecyclerView.u {
        C0253a() {
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            a.this.x0();
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (a.this.D != accessibilityEvent && accessibilityEvent.getEventType() == 128) {
                int unused = a.this.B = -1;
                boolean unused2 = a.this.C = false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    class c extends t {
        c(RecyclerView recyclerView) {
            super(recyclerView);
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListAdapter", "mRecyclerView. onRequestSendAccessibilityEvent. event = " + accessibilityEvent);
            if (accessibilityEvent.getEventType() == 128) {
                AccessibilityEvent unused = a.this.D = accessibilityEvent;
                Object tag = view.getTag(y7.t.lp_messages_as_list_view_holder_position_key);
                if (tag instanceof Integer) {
                    int unused2 = a.this.B = ((Integer) tag).intValue();
                    a aVar = a.this;
                    boolean z10 = true;
                    if (aVar.B < a.this.f18221h.P2() - 1) {
                        z10 = false;
                    }
                    boolean unused3 = aVar.C = z10;
                }
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    class d implements com.liveperson.infra.g<o3, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18243a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ u3 f18244b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ z3 f18245c;

        d(String str, u3 u3Var, z3 z3Var) {
            this.f18243a = str;
            this.f18244b = u3Var;
            this.f18245c = z3Var;
        }

        private void a(String str) {
            try {
                a.this.f18223j.A(ua.g.getFileTypeFromExtension(this.f18244b.d().toLowerCase()), this.f18244b.f(), this.f18244b.i(), this.f18245c.d(), this.f18244b.c(), str);
            } catch (Exception e10) {
                u7.c.f17176a.e("MessagesAsListAdapter", r7.a.ERR_000000F2, "Failed to perform file action.", e10);
            }
        }

        /* renamed from: b */
        public void onError(Exception exc) {
            a(this.f18243a);
        }

        /* renamed from: c */
        public void onSuccess(o3 o3Var) {
            a(o3Var.e());
        }
    }

    class e implements com.liveperson.infra.g<o3, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18247a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ u3 f18248b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ z3 f18249c;

        e(String str, u3 u3Var, z3 z3Var) {
            this.f18247a = str;
            this.f18248b = u3Var;
            this.f18249c = z3Var;
        }

        private void a(String str) {
            ua.g gVar;
            try {
                gVar = ua.g.valueOf(this.f18248b.d());
            } catch (IllegalArgumentException e10) {
                ua.g gVar2 = ua.g.UNKNOWN;
                u7.c cVar = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_000000F3;
                cVar.e("MessagesAsListAdapter", aVar, "Unknown file sharing type: " + this.f18248b.d(), e10);
                gVar = gVar2;
            }
            try {
                a.this.f18223j.A(gVar, this.f18248b.f(), this.f18248b.i(), this.f18249c.d(), this.f18248b.c(), str);
            } catch (Exception e11) {
                u7.c.f17176a.e("MessagesAsListAdapter", r7.a.ERR_000000F4, "Failed to perform file action.", e11);
            }
        }

        /* renamed from: b */
        public void onError(Exception exc) {
            a(this.f18247a);
        }

        /* renamed from: c */
        public void onSuccess(o3 o3Var) {
            a(o3Var.e());
        }
    }

    class f extends ca.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z3 f18251a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f18252b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f18253c;

        f(z3 z3Var, boolean z10, boolean z11) {
            this.f18251a = z3Var;
            this.f18252b = z10;
            this.f18253c = z11;
        }

        public void a(JSONObject jSONObject) {
            boolean z10;
            long j10;
            String str;
            long j11;
            JSONObject jSONObject2 = jSONObject;
            try {
                if (!jSONObject2.has(SessionDescription.ATTR_TYPE) || !jSONObject2.getString(SessionDescription.ATTR_TYPE).equals("scheduleSlotList")) {
                    String string = jSONObject2.getString("class");
                    String string2 = jSONObject2.getString("title");
                    long time = new Date().getTime() - 4730400000000L;
                    long time2 = new Date().getTime() + 4730400000000L;
                    if (jSONObject2.has("minDate")) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean has = jSONObject2.has("maxDate");
                    if (!z10 || has) {
                        if (!z10 && has) {
                            j11 = jSONObject2.getLong("maxDate") * 1000;
                            time = j11 - 4730400000000L;
                        } else if (!z10 || !has) {
                            j10 = time2;
                        } else {
                            time = jSONObject2.getLong("minDate") * 1000;
                            j11 = jSONObject2.getLong("maxDate") * 1000;
                        }
                        j10 = j11;
                    } else {
                        long j12 = jSONObject2.getLong("minDate");
                        Long.signum(j12);
                        long j13 = j12 * 1000;
                        j10 = 4730400000000L + j13;
                        time = j13;
                    }
                    if (jSONObject2.has("dateFormat")) {
                        str = jSONObject2.getString("dateFormat");
                    } else {
                        str = "";
                    }
                    a.this.f18223j.H(new na.a(string, string2, time, j10, str));
                    a.this.o0(this.f18253c, "onDatePickerActionClick");
                    return;
                }
                a.this.f18224k.d(jSONObject2);
            } catch (JSONException e10) {
                ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) a.this.f18219f.get();
                if (chatMessageListRecyclerView != null) {
                    Toast.makeText(chatMessageListRecyclerView.getContext(), y.lpmessaging_general_error_message, 0).show();
                    u7.c.f17176a.e("MessagesAsListAdapter", r7.a.ERR_0000015E, e10.getMessage(), e10);
                }
            }
        }

        public void b(String str, JSONArray jSONArray) {
            if (jSONArray != null) {
                a.this.P0(jSONArray, this.f18251a, this.f18252b);
            }
            if (!TextUtils.isEmpty(str)) {
                if (m7.b.b(u9.b.structured_content_link_as_callback)) {
                    n0.b().a().f28021l.o(str);
                } else {
                    a.this.f18222i.b().s(str, false, b.C0386b.URL);
                }
            }
            a.this.o0(this.f18253c, "onLinkActionClick");
        }

        public void c(String str, String str2, JSONArray jSONArray) {
            if (jSONArray != null) {
                a.this.P0(jSONArray, this.f18251a, this.f18252b);
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                a.this.f18222i.b().s("geo:" + str + "," + str2 + "?q=" + str + "," + str2, false, b.C0386b.NAVIGATION);
            }
            a.this.o0(this.f18253c, "onNavigateActionClick");
        }

        public void d(String str, JSONArray jSONArray) {
            if (jSONArray != null) {
                a.this.P0(jSONArray, this.f18251a, this.f18252b);
            }
            n0.b().a().O0(a.this.f18234u, a.this.f18234u, str, new com.liveperson.api.response.model.h(jSONArray));
            a.this.o0(this.f18253c, "onPublishTextActionClick");
        }
    }

    class g implements k8.d {
        g() {
        }

        public void a() {
            a.this.notifyDataSetChanged();
        }

        public void b() {
        }
    }

    static /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18256a;

        /* JADX WARNING: Can't wrap try/catch for region: R(54:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|(3:53|54|56)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|56) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                gb.z3$c[] r0 = gb.z3.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18256a = r0
                gb.z3$c r1 = gb.z3.c.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$c r1 = gb.z3.c.SYSTEM_DIALOG_RESOLVED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$c r1 = gb.z3.c.SYSTEM_RESOLVED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$c r1 = gb.z3.c.SYSTEM_MASKED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x003e }
                gb.z3$c r1 = gb.z3.c.BRAND     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0049 }
                gb.z3$c r1 = gb.z3.c.AGENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0054 }
                gb.z3$c r1 = gb.z3.c.AGENT_MARKDOWN_HYPERLINK     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0060 }
                gb.z3$c r1 = gb.z3.c.AGENT_IS_TYPING_INDICATOR     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x006c }
                gb.z3$c r1 = gb.z3.c.AGENT_IMAGE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0078 }
                gb.z3$c r1 = gb.z3.c.AGENT_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0084 }
                gb.z3$c r1 = gb.z3.c.AGENT_URL     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0090 }
                gb.z3$c r1 = gb.z3.c.AGENT_FORM     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x009c }
                gb.z3$c r1 = gb.z3.c.CONSUMER     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_MASKED     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_IMAGE     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00cc }
                gb.z3$c r1 = gb.z3.c.CONSUMER_IMAGE_MASKED     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_URL_MASKED     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_URL     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_VOICE     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x00fc }
                gb.z3$c r1 = gb.z3.c.CONSUMER_FORM     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0108 }
                gb.z3$c r1 = gb.z3.c.UNREAD_INDICATOR     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0114 }
                gb.z3$c r1 = gb.z3.c.AGENT_STRUCTURED_CONTENT     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0120 }
                gb.z3$c r1 = gb.z3.c.AGENT_QUICK_REPLIES     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x012c }
                gb.z3$c r1 = gb.z3.c.CONTROLLER_SYSTEM     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0138 }
                gb.z3$c r1 = gb.z3.c.COBROWSE     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f18256a     // Catch:{ NoSuchFieldError -> 0x0144 }
                gb.z3$c r1 = gb.z3.c.DATE_HEADER     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.list.a.h.<clinit>():void");
        }
    }

    a(ChatMessageListRecyclerView chatMessageListRecyclerView, s sVar, String str) {
        this.f18234u = str;
        this.f18228o = true;
        this.f18219f = new WeakReference<>(chatMessageListRecyclerView);
        this.f18220g = new WeakReference<>(sVar);
    }

    private void B0() {
        if (!n0.b().a().f28011b.p(this.f18234u)) {
            if (this.f18229p) {
                L0();
            } else if (!this.f18228o) {
                J0();
            } else {
                K0();
            }
            this.f18228o = false;
        }
        this.f18233t = true;
    }

    private void G0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            int D2 = D();
            for (int x10 = x(); x10 < D2; x10++) {
                RecyclerView.f0 findViewHolderForLayoutPosition = chatMessageListRecyclerView.findViewHolderForLayoutPosition(x10);
                if (findViewHolderForLayoutPosition instanceof l9.b) {
                    v(0, (l9.b) findViewHolderForLayoutPosition);
                }
            }
        }
    }

    private void H0() {
        int x10 = x();
        int t12 = this.f18221h.t1(x10 + 100) - x10;
        int i10 = 0;
        int i11 = -1;
        if (this.f18221h.P2() < 100) {
            i11 = x();
        } else if (t12 < 100) {
            int i12 = 100 - t12;
            if (this.f18221h.u1() != -1) {
                i11 = i12 + 1;
            } else {
                i11 = i12;
            }
        } else {
            t12 = 0;
        }
        if (D() != this.f18221h.P2() - 1) {
            i10 = t12;
        }
        w7.b.e().l("scrolling_items_offser", this.f18234u, i10);
        w7.b.e().l("last_scrolled_first_visible_item_position", this.f18234u, i11);
    }

    private void I0(l9.b bVar) {
        bVar.itemView.setTag(y7.t.lp_messages_as_list_view_holder_position_key, Integer.valueOf(bVar.getAbsoluteAdapterPosition()));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J0() {
        /*
            r6 = this;
            int r0 = y7.y.lp_scroll_when_foreground
            java.lang.String r0 = m7.b.h(r0)
            java.lang.String r0 = r0.toLowerCase()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -1
            r3 = 0
            switch(r1) {
                case -1968708408: goto L_0x002e;
                case -1383228885: goto L_0x0023;
                case -1037290049: goto L_0x0018;
                default: goto L_0x0016;
            }
        L_0x0016:
            r1 = -1
            goto L_0x0038
        L_0x0018:
            java.lang.String r1 = "lastposition"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0021
            goto L_0x0016
        L_0x0021:
            r1 = 2
            goto L_0x0038
        L_0x0023:
            java.lang.String r1 = "bottom"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x002c
            goto L_0x0016
        L_0x002c:
            r1 = 1
            goto L_0x0038
        L_0x002e:
            java.lang.String r1 = "firstunreadmessage"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0037
            goto L_0x0016
        L_0x0037:
            r1 = 0
        L_0x0038:
            switch(r1) {
                case 0: goto L_0x005f;
                case 1: goto L_0x005b;
                case 2: goto L_0x0058;
                default: goto L_0x003b;
            }
        L_0x003b:
            u7.c r1 = u7.c.f17176a
            r7.a r2 = r7.a.ERR_000000F5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Invalid scroll configuration for string: lp_scroll_when_foreground."
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.String r4 = "MessagesAsListAdapter"
            r1.d(r4, r2, r0)
            r6.f18231r = r3
            goto L_0x0070
        L_0x0058:
            r6.f18231r = r3
            goto L_0x0070
        L_0x005b:
            r6.N0()
            goto L_0x0070
        L_0x005f:
            r6.f18231r = r3
            com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = r6.f18221h
            int r0 = r0.u1()
            if (r0 == r2) goto L_0x006d
            r6.O0()
            goto L_0x0070
        L_0x006d:
            r6.N0()
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.list.a.J0():void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K0() {
        /*
            r10 = this;
            w7.b r0 = w7.b.e()
            java.lang.String r1 = r10.f18234u
            java.lang.String r2 = "last_scrolled_first_visible_item_position"
            r3 = -1
            int r0 = r0.f(r2, r1, r3)
            w7.b r1 = w7.b.e()
            java.lang.String r4 = r10.f18234u
            java.lang.String r5 = "scrolling_items_offser"
            r6 = 0
            int r1 = r1.f(r5, r4, r6)
            java.lang.ref.WeakReference<com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView> r4 = r10.f18219f
            java.lang.Object r4 = r4.get()
            com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView r4 = (com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView) r4
            if (r4 != 0) goto L_0x0025
            return
        L_0x0025:
            int r7 = y7.y.lp_scroll_show_conversation
            java.lang.String r7 = m7.b.h(r7)
            java.lang.String r7 = r7.toLowerCase()
            r7.hashCode()
            int r8 = r7.hashCode()
            r9 = 1
            switch(r8) {
                case -1968708408: goto L_0x0052;
                case -1383228885: goto L_0x0047;
                case -1037290049: goto L_0x003c;
                default: goto L_0x003a;
            }
        L_0x003a:
            r8 = -1
            goto L_0x005c
        L_0x003c:
            java.lang.String r8 = "lastposition"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x0045
            goto L_0x003a
        L_0x0045:
            r8 = 2
            goto L_0x005c
        L_0x0047:
            java.lang.String r8 = "bottom"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x0050
            goto L_0x003a
        L_0x0050:
            r8 = 1
            goto L_0x005c
        L_0x0052:
            java.lang.String r8 = "firstunreadmessage"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x005b
            goto L_0x003a
        L_0x005b:
            r8 = 0
        L_0x005c:
            switch(r8) {
                case 0: goto L_0x009e;
                case 1: goto L_0x009b;
                case 2: goto L_0x007c;
                default: goto L_0x005f;
            }
        L_0x005f:
            r10.f18231r = r9
            u7.c r0 = u7.c.f17176a
            r7.a r1 = r7.a.ERR_000000F6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r8 = "Invalid scroll configuration for string: lp_scroll_show_conversation."
            r4.append(r8)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "MessagesAsListAdapter"
            r0.d(r7, r1, r4)
            goto L_0x00ad
        L_0x007c:
            r10.f18231r = r6
            if (r0 < 0) goto L_0x00ad
            androidx.recyclerview.widget.RecyclerView$p r4 = r4.getLayoutManager()
            com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager r4 = (com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager) r4
            boolean r7 = r10.f18237x
            if (r7 == 0) goto L_0x0095
            com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = r10.f18221h
            int r0 = r0.P2()
            int r0 = r0 - r1
            r4.scrollToPositionWithOffset(r0, r6)
            goto L_0x0098
        L_0x0095:
            r4.scrollToPositionWithOffset(r0, r6)
        L_0x0098:
            r10.f18237x = r6
            goto L_0x00ad
        L_0x009b:
            r10.f18231r = r9
            goto L_0x00ad
        L_0x009e:
            r10.f18231r = r6
            com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = r10.f18221h
            int r0 = r0.u1()
            if (r0 == r3) goto L_0x00ab
            r10.O0()
        L_0x00ab:
            r10.f18230q = r9
        L_0x00ad:
            w7.b r0 = w7.b.e()
            java.lang.String r1 = r10.f18234u
            r0.l(r5, r1, r6)
            w7.b r0 = w7.b.e()
            java.lang.String r1 = r10.f18234u
            r0.l(r2, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.list.a.K0():void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L0() {
        /*
            r7 = this;
            int r0 = y7.y.lp_scroll_when_push_notification
            java.lang.String r0 = m7.b.h(r0)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.ref.WeakReference<com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView> r1 = r7.f18219f
            java.lang.Object r1 = r1.get()
            com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView r1 = (com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView) r1
            if (r1 != 0) goto L_0x0015
            return
        L_0x0015:
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = -1
            r4 = 1
            r5 = 0
            switch(r2) {
                case -1968708408: goto L_0x003a;
                case -1383228885: goto L_0x002f;
                case -1037290049: goto L_0x0024;
                default: goto L_0x0022;
            }
        L_0x0022:
            r2 = -1
            goto L_0x0044
        L_0x0024:
            java.lang.String r2 = "lastposition"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x002d
            goto L_0x0022
        L_0x002d:
            r2 = 2
            goto L_0x0044
        L_0x002f:
            java.lang.String r2 = "bottom"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0038
            goto L_0x0022
        L_0x0038:
            r2 = 1
            goto L_0x0044
        L_0x003a:
            java.lang.String r2 = "firstunreadmessage"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0043
            goto L_0x0022
        L_0x0043:
            r2 = 0
        L_0x0044:
            switch(r2) {
                case 0: goto L_0x00a9;
                case 1: goto L_0x00a6;
                case 2: goto L_0x0064;
                default: goto L_0x0047;
            }
        L_0x0047:
            u7.c r1 = u7.c.f17176a
            r7.a r2 = r7.a.ERR_000000F7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid scroll configuration for string: lp_scroll_when_push_notification."
            r3.append(r5)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "MessagesAsListAdapter"
            r1.d(r3, r2, r0)
            r7.f18231r = r4
            goto L_0x00b8
        L_0x0064:
            r7.f18231r = r5
            w7.b r0 = w7.b.e()
            java.lang.String r2 = r7.f18234u
            java.lang.String r6 = "last_scrolled_first_visible_item_position"
            int r0 = r0.f(r6, r2, r3)
            w7.b r2 = w7.b.e()
            java.lang.String r3 = r7.f18234u
            java.lang.String r6 = "scrolling_items_offser"
            int r2 = r2.f(r6, r3, r5)
            if (r0 < 0) goto L_0x00a3
            r7.f18232s = r4
            boolean r3 = r7.f18236w
            if (r3 == 0) goto L_0x0097
            com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = r7.f18221h
            int r0 = r0.P2()
            int r0 = r0 - r2
            androidx.recyclerview.widget.RecyclerView$p r1 = r1.getLayoutManager()
            com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager r1 = (com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager) r1
            r1.scrollToPositionWithOffset(r0, r5)
            goto L_0x00a0
        L_0x0097:
            androidx.recyclerview.widget.RecyclerView$p r1 = r1.getLayoutManager()
            com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager r1 = (com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager) r1
            r1.scrollToPositionWithOffset(r0, r5)
        L_0x00a0:
            r7.f18236w = r5
            goto L_0x00b8
        L_0x00a3:
            r7.f18232s = r5
            goto L_0x00b8
        L_0x00a6:
            r7.f18231r = r4
            goto L_0x00b8
        L_0x00a9:
            r7.f18231r = r5
            com.liveperson.infra.messaging_ui.uicomponents.list.n r0 = r7.f18221h
            int r0 = r0.u1()
            if (r0 == r3) goto L_0x00b6
            r7.O0()
        L_0x00b6:
            r7.f18230q = r4
        L_0x00b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.list.a.L0():void");
    }

    private void M0() {
        String lowerCase = m7.b.h(y.lp_scroll_when_scroll_down).toLowerCase();
        lowerCase.hashCode();
        if (lowerCase.equals("firstunreadmessage")) {
            O0();
        } else if (!lowerCase.equals("bottom")) {
            W0();
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_000000F8;
            cVar.d("MessagesAsListAdapter", aVar, "Invalid scroll configuration for string: lp_scroll_when_scroll_down." + lowerCase);
        } else {
            W0();
        }
    }

    private void N0() {
        int P2;
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null && this.f18221h.P2() - 1 >= 0) {
            chatMessageListRecyclerView.scrollToPosition(P2);
        }
    }

    private void O0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        s sVar = this.f18220g.get();
        if (chatMessageListRecyclerView != null && sVar != null) {
            int u12 = this.f18221h.u1();
            if (this.f18221h.P2() <= 0) {
                return;
            }
            if (u12 <= -1 || u12 >= this.f18221h.P2()) {
                N0();
                return;
            }
            ((StickyHeadersLinearLayoutManager) chatMessageListRecyclerView.getLayoutManager()).scrollToPositionWithOffset(u12, 0);
            sVar.b();
            this.f18221h.I2(true);
        }
    }

    /* access modifiers changed from: private */
    public void P0(JSONArray jSONArray, z3 z3Var, boolean z10) {
        String str;
        if (z10 || !n0.b().a().a0(z3Var.b())) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListAdapter", "onClick: Sending metadata to UMS: " + cVar.m(jSONArray.toString()));
            e3 F0 = n0.b().a().f28013d.F0(this.f18234u);
            if (F0 == null) {
                str = "";
            } else {
                str = F0.c();
            }
            n0.b().a().K0(this.f18234u, z3Var.b(), str, z3Var.h(), f7.e.ACTION, new com.liveperson.api.response.model.h(jSONArray));
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.i("MessagesAsListAdapter", "dialog closed, don't send metadata to UMS: " + cVar2.m(jSONArray.toString()));
    }

    private void Q0(z3 z3Var, String str, p pVar) {
        pVar.e0(this.f18222i);
        if (str != null) {
            pVar.g0(str, true);
        }
        pVar.M(z3Var.i());
        pVar.Q();
    }

    private void R0(z3 z3Var, String str, i0 i0Var) {
        i0Var.m0(this.f18222i);
        i0Var.n0(str, true);
        i0Var.M(z3Var.i());
        i0Var.q0(z3Var.s(), z3Var.t(), z3Var);
        i0Var.Q();
    }

    private void U0() {
        this.f18229p = false;
    }

    private void V0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.getRootView().setAccessibilityDelegate(new b());
            chatMessageListRecyclerView.setAccessibilityDelegateCompat(new c(chatMessageListRecyclerView));
        }
    }

    private void W0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null && this.f18221h.P2() != 0) {
            int P2 = this.f18221h.P2() - 1;
            if (this.f18221h.P2() - D() <= 20) {
                chatMessageListRecyclerView.smoothScrollToPosition(P2);
            } else {
                chatMessageListRecyclerView.scrollToPosition(P2);
            }
        }
    }

    private void Z(String str, x3 x3Var) {
        String str2;
        z7.a announcer;
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            Context context = chatMessageListRecyclerView.getContext();
            z3.c t10 = x3Var.j().t();
            int i10 = h.f18256a[t10.ordinal()];
            if (i10 == 7) {
                String e10 = x3Var.j().e();
                i8.a aVar = i8.a.f18524a;
                List<i8.c> b10 = aVar.b(e10);
                str2 = aVar.c(e10) + ", " + context.getResources().getQuantityString(x.lp_accessibility_links, b10.size(), new Object[]{Integer.valueOf(b10.size())});
            } else if (i10 == 11) {
                str2 = context.getString(y.lp_accessibility_link);
            } else if (i10 != 12) {
                str2 = "";
            } else {
                str2 = context.getString(y.lpmessaging_ui_secure_form_to_fill_in_message) + ". " + context.getString(y.lpmessaging_ui_fill_in_form_text_button) + ". " + context.getString(y.f18966y);
            }
            String a10 = h8.a.a(x3Var.j(), str2, context);
            if ((!TextUtils.isEmpty(a10) || t10 != z3.c.SYSTEM_RESOLVED) && (announcer = chatMessageListRecyclerView.getAnnouncer()) != null) {
                announcer.p(str + a10);
            }
        }
    }

    private void a0() {
        this.E.removeCallbacksAndMessages((Object) null);
    }

    private void b0(@NonNull View view, int i10) {
        View childAt;
        view.setImportantForAccessibility(i10);
        if ((view instanceof ViewGroup) && (childAt = ((ViewGroup) view).getChildAt(0)) != null) {
            childAt.setImportantForAccessibility(i10);
        }
    }

    private ca.a d0(z3 z3Var, boolean z10, boolean z11) {
        return new f(z3Var, z10, z11);
    }

    private void f0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.addOnScrollListener(new C0253a());
        }
    }

    private boolean g0(l9.b bVar, z3 z3Var) {
        if (bVar.getBindingAdapterPosition() != 0 && this.f18221h.j1(bVar.getBindingAdapterPosition() - 1).j().h() == -4 && z3Var.t() == z3.c.AGENT_QUICK_REPLIES) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(View view) {
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i0(x3 x3Var, v vVar, View view) {
        return vVar.E(this.f18222i.f((int) x3Var.j().i(), vVar, x3Var.f()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(x3 x3Var, v vVar, z3 z3Var, View view) {
        z3 j10;
        if (this.f18223j != null && (j10 = x3Var.j()) != null) {
            String b10 = j10.b();
            u3 f10 = x3Var.f();
            if (this.f18222i.h()) {
                vVar.D(this.f18222i.e((int) z3Var.i(), vVar, f10));
            } else if (view.getId() == y7.t.lpui_message_image) {
                if (f10 == null) {
                    u7.c.f17176a.a("MessagesAsListAdapter", "file message is null, cannot download or open file");
                } else if (n0.b().a().f28010a.p(this.f18234u) || !TextUtils.isEmpty(f10.f())) {
                    n0.b().a().f28014e.F0(b10, new d(b10, f10, j10));
                } else {
                    vVar.r0().j();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean k0(x3 x3Var, l8.a aVar, View view) {
        u3 f10 = x3Var.f();
        z3 j10 = x3Var.j();
        if (j10 == null) {
            return false;
        }
        return aVar.E(this.f18222i.f((int) j10.i(), aVar, f10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(x3 x3Var, l8.a aVar, z3 z3Var, View view) {
        z3 j10;
        if (this.f18223j != null && (j10 = x3Var.j()) != null) {
            String b10 = j10.b();
            u3 f10 = x3Var.f();
            if (this.f18222i.h()) {
                aVar.D(this.f18222i.e((int) z3Var.i(), aVar, f10));
            } else if (f10 == null) {
                u7.c.f17176a.a("MessagesAsListAdapter", "file message is null, cannot download or open file");
            } else if (n0.b().a().f28010a.p(this.f18234u) || !TextUtils.isEmpty(f10.f())) {
                n0.b().a().f28014e.F0(b10, new e(b10, f10, j10));
            } else {
                aVar.i0().j();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0() {
        this.f18221h.C1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() {
        this.f18231r = false;
    }

    /* access modifiers changed from: private */
    public void o0(boolean z10, String str) {
        k7.a i10 = n0.b().a().f28011b.i(this.f18234u);
        if (i10 != null) {
            g.b.f11616c.a(i10.c(), c0.b().f(), z10, str);
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + this.f18234u);
    }

    private void p0() {
        RecyclerView.f0 findViewHolderForAdapterPosition;
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null && (findViewHolderForAdapterPosition = chatMessageListRecyclerView.findViewHolderForAdapterPosition(this.f18221h.P2() - 1)) != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListAdapter", "moveFocusToLast. isFocused = " + findViewHolderForAdapterPosition.itemView.isAccessibilityFocused());
            findViewHolderForAdapterPosition.itemView.performAccessibilityAction(64, (Bundle) null);
        }
    }

    /* access modifiers changed from: private */
    public void x0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        s sVar = this.f18220g.get();
        if (chatMessageListRecyclerView != null && sVar != null) {
            RecyclerView.p layoutManager = chatMessageListRecyclerView.getLayoutManager();
            if (layoutManager instanceof StickyHeadersLinearLayoutManager) {
                StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = (StickyHeadersLinearLayoutManager) layoutManager;
                int findFirstVisibleItemPosition = stickyHeadersLinearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = stickyHeadersLinearLayoutManager.findLastVisibleItemPosition();
                if (this.A != findFirstVisibleItemPosition || this.f18239z != findLastVisibleItemPosition) {
                    if (findFirstVisibleItemPosition != findLastVisibleItemPosition || findLastVisibleItemPosition != -1) {
                        this.A = findFirstVisibleItemPosition;
                        this.f18239z = findLastVisibleItemPosition;
                        int i10 = this.f18238y;
                        if ((findLastVisibleItemPosition <= i10 || i10 == 0) && findLastVisibleItemPosition >= 0) {
                            this.f18238y = findLastVisibleItemPosition;
                        }
                        u7.c cVar = u7.c.f17176a;
                        cVar.a("MessagesAsListAdapter", "onScrolled: FirstVisibleItemPosition " + this.A + " lastUIItemPosition = " + this.f18239z + " lastScrolledPosition: " + this.f18238y);
                        this.f18221h.n2(this.A);
                        int childCount = stickyHeadersLinearLayoutManager.getChildCount();
                        int itemCount = stickyHeadersLinearLayoutManager.getItemCount();
                        int findFirstVisibleItemPosition2 = stickyHeadersLinearLayoutManager.findFirstVisibleItemPosition();
                        cVar.a("MessagesAsListAdapter", "onScrolled: if(pastVisibleItems + visibleItemCount >= totalItemCount) -> (" + findFirstVisibleItemPosition2 + "+" + childCount + ">=" + itemCount + ")");
                        if (findFirstVisibleItemPosition2 + childCount >= itemCount) {
                            cVar.a("MessagesAsListAdapter", "onScrolled: resetAndHide -> pastVisibleItems + visibleItemCount >= totalItemCount (" + findFirstVisibleItemPosition2 + "+" + childCount + ">=" + itemCount + ")");
                            sVar.c();
                            this.f18221h.H2(true);
                            this.f18221h.I2(false);
                            return;
                        }
                        int u12 = this.f18221h.u1();
                        cVar.a("MessagesAsListAdapter", "onScrolled: lastUIItemPosition = " + this.f18239z + " unreadPosition = " + u12);
                        int i11 = this.f18239z;
                        if ((i11 >= u12 && i11 != -1) || (i11 < this.f18221h.P2() - 1 && !this.f18221h.J1())) {
                            cVar.a("MessagesAsListAdapter", "onScrolled: resetAndShowCollapsed -> (lastUIItemPosition >= unreadPosition) && (lastUIItemPosition != -1) (" + this.f18239z + ">=" + u12 + " && " + this.f18239z + " != -1)");
                            sVar.b();
                            this.f18221h.I2(true);
                        }
                    }
                }
            }
        }
    }

    public void A(Runnable runnable) {
        this.E.removeCallbacks(runnable);
    }

    /* renamed from: A0 */
    public void onViewRecycled(@NonNull l9.b bVar) {
        k8.a aVar = this.f18222i;
        if (aVar != null) {
            aVar.i(bVar);
        }
        bVar.A();
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onViewRecycled holder = " + bVar.hashCode() + " type = " + bVar.getItemViewType());
        super.onViewRecycled(bVar);
    }

    public void B(int i10, int i11, boolean z10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onHistoryLoaded, position: " + i10 + " numItems: " + i11 + " firstLoad  = " + z10);
        notifyItemRangeInserted(i10, i11);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
        if (z10) {
            g0 g0Var = this.f18223j;
            if (g0Var != null) {
                g0Var.g0();
            }
            B0();
        }
    }

    public void C(int i10, int i11, int i12) {
        int D2 = D();
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onNewMessagesLoaded, start: " + i10 + " lastUIItemPosition: " + D2 + " count: " + i11 + " unread messages: " + i12);
        notifyItemRangeInserted(i10, i11);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
            cVar.a("MessagesAsListAdapter", "onNewMessagesLoaded: updatedLastUIItemPosition: " + D2);
            if (D2 != -1) {
                if (Math.abs(D2 - i10) <= 2) {
                    if (i12 <= 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("onNewMessagesLoaded: scrollToPosition position + itemCount -1 = ");
                        int i13 = (i10 + i11) - 1;
                        sb2.append(i13);
                        cVar.a("MessagesAsListAdapter", sb2.toString());
                        chatMessageListRecyclerView.scrollToPosition(i13);
                    } else if (!this.f18231r && !this.f18232s) {
                        ((StickyHeadersLinearLayoutManager) chatMessageListRecyclerView.getLayoutManager()).scrollToPositionWithOffset(i10, 0);
                    }
                }
            } else if (this.f18233t) {
                chatMessageListRecyclerView.scrollToPosition(this.f18221h.P2() - 1);
            }
            this.f18232s = false;
            for (int i14 = i10; i14 < i10 + i11; i14++) {
                if (!(this.f18221h.j1(i10) == null || this.f18221h.j1(i10).j() == null || this.f18221h.j1(i10).j().t() != z3.c.CONTROLLER_SYSTEM)) {
                    Z(chatMessageListRecyclerView.getResources().getString(y.lp_accessibility_new_system_message), this.f18221h.j1(i10));
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void C0(String str) {
        this.f18221h.z1(str);
    }

    public int D() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView == null || chatMessageListRecyclerView.getLayoutManager() == null) {
            return -1;
        }
        return ((StickyHeadersLinearLayoutManager) chatMessageListRecyclerView.getLayoutManager()).findLastVisibleItemPosition();
    }

    public void D0() {
        this.f18221h.v2();
    }

    /* access modifiers changed from: package-private */
    public void E0(String str) {
        this.f18221h.x2(str);
    }

    /* access modifiers changed from: package-private */
    public void F0(String str) {
        this.f18221h.y2(str);
    }

    public void S0(g0 g0Var) {
        this.f18223j = g0Var;
        n nVar = this.f18221h;
        if (nVar != null) {
            nVar.F2(g0Var);
        }
        h8.d dVar = this.f18224k;
        if (dVar != null) {
            dVar.e(g0Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void T0(k8.a aVar) {
        this.f18222i = aVar;
        aVar.m(new g());
        aVar.j();
    }

    public int c() {
        if (this.f18228o) {
            String lowerCase = m7.b.h(y.lp_scroll_when_push_notification).toLowerCase();
            String lowerCase2 = m7.b.h(y.lp_scroll_show_conversation).toLowerCase();
            int f10 = w7.b.e().f("scrolling_items_offser", this.f18234u, -1);
            if (this.f18229p) {
                if (!"lastposition".equals(lowerCase) || f10 >= 100) {
                    return 25;
                }
                this.f18236w = true;
                return Math.max(f10, 25);
            } else if ("lastposition".equals(lowerCase2) && f10 < 100) {
                this.f18237x = true;
                return Math.max(f10, 25);
            }
        }
        return 25;
    }

    /* access modifiers changed from: package-private */
    public String c0(String str) {
        return this.f18221h.h1(str);
    }

    public void d(int i10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onItemAdded position: " + i10);
        notifyItemInserted(i10);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
    }

    public void e(x3 x3Var) {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            Z(chatMessageListRecyclerView.getResources().getString(y.lp_accessibility_new_system_message), x3Var);
        }
    }

    public void e0() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        s sVar = this.f18220g.get();
        if (chatMessageListRecyclerView != null && sVar != null) {
            Context applicationContext = chatMessageListRecyclerView.getContext().getApplicationContext();
            this.f18221h = new n(chatMessageListRecyclerView, this, this.f18234u);
            this.f18224k = new h8.d(applicationContext, this.f18234u);
            sVar.setOnClickListener(new m(this));
            this.f18225l = !m7.b.b(y7.p.enable_conversation_resolved_message);
            this.f18226m = !m7.b.b(y7.p.enable_conversation_resolved_separator);
            this.f18227n = !m7.b.b(y7.p.lp_enable_conversation_resolved_separator_on_auto_close);
            f0();
            boolean b10 = m7.b.b(y7.p.vibrate_enabled);
            if (applicationContext.checkCallingOrSelfPermission("android.permission.VIBRATE") == 0 && b10) {
                this.f18235v = true;
            }
            this.f18229p = c9.d.f17408a.o();
            V0();
        }
    }

    public void f(int i10, int i11) {
        notifyItemMoved(i10, i11);
    }

    public void g(int i10, x3 x3Var) {
        int D2 = D();
        notifyItemInserted(i10);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            Context context = chatMessageListRecyclerView.getContext();
            chatMessageListRecyclerView.invalidateItemDecorations();
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListAdapter", "new Agent Message at position: " + i10 + " lastUIItemPosition = " + D2 + " getItemCount() = " + getItemCount());
            if (D2 + 1 == i10) {
                cVar.a("MessagesAsListAdapter", "onNewAgentMessageReceived: scrollToPosition: " + i10);
                if (this.f18230q) {
                    O0();
                    this.f18230q = false;
                } else if (!this.f18229p) {
                    chatMessageListRecyclerView.scrollToPosition(i10);
                }
                U0();
            }
            Z(context.getString(y.lp_accessibility_new_agent_message), x3Var);
            if (this.f18235v) {
                ((Vibrator) context.getSystemService("vibrator")).vibrate(400);
            }
        }
    }

    public int getItemCount() {
        return this.f18221h.P2();
    }

    public int getItemViewType(int i10) {
        z3 j10 = this.f18221h.j1(i10).j();
        z3.c t10 = j10.t();
        if (t10 == z3.c.SYSTEM_RESOLVED) {
            return j10.h();
        }
        return t10.ordinal();
    }

    public void j(int i10, int i11) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onNewUnreadMessages, indexNumOfUnreadAgentMessage = " + i10 + ", numOfUnreadMessages = " + i11 + ", lastVisibleItem = " + D());
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (this.f18231r) {
            N0();
            this.f18231r = false;
        } else if (this.f18230q) {
            O0();
            this.f18230q = false;
        } else if (!this.f18229p && ((!this.f18221h.y1() || (i11 == 1 && this.f18221h.H1(i10))) && chatMessageListRecyclerView != null)) {
            chatMessageListRecyclerView.scrollToPosition(i11 + i10);
        }
        U0();
        notifyItemInserted(i10);
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
    }

    public void l(int i10, x3 x3Var) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onNewSystemMessageAdded at position " + i10);
        notifyItemInserted(i10);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
            z3 j10 = x3Var.j();
            z3.c t10 = j10.t();
            if (t10 == z3.c.SYSTEM_RESOLVED || t10 == z3.c.SYSTEM_DIALOG_RESOLVED) {
                boolean b10 = m7.b.b(y7.p.lp_scroll_to_bottom_after_resolve_conversation);
                if (this.f18226m && this.f18225l) {
                    this.f18221h.u2(i10, "onNewSystemMessageAdded");
                    notifyItemRemoved(i10);
                    chatMessageListRecyclerView.invalidateItemDecorations();
                    if (b10) {
                        N0();
                    }
                } else if (j10.h() != -8 || !this.f18227n) {
                    cVar.a("MessagesAsListAdapter", "onNewSystemMessageAdded, resolve message. scrolling to position: " + i10);
                    if (i10 > D()) {
                        if (i10 == this.f18221h.P2() - 1) {
                            chatMessageListRecyclerView.scrollBy(0, Integer.MAX_VALUE);
                        } else {
                            chatMessageListRecyclerView.scrollToPosition(i10);
                            cVar.a("MessagesAsListAdapter", "onNewSystemMessageAdded: scrollToPosition: " + i10);
                        }
                    }
                } else {
                    this.f18221h.u2(i10, "onNewSystemMessageAdded");
                    notifyItemRemoved(i10);
                    chatMessageListRecyclerView.invalidateItemDecorations();
                }
                long i11 = x3Var.j().i();
                if (i11 > this.G && this.f18221h.V0()) {
                    chatMessageListRecyclerView.smoothScrollToPosition(this.f18221h.P2());
                    this.G = i11;
                }
            } else if (t10 == z3.c.SYSTEM_MASKED) {
                cVar.a("MessagesAsListAdapter", "onNewSystemMessageAdded, system masked message. scrolling to position: " + i10);
                chatMessageListRecyclerView.scrollToPosition(i10);
            } else if (t10 == z3.c.CONTROLLER_SYSTEM) {
                int D2 = D();
                cVar.a("MessagesAsListAdapter", "new Auto Message at position: " + i10 + " lastUIItemPosition = " + D2 + " getItemCount() = " + getItemCount());
                if (D2 + 1 == i10) {
                    cVar.a("MessagesAsListAdapter", "onNewSystemMessageAdded: scrollToPosition: " + i10);
                    chatMessageListRecyclerView.scrollToPosition(i10);
                }
            }
            Z(chatMessageListRecyclerView.getResources().getString(y.lp_accessibility_new_system_message), x3Var);
        }
    }

    public void m(int i10, String str, int i11) {
        int D2 = D();
        s sVar = this.f18220g.get();
        if (D2 >= i11 || this.f18231r || sVar == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagesAsListAdapter", "notifyUnreadMessagesChanged: don't show scrollDownIndicator. getLastVisibleItemPosition(" + D2 + ") > indexNumOfUnreadAgentMessage(" + i11 + ")");
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("MessagesAsListAdapter", "notifyUnreadMessagesChanged: getLastVisibleItemPosition(" + D2 + ") < indexNumOfUnreadAgentMessage(" + i11 + "). ShowScrollDownIndicator.");
        sVar.d(i10, str);
        if (m7.b.b(y7.p.scroll_down_indicator_unread_summary_enabled)) {
            this.f18221h.I2(true);
        }
    }

    public void n(int i10, Bundle bundle) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onMessageUpdated position: " + i10 + " changes = " + bundle);
        if (bundle == null || bundle.isEmpty()) {
            notifyItemChanged(i10);
        } else {
            notifyItemChanged(i10, bundle);
            if (this.C) {
                p0();
            }
        }
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
    }

    public boolean o(int i10) {
        x3 j12 = this.f18221h.j1(i10);
        if (j12 != null && j12.j().t() == z3.c.DATE_HEADER) {
            return true;
        }
        return false;
    }

    public void p(int i10) {
        if (this.F) {
            notifyItemChanged(i10, "payload.update_timestamp");
        }
    }

    public void q0() {
        this.F = false;
        this.f18224k.g();
        this.f18221h.j2();
        H0();
        a0();
    }

    /* renamed from: r0 */
    public void onBindViewHolder(@NonNull l9.b bVar, int i10) {
        long j10;
        k8.a aVar;
        I0(bVar);
        x3 j12 = this.f18221h.j1(i10);
        boolean z10 = true;
        if (i10 == this.f18221h.P2() - 1) {
            this.f18221h.I2(false);
            s sVar = this.f18220g.get();
            if (sVar != null) {
                sVar.c();
            }
        }
        if (j12 == null) {
            u7.c.f17176a.a("MessagesAsListAdapter", "onBindViewHolder position: " + i10 + " message is null, skipping binding");
            return;
        }
        z3 j11 = j12.j();
        String e10 = j11.e();
        switch (h.f18256a[j11.t().ordinal()]) {
            case 1:
                ((q0) bVar).I(e10);
                break;
            case 2:
                u7.c.f17176a.a("MessagesAsListAdapter", "onBindViewHolder position: " + i10 + " systemDialogResolved");
                r0 r0Var = (r0) bVar;
                r0Var.U(this.f18226m);
                r0Var.I(e10);
                r0Var.Q();
                break;
            case 3:
                t0 t0Var = (t0) bVar;
                t0Var.I(e10);
                t0Var.Q();
                if (j11.h() != -8) {
                    t0Var.U(this.f18225l, this.f18226m);
                    break;
                } else {
                    t0Var.U(true, this.f18227n);
                    break;
                }
            case 4:
                s0 s0Var = (s0) bVar;
                s0Var.I(e10);
                s0Var.Q();
                break;
            case 5:
                q qVar = (q) bVar;
                qVar.U(e10, true);
                j10 = j11.i();
                qVar.M(j11.i());
                qVar.Q();
                break;
            case 6:
                p pVar = (p) bVar;
                j10 = j11.i();
                pVar.b0(j12.d());
                pVar.d0(j12.e());
                Q0(j11, e10, pVar);
                break;
            case 7:
                l8.d dVar = (l8.d) bVar;
                j10 = j11.i();
                dVar.b0(j12.d());
                dVar.d0(j12.e());
                Q0(j11, e10, dVar);
                break;
            case 8:
                l8.g gVar = (l8.g) bVar;
                gVar.i0();
                gVar.b0(j12.d());
                gVar.C(gVar.itemView.getContext().getString(y.lp_accessibility_agent_is_typing));
                break;
            case 9:
            case 10:
                l8.a aVar2 = (l8.a) bVar;
                j10 = j11.i();
                aVar2.b0(j12.d());
                aVar2.d0(j12.e());
                Q0(j11, e10, aVar2);
                u3 f10 = j12.f();
                if (f10 != null) {
                    aVar2.n0(f10.f(), f10.g(), f10.e(), f10.d());
                    aVar2.i0().i(f10.c());
                }
                aVar2.k0(new j(this, j12, aVar2));
                aVar2.j0(new k(this, j12, aVar2, j11));
                break;
            case 11:
                l8.m mVar = (l8.m) bVar;
                j10 = j11.i();
                mVar.b0(j12.d());
                mVar.d0(j12.e());
                Q0(j11, e10, mVar);
                break;
            case 12:
                l8.c cVar = (l8.c) bVar;
                j10 = j11.i();
                cVar.b0(j12.d());
                cVar.d0(j12.e());
                cVar.t0(j11.s());
                cVar.u0(j11.s());
                Q0(j11, e10, cVar);
                break;
            case 13:
            case 14:
                j10 = j11.i();
                R0(j11, e10, (i0) bVar);
                break;
            case 15:
            case 16:
            case 17:
                v vVar = (v) bVar;
                R0(j11, e10, vVar);
                j10 = j11.i();
                u3 f11 = j12.f();
                if (f11 != null) {
                    vVar.w0(f11.f(), f11.g(), f11.e(), f11.d());
                    vVar.r0().i(f11.c());
                }
                vVar.t0(new f8.h(this, j12, vVar));
                vVar.s0(new i(this, j12, vVar, j11));
                break;
            case 18:
            case 19:
                j10 = j11.i();
                R0(j11, e10, (l8.c0) bVar);
                break;
            case 20:
                m0 m0Var = (m0) bVar;
                R0(j11, e10, m0Var);
                u3 f12 = j12.f();
                if (f12 != null) {
                    String f13 = f12.f();
                    m0Var.P0(f13, f12.e(), j12);
                    w B2 = n0.b().a().B();
                    if (B2.s(f13)) {
                        m0Var.K0(f13, B2.m(), B2.l());
                    }
                }
                bVar.Q();
                break;
            case 21:
                j10 = j11.i();
                R0(j11, e10, (l8.w) bVar);
                break;
            case 22:
                v0 v0Var = (v0) bVar;
                v0Var.I(e10);
                v0Var.Q();
                break;
            case 23:
                l8.f fVar = (l8.f) bVar;
                z3 j13 = j12.j();
                if (-5 != j11.h()) {
                    z10 = false;
                }
                ca.a d02 = d0(j13, false, z10);
                fVar.d0(j12.e());
                fVar.n0(j12, d02, (ca.b) null);
                if (-5 == j11.h()) {
                    fVar.c0();
                } else {
                    fVar.b0(j12.d());
                }
                Q0(j11, (String) null, fVar);
                break;
            case 24:
                l8.f fVar2 = (l8.f) bVar;
                z3 j14 = j12.j();
                boolean g02 = g0(bVar, j12.j());
                if (-5 != j11.h()) {
                    z10 = false;
                }
                fVar2.n0(j12, d0(j14, g02, z10), new l(this));
                fVar2.M(j11.i());
                fVar2.b0(j12.d());
                break;
            case 25:
                o0 o0Var = (o0) bVar;
                o0Var.I(e10);
                o0Var.Q();
                break;
            case 26:
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("MessagesAsListAdapter", "onBindViewHolder position: " + i10 + " cobrowse");
                u uVar = (u) bVar;
                uVar.M(j11.i());
                uVar.d0(j12.e());
                uVar.b0(j12.d());
                d3 h10 = ta.c.f28356i.h(this.f18234u, j12.j().e());
                if (h10 == null) {
                    uVar.r0(true);
                    break;
                } else {
                    cVar2.a("MessagesAsListAdapter", "cobrowsetable dialogId " + h10.f25521d + "   isPresentable: " + h10.g() + "    isClosed: " + h10.c() + "    isJoinable: " + h10.e() + "   isInvite: " + h10.d() + "     sessionState: " + h10.f25520c + "    notificationKey: " + h10.f25523f + "   metadataPresent: " + true);
                    uVar.q0(h10, this.f18234u);
                    uVar.r0(h10.g());
                    break;
                }
            case 27:
                ((u0) bVar).M(j11.i());
                break;
        }
        j10 = -1;
        if (!(j10 == -1 || (aVar = this.f18222i) == null)) {
            aVar.a((int) j10, bVar, j12.f());
        }
        bVar.y();
    }

    public void s() {
        try {
            y9.d dVar = new y9.d(new JSONObject(this.f18221h.k1().j().e()));
            if (dVar.g().isEmpty()) {
                u7.c.f17176a.d("MessagesAsListAdapter", r7.a.ERR_00000043, "Failed to parse JSON, List is empty");
                return;
            }
            ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
            if (chatMessageListRecyclerView != null) {
                chatMessageListRecyclerView.getAnnouncer().p(fa.b.c(chatMessageListRecyclerView.getContext(), dVar));
            }
        } catch (JSONException e10) {
            u7.c.f17176a.e("MessagesAsListAdapter", r7.a.ERR_00000043, "Failed to parse JSON", e10);
        }
    }

    /* renamed from: s0 */
    public void onBindViewHolder(@NonNull l9.b bVar, int i10, @NonNull List<Object> list) {
        boolean z10;
        if (!list.isEmpty()) {
            for (Object next : list) {
                z3 j10 = this.f18221h.j1(i10).j();
                if (j10.t() == z3.c.AGENT_QUICK_REPLIES) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ("payload.update_timestamp".equals(next) && !z10) {
                    bVar.z();
                    bVar.Q();
                } else if (next instanceof Bundle) {
                    bVar.m((Bundle) next, j10);
                }
            }
            return;
        }
        super.onBindViewHolder(bVar, i10, list);
    }

    public void t(int i10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onItemRemoved position: " + i10);
        notifyItemRemoved(i10);
        if (this.C && i10 > 0) {
            p0();
        }
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
    }

    /* access modifiers changed from: package-private */
    public void t0() {
        this.f18221h.k2();
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.postDelayed(new f8.g(this), RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
        }
    }

    public void u(int i10, int i11) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onClearAllMessages itemCount: " + i11);
        notifyItemRangeRemoved(i10, i11);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        s sVar = this.f18220g.get();
        if (chatMessageListRecyclerView != null && sVar != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
            sVar.c();
        }
    }

    /* access modifiers changed from: package-private */
    public void u0() {
        this.f18221h.l2();
    }

    public void v(long j10, Runnable runnable) {
        if (!this.F) {
            A(runnable);
        } else if (j10 > 0) {
            this.E.postDelayed(runnable, j10);
        } else {
            this.E.post(runnable);
        }
    }

    @NonNull
    /* renamed from: v0 */
    public l9.b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        z3.c cVar;
        l9.b bVar;
        View view;
        View view2;
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i10 > 0) {
            cVar = z3.c.values()[i10];
        } else {
            cVar = z3.c.SYSTEM_RESOLVED;
        }
        switch (h.f18256a[cVar.ordinal()]) {
            case 1:
                return new q0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_load_more, viewGroup, false));
            case 2:
                return new r0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_system_dialog_resolved, viewGroup, false));
            case 3:
                return new t0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_system_resolved, viewGroup, false));
            case 4:
                return new s0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_system, viewGroup, false));
            case 5:
                return new q(from.inflate(y7.v.lpmessaging_ui_chat_bubble_brand, viewGroup, false), this.f18222i);
            case 6:
                return new p(from.inflate(y7.v.lpmessaging_ui_chat_bubble_agent, viewGroup, false));
            case 7:
                return new l8.d(from.inflate(y7.v.lpmessaging_ui_chat_bubble_agent, viewGroup, false));
            case 8:
                return new l8.g(from.inflate(y7.v.lpmessaging_ui_chat_bubble_agent_is_typing, viewGroup, false));
            case 9:
            case 10:
                bVar = new l8.a(from.inflate(y7.v.lpmessaging_ui_chat_image_bubble_agent, viewGroup, false), cVar);
                break;
            case 11:
                if (m7.b.b(y7.p.link_preview_use_big_picture)) {
                    view = from.inflate(y7.v.lpmessaging_ui_chat_url_bubble_agent, viewGroup, false);
                } else {
                    view = from.inflate(y7.v.lpmessaging_ui_chat_url_small_bubble_agent, viewGroup, false);
                }
                return new l8.m(view, this.f18222i);
            case 12:
                return new l8.c(from.inflate(y7.v.lpmessaging_ui_chat_form_invitation_bubble_agent, viewGroup, false), this.f18234u);
            case 13:
            case 14:
                bVar = new i0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_consumer, viewGroup, false), cVar);
                break;
            case 15:
            case 16:
            case 17:
                bVar = new v(from.inflate(y7.v.lpmessaging_ui_chat_image_bubble_consumer, viewGroup, false), cVar);
                break;
            case 18:
            case 19:
                if (m7.b.b(y7.p.link_preview_use_big_picture)) {
                    view2 = from.inflate(y7.v.lpmessaging_ui_chat_url_bubble_consumer, viewGroup, false);
                } else {
                    view2 = from.inflate(y7.v.lpmessaging_ui_chat_url_small_bubble_consumer, viewGroup, false);
                }
                bVar = new l8.c0(view2, cVar, this.f18222i);
                break;
            case 20:
                return new m0(from.inflate(y7.v.lpmessaging_ui_chat_voice_bubble_consumer, viewGroup, false), z3.c.CONSUMER_VOICE, this.f18234u);
            case 21:
                bVar = new l8.w(from.inflate(y7.v.lpmessaging_ui_chat_bubble_consumer, viewGroup, false), cVar);
                break;
            case 22:
                return new v0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_unread_indicator, viewGroup, false));
            case 23:
                return new l8.f(from.inflate(y7.v.lpmessaging_ui_chat_structured_content_agent, viewGroup, false), this.f18234u);
            case 24:
                return new l8.f(from.inflate(y7.v.lpmessaging_ui_chat_structured_content_agent, viewGroup, false), this.f18234u);
            case 25:
                return new o0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_controller_system, viewGroup, false));
            case 26:
                return new u(from.inflate(y7.v.lpmessaging_ui_chat_bubble_cobrowse, viewGroup, false));
            case 27:
                return new u0(from.inflate(y7.v.lpmessaging_ui_chat_bubble_date_header, viewGroup, false));
            default:
                return null;
        }
        return bVar;
    }

    public void w(@Nullable View view) {
        if (view != null) {
            androidx.core.view.n0.D0(view, 0.0f);
            b0(view, 1);
        }
    }

    public void w0() {
        this.f18229p = c9.d.f17408a.o();
        this.f18221h.m2();
        this.F = true;
        G0();
        if (!this.f18228o) {
            B0();
        }
    }

    public int x() {
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView == null || chatMessageListRecyclerView.getLayoutManager() == null) {
            return -1;
        }
        return ((StickyHeadersLinearLayoutManager) chatMessageListRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
    }

    public void y(@Nullable View view, int i10) {
        if (view != null) {
            androidx.core.view.n0.D0(view, 10.0f);
            b0(view, 2);
        }
    }

    /* renamed from: y0 */
    public void onViewAttachedToWindow(@NonNull l9.b bVar) {
        super.onViewAttachedToWindow(bVar);
        bVar.L(this);
        bVar.x();
    }

    public void z(int i10) {
        int P2 = this.f18221h.P2() - 1;
        u7.c cVar = u7.c.f17176a;
        cVar.a("MessagesAsListAdapter", "onNewUserMessageAdded, at position: " + i10 + " scrolling to the end position: " + P2);
        notifyItemInserted(i10);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.f18219f.get();
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.invalidateItemDecorations();
            cVar.a("MessagesAsListAdapter", "onNewUserMessageAdded: scrollToPosition: " + P2);
            if (i10 > P2 / 2) {
                chatMessageListRecyclerView.scrollToPosition(P2);
            }
            chatMessageListRecyclerView.invalidateItemDecorations();
        }
    }

    /* renamed from: z0 */
    public void onViewDetachedFromWindow(@NonNull l9.b bVar) {
        super.onViewDetachedFromWindow(bVar);
        bVar.P();
    }
}
