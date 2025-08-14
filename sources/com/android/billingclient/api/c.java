package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.android.billingclient.api.e;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzfl;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONException;
import z4.a;
import z4.b;
import z4.c0;
import z4.d;
import z4.f;
import z4.h;
import z4.i;
import z4.j;
import z4.k;
import z4.m;
import z4.n0;
import z4.t;
import z4.y;

class c extends b {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public volatile int f8588a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8589b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f8590c;

    /* renamed from: d  reason: collision with root package name */
    private volatile y f8591d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Context f8592e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public l f8593f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public volatile zze f8594g;

    /* renamed from: h  reason: collision with root package name */
    private volatile k f8595h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f8596i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f8597j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f8598k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f8599l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f8600m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f8601n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f8602o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f8603p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f8604q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f8605r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f8606s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public boolean f8607t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f8608u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f8609v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f8610w;

    /* renamed from: x  reason: collision with root package name */
    private q f8611x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f8612y;

    /* renamed from: z  reason: collision with root package name */
    private ExecutorService f8613z;

    private c(Context context, q qVar, j jVar, String str, String str2, @Nullable z4.c cVar, @Nullable l lVar) {
        this.f8588a = 0;
        this.f8590c = new Handler(Looper.getMainLooper());
        this.f8598k = 0;
        this.f8589b = str;
        j(context, jVar, qVar, cVar, str, (l) null);
    }

