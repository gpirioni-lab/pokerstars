package g;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import e.t;
import fd.f;
import h.d;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.u;
import retrofit2.v;
import wo.k;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11370a;

    /* renamed from: b  reason: collision with root package name */
    public String f11371b;

    /* renamed from: c  reason: collision with root package name */
    public d f11372c;

    /* renamed from: d  reason: collision with root package name */
    public c f11373d = new c();

    public class a implements retrofit2.d<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f11374a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OTCallback f11375b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ OTPublishersHeadlessSDK f11376c;

        public a(String str, OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.f11374a = str;
            this.f11375b = oTCallback;
            this.f11376c = oTPublishersHeadlessSDK;
        }

        /* access modifiers changed from: private */
        public void b(u uVar, String str, OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            OTLogger.a(4, "NetworkRequestHandler", "parsing appdata in BG thread");
            e.this.i(uVar, str, oTCallback, handler, oTPublishersHeadlessSDK, true);
        }

        public void onFailure(@NonNull retrofit2.b<String> bVar, @NonNull Throwable th2) {
            OTLogger.a(6, "NetworkRequestHandler", " network call response error out = " + th2.getMessage());
            e eVar = e.this;
            OTCallback oTCallback = this.f11375b;
            eVar.getClass();
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, eVar.f11370a.getResources().getString(f.err_ott_callback_failure), ""));
            }
        }

        public void onResponse(@NonNull retrofit2.b<String> bVar, @NonNull u<String> uVar) {
            OTResponse oTResponse;
            String a10 = uVar.a();
            OTLogger.a(4, "NetworkRequestHandler", " OTT response? = " + a10);
            if (uVar.h() != null) {
                long receivedResponseAtMillis = uVar.h().receivedResponseAtMillis() - uVar.h().sentRequestAtMillis();
                OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", new Object[]{"Time taken for OT SDK setup data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(receivedResponseAtMillis)), Long.valueOf(receivedResponseAtMillis % 1000)}));
            }
            String str = this.f11374a;
            String string = e.this.f11370a.getResources().getString(f.warn_ot_failure);
            if (c.o(a10)) {
                oTResponse = new OTResponse(OTResponseType.OT_ERROR, 2, string.replace(i.SDK_VERSION, str), "");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(a10);
                    if (jSONObject.has("culture") && jSONObject.has("domain")) {
                        if (jSONObject.has(Scopes.PROFILE)) {
                            oTResponse = null;
                        }
                    }
                    OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted");
                    oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                } catch (JSONException e10) {
                    OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted" + e10.toString());
                    oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                }
            }
            if (oTResponse != null) {
                OTCallback oTCallback = this.f11375b;
                if (oTCallback != null) {
                    oTCallback.onFailure(oTResponse);
                    return;
                }
                return;
            }
            u<String> uVar2 = uVar;
            new Thread(new d(this, uVar2, a10, this.f11375b, new Handler(Looper.getMainLooper()), this.f11376c)).start();
        }
    }

    public class b implements retrofit2.d<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OTCallback f11378a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OTResponse f11379b;

        public b(OTCallback oTCallback, OTResponse oTResponse) {
            this.f11378a = oTCallback;
            this.f11379b = oTResponse;
        }

        /* access modifiers changed from: private */
        public void c(u uVar, OTCallback oTCallback, Handler handler, OTResponse oTResponse) {
            OTLogger.a(4, "NetworkRequestHandler", "Parsing IAB data in BG thread.");
            Context context = e.this.f11370a;
            new t(context).k(context, (String) uVar.a());
            if (oTCallback != null) {
                OTLogger.a(3, "NetworkRequestHandler", "Parsing IAB data complete, sending app callback.");
                handler.post(new g(oTCallback, oTResponse));
            }
        }

        public void onFailure(retrofit2.b<String> bVar, Throwable th2) {
            OTLogger.a(6, "NetworkRequestHandler", " IAB Vendorlist Api Failed " + " :  " + th2.getMessage());
            OTCallback oTCallback = this.f11378a;
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 102, " IAB Vendorlist Api Failed ", ""));
            }
        }

        public void onResponse(retrofit2.b<String> bVar, u<String> uVar) {
            OTLogger.a(4, "NetworkRequestHandler", " IAB Vendorlist Api Success : " + uVar.a());
            if (uVar.h() != null) {
                long receivedResponseAtMillis = uVar.h().receivedResponseAtMillis() - uVar.h().sentRequestAtMillis();
                OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", new Object[]{"Time taken for IAB Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(receivedResponseAtMillis)), Long.valueOf(receivedResponseAtMillis % 1000)}));
            }
            u<String> uVar2 = uVar;
            new Thread(new f(this, uVar2, this.f11378a, new Handler(Looper.getMainLooper()), this.f11379b)).start();
        }
    }

    public e(@NonNull Context context) {
        this.f11370a = context;
        this.f11372c = new d(context, "OTT_DEFAULT_USER");
    }

    /* access modifiers changed from: private */
    public Response c(String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, Interceptor.Chain chain) {
        String str5;
        Request.Builder builder;
        String str6;
        Request request = chain.request();
        Request.Builder header = request.newBuilder().header("location", str).header(MimeTypes.BASE_TYPE_APPLICATION, str2).header("lang", str3).header(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, str4);
        if (this.f11372c.a().contains("OT_SDK_API_FETCH_TIMESTAMP")) {
            str5 = this.f11372c.a().getString("OT_SDK_API_FETCH_TIMESTAMP", (String) null);
        } else {
            str5 = null;
        }
        OTLogger.a(3, "NetworkRequestHandler", "Last launch timestamp : " + str5);
        if (!c.o(str5)) {
            header = header.header("x-onetrust-lastlaunch", str5);
            OTLogger.a(3, "NetworkRequestHandler", "Added Last launch timestamp to header");
        }
        if (!c.o(oTSdkParams.getOTRegionCode())) {
            header = header.header("OT-Region-Code", oTSdkParams.getOTRegionCode());
        }
        if (!c.o(oTSdkParams.getOTCountryCode())) {
            header = header.header("OT-Country-Code", oTSdkParams.getOTCountryCode());
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
        if (otProfileSyncParams == null || c.o(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            OTLogger.a(4, "NetworkRequestHandler", "OT Profile Sync params not set, sending syncProfile false.");
            builder = header.header("fetchType", "APP_DATA_ONLY");
        } else {
            builder = header.header("fetchType", "APP_DATA_AND_SYNC_PROFILE");
            if (!c.o(otProfileSyncParams.getIdentifier())) {
                builder = builder.header("identifier", otProfileSyncParams.getIdentifier());
            }
            if (!c.o(otProfileSyncParams.getSyncProfileAuth())) {
                builder = builder.header("syncProfileAuth", otProfileSyncParams.getSyncProfileAuth());
            }
            if (!c.o(otProfileSyncParams.getTenantId())) {
                builder = builder.header("tenantId", otProfileSyncParams.getTenantId());
            }
            if (!c.o(otProfileSyncParams.getSyncGroupId())) {
                builder = builder.header("syncGroupId", otProfileSyncParams.getSyncGroupId());
            }
            String string = this.f11372c.a().getString("OT_ProfileSyncETag", (String) null);
            if (!c.o(string)) {
                builder = builder.header("profileSyncETag", string);
                str6 = "ETag set to Header = " + string;
            } else {
                str6 = "Empty ETag.";
            }
            OTLogger.a(3, "NetworkRequestHandler", str6);
        }
        builder.method(request.method(), request.body());
        return chain.proceed(builder.build());
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004c A[Catch:{ JSONException -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String b() {
        /*
            r9 = this;
            java.lang.String r0 = "identifierType"
            java.lang.String r1 = "fetch"
            java.lang.String r2 = "OneTrust"
            java.lang.String r3 = ""
            android.content.Context r4 = r9.f11370a
            h.d r5 = new h.d
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r5.<init>(r4, r6)
            r4 = 6
            android.content.SharedPreferences r6 = r5.a()     // Catch:{ JSONException -> 0x0028 }
            java.lang.String r7 = "OT_PROFILE_DATA"
            java.lang.String r6 = r6.getString(r7, r3)     // Catch:{ JSONException -> 0x0028 }
            boolean r7 = b.c.o(r6)     // Catch:{ JSONException -> 0x0028 }
            if (r7 != 0) goto L_0x0041
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0028 }
            r7.<init>(r6)     // Catch:{ JSONException -> 0x0028 }
            goto L_0x0046
        L_0x0028:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x005b }
            r7.<init>()     // Catch:{ JSONException -> 0x005b }
            java.lang.String r8 = "error while getting profile data json, err: "
            r7.append(r8)     // Catch:{ JSONException -> 0x005b }
            java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x005b }
            r7.append(r6)     // Catch:{ JSONException -> 0x005b }
            java.lang.String r6 = r7.toString()     // Catch:{ JSONException -> 0x005b }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r2, r6)     // Catch:{ JSONException -> 0x005b }
        L_0x0041:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005b }
            r7.<init>()     // Catch:{ JSONException -> 0x005b }
        L_0x0046:
            boolean r6 = r7.has(r1)     // Catch:{ JSONException -> 0x005b }
            if (r6 == 0) goto L_0x0075
            org.json.JSONObject r1 = r7.getJSONObject(r1)     // Catch:{ JSONException -> 0x005b }
            boolean r6 = r1.has(r0)     // Catch:{ JSONException -> 0x005b }
            if (r6 == 0) goto L_0x0075
            java.lang.String r0 = r1.getString(r0)     // Catch:{ JSONException -> 0x005b }
            goto L_0x0076
        L_0x005b:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r6 = "Could not load profile data while figuring the identifier type, err: "
            r1.append(r6)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0075:
            r0 = r3
        L_0x0076:
            boolean r1 = b.c.o(r0)
            if (r1 == 0) goto L_0x00e2
            android.content.SharedPreferences r0 = r5.a()
            java.lang.String r1 = "OT_CONSENT_INTEGRATION_DATA"
            java.lang.String r0 = r0.getString(r1, r3)
            r1 = 0
            boolean r5 = b.c.o(r0)     // Catch:{ JSONException -> 0x0094 }
            if (r5 != 0) goto L_0x00ad
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0094 }
            r5.<init>(r0)     // Catch:{ JSONException -> 0x0094 }
            r1 = r5
            goto L_0x00ad
        L_0x0094:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "error while returning consent integration data, err: "
            r5.append(r6)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r2, r0)
        L_0x00ad:
            boolean r0 = b.a.d(r1)
            if (r0 != 0) goto L_0x00b9
            java.lang.String r0 = "DefaultIdentifier"
            java.lang.String r3 = r1.optString(r0)
        L_0x00b9:
            boolean r0 = r9.j()
            if (r0 != 0) goto L_0x00cc
            h.e r0 = new h.e
            android.content.Context r1 = r9.f11370a
            r0.<init>((android.content.Context) r1)
            boolean r0 = r0.C()
            if (r0 == 0) goto L_0x00e1
        L_0x00cc:
            android.content.Context r0 = r9.f11370a
            com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams r0 = b.c.q(r0)
            com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams r0 = r0.getOtProfileSyncParams()
            java.lang.String r0 = r0.getIdentifierType()
            boolean r1 = b.c.o(r0)
            if (r1 != 0) goto L_0x00e1
            goto L_0x00e2
        L_0x00e1:
            r0 = r3
        L_0x00e2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g.e.b():java.lang.String");
    }

    public void e(@NonNull String str, @Nullable OTCallback oTCallback, @NonNull OTResponse oTResponse) {
        OTLogger.a(3, "NetworkRequestHandler", "IAB Vendor list Api called ");
        ((a) new v.b().c("https://geolocation.1trust.app/").b(k.f()).g(new OkHttpClient.Builder().build()).e().b(a.class)).a(str).enqueue(new b(oTCallback, oTResponse));
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x02f6 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0317 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0318 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00d0 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00f6 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00fb A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01cc A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x01d7 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01dc A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x020a A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0217 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x021a A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x021d A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0227 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x022a A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x023a A[SYNTHETIC, Splitter:B:63:0x023a] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0266 A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x028c A[Catch:{ JSONException -> 0x032e }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(@androidx.annotation.NonNull java.lang.String r24, @androidx.annotation.NonNull java.lang.String r25, @androidx.annotation.NonNull java.lang.String r26, int r27) {
        /*
            r23 = this;
            r1 = r23
            r0 = r27
            java.lang.String r2 = "AdvancedAnalyticsCategory"
            java.lang.String r3 = "IABTCF_AddtlConsent"
            java.lang.String r4 = "OTT_DATA_SUBJECT_IDENTIFIER"
            r5 = 4
            java.lang.String r6 = "NetworkRequestHandler"
            java.lang.String r7 = "Starting workmanager call"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r7)
            java.util.UUID r7 = java.util.UUID.randomUUID()
            java.lang.String r7 = r7.toString()
            android.content.Context r8 = r1.f11370a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference"
            r9.append(r10)
            java.lang.String r11 = "OTT_DEFAULT_USER"
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r12 = 0
            android.content.SharedPreferences r9 = r8.getSharedPreferences(r9, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r10)
            r13.append(r11)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r8.getSharedPreferences(r13, r12)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.String r15 = r14.toString()
            java.lang.String r5 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r13 = r13.getString(r5, r15)
            boolean r13 = e.x.v(r13, r12)
            java.lang.String r15 = "OT_ACTIVE_PROFILE_ID"
            r16 = 0
            java.lang.String r12 = ""
            if (r13 == 0) goto L_0x006c
            java.lang.String r13 = r9.getString(r15, r12)
            r17 = r7
            h.f r7 = new h.f
            r7.<init>(r8, r9, r13)
            r8 = 1
            goto L_0x0071
        L_0x006c:
            r17 = r7
            r7 = r16
            r8 = 0
        L_0x0071:
            r13 = 3
            if (r0 != r13) goto L_0x0077
            r19 = r7
            goto L_0x009e
        L_0x0077:
            boolean r18 = r23.j()
            if (r18 == 0) goto L_0x0081
            r19 = r7
            r7 = 0
            goto L_0x009f
        L_0x0081:
            h.e r13 = new h.e
            r19 = r7
            android.content.Context r7 = r1.f11370a
            r13.<init>((android.content.Context) r7)
            boolean r7 = r13.C()
            if (r7 == 0) goto L_0x009e
            h.d r7 = new h.d
            android.content.Context r13 = r1.f11370a
            r7.<init>(r13, r11)
            boolean r7 = r7.b()
            r13 = 1
            r7 = r7 ^ r13
            goto L_0x009f
        L_0x009e:
            r7 = 1
        L_0x009f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r20 = r9
            java.lang.String r9 = "Consent logging, isAnonymous flag = "
            r13.append(r9)
            r13.append(r7)
            java.lang.String r9 = r13.toString()
            r13 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r6, r9)
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x032e }
            r13 = r26
            r9.<init>(r13)     // Catch:{ JSONException -> 0x032e }
            android.content.Context r13 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            r21 = r2
            h.d r2 = new h.d     // Catch:{ JSONException -> 0x032e }
            r2.<init>(r13, r11)     // Catch:{ JSONException -> 0x032e }
            android.content.SharedPreferences r2 = r2.a()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = r2.getString(r4, r12)     // Catch:{ JSONException -> 0x032e }
            if (r2 != 0) goto L_0x00d1
            r2 = r12
        L_0x00d1:
            int r2 = r2.length()     // Catch:{ JSONException -> 0x032e }
            if (r2 <= 0) goto L_0x00f6
            java.lang.String r2 = "identifier"
            android.content.Context r13 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            r22 = r8
            h.d r8 = new h.d     // Catch:{ JSONException -> 0x032e }
            r8.<init>(r13, r11)     // Catch:{ JSONException -> 0x032e }
            android.content.SharedPreferences r8 = r8.a()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r4 = r8.getString(r4, r12)     // Catch:{ JSONException -> 0x032e }
            if (r4 != 0) goto L_0x00ed
            r4 = r12
        L_0x00ed:
            r9.put(r2, r4)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = "isAnonymous"
            r9.put(r2, r7)     // Catch:{ JSONException -> 0x032e }
            goto L_0x00f8
        L_0x00f6:
            r22 = r8
        L_0x00f8:
            r2 = 1
            if (r0 != r2) goto L_0x0194
            b.c r0 = r1.f11373d     // Catch:{ JSONException -> 0x032e }
            android.content.Context r2 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            boolean r0 = r0.A(r2)     // Catch:{ JSONException -> 0x032e }
            b.c r2 = r1.f11373d     // Catch:{ JSONException -> 0x032e }
            android.content.Context r4 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = r2.m(r4)     // Catch:{ JSONException -> 0x032e }
            if (r0 == 0) goto L_0x0128
            java.lang.String r0 = "tcStringV2"
            r9.put(r0, r2)     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r0.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r4 = "Consent logging for IAB template, setting tcStringV2 = "
            r0.append(r4)     // Catch:{ JSONException -> 0x032e }
            r0.append(r2)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x032e }
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
            goto L_0x012e
        L_0x0128:
            java.lang.String r0 = "Consent logging for non IAB template, not setting tcStringV2."
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
        L_0x012e:
            b.c r0 = r1.f11373d     // Catch:{ JSONException -> 0x032e }
            android.content.Context r2 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.v(r2)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = "syncGroup"
            r9.put(r2, r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r2.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r4 = "Consent logging, setting syncGroupID = "
            r2.append(r4)     // Catch:{ JSONException -> 0x032e }
            r2.append(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r2.toString()     // Catch:{ JSONException -> 0x032e }
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
            android.content.Context r0 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r0)     // Catch:{ JSONException -> 0x032e }
            boolean r2 = r0.contains(r3)     // Catch:{ JSONException -> 0x032e }
            if (r2 == 0) goto L_0x018b
            java.lang.String r0 = r0.getString(r3, r12)     // Catch:{ JSONException -> 0x032e }
            b.c r2 = r1.f11373d     // Catch:{ JSONException -> 0x032e }
            android.content.Context r3 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            boolean r2 = r2.A(r3)     // Catch:{ JSONException -> 0x032e }
            if (r2 == 0) goto L_0x0185
            java.lang.String r2 = "gacString"
            r9.put(r2, r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r2.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r3 = "Consent logging, setting google additional consent = "
            r2.append(r3)     // Catch:{ JSONException -> 0x032e }
            r2.append(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r2.toString()     // Catch:{ JSONException -> 0x032e }
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
            goto L_0x018b
        L_0x0185:
            java.lang.String r0 = "Consent logging for non IAB template, not setting google additional consent."
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
        L_0x018b:
            java.lang.String r0 = "identifierType"
            java.lang.String r2 = r23.b()     // Catch:{ JSONException -> 0x032e }
            r9.put(r0, r2)     // Catch:{ JSONException -> 0x032e }
        L_0x0194:
            android.content.Context r0 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r2.<init>()     // Catch:{ JSONException -> 0x032e }
            r2.append(r10)     // Catch:{ JSONException -> 0x032e }
            r2.append(r11)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x032e }
            r3 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r3)     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r3.<init>()     // Catch:{ JSONException -> 0x032e }
            r3.append(r10)     // Catch:{ JSONException -> 0x032e }
            r3.append(r11)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r3 = r3.toString()     // Catch:{ JSONException -> 0x032e }
            r4 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r4)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r7 = r14.toString()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r3 = r3.getString(r5, r7)     // Catch:{ JSONException -> 0x032e }
            boolean r3 = e.x.v(r3, r4)     // Catch:{ JSONException -> 0x032e }
            if (r3 == 0) goto L_0x01d7
            java.lang.String r3 = r2.getString(r15, r12)     // Catch:{ JSONException -> 0x032e }
            h.f r4 = new h.f     // Catch:{ JSONException -> 0x032e }
            r4.<init>(r0, r2, r3)     // Catch:{ JSONException -> 0x032e }
            r0 = 1
            goto L_0x01da
        L_0x01d7:
            r4 = r16
            r0 = 0
        L_0x01da:
            if (r0 == 0) goto L_0x01dd
            r2 = r4
        L_0x01dd:
            android.content.Context r0 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r3.<init>()     // Catch:{ JSONException -> 0x032e }
            r3.append(r10)     // Catch:{ JSONException -> 0x032e }
            r3.append(r11)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r3 = r3.toString()     // Catch:{ JSONException -> 0x032e }
            r4 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r4)     // Catch:{ JSONException -> 0x032e }
            h.d r7 = new h.d     // Catch:{ JSONException -> 0x032e }
            r7.<init>(r0, r11, r4)     // Catch:{ JSONException -> 0x032e }
            android.content.SharedPreferences r7 = r7.a()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r8 = r14.toString()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r5 = r7.getString(r5, r8)     // Catch:{ JSONException -> 0x032e }
            boolean r5 = e.x.v(r5, r4)     // Catch:{ JSONException -> 0x032e }
            if (r5 == 0) goto L_0x0217
            java.lang.String r4 = r3.getString(r15, r12)     // Catch:{ JSONException -> 0x032e }
            h.f r5 = new h.f     // Catch:{ JSONException -> 0x032e }
            r5.<init>(r0, r3, r4)     // Catch:{ JSONException -> 0x032e }
            r16 = r5
            r13 = 1
            goto L_0x0218
        L_0x0217:
            r13 = 0
        L_0x0218:
            if (r22 == 0) goto L_0x021d
            r0 = r19
            goto L_0x021f
        L_0x021d:
            r0 = r20
        L_0x021f:
            java.lang.String r4 = "OT_DS_DATA_ELEMENT_OBJECT"
            java.lang.String r4 = r0.getString(r4, r12)     // Catch:{ JSONException -> 0x032e }
            if (r13 == 0) goto L_0x022a
            r0 = r16
            goto L_0x022b
        L_0x022a:
            r0 = r3
        L_0x022b:
            java.lang.String r5 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r0.getString(r5, r12)     // Catch:{ JSONException -> 0x032e }
            boolean r5 = b.c.o(r0)     // Catch:{ JSONException -> 0x032e }
            r7 = 6
            java.lang.String r8 = "OneTrust"
            if (r5 != 0) goto L_0x0259
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0240 }
            r5.<init>(r0)     // Catch:{ JSONException -> 0x0240 }
            goto L_0x025e
        L_0x0240:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r5.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r10 = "error while returning culture domain data, err: "
            r5.append(r10)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x032e }
            r5.append(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r5.toString()     // Catch:{ JSONException -> 0x032e }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)     // Catch:{ JSONException -> 0x032e }
        L_0x0259:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x032e }
            r5.<init>()     // Catch:{ JSONException -> 0x032e }
        L_0x025e:
            r10 = r21
            boolean r0 = r5.has(r10)     // Catch:{ JSONException -> 0x032e }
            if (r0 == 0) goto L_0x0289
            java.lang.String r0 = r5.getString(r10)     // Catch:{ JSONException -> 0x032e }
            boolean r5 = b.c.o(r0)     // Catch:{ JSONException -> 0x032e }
            if (r5 != 0) goto L_0x0289
            java.lang.String r5 = "InteractionHandler"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r10.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r11 = "advanceAnalyticsCategory set by admin = "
            r10.append(r11)     // Catch:{ JSONException -> 0x032e }
            r10.append(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r10.toString()     // Catch:{ JSONException -> 0x032e }
            r10 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r5, r0)     // Catch:{ JSONException -> 0x032e }
            r0 = 1
            goto L_0x028a
        L_0x0289:
            r0 = 0
        L_0x028a:
            if (r0 == 0) goto L_0x02df
            f.c r5 = new f.c     // Catch:{ JSONException -> 0x032e }
            android.content.Context r0 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            r5.<init>(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = "INTERACTION_TYPE"
            java.lang.String r0 = r2.getString(r0, r12)     // Catch:{ JSONException -> 0x032e }
            boolean r2 = b.c.o(r0)     // Catch:{ JSONException -> 0x032e }
            if (r2 == 0) goto L_0x02a1
            java.lang.String r0 = "Banner - Close"
        L_0x02a1:
            r2 = r0
            if (r13 == 0) goto L_0x02a6
            r3 = r16
        L_0x02a6:
            java.lang.String r0 = "OTT_DOMAIN_DATA"
            java.lang.String r0 = r3.getString(r0, r12)     // Catch:{ JSONException -> 0x032e }
            boolean r3 = b.c.o(r0)     // Catch:{ JSONException -> 0x032e }
            if (r3 != 0) goto L_0x02d1
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x02b8 }
            r3.<init>(r0)     // Catch:{ JSONException -> 0x02b8 }
            goto L_0x02d6
        L_0x02b8:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r3.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r10 = "error while returning domain data, err: "
            r3.append(r10)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x032e }
            r3.append(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r3.toString()     // Catch:{ JSONException -> 0x032e }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)     // Catch:{ JSONException -> 0x032e }
        L_0x02d1:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x032e }
            r3.<init>()     // Catch:{ JSONException -> 0x032e }
        L_0x02d6:
            java.lang.String r0 = "countryCode"
            java.lang.String r0 = r3.optString(r0)     // Catch:{ JSONException -> 0x032e }
            r5.b(r9, r2, r0, r4)     // Catch:{ JSONException -> 0x032e }
        L_0x02df:
            b.c r0 = r1.f11373d     // Catch:{ JSONException -> 0x032e }
            android.content.Context r2 = r1.f11370a     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.t(r2)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = "TEST"
            boolean r2 = r2.equalsIgnoreCase(r0)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r3 = "test"
            if (r2 == 0) goto L_0x02f6
            r2 = 1
        L_0x02f2:
            r9.put(r3, r2)     // Catch:{ JSONException -> 0x032e }
            goto L_0x0300
        L_0x02f6:
            java.lang.String r2 = "PRODUCTION"
            boolean r0 = r2.equalsIgnoreCase(r0)     // Catch:{ JSONException -> 0x032e }
            if (r0 == 0) goto L_0x0300
            r2 = 0
            goto L_0x02f2
        L_0x0300:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x032e }
            r0.<init>()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = "new payload object: "
            r0.append(r2)     // Catch:{ JSONException -> 0x032e }
            r0.append(r9)     // Catch:{ JSONException -> 0x032e }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x032e }
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)     // Catch:{ JSONException -> 0x032e }
            if (r22 == 0) goto L_0x0318
            goto L_0x031a
        L_0x0318:
            r19 = r20
        L_0x031a:
            android.content.SharedPreferences$Editor r0 = r19.edit()     // Catch:{ JSONException -> 0x032e }
            java.lang.String r2 = java.lang.String.valueOf(r9)     // Catch:{ JSONException -> 0x032e }
            r3 = r17
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)     // Catch:{ JSONException -> 0x032c }
            r0.apply()     // Catch:{ JSONException -> 0x032c }
            goto L_0x034a
        L_0x032c:
            r0 = move-exception
            goto L_0x0331
        L_0x032e:
            r0 = move-exception
            r3 = r17
        L_0x0331:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Consent logging new payload creation exception: "
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r6, r0)
        L_0x034a:
            androidx.work.e$a r0 = new androidx.work.e$a
            r0.<init>()
            java.lang.String r2 = "ott_consent_log_base_url"
            r4 = r24
            androidx.work.e$a r0 = r0.h(r2, r4)
            java.lang.String r2 = "ott_consent_log_end_point"
            r4 = r25
            androidx.work.e$a r0 = r0.h(r2, r4)
            java.lang.String r2 = "ott_payload_id"
            androidx.work.e$a r0 = r0.h(r2, r3)
            androidx.work.e r0 = r0.a()
            androidx.work.c$a r2 = new androidx.work.c$a
            r2.<init>()
            androidx.work.q r3 = androidx.work.q.CONNECTED
            androidx.work.c$a r2 = r2.b(r3)
            androidx.work.c r2 = r2.a()
            androidx.work.r$a r3 = new androidx.work.r$a
            java.lang.Class<com.onetrust.otpublishers.headless.Internal.Network.ConsentUploadWorker> r4 = com.onetrust.otpublishers.headless.Internal.Network.ConsentUploadWorker.class
            r3.<init>(r4)
            androidx.work.a0$a r0 = r3.m(r0)
            androidx.work.r$a r0 = (androidx.work.r.a) r0
            androidx.work.a0$a r0 = r0.j(r2)
            androidx.work.r$a r0 = (androidx.work.r.a) r0
            androidx.work.a r2 = androidx.work.a.EXPONENTIAL
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4 = 10000(0x2710, double:4.9407E-320)
            androidx.work.a0$a r0 = r0.i(r2, r4, r3)
            androidx.work.r$a r0 = (androidx.work.r.a) r0
            androidx.work.a0 r0 = r0.b()
            androidx.work.r r0 = (androidx.work.r) r0
            android.content.Context r2 = r1.f11370a
            androidx.work.z r2 = androidx.work.z.f(r2)
            r2.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.e.f(java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public final void g(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, OkHttpClient.Builder builder, String str4) {
        builder.addInterceptor(new c(this, str, str2, str3, str4, oTSdkParams));
    }

    public void h(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable OTCallback oTCallback, @Nullable String str4, @Nullable String str5, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String str6;
        String str7;
        String str8;
        String str9;
        OTSdkParams q10 = c.q(this.f11370a);
        if (c.o(str5)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("https://mobile-data.");
            if (str4 == null) {
                str9 = "";
            } else {
                str9 = str4;
            }
            String str10 = "onetrust.io";
            if (!c.o(str9)) {
                String trim = str9.trim();
                if (!c.o(trim)) {
                    if ("qa".equals(trim)) {
                        str10 = "1trust.app";
                    }
                    if ("dev".equals(trim)) {
                        str10 = "onetrust.dev";
                    }
                }
            }
            sb2.append(str10);
            sb2.append("/bannersdk/v2/applicationdata");
            str6 = sb2.toString();
        } else {
            str6 = str5;
        }
        this.f11371b = str6;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        String oTSdkAPIVersion = q10.getOTSdkAPIVersion();
        if (c.o(oTSdkAPIVersion) || "202311.1.0".equals(oTSdkAPIVersion)) {
            OTLogger.a(4, "NetworkRequestHandler", "SDK api version not overridden, using SDK version = " + "202311.1.0");
            str7 = "202311.1.0";
        } else {
            OTLogger.a(5, "OneTrust", "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            str7 = oTSdkAPIVersion;
        }
        g(str, str2, str3, q10, builder, str7);
        a aVar = (a) new v.b().c("https://mobile-data.onetrust.io/").b(k.f()).g(builder.build()).e().b(a.class);
        OTLogger.a(4, "NetworkRequestHandler", "Requesting OTT data from : " + this.f11371b);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Requesting OTT data parameters : ");
        String str11 = str;
        sb3.append(str);
        sb3.append(", ");
        String str12 = str2;
        sb3.append(str2);
        sb3.append(", ");
        sb3.append(str3);
        sb3.append(",");
        sb3.append(q10.getOTCountryCode());
        sb3.append(",");
        sb3.append(q10.getOTRegionCode());
        sb3.append(", ");
        sb3.append(str7);
        sb3.append(", Profile : ");
        if (q10.getOtProfileSyncParams() == null) {
            str8 = null;
        } else {
            str8 = q10.getOtProfileSyncParams().toString();
        }
        sb3.append(str8);
        OTLogger.a(3, "NetworkRequestHandler", sb3.toString());
        retrofit2.b<String> b10 = aVar.b(this.f11371b);
        OTLogger.a(4, "NetworkRequestHandler", " OTT data Download : Download OTT data started");
        b10.enqueue(new a(str7, oTCallback, oTPublishersHeadlessSDK));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0a3d: MOVE  (r1v13 com.onetrust.otpublishers.headless.Public.OTCallback) = 
          (r26v0 com.onetrust.otpublishers.headless.Public.OTCallback)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:122)
        	at jadx.core.dex.visitors.regions.TernaryMod.visitRegion(TernaryMod.java:34)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:73)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:31)
        */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0430  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x04de A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0655  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0681  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x079f  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0984 A[Catch:{ JSONException -> 0x099a }] */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0997  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x09c1  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x0a18  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0a2a  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x0a2c  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0a2f  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0a4f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:289:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x03dc  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x03e7  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x03f8 A[Catch:{ JSONException -> 0x03fe }] */
    public void i(@androidx.annotation.Nullable retrofit2.u<java.lang.String> r24, java.lang.String r25, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.OTCallback r26, android.os.Handler r27, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r28, boolean r29) {
        /*
            r23 = this;
            r1 = r23
            r3 = r25
            r8 = r26
            java.lang.String r9 = "ccpaData"
            java.lang.String r10 = "OneTrust"
            e.d r2 = new e.d
            android.content.Context r0 = r1.f11370a
            r2.<init>(r0)
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r11 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            java.lang.String r0 = "OTSuccess"
            r12 = 1
            java.lang.String r4 = "OT data fetch successful."
            r11.<init>(r0, r12, r4, r3)
            java.lang.String r7 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r4 = "OTT_DEFAULT_USER"
            java.lang.String r15 = ""
            r12 = 0
            if (r29 == 0) goto L_0x02b6
            android.content.Context r0 = r1.f11370a
            org.json.JSONObject r17 = new org.json.JSONObject
            r17.<init>()
            org.json.JSONObject r17 = new org.json.JSONObject
            r17.<init>()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r5)
            r14.append(r4)
            java.lang.String r14 = r14.toString()
            android.content.SharedPreferences r14 = r0.getSharedPreferences(r14, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r5)
            r13.append(r4)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r0.getSharedPreferences(r13, r12)
            java.lang.Boolean r18 = java.lang.Boolean.FALSE
            java.lang.String r8 = r18.toString()
            java.lang.String r8 = r13.getString(r6, r8)
            boolean r8 = e.x.v(r8, r12)
            if (r8 == 0) goto L_0x0075
            java.lang.String r8 = r14.getString(r7, r15)
            h.f r13 = new h.f
            r13.<init>(r0, r14, r8)
            r8 = 1
            goto L_0x0077
        L_0x0075:
            r8 = 0
            r13 = 0
        L_0x0077:
            if (r8 == 0) goto L_0x007a
            r14 = r13
        L_0x007a:
            h.d r8 = new h.d
            r8.<init>(r0, r4)
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r12)
            h.d r13 = new h.d
            r13.<init>(r0, r4, r12)
            android.content.SharedPreferences r13 = r13.a()
            r19 = r9
            java.lang.String r9 = r18.toString()
            java.lang.String r9 = r13.getString(r6, r9)
            boolean r9 = e.x.v(r9, r12)
            if (r9 == 0) goto L_0x00b9
            java.lang.String r9 = r8.getString(r7, r15)
            h.f r13 = new h.f
            r13.<init>(r0, r8, r9)
        L_0x00b9:
            h.e r8 = new h.e
            r8.<init>((android.content.Context) r0)
            java.lang.String r0 = "OT_HAS_GROUP_CONFIG_CHANGED"
            boolean r8 = r14.getBoolean(r0, r12)
            if (r8 == 0) goto L_0x00d1
            android.content.SharedPreferences$Editor r8 = r14.edit()
            android.content.SharedPreferences$Editor r0 = r8.putBoolean(r0, r12)
            r0.apply()
        L_0x00d1:
            android.content.Context r0 = r1.f11370a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r12)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            android.content.SharedPreferences r9 = r0.getSharedPreferences(r9, r12)
            java.lang.String r13 = r18.toString()
            java.lang.String r9 = r9.getString(r6, r13)
            boolean r9 = e.x.v(r9, r12)
            if (r9 == 0) goto L_0x0112
            java.lang.String r9 = r8.getString(r7, r15)
            h.f r13 = new h.f
            r13.<init>(r0, r8, r9)
            r0 = 1
            goto L_0x0114
        L_0x0112:
            r0 = 0
            r13 = 0
        L_0x0114:
            if (r0 == 0) goto L_0x0117
            r8 = r13
        L_0x0117:
            java.lang.String r0 = "OT_ALL_CONSENTED_GROUPS"
            boolean r9 = r8.contains(r0)
            java.lang.String r13 = "AppDataUtils"
            if (r9 != 0) goto L_0x0174
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r14 = "OTT_CONSENT_STATUS"
            boolean r20 = r8.contains(r14)
            if (r20 == 0) goto L_0x013b
            java.lang.String r12 = "{}"
            java.lang.String r12 = r8.getString(r14, r12)
            boolean r12 = e.f.i(r9, r12)
            if (r12 == 0) goto L_0x013b
            goto L_0x0174
        L_0x013b:
            java.lang.String r12 = "OTT_ALWAYS_ACTIVE_GROUPS"
            boolean r14 = r8.contains(r12)
            if (r14 == 0) goto L_0x0150
            java.lang.String r14 = "{}"
            java.lang.String r12 = r8.getString(r12, r14)
            boolean r12 = e.f.i(r9, r12)
            if (r12 == 0) goto L_0x0150
            goto L_0x0174
        L_0x0150:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r14 = "checkAndUpdateConsentMap : "
            r12.append(r14)
            r12.append(r9)
            java.lang.String r12 = r12.toString()
            r14 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r13, r12)
            android.content.SharedPreferences$Editor r8 = r8.edit()
            java.lang.String r9 = r9.toString()
            android.content.SharedPreferences$Editor r0 = r8.putString(r0, r9)
            r0.apply()
        L_0x0174:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            android.content.Context r0 = r1.f11370a
            java.lang.String r8 = "AppDataParser"
            boolean r8 = v.b.i(r0, r8)
            if (r8 == 0) goto L_0x01dc
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            r9 = 0
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r9)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r5)
            r12.append(r4)
            java.lang.String r12 = r12.toString()
            android.content.SharedPreferences r12 = r0.getSharedPreferences(r12, r9)
            java.lang.String r14 = r18.toString()
            java.lang.String r12 = r12.getString(r6, r14)
            boolean r12 = e.x.v(r12, r9)
            if (r12 == 0) goto L_0x01c8
            java.lang.String r9 = r8.getString(r7, r15)
            h.f r12 = new h.f
            r12.<init>(r0, r8, r9)
            r0 = 1
            goto L_0x01ca
        L_0x01c8:
            r0 = 0
            r12 = 0
        L_0x01ca:
            if (r0 == 0) goto L_0x01cd
            r8 = r12
        L_0x01cd:
            android.content.SharedPreferences$Editor r0 = r8.edit()
            r8 = 10
            java.lang.String r9 = "OT_SHOW_SYNC_NOTIFICATION"
            android.content.SharedPreferences$Editor r0 = r0.putInt(r9, r8)
            r0.apply()
        L_0x01dc:
            android.content.Context r0 = r1.f11370a
            boolean r8 = b.c.o(r25)
            if (r8 == 0) goto L_0x01e6
            goto L_0x028d
        L_0x01e6:
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0277 }
            r8.<init>(r3)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r9 = "info"
            boolean r9 = r8.has(r9)     // Catch:{ JSONException -> 0x0277 }
            if (r9 == 0) goto L_0x028d
            java.lang.String r9 = "info"
            org.json.JSONObject r8 = r8.getJSONObject(r9)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r9 = "lastLaunch"
            boolean r9 = r8.has(r9)     // Catch:{ JSONException -> 0x0277 }
            if (r9 == 0) goto L_0x028d
            java.lang.String r9 = "lastLaunch"
            org.json.JSONObject r8 = r8.getJSONObject(r9)     // Catch:{ JSONException -> 0x0277 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0277 }
            r9.<init>()     // Catch:{ JSONException -> 0x0277 }
            r9.append(r5)     // Catch:{ JSONException -> 0x0277 }
            r9.append(r4)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r9 = r9.toString()     // Catch:{ JSONException -> 0x0277 }
            r12 = 0
            android.content.SharedPreferences r9 = r0.getSharedPreferences(r9, r12)     // Catch:{ JSONException -> 0x0277 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0277 }
            r12.<init>()     // Catch:{ JSONException -> 0x0277 }
            r12.append(r5)     // Catch:{ JSONException -> 0x0277 }
            r12.append(r4)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r12 = r12.toString()     // Catch:{ JSONException -> 0x0277 }
            r14 = 0
            android.content.SharedPreferences r12 = r0.getSharedPreferences(r12, r14)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r14 = r18.toString()     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r12 = r12.getString(r6, r14)     // Catch:{ JSONException -> 0x0277 }
            r14 = 0
            boolean r12 = e.x.v(r12, r14)     // Catch:{ JSONException -> 0x0277 }
            if (r12 == 0) goto L_0x0249
            java.lang.String r12 = r9.getString(r7, r15)     // Catch:{ JSONException -> 0x0277 }
            h.f r14 = new h.f     // Catch:{ JSONException -> 0x0277 }
            r14.<init>(r0, r9, r12)     // Catch:{ JSONException -> 0x0277 }
            r0 = 1
            goto L_0x024b
        L_0x0249:
            r0 = 0
            r14 = 0
        L_0x024b:
            java.lang.String r12 = "date"
            java.lang.String r8 = r8.optString(r12)     // Catch:{ JSONException -> 0x0277 }
            if (r0 == 0) goto L_0x0254
            r9 = r14
        L_0x0254:
            android.content.SharedPreferences$Editor r0 = r9.edit()     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r9 = "OT_SDK_API_FETCH_TIMESTAMP"
            android.content.SharedPreferences$Editor r0 = r0.putString(r9, r8)     // Catch:{ JSONException -> 0x0277 }
            r0.apply()     // Catch:{ JSONException -> 0x0277 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0277 }
            r0.<init>()     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r9 = "saveAPIFetchTimeStamp: value = "
            r0.append(r9)     // Catch:{ JSONException -> 0x0277 }
            r0.append(r8)     // Catch:{ JSONException -> 0x0277 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0277 }
            r8 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r13, r0)     // Catch:{ JSONException -> 0x0277 }
            goto L_0x028d
        L_0x0277:
            r0 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "saveAPIFetchTimeStamp :"
            r8.append(r9)
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r8 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r13, r0)
        L_0x028d:
            i.f r0 = new i.f
            android.content.Context r8 = r1.f11370a
            r0.<init>(r8)
            r0.a(r3)     // Catch:{ JSONException -> 0x0298 }
            goto L_0x02b8
        L_0x0298:
            r0 = move-exception
            r8 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r9 = "Error on saving multiprofile details. Error : "
            r0.append(r9)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r8 = "MultiprofileConsent"
            r9 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r8, r0)
            goto L_0x02b8
        L_0x02b6:
            r19 = r9
        L_0x02b8:
            r3 = r25
            r8 = r4
            r4 = r26
            r9 = r5
            r5 = r11
            r12 = r6
            r6 = r28
            r13 = r7
            r7 = r29
            boolean r2 = r2.s(r3, r4, r5, r6, r7)
            r3 = 2
            android.content.Context r0 = r1.f11370a     // Catch:{ Exception -> 0x0391 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0391 }
            r4.<init>()     // Catch:{ Exception -> 0x0391 }
            r4.append(r9)     // Catch:{ Exception -> 0x0391 }
            r4.append(r8)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0391 }
            r5 = 0
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0391 }
            r5.<init>()     // Catch:{ Exception -> 0x0391 }
            r5.append(r9)     // Catch:{ Exception -> 0x0391 }
            r5.append(r8)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0391 }
            r6 = 0
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r6)     // Catch:{ Exception -> 0x0391 }
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0391 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = r5.getString(r12, r6)     // Catch:{ Exception -> 0x0391 }
            r6 = 0
            boolean r5 = e.x.v(r5, r6)     // Catch:{ Exception -> 0x0391 }
            if (r5 == 0) goto L_0x0310
            java.lang.String r5 = r4.getString(r13, r15)     // Catch:{ Exception -> 0x0391 }
            h.f r6 = new h.f     // Catch:{ Exception -> 0x0391 }
            r6.<init>(r0, r4, r5)     // Catch:{ Exception -> 0x0391 }
            r0 = 1
            goto L_0x0312
        L_0x0310:
            r0 = 0
            r6 = 0
        L_0x0312:
            if (r0 == 0) goto L_0x0315
            r4 = r6
        L_0x0315:
            java.lang.String r0 = "OTT_DOMAIN_DATA"
            java.lang.String r0 = r4.getString(r0, r15)     // Catch:{ Exception -> 0x0391 }
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x0391 }
            if (r4 != 0) goto L_0x0341
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0327 }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x0327 }
            goto L_0x0346
        L_0x0327:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0391 }
            r4.<init>()     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = "error while returning domain data, err: "
            r4.append(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x0391 }
            r4.append(r0)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0391 }
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r10, r0)     // Catch:{ Exception -> 0x0391 }
        L_0x0341:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0391 }
            r4.<init>()     // Catch:{ Exception -> 0x0391 }
        L_0x0346:
            java.lang.String r0 = "countryCode"
            boolean r0 = r4.has(r0)     // Catch:{ Exception -> 0x0391 }
            if (r0 == 0) goto L_0x03ad
            java.lang.String r0 = "regionCode"
            boolean r0 = r4.has(r0)     // Catch:{ Exception -> 0x0391 }
            if (r0 == 0) goto L_0x03ad
            e.o r0 = new e.o     // Catch:{ Exception -> 0x0391 }
            android.content.Context r5 = r1.f11370a     // Catch:{ Exception -> 0x0391 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = "countryCode"
            java.lang.String r5 = r4.getString(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r6 = "regionCode"
            java.lang.String r4 = r4.getString(r6)     // Catch:{ Exception -> 0x0391 }
            com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel r0 = r0.b(r3, r5, r4)     // Catch:{ Exception -> 0x0391 }
            if (r0 == 0) goto L_0x03ad
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0391 }
            r4.<init>()     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = "Geolocation - country: "
            r4.append(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = r0.country     // Catch:{ Exception -> 0x0391 }
            r4.append(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r5 = " , region: "
            r4.append(r5)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r0 = r0.state     // Catch:{ Exception -> 0x0391 }
            r4.append(r0)     // Catch:{ Exception -> 0x0391 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0391 }
            r4 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r10, r0)     // Catch:{ Exception -> 0x0391 }
            goto L_0x03ad
        L_0x0391:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Error while saving geolocation "
            r4.append(r5)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.String r4 = "NetworkRequestHandler"
            r5 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r4, r0)
        L_0x03ad:
            android.content.Context r0 = r1.f11370a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r9)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r5 = 0
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r5)
            h.d r6 = new h.d
            r6.<init>(r0, r8, r5)
            android.content.SharedPreferences r6 = r6.a()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r7 = r7.toString()
            java.lang.String r6 = r6.getString(r12, r7)
            boolean r6 = e.x.v(r6, r5)
            if (r6 == 0) goto L_0x03e7
            java.lang.String r5 = r4.getString(r13, r15)
            h.f r6 = new h.f
            r6.<init>(r0, r4, r5)
            r0 = 1
            goto L_0x03e9
        L_0x03e7:
            r0 = 0
            r6 = 0
        L_0x03e9:
            if (r0 == 0) goto L_0x03ec
            r4 = r6
        L_0x03ec:
            java.lang.String r0 = "OT_MOBILE_DATA"
            java.lang.String r0 = r4.getString(r0, r15)     // Catch:{ JSONException -> 0x03fe }
            boolean r4 = b.c.o(r0)     // Catch:{ JSONException -> 0x03fe }
            if (r4 != 0) goto L_0x0418
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x03fe }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x03fe }
            goto L_0x041d
        L_0x03fe:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "error while getting mobile data json, err: "
            r4.append(r5)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r10, r0)
        L_0x0418:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
        L_0x041d:
            y.c r5 = new y.c
            android.content.Context r0 = r1.f11370a
            r5.<init>(r0)
            java.lang.String r0 = "gppData"
            org.json.JSONObject r6 = r4.optJSONObject(r0)
            boolean r0 = b.a.d(r6)
            if (r0 != 0) goto L_0x0974
            java.lang.String r0 = "general"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            boolean r7 = b.a.d(r0)
            if (r7 != 0) goto L_0x0974
            java.lang.String r7 = "isEnabled"
            boolean r7 = r0.optBoolean(r7)
            boolean r14 = r5.g()
            org.json.JSONObject r3 = r5.f()
            if (r14 == 0) goto L_0x04d8
            if (r7 != 0) goto L_0x04d8
            y.b r0 = r5.f16184c
            r0.getClass()
            r0.c(r3)     // Catch:{ JSONException -> 0x04bd }
            android.content.Context r0 = r0.f16179a     // Catch:{ JSONException -> 0x04bd }
            r18 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x04b9 }
            r11.<init>()     // Catch:{ JSONException -> 0x04b9 }
            r11.append(r9)     // Catch:{ JSONException -> 0x04b9 }
            r11.append(r8)     // Catch:{ JSONException -> 0x04b9 }
            java.lang.String r11 = r11.toString()     // Catch:{ JSONException -> 0x04b9 }
            r28 = r2
            r2 = 0
            android.content.SharedPreferences r11 = r0.getSharedPreferences(r11, r2)     // Catch:{ JSONException -> 0x04b7 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x04b7 }
            r2.<init>()     // Catch:{ JSONException -> 0x04b7 }
            r2.append(r9)     // Catch:{ JSONException -> 0x04b7 }
            r2.append(r8)     // Catch:{ JSONException -> 0x04b7 }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x04b7 }
            r1 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r1)     // Catch:{ JSONException -> 0x04b7 }
            java.lang.Boolean r20 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x04b7 }
            java.lang.String r1 = r20.toString()     // Catch:{ JSONException -> 0x04b7 }
            java.lang.String r1 = r2.getString(r12, r1)     // Catch:{ JSONException -> 0x04b7 }
            r2 = 0
            boolean r1 = e.x.v(r1, r2)     // Catch:{ JSONException -> 0x04b7 }
            if (r1 == 0) goto L_0x04a0
            java.lang.String r1 = r11.getString(r13, r15)     // Catch:{ JSONException -> 0x04b7 }
            h.f r2 = new h.f     // Catch:{ JSONException -> 0x04b7 }
            r2.<init>(r0, r11, r1)     // Catch:{ JSONException -> 0x04b7 }
            r0 = 1
            goto L_0x04a2
        L_0x04a0:
            r0 = 0
            r2 = 0
        L_0x04a2:
            if (r0 == 0) goto L_0x04a5
            r11 = r2
        L_0x04a5:
            android.content.SharedPreferences$Editor r0 = r11.edit()     // Catch:{ JSONException -> 0x04b7 }
            java.lang.String r1 = "OT_GPP_DATA_BACKUP"
            java.lang.String r2 = r3.toString()     // Catch:{ JSONException -> 0x04b7 }
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r2)     // Catch:{ JSONException -> 0x04b7 }
            r0.apply()     // Catch:{ JSONException -> 0x04b7 }
            goto L_0x04dc
        L_0x04b7:
            r0 = move-exception
            goto L_0x04c2
        L_0x04b9:
            r0 = move-exception
            r28 = r2
            goto L_0x04c2
        L_0x04bd:
            r0 = move-exception
            r28 = r2
            r18 = r11
        L_0x04c2:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GppDataStoragebackupAndClearDataFromGppKeys failed:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r10, r0)
            goto L_0x04dc
        L_0x04d8:
            r28 = r2
            r18 = r11
        L_0x04dc:
            if (r14 != 0) goto L_0x05d8
            if (r7 == 0) goto L_0x05d8
            y.b r0 = r5.f16184c
            h.e r2 = new h.e
            android.content.Context r11 = r0.f16179a
            r2.<init>((android.content.Context) r11)
            boolean r2 = r2.A()
            e.a0 r2 = e.a0.b(r2)
            android.content.Context r11 = r0.f16179a
            h.a r0 = r0.f16181c
            r2.getClass()
            java.util.ArrayList<java.lang.String> r2 = e.a0.f10980b     // Catch:{ JSONException -> 0x05b9 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ JSONException -> 0x05b9 }
        L_0x04fe:
            boolean r14 = r2.hasNext()     // Catch:{ JSONException -> 0x05b9 }
            if (r14 == 0) goto L_0x0557
            java.lang.Object r14 = r2.next()     // Catch:{ JSONException -> 0x05b9 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ JSONException -> 0x05b9 }
            java.lang.String r1 = ".int"
            boolean r1 = r14.endsWith(r1)     // Catch:{ JSONException -> 0x05b9 }
            if (r1 == 0) goto L_0x052f
            java.lang.String r1 = ".int"
            java.lang.String r1 = r14.replace(r1, r15)     // Catch:{ JSONException -> 0x05b9 }
            java.lang.String r14 = "IABTCF_"
            r21 = r2
            java.lang.String r2 = "IABGPP_TCFEU2_"
            java.lang.String r2 = r1.replace(r14, r2)     // Catch:{ JSONException -> 0x05b9 }
            android.content.SharedPreferences r14 = r0.f11534a     // Catch:{ JSONException -> 0x05b9 }
            r22 = r4
            r4 = -1
            int r1 = r14.getInt(r1, r4)     // Catch:{ JSONException -> 0x05b7 }
            r3.put(r2, r1)     // Catch:{ JSONException -> 0x05b7 }
            goto L_0x0552
        L_0x052f:
            r21 = r2
            r22 = r4
            java.lang.String r1 = ".string"
            boolean r1 = r14.endsWith(r1)     // Catch:{ JSONException -> 0x05b7 }
            if (r1 == 0) goto L_0x0552
            java.lang.String r1 = ".string"
            java.lang.String r1 = r14.replace(r1, r15)     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r2 = "IABTCF_"
            java.lang.String r4 = "IABGPP_TCFEU2_"
            java.lang.String r2 = r1.replace(r2, r4)     // Catch:{ JSONException -> 0x05b7 }
            android.content.SharedPreferences r4 = r0.f11534a     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r1 = r4.getString(r1, r15)     // Catch:{ JSONException -> 0x05b7 }
            r3.put(r2, r1)     // Catch:{ JSONException -> 0x05b7 }
        L_0x0552:
            r2 = r21
            r4 = r22
            goto L_0x04fe
        L_0x0557:
            r22 = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05b7 }
            r0.<init>()     // Catch:{ JSONException -> 0x05b7 }
            r0.append(r9)     // Catch:{ JSONException -> 0x05b7 }
            r0.append(r8)     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x05b7 }
            r1 = 0
            android.content.SharedPreferences r0 = r11.getSharedPreferences(r0, r1)     // Catch:{ JSONException -> 0x05b7 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05b7 }
            r1.<init>()     // Catch:{ JSONException -> 0x05b7 }
            r1.append(r9)     // Catch:{ JSONException -> 0x05b7 }
            r1.append(r8)     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x05b7 }
            r2 = 0
            android.content.SharedPreferences r1 = r11.getSharedPreferences(r1, r2)     // Catch:{ JSONException -> 0x05b7 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r1 = r1.getString(r12, r4)     // Catch:{ JSONException -> 0x05b7 }
            boolean r1 = e.x.v(r1, r2)     // Catch:{ JSONException -> 0x05b7 }
            if (r1 == 0) goto L_0x059e
            java.lang.String r1 = r0.getString(r13, r15)     // Catch:{ JSONException -> 0x05b7 }
            h.f r2 = new h.f     // Catch:{ JSONException -> 0x05b7 }
            r2.<init>(r11, r0, r1)     // Catch:{ JSONException -> 0x05b7 }
            r16 = r2
            r1 = 1
            goto L_0x05a1
        L_0x059e:
            r1 = 0
            r16 = 0
        L_0x05a1:
            if (r1 == 0) goto L_0x05a5
            r0 = r16
        L_0x05a5:
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x05b7 }
            java.lang.String r1 = "OT_GPP_DATA_BACKUP"
            java.lang.String r2 = r3.toString()     // Catch:{ JSONException -> 0x05b7 }
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r2)     // Catch:{ JSONException -> 0x05b7 }
            r0.apply()     // Catch:{ JSONException -> 0x05b7 }
            goto L_0x05da
        L_0x05b7:
            r0 = move-exception
            goto L_0x05bc
        L_0x05b9:
            r0 = move-exception
            r22 = r4
        L_0x05bc:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "copyDataFromTCFKeys failed : "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "TCF2Encoder"
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)
            goto L_0x05da
        L_0x05d8:
            r22 = r4
        L_0x05da:
            java.lang.String r0 = "IABGPP_HDR_GppString"
            if (r7 != 0) goto L_0x05ef
            android.content.Context r1 = r5.f16183b
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L_0x05ef
            y.b r1 = r5.f16184c
            r1.a()
        L_0x05ef:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GPPStringHandler: Gpp enabled - "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r10, r1)
            h.d r1 = r5.f16182a
            android.content.SharedPreferences r1 = r1.a()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r2 = "OT_GPP_IS_ENABLED"
            android.content.SharedPreferences$Editor r1 = r1.putBoolean(r2, r7)
            r1.apply()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GPPStringHandler: Gpp data - "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r10, r1)
            h.d r1 = r5.f16182a
            android.content.SharedPreferences r1 = r1.a()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r2 = r6.toString()
            java.lang.String r3 = "OT_GPP_SERVER_DATA"
            android.content.SharedPreferences$Editor r1 = r1.putString(r3, r2)
            r1.apply()
            h.d r1 = r5.f16182a
            android.content.SharedPreferences r1 = r1.a()
            java.lang.String r2 = "OT_TEMPLATE_TYPE"
            java.lang.String r1 = r1.getString(r2, r15)
            boolean r2 = b.c.o(r1)
            if (r2 == 0) goto L_0x0656
            r1 = r15
        L_0x0656:
            boolean r1 = e.f.g(r1)
            h.d r2 = r5.f16182a
            android.content.SharedPreferences r2 = r2.a()
            java.lang.String r3 = "OT_COMPUTE_CCPA_REGION"
            r4 = 0
            boolean r2 = r2.getBoolean(r3, r4)
            boolean r3 = r5.g()
            org.json.JSONObject r4 = r5.f()
            boolean r4 = b.a.d(r4)
            r6 = 1
            r4 = r4 ^ r6
            android.content.Context r6 = r5.f16183b
            android.content.SharedPreferences r6 = android.preference.PreferenceManager.getDefaultSharedPreferences(r6)
            java.lang.String r7 = "IABUSPrivacy_String"
            java.lang.String r11 = "IABGPP_6_String"
            if (r4 == 0) goto L_0x079f
            if (r1 == 0) goto L_0x06e4
            if (r3 == 0) goto L_0x06e4
            boolean r1 = r6.contains(r0)
            if (r1 != 0) goto L_0x06e4
            org.json.JSONObject r0 = r5.f()
            y.b r1 = r5.f16184c
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r1.f16180b
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x069b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0970
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = b.c.o(r3)
            if (r4 != 0) goto L_0x069b
            java.util.Map<java.lang.String, java.lang.Integer> r4 = r1.f16180b
            java.lang.Object r4 = r4.get(r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            boolean r6 = r0.has(r3)
            if (r6 == 0) goto L_0x06cc
            java.lang.Integer r6 = y.b.f16177d
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L_0x06cc
            h.a r6 = r1.f16181c
            int r7 = r0.optInt(r3)
            r6.b(r3, r7)
        L_0x06cc:
            boolean r6 = r0.has(r3)
            if (r6 == 0) goto L_0x069b
            java.lang.Integer r6 = y.b.f16178e
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x069b
            h.a r4 = r1.f16181c
            java.lang.String r6 = r0.optString(r3)
            r4.c(r3, r6)
            goto L_0x069b
        L_0x06e4:
            if (r3 == 0) goto L_0x097a
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L_0x097a
            org.json.JSONObject r0 = r5.f()
            y.b r1 = r5.f16184c
            r1.getClass()
            java.lang.String r2 = r0.optString(r11)
            java.lang.String r3 = "1---"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x077c
            android.content.Context r2 = r1.f16179a
            android.preference.PreferenceManager.getDefaultSharedPreferences(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r9)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r4 = 0
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r3, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r9)
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r4)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r5 = r5.getString(r12, r6)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x0766
            java.lang.String r4 = r3.getString(r13, r15)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r5.append(r6)
            i.e r6 = new i.e
            r6.<init>(r2)
            java.lang.String r4 = r6.p(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 0
            android.content.SharedPreferences r4 = r2.getSharedPreferences(r4, r5)
            r3.edit()
            r4.edit()
        L_0x0766:
            android.content.SharedPreferences r2 = android.preference.PreferenceManager.getDefaultSharedPreferences(r2)
            boolean r3 = r2.contains(r7)
            if (r3 == 0) goto L_0x077f
            android.content.SharedPreferences$Editor r2 = r2.edit()
            android.content.SharedPreferences$Editor r2 = r2.remove(r7)
            r2.apply()
            goto L_0x077f
        L_0x077c:
            r1.d(r0, r11)
        L_0x077f:
            java.lang.String r2 = "IABGPP_7_String"
            r1.d(r0, r2)
            java.lang.String r2 = "IABGPP_8_String"
            r1.d(r0, r2)
            java.lang.String r2 = "IABGPP_9_String"
            r1.d(r0, r2)
            java.lang.String r2 = "IABGPP_10_String"
            r1.d(r0, r2)
            java.lang.String r2 = "IABGPP_12_String"
            r1.d(r0, r2)
            java.lang.String r2 = "IABGPP_11_String"
            r1.d(r0, r2)
            goto L_0x097a
        L_0x079f:
            if (r3 == 0) goto L_0x097a
            if (r1 == 0) goto L_0x0933
            java.lang.String r0 = "IABTCF_TCString"
            boolean r0 = r6.contains(r0)
            if (r0 == 0) goto L_0x0933
            java.lang.String r0 = "IABGPP_2_String"
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L_0x0933
            h.e r0 = new h.e
            android.content.Context r1 = r5.f16183b
            r0.<init>((android.content.Context) r1)
            boolean r0 = r0.A()
            e.a0 r0 = e.a0.b(r0)
            android.content.Context r1 = r5.f16183b
            r0.getClass()
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)
            java.lang.String r1 = "IABTCF_gdprApplies"
            r3 = -1
            int r1 = r0.getInt(r1, r3)
            android.content.SharedPreferences$Editor r4 = r0.edit()
            java.lang.String r8 = "IABGPP_TCFEU2_gdprApplies"
            android.content.SharedPreferences$Editor r1 = r4.putInt(r8, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_CmpSdkID"
            int r1 = r0.getInt(r1, r3)
            android.content.SharedPreferences$Editor r4 = r0.edit()
            java.lang.String r8 = "IABGPP_TCFEU2_CmpSdkID"
            android.content.SharedPreferences$Editor r1 = r4.putInt(r8, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_CmpSdkVersion"
            int r1 = r0.getInt(r1, r3)
            android.content.SharedPreferences$Editor r4 = r0.edit()
            java.lang.String r8 = "IABGPP_TCFEU2_CmpSdkVersion"
            android.content.SharedPreferences$Editor r1 = r4.putInt(r8, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PolicyVersion"
            int r1 = r0.getInt(r1, r3)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PolicyVersion"
            android.content.SharedPreferences$Editor r1 = r3.putInt(r4, r1)
            r1.apply()
            boolean r1 = e.a0.f10981c
            if (r1 == 0) goto L_0x0821
            java.lang.String r1 = "IABGPP_TCFEU2_UseNonStandardTexts"
            java.lang.String r3 = "IABTCF_UseNonStandardTexts"
            goto L_0x0825
        L_0x0821:
            java.lang.String r1 = "IABGPP_TCFEU2_UseNonStandardStacks"
            java.lang.String r3 = "IABTCF_UseNonStandardStacks"
        L_0x0825:
            r4 = -1
            int r3 = r0.getInt(r3, r4)
            android.content.SharedPreferences$Editor r4 = r0.edit()
            android.content.SharedPreferences$Editor r1 = r4.putInt(r1, r3)
            r1.apply()
            java.lang.String r1 = "IABTCF_SpecialFeaturesOptIns"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_SpecialFeaturesOptIns"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_TCString"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_2_String"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PurposeConsents"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PurposeConsents"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PublisherConsent"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PublisherConsent"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PurposeLegitimateInterests"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PurposeLegitimateInterests"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PublisherLegitimateInterests"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PublisherLegitimateInterests"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PurposeOneTreatment"
            r3 = -1
            int r1 = r0.getInt(r1, r3)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PurposeOneTreatment"
            android.content.SharedPreferences$Editor r1 = r3.putInt(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_PublisherCC"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_PublisherCC"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_VendorConsents"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_VendorConsents"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            java.lang.String r1 = "IABTCF_VendorLegitimateInterests"
            java.lang.String r1 = r0.getString(r1, r15)
            android.content.SharedPreferences$Editor r3 = r0.edit()
            java.lang.String r4 = "IABGPP_TCFEU2_VendorLegitimateInterests"
            android.content.SharedPreferences$Editor r1 = r3.putString(r4, r1)
            r1.apply()
            r1 = 1
        L_0x08f5:
            r3 = 10
            if (r1 > r3) goto L_0x0933
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "IABTCF_PublisherRestrictions"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            boolean r4 = r0.contains(r3)
            if (r4 == 0) goto L_0x0930
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r8 = "IABGPP_TCFEU2_PublisherRestrictions"
            r4.append(r8)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r3 = r0.getString(r3, r15)
            android.content.SharedPreferences$Editor r8 = r0.edit()
            android.content.SharedPreferences$Editor r3 = r8.putString(r4, r3)
            r3.apply()
        L_0x0930:
            int r1 = r1 + 1
            goto L_0x08f5
        L_0x0933:
            if (r2 == 0) goto L_0x0970
            boolean r0 = r6.contains(r7)
            if (r0 == 0) goto L_0x0970
            boolean r0 = r6.contains(r11)
            if (r0 != 0) goto L_0x0970
            e.h r0 = new e.h
            android.content.Context r1 = r5.f16183b
            r0.<init>(r1)
            android.content.SharedPreferences r1 = r0.f11006c
            java.lang.String r1 = r1.getString(r7, r15)
            java.lang.String r2 = "1---"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x095a
            r0.f()
            goto L_0x0970
        L_0x095a:
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x0970
            android.content.SharedPreferences r2 = r0.f11006c
            android.content.SharedPreferences$Editor r2 = r2.edit()
            android.content.SharedPreferences$Editor r2 = r2.putString(r11, r1)
            r2.apply()
            r0.b(r1)
        L_0x0970:
            r5.d()
            goto L_0x097a
        L_0x0974:
            r28 = r2
            r22 = r4
            r18 = r11
        L_0x097a:
            r1 = r19
            r4 = r22
            boolean r0 = r4.has(r1)     // Catch:{ JSONException -> 0x099a }
            if (r0 == 0) goto L_0x0997
            e.h r0 = new e.h     // Catch:{ JSONException -> 0x099a }
            r2 = r23
            android.content.Context r3 = r2.f11370a     // Catch:{ JSONException -> 0x0995 }
            r0.<init>(r3)     // Catch:{ JSONException -> 0x0995 }
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch:{ JSONException -> 0x0995 }
            r0.c(r1)     // Catch:{ JSONException -> 0x0995 }
            goto L_0x09b6
        L_0x0995:
            r0 = move-exception
            goto L_0x099d
        L_0x0997:
            r2 = r23
            goto L_0x09b6
        L_0x099a:
            r0 = move-exception
            r2 = r23
        L_0x099d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Could not save or initialize CCPA params, err: "
            r1.append(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r10, r0)
        L_0x09b6:
            b.c r0 = r2.f11373d
            android.content.Context r1 = r2.f11370a
            int r0 = r0.a(r1)
            r1 = 1
            if (r0 >= r1) goto L_0x09c9
            b.c r0 = r2.f11373d
            android.content.Context r1 = r2.f11370a
            r3 = 0
            r0.g(r1, r3)
        L_0x09c9:
            z.d r0 = new z.d
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.a()
            z.a r0 = new z.a
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.b()
            z.f r0 = new z.f
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.b()
            z.b r0 = new z.b
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.a()
            z.c r0 = new z.c
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.a()
            z.e r0 = new z.e
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.a()
            h.d r0 = r2.f11372c
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r1 = "OT_TEMPLATE_TYPE"
            java.lang.String r0 = r0.getString(r1, r15)
            boolean r1 = b.c.o(r0)
            if (r1 == 0) goto L_0x0a18
            goto L_0x0a19
        L_0x0a18:
            r15 = r0
        L_0x0a19:
            java.lang.String r0 = "IAB2"
            boolean r0 = r0.equalsIgnoreCase(r15)
            if (r0 != 0) goto L_0x0a2c
            java.lang.String r0 = "IAB2V2"
            boolean r0 = r0.equalsIgnoreCase(r15)
            if (r0 == 0) goto L_0x0a2a
            goto L_0x0a2c
        L_0x0a2a:
            r9 = 0
            goto L_0x0a2d
        L_0x0a2c:
            r9 = 1
        L_0x0a2d:
            if (r9 != 0) goto L_0x0a39
            y.c r0 = new y.c
            android.content.Context r1 = r2.f11370a
            r0.<init>(r1)
            r0.d()
        L_0x0a39:
            if (r29 == 0) goto L_0x0a4d
            if (r28 != 0) goto L_0x0a4d
            r1 = r26
            if (r1 == 0) goto L_0x0a4d
            g.b r0 = new g.b
            r3 = r18
            r0.<init>(r1, r3)
            r1 = r27
            r1.post(r0)
        L_0x0a4d:
            if (r29 == 0) goto L_0x0a8c
            if (r24 == 0) goto L_0x0a8c
            okhttp3.Response r0 = r24.h()
            if (r0 == 0) goto L_0x0a8c
            long r0 = java.lang.System.currentTimeMillis()
            okhttp3.Response r3 = r24.h()
            long r3 = r3.sentRequestAtMillis()
            long r0 = r0 - r3
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r3.toSeconds(r0)
            r5 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 % r5
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = "Time taken for OT SDK setup: "
            r8 = 0
            r6[r8] = r7
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r4 = 1
            r6[r4] = r3
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 2
            r6[r1] = r0
            java.lang.String r0 = "%s %d.%d s"
            java.lang.String r0 = java.lang.String.format(r0, r6)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r10, r0)
        L_0x0a8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.e.i(retrofit2.u, java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, android.os.Handler, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):void");
    }

    public final boolean j() {
        OTProfileSyncParams otProfileSyncParams = c.q(this.f11370a).getOtProfileSyncParams();
        if (otProfileSyncParams != null) {
            return (!c.o(otProfileSyncParams.getSyncProfile()) && Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) && !c.o(otProfileSyncParams.getSyncProfileAuth()) && new d(this.f11370a, "OTT_DEFAULT_USER").b();
        }
    }
}
