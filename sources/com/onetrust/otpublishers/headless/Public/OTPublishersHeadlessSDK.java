package com.onetrust.otpublishers.headless.Public;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import b.c;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.Attributes;
import d.a;
import e.c0;
import e.h;
import e.k;
import e.l;
import e.t;
import e.w;
import e.x;
import e.y;
import e.z;
import g.i;
import h.b;
import h.d;
import h.f;
import i.e;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.j;
import u.a1;
import u.f1;
import u.g0;
import u.j0;
import u.k2;
import u.m0;
import u.q;
import u.y2;

public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";

    /* renamed from: a  reason: collision with root package name */
    public Context f21406a;

    /* renamed from: b  reason: collision with root package name */
    public l f21407b;

    /* renamed from: c  reason: collision with root package name */
    public OTVendorUtils f21408c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));

    /* renamed from: d  reason: collision with root package name */
    public c0 f21409d = new c0(this.f21406a);

    /* renamed from: e  reason: collision with root package name */
    public String f21410e;
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    public String f21411f;

    /* renamed from: g  reason: collision with root package name */
    public a f21412g = new a();

    public OTPublishersHeadlessSDK(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f21406a = applicationContext;
        this.f21407b = new l(applicationContext);
    }

    @Keep
    public static void enableOTSDKLog(int i10) {
        OTLogger.f21343a = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0081 A[Catch:{ Exception -> 0x0086 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@androidx.annotation.NonNull androidx.fragment.app.s r8, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9) {
        /*
            r7 = this;
            java.lang.String r0 = "OneTrust"
            android.content.Context r1 = r7.f21406a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r2.append(r3)
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4 = 0
            android.content.SharedPreferences r2 = r1.getSharedPreferences(r2, r4)
            h.d r5 = new h.d
            r5.<init>(r1, r3, r4)
            android.content.SharedPreferences r3 = r5.a()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r3.getString(r6, r5)
            boolean r3 = e.x.v(r3, r4)
            java.lang.String r5 = ""
            if (r3 == 0) goto L_0x0046
            r4 = 1
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r2.getString(r3, r5)
            h.f r6 = new h.f
            r6.<init>(r1, r2, r3)
            goto L_0x0047
        L_0x0046:
            r6 = 0
        L_0x0047:
            if (r4 == 0) goto L_0x004a
            r2 = r6
        L_0x004a:
            r1 = 6
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r3, r5)     // Catch:{ Exception -> 0x0086 }
            boolean r3 = b.c.o(r2)     // Catch:{ Exception -> 0x0086 }
            if (r3 != 0) goto L_0x0076
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005d }
            r3.<init>(r2)     // Catch:{ JSONException -> 0x005d }
            goto L_0x007b
        L_0x005d:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0086 }
            r3.<init>()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = r2.getMessage()     // Catch:{ Exception -> 0x0086 }
            r3.append(r2)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0086 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r2)     // Catch:{ Exception -> 0x0086 }
        L_0x0076:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x0086 }
            r3.<init>()     // Catch:{ Exception -> 0x0086 }
        L_0x007b:
            int r2 = r3.length()     // Catch:{ Exception -> 0x0086 }
            if (r2 <= 0) goto L_0x00a0
            java.lang.String r5 = r3.toString()     // Catch:{ Exception -> 0x0086 }
            goto L_0x00a0
        L_0x0086:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)
        L_0x00a0:
            boolean r2 = b.c.o(r5)
            if (r2 != 0) goto L_0x00bc
            n.b r0 = new n.b
            r0.<init>()
            d.a r1 = r7.f21412g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r2 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            r3 = 110(0x6e, float:1.54E-43)
            java.lang.String r4 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r3)
            r2.<init>(r3, r4)
            r0.a(r8, r1, r9, r2)
            goto L_0x00c7
        L_0x00bc:
            android.content.Context r8 = r7.f21406a
            int r9 = fd.f.str_ot_renderui_error_msg
            java.lang.String r8 = r8.getString(r9)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r8)
        L_0x00c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.a(androidx.fragment.app.s, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: u.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: u.g0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: u.j0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: u.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: u.k2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: u.k2} */
    /* JADX WARNING: type inference failed for: r2v6, types: [androidx.fragment.app.Fragment] */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addEventListener(@androidx.annotation.NonNull androidx.fragment.app.s r5, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTEventListener r6) {
        /*
            r4 = this;
            java.lang.String r0 = "OTPublishersHeadlessSDK"
            boolean r0 = v.b.i(r5, r0)
            if (r0 != 0) goto L_0x0011
            r5 = 5
            java.lang.String r6 = "OneTrust"
            java.lang.String r0 = "addEventListener: activity passed - null"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r0)
            return
        L_0x0011:
            r4.addEventListener(r6)
            d.a r6 = r4.f21412g
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "OT_BANNER"
            r0.add(r1)
            java.lang.String r1 = "OT_PC"
            r0.add(r1)
            java.lang.String r1 = "OT_PC_DETAILS"
            r0.add(r1)
            java.lang.String r1 = "OT_VENDOR_LIST"
            r0.add(r1)
            java.lang.String r1 = "OT_VENDOR_DETAILS"
            r0.add(r1)
            java.lang.String r1 = "OT_VENDOR_FILTER"
            r0.add(r1)
            java.lang.String r1 = "OT_SDK_LIST"
            r0.add(r1)
            java.lang.String r1 = "OT_SDK_FILTER"
            r0.add(r1)
            java.lang.String r1 = "OT_TV_CONTAINER"
            r0.add(r1)
            r1 = 0
        L_0x0049:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x0091
            java.lang.Object r2 = r0.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = b.c.k(r5, r2)
            if (r3 == 0) goto L_0x0064
            androidx.fragment.app.FragmentManager r3 = r5.getSupportFragmentManager()
            androidx.fragment.app.Fragment r2 = r3.n0(r2)
            goto L_0x0065
        L_0x0064:
            r2 = 0
        L_0x0065:
            boolean r3 = r2 instanceof u.q
            if (r3 == 0) goto L_0x0071
            r3 = r2
            u.q r3 = (u.q) r3
            r3.getClass()
            r3.L = r6
        L_0x0071:
            boolean r3 = r2 instanceof u.j0
            if (r3 == 0) goto L_0x007a
            r3 = r2
            u.j0 r3 = (u.j0) r3
            r3.f15188t0 = r6
        L_0x007a:
            boolean r3 = r2 instanceof u.g0
            if (r3 == 0) goto L_0x0083
            r3 = r2
            u.g0 r3 = (u.g0) r3
            r3.Q0 = r6
        L_0x0083:
            boolean r3 = r2 instanceof u.k2
            if (r3 == 0) goto L_0x008e
            u.k2 r2 = (u.k2) r2
            r2.getClass()
            r2.L = r6
        L_0x008e:
            int r1 = r1 + 1
            goto L_0x0049
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.addEventListener(androidx.fragment.app.s, com.onetrust.otpublishers.headless.Public.OTEventListener):void");
    }

    @Keep
    public void appendCustomDataElements(@NonNull JSONObject jSONObject) {
        f fVar;
        Context context = this.f21406a;
        new JSONObject();
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("OT_DS_DATA_ELEMENT_OBJECT", jSONObject.toString()).apply();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0081 A[Catch:{ Exception -> 0x0086 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(@androidx.annotation.NonNull androidx.fragment.app.s r8, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9) {
        /*
            r7 = this;
            java.lang.String r0 = "OneTrust"
            android.content.Context r1 = r7.f21406a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r2.append(r3)
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4 = 0
            android.content.SharedPreferences r2 = r1.getSharedPreferences(r2, r4)
            h.d r5 = new h.d
            r5.<init>(r1, r3, r4)
            android.content.SharedPreferences r3 = r5.a()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r3.getString(r6, r5)
            boolean r3 = e.x.v(r3, r4)
            java.lang.String r5 = ""
            if (r3 == 0) goto L_0x0046
            r4 = 1
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r2.getString(r3, r5)
            h.f r6 = new h.f
            r6.<init>(r1, r2, r3)
            goto L_0x0047
        L_0x0046:
            r6 = 0
        L_0x0047:
            if (r4 == 0) goto L_0x004a
            r2 = r6
        L_0x004a:
            r1 = 6
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r3, r5)     // Catch:{ Exception -> 0x0086 }
            boolean r3 = b.c.o(r2)     // Catch:{ Exception -> 0x0086 }
            if (r3 != 0) goto L_0x0076
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005d }
            r3.<init>(r2)     // Catch:{ JSONException -> 0x005d }
            goto L_0x007b
        L_0x005d:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0086 }
            r3.<init>()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = r2.getMessage()     // Catch:{ Exception -> 0x0086 }
            r3.append(r2)     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0086 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r2)     // Catch:{ Exception -> 0x0086 }
        L_0x0076:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x0086 }
            r3.<init>()     // Catch:{ Exception -> 0x0086 }
        L_0x007b:
            int r2 = r3.length()     // Catch:{ Exception -> 0x0086 }
            if (r2 <= 0) goto L_0x00a0
            java.lang.String r5 = r3.toString()     // Catch:{ Exception -> 0x0086 }
            goto L_0x00a0
        L_0x0086:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)
        L_0x00a0:
            boolean r2 = b.c.o(r5)
            if (r2 != 0) goto L_0x00bc
            n.c r0 = new n.c
            r0.<init>()
            d.a r1 = r7.f21412g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r2 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            r3 = 210(0xd2, float:2.94E-43)
            java.lang.String r4 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r3)
            r2.<init>(r3, r4)
            r0.a(r8, r1, r9, r2)
            goto L_0x00c7
        L_0x00bc:
            android.content.Context r8 = r7.f21406a
            int r9 = fd.f.str_ot_renderui_error_msg
            java.lang.String r8 = r8.getString(r9)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r8)
        L_0x00c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.b(androidx.fragment.app.s, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e5 A[SYNTHETIC, Splitter:B:24:0x00e5] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0255  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void callSetupUI(@androidx.annotation.NonNull androidx.fragment.app.s r18, int r19, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r20) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            r0 = r19
            r3 = r20
            java.lang.String r4 = "ntfyConfigData"
            java.lang.String r5 = "sync"
            java.lang.String r6 = "complete"
            int r7 = r17.showBannerReason()
            r8 = -1
            if (r7 <= r8) goto L_0x002c
            if (r0 != 0) goto L_0x002c
            n.b r0 = new n.b
            r0.<init>()
            d.a r4 = r1.f21412g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r5 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            java.lang.String r6 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r7)
            r5.<init>(r7, r6)
            r0.a(r2, r4, r3, r5)
            goto L_0x0275
        L_0x002c:
            r9 = 1
            if (r7 <= r8) goto L_0x0048
            if (r0 != r9) goto L_0x0048
            n.c r0 = new n.c
            r0.<init>()
            d.a r4 = r1.f21412g
            com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason r5 = new com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason
            int r7 = r7 + 100
            java.lang.String r6 = com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason.getResponseMessage(r7)
            r5.<init>(r7, r6)
            r0.a(r2, r4, r3, r5)
            goto L_0x0275
        L_0x0048:
            r0 = 5
            java.lang.String r7 = "OneTrust"
            java.lang.String r8 = "Not Showing UI, this could be because the consent has been taken already or its configured not to show UI."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r7, r8)
            j.k r8 = new j.k
            r8.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference"
            r0.append(r10)
            java.lang.String r11 = "OTT_DEFAULT_USER"
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r12 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r10)
            r13.append(r11)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r2.getSharedPreferences(r13, r12)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.String r14 = r14.toString()
            java.lang.String r15 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r13 = r13.getString(r15, r14)
            boolean r13 = e.x.v(r13, r12)
            java.lang.String r14 = "OT_ACTIVE_PROFILE_ID"
            r16 = 0
            java.lang.String r9 = ""
            if (r13 == 0) goto L_0x00a4
            java.lang.String r13 = r0.getString(r14, r9)
            h.f r12 = new h.f
            r12.<init>(r2, r0, r13)
            r13 = r12
            r12 = 1
            goto L_0x00a7
        L_0x00a4:
            r13 = r16
            r12 = 0
        L_0x00a7:
            if (r12 == 0) goto L_0x00aa
            r0 = r13
        L_0x00aa:
            java.lang.String r13 = "OT_MOBILE_DATA"
            java.lang.String r0 = r0.getString(r13, r9)     // Catch:{ JSONException -> 0x00bc }
            boolean r13 = b.c.o(r0)     // Catch:{ JSONException -> 0x00bc }
            if (r13 != 0) goto L_0x00d6
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00bc }
            r13.<init>(r0)     // Catch:{ JSONException -> 0x00bc }
            goto L_0x00db
        L_0x00bc:
            r0 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r12 = "error while getting mobile data json, err: "
            r13.append(r12)
            java.lang.String r0 = r0.getMessage()
            r13.append(r0)
            java.lang.String r0 = r13.toString()
            r12 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r12, r7, r0)
        L_0x00d6:
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
        L_0x00db:
            boolean r0 = b.a.d(r13)
            java.lang.String r12 = "SyncNotification"
            r1 = 10
            if (r0 != 0) goto L_0x01ad
            boolean r0 = b.a.d(r13)     // Catch:{ JSONException -> 0x013c }
            if (r0 != 0) goto L_0x0152
            boolean r0 = r13.has(r4)     // Catch:{ JSONException -> 0x013c }
            if (r0 == 0) goto L_0x0152
            org.json.JSONObject r0 = r13.getJSONObject(r4)     // Catch:{ JSONException -> 0x013c }
            java.lang.String r4 = "show"
            boolean r4 = r0.optBoolean(r4)     // Catch:{ JSONException -> 0x013c }
            r8.f11733c = r4     // Catch:{ JSONException -> 0x013c }
            java.lang.String r4 = "duration"
            int r4 = r0.optInt(r4)     // Catch:{ JSONException -> 0x013c }
            int r4 = r4 * 1000
            r8.f11734d = r4     // Catch:{ JSONException -> 0x013c }
            boolean r4 = r8.f11733c     // Catch:{ JSONException -> 0x013c }
            if (r4 == 0) goto L_0x0121
            boolean r4 = r0.has(r6)     // Catch:{ JSONException -> 0x013c }
            if (r4 == 0) goto L_0x0121
            org.json.JSONObject r4 = r0.getJSONObject(r6)     // Catch:{ JSONException -> 0x013c }
            boolean r4 = b.a.d(r4)     // Catch:{ JSONException -> 0x013c }
            if (r4 != 0) goto L_0x0121
            org.json.JSONObject r4 = r0.getJSONObject(r6)     // Catch:{ JSONException -> 0x013c }
            r8.f11732b = r4     // Catch:{ JSONException -> 0x013c }
        L_0x0121:
            boolean r4 = r8.f11733c     // Catch:{ JSONException -> 0x013c }
            if (r4 == 0) goto L_0x0152
            boolean r4 = r0.has(r5)     // Catch:{ JSONException -> 0x013c }
            if (r4 == 0) goto L_0x0152
            org.json.JSONObject r4 = r0.getJSONObject(r5)     // Catch:{ JSONException -> 0x013c }
            boolean r4 = b.a.d(r4)     // Catch:{ JSONException -> 0x013c }
            if (r4 != 0) goto L_0x0152
            org.json.JSONObject r0 = r0.getJSONObject(r5)     // Catch:{ JSONException -> 0x013c }
            r8.f11731a = r0     // Catch:{ JSONException -> 0x013c }
            goto L_0x0152
        L_0x013c:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "parsing failed: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r12, r0)
        L_0x0152:
            boolean r0 = r8.f11733c
            if (r0 == 0) goto L_0x01ad
            java.lang.String r0 = "AppDataParser"
            boolean r0 = v.b.i(r2, r0)
            if (r0 == 0) goto L_0x01ad
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r4 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r4)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r5 = r5.getString(r15, r6)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x01a0
            java.lang.String r4 = r0.getString(r14, r9)
            h.f r5 = new h.f
            r5.<init>(r2, r0, r4)
            r4 = 1
            goto L_0x01a3
        L_0x01a0:
            r5 = r16
            r4 = 0
        L_0x01a3:
            if (r4 == 0) goto L_0x01a6
            r0 = r5
        L_0x01a6:
            java.lang.String r4 = "OT_SHOW_SYNC_NOTIFICATION"
            int r0 = r0.getInt(r4, r1)
            goto L_0x01af
        L_0x01ad:
            r0 = 10
        L_0x01af:
            r8.f11735e = r0
            if (r0 <= r1) goto L_0x01b5
            r4 = 1
            goto L_0x01b6
        L_0x01b5:
            r4 = 0
        L_0x01b6:
            r0 = 4
            if (r4 == 0) goto L_0x0255
            int r1 = r8.f11734d
            if (r1 <= 0) goto L_0x0255
            java.lang.String r1 = "Showing Sync Notification"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r12, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            r4 = 0
            android.content.SharedPreferences r1 = r2.getSharedPreferences(r1, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r4)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r5 = r5.getString(r15, r6)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x0206
            java.lang.String r4 = r1.getString(r14, r9)
            h.f r5 = new h.f
            r5.<init>(r2, r1, r4)
            r16 = r5
            r9 = 1
            goto L_0x0207
        L_0x0206:
            r9 = 0
        L_0x0207:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "ui type "
            r4.append(r5)
            if (r9 == 0) goto L_0x0216
            r5 = r16
            goto L_0x0217
        L_0x0216:
            r5 = r1
        L_0x0217:
            java.lang.String r6 = "OT_UI_MODE_TYPE"
            r10 = 102(0x66, float:1.43E-43)
            int r5 = r5.getInt(r6, r10)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r7, r4)
            if (r9 == 0) goto L_0x022d
            r1 = r16
        L_0x022d:
            int r0 = r1.getInt(r6, r10)
            r1 = 101(0x65, float:1.42E-43)
            if (r0 != r1) goto L_0x0241
            j.j r0 = new j.j
            r0.<init>()
            r1 = r17
            com.google.android.material.snackbar.Snackbar r0 = r0.c(r2, r3, r1, r8)
            goto L_0x024c
        L_0x0241:
            r1 = r17
            j.d r0 = new j.d
            r0.<init>()
            com.google.android.material.snackbar.Snackbar r0 = r0.c(r2, r3, r1, r8)
        L_0x024c:
            if (r0 == 0) goto L_0x0275
            r0.show()
            r8.a(r2)
            goto L_0x0275
        L_0x0255:
            r1 = r17
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Show Sync Notification:"
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = ",duration: "
            r2.append(r3)
            int r3 = r8.f11734d
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r12, r2)
        L_0x0275:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callSetupUI(androidx.fragment.app.s, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049 A[Catch:{ Exception -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0079  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void callShowConsentPreferencesUI(@androidx.annotation.NonNull androidx.fragment.app.s r7, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r8) {
        /*
            r6 = this;
            java.lang.String r8 = ""
            java.lang.String r0 = "OneTrust"
            android.content.Context r1 = r6.f21406a
            h.d r2 = new h.d
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.<init>(r1, r3)
            r1 = 3
            r3 = 6
            android.content.SharedPreferences r2 = r2.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r4, r8)     // Catch:{ Exception -> 0x004e }
            boolean r4 = b.c.o(r2)     // Catch:{ Exception -> 0x004e }
            if (r4 != 0) goto L_0x003e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0025 }
            r4.<init>(r2)     // Catch:{ JSONException -> 0x0025 }
            goto L_0x0043
        L_0x0025:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch:{ Exception -> 0x004e }
            java.lang.String r2 = r2.getMessage()     // Catch:{ Exception -> 0x004e }
            r4.append(r2)     // Catch:{ Exception -> 0x004e }
            java.lang.String r2 = r4.toString()     // Catch:{ Exception -> 0x004e }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)     // Catch:{ Exception -> 0x004e }
        L_0x003e:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
        L_0x0043:
            int r2 = r4.length()     // Catch:{ Exception -> 0x004e }
            if (r2 <= 0) goto L_0x0067
            java.lang.String r8 = r4.toString()     // Catch:{ Exception -> 0x004e }
            goto L_0x0067
        L_0x004e:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r2 = r2.getMessage()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r2)
        L_0x0067:
            boolean r8 = b.c.o(r8)
            if (r8 == 0) goto L_0x0079
            android.content.Context r7 = r6.f21406a
            int r8 = fd.f.str_ot_renderui_error_msg
            java.lang.String r7 = r7.getString(r8)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
            return
        L_0x0079:
            r8 = 0
            r.b0 r2 = new r.b0     // Catch:{ JSONException -> 0x008a }
            r2.<init>(r7)     // Catch:{ JSONException -> 0x008a }
            e.c0 r4 = r6.getUcpHandler()     // Catch:{ JSONException -> 0x008a }
            r5 = 22
            r.a0 r8 = r2.c(r4, r5)     // Catch:{ JSONException -> 0x008a }
            goto L_0x00a3
        L_0x008a:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Error in getting consent preferences data :"
            r4.append(r5)
            java.lang.String r2 = r2.getMessage()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)
        L_0x00a3:
            java.lang.String r2 = "OT_UC_PURPOSES"
            boolean r4 = b.c.k(r7, r2)
            if (r4 == 0) goto L_0x00ad
            goto L_0x0122
        L_0x00ad:
            if (r8 == 0) goto L_0x011d
            java.lang.String r4 = r8.f13984a
            r5 = 0
            boolean r4 = e.x.v(r4, r5)
            if (r4 == 0) goto L_0x011d
            java.util.ArrayList<m.c> r8 = r8.f13991h
            int r8 = r8.size()
            if (r8 <= 0) goto L_0x0118
            u.j1 r8 = new u.j1
            r8.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = "FRAGMENT_TAG"
            r4.putString(r5, r2)
            r8.setArguments(r4)
            r8.f15196a0 = r6
            androidx.fragment.app.FragmentManager r4 = r7.getSupportFragmentManager()     // Catch:{ IllegalStateException -> 0x00dc }
            r8.show((androidx.fragment.app.FragmentManager) r4, (java.lang.String) r2)     // Catch:{ IllegalStateException -> 0x00dc }
            goto L_0x0111
        L_0x00dc:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Activity in illegal state to add a UCP fragment "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r2)
            if (r7 != 0) goto L_0x00f9
            java.lang.String r7 = "showUIOnForeground UCP: Activity is null"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
            goto L_0x0111
        L_0x00f9:
            boolean r1 = r7.isDestroyed()
            if (r1 == 0) goto L_0x0105
            java.lang.String r7 = "showUIOnForeground UCP: Activity is destroyed"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
            goto L_0x0111
        L_0x0105:
            androidx.lifecycle.m r1 = r7.getLifecycle()
            com.onetrust.otpublishers.headless.UI.Helper.RenderConsentPreferenceFragment$1 r2 = new com.onetrust.otpublishers.headless.UI.Helper.RenderConsentPreferenceFragment$1
            r2.<init>(r8, r7)
            r1.a(r2)
        L_0x0111:
            r7 = 4
            java.lang.String r8 = "Showing Consent Preferences"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r0, r8)
            goto L_0x0122
        L_0x0118:
            java.lang.String r7 = "Please enable to Universal Consent Purposes from Template Configuration and add purposes to display the UC Purposes Preference Center."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
        L_0x011d:
            java.lang.String r7 = "Consent Preferences UI is not configured to show for this app id.\n Please enable it from admin UI and try again"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callShowConsentPreferencesUI(androidx.fragment.app.s, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        Context context = this.f21406a;
        context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).edit().clear().apply();
    }

    @Keep
    public void clearOTSDKData() {
        new c().C(this.f21406a);
        reInitiateLocalVariable();
    }

    @Keep
    public void deleteProfile(@Nullable String str, @NonNull OTCallback oTCallback) {
        if (str == null || c.o(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f21406a.getResources().getString(fd.f.ott_profile_delete_profile_error), ""));
            return;
        }
        e eVar = new e(this.f21406a);
        Context context = this.f21406a;
        eVar.h(str, this, oTCallback, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f21410e, this.f21411f);
        reInitiateLocalVariable();
    }

    @Keep
    public void dismissUI(@NonNull s sVar) {
        if (!isOTUIPresent(sVar)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "No OneTrust UI is present.");
            return;
        }
        try {
            if (c.k(sVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                Fragment n02 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (n02 instanceof q) {
                    ((q) n02).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment n03 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (n03 instanceof j0) {
                    ((j0) n03).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment n04 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (n04 instanceof g0) {
                    ((g0) n04).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                Fragment n05 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (n05 instanceof k2) {
                    ((k2) n05).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                Fragment n06 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (n06 instanceof y2) {
                    ((y2) n06).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                Fragment n07 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (n07 instanceof a1) {
                    ((a1) n07).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment n08 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (n08 instanceof m0) {
                    ((m0) n08).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment n09 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (n09 instanceof f1) {
                    ((f1) n09).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
                Fragment n010 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
                if (n010 instanceof j) {
                    ((j) n010).dismiss();
                }
            }
            if (c.k(sVar, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
                Fragment n011 = sVar.getSupportFragmentManager().n0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                if (n011 instanceof u.x) {
                    ((u.x) n011).dismiss();
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "UIUtils", "Something went wrong while closing UI: " + e10.getMessage());
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        f fVar;
        Context context = this.f21406a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        int i10 = sharedPreferences.getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a(3, "AgeGateConsentHandler", "Default Age Gate Consent status :" + i10);
        return i10;
    }

    @Keep
    @Nullable
    public JSONObject getBannerData() {
        Context context = this.f21406a;
        d dVar = new d(context, "OTT_DEFAULT_USER");
        new h.e(context);
        new f.d(context);
        String string = dVar.a().getString("OTT_BANNER_DATA", (String) null);
        if (!c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    @NonNull
    @Keep
    public JSONObject getCommonData() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str) {
        return new h.e(this.f21406a).a(str);
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str, @NonNull String str2) {
        if (c.o(str)) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Invalid custom group Id passed - " + str);
            return -1;
        }
        int a10 = new h.e(this.f21406a).a(str);
        if (a10 == -1) {
            return AppMeasurementSdk.ConditionalUserProperty.ACTIVE.equalsIgnoreCase(str2) ? 1 : 0;
        }
        return a10;
    }

    @Keep
    public int getConsentStatusForSDKId(@NonNull String str) {
        return this.f21407b.f11017g.a(str, false);
    }

    @Keep
    @Nullable
    public String getCurrentActiveProfile() {
        return new d(this.f21406a, "OTT_DEFAULT_USER", false).a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @NonNull
    @Keep
    public JSONObject getDomainGroupData() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    @NonNull
    @Keep
    public JSONObject getDomainInfo() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OTT_DOMAIN_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    @Nullable
    public OTGeolocationModel getLastDataDownloadedLocation() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
        if (c.o(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString(Attributes.COUNTRY);
            oTGeolocationModel.state = jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE);
            return oTGeolocationModel;
        } catch (JSONException e10) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e10.getMessage());
            return oTGeolocationModel;
        }
    }

    @Keep
    @Nullable
    public OTGeolocationModel getLastUserConsentedLocation() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OT_CONSENTED_LOCATION", "");
        if (c.o(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString(Attributes.COUNTRY);
            oTGeolocationModel.state = jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE);
            return oTGeolocationModel;
        } catch (JSONException e10) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e10.getMessage());
            return oTGeolocationModel;
        }
    }

    @NonNull
    @Keep
    public OTCache getOTCache() {
        f fVar;
        Context context = this.f21406a;
        OTCache.OTCacheBuilder newInstance = OTCache.OTCacheBuilder.newInstance();
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        String str = "";
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", str);
        if (string != null) {
            str = string;
        }
        newInstance.setDataSubjectIdentifier(str);
        return newInstance.build();
    }

    @Keep
    @Nullable
    public String getOTConsentJSForWebView() {
        f fVar;
        boolean z10;
        Context context = this.f21406a;
        e.c cVar = new e.c(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        if (!SessionDescription.SUPPORTED_SDP_VERSION.equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION))) {
            return cVar.b(true);
        }
        OTLogger.a(3, "WebviewConsentHelper", "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
        return cVar.b(false);
    }

    @NonNull
    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.f21408c;
    }

    @Keep
    @Nullable
    public JSONObject getPreferenceCenterData() {
        String string = new d(this.f21406a, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", (String) null);
        if (!c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049 A[Catch:{ Exception -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008b  */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getPurposeConsentLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            android.content.Context r2 = r6.f21406a
            h.d r3 = new h.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            android.content.SharedPreferences r3 = r3.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r4, r0)     // Catch:{ Exception -> 0x004e }
            boolean r4 = b.c.o(r3)     // Catch:{ Exception -> 0x004e }
            if (r4 != 0) goto L_0x003e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0024 }
            r4.<init>(r3)     // Catch:{ JSONException -> 0x0024 }
            goto L_0x0043
        L_0x0024:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r3.getMessage()     // Catch:{ Exception -> 0x004e }
            r4.append(r3)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r4.toString()     // Catch:{ Exception -> 0x004e }
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r3)     // Catch:{ Exception -> 0x004e }
        L_0x003e:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
        L_0x0043:
            int r3 = r4.length()     // Catch:{ Exception -> 0x004e }
            if (r3 <= 0) goto L_0x0067
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x004e }
            goto L_0x0067
        L_0x004e:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r3)
        L_0x0067:
            boolean r0 = b.c.o(r0)
            r1 = -1
            r3 = 5
            java.lang.String r4 = "Purpose Consent Update for id "
            java.lang.String r5 = "OTPublishersHeadlessSDK"
            if (r0 == 0) goto L_0x008b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r7)
            java.lang.String r7 = " : -1, SDK not finished processing"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r5, r7)
            return r1
        L_0x008b:
            boolean r0 = b.c.o(r7)
            if (r0 == 0) goto L_0x0097
            java.lang.String r7 = "Empty purpose id passed to get Purpose Consent Update"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r5, r7)
            return r1
        L_0x0097:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r7)
            java.lang.String r1 = " : "
            r0.append(r1)
            e.l r1 = r6.f21407b
            int r1 = r1.p(r7)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r5, r0)
            e.l r0 = r6.f21407b
            int r7 = r0.p(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeConsentLocal(java.lang.String):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049 A[Catch:{ Exception -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008b  */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getPurposeLegitInterestLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            android.content.Context r2 = r6.f21406a
            h.d r3 = new h.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            android.content.SharedPreferences r3 = r3.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r4, r0)     // Catch:{ Exception -> 0x004e }
            boolean r4 = b.c.o(r3)     // Catch:{ Exception -> 0x004e }
            if (r4 != 0) goto L_0x003e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0024 }
            r4.<init>(r3)     // Catch:{ JSONException -> 0x0024 }
            goto L_0x0043
        L_0x0024:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r3.getMessage()     // Catch:{ Exception -> 0x004e }
            r4.append(r3)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r4.toString()     // Catch:{ Exception -> 0x004e }
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r3)     // Catch:{ Exception -> 0x004e }
        L_0x003e:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x004e }
            r4.<init>()     // Catch:{ Exception -> 0x004e }
        L_0x0043:
            int r3 = r4.length()     // Catch:{ Exception -> 0x004e }
            if (r3 <= 0) goto L_0x0067
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x004e }
            goto L_0x0067
        L_0x004e:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r3)
        L_0x0067:
            boolean r0 = b.c.o(r0)
            java.lang.String r1 = "Purpose Legitimate Interest Update for id "
            r3 = -1
            r4 = 5
            java.lang.String r5 = "OTPublishersHeadlessSDK"
            if (r0 == 0) goto L_0x008b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = " : -1, SDK not finished processing"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r5, r7)
            return r3
        L_0x008b:
            boolean r0 = b.c.o(r7)
            if (r0 == 0) goto L_0x0097
            java.lang.String r7 = "Empty purpose id passed to get Purpose LegitInterest update."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r5, r7)
            return r3
        L_0x0097:
            java.lang.String r0 = "IABV2"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x00bf
            java.lang.String r0 = "IAB2V2"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x00bf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = " : -1, Invalid purposeId"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r5, r7)
            return r3
        L_0x00bf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Purpose Legit Interest Update for id "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = " : "
            r0.append(r1)
            e.l r1 = r6.f21407b
            int r1 = r1.t(r7)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r5, r0)
            e.l r0 = r6.f21407b
            int r7 = r0.t(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeLegitInterestLocal(java.lang.String):int");
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str) {
        if (!c.o(str)) {
            return this.f21409d.u(str);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    public c0 getUcpHandler() {
        return this.f21409d;
    }

    @Deprecated
    @Keep
    @Nullable
    public JSONObject getVendorDetails(int i10) {
        try {
            JSONObject vendorListWithUserSelectionWithoutFallback = this.f21408c.getVendorListWithUserSelectionWithoutFallback(OTVendorListMode.IAB);
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = getVendorListData(OTVendorListMode.IAB);
            }
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = new JSONObject();
            }
            return new e.a().a(this.f21406a, i10, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i10)));
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e10.getMessage());
            return null;
        }
    }

    @Deprecated
    @Keep
    @Nullable
    public JSONObject getVendorDetails(@NonNull String str, int i10) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return getVendorDetails(str, String.valueOf(i10));
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return getVendorDetails(i10);
        }
        return null;
    }

    @Deprecated
    @Keep
    @Nullable
    public final JSONObject getVendorListData() {
        f fVar;
        String str;
        Context context = this.f21406a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (!c.o(string)) {
            str = "Saved IAB Active Vendor List : " + string;
        } else {
            str = "Vendor List is empty";
        }
        OTLogger.a(3, "IABHelper", str);
        if (c.o(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on Json object creation, error msg = " + e10.getMessage());
            return null;
        }
    }

    @Deprecated
    @Keep
    @Nullable
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.f21408c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        Log.d("OTPublishersHeadlessSDK", "getVendorListUI: " + vendorListWithUserSelection.length() + "," + vendorListWithUserSelection);
        return vendorListWithUserSelection;
    }

    @Keep
    @Nullable
    public JSONObject getVendorListUI(@NonNull String str) {
        if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return OTVendorListMode.IAB.equalsIgnoreCase(str) ? getVendorListUI() : this.f21408c.getVendorListWithUserSelection(OTVendorListMode.GENERAL);
        }
        JSONObject vendorListWithUserSelection = this.f21408c.getVendorListWithUserSelection(str);
        if (vendorListWithUserSelection.length() > 0) {
            return vendorListWithUserSelection;
        }
        JSONObject vendorListData = getVendorListData(str);
        return vendorListData == null ? new JSONObject() : vendorListData;
    }

    @Keep
    public int isBannerShown(@NonNull Context context) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        int i10 = sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
        OTLogger.a(4, "OneTrust", "Banner shown status : " + i10);
        return i10;
    }

    @Keep
    public boolean isOTUIPresent(@NonNull s sVar) {
        return c.k(sVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || c.k(sVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || c.k(sVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    @VisibleForTesting
    public void loadData(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull OTCallback oTCallback, boolean z10) {
        if (z10) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Starting OT SDK network call.");
            if (!c.y(str3)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", this.f21406a.getResources().getString(fd.f.warn_invalid_lang));
            }
            new g.e(this.f21406a).h(str, str2, str3, oTCallback, this.f21410e, this.f21411f, this);
        } else if (new d(this.f21406a, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false)) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            a(oTCallback);
        } else {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Server not reachable");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.f21406a.getResources().getString(fd.f.err_ott_callback_failure) + " as server was not reachable", ""));
        }
    }

    @Keep
    public void optIntoSaleOfData() {
        f fVar;
        Context context = this.f21406a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new h(this.f21406a).e(true, true)) {
            Context context2 = this.f21406a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    public void optOutOfSaleOfData() {
        f fVar;
        boolean z10;
        Context context = this.f21406a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new h(this.f21406a).e(false, true)) {
            Context context2 = this.f21406a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Deprecated
    @Keep
    public boolean overrideDataSubjectIdentifier(@NonNull String str) {
        boolean z10;
        if (str == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "overrideDataSubjectIdentifier: Pass a valid identifier!!");
            return false;
        }
        e eVar = new e(this.f21406a);
        if (eVar.s()) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "This method is now deprecated and replaced with renameProfile().");
            if (c.o(str)) {
                return switchUserProfile(str);
            }
            return eVar.e(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(str).build());
        } else if (str.isEmpty()) {
            Context context = this.f21406a;
            k kVar = new k(context);
            if (str.isEmpty()) {
                d dVar = new d(context, "OTT_DEFAULT_USER", false);
                String string = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
                if (c.o(string)) {
                    string = UUID.randomUUID().toString();
                    dVar.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                }
                str = string;
                OTLogger.a(4, "OTUtils", "Generated identifier = " + str);
                kVar.b(1);
            } else {
                kVar.b(2);
            }
            kVar.e(str);
            kVar.f();
            return true;
        } else {
            try {
                k kVar2 = new k(this.f21406a);
                kVar2.c(this.f21406a, str);
                kVar2.b(2);
                return true;
            } catch (JSONException e10) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "error in updating consent : " + e10.getMessage());
                return false;
            }
        }
    }

    public void reInitVendorArray() {
        this.f21408c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.f21407b = new l(this.f21406a);
        this.f21409d = new c0(this.f21406a);
        reInitVendorArray();
    }

    @Keep
    public void renameProfile(@NonNull OTRenameProfileParams oTRenameProfileParams, @NonNull OTCallback oTCallback) {
        if (new e(this.f21406a).e(oTRenameProfileParams)) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.f21406a.getResources().getString(fd.f.ott_profile_rename_profile_success), ""));
        } else {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.f21406a.getResources().getString(fd.f.ott_profile_rename_profile_error), ""));
        }
    }

    @Deprecated
    @Keep
    public void renameProfile(@NonNull String str, @NonNull String str2, @NonNull OTCallback oTCallback) {
        renameProfile(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(str).setNewProfileID(str2).build(), oTCallback);
    }

    @Keep
    public void resetUpdatedConsent() {
        OTLogger.a(4, "OTPublishersHeadlessSDK", "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0607, code lost:
        reInitiateLocalVariable();
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x026a  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02ab  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0374  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0386  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x039e A[Catch:{ JSONException -> 0x04cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x03a2 A[Catch:{ JSONException -> 0x04cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0626  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x0628  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x062b  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x0659  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b6  */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void saveConsent(@androidx.annotation.NonNull java.lang.String r24) {
        /*
            r23 = this;
            r1 = r23
            r2 = r24
            java.lang.String r3 = "ConsentLogging"
            android.content.Context r0 = r1.f21406a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r4.append(r5)
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r7 = 0
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r7)
            h.d r8 = new h.d
            r8.<init>(r0, r6, r7)
            android.content.SharedPreferences r8 = r8.a()
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.String r10 = r9.toString()
            java.lang.String r11 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r8 = r8.getString(r11, r10)
            boolean r8 = e.x.v(r8, r7)
            java.lang.String r10 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r13 = ""
            if (r8 == 0) goto L_0x004a
            java.lang.String r8 = r4.getString(r10, r13)
            h.f r15 = new h.f
            r15.<init>(r0, r4, r8)
            r0 = 1
            goto L_0x004c
        L_0x004a:
            r0 = 0
            r15 = 0
        L_0x004c:
            if (r0 == 0) goto L_0x004f
            r4 = r15
        L_0x004f:
            android.content.SharedPreferences$Editor r0 = r4.edit()
            java.lang.String r4 = "INTERACTION_TYPE"
            android.content.SharedPreferences$Editor r0 = r0.putString(r4, r2)
            r0.apply()
            r24.hashCode()
            int r0 = r24.hashCode()
            java.lang.String r4 = "UC Preference Center - Confirm"
            switch(r0) {
                case -1779112261: goto L_0x0107;
                case -1459438256: goto L_0x00fb;
                case -1400785255: goto L_0x00ef;
                case -1092776909: goto L_0x00e3;
                case -1012041507: goto L_0x00d8;
                case -839096495: goto L_0x00cd;
                case -558785747: goto L_0x00c2;
                case 472613775: goto L_0x00b7;
                case 912162759: goto L_0x00aa;
                case 1242892359: goto L_0x009d;
                case 1390713091: goto L_0x0090;
                case 1593196529: goto L_0x0083;
                case 1684183909: goto L_0x0076;
                case 1836301749: goto L_0x006b;
                default: goto L_0x0068;
            }
        L_0x0068:
            r0 = -1
            goto L_0x0112
        L_0x006b:
            boolean r0 = r2.equals(r4)
            if (r0 != 0) goto L_0x0072
            goto L_0x0068
        L_0x0072:
            r0 = 13
            goto L_0x0112
        L_0x0076:
            java.lang.String r0 = "SDKList - Confirm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x007f
            goto L_0x0068
        L_0x007f:
            r0 = 12
            goto L_0x0112
        L_0x0083:
            java.lang.String r0 = "Preference Center - Allow All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x008c
            goto L_0x0068
        L_0x008c:
            r0 = 11
            goto L_0x0112
        L_0x0090:
            java.lang.String r0 = "Banner - Allow All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0099
            goto L_0x0068
        L_0x0099:
            r0 = 10
            goto L_0x0112
        L_0x009d:
            java.lang.String r0 = "Preference Center - Confirm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x0068
        L_0x00a6:
            r0 = 9
            goto L_0x0112
        L_0x00aa:
            java.lang.String r0 = "Banner - Reject All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00b3
            goto L_0x0068
        L_0x00b3:
            r0 = 8
            goto L_0x0112
        L_0x00b7:
            java.lang.String r0 = "SDKList - Allow All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00c0
            goto L_0x0068
        L_0x00c0:
            r0 = 7
            goto L_0x0112
        L_0x00c2:
            java.lang.String r0 = "VendorList - Reject All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00cb
            goto L_0x0068
        L_0x00cb:
            r0 = 6
            goto L_0x0112
        L_0x00cd:
            java.lang.String r0 = "Banner - Close"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00d6
            goto L_0x0068
        L_0x00d6:
            r0 = 5
            goto L_0x0112
        L_0x00d8:
            java.lang.String r0 = "VendorList - Allow All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00e1
            goto L_0x0068
        L_0x00e1:
            r0 = 4
            goto L_0x0112
        L_0x00e3:
            java.lang.String r0 = "VendorList - Confirm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x0068
        L_0x00ed:
            r0 = 3
            goto L_0x0112
        L_0x00ef:
            java.lang.String r0 = "Preference Center - Reject All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00f9
            goto L_0x0068
        L_0x00f9:
            r0 = 2
            goto L_0x0112
        L_0x00fb:
            java.lang.String r0 = "Banner - Continue Without Accepting"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0105
            goto L_0x0068
        L_0x0105:
            r0 = 1
            goto L_0x0112
        L_0x0107:
            java.lang.String r0 = "SDKList - Reject All"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0111
            goto L_0x0068
        L_0x0111:
            r0 = 0
        L_0x0112:
            java.lang.String r8 = "OTConsentChanges"
            switch(r0) {
                case 0: goto L_0x05fd;
                case 1: goto L_0x05f2;
                case 2: goto L_0x05fd;
                case 3: goto L_0x0521;
                case 4: goto L_0x0510;
                case 5: goto L_0x05f2;
                case 6: goto L_0x05fd;
                case 7: goto L_0x0510;
                case 8: goto L_0x05fd;
                case 9: goto L_0x0521;
                case 10: goto L_0x0510;
                case 11: goto L_0x0510;
                case 12: goto L_0x0521;
                case 13: goto L_0x011c;
                default: goto L_0x0117;
            }
        L_0x0117:
            r18 = r4
            r14 = r8
            goto L_0x051d
        L_0x011c:
            e.c0 r15 = r1.f21409d
            h.d r0 = r15.f10987a
            org.json.JSONObject r12 = r15.f10990d
            org.json.JSONObject r14 = r15.f10992f
            org.json.JSONObject r7 = r15.f10991e
            e.x.r(r0, r12, r14, r7)
            android.content.Context r0 = r15.f10989c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            r12 = 0
            android.content.SharedPreferences r7 = r0.getSharedPreferences(r7, r12)
            h.d r14 = new h.d
            r14.<init>(r0, r6, r12)
            android.content.SharedPreferences r14 = r14.a()
            java.lang.String r9 = r9.toString()
            java.lang.String r9 = r14.getString(r11, r9)
            boolean r9 = e.x.v(r9, r12)
            if (r9 == 0) goto L_0x0161
            java.lang.String r9 = r7.getString(r10, r13)
            h.f r12 = new h.f
            r12.<init>(r0, r7, r9)
            r0 = 1
            goto L_0x0163
        L_0x0161:
            r0 = 0
            r12 = 0
        L_0x0163:
            if (r0 == 0) goto L_0x0166
            r7 = r12
        L_0x0166:
            java.lang.String r0 = "OTT_CULTURE_COMMON_DATA"
            java.lang.String r0 = r7.getString(r0, r13)
            boolean r7 = b.c.o(r0)
            java.lang.String r9 = "OneTrust"
            if (r7 != 0) goto L_0x0194
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x017a }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x017a }
            goto L_0x0199
        L_0x017a:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r12 = "error while returning common data, err: "
            r7.append(r12)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r9, r0)
        L_0x0194:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
        L_0x0199:
            e.b0 r12 = new e.b0
            android.content.Context r0 = r15.f10989c
            r12.<init>(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>()
            r18 = r4
            java.lang.String r4 = "ConsentIntegration"
            boolean r19 = r7.has(r4)
            java.lang.String r2 = "consentPayload"
            if (r19 == 0) goto L_0x026a
            org.json.JSONObject r4 = r7.optJSONObject(r4)
            if (r4 == 0) goto L_0x01cd
            java.lang.String r7 = "RequestInformation"
            java.lang.String r7 = r4.optString(r7)
            r19 = r7
            java.lang.String r7 = "ConsentApi"
            java.lang.String r4 = r4.optString(r7)
            r7 = r19
            goto L_0x01cf
        L_0x01cd:
            r4 = 0
            r7 = 0
        L_0x01cf:
            java.lang.String r1 = "identifier"
            r19 = r9
            android.content.Context r9 = r12.f10983a     // Catch:{ JSONException -> 0x0247 }
            r20 = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0243 }
            r8.<init>()     // Catch:{ JSONException -> 0x0243 }
            r8.append(r5)     // Catch:{ JSONException -> 0x0243 }
            r8.append(r6)     // Catch:{ JSONException -> 0x0243 }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x0243 }
            r21 = r15
            r15 = 0
            android.content.SharedPreferences r8 = r9.getSharedPreferences(r8, r15)     // Catch:{ JSONException -> 0x023f }
            h.d r15 = new h.d     // Catch:{ JSONException -> 0x023f }
            r22 = r3
            r3 = 0
            r15.<init>(r9, r6, r3)     // Catch:{ JSONException -> 0x023d }
            android.content.SharedPreferences r15 = r15.a()     // Catch:{ JSONException -> 0x023d }
            java.lang.Boolean r17 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x023d }
            java.lang.String r3 = r17.toString()     // Catch:{ JSONException -> 0x023d }
            java.lang.String r3 = r15.getString(r11, r3)     // Catch:{ JSONException -> 0x023d }
            r15 = 0
            boolean r3 = e.x.v(r3, r15)     // Catch:{ JSONException -> 0x023d }
            if (r3 == 0) goto L_0x0215
            java.lang.String r3 = r8.getString(r10, r13)     // Catch:{ JSONException -> 0x023d }
            h.f r15 = new h.f     // Catch:{ JSONException -> 0x023d }
            r15.<init>(r9, r8, r3)     // Catch:{ JSONException -> 0x023d }
            r3 = 1
            goto L_0x0217
        L_0x0215:
            r3 = 0
            r15 = 0
        L_0x0217:
            if (r3 == 0) goto L_0x021a
            r8 = r15
        L_0x021a:
            java.lang.String r3 = "OTT_DATA_SUBJECT_IDENTIFIER"
            java.lang.String r3 = r8.getString(r3, r13)     // Catch:{ JSONException -> 0x023d }
            if (r3 != 0) goto L_0x0223
            r3 = r13
        L_0x0223:
            r0.put(r1, r3)     // Catch:{ JSONException -> 0x023d }
            java.lang.String r1 = "purposes"
            org.json.JSONArray r3 = r12.a()     // Catch:{ JSONException -> 0x023d }
            r0.put(r1, r3)     // Catch:{ JSONException -> 0x023d }
            java.lang.String r1 = "requestInformation"
            r0.put(r1, r7)     // Catch:{ JSONException -> 0x023d }
            java.lang.String r1 = "consentApi"
            r14.put(r1, r4)     // Catch:{ JSONException -> 0x023d }
            r14.put(r2, r0)     // Catch:{ JSONException -> 0x023d }
            goto L_0x0272
        L_0x023d:
            r0 = move-exception
            goto L_0x024e
        L_0x023f:
            r0 = move-exception
            r22 = r3
            goto L_0x024e
        L_0x0243:
            r0 = move-exception
            r22 = r3
            goto L_0x024c
        L_0x0247:
            r0 = move-exception
            r22 = r3
            r20 = r8
        L_0x024c:
            r21 = r15
        L_0x024e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Error in creating UCP CL payload :"
            r1.append(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "UCPConsentLoggingData"
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r0)
            goto L_0x0272
        L_0x026a:
            r22 = r3
            r20 = r8
            r19 = r9
            r21 = r15
        L_0x0272:
            android.content.Context r0 = r12.f10983a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r3 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r3)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r7 = r7.toString()
            java.lang.String r4 = r4.getString(r11, r7)
            boolean r4 = e.x.v(r4, r3)
            if (r4 == 0) goto L_0x02d4
            java.lang.String r3 = r1.getString(r10, r13)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r4.append(r7)
            i.e r7 = new i.e
            r7.<init>(r0)
            java.lang.String r3 = r7.p(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r4)
            r1.edit()
            r3.edit()
        L_0x02d4:
            g.e r1 = new g.e     // Catch:{ JSONException -> 0x030f }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x030f }
            java.lang.String r0 = "https://cookies2-ds.dev.otdev.org/request/v1/"
            java.lang.String r3 = "consentApi"
            java.lang.String r3 = r14.getString(r3)     // Catch:{ JSONException -> 0x030f }
            org.json.JSONObject r4 = r14.getJSONObject(r2)     // Catch:{ JSONException -> 0x030f }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x030f }
            r7 = 2
            r1.f(r0, r3, r4, r7)     // Catch:{ JSONException -> 0x030f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x030f }
            r0.<init>()     // Catch:{ JSONException -> 0x030f }
            java.lang.String r1 = "ucp consent obj"
            r0.append(r1)     // Catch:{ JSONException -> 0x030f }
            org.json.JSONObject r1 = r14.getJSONObject(r2)     // Catch:{ JSONException -> 0x030f }
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x030f }
            r0.append(r1)     // Catch:{ JSONException -> 0x030f }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x030f }
            r1 = r22
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)     // Catch:{ JSONException -> 0x030d }
            goto L_0x032b
        L_0x030d:
            r0 = move-exception
            goto L_0x0312
        L_0x030f:
            r0 = move-exception
            r1 = r22
        L_0x0312:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error while logging consent for UCP."
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)
        L_0x032b:
            r1 = r21
            h.d r0 = r1.f10987a
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r2 = "OT_UCP_PURPOSE_RELATION_DATA"
            java.lang.String r3 = "{}"
            java.lang.String r0 = r0.getString(r2, r3)
            android.content.Context r2 = r1.f10989c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r4 = 0
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r3, r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r4)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r5 = r5.getString(r11, r6)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x0381
            java.lang.String r4 = r3.getString(r10, r13)
            h.f r5 = new h.f
            r5.<init>(r2, r3, r4)
            r16 = r5
            r2 = 1
            goto L_0x0384
        L_0x0381:
            r2 = 0
            r16 = 0
        L_0x0384:
            if (r2 == 0) goto L_0x0388
            r3 = r16
        L_0x0388:
            java.lang.String r2 = "OT_UCP_USER_CONSENT_STATUS"
            r4 = -1
            int r2 = r3.getInt(r2, r4)
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x04cf }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x04cf }
            org.json.JSONArray r0 = r4.names()     // Catch:{ JSONException -> 0x04cf }
            boolean r5 = b.a.c(r0)     // Catch:{ JSONException -> 0x04cf }
            if (r5 == 0) goto L_0x03a2
            r14 = r20
            goto L_0x04ed
        L_0x03a2:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x04cf }
            r5.<init>()     // Catch:{ JSONException -> 0x04cf }
            r6 = 0
            r7 = 0
        L_0x03a9:
            int r8 = r0.length()     // Catch:{ JSONException -> 0x04cf }
            if (r6 >= r8) goto L_0x03c3
            java.lang.String r8 = r0.getString(r6)     // Catch:{ JSONException -> 0x04cf }
            org.json.JSONObject r9 = r4.getJSONObject(r8)     // Catch:{ JSONException -> 0x04cf }
            boolean r8 = r12.f(r8, r9, r5)     // Catch:{ JSONException -> 0x04cf }
            if (r8 == 0) goto L_0x03c0
            if (r7 != 0) goto L_0x03c0
            r7 = r8
        L_0x03c0:
            int r6 = r6 + 1
            goto L_0x03a9
        L_0x03c3:
            if (r7 == 0) goto L_0x043b
            android.content.Context r0 = r12.f10983a     // Catch:{ JSONException -> 0x04cf }
            boolean r2 = b.a.d(r5)     // Catch:{ JSONException -> 0x04cf }
            if (r2 == 0) goto L_0x03d1
        L_0x03cd:
            r14 = r20
            goto L_0x04b5
        L_0x03d1:
            org.json.JSONArray r2 = r5.names()     // Catch:{ JSONException -> 0x04cf }
            if (r2 != 0) goto L_0x03d8
            goto L_0x03cd
        L_0x03d8:
            r6 = 0
        L_0x03d9:
            int r7 = r2.length()     // Catch:{ JSONException -> 0x0429 }
            if (r6 >= r7) goto L_0x03cd
            java.lang.String r7 = r2.getString(r6)     // Catch:{ JSONException -> 0x0429 }
            org.json.JSONObject r8 = r5.getJSONObject(r7)     // Catch:{ JSONException -> 0x0429 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0429 }
            r9.<init>()     // Catch:{ JSONException -> 0x0429 }
            java.lang.String r10 = "UCP: Sending "
            r9.append(r10)     // Catch:{ JSONException -> 0x0429 }
            r9.append(r7)     // Catch:{ JSONException -> 0x0429 }
            java.lang.String r10 = " broadcast, value = "
            r9.append(r10)     // Catch:{ JSONException -> 0x0429 }
            r9.append(r8)     // Catch:{ JSONException -> 0x0429 }
            java.lang.String r9 = r9.toString()     // Catch:{ JSONException -> 0x0429 }
            r14 = r20
            r10 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r14, r9)     // Catch:{ JSONException -> 0x0427 }
            android.content.Intent r9 = new android.content.Intent     // Catch:{ JSONException -> 0x0427 }
            r9.<init>(r7)     // Catch:{ JSONException -> 0x0427 }
            java.lang.String r7 = r8.toString()     // Catch:{ JSONException -> 0x0427 }
            java.lang.String r8 = "OT_UCP_EVENT_STATUS"
            r9.putExtra(r8, r7)     // Catch:{ JSONException -> 0x0427 }
            android.content.Context r7 = r0.getApplicationContext()     // Catch:{ JSONException -> 0x0427 }
            java.lang.String r7 = r7.getPackageName()     // Catch:{ JSONException -> 0x0427 }
            r9.setPackage(r7)     // Catch:{ JSONException -> 0x0427 }
            r0.sendBroadcast(r9)     // Catch:{ JSONException -> 0x0427 }
            int r6 = r6 + 1
            r20 = r14
            goto L_0x03d9
        L_0x0427:
            r0 = move-exception
            goto L_0x042c
        L_0x0429:
            r0 = move-exception
            r14 = r20
        L_0x042c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x04cd }
            r2.<init>()     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r5 = "UCP: Failed to broadcast UCP consent changes,"
            r2.append(r5)     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x04cd }
            goto L_0x04aa
        L_0x043b:
            r14 = r20
            r5 = 1
            if (r2 == r5) goto L_0x04b5
            android.content.Context r0 = r12.f10983a     // Catch:{ JSONException -> 0x04cd }
            boolean r2 = b.a.d(r4)     // Catch:{ JSONException -> 0x04cd }
            if (r2 == 0) goto L_0x0449
            goto L_0x04b5
        L_0x0449:
            org.json.JSONArray r2 = r4.names()     // Catch:{ JSONException -> 0x04cd }
            if (r2 != 0) goto L_0x0450
            goto L_0x04b5
        L_0x0450:
            r5 = 0
        L_0x0451:
            int r6 = r2.length()     // Catch:{ JSONException -> 0x049b }
            if (r5 >= r6) goto L_0x04b5
            java.lang.String r6 = r2.getString(r5)     // Catch:{ JSONException -> 0x049b }
            org.json.JSONObject r7 = r4.getJSONObject(r6)     // Catch:{ JSONException -> 0x049b }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x049b }
            r8.<init>()     // Catch:{ JSONException -> 0x049b }
            java.lang.String r9 = "UCP: Sending "
            r8.append(r9)     // Catch:{ JSONException -> 0x049b }
            r8.append(r6)     // Catch:{ JSONException -> 0x049b }
            java.lang.String r9 = " broadcast, value = "
            r8.append(r9)     // Catch:{ JSONException -> 0x049b }
            r8.append(r7)     // Catch:{ JSONException -> 0x049b }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x049b }
            r9 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r14, r8)     // Catch:{ JSONException -> 0x049b }
            android.content.Intent r8 = new android.content.Intent     // Catch:{ JSONException -> 0x049b }
            r8.<init>(r6)     // Catch:{ JSONException -> 0x049b }
            java.lang.String r6 = r7.toString()     // Catch:{ JSONException -> 0x049b }
            java.lang.String r7 = "OT_UCP_EVENT_STATUS"
            r8.putExtra(r7, r6)     // Catch:{ JSONException -> 0x049b }
            android.content.Context r6 = r0.getApplicationContext()     // Catch:{ JSONException -> 0x049b }
            java.lang.String r6 = r6.getPackageName()     // Catch:{ JSONException -> 0x049b }
            r8.setPackage(r6)     // Catch:{ JSONException -> 0x049b }
            r0.sendBroadcast(r8)     // Catch:{ JSONException -> 0x049b }
            int r5 = r5 + 1
            goto L_0x0451
        L_0x049b:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x04cd }
            r2.<init>()     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r5 = "UCP: Failed to broadcast UCP consent changes,"
            r2.append(r5)     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x04cd }
        L_0x04aa:
            r2.append(r0)     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r0 = r2.toString()     // Catch:{ JSONException -> 0x04cd }
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r14, r0)     // Catch:{ JSONException -> 0x04cd }
        L_0x04b5:
            h.d r0 = r12.f10984b     // Catch:{ JSONException -> 0x04cd }
            android.content.SharedPreferences r0 = r0.a()     // Catch:{ JSONException -> 0x04cd }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x04cd }
            java.lang.String r2 = "OT_UCP_PURPOSE_RELATION_DATA"
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x04cd }
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r4)     // Catch:{ JSONException -> 0x04cd }
            r0.apply()     // Catch:{ JSONException -> 0x04cd }
            goto L_0x04ed
        L_0x04cd:
            r0 = move-exception
            goto L_0x04d2
        L_0x04cf:
            r0 = move-exception
            r14 = r20
        L_0x04d2:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "failed to trigger broadcast for UC Purposes,"
            r2.append(r4)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = r19
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r2, r0)
        L_0x04ed:
            org.json.JSONObject r0 = r1.f10990d
            r1.r(r0)
            org.json.JSONObject r0 = r1.f10992f
            r1.r(r0)
            org.json.JSONObject r0 = r1.f10991e
            r1.r(r0)
            android.content.SharedPreferences$Editor r0 = r3.edit()
            java.lang.String r1 = "OT_UCP_USER_CONSENT_STATUS"
            r2 = 1
            android.content.SharedPreferences$Editor r0 = r0.putInt(r1, r2)
            r0.apply()
            r23.reInitiateLocalVariable()
            r1 = r23
            goto L_0x051d
        L_0x0510:
            r18 = r4
            r14 = r8
            r2 = 1
            e.l r0 = r1.f21407b
            r3 = 0
            r0.r(r2, r3)
            r23.reInitiateLocalVariable()
        L_0x051d:
            r2 = 0
            r3 = 1
            goto L_0x060a
        L_0x0521:
            r18 = r4
            r14 = r8
            r3 = 0
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r0 = r1.f21408c
            android.content.Context r2 = r1.f21406a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            android.content.SharedPreferences r4 = r2.getSharedPreferences(r4, r3)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            android.content.SharedPreferences r7 = r2.getSharedPreferences(r7, r3)
            java.lang.String r8 = r9.toString()
            java.lang.String r7 = r7.getString(r11, r8)
            boolean r7 = e.x.v(r7, r3)
            if (r7 == 0) goto L_0x0568
            java.lang.String r3 = r4.getString(r10, r13)
            h.f r7 = new h.f
            r7.<init>(r2, r4, r3)
            r2 = 1
            goto L_0x056a
        L_0x0568:
            r2 = 0
            r7 = 0
        L_0x056a:
            if (r2 == 0) goto L_0x056d
            r4 = r7
        L_0x056d:
            java.lang.String r2 = "iab"
            org.json.JSONObject r3 = r1.getVendorListUI(r2)
            java.lang.String r7 = "google"
            org.json.JSONObject r8 = r1.getVendorListUI(r7)
            r0.saveVendorConsentStatus(r4, r3, r8)
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r0 = r1.f21408c
            org.json.JSONObject r2 = r1.getVendorListData(r2)
            org.json.JSONObject r3 = r1.getVendorListData(r7)
            java.lang.String r4 = "general"
            org.json.JSONObject r4 = r1.getVendorListData(r4)
            r0.clearValues(r2, r3, r4)
            e.l r0 = r1.f21407b
            r2 = 0
            r0.g(r2, r2)
            android.content.Context r0 = r1.f21406a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r2)
            java.lang.String r5 = r9.toString()
            java.lang.String r4 = r4.getString(r11, r5)
            boolean r4 = e.x.v(r4, r2)
            if (r4 == 0) goto L_0x05d8
            java.lang.String r2 = r3.getString(r10, r13)
            h.f r12 = new h.f
            r12.<init>(r0, r3, r2)
            r16 = r12
            r12 = 1
            goto L_0x05db
        L_0x05d8:
            r12 = 0
            r16 = 0
        L_0x05db:
            if (r12 == 0) goto L_0x05df
            r3 = r16
        L_0x05df:
            android.content.SharedPreferences$Editor r0 = r3.edit()
            java.lang.String r2 = "OTT_USER_CONSENT_STATUS"
            r3 = 1
            android.content.SharedPreferences$Editor r0 = r0.putInt(r2, r3)
            r0.apply()
            r23.reInitiateLocalVariable()
            r2 = 0
            goto L_0x060a
        L_0x05f2:
            r18 = r4
            r14 = r8
            r3 = 1
            e.l r0 = r1.f21407b
            r2 = 0
            r0.r(r2, r3)
            goto L_0x0607
        L_0x05fd:
            r18 = r4
            r14 = r8
            r2 = 0
            r3 = 1
            e.l r0 = r1.f21407b
            r0.r(r2, r2)
        L_0x0607:
            r23.reInitiateLocalVariable()
        L_0x060a:
            android.content.Context r0 = r1.f21406a
            java.lang.String r4 = "Banner - Back"
            r5 = r24
            boolean r4 = r4.equalsIgnoreCase(r5)
            if (r4 != 0) goto L_0x0628
            java.lang.String r4 = "Preference Center - Close"
            boolean r4 = r4.equalsIgnoreCase(r5)
            if (r4 != 0) goto L_0x0628
            r4 = r18
            boolean r4 = r4.equalsIgnoreCase(r5)
            if (r4 != 0) goto L_0x0628
            r7 = 1
            goto L_0x0629
        L_0x0628:
            r7 = 0
        L_0x0629:
            if (r7 == 0) goto L_0x0659
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Sending OTConsentUpdated action broadcast. Interaction type = "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r3 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r14, r2)
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            java.lang.String r3 = "OTConsentUpdated"
            r2.setAction(r3)
            android.content.Context r3 = r0.getApplicationContext()
            java.lang.String r3 = r3.getPackageName()
            r2.setPackage(r3)
            r0.sendBroadcast(r2)
            goto L_0x066e
        L_0x0659:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Not sending OTConsentUpdated broadcast. Interaction type = "
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r14, r0)
        L_0x066e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.saveConsent(java.lang.String):void");
    }

    @Keep
    public void setEnvironment(@NonNull String str) {
        this.f21410e = str;
    }

    @Keep
    public void setFetchDataURL(@NonNull String str) {
        this.f21411f = str;
    }

    @VisibleForTesting
    public boolean setMultiProfileConfig(@Nullable OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback, @NonNull e eVar) {
        String a10 = eVar.a(oTSdkParams);
        if (eVar.t(a10)) {
            Context context = this.f21406a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (sharedPreferences.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
                int q10 = eVar.q();
                int i10 = sharedPreferences.getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
                if (q10 >= i10) {
                    OTLogger.a(5, "MultiprofileConsent", "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
                    OTLogger.a(3, "MultiprofileConsent", "multiProfileCount = " + q10 + ", multiProfileLimit = " + i10);
                    oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.f21406a.getResources().getString(fd.f.err_ott_empty_parameters), ""));
                    return false;
                }
                OTLogger.a(3, "MultiprofileConsent", "setMultiProfileConfig: profile created and set to " + a10);
                eVar.u(eVar.a(oTSdkParams));
                return true;
            }
            String l10 = eVar.l();
            OTLogger.a(4, "MultiprofileConsent", "Multi Profile Consent is disabled.");
            if (l10 != null && !c.o(l10)) {
                try {
                    eVar.g(l10);
                    OTLogger.a(4, "MultiprofileConsent", "Deleting the current profile : " + l10);
                } catch (JSONException e10) {
                    OTLogger.a(6, "MultiprofileConsent", "Error on profile delete : " + l10 + " , error = " + e10.getMessage());
                }
                eVar.v("");
            }
            eVar.u(eVar.a(oTSdkParams));
            return true;
        }
        eVar.u(eVar.a(oTSdkParams));
        OTLogger.a(3, "MultiprofileConsent", "Downloading the data for dsid = " + eVar.l());
        return true;
    }

    @Keep
    public boolean setOTCache(@NonNull OTCache oTCache) {
        return new w().a(this.f21406a, this, oTCache);
    }

    @Keep
    public void setOTOfflineData(@NonNull JSONObject jSONObject) {
        boolean z10;
        f fVar;
        f fVar2 = null;
        boolean z11 = true;
        try {
            new g.j().a(this.f21406a, this, jSONObject);
            Context context = this.f21406a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z10 = true;
            } else {
                fVar = null;
                z10 = false;
            }
            if (z10) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", true).apply();
        } catch (JSONException unused) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on setting offline data.");
            OTLogger.a(3, "OTPublishersHeadlessSDK", "Setting OfflineDataSetFlag to false.");
            Context context2 = this.f21406a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar2 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z11 = false;
            }
            if (z11) {
                sharedPreferences2 = fVar2;
            }
            sharedPreferences2.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", false).apply();
        }
    }

    @Keep
    public boolean setOTUXParams(@NonNull OTUXParams oTUXParams) {
        return new y().a(this.f21406a, oTUXParams);
    }

    @Keep
    public void setupUI(@NonNull androidx.appcompat.app.d dVar, int i10) {
        callSetupUI(dVar, i10, (OTConfiguration) null);
    }

    @Keep
    public void setupUI(@NonNull s sVar, int i10) {
        callSetupUI(sVar, i10, (OTConfiguration) null);
    }

    @Keep
    public void setupUI(@NonNull s sVar, int i10, @NonNull OTConfiguration oTConfiguration) {
        callSetupUI(sVar, i10, oTConfiguration);
    }

    @Keep
    public boolean shouldShowBanner() {
        return showBannerReason() > -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049 A[Catch:{ Exception -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006e A[Catch:{ JSONException -> 0x007f }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006f A[Catch:{ JSONException -> 0x007f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int showBannerReason() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            r2 = 6
            r3 = -1
            android.content.Context r4 = r7.f21406a     // Catch:{ JSONException -> 0x007f }
            h.d r5 = new h.d     // Catch:{ JSONException -> 0x007f }
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r5.<init>(r4, r6)     // Catch:{ JSONException -> 0x007f }
            android.content.SharedPreferences r4 = r5.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r5 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r4 = r4.getString(r5, r0)     // Catch:{ Exception -> 0x004e }
            boolean r5 = b.c.o(r4)     // Catch:{ Exception -> 0x004e }
            if (r5 != 0) goto L_0x003e
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0025 }
            r5.<init>(r4)     // Catch:{ JSONException -> 0x0025 }
            goto L_0x0043
        L_0x0025:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004e }
            r5.<init>()     // Catch:{ Exception -> 0x004e }
            java.lang.String r6 = "error while returning culture domain data, err: "
            r5.append(r6)     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = r4.getMessage()     // Catch:{ Exception -> 0x004e }
            r5.append(r4)     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = r5.toString()     // Catch:{ Exception -> 0x004e }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r4)     // Catch:{ Exception -> 0x004e }
        L_0x003e:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x004e }
            r5.<init>()     // Catch:{ Exception -> 0x004e }
        L_0x0043:
            int r4 = r5.length()     // Catch:{ Exception -> 0x004e }
            if (r4 <= 0) goto L_0x0068
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x004e }
            goto L_0x0068
        L_0x004e:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x007f }
            r5.<init>()     // Catch:{ JSONException -> 0x007f }
            java.lang.String r6 = "empty data as SDK not yet initialized "
            r5.append(r6)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r4 = r4.getMessage()     // Catch:{ JSONException -> 0x007f }
            r5.append(r4)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r4 = r5.toString()     // Catch:{ JSONException -> 0x007f }
            r5 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r1, r4)     // Catch:{ JSONException -> 0x007f }
        L_0x0068:
            boolean r0 = b.c.o(r0)     // Catch:{ JSONException -> 0x007f }
            if (r0 == 0) goto L_0x006f
            return r3
        L_0x006f:
            f.d r0 = new f.d     // Catch:{ JSONException -> 0x007f }
            android.content.Context r1 = r7.f21406a     // Catch:{ JSONException -> 0x007f }
            r0.<init>(r1)     // Catch:{ JSONException -> 0x007f }
            org.json.JSONObject r1 = r7.getBannerData()     // Catch:{ JSONException -> 0x007f }
            int r3 = r0.d(r1)     // Catch:{ JSONException -> 0x007f }
            goto L_0x009a
        L_0x007f:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Error while computing show banner status,returning default value as false: "
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "OTPublishersHeadlessSDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)
        L_0x009a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showBannerReason():int");
    }

    @Keep
    public void showBannerUI(@NonNull androidx.appcompat.app.d dVar) {
        a(dVar, (OTConfiguration) null);
    }

    @Keep
    public void showBannerUI(@NonNull s sVar) {
        a(sVar, (OTConfiguration) null);
    }

    public void showBannerUI(@NonNull s sVar, @NonNull OTConfiguration oTConfiguration) {
        a(sVar, oTConfiguration);
    }

    @Keep
    public void showConsentPurposesUI(@NonNull s sVar) {
        callShowConsentPreferencesUI(sVar, (OTConfiguration) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049 A[Catch:{ Exception -> 0x004e }] */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void showConsentUI(@androidx.annotation.NonNull androidx.fragment.app.s r8, int r9, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r10, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTConsentUICallback r11) {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            android.content.Context r2 = r7.f21406a
            h.d r3 = new h.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            r4 = 6
            android.content.SharedPreferences r3 = r3.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r5 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r5, r0)     // Catch:{ Exception -> 0x004e }
            boolean r5 = b.c.o(r3)     // Catch:{ Exception -> 0x004e }
            if (r5 != 0) goto L_0x003e
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0025 }
            r5.<init>(r3)     // Catch:{ JSONException -> 0x0025 }
            goto L_0x0043
        L_0x0025:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004e }
            r5.<init>()     // Catch:{ Exception -> 0x004e }
            java.lang.String r6 = "error while returning culture domain data, err: "
            r5.append(r6)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r3.getMessage()     // Catch:{ Exception -> 0x004e }
            r5.append(r3)     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x004e }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r3)     // Catch:{ Exception -> 0x004e }
        L_0x003e:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x004e }
            r5.<init>()     // Catch:{ Exception -> 0x004e }
        L_0x0043:
            int r3 = r5.length()     // Catch:{ Exception -> 0x004e }
            if (r3 <= 0) goto L_0x0067
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x004e }
            goto L_0x0067
        L_0x004e:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "empty data as SDK not yet initialized "
            r5.append(r6)
            java.lang.String r3 = r3.getMessage()
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r3)
        L_0x0067:
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0100
            if (r9 != 0) goto L_0x0100
            r9 = 0
            r.b0 r0 = new r.b0     // Catch:{ JSONException -> 0x007a }
            r0.<init>(r8)     // Catch:{ JSONException -> 0x007a }
            r.s r9 = r0.a()     // Catch:{ JSONException -> 0x007a }
            goto L_0x0093
        L_0x007a:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Error in getting age gate data :"
            r3.append(r5)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r0)
        L_0x0093:
            java.lang.String r0 = "OT_AGE_GATE"
            boolean r3 = b.c.k(r8, r0)
            if (r3 == 0) goto L_0x009c
            goto L_0x0105
        L_0x009c:
            if (r9 == 0) goto L_0x00fa
            java.lang.String r3 = r9.f14081a
            boolean r3 = b.c.o(r3)
            if (r3 != 0) goto L_0x00fa
            java.lang.String r9 = r9.f14081a
            java.lang.String r3 = "true"
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L_0x00fa
            u.c r9 = new u.c
            r9.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "FRAGMENT_TAG"
            r3.putString(r4, r0)
            r9.Y = r10
            r9.f15107f0 = r11
            r9.setArguments(r3)
            androidx.fragment.app.FragmentManager r10 = r8.getSupportFragmentManager()     // Catch:{ IllegalStateException -> 0x00ce }
            r9.show((androidx.fragment.app.FragmentManager) r10, (java.lang.String) r0)     // Catch:{ IllegalStateException -> 0x00ce }
            goto L_0x00f3
        L_0x00ce:
            r10 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Activity in illegal state to add a AG fragment "
            r11.append(r0)
            java.lang.String r10 = r10.toString()
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r10)
            androidx.lifecycle.m r10 = r8.getLifecycle()
            com.onetrust.otpublishers.headless.UI.Helper.RenderAgeGateFragment$1 r11 = new com.onetrust.otpublishers.headless.UI.Helper.RenderAgeGateFragment$1
            r11.<init>(r9, r8)
            r10.a(r11)
        L_0x00f3:
            r8 = 4
            java.lang.String r9 = "Showing Age-Gate Consent UI"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r1, r9)
            goto L_0x0105
        L_0x00fa:
            java.lang.String r8 = "To display an Age Gate Prompt, you need to enable Age Gate Prompt from Admin UI and republish the SDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r8)
            goto L_0x0105
        L_0x0100:
            java.lang.String r8 = "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r1, r8)
        L_0x0105:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showConsentUI(androidx.fragment.app.s, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration, com.onetrust.otpublishers.headless.Public.OTConsentUICallback):void");
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull androidx.appcompat.app.d dVar) {
        b(dVar, (OTConfiguration) null);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull s sVar) {
        b(sVar, (OTConfiguration) null);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull s sVar, @NonNull OTConfiguration oTConfiguration) {
        b(sVar, oTConfiguration);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable OTSdkParams oTSdkParams, boolean z10, @NonNull OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, z10, oTCallback);
    }

    @Keep
    public void switchUserProfile(@NonNull String str, @NonNull OTCallback oTCallback) {
        e eVar = new e(this.f21406a);
        Context context = this.f21406a;
        if (eVar.n(str, this, oTCallback, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f21410e, this.f21411f)) {
            reInitiateLocalVariable();
        }
    }

    @Deprecated
    @Keep
    public boolean switchUserProfile(@NonNull String str) {
        boolean n10 = new e(this.f21406a).n(str, this, (OTCallback) null, false, this.f21410e, this.f21411f);
        if (n10) {
            reInitiateLocalVariable();
        }
        return n10;
    }

    public void updateAllSDKConsentStatus(@NonNull JSONArray jSONArray, boolean z10) {
        z zVar = this.f21407b.f11017g;
        String string = zVar.f11037a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!c.o(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    String obj = jSONArray.get(i10).toString();
                    if (jSONObject.has(obj) && 2 != jSONObject.getInt(obj)) {
                        zVar.f11039c.put(obj, z10 ? 1 : 0);
                    }
                }
                OTLogger.a(4, "SdkListHelper", "Updated All SDK status for  - " + zVar.f11039c);
            } catch (JSONException e10) {
                OTLogger.a(6, "SdkListHelper", "Error while updating all sdk status " + e10.getMessage());
            }
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z10) {
        this.f21408c.updateAllVendorsConsentLocal(str, z10);
        this.f21408c.updateVendorObjectLocalState(str);
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z10) {
        this.f21408c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z10);
    }

    @Keep
    public void updatePurposeConsent(@NonNull String str, boolean z10) {
        if (this.f21407b.s(str, z10)) {
            try {
                this.f21407b.d(OTVendorListMode.GENERAL, str, z10, this.f21408c, this);
            } catch (JSONException unused) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on updating general vendor status.");
            }
        }
    }

    @Keep
    public void updatePurposeLegitInterest(@NonNull String str, boolean z10) {
        if (c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to update Purpose LegitInterest method.");
        } else if (str.startsWith("IABV2") || str.startsWith("IAB2V2")) {
            l lVar = this.f21407b;
            try {
                if (new JSONObject(lVar.f11014d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(t.r(str))) {
                    lVar.f11013c.put(str, z10 ? 1 : 0);
                    OTLogger.a(4, "CustomGroupDetails", "Legitimate Interest value updated for Purpose " + str + " with value : " + z10);
                    return;
                }
                OTLogger.a(5, "CustomGroupDetails", "Legitimate Interest value not updated for Purpose " + str);
            } catch (Exception e10) {
                OTLogger.a(6, "CustomGroupDetails", "error in updating purpose legitimate interest status. err = " + e10.getMessage());
            }
        } else {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid ID " + str + " passed to update Purpose LegitInterest");
        }
    }

    public void updateSDKConsentStatus(@NonNull String str, boolean z10) {
        this.f21407b.f11017g.h(str, z10);
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
        if (c.o(str3) || c.o(str2) || c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Custom Preference Options");
        } else if (getUCPurposeConsent(str3) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
        } else {
            this.f21409d.g(str2, str.trim() + str3.trim() + str2.trim(), z10, str);
        }
    }

    @Keep
    public void updateVendorConsent(@NonNull String str, @NonNull String str2, boolean z10) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (c.o(str2)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
        } else if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return;
        } else {
            if (c.o(str2)) {
                OTLogger.a(5, "GeneralVendors", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            b bVar = new b(new d(this.f21406a, "OTT_DEFAULT_USER"));
            if (!bVar.c() || !bVar.d()) {
                OTLogger.a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
                return;
            }
        }
        this.f21408c.updateVendorConsentStatus(str, str2, z10);
    }

    @Keep
    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z10) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z10);
        }
    }

    @Keep
    public void writeLogsToFile(boolean z10, boolean z11) {
        if (z10) {
            OTLogger.open(this.f21406a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, PlaybackException.CUSTOM_ERROR_CODE_BASE);
        } else if (z11 && !z10) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Write To File Should be Enabled!");
        }
        OTLogger.f21349g = z10;
        OTLogger.f21350h = z11;
    }

    @Keep
    @Nullable
    public JSONObject getVendorDetails(@NonNull String str, @NonNull String str2) {
        try {
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                JSONObject vendorDetails = getVendorDetails(Integer.parseInt(str2));
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + vendorDetails);
                return vendorDetails;
            } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                JSONObject vendorListWithUserSelectionWithoutFallback = this.f21408c.getVendorListWithUserSelectionWithoutFallback(str);
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = getVendorListData(str);
                }
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = new JSONObject();
                }
                JSONObject vendorsListObject = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, str2);
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + vendorsListObject);
                return vendorsListObject;
            } else {
                JSONObject vendorListWithUserSelectionWithoutFallback2 = this.f21408c.getVendorListWithUserSelectionWithoutFallback(str);
                if (vendorListWithUserSelectionWithoutFallback2 == null) {
                    vendorListWithUserSelectionWithoutFallback2 = getVendorListData(str);
                }
                if (vendorListWithUserSelectionWithoutFallback2 == null) {
                    vendorListWithUserSelectionWithoutFallback2 = new JSONObject();
                }
                JSONObject vendorsListObject2 = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback2, str2);
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + vendorsListObject2);
                return vendorsListObject2;
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e10.getMessage());
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v5, types: [int] */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void updatePurposeConsent(@androidx.annotation.NonNull java.lang.String r10, boolean r11, boolean r12) {
        /*
            r9 = this;
            if (r12 == 0) goto L_0x00a7
            e.l r0 = r9.f21407b
            com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils r4 = r9.f21408c
            boolean r12 = r0.s(r10, r11)
            if (r12 == 0) goto L_0x00aa
            java.lang.String r12 = r0.f11016f
            boolean r12 = b.c.o(r12)
            java.lang.String r6 = "CustomGroupDetails"
            r7 = 6
            if (r12 == 0) goto L_0x0023
            java.lang.String r12 = r0.a()     // Catch:{ JSONException -> 0x001e }
            r0.f11016f = r12     // Catch:{ JSONException -> 0x001e }
            goto L_0x0023
        L_0x001e:
            java.lang.String r12 = "Error on creating valid consent able parent child map."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r12)
        L_0x0023:
            java.lang.String r12 = r0.f11016f
            boolean r1 = b.c.o(r12)
            if (r1 != 0) goto L_0x0098
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007f }
            r1.<init>(r12)     // Catch:{ JSONException -> 0x007f }
            boolean r12 = r1.has(r10)     // Catch:{ JSONException -> 0x007f }
            r2 = 0
            if (r12 == 0) goto L_0x004f
            org.json.JSONArray r12 = r1.getJSONArray(r10)     // Catch:{ JSONException -> 0x007f }
        L_0x003b:
            int r1 = r12.length()     // Catch:{ JSONException -> 0x007f }
            if (r2 >= r1) goto L_0x0098
            java.lang.Object r1 = r12.get(r2)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x007f }
            r0.s(r1, r11)     // Catch:{ JSONException -> 0x007f }
            int r2 = r2 + 1
            goto L_0x003b
        L_0x004f:
            java.lang.String r12 = r0.b(r10)     // Catch:{ JSONException -> 0x007f }
            if (r12 == 0) goto L_0x0098
            boolean r3 = b.c.o(r12)     // Catch:{ JSONException -> 0x007f }
            if (r3 == 0) goto L_0x005c
            goto L_0x0098
        L_0x005c:
            org.json.JSONArray r1 = r1.getJSONArray(r12)     // Catch:{ JSONException -> 0x007f }
            r3 = 0
        L_0x0061:
            int r5 = r1.length()     // Catch:{ JSONException -> 0x007f }
            r8 = 1
            if (r3 >= r5) goto L_0x007a
            java.lang.Object r5 = r1.get(r3)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x007f }
            int r5 = r0.p(r5)     // Catch:{ JSONException -> 0x007f }
            if (r5 == r8) goto L_0x0077
            goto L_0x007b
        L_0x0077:
            int r3 = r3 + 1
            goto L_0x0061
        L_0x007a:
            r2 = 1
        L_0x007b:
            r0.s(r12, r2)     // Catch:{ JSONException -> 0x007f }
            goto L_0x0098
        L_0x007f:
            r12 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error on getting parent child JSON. Error message = "
            r1.append(r2)
            java.lang.String r12 = r12.getMessage()
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r12)
        L_0x0098:
            java.lang.String r1 = "general"
            r2 = r10
            r3 = r11
            r5 = r9
            r0.d(r1, r2, r3, r4, r5)     // Catch:{ JSONException -> 0x00a1 }
            goto L_0x00aa
        L_0x00a1:
            java.lang.String r10 = "Error on updating general vendor status."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r10)
            goto L_0x00aa
        L_0x00a7:
            r9.updatePurposeConsent(r10, r11)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.updatePurposeConsent(java.lang.String, boolean, boolean):void");
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2) {
        if (!c.o(str2) && !c.o(str)) {
            return this.f21409d.a(str, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

    @Deprecated
    @Keep
    public void updateVendorLegitInterest(@NonNull String str, boolean z10) {
        if (c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (getDomainGroupData().isNull("LegIntSettings")) {
                return;
            }
            if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                this.f21408c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z10);
                return;
            }
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
        } catch (Exception e10) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error while checking LI feature toggle" + e10.getMessage());
        }
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (!c.o(str3) && !c.o(str2) && !c.o(str)) {
            return this.f21409d.b(str, str3, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, boolean z10) {
        if (c.o(str2) || c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Topics");
        } else if (getUCPurposeConsent(str2) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
        } else {
            this.f21409d.t(str.trim() + str2.trim(), str, z10);
        }
    }

    @Deprecated
    @Keep
    public boolean deleteProfile(@Nullable String str) {
        if (str == null || c.o(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean h10 = new e(this.f21406a).h(str, this, (OTCallback) null, false, this.f21410e, this.f21411f);
        reInitiateLocalVariable();
        return h10;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, boolean z10) {
        if (c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Purposes");
        } else {
            this.f21409d.h(str, z10);
        }
    }

    @Keep
    @Nullable
    public JSONObject getVendorListData(@NonNull String str) {
        d dVar = new d(this.f21406a, "OTT_DEFAULT_USER");
        b bVar = new b(dVar);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            JSONObject a10 = bVar.a();
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Saved General Vendors : " + a10);
            return a10;
        } else if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return getVendorListData();
        } else {
            try {
                String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", (String) null);
                if (!c.o(string)) {
                    return new JSONObject(string);
                }
                return null;
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e10.getMessage());
                return null;
            }
        }
    }

    @Deprecated
    @Keep
    public void updateVendorConsent(@NonNull String str, boolean z10) {
        if (c.o(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.f21408c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0089 A[Catch:{ Exception -> 0x008e }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTCallback r13) {
        /*
            r12 = this;
            java.lang.String r0 = "OneTrust"
            i.e r1 = new i.e
            android.content.Context r2 = r12.f21406a
            r1.<init>(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "com.onetrust.otpublishers.headless.preference"
            r3.append(r4)
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r6 = 0
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r3, r6)
            h.d r7 = new h.d
            r7.<init>(r2, r5, r6)
            android.content.SharedPreferences r7 = r7.a()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r7 = r7.getString(r9, r8)
            boolean r7 = e.x.v(r7, r6)
            r8 = 1
            java.lang.String r10 = ""
            if (r7 == 0) goto L_0x004c
            java.lang.String r7 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r7 = r3.getString(r7, r10)
            h.f r11 = new h.f
            r11.<init>(r2, r3, r7)
            r2 = 1
            goto L_0x004e
        L_0x004c:
            r11 = 0
            r2 = 0
        L_0x004e:
            if (r2 == 0) goto L_0x0051
            r3 = r11
        L_0x0051:
            r2 = 3
            java.lang.String r7 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r7, r10)     // Catch:{ Exception -> 0x008e }
            boolean r7 = b.c.o(r3)     // Catch:{ Exception -> 0x008e }
            if (r7 != 0) goto L_0x007e
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0064 }
            r7.<init>(r3)     // Catch:{ JSONException -> 0x0064 }
            goto L_0x0083
        L_0x0064:
            r3 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008e }
            r7.<init>()     // Catch:{ Exception -> 0x008e }
            java.lang.String r11 = "error while returning culture domain data, err: "
            r7.append(r11)     // Catch:{ Exception -> 0x008e }
            java.lang.String r3 = r3.getMessage()     // Catch:{ Exception -> 0x008e }
            r7.append(r3)     // Catch:{ Exception -> 0x008e }
            java.lang.String r3 = r7.toString()     // Catch:{ Exception -> 0x008e }
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r0, r3)     // Catch:{ Exception -> 0x008e }
        L_0x007e:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x008e }
            r7.<init>()     // Catch:{ Exception -> 0x008e }
        L_0x0083:
            int r3 = r7.length()     // Catch:{ Exception -> 0x008e }
            if (r3 <= 0) goto L_0x00a7
            java.lang.String r0 = r7.toString()     // Catch:{ Exception -> 0x008e }
            goto L_0x00a8
        L_0x008e:
            r3 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r11 = "empty data as SDK not yet initialized "
            r7.append(r11)
            java.lang.String r3 = r3.getMessage()
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r3)
        L_0x00a7:
            r0 = r10
        L_0x00a8:
            boolean r0 = b.c.o(r0)
            java.lang.String r3 = "MultiprofileConsent"
            if (r0 == 0) goto L_0x00d2
            r0 = 5
            java.lang.String r2 = "Domain data not exist."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r3, r2)
            if (r13 == 0) goto L_0x0179
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r0 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            android.content.Context r1 = r1.f11627c
            android.content.res.Resources r1 = r1.getResources()
            int r2 = fd.f.ott_profile_sdk_not_initialized
            java.lang.String r1 = r1.getString(r2)
            r2 = 11
            java.lang.String r3 = "OTError"
            r0.<init>(r3, r2, r1, r10)
            r13.onFailure(r0)
            goto L_0x0179
        L_0x00d2:
            java.lang.String r0 = r1.l()
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L_0x00e0
            java.lang.String r0 = r1.o()
        L_0x00e0:
            int r7 = r1.u(r0)
            if (r7 < 0) goto L_0x011e
            boolean r7 = r1.s()
            if (r7 != 0) goto L_0x011e
            java.lang.String r7 = "multiProfileEnabled"
            java.lang.String r10 = "setOfflineDataForProfile flow ,calling enableMultiProfile."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r7, r10)
            android.content.Context r10 = r1.f11627c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r4)
            r11.append(r5)
            java.lang.String r4 = r11.toString()
            android.content.SharedPreferences r4 = r10.getSharedPreferences(r4, r6)
            java.lang.String r6 = "enableMultiProfile called."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r7, r6)
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.String r6 = r6.toString()
            android.content.SharedPreferences$Editor r4 = r4.putString(r9, r6)
            r4.apply()
        L_0x011e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "Setting offline data for the user : : "
            r4.append(r6)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r4)
            android.content.Context r4 = r1.f11627c
            h.d r6 = new h.d
            r6.<init>(r4, r5)
            android.content.SharedPreferences r4 = r6.a()
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.String r5 = "OTT_DATA_SUBJECT_IDENTIFIER"
            android.content.SharedPreferences$Editor r4 = r4.putString(r5, r0)
            r4.apply()
            android.content.SharedPreferences r4 = r6.a()
            android.content.SharedPreferences$Editor r4 = r4.edit()
            r5 = 2
            java.lang.String r6 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE"
            android.content.SharedPreferences$Editor r4 = r4.putInt(r6, r5)
            r4.apply()
            java.lang.String r4 = "Switch profile without data download."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r4)
            r1.b(r0, r12)
            if (r13 == 0) goto L_0x0178
            h.d r0 = r1.f11625a
            java.lang.String r0 = e.x.f(r0)
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r1 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            java.lang.String r2 = "OTSuccess"
            java.lang.String r3 = "Offline OT data set  successful."
            r1.<init>(r2, r8, r3, r0)
            r13.onSuccess(r1)
        L_0x0178:
            r6 = 1
        L_0x0179:
            if (r6 == 0) goto L_0x017e
            r12.reInitiateLocalVariable()
        L_0x017e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.a(com.onetrust.otpublishers.headless.Public.OTCallback):void");
    }

    @Keep
    public void addEventListener(@NonNull OTEventListener oTEventListener) {
        a aVar = this.f21412g;
        aVar.getClass();
        OTLogger.a(3, "EventListenerSetter", "clear OTEventListener.");
        aVar.f10788a.clear();
        a aVar2 = this.f21412g;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a(3, "EventListenerSetter", "OtEventListener set with null called.");
            return;
        }
        OTLogger.a(3, "EventListenerSetter", "Add OtEventListener, value = " + oTEventListener);
        aVar2.f10788a.add(oTEventListener);
    }

    public final void a(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable OTSdkParams oTSdkParams, boolean z10, @NonNull OTCallback oTCallback) {
        boolean z11;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        String str4;
        String str5;
        String str6;
        OTSdkParams oTSdkParams2;
        boolean z12;
        boolean z13;
        String str7;
        String str8;
        f fVar;
        f fVar2;
        boolean z14;
        int i10;
        f fVar3;
        boolean z15;
        String str9;
        int i11;
        String str10 = str;
        String str11 = str2;
        String str12 = str3;
        OTSdkParams oTSdkParams3 = oTSdkParams;
        boolean z16 = z10;
        OTCallback oTCallback2 = oTCallback;
        if (c.o(str) || c.o(str2)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "empty parameters passed");
            oTCallback2.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.f21406a.getResources().getString(fd.f.err_ott_empty_parameters), ""));
        }
        new k.a(this.f21406a).c();
        c cVar = new c();
        Context context = this.f21406a;
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        String str13 = "OTPublishersHeadlessSDK";
        if (x.v(sharedPreferences4.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferences = new f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            sharedPreferences = null;
            z11 = false;
        }
        SharedPreferences sharedPreferences5 = sharedPreferences;
        if (z11) {
            sharedPreferences2 = sharedPreferences3;
        } else {
            sharedPreferences = sharedPreferences3;
            sharedPreferences2 = sharedPreferences;
        }
        String string = sharedPreferences.getString("OTT_BLOBLOCATION", "");
        String str14 = "OT_ENABLE_MULTI_PROFILE";
        String str15 = "OT_ACTIVE_PROFILE_ID";
        String string2 = (z11 ? sharedPreferences5 : sharedPreferences2).getString("OTT_DOMAIN", "");
        String str16 = "com.onetrust.otpublishers.headless.preference";
        String str17 = "OTT_DEFAULT_USER";
        String string3 = (z11 ? sharedPreferences5 : sharedPreferences2).getString("OTT_LANG_CODE", "");
        String str18 = "";
        String str19 = string.trim() + string2.trim();
        String str20 = str.trim() + str2.trim();
        c cVar2 = cVar;
        OTLogger.a(4, "OTUtils", "OTT data parameters" + str19 + "," + str20);
        boolean equals = str19.equals(str20) ^ true;
        if (!c.o(string) || !c.o(string2) || !c.o(string3)) {
            if (equals) {
                cVar2.C(context);
                reInitiateLocalVariable();
                if (!z11) {
                    sharedPreferences5 = sharedPreferences2;
                }
                SharedPreferences.Editor edit = sharedPreferences5.edit();
                edit.putString("OTT_BLOBLOCATION", str10);
                edit.putString("OTT_DOMAIN", str11);
                edit.putString("OTT_LANG_CODE", str12);
                edit.apply();
                i11 = 4;
                OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
                str9 = "OTT data parameters changed";
            } else {
                i11 = 4;
                str9 = "OTT data parameters not changed";
            }
            OTLogger.a(i11, "OTUtils", str9);
        } else {
            if (!z11) {
                sharedPreferences5 = sharedPreferences2;
            }
            SharedPreferences.Editor edit2 = sharedPreferences5.edit();
            edit2.putString("OTT_BLOBLOCATION", str10);
            edit2.putString("OTT_DOMAIN", str11);
            edit2.putString("OTT_LANG_CODE", str12);
            edit2.apply();
            OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
        }
        e eVar = new e(this.f21406a);
        if (c.o(eVar.l()) || eVar.q() == 0) {
            oTSdkParams2 = oTSdkParams;
            OTCallback oTCallback3 = oTCallback;
            OTLogger.a(3, "MultiprofileConsent", "Setting first profile configuration.");
            if (eVar.u(eVar.a(oTSdkParams2)) < 0 || eVar.s()) {
                str4 = str14;
                str5 = str17;
                str6 = str16;
            } else {
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,calling enableMultiProfile.");
                Context context2 = this.f21406a;
                StringBuilder sb2 = new StringBuilder();
                str6 = str16;
                sb2.append(str6);
                str5 = str17;
                sb2.append(str5);
                SharedPreferences sharedPreferences6 = context2.getSharedPreferences(sb2.toString(), 0);
                OTLogger.a(3, "multiProfileEnabled", "enableMultiProfile called.");
                str4 = str14;
                sharedPreferences6.edit().putString(str4, Boolean.TRUE.toString()).apply();
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            z12 = true;
        } else {
            oTSdkParams2 = oTSdkParams;
            z12 = setMultiProfileConfig(oTSdkParams2, oTCallback, eVar);
            str4 = str14;
            str5 = str17;
            str6 = str16;
        }
        if (z12) {
            Context context3 = this.f21406a;
            SharedPreferences sharedPreferences7 = context3.getSharedPreferences(str6 + str5, 0);
            if (x.v(context3.getSharedPreferences(str6 + str5, 0).getString(str4, bool.toString()), false)) {
                str8 = str15;
                str7 = str18;
                fVar = new f(context3, sharedPreferences7, sharedPreferences7.getString(str8, str7));
                z13 = true;
            } else {
                str8 = str15;
                str7 = str18;
                fVar = null;
                z13 = false;
            }
            if (z13) {
                sharedPreferences7 = fVar;
            }
            SharedPreferences.Editor edit3 = sharedPreferences7.edit();
            if (oTSdkParams2 != null) {
                if (oTSdkParams.getCreateProfile() != null) {
                    edit3.putString("OTT_CREATE_CONSENT_PROFILE_STRING", oTSdkParams.getCreateProfile());
                }
                if (oTSdkParams.getOTCountryCode() != null) {
                    edit3.putString("OTT_COUNTRY_CODE", oTSdkParams.getOTCountryCode());
                }
                if (oTSdkParams.getOTRegionCode() != null) {
                    edit3.putString("OTT_REGION_CODE", oTSdkParams.getOTRegionCode());
                }
                if (oTSdkParams.getOTSdkAPIVersion() != null) {
                    edit3.putString("OTT_SDK_API_VERSION", oTSdkParams.getOTSdkAPIVersion());
                }
                if (oTSdkParams.getOtBannerHeight() != null) {
                    edit3.putString("OTT_BANNER_POSITION", oTSdkParams.getOtBannerHeight());
                } else {
                    edit3.putString("OTT_BANNER_POSITION", str7);
                }
                boolean syncWebSDKConsent = oTSdkParams.getSyncWebSDKConsent();
                SharedPreferences sharedPreferences8 = context3.getSharedPreferences(str6 + str5, 0);
                if (x.v(context3.getSharedPreferences(str6 + str5, 0).getString(str4, bool.toString()), false)) {
                    fVar3 = new f(context3, sharedPreferences8, sharedPreferences8.getString(str8, str7));
                    z15 = true;
                } else {
                    z15 = false;
                    fVar3 = null;
                }
                if (!syncWebSDKConsent) {
                    if (z15) {
                        sharedPreferences8 = fVar3;
                    }
                    sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.a(4, "OTUtils", "syncWebSDKConsent Disabled.");
                } else {
                    String string4 = (z15 ? fVar3 : sharedPreferences8).getString("OTT_DOMAIN", str7);
                    f fVar4 = fVar3;
                    SharedPreferences sharedPreferences9 = context3.getSharedPreferences(str6 + str5, 0);
                    SharedPreferences sharedPreferences10 = sharedPreferences8;
                    if (x.v(new d(context3, str5, false).a().getString(str4, bool.toString()), false)) {
                        new f(context3, sharedPreferences9, sharedPreferences9.getString(str8, str7));
                    }
                    if (!string4.trim().equals(context3.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", str7).trim())) {
                        (z15 ? fVar4 : sharedPreferences10).edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a(5, "OneTrust", "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if ((z15 ? fVar4 : sharedPreferences10).getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            (z15 ? fVar4 : sharedPreferences10).edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.a(4, "OneTrust", "Configured for Syncing data from Web SDK");
                        }
                    }
                }
                OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
                if (otProfileSyncParams != null) {
                    if (otProfileSyncParams.getSyncProfile() != null) {
                        edit3.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams.getSyncProfile());
                    }
                    String identifier = otProfileSyncParams.getIdentifier();
                    if (identifier == null) {
                        OTLogger.a(4, "OTUtils", "setDataSubjectIdentifier: Pass a valid identifier.");
                        z14 = true;
                        fVar2 = null;
                    } else {
                        k kVar = new k(context3);
                        if (identifier.isEmpty()) {
                            SharedPreferences sharedPreferences11 = context3.getSharedPreferences(str6 + str5, 0);
                            fVar2 = null;
                            String string5 = sharedPreferences11.getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
                            if (c.o(string5)) {
                                string5 = UUID.randomUUID().toString();
                                sharedPreferences11.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string5).apply();
                            }
                            identifier = string5;
                            OTLogger.a(4, "OTUtils", "Generated identifier = " + identifier);
                            z14 = true;
                            kVar.b(1);
                        } else {
                            z14 = true;
                            fVar2 = null;
                            kVar.b(2);
                        }
                        kVar.e(identifier);
                        kVar.f();
                    }
                    String identifierType = otProfileSyncParams.getIdentifierType();
                    if (identifierType != null) {
                        edit3.putString("OTT_IDENTIFIER_TYPE", identifierType);
                    }
                    if (otProfileSyncParams.getSyncProfileAuth() != null) {
                        edit3.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams.getSyncProfileAuth());
                    }
                    if (otProfileSyncParams.getTenantId() != null) {
                        edit3.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams.getTenantId());
                    }
                    if (otProfileSyncParams.getSyncGroupId() != null) {
                        edit3.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams.getSyncGroupId());
                    }
                    OTLogger.a(3, "OTUtils", "OTSync Profile params : " + otProfileSyncParams.toString());
                } else {
                    z14 = true;
                    fVar2 = null;
                }
                OTUXParams oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        c.i(context3, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        c.r(context3, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                z14 = true;
                fVar2 = null;
            }
            boolean z17 = z10;
            f fVar5 = fVar2;
            edit3.putBoolean("OTT_LOAD_OFFLINE_DATA", z17);
            edit3.apply();
            OTLogger.a(4, "OTUtils", "saving OTSDK parameters to preferences");
            Context context4 = this.f21406a;
            UiModeManager uiModeManager = (UiModeManager) context4.getSystemService("uimode");
            SharedPreferences sharedPreferences12 = context4.getSharedPreferences(str6 + str5, 0);
            if (x.v(new d(context4, str5, false).a().getString(str4, bool.toString()), false)) {
                fVar5 = new f(context4, sharedPreferences12, sharedPreferences12.getString(str8, str7));
            } else {
                z14 = false;
            }
            if (uiModeManager.getCurrentModeType() == 4) {
                OTLogger.a(4, "OneTrust", "SDK rendering on TV device");
                i10 = 101;
            } else {
                OTLogger.a(4, "OneTrust", "SDK rendering on mobile device");
                i10 = 102;
            }
            if (z14) {
                sharedPreferences12 = fVar5;
            }
            sharedPreferences12.edit().putInt("OT_UI_MODE_TYPE", i10).apply();
            if (!z17) {
                loadData(str, str2, str3, oTCallback, new i().a(this.f21406a));
                return;
            }
            OTLogger.a(4, str13, "Loading offline data.");
            a(oTCallback);
        }
    }
}
