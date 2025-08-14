package s7;

import android.content.Context;
import com.liveperson.infra.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import w7.a;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000  2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b/\u00100J6\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0002J\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002JF\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dJ&\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bJ\u0006\u0010!\u001a\u00020\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010#R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-¨\u00061"}, d2 = {"Ls7/b;", "", "", "brandId", "token", "", "Lorg/json/JSONObject;", "logList", "", "certificatePinningKeys", "", "j", "Landroid/content/Context;", "applicationContext", "appId", "g", "transactionId", "", "isSuccess", "Ls7/a;", "event", "errorCode", "errorMessage", "context", "h", "conversationId", "k", "domain", "l", "Lw7/a;", "consumerManager", "m", "i", "f", "a", "Ljava/lang/String;", "b", "c", "d", "e", "Z", "isInitialized", "lpToken", "Ljava/util/List;", "Lc9/b;", "Lc9/b;", "eventManagerPreferences", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class b {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f17159i = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f17160a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f17161b = "";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f17162c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f17163d = "";

    /* renamed from: e  reason: collision with root package name */
    private boolean f17164e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public String f17165f = "";
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List<String> f17166g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public c9.b f17167h = new c9.b();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004¨\u0006\u0016"}, d2 = {"Ls7/b$a;", "", "", "CHANNEL", "Ljava/lang/String;", "KEY_ACCOUNT_ID", "KEY_CHANNEL", "KEY_CONVERSATION_ID", "KEY_ERROR_CODE", "KEY_ERROR_MESSAGE", "KEY_EVENT_TYPE", "KEY_OUTBOUND_NUMBER", "KEY_REPORTER", "KEY_TIMESTAMP", "KEY_TRANSACTION_ID", "KEY_VALUE", "KEY_VERSION", "REPORTER", "TAG", "VERSION", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\t"}, d2 = {"s7/b$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "value", "", "b", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: s7.b$b  reason: collision with other inner class name */
    public static final class C0239b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f17168a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f17169b;

        C0239b(b bVar, String str) {
            this.f17168a = bVar;
            this.f17169b = str;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_0000015B;
            cVar.d("EventManagerService", aVar, "sendLogsToEventManager: Failed to send logs to event manager. {" + exc + '}');
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("EventManagerService", "sendLogsToEventManager: Successfully " + str + " events by event manager. Clear events from cache");
            this.f17168a.f17167h.h(this.f17169b);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"s7/b$c", "Ll7/b;", "Lw7/a$a;", "oldState", "newState", "Ln8/a;", "oldConsumer", "newConsumer", "", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements l7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f17170a;

        c(b bVar) {
            this.f17170a = bVar;
        }

        public void a(@NotNull a.C0243a aVar, @NotNull a.C0243a aVar2, n8.a aVar3, n8.a aVar4) {
            String str;
            if (aVar2 == a.C0243a.AUTHENTICATED) {
                List<String> list = null;
                if (aVar4 != null) {
                    str = aVar4.a();
                } else {
                    str = null;
                }
                if (str != null && aVar4.d() != null) {
                    this.f17170a.f17165f = aVar4.d();
                    b bVar = this.f17170a;
                    k7.a c10 = aVar4.c();
                    if (c10 != null) {
                        list = c10.d();
                    }
                    bVar.f17166g = list;
                    this.f17170a.i(aVar4.a(), this.f17170a.f17165f, this.f17170a.f17166g);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0014 A[Catch:{ Exception -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001e A[Catch:{ Exception -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002e A[Catch:{ Exception -> 0x006e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j(java.lang.String r11, java.lang.String r12, java.util.List<? extends org.json.JSONObject> r13, java.util.List<java.lang.String> r14) {
        /*
            r10 = this;
            java.lang.String r0 = "EventManagerService"
            java.lang.String r1 = r10.f17165f     // Catch:{ Exception -> 0x006e }
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0011
            int r1 = r1.length()     // Catch:{ Exception -> 0x006e }
            if (r1 != 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r1 = 0
            goto L_0x0012
        L_0x0011:
            r1 = 1
        L_0x0012:
            if (r1 == 0) goto L_0x001e
            u7.c r11 = u7.c.f17176a     // Catch:{ Exception -> 0x006e }
            r7.a r12 = r7.a.ERR_0000015B     // Catch:{ Exception -> 0x006e }
            java.lang.String r13 = "sendLogsToEventManager: Failed to send logs to Event Manager. Missing Token"
            r11.d(r0, r12, r13)     // Catch:{ Exception -> 0x006e }
            return
        L_0x001e:
            java.lang.String r1 = r10.f17163d     // Catch:{ Exception -> 0x006e }
            if (r1 == 0) goto L_0x002b
            int r1 = r1.length()     // Catch:{ Exception -> 0x006e }
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r1 = 0
            goto L_0x002c
        L_0x002b:
            r1 = 1
        L_0x002c:
            if (r1 == 0) goto L_0x0052
            w7.b r1 = w7.b.e()     // Catch:{ Exception -> 0x006e }
            java.lang.String r4 = "site_settings_event_manager_domain_preference_key"
            java.lang.String r5 = "appLevelPreferences"
            r6 = 0
            java.lang.String r1 = r1.i(r4, r5, r6)     // Catch:{ Exception -> 0x006e }
            r10.f17163d = r1     // Catch:{ Exception -> 0x006e }
            if (r1 == 0) goto L_0x0045
            int r1 = r1.length()     // Catch:{ Exception -> 0x006e }
            if (r1 != 0) goto L_0x0046
        L_0x0045:
            r2 = 1
        L_0x0046:
            if (r2 == 0) goto L_0x0052
            u7.c r11 = u7.c.f17176a     // Catch:{ Exception -> 0x006e }
            r7.a r12 = r7.a.ERR_0000015B     // Catch:{ Exception -> 0x006e }
            java.lang.String r13 = "sendLogsToEventManager: Failed to send logs to Event Manager. Missing domain"
            r11.d(r0, r12, r13)     // Catch:{ Exception -> 0x006e }
            return
        L_0x0052:
            u7.c r1 = u7.c.f17176a     // Catch:{ Exception -> 0x006e }
            java.lang.String r2 = "sendLogsToEventManager: Sending logs to event manager...."
            r1.a(r0, r2)     // Catch:{ Exception -> 0x006e }
            w8.f r1 = new w8.f     // Catch:{ Exception -> 0x006e }
            java.lang.String r4 = r10.f17163d     // Catch:{ Exception -> 0x006e }
            s7.b$b r9 = new s7.b$b     // Catch:{ Exception -> 0x006e }
            r9.<init>(r10, r11)     // Catch:{ Exception -> 0x006e }
            r3 = r1
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x006e }
            r1.execute()     // Catch:{ Exception -> 0x006e }
            goto L_0x008c
        L_0x006e:
            r11 = move-exception
            u7.c r12 = u7.c.f17176a
            r7.a r13 = r7.a.ERR_0000015B
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "sendLogsToEventManager: Failed to send logs to event manager. {"
            r14.append(r1)
            r14.append(r11)
            r11 = 125(0x7d, float:1.75E-43)
            r14.append(r11)
            java.lang.String r11 = r14.toString()
            r12.d(r0, r13, r11)
        L_0x008c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.b.j(java.lang.String, java.lang.String, java.util.List, java.util.List):void");
    }

    public final void f() {
        this.f17167h.b();
    }

    public final void g(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this.f17160a = str;
        this.f17162c = str2;
        this.f17167h.j(context);
        this.f17164e = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001b A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0023 A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a4 A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b9 A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c0 A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cc A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fe A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x010e A[Catch:{ Exception -> 0x011e }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(@org.jetbrains.annotations.NotNull java.lang.String r7, java.lang.String r8, boolean r9, @org.jetbrains.annotations.NotNull s7.a r10, java.lang.String r11, java.lang.String r12, @org.jetbrains.annotations.NotNull android.content.Context r13) {
        /*
            r6 = this;
            java.lang.String r0 = "EventManagerService"
            boolean r1 = r6.f17164e     // Catch:{ Exception -> 0x011e }
            if (r1 != 0) goto L_0x000b
            c9.b r1 = r6.f17167h     // Catch:{ Exception -> 0x011e }
            r1.j(r13)     // Catch:{ Exception -> 0x011e }
        L_0x000b:
            r13 = 0
            r1 = 1
            if (r8 == 0) goto L_0x0018
            int r2 = r8.length()     // Catch:{ Exception -> 0x011e }
            if (r2 != 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            r2 = 0
            goto L_0x0019
        L_0x0018:
            r2 = 1
        L_0x0019:
            if (r2 == 0) goto L_0x0023
            u7.c r7 = u7.c.f17176a     // Catch:{ Exception -> 0x011e }
            java.lang.String r8 = "No transactionId found. Ignore event"
            r7.a(r0, r8)     // Catch:{ Exception -> 0x011e }
            return
        L_0x0023:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x011e }
            r2.<init>()     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "eventType"
            java.lang.String r4 = r10.getEventName()     // Catch:{ Exception -> 0x011e }
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "timestamp"
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x011e }
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "accountId"
            r2.put(r3, r7)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "transactionId"
            r2.put(r3, r8)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "channel"
            java.lang.String r4 = "inapp"
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "v"
            java.lang.String r4 = "1.0"
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "reporter"
            java.lang.String r4 = "mobile_sdk_android"
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "value"
            r2.put(r3, r9)     // Catch:{ Exception -> 0x011e }
            java.lang.String r9 = r6.f17162c     // Catch:{ Exception -> 0x011e }
            int r9 = r9.length()     // Catch:{ Exception -> 0x011e }
            if (r9 != 0) goto L_0x0068
            r9 = 1
            goto L_0x0069
        L_0x0068:
            r9 = 0
        L_0x0069:
            if (r9 == 0) goto L_0x0090
            int r9 = r7.length()     // Catch:{ Exception -> 0x011e }
            if (r9 <= 0) goto L_0x0073
            r9 = 1
            goto L_0x0074
        L_0x0073:
            r9 = 0
        L_0x0074:
            if (r9 == 0) goto L_0x0090
            u7.c r9 = u7.c.f17176a     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "logEvent: Missing appId, trying to get it from shared preference."
            r9.a(r0, r3)     // Catch:{ Exception -> 0x011e }
            w7.b r9 = w7.b.e()     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "APP_ID_PREFERENCE_KEY"
            java.lang.String r4 = ""
            java.lang.String r9 = r9.i(r3, r7, r4)     // Catch:{ Exception -> 0x011e }
            r6.f17162c = r9     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "outboundNumber"
            r2.put(r3, r9)     // Catch:{ Exception -> 0x011e }
        L_0x0090:
            s7.a r9 = s7.a.CONVERSATION     // Catch:{ Exception -> 0x011e }
            if (r10 != r9) goto L_0x00ab
            java.lang.String r3 = r6.f17161b     // Catch:{ Exception -> 0x011e }
            if (r3 == 0) goto L_0x00a1
            int r3 = r3.length()     // Catch:{ Exception -> 0x011e }
            if (r3 != 0) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            r3 = 0
            goto L_0x00a2
        L_0x00a1:
            r3 = 1
        L_0x00a2:
            if (r3 != 0) goto L_0x00ab
            java.lang.String r3 = "conversationId"
            java.lang.String r4 = r6.f17161b     // Catch:{ Exception -> 0x011e }
            r2.put(r3, r4)     // Catch:{ Exception -> 0x011e }
        L_0x00ab:
            if (r11 == 0) goto L_0x00b6
            int r3 = r11.length()     // Catch:{ Exception -> 0x011e }
            if (r3 != 0) goto L_0x00b4
            goto L_0x00b6
        L_0x00b4:
            r3 = 0
            goto L_0x00b7
        L_0x00b6:
            r3 = 1
        L_0x00b7:
            if (r3 != 0) goto L_0x00be
            java.lang.String r3 = "errCode"
            r2.put(r3, r11)     // Catch:{ Exception -> 0x011e }
        L_0x00be:
            if (r12 == 0) goto L_0x00c9
            int r11 = r12.length()     // Catch:{ Exception -> 0x011e }
            if (r11 != 0) goto L_0x00c7
            goto L_0x00c9
        L_0x00c7:
            r11 = 0
            goto L_0x00ca
        L_0x00c9:
            r11 = 1
        L_0x00ca:
            if (r11 != 0) goto L_0x00d1
            java.lang.String r11 = "errMsg"
            r2.put(r11, r12)     // Catch:{ Exception -> 0x011e }
        L_0x00d1:
            u7.c r11 = u7.c.f17176a     // Catch:{ Exception -> 0x011e }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x011e }
            r12.<init>()     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "Logging event '"
            r12.append(r3)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = r10.getEventName()     // Catch:{ Exception -> 0x011e }
            r12.append(r3)     // Catch:{ Exception -> 0x011e }
            java.lang.String r3 = "' with transactionId: "
            r12.append(r3)     // Catch:{ Exception -> 0x011e }
            r12.append(r8)     // Catch:{ Exception -> 0x011e }
            java.lang.String r8 = r12.toString()     // Catch:{ Exception -> 0x011e }
            r11.a(r0, r8)     // Catch:{ Exception -> 0x011e }
            c9.b r8 = r6.f17167h     // Catch:{ Exception -> 0x011e }
            java.lang.String r11 = r2.toString()     // Catch:{ Exception -> 0x011e }
            r8.g(r11, r7)     // Catch:{ Exception -> 0x011e }
            if (r10 != r9) goto L_0x0127
            java.lang.String r8 = r6.f17165f     // Catch:{ Exception -> 0x011e }
            if (r8 == 0) goto L_0x010b
            int r8 = r8.length()     // Catch:{ Exception -> 0x011e }
            if (r8 != 0) goto L_0x0109
            goto L_0x010b
        L_0x0109:
            r8 = 0
            goto L_0x010c
        L_0x010b:
            r8 = 1
        L_0x010c:
            if (r8 != 0) goto L_0x0127
            java.lang.String r8 = r6.f17165f     // Catch:{ Exception -> 0x011e }
            org.json.JSONObject[] r9 = new org.json.JSONObject[r1]     // Catch:{ Exception -> 0x011e }
            r9[r13] = r2     // Catch:{ Exception -> 0x011e }
            java.util.ArrayList r9 = kotlin.collections.r.f(r9)     // Catch:{ Exception -> 0x011e }
            java.util.List<java.lang.String> r10 = r6.f17166g     // Catch:{ Exception -> 0x011e }
            r6.j(r7, r8, r9, r10)     // Catch:{ Exception -> 0x011e }
            return
        L_0x011e:
            u7.c r7 = u7.c.f17176a
            r7.a r8 = r7.a.ERR_0000015A
            java.lang.String r9 = "Failed to log Event Manager event to log preferences"
            r7.d(r0, r8, r9)
        L_0x0127:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.b.h(java.lang.String, java.lang.String, boolean, s7.a, java.lang.String, java.lang.String, android.content.Context):void");
    }

    public final void i(@NotNull String str, @NotNull String str2, List<String> list) {
        boolean z10;
        Set<String> i10 = this.f17167h.i(str);
        if (i10 == null || i10.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u7.c.f17176a.i("EventManagerService", "sendLogsToEventManager: No logs found in cache.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String jSONObject : i10) {
            arrayList.add(new JSONObject(jSONObject));
        }
        j(str, str2, arrayList, list);
    }

    @NotNull
    public final b k(String str) {
        this.f17161b = str;
        return this;
    }

    public final void l(String str) {
        boolean z10;
        boolean z11;
        String str2 = this.f17163d;
        boolean z12 = false;
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || !Intrinsics.a(this.f17163d, str)) {
            this.f17163d = str;
            String str3 = this.f17165f;
            if (str3 == null || str3.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                String str4 = this.f17160a;
                if (str4 == null || str4.length() == 0) {
                    z12 = true;
                }
                if (!z12) {
                    i(this.f17160a, this.f17165f, this.f17166g);
                }
            }
        }
    }

    public final void m(@NotNull w7.a aVar) {
        aVar.s(new c(this));
    }
}