    /* access modifiers changed from: private */
    @Nullable
    public final Future A(Callable callable, long j10, @Nullable Runnable runnable, Handler handler) {
        if (this.f8613z == null) {
            this.f8613z = Executors.newFixedThreadPool(zzb.zza, new h(this));
        }
        try {
            Future submit = this.f8613z.submit(callable);
            handler.postDelayed(new n0(submit, runnable), (long) (((double) j10) * 0.95d));
            return submit;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private final void B(String str, i iVar) {
        if (!d()) {
            l lVar = this.f8593f;
            e eVar = m.f8730m;
            lVar.b(t.a(2, 9, eVar));
            iVar.onQueryPurchasesResponse(eVar, zzu.zzk());
        } else if (TextUtils.isEmpty(str)) {
            zzb.zzj("BillingClient", "Please provide a valid product type.");
            l lVar2 = this.f8593f;
            e eVar2 = m.f8724g;
            lVar2.b(t.a(50, 9, eVar2));
            iVar.onQueryPurchasesResponse(eVar2, zzu.zzk());
        } else {
            if (A(new j0(this, str, iVar), 30000, new h0(this, iVar), w()) == null) {
                e y10 = y();
                this.f8593f.b(t.a(25, 9, y10));
                iVar.onQueryPurchasesResponse(y10, zzu.zzk());
            }
        }
    }

    private void j(Context context, j jVar, q qVar, @Nullable z4.c cVar, String str, @Nullable l lVar) {
        boolean z10;
        this.f8592e = context.getApplicationContext();
        zzfl zzv = zzfm.zzv();
        zzv.zzj(str);
        zzv.zzi(this.f8592e.getPackageName());
        if (lVar != null) {
            this.f8593f = lVar;
        } else {
            this.f8593f = new n(this.f8592e, (zzfm) zzv.zzc());
        }
        if (jVar == null) {
            zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f8591d = new y(this.f8592e, jVar, cVar, this.f8593f);
        this.f8611x = qVar;
        if (cVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f8612y = z10;
    }

    static /* synthetic */ c0 v(c cVar, String str, int i10) {
        Bundle bundle;
        int i11;
        c cVar2 = cVar;
        zzb.zzi("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        Bundle zzc = zzb.zzc(cVar2.f8601n, cVar2.f8609v, true, false, cVar2.f8589b);
        List list = null;
        String str2 = null;
        while (true) {
            try {
                if (cVar2.f8601n) {
                    zze zze = cVar2.f8594g;
                    if (z10 != cVar2.f8609v) {
                        i11 = 9;
                    } else {
                        i11 = 19;
                    }
                    bundle = zze.zzj(i11, cVar2.f8592e.getPackageName(), str, str2, zzc);
                    String str3 = str;
                } else {
                    bundle = cVar2.f8594g.zzi(3, cVar2.f8592e.getPackageName(), str, str2);
                }
                v a10 = w.a(bundle, "BillingClient", "getPurchase()");
                e a11 = a10.a();
                if (a11 != m.f8729l) {
                    cVar2.f8593f.b(t.a(a10.b(), 9, a11));
                    return new c0(a11, list);
                }
                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                int i12 = 0;
                boolean z11 = false;
                while (i12 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i12);
                    String str5 = stringArrayList3.get(i12);
                    zzb.zzi("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i12))));
                    try {
                        Purchase purchase = new Purchase(str4, str5);
                        if (TextUtils.isEmpty(purchase.d())) {
                            zzb.zzj("BillingClient", "BUG: empty/null token!");
                            z11 = true;
                        }
                        arrayList.add(purchase);
                        i12++;
                    } catch (JSONException e10) {
                        zzb.zzk("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        l lVar = cVar2.f8593f;
                        e eVar = m.f8727j;
                        lVar.b(t.a(51, 9, eVar));
                        return new c0(eVar, (List) null);
                    }
                }
                if (z11) {
                    cVar2.f8593f.b(t.a(26, 9, m.f8727j));
                }
                str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                zzb.zzi("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    return new c0(m.f8729l, arrayList);
                }
                list = null;
                z10 = true;
            } catch (Exception e11) {
                l lVar2 = cVar2.f8593f;
                e eVar2 = m.f8730m;
                lVar2.b(t.a(52, 9, eVar2));
                zzb.zzk("BillingClient", "Got exception trying to get purchasesm try to reconnect", e11);
                return new c0(eVar2, (List) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final Handler w() {
        return Looper.myLooper() == null ? this.f8590c : new Handler(Looper.myLooper());
    }

    private final e x(e eVar) {
        if (Thread.interrupted()) {
            return eVar;
        }
        this.f8590c.post(new i0(this, eVar));
        return eVar;
    }

    /* access modifiers changed from: private */
    public final e y() {
        if (this.f8588a == 0 || this.f8588a == 3) {
            return m.f8730m;
        }
        return m.f8727j;
    }

    @SuppressLint({"PrivateApi"})
    private static String z() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get((Object) null);
        } catch (Exception unused) {
            return "6.0.1";
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Bundle E(int i10, String str, String str2, d dVar, Bundle bundle) throws Exception {
        return this.f8594g.zzg(i10, this.f8592e.getPackageName(), str, str2, (String) null, bundle);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Bundle F(String str, String str2) throws Exception {
        return this.f8594g.zzf(3, this.f8592e.getPackageName(), str, str2, (String) null);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object K(a aVar, b bVar) throws Exception {
        try {
            zze zze = this.f8594g;
            String packageName = this.f8592e.getPackageName();
            String a10 = aVar.a();
            String str = this.f8589b;
            Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            Bundle zzd = zze.zzd(9, packageName, a10, bundle);
            int zzb = zzb.zzb(zzd, "BillingClient");
            String zzf = zzb.zzf(zzd, "BillingClient");
            e.a c10 = e.c();
            c10.c(zzb);
            c10.b(zzf);
            bVar.a(c10.a());
            return null;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Error acknowledge purchase!", e10);
            l lVar = this.f8593f;
            e eVar = m.f8730m;
            lVar.b(t.a(28, 3, eVar));
            bVar.a(eVar);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object L(z4.e eVar, f fVar) throws Exception {
        int i10;
        String str;
        String a10 = eVar.a();
        try {
            zzb.zzi("BillingClient", "Consuming purchase with token: " + a10);
            if (this.f8601n) {
                zze zze = this.f8594g;
                String packageName = this.f8592e.getPackageName();
                boolean z10 = this.f8601n;
                String str2 = this.f8589b;
                Bundle bundle = new Bundle();
                if (z10) {
                    bundle.putString("playBillingLibraryVersion", str2);
                }
                Bundle zze2 = zze.zze(9, packageName, a10, bundle);
                i10 = zze2.getInt("RESPONSE_CODE");
                str = zzb.zzf(zze2, "BillingClient");
            } else {
                i10 = this.f8594g.zza(3, this.f8592e.getPackageName(), a10);
                str = "";
            }
            e.a c10 = e.c();
            c10.c(i10);
            c10.b(str);
            e a11 = c10.a();
            if (i10 == 0) {
                zzb.zzi("BillingClient", "Successfully consumed purchase.");
                fVar.a(a11, a10);
                return null;
            }
            zzb.zzj("BillingClient", "Error consuming purchase with token. Response code: " + i10);
            this.f8593f.b(t.a(23, 4, a11));
            fVar.a(a11, a10);
            return null;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Error consuming purchase!", e10);
            l lVar = this.f8593f;
            e eVar2 = m.f8730m;
            lVar.b(t.a(29, 4, eVar2));
            fVar.a(eVar2, a10);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0138, code lost:
        r13 = "Item is unavailable for purchase.";
        r15 = 4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ java.lang.Object M(com.android.billingclient.api.g r28, z4.h r29) throws java.lang.Exception {
        /*
            r27 = this;
            r1 = r27
            java.lang.String r2 = "BillingClient"
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r0 = r28.c()
            com.google.android.gms.internal.play_billing.zzu r10 = r28.b()
            int r11 = r10.size()
            r4 = 0
        L_0x0016:
            java.lang.String r13 = "Error trying to decode SkuDetails."
            java.lang.String r14 = "Item is unavailable for purchase."
            r8 = 0
            if (r4 >= r11) goto L_0x021c
            int r7 = r4 + 20
            if (r7 <= r11) goto L_0x0023
            r5 = r11
            goto L_0x0024
        L_0x0023:
            r5 = r7
        L_0x0024:
            java.util.ArrayList r6 = new java.util.ArrayList
            java.util.List r4 = r10.subList(r4, r5)
            r6.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r6.size()
            r9 = 0
        L_0x0037:
            if (r9 >= r5) goto L_0x0049
            java.lang.Object r16 = r6.get(r9)
            com.android.billingclient.api.g$b r16 = (com.android.billingclient.api.g.b) r16
            java.lang.String r12 = r16.b()
            r4.add(r12)
            int r9 = r9 + 1
            goto L_0x0037
        L_0x0049:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r5 = "ITEM_ID_LIST"
            r9.putStringArrayList(r5, r4)
            java.lang.String r4 = r1.f8589b
            java.lang.String r5 = "playBillingLibraryVersion"
            r9.putString(r5, r4)
            com.google.android.gms.internal.play_billing.zze r4 = r1.f8594g     // Catch:{ Exception -> 0x0203 }
            boolean r12 = r1.f8610w     // Catch:{ Exception -> 0x0203 }
            r15 = 1
            if (r15 == r12) goto L_0x0064
            r12 = 17
            goto L_0x0066
        L_0x0064:
            r12 = 20
        L_0x0066:
            android.content.Context r15 = r1.f8592e     // Catch:{ Exception -> 0x0203 }
            java.lang.String r15 = r15.getPackageName()     // Catch:{ Exception -> 0x0203 }
            r18 = r7
            java.lang.String r7 = r1.f8589b     // Catch:{ Exception -> 0x0203 }
            boolean r19 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x0203 }
            if (r19 == 0) goto L_0x007b
            android.content.Context r8 = r1.f8592e     // Catch:{ Exception -> 0x0200 }
            r8.getPackageName()     // Catch:{ Exception -> 0x0200 }
        L_0x007b:
            android.os.Bundle r8 = new android.os.Bundle     // Catch:{ Exception -> 0x0200 }
            r8.<init>()     // Catch:{ Exception -> 0x0200 }
            r8.putString(r5, r7)     // Catch:{ Exception -> 0x0200 }
            java.lang.String r5 = "enablePendingPurchases"
            r7 = 1
            r8.putBoolean(r5, r7)     // Catch:{ Exception -> 0x0200 }
            java.lang.String r5 = "SKU_DETAILS_RESPONSE_FORMAT"
            java.lang.String r7 = "PRODUCT_DETAILS"
            r8.putString(r5, r7)     // Catch:{ Exception -> 0x0200 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x0200 }
            r5.<init>()     // Catch:{ Exception -> 0x0200 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ Exception -> 0x0200 }
            r7.<init>()     // Catch:{ Exception -> 0x0200 }
            r20 = r10
            int r10 = r6.size()     // Catch:{ Exception -> 0x0200 }
            r22 = r11
            r11 = 0
            r21 = 0
            r23 = 0
        L_0x00a7:
            if (r11 >= r10) goto L_0x00e2
            java.lang.Object r24 = r6.get(r11)     // Catch:{ Exception -> 0x0200 }
            com.android.billingclient.api.g$b r24 = (com.android.billingclient.api.g.b) r24     // Catch:{ Exception -> 0x0200 }
            r25 = r6
            r6 = 0
            r5.add(r6)     // Catch:{ Exception -> 0x00de }
            boolean r26 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x00de }
            r6 = 1
            r17 = r26 ^ 1
            r23 = r23 | r17
            java.lang.String r6 = r24.c()     // Catch:{ Exception -> 0x0200 }
            r24 = r10
            java.lang.String r10 = "first_party"
            boolean r6 = r6.equals(r10)     // Catch:{ Exception -> 0x0200 }
            if (r6 == 0) goto L_0x00d7
            java.lang.String r6 = "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products."
            r10 = 0
            com.google.android.gms.internal.play_billing.zzm.zzc(r10, r6)     // Catch:{ Exception -> 0x0103 }
            r7.add(r10)     // Catch:{ Exception -> 0x0103 }
            r21 = 1
        L_0x00d7:
            int r11 = r11 + 1
            r10 = r24
            r6 = r25
            goto L_0x00a7
        L_0x00de:
            r0 = move-exception
            r12 = r6
            goto L_0x0205
        L_0x00e2:
            if (r23 == 0) goto L_0x00e9
            java.lang.String r6 = "SKU_OFFER_ID_TOKEN_LIST"
            r8.putStringArrayList(r6, r5)     // Catch:{ Exception -> 0x0200 }
        L_0x00e9:
            boolean r5 = r7.isEmpty()     // Catch:{ Exception -> 0x0200 }
            if (r5 != 0) goto L_0x00f4
            java.lang.String r5 = "SKU_SERIALIZED_DOCID_LIST"
            r8.putStringArrayList(r5, r7)     // Catch:{ Exception -> 0x0200 }
        L_0x00f4:
            if (r21 == 0) goto L_0x0107
            r10 = 0
            boolean r5 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x0103 }
            if (r5 != 0) goto L_0x0108
            java.lang.String r5 = "accountName"
            r8.putString(r5, r10)     // Catch:{ Exception -> 0x0103 }
            goto L_0x0108
        L_0x0103:
            r0 = move-exception
            r12 = r10
            goto L_0x0205
        L_0x0107:
            r10 = 0
        L_0x0108:
            r5 = r12
            r6 = r15
            r11 = r18
            r7 = r0
            r12 = r10
            r10 = r8
            r8 = r9
            r15 = 6
            r9 = r10
            android.os.Bundle r4 = r4.zzl(r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x01fe }
            if (r4 != 0) goto L_0x013c
            java.lang.String r0 = "queryProductDetailsAsync got empty product details response."
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.l r0 = r1.f8593f
            r2 = 44
            com.android.billingclient.api.e$a r4 = com.android.billingclient.api.e.c()
            r5 = 4
            r4.c(r5)
            r4.b(r14)
            com.android.billingclient.api.e r4 = r4.a()
            r6 = 7
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r6, r4)
            r0.b(r2)
        L_0x0138:
            r13 = r14
            r15 = 4
            goto L_0x0220
        L_0x013c:
            r5 = 4
            java.lang.String r6 = "DETAILS_LIST"
            boolean r7 = r4.containsKey(r6)
            if (r7 != 0) goto L_0x0197
            int r0 = com.google.android.gms.internal.play_billing.zzb.zzb(r4, r2)
            java.lang.String r13 = com.google.android.gms.internal.play_billing.zzb.zzf(r4, r2)
            if (r0 == 0) goto L_0x0176
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getSkuDetails() failed for queryProductDetailsAsync. Response code: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r4)
            com.android.billingclient.api.l r2 = r1.f8593f
            r4 = 23
            com.android.billingclient.api.e r5 = com.android.billingclient.api.m.a(r0, r13)
            r7 = 7
            com.google.android.gms.internal.play_billing.zzfb r4 = z4.t.a(r4, r7, r5)
            r2.b(r4)
            r15 = r0
            goto L_0x0220
        L_0x0176:
            r7 = 7
            java.lang.String r0 = "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.l r0 = r1.f8593f
            r2 = 45
            com.android.billingclient.api.e$a r4 = com.android.billingclient.api.e.c()
            r4.c(r15)
            r4.b(r13)
            com.android.billingclient.api.e r4 = r4.a()
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r7, r4)
            r0.b(r2)
            goto L_0x0220
        L_0x0197:
            r7 = 7
            java.util.ArrayList r4 = r4.getStringArrayList(r6)
            if (r4 != 0) goto L_0x01b1
            java.lang.String r0 = "queryProductDetailsAsync got null response list"
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.l r0 = r1.f8593f
            r2 = 46
            com.android.billingclient.api.e r4 = com.android.billingclient.api.m.B
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r7, r4)
            r0.b(r2)
            goto L_0x0138
        L_0x01b1:
            r5 = 0
        L_0x01b2:
            int r6 = r4.size()
            if (r5 >= r6) goto L_0x01f7
            java.lang.Object r6 = r4.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            com.android.billingclient.api.f r7 = new com.android.billingclient.api.f     // Catch:{ JSONException -> 0x01d6 }
            r7.<init>(r6)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r6 = r7.toString()
            java.lang.String r8 = "Got product details: "
            java.lang.String r6 = r8.concat(r6)
            com.google.android.gms.internal.play_billing.zzb.zzi(r2, r6)
            r3.add(r7)
            int r5 = r5 + 1
            goto L_0x01b2
        L_0x01d6:
            r0 = move-exception
            java.lang.String r4 = "Got a JSON exception trying to decode ProductDetails. \n Exception: "
            com.google.android.gms.internal.play_billing.zzb.zzk(r2, r4, r0)
            com.android.billingclient.api.l r0 = r1.f8593f
            r2 = 47
            com.android.billingclient.api.e$a r4 = com.android.billingclient.api.e.c()
            r4.c(r15)
            r4.b(r13)
            com.android.billingclient.api.e r4 = r4.a()
            r5 = 7
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r5, r4)
            r0.b(r2)
            goto L_0x0220
        L_0x01f7:
            r4 = r11
            r10 = r20
            r11 = r22
            goto L_0x0016
        L_0x01fe:
            r0 = move-exception
            goto L_0x0206
        L_0x0200:
            r0 = move-exception
            r12 = 0
            goto L_0x0205
        L_0x0203:
            r0 = move-exception
            r12 = r8
        L_0x0205:
            r15 = 6
        L_0x0206:
            java.lang.String r4 = "queryProductDetailsAsync got a remote exception (try to reconnect)."
            com.google.android.gms.internal.play_billing.zzb.zzk(r2, r4, r0)
            com.android.billingclient.api.l r0 = r1.f8593f
            r2 = 43
            com.android.billingclient.api.e r4 = com.android.billingclient.api.m.f8727j
            r5 = 7
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r5, r4)
            r0.b(r2)
            java.lang.String r13 = "An internal error occurred."
            goto L_0x0220
        L_0x021c:
            r12 = r8
            java.lang.String r13 = ""
            r15 = 0
        L_0x0220:
            com.android.billingclient.api.e$a r0 = com.android.billingclient.api.e.c()
            r0.c(r15)
            r0.b(r13)
            com.android.billingclient.api.e r0 = r0.a()
            r2 = r29
            r2.a(r0, r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.c.M(com.android.billingclient.api.g, z4.h):java.lang.Object");
    }

    public final void a(a aVar, b bVar) {
        if (!d()) {
            l lVar = this.f8593f;
            e eVar = m.f8730m;
            lVar.b(t.a(2, 3, eVar));
            bVar.a(eVar);
        } else if (TextUtils.isEmpty(aVar.a())) {
            zzb.zzj("BillingClient", "Please provide a valid purchase token.");
            l lVar2 = this.f8593f;
            e eVar2 = m.f8726i;
            lVar2.b(t.a(26, 3, eVar2));
            bVar.a(eVar2);
        } else if (!this.f8601n) {
            l lVar3 = this.f8593f;
            e eVar3 = m.f8719b;
            lVar3.b(t.a(27, 3, eVar3));
            bVar.a(eVar3);
        } else {
            if (A(new d0(this, aVar, bVar), 30000, new e0(this, bVar), w()) == null) {
                e y10 = y();
                this.f8593f.b(t.a(25, 3, y10));
                bVar.a(y10);
            }
        }
    }

    public final void b(z4.e eVar, f fVar) {
        if (!d()) {
            l lVar = this.f8593f;
            e eVar2 = m.f8730m;
            lVar.b(t.a(2, 4, eVar2));
            fVar.a(eVar2, eVar.a());
            return;
        }
        if (A(new b0(this, eVar, fVar), 30000, new c0(this, fVar, eVar), w()) == null) {
            e y10 = y();
            this.f8593f.b(t.a(25, 4, y10));
            fVar.a(y10, eVar.a());
        }
    }

    public final void c() {
        this.f8593f.c(t.b(12));
        try {
            this.f8591d.d();
            if (this.f8595h != null) {
                this.f8595h.c();
            }
            if (!(this.f8595h == null || this.f8594g == null)) {
                zzb.zzi("BillingClient", "Unbinding from service.");
                this.f8592e.unbindService(this.f8595h);
                this.f8595h = null;
            }
            this.f8594g = null;
            ExecutorService executorService = this.f8613z;
            if (executorService != null) {
                executorService.shutdownNow();
                this.f8613z = null;
            }
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "There was an exception while ending connection!", e10);
        } finally {
            this.f8588a = 3;
        }
    }

    public final boolean d() {
        return (this.f8588a != 2 || this.f8594g == null || this.f8595h == null) ? false : true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:141:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x03d4  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03dc  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0417  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x041c  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0477 A[Catch:{ CancellationException | TimeoutException -> 0x04d9, Exception -> 0x04c2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x04a8 A[Catch:{ CancellationException | TimeoutException -> 0x04d9, Exception -> 0x04c2 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.android.billingclient.api.e e(android.app.Activity r32, com.android.billingclient.api.d r33) {
        /*
            r31 = this;
            r8 = r31
            r0 = r32
            java.lang.String r1 = "proxyPackageVersion"
            java.lang.String r9 = "BUY_INTENT"
            boolean r2 = r31.d()
            r10 = 2
            if (r2 != 0) goto L_0x001e
            com.android.billingclient.api.l r0 = r8.f8593f
            com.android.billingclient.api.e r1 = com.android.billingclient.api.m.f8730m
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r10, r10, r1)
            r0.b(r2)
            r8.x(r1)
            return r1
        L_0x001e:
            java.util.ArrayList r2 = r33.h()
            java.util.List r3 = r33.i()
            r4 = 0
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.zzz.zza(r2, r4)
            com.android.billingclient.api.SkuDetails r5 = (com.android.billingclient.api.SkuDetails) r5
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.zzz.zza(r3, r4)
            com.android.billingclient.api.d$b r6 = (com.android.billingclient.api.d.b) r6
            if (r5 == 0) goto L_0x003e
            java.lang.String r7 = r5.a()
            java.lang.String r11 = r5.b()
            goto L_0x004e
        L_0x003e:
            com.android.billingclient.api.f r7 = r6.b()
            java.lang.String r7 = r7.b()
            com.android.billingclient.api.f r11 = r6.b()
            java.lang.String r11 = r11.c()
        L_0x004e:
            java.lang.String r12 = "subs"
            boolean r12 = r11.equals(r12)
            r13 = 9
            java.lang.String r14 = "BillingClient"
            if (r12 == 0) goto L_0x0073
            boolean r12 = r8.f8596i
            if (r12 == 0) goto L_0x005f
            goto L_0x0073
        L_0x005f:
            java.lang.String r0 = "Current client doesn't support subscriptions."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            com.android.billingclient.api.e r1 = com.android.billingclient.api.m.f8732o
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r13, r10, r1)
            r0.b(r2)
            r8.x(r1)
            return r1
        L_0x0073:
            boolean r12 = r33.r()
            if (r12 == 0) goto L_0x0094
            boolean r12 = r8.f8599l
            if (r12 == 0) goto L_0x007e
            goto L_0x0094
        L_0x007e:
            java.lang.String r0 = "Current client doesn't support extra params for buy intent."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 18
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8725h
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r10, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        L_0x0094:
            int r12 = r2.size()
            r15 = 1
            if (r12 <= r15) goto L_0x00b6
            boolean r12 = r8.f8606s
            if (r12 == 0) goto L_0x00a0
            goto L_0x00b6
        L_0x00a0:
            java.lang.String r0 = "Current client doesn't support multi-item purchases."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 19
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8737t
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r10, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        L_0x00b6:
            boolean r12 = r3.isEmpty()
            if (r12 != 0) goto L_0x00d7
            boolean r12 = r8.f8607t
            if (r12 == 0) goto L_0x00c1
            goto L_0x00d7
        L_0x00c1:
            java.lang.String r0 = "Current client doesn't support purchases with ProductDetails."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 20
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8739v
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r10, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        L_0x00d7:
            boolean r12 = r8.f8599l
            if (r12 == 0) goto L_0x044c
            boolean r12 = r8.f8601n
            boolean r13 = r8.f8612y
            java.lang.String r10 = r8.f8589b
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r15 = "playBillingLibraryVersion"
            r4.putString(r15, r10)
            int r10 = r33.c()
            java.lang.String r15 = "prorationMode"
            if (r10 == 0) goto L_0x00fb
            int r10 = r33.c()
            r4.putInt(r15, r10)
            goto L_0x0108
        L_0x00fb:
            int r10 = r33.b()
            if (r10 == 0) goto L_0x0108
            int r10 = r33.b()
            r4.putInt(r15, r10)
        L_0x0108:
            java.lang.String r10 = r33.d()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x011b
            java.lang.String r10 = r33.d()
            java.lang.String r15 = "accountId"
            r4.putString(r15, r10)
        L_0x011b:
            java.lang.String r10 = r33.e()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x012e
            java.lang.String r10 = r33.e()
            java.lang.String r15 = "obfuscatedProfileId"
            r4.putString(r15, r10)
        L_0x012e:
            boolean r10 = r33.q()
            if (r10 == 0) goto L_0x013a
            java.lang.String r10 = "isOfferPersonalizedByDeveloper"
            r15 = 1
            r4.putBoolean(r10, r15)
        L_0x013a:
            r10 = 0
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x0153
            java.util.ArrayList r15 = new java.util.ArrayList
            java.lang.String[] r17 = new java.lang.String[]{r10}
            java.util.List r10 = java.util.Arrays.asList(r17)
            r15.<init>(r10)
            java.lang.String r10 = "skusToReplace"
            r4.putStringArrayList(r10, r15)
        L_0x0153:
            java.lang.String r10 = r33.f()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x0166
            java.lang.String r10 = r33.f()
            java.lang.String r15 = "oldSkuPurchaseToken"
            r4.putString(r15, r10)
        L_0x0166:
            r10 = 0
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x0172
            java.lang.String r15 = "oldSkuPurchaseId"
            r4.putString(r15, r10)
        L_0x0172:
            java.lang.String r15 = r33.g()
            boolean r15 = android.text.TextUtils.isEmpty(r15)
            if (r15 != 0) goto L_0x0186
            java.lang.String r15 = r33.g()
            java.lang.String r10 = "originalExternalTransactionId"
            r4.putString(r10, r15)
            r10 = 0
        L_0x0186:
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x0191
            java.lang.String r15 = "paymentsPurchaseParams"
            r4.putString(r15, r10)
        L_0x0191:
            if (r12 == 0) goto L_0x019a
            java.lang.String r10 = "enablePendingPurchases"
            r12 = 1
            r4.putBoolean(r10, r12)
            goto L_0x019b
        L_0x019a:
            r12 = 1
        L_0x019b:
            if (r13 == 0) goto L_0x01a2
            java.lang.String r10 = "enableAlternativeBilling"
            r4.putBoolean(r10, r12)
        L_0x01a2:
            boolean r10 = r2.isEmpty()
            java.lang.String r12 = "additionalSkuTypes"
            java.lang.String r13 = "additionalSkus"
            java.lang.String r15 = "SKU_SERIALIZED_DOCID_LIST"
            r17 = r9
            java.lang.String r9 = "skuDetailsTokens"
            java.lang.String r0 = "SKU_OFFER_ID_TOKEN_LIST"
            r18 = r11
            if (r10 != 0) goto L_0x02bb
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r19 = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r20 = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r21 = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r22 = r2.iterator()
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
        L_0x01e1:
            boolean r27 = r22.hasNext()
            if (r27 == 0) goto L_0x024d
            java.lang.Object r27 = r22.next()
            com.android.billingclient.api.SkuDetails r27 = (com.android.billingclient.api.SkuDetails) r27
            java.lang.String r28 = r27.h()
            boolean r28 = r28.isEmpty()
            if (r28 != 0) goto L_0x0201
            r28 = r6
            java.lang.String r6 = r27.h()
            r10.add(r6)
            goto L_0x0203
        L_0x0201:
            r28 = r6
        L_0x0203:
            java.lang.String r6 = r27.e()
            r29 = r5
            java.lang.String r5 = r27.d()
            int r30 = r27.c()
            java.lang.String r8 = r27.g()
            r11.add(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            r16 = 1
            r6 = r6 ^ 1
            r23 = r23 | r6
            r7.add(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            r5 = r5 ^ 1
            r24 = r24 | r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r30)
            r1.add(r5)
            if (r30 == 0) goto L_0x0238
            r5 = 1
            goto L_0x0239
        L_0x0238:
            r5 = 0
        L_0x0239:
            r25 = r25 | r5
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            r5 = r5 ^ 1
            r26 = r26 | r5
            r14.add(r8)
            r8 = r31
            r6 = r28
            r5 = r29
            goto L_0x01e1
        L_0x024d:
            r29 = r5
            r28 = r6
            boolean r5 = r10.isEmpty()
            if (r5 != 0) goto L_0x025a
            r4.putStringArrayList(r9, r10)
        L_0x025a:
            if (r23 == 0) goto L_0x025f
            r4.putStringArrayList(r0, r11)
        L_0x025f:
            if (r24 == 0) goto L_0x0266
            java.lang.String r5 = "SKU_OFFER_ID_LIST"
            r4.putStringArrayList(r5, r7)
        L_0x0266:
            if (r25 == 0) goto L_0x026d
            java.lang.String r5 = "SKU_OFFER_TYPE_LIST"
            r4.putIntegerArrayList(r5, r1)
        L_0x026d:
            if (r26 == 0) goto L_0x0272
            r4.putStringArrayList(r15, r14)
        L_0x0272:
            int r1 = r2.size()
            r5 = 1
            if (r1 <= r5) goto L_0x036e
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = r2.size()
            int r6 = r6 + -1
            r1.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r2.size()
            int r7 = r7 + -1
            r6.<init>(r7)
            r15 = 1
        L_0x0290:
            int r7 = r2.size()
            if (r15 >= r7) goto L_0x02b3
            java.lang.Object r7 = r2.get(r15)
            com.android.billingclient.api.SkuDetails r7 = (com.android.billingclient.api.SkuDetails) r7
            java.lang.String r7 = r7.a()
            r1.add(r7)
            java.lang.Object r7 = r2.get(r15)
            com.android.billingclient.api.SkuDetails r7 = (com.android.billingclient.api.SkuDetails) r7
            java.lang.String r7 = r7.b()
            r6.add(r7)
            int r15 = r15 + 1
            goto L_0x0290
        L_0x02b3:
            r4.putStringArrayList(r13, r1)
            r4.putStringArrayList(r12, r6)
            goto L_0x036e
        L_0x02bb:
            r20 = r1
            r29 = r5
            r28 = r6
            r19 = r7
            r21 = r14
            r5 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r3.size()
            int r2 = r2 + -1
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r6 = r3.size()
            int r6 = r6 + -1
            r2.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r10 = 0
        L_0x02ec:
            int r11 = r3.size()
            if (r10 >= r11) goto L_0x034d
            java.lang.Object r11 = r3.get(r10)
            com.android.billingclient.api.d$b r11 = (com.android.billingclient.api.d.b) r11
            com.android.billingclient.api.f r14 = r11.b()
            java.lang.String r16 = r14.e()
            boolean r16 = r16.isEmpty()
            if (r16 != 0) goto L_0x030d
            java.lang.String r5 = r14.e()
            r6.add(r5)
        L_0x030d:
            java.lang.String r5 = r11.c()
            r7.add(r5)
            java.lang.String r5 = r14.f()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x0325
            java.lang.String r5 = r14.f()
            r8.add(r5)
        L_0x0325:
            if (r10 <= 0) goto L_0x0349
            java.lang.Object r5 = r3.get(r10)
            com.android.billingclient.api.d$b r5 = (com.android.billingclient.api.d.b) r5
            com.android.billingclient.api.f r5 = r5.b()
            java.lang.String r5 = r5.b()
            r1.add(r5)
            java.lang.Object r5 = r3.get(r10)
            com.android.billingclient.api.d$b r5 = (com.android.billingclient.api.d.b) r5
            com.android.billingclient.api.f r5 = r5.b()
            java.lang.String r5 = r5.c()
            r2.add(r5)
        L_0x0349:
            int r10 = r10 + 1
            r5 = 1
            goto L_0x02ec
        L_0x034d:
            r4.putStringArrayList(r0, r7)
            boolean r5 = r6.isEmpty()
            if (r5 != 0) goto L_0x0359
            r4.putStringArrayList(r9, r6)
        L_0x0359:
            boolean r5 = r8.isEmpty()
            if (r5 != 0) goto L_0x0362
            r4.putStringArrayList(r15, r8)
        L_0x0362:
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L_0x036e
            r4.putStringArrayList(r13, r1)
            r4.putStringArrayList(r12, r2)
        L_0x036e:
            boolean r0 = r4.containsKey(r0)
            r8 = r31
            if (r0 == 0) goto L_0x038d
            boolean r0 = r8.f8604q
            if (r0 == 0) goto L_0x037b
            goto L_0x038d
        L_0x037b:
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 21
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8738u
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r3, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        L_0x038d:
            java.lang.String r0 = "skuPackageName"
            if (r29 == 0) goto L_0x03a5
            java.lang.String r1 = r29.f()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x03a5
            java.lang.String r1 = r29.f()
            r4.putString(r0, r1)
        L_0x03a2:
            r0 = 0
            r15 = 1
            goto L_0x03c3
        L_0x03a5:
            if (r28 == 0) goto L_0x03c1
            com.android.billingclient.api.f r1 = r28.b()
            java.lang.String r1 = r1.d()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x03c1
            com.android.billingclient.api.f r1 = r28.b()
            java.lang.String r1 = r1.d()
            r4.putString(r0, r1)
            goto L_0x03a2
        L_0x03c1:
            r0 = 0
            r15 = 0
        L_0x03c3:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x03ce
            java.lang.String r1 = "accountName"
            r4.putString(r1, r0)
        L_0x03ce:
            android.content.Intent r0 = r32.getIntent()
            if (r0 != 0) goto L_0x03dc
            java.lang.String r0 = "Activity's intent is null."
            r9 = r21
            com.google.android.gms.internal.play_billing.zzb.zzj(r9, r0)
            goto L_0x040d
        L_0x03dc:
            r9 = r21
            java.lang.String r1 = "PROXY_PACKAGE"
            java.lang.String r2 = r0.getStringExtra(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x040d
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.String r1 = "proxyPackage"
            r4.putString(r1, r0)
            android.content.Context r1 = r8.f8592e     // Catch:{ NameNotFoundException -> 0x0406 }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0406 }
            r2 = 0
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x0406 }
            java.lang.String r0 = r0.versionName     // Catch:{ NameNotFoundException -> 0x0406 }
            r1 = r20
            r4.putString(r1, r0)     // Catch:{ NameNotFoundException -> 0x0408 }
            goto L_0x040d
        L_0x0406:
            r1 = r20
        L_0x0408:
            java.lang.String r0 = "package not found"
            r4.putString(r1, r0)
        L_0x040d:
            boolean r0 = r8.f8607t
            if (r0 == 0) goto L_0x041c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x041c
            r0 = 17
            r3 = 17
            goto L_0x0430
        L_0x041c:
            boolean r0 = r8.f8605r
            if (r0 == 0) goto L_0x0427
            if (r15 == 0) goto L_0x0427
            r0 = 15
            r3 = 15
            goto L_0x0430
        L_0x0427:
            boolean r0 = r8.f8601n
            if (r0 == 0) goto L_0x042e
            r3 = 9
            goto L_0x0430
        L_0x042e:
            r0 = 6
            r3 = 6
        L_0x0430:
            com.android.billingclient.api.f0 r0 = new com.android.billingclient.api.f0
            r1 = r0
            r2 = r31
            r7 = r4
            r4 = r19
            r5 = r18
            r6 = r33
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            android.os.Handler r6 = r8.f8590c
            r1 = r31
            r2 = r0
            java.util.concurrent.Future r0 = r1.A(r2, r3, r5, r6)
            goto L_0x0463
        L_0x044c:
            r19 = r7
            r17 = r9
            r18 = r11
            r9 = r14
            com.android.billingclient.api.g0 r2 = new com.android.billingclient.api.g0
            r2.<init>(r8, r7, r11)
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            android.os.Handler r6 = r8.f8590c
            r1 = r31
            java.util.concurrent.Future r0 = r1.A(r2, r3, r5, r6)
        L_0x0463:
            r1 = 5000(0x1388, double:2.4703E-320)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            java.lang.Object r0 = r0.get(r1, r3)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            android.os.Bundle r0 = (android.os.Bundle) r0     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            int r1 = com.google.android.gms.internal.play_billing.zzb.zzb(r0, r9)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            java.lang.String r2 = com.google.android.gms.internal.play_billing.zzb.zzf(r0, r9)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            if (r1 == 0) goto L_0x04a8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r0.<init>()     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            java.lang.String r3 = "Unable to buy item, Error response code: "
            r0.append(r3)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r0.append(r1)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            java.lang.String r0 = r0.toString()     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            com.google.android.gms.internal.play_billing.zzb.zzj(r9, r0)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            com.android.billingclient.api.e$a r0 = com.android.billingclient.api.e.c()     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r0.c(r1)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r0.b(r2)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            com.android.billingclient.api.e r0 = r0.a()     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            com.android.billingclient.api.l r1 = r8.f8593f     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r2 = 3
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r2 = z4.t.a(r2, r3, r0)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r1.b(r2)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r8.x(r0)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            return r0
        L_0x04a8:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            java.lang.Class<com.android.billingclient.api.ProxyBillingActivity> r2 = com.android.billingclient.api.ProxyBillingActivity.class
            r3 = r32
            r1.<init>(r3, r2)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r2 = r17
            android.os.Parcelable r0 = r0.getParcelable(r2)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r1.putExtra(r2, r0)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            r3.startActivity(r1)     // Catch:{ TimeoutException -> 0x04db, CancellationException -> 0x04d9, Exception -> 0x04c2 }
            com.android.billingclient.api.e r0 = com.android.billingclient.api.m.f8729l
            return r0
        L_0x04c2:
            r0 = move-exception
            java.lang.String r1 = "Exception while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzk(r9, r1, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 5
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8730m
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r3, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        L_0x04d9:
            r0 = move-exception
            goto L_0x04dc
        L_0x04db:
            r0 = move-exception
        L_0x04dc:
            java.lang.String r1 = "Time out while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzk(r9, r1, r0)
            com.android.billingclient.api.l r0 = r8.f8593f
            r1 = 4
            com.android.billingclient.api.e r2 = com.android.billingclient.api.m.f8731n
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r1 = z4.t.a(r1, r3, r2)
            r0.b(r1)
            r8.x(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.c.e(android.app.Activity, com.android.billingclient.api.d):com.android.billingclient.api.e");
    }

    public final void g(g gVar, h hVar) {
        if (!d()) {
            l lVar = this.f8593f;
            e eVar = m.f8730m;
            lVar.b(t.a(2, 7, eVar));
            hVar.a(eVar, new ArrayList());
        } else if (!this.f8607t) {
            zzb.zzj("BillingClient", "Querying product details is not supported.");
            l lVar2 = this.f8593f;
            e eVar2 = m.f8739v;
            lVar2.b(t.a(20, 7, eVar2));
            hVar.a(eVar2, new ArrayList());
        } else {
            if (A(new z(this, gVar, hVar), 30000, new a0(this, hVar), w()) == null) {
                e y10 = y();
                this.f8593f.b(t.a(25, 7, y10));
                hVar.a(y10, new ArrayList());
            }
        }
    }

    public final void h(k kVar, i iVar) {
        B(kVar.b(), iVar);
    }

    public final void i(d dVar) {
        if (d()) {
            zzb.zzi("BillingClient", "Service connection is valid. No need to re-initialize.");
            this.f8593f.c(t.b(6));
            dVar.onBillingSetupFinished(m.f8729l);
            return;
        }
        int i10 = 1;
        if (this.f8588a == 1) {
            zzb.zzj("BillingClient", "Client is already in the process of connecting to billing service.");
            l lVar = this.f8593f;
            e eVar = m.f8721d;
            lVar.b(t.a(37, 6, eVar));
            dVar.onBillingSetupFinished(eVar);
        } else if (this.f8588a == 3) {
            zzb.zzj("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            l lVar2 = this.f8593f;
            e eVar2 = m.f8730m;
            lVar2.b(t.a(38, 6, eVar2));
            dVar.onBillingSetupFinished(eVar2);
        } else {
            this.f8588a = 1;
            this.f8591d.e();
            zzb.zzi("BillingClient", "Starting in-app billing setup.");
            this.f8595h = new k(this, dVar, (m) null);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.f8592e.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                i10 = 41;
            } else {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if (!"com.android.vending".equals(str) || str2 == null) {
                        zzb.zzj("BillingClient", "The device doesn't have valid Play Store.");
                        i10 = 40;
                    } else {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.f8589b);
                        if (this.f8592e.bindService(intent2, this.f8595h, 1)) {
                            zzb.zzi("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            zzb.zzj("BillingClient", "Connection to Billing service is blocked.");
                            i10 = 39;
                        }
                    }
                }
            }
            this.f8588a = 0;
            zzb.zzi("BillingClient", "Billing service unavailable on device.");
            l lVar3 = this.f8593f;
            e eVar3 = m.f8720c;
            lVar3.b(t.a(i10, 6, eVar3));
            dVar.onBillingSetupFinished(eVar3);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void q(b bVar) {
        l lVar = this.f8593f;
        e eVar = m.f8731n;
        lVar.b(t.a(24, 3, eVar));
        bVar.a(eVar);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void r(e eVar) {
        if (this.f8591d.c() != null) {
            this.f8591d.c().onPurchasesUpdated(eVar, (List<Purchase>) null);
            return;
        }
        this.f8591d.b();
        zzb.zzj("BillingClient", "No valid listener is set in BroadcastManager");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void s(f fVar, z4.e eVar) {
        l lVar = this.f8593f;
        e eVar2 = m.f8731n;
        lVar.b(t.a(24, 4, eVar2));
        fVar.a(eVar2, eVar.a());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void t(h hVar) {
        l lVar = this.f8593f;
        e eVar = m.f8731n;
        lVar.b(t.a(24, 7, eVar));
        hVar.a(eVar, new ArrayList());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void u(i iVar) {
        l lVar = this.f8593f;
        e eVar = m.f8731n;
        lVar.b(t.a(24, 9, eVar));
        iVar.onQueryPurchasesResponse(eVar, zzu.zzk());
    }

    c(@Nullable String str, q qVar, Context context, y yVar, @Nullable l lVar) {
        this.f8588a = 0;
        this.f8590c = new Handler(Looper.getMainLooper());
        this.f8598k = 0;
        this.f8589b = z();
        this.f8592e = context.getApplicationContext();
        zzfl zzv = zzfm.zzv();
        zzv.zzj(z());
        zzv.zzi(this.f8592e.getPackageName());
        this.f8593f = new n(this.f8592e, (zzfm) zzv.zzc());
        zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f8591d = new y(this.f8592e, (y) null, this.f8593f);
        this.f8611x = qVar;
    }

    c(@Nullable String str, q qVar, Context context, j jVar, @Nullable z4.c cVar, @Nullable l lVar) {
        this(context, qVar, jVar, z(), (String) null, cVar, (l) null);
    }
}
